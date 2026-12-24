package masons_dream.worldgen;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.synth.Noise;
import net.minecraft.world.level.levelgen.synth.NoiseStack;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import masons_dream.config.MDConfigAccess;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public record MDSmallNoiseVeinFeature(BlockState oreBlock, BlockState rawOreBlock, BlockState fillerBlock,
                                      HolderSet<Block> replaceable, HolderSet<Biome> biomes,
                                      int radius, int verticalStretch, int minY, int maxY,
                                      float stretchFactorXZ, float stretchFactorY,
                                      float minRichness, float maxRichness, float threshold, float rawOreChance) implements Feature {
    // A highly customizable Feature capable of placing Veins in the ground somewhat in between the vanilla large Ore Veins and the default small Ore blobs
    public static final MapCodec<MDSmallNoiseVeinFeature> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            BlockState.CODEC.fieldOf("ore_block").forGetter(f -> f.oreBlock),
            BlockState.CODEC.fieldOf("raw_ore_block").forGetter(f -> f.rawOreBlock),
            BlockState.CODEC.fieldOf("filler_block").forGetter(f -> f.fillerBlock),
            RegistryCodecs.holderSet(Registries.BLOCK).fieldOf("replaceable").forGetter(f -> f.replaceable),
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(f -> f.biomes),
            Codec.INT.optionalFieldOf("radius", 16).forGetter(f -> f.radius),
            Codec.INT.optionalFieldOf("verticalStretch", 16).forGetter(f -> f.verticalStretch),
            Codec.INT.optionalFieldOf("min_y", -63).forGetter(f -> f.minY),
            Codec.INT.optionalFieldOf("max_y", 320).forGetter(f -> f.maxY),
            Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(f -> f.stretchFactorXZ),
            Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(f -> f.stretchFactorY),
            Codec.FLOAT.optionalFieldOf("minRichness", 0.1F).forGetter(f -> f.minRichness),
            Codec.FLOAT.optionalFieldOf("maxRichness", 0.3F).forGetter(f -> f.maxRichness),
            Codec.FLOAT.optionalFieldOf("threshold", 0.4F).forGetter(f -> f.threshold),
            Codec.FLOAT.optionalFieldOf("raw_ore_chance", 0.02F).forGetter(f -> f.rawOreChance)
    ).apply(inst, MDSmallNoiseVeinFeature::new));

    @Override
    public MapCodec<MDSmallNoiseVeinFeature> codec() {
        return CODEC;
    }

    private static final Map<Long, NoiseStack> NOISE_CACHE = new ConcurrentHashMap<>();

    @Override
    public boolean place(WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos origin) {

        int configMinY;
        int configMaxY;

        if (this.maxY > this.minY) {
            configMinY = this.minY;
            configMaxY = this.maxY;
        } else {
            configMinY = this.maxY;
            configMaxY = this.minY;
        }

        if (!MDConfigAccess.generateCustomOreVeins()
                || !biomes.contains(worldGenLevel.getBiome(origin))) return false; // does not place feature if feature disabled or origin at wrong biome

        boolean placed = false;
        int radius = Math.clamp(this.radius, 1, 16);
        int verticalStretch = Math.max(this.verticalStretch, 1);
        int minY = Math.max(Math.max(configMinY, worldGenLevel.getMinY()), origin.getY() - verticalStretch);
        int maxY = Math.min(Math.min(configMaxY, worldGenLevel.getMaxY()), origin.getY() + verticalStretch);

        if (minY >= maxY) return false;

        BlockState fillerBlock = MasonsDreamOreGenUtils.withCustomOresFiltered(this.fillerBlock);
        BlockState oreBlock = MasonsDreamOreGenUtils.withCustomOresFiltered(this.oreBlock);
        BlockState rawOreBlock = MasonsDreamOreGenUtils.withCustomOresFiltered(this.rawOreBlock);

        float minRichness = this.minRichness;
        float maxRichness = this.maxRichness;
        float rawOreChance = this.rawOreChance;
        int ox = origin.getX();
        int oz = origin.getZ();

        Set<Block> replaceable = new HashSet<>();
        this.replaceable.forEach(holder -> replaceable.add(holder.value()));

        // Seeded noise from world seed and chunk position for cross-chunk-consistency
        long seed = worldGenLevel.getSeed();
        NoiseStack noise = NOISE_CACHE.computeIfAbsent(seed, s -> createNoise(
                randomSource, List.of(-2, -1, 0)));

        float stretchFactorXZ = Math.clamp(this.stretchFactorXZ, 0.00001F, 10000);
        float stretchFactorY = Math.clamp(this.stretchFactorY, 0.00001F, 10000);

        double threshold = Math.clamp(this.threshold, 0, 1);

        double[] edgeScaling = new double[radius * 2 + 1];
        for (int i = -radius; i <= radius; i++) {
            double factor;
            if (Math.abs(i) == radius) factor = 1.4;
            else if (Math.abs(i) + 1 == radius) factor = 1.1;
            else factor = 1;
            edgeScaling[i + radius] = factor;
        }

        double[] nx = new double[radius * 2 + 1];
        double[] nz = new double[radius * 2 + 1];
        double[] ny = new double[maxY - minY + 1];
        for (int i = -radius; i <= radius; i++) {
            nx[i + radius] = (ox + i + 0.5) / stretchFactorXZ;
            nz[i + radius] = (oz + i + 0.5) / stretchFactorXZ;
        }
        for (int dy = minY; dy <= maxY; dy++) {
            ny[dy - minY] = (dy + 0.5) / stretchFactorY;
        }

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int dy = minY; dy <= maxY; dy++) { // For every block position in the region
            double yScalingFactor;
            if (dy == minY || dy == maxY) yScalingFactor = 1.2;
            else if (dy == minY + 1 || dy == maxY -1) yScalingFactor = 1.05;
            else yScalingFactor = 1;
            double noiseY = ny[dy - minY];

            for (int dx = -radius; dx <= radius; dx++) {
                double xyScaling = edgeScaling[dx + radius] * yScalingFactor;
                double noiseX = nx[dx + radius];

                for (int dz = -radius; dz <= radius; dz++) {
                    double scalingFactor = xyScaling * edgeScaling[dz + radius];

                    pos.set(ox + dx, dy, oz + dz);
                    BlockState current = worldGenLevel.getBlockState(pos);

                    // If the block at the current position should not be replaced continue to the next position
                    if (!replaceable.contains(current.getBlock())
                            || current == rawOreBlock
                            || current == oreBlock
                            || current == fillerBlock) continue;
                    double noiseZ = nz[dz + radius];
                    // Sampling not chunk-relative noiseValue at world coordinates
                    double noiseValue = getNoise(noise, noiseX, noiseY, noiseZ);
                    // Approximately linearizes the noiseValue, so that each number between 0 and 1 is equally likely
                    double linearNoise = uniformNoiseValue(noiseValue);

                    // Scaling factor scales noise down so that values near the edge region do generate fewer blocks
                    double scaledNoiseValue = scalingFactor == 1.0
                            ? linearNoise
                            : Math.pow(linearNoise, scalingFactor);

                    if (scaledNoiseValue <= threshold) { // If the scaledNoiseValue is bigger than the threshold
                        double richness = Mth.clampedMap(scaledNoiseValue, threshold, 1, minRichness, maxRichness);
                        if (randomSource.nextFloat() < richness) {
                            // Place ore or raw ore block
                            BlockState toPlace = randomSource.nextFloat() < rawOreChance
                                    ? rawOreBlock : oreBlock;
                            worldGenLevel.setBlock(pos, toPlace, 2);
                        } else {
                            // Place filler block in the shell of the vein
                            worldGenLevel.setBlock(pos, fillerBlock, 2);
                        }
                        placed = true;
                    }
                }
            }
        }

        return placed;
    }

    // converts the value of the Perlin noise so that the value lies in a nearly uniform distribution between 0 and 1
    // See https://github.com/micycle1/UniformNoise
    // "/**
    //	 * Fifth-degree polynomial approximation of a continuous distribution function
    //	 * for 3D Perlin noise.
    //	 * <p>
    //	 * This approximation is derived from a set of 3D noise values having octaves=4
    //	 * and persistence=0.5; the output may be increasingly non-uniform with input
    //	 * noise generated using a different number of octaves or persistence.
    //	 *
    //	 * @param x raw (gaussian-like) 3D Perlin noise between [-1...1]
    //	 * @return approximately uniformly distributed noise value between [ 0, 1 ]
    //	 */"
    private static double uniformNoiseValue(double x) {
        if (x < -0.796) {
            return 0;
        }
        if (x > 0.793) {
            return 1;
        }
        /*
         * Approximation on interval [ -0.8, 0.8 ] with a polynomial of degree 5.
         */
        return ((((0.98832232f * x + 0.0021932919f) * x - 1.6058296f) * x - 0.0013540642f) * x + 1.2490637f) * x + 0.50019288f;
    }

    private static double getNoise(Noise noise, double x, double y, double z) {
        return noise.get(wrapped(x), wrapped(y), wrapped(z));
    }

    private static double wrapped(double raw) {
        return raw - Mth.lfloor(raw / 33554432.0 + 0.5) * 33554432.0;
    }

    private static NoiseStack createNoise(RandomSource random, List<Integer> octaves) {

        Pair<Integer, double[]> pair = makeAmplitudes(new IntRBTreeSet(octaves));
        int firstOctave = pair.getFirst();
        double[] amplitudes = pair.getSecond();

        int n = amplitudes.length;
        double valueFactor = Math.pow(2, n - 1) / (Math.pow(2, n) - 1);

        NoiseStack.Builder builder = NoiseStack.builder();
        for (int i = 0; i < amplitudes.length; i++) {
            if (amplitudes[i] == 0.0) continue;
            double frequency = Math.scalb(1.0, firstOctave + i);
            builder.add(new PerlinNoise(random.forkPositional().fromHashOf("octave_" + (firstOctave + i))), frequency,(float) (amplitudes[i] * valueFactor));
            valueFactor /= 2.0;
        }
        return builder.build();
    }

    private static Pair<Integer, double[]> makeAmplitudes(IntSortedSet octaveSet) {
        if (octaveSet.isEmpty()) {
            throw new IllegalArgumentException("Need some octaves!");
        } else {
            int lowFreqOctaves = -octaveSet.firstInt();
            int highFreqOctaves = octaveSet.lastInt();
            int octaves = lowFreqOctaves + highFreqOctaves + 1;
            if (octaves < 1) {
                throw new IllegalArgumentException("Total number of octaves needs to be >= 1");
            } else {
                DoubleList amplitudes = new DoubleArrayList(new double[octaves]);
                IntBidirectionalIterator iterator = octaveSet.iterator();

                while(iterator.hasNext()) {
                    int octave = iterator.nextInt();
                    amplitudes.set(octave + lowFreqOctaves, (double)1.0F);
                }
                double[] amplitudeArray = amplitudes.toDoubleArray();

                return Pair.of(-lowFreqOctaves, amplitudeArray);
            }
        }
    }
}
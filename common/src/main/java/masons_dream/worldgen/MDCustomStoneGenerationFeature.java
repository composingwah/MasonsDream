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
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.synth.Noise;
import net.minecraft.world.level.levelgen.synth.NoiseStack;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import masons_dream.Constants;
import masons_dream.config.MDConfigAccess;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public record MDCustomStoneGenerationFeature(HolderSet<Block> replaceable, List<StoneTarget> targets) implements Feature {
    // A feature aiming to replace the vanilla blobs of stones like andesite, diorite, granite, tuff

    public record StoneTarget(
            BlockState rock,
            int offset,
            int minY,
            int maxY,
            float rarity,
            float density,
            float rockSizeModifier,
            float stretchFactorXZ,
            float stretchFactorY
    ) {
        @SuppressWarnings("SpellCheckingInspection")
        public static final Codec<StoneTarget> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                        BlockState.CODEC.fieldOf("rock").forGetter(StoneTarget::rock),
                        Codec.INT.optionalFieldOf("offset", 320).forGetter(StoneTarget::offset),
                        Codec.INT.fieldOf("minY").forGetter(StoneTarget::minY),
                        Codec.INT.fieldOf("maxY").forGetter(StoneTarget::maxY),
                        Codec.FLOAT.optionalFieldOf("rarity", 0.2F).forGetter(StoneTarget::rarity),
                        Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(StoneTarget::density),
                        Codec.FLOAT.optionalFieldOf("rockSizeModifier", 10F).forGetter(StoneTarget::rockSizeModifier),
                        Codec.FLOAT.optionalFieldOf("stretchFactorXZ", 1.0F).forGetter(StoneTarget::stretchFactorXZ),
                        Codec.FLOAT.optionalFieldOf("stretchFactorY", 1.0F).forGetter(StoneTarget::stretchFactorY)
                ).apply(instance, StoneTarget::new)
        );
    }

    public static final MapCodec<MDCustomStoneGenerationFeature> CODEC = RecordCodecBuilder.mapCodec( inst -> inst.group(
            RegistryCodecs.holderSet(Registries.BLOCK).fieldOf("replaceable").forGetter(MDCustomStoneGenerationFeature::replaceable),
            StoneTarget.CODEC.listOf().fieldOf("targets").forGetter(MDCustomStoneGenerationFeature::targets)
    ).apply(inst, MDCustomStoneGenerationFeature::new));

    private static final Map<Long, NoiseStack> NOISE_CACHE = new ConcurrentHashMap<>();

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos origin) {
        ChunkPos chunk = worldGenLevel.getChunk(origin).getPos();

        if (!MDConfigAccess.customStoneGeneration()) return false; // does not place feature if feature disabled

        // Seeded noise from world seed and chunk position for cross-chunk-consistency
        long seed = worldGenLevel.getSeed();
        NoiseStack noise = NOISE_CACHE.computeIfAbsent(seed, s -> createNoise(
                randomSource, List.of(-2, -1, 0)));

        int minX = chunk.getMinBlockX();
        int minZ = chunk.getMinBlockZ();
        int levelMinY = worldGenLevel.getMinY();
        int levelMaxY = worldGenLevel.getMaxY();

        record Prepared(StoneTarget target,
                        int offset, int minY, int maxY, float rarity, float density,
                        float sizeMod, float stretchXZ, float stretchY) {
        }

        List<Prepared> preparedList = new ArrayList<>();
        int globalMinY = levelMaxY;
        int globalMaxY = levelMinY;
        int offsetMinY = levelMinY + 64;
        int offsetMaxY = levelMaxY - 319;

        for (StoneTarget target : targets) {
            int targetMinY = Math.clamp(target.minY() + offsetMinY, levelMinY, levelMaxY - 1);
            int targetMaxY = Math.clamp(target.maxY() + offsetMaxY, targetMinY, levelMaxY);
            if (targetMaxY - targetMinY < 14) {
                Constants.LOG.warn("Stone target {} has a Y range thinner than the taper ({}..{}), it will barely generate",
                        target.rock().getBlock().getDescriptionId(), targetMinY, targetMaxY);
            }
            preparedList.add(new Prepared(
                    target, target.offset(), targetMinY, targetMaxY,
                    Math.clamp(target.rarity(), 0, 1),
                    Math.clamp(target.density(), 0, 1),
                    Math.max(target.rockSizeModifier(), 0.01F),
                    Math.max(target.stretchFactorXZ(), 0.01F),
                    Math.max(target.stretchFactorY(), 0.01F)
                    )

            );
            globalMinY = Math.min(globalMinY, targetMinY);
            globalMaxY = Math.max(globalMaxY, targetMaxY);
        }

        if (preparedList.isEmpty() || globalMinY > globalMaxY) {
            Constants.LOG.info("prepared List is Empty or globalMinY > globalMaxY!");
            return false;
        }

        Set<Block> replaceableBlocks = new HashSet<>();
        replaceable.forEach(holder -> replaceableBlocks.add(holder.value()));

        if (replaceableBlocks.isEmpty()) {
            Constants.LOG.info("replaceable is empty!");
            return false;
        }

        boolean placed = false;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int dy = globalMinY; dy <= globalMaxY; dy++) {
            for (int dx = 0; dx < 16; dx++) {
                for (int dz = 0; dz < 16; dz++) {

                    pos.set(minX + dx, dy, minZ + dz);
                    BlockState current = worldGenLevel.getBlockState(pos);

                    if (!replaceableBlocks.contains(current.getBlock())) continue;

                    for (Prepared p : preparedList) {
                        // If outside range or not replaceable block, try next set in List
                        if (dy < p.minY() || dy > p.maxY()) continue;
                        if (p.maxY() <= p.minY()) continue;

                        float taperFactor;
                        if (dy - p.minY() < 7) taperFactor = (dy - p.minY() + 1F) / 8F;
                        else if (p.maxY() - dy < 7) taperFactor = (p.maxY() - dy + 1F) / 8F;
                        else taperFactor = 1F;
                        float taperedDensity = p.density() * taperFactor;

                        double noiseX = (minX + dx + 0.5 + p.offset() * 1000) / p.stretchXZ();
                        double noiseY = (dy + 0.5 + p.offset() * 1000) / p.stretchY();
                        double noiseZ = (minZ + dz + 0.5 + p.offset() * 1000) / p.stretchXZ();

                        double largeNoise = getNoise(noise,
                                (noiseX + p.offset() * 1000) / p.sizeMod(),
                                (noiseY + p.offset() * 1000) / p.sizeMod(),
                                (noiseZ + p.offset() * 1000) / p.sizeMod()
                        );
                        if (Math.clamp(uniformNoiseValue(largeNoise), 0, 1) > p.rarity()) continue;

                        double smallNoise = getNoise(noise, noiseX, noiseY, noiseZ);

                        if (Math.clamp(uniformNoiseValue(smallNoise), 0, 1) > taperedDensity) continue;

                        worldGenLevel.setBlock(pos, p.target().rock(), 2);

                        placed = true;
                        break;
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
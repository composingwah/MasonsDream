package masons_dream.worldgen;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.synth.Noise;
import net.minecraft.world.level.levelgen.synth.NoiseStack;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBiomeTags;
import masons_dream.registry.MDBlockTags;
import masons_dream.registry.MDBlocks;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MDPackedSnowGenerationFeature implements Feature {
    // A feature aiming to replace Snow and Packed Ice with Packed Snow in fitting Environments

    public static final MDPackedSnowGenerationFeature INSTANCE = new MDPackedSnowGenerationFeature();
    public static final MapCodec<MDPackedSnowGenerationFeature> CODEC = MapCodec.unit(INSTANCE);

    private MDPackedSnowGenerationFeature() {
    }

    @Override
    public MapCodec<MDPackedSnowGenerationFeature> codec() {
        return CODEC;
    }

    private static final Map<Long, NoiseStack> NOISE_CACHE = new ConcurrentHashMap<>();

    @Override
    public boolean place(WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos origin) {
        ChunkPos chunk = worldGenLevel.getChunk(origin).getPos();

        if (!MDConfigAccess.packedSnowGeneration()) return false; // does not place feature if disabled

        boolean placed = false;

        // Seeded noise from world seed for cross-chunk-consistency
        long seed = worldGenLevel.getSeed();
        NoiseStack noise = NOISE_CACHE.computeIfAbsent(seed, s -> createNoise(
                randomSource, List.of(-2, -1, 0)));

        int minX = chunk.getMinBlockX();
        int minZ = chunk.getMinBlockZ();
        int seaLevel = worldGenLevel.getSeaLevel();
        int minY = worldGenLevel.getMinY();

        int[][] heights = new int[18][18];
        for (int x = 0; x < 18; x++) {
            for (int z = 0; z < 18; z++) {
                int worldX = minX + x - 1;
                int worldZ = minZ + z - 1;

                heights[x][z] = worldGenLevel.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, worldX, worldZ) - 1;
            }
        }

        byte[] steepCache = new byte[18 * 18];
        Arrays.fill(steepCache, (byte) -1);

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos neighbor = new BlockPos.MutableBlockPos();

        for (int x = 1; x <= 16; x++) {
            for (int z = 1; z <= 16; z++) {

                int dx = minX + x - 1;
                int dz = minZ + z - 1;
                int surfaceY = heights[x][z];

                if (surfaceY < minY) continue;

                pos.set(dx, surfaceY, dz);
                Holder<Biome> currentBiome = worldGenLevel.getBiome(pos);

                boolean hasIcebergs = currentBiome.is(MDBiomeTags.HAS_ICEBERGS);
                boolean generatesPackedSnow = currentBiome.is(MDBiomeTags.GENERATES_PACKED_SNOW);
                boolean sparsePackedSnow = currentBiome.is(MDBiomeTags.SPARSE_PACKED_SNOW);

                if (hasIcebergs) { // Puts packed Ice on Icebergs

                    double noiseValueIceberg = uniformNoiseValue(getNoise(noise, dx * 0.15, 1, dz * 0.15));

                    for (int dy = seaLevel; dy <= surfaceY; dy++) {
                        pos.set(dx, dy, dz);

                        BlockState current = worldGenLevel.getBlockState(pos);
                        if (!current.is(Blocks.PACKED_ICE) && !current.is(Blocks.BLUE_ICE) && !current.is(Blocks.SNOW_BLOCK)) continue;

                        neighbor.set(dx, dy + 1, dz);
                        BlockState above = worldGenLevel.getBlockState(neighbor);
                        if (above.is(Blocks.SNOW_BLOCK)) {
                            worldGenLevel.setBlock(pos, MDBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            placed = true;
                            continue;
                        }
                        if (!above.isAir()) continue;
                        if (steepCached(x, z, heights, steepCache)) continue;

                        if (noiseValueIceberg < 0.4) {
                            worldGenLevel.setBlock(pos, MDBlocks.PACKED_SNOW.defaultBlockState(), 2);
                            if (noiseValueIceberg < 0.15) {
                                neighbor.set(dx, dy - 1, dz);
                                BlockState below = worldGenLevel.getBlockState(neighbor);
                                if (below.is(Blocks.PACKED_ICE) || below.is(Blocks.BLUE_ICE)) {
                                    worldGenLevel.setBlock(neighbor, MDBlocks.PACKED_SNOW.defaultBlockState(), 2);
                                }
                            }
                            placed = true;
                        }
                    }
                }

                if (generatesPackedSnow) { // Puts Packed Snow on Mountaintops

                    if (surfaceY < seaLevel) continue;

                    pos.set(dx, surfaceY, dz);
                    BlockState current = worldGenLevel.getBlockState(pos);
                    if (!current.is(MDBlockTags.PACKED_SNOW_REPLACEABLE)) continue;

                    boolean isSnow = current.is(Blocks.SNOW_BLOCK) || current.is(Blocks.POWDER_SNOW);
                    if (!isSnow && steepCached(x, z, heights, steepCache)) continue;

                    double noiseValueMountains = uniformNoiseValue(getNoise(noise, (dx + 500) * 0.2, 0, (dz + 500) * 0.2));
                    if (noiseValueMountains < 0.7) continue;

                    int depth = !isSnow ? (int) ((noiseValueMountains - 0.7) / 0.7 * 6) : 6;

                    for (int dy = 0; dy <= depth; dy++) {
                        pos.set(dx, surfaceY - dy, dz);
                        if (!worldGenLevel.getBlockState(pos).is(MDBlockTags.PACKED_SNOW_REPLACEABLE)) continue;
                        worldGenLevel.setBlock(pos, MDBlocks.PACKED_SNOW.defaultBlockState(), 2);
                    }

                    placePackedSnowColumn(worldGenLevel, pos, neighbor, dx, surfaceY, dz);

                    placed = true;
                }

                if (sparsePackedSnow || generatesPackedSnow) { // Puts Packed Snow in designated Biomes

                    if (surfaceY < seaLevel) continue;

                    pos.set(dx, surfaceY, dz);
                    BlockState current = worldGenLevel.getBlockState(pos);

                    if (!current.is(MDBlockTags.PACKED_SNOW_REPLACEABLE)) continue;
                    boolean isSnow = current.is(Blocks.SNOW_BLOCK) || current.is(Blocks.POWDER_SNOW);
                    if (!isSnow && steepCached(x, z, heights, steepCache)) continue;

                    double noiseValueSnow = uniformNoiseValue(getNoise(noise, (dx + 1000) * 0.05, 0, (dz + 1000) * 0.05));
                    if (noiseValueSnow < 0.85) continue;

                    if (isSnow) {
                        for (int dy = 1; dy <= 5; dy++) {
                            pos.set(dx, surfaceY - dy, dz);
                            BlockState belowState = worldGenLevel.getBlockState(pos);
                            if (!belowState.is(Blocks.SNOW) && !belowState.is(Blocks.POWDER_SNOW)) break;
                            worldGenLevel.setBlock(pos, MDBlocks.PACKED_SNOW.defaultBlockState(), 2);
                        }
                    }

                    pos.set(dx, surfaceY, dz);
                    worldGenLevel.setBlock(pos, MDBlocks.PACKED_SNOW.defaultBlockState(), 2);

                    placePackedSnowColumn(worldGenLevel, pos, neighbor, dx, surfaceY, dz);

                    placed = true;
                }
            }
        }

        return placed;
    }

    private void placePackedSnowColumn(WorldGenLevel level, BlockPos.MutableBlockPos pos, BlockPos.MutableBlockPos neighbor,
                                       int x, int surfaceY, int z) {
        for (int dy = 1; dy <= 7; dy++) {
            pos.set(x, surfaceY - dy, z);
            BlockState currentBlock = level.getBlockState(pos);

            if (currentBlock.is(MDBlocks.PACKED_SNOW.block().get())) continue;
            if (currentBlock.is(Blocks.SNOW_BLOCK) || currentBlock.is(Blocks.POWDER_SNOW)) {
                level.setBlock(pos, MDBlocks.PACKED_SNOW.defaultBlockState(), 2);
                continue;
            }
            if (!currentBlock.is(MDBlockTags.STONY_CLIFFS_REPLACEABLE)) break;

            int y = surfaceY - dy;
            neighbor.set(x, y, z - 1);
            boolean exposed = level.isEmptyBlock(neighbor);
            if (!exposed) {
                neighbor.set(x, y, z + 1);
                exposed = level.isEmptyBlock(neighbor);
            }
            if (!exposed) {
                neighbor.set(x + 1, y, z);
                exposed = level.isEmptyBlock(neighbor);
            }
            if (!exposed) {
                neighbor.set(x - 1, y, z);
                exposed = level.isEmptyBlock(neighbor);
            }
            if (!exposed) continue;

            level.setBlock(pos, Blocks.STONE.defaultBlockState(), 2);
        }
    }

    private boolean steepCached(int x, int z, int[][] heights, byte[] cache) {
        if (x < 1 || x > 16 || z < 1 || z > 16) return false;
        int index = x * 18 + z;
        if (cache[index] == -1) {
            cache[index] = (byte) (steep(x, z, heights) ? 1 : 0);
        }
        return cache[index] == 1;
    }

    private boolean steep(int x, int z, int[][] heights) {
        int height = heights[x][z];
        int heightNorth = heights[x][z - 1];
        int heightSouth = heights[x][z + 1];
        int heightEast = heights[x + 1][z];
        int heightWest = heights[x - 1][z];

        if (Math.abs(heightNorth - heightSouth) >= 4) return true;
        if (Math.abs(heightEast - heightWest) >= 4) return true;
        int maxHeightDifference = Math.max(
                Math.max(height - heightNorth, height - heightSouth),
                Math.max(height - heightEast, height - heightWest));
        return maxHeightDifference >= 3;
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

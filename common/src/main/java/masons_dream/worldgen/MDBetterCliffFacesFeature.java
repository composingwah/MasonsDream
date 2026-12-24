package masons_dream.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import masons_dream.config.MDConfigAccess;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public record MDBetterCliffFacesFeature(BlockState topMaterial, BlockState lowerMaterial,
        HolderSet<Block> replaceable, HolderSet<Biome> biomeWhitelist, HolderSet<Biome> biomeBlacklist) implements Feature {
    // A feature aiming to replace dirtlike blocks on cliff faces with stone

    public static final MapCodec<MDBetterCliffFacesFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockState.CODEC.fieldOf("topMaterial").forGetter(MDBetterCliffFacesFeature::topMaterial),
            BlockState.CODEC.fieldOf("lowerMaterial").forGetter(MDBetterCliffFacesFeature::lowerMaterial),
            RegistryCodecs.holderSet(Registries.BLOCK).fieldOf("replaceable").forGetter(MDBetterCliffFacesFeature::replaceable),
            RegistryCodecs.holderSet(Registries.BIOME).fieldOf("biomeWhitelist").forGetter(MDBetterCliffFacesFeature::biomeWhitelist),
            RegistryCodecs.holderSet(Registries.BIOME).fieldOf("biomeBlacklist").forGetter(MDBetterCliffFacesFeature::biomeBlacklist)

    ).apply(instance, MDBetterCliffFacesFeature::new));

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos origin) {

        if (!MDConfigAccess.stonyCliffs()) return false; // does not place feature if feature disabled

        ChunkAccess chunk = worldGenLevel.getChunk(origin);

        boolean nsCompat = MDConfigAccess.naturesSpiritCompat();

        int minX = chunk.getPos().getMinBlockX();
        int minZ = chunk.getPos().getMinBlockZ();

        int[][] heights = new int[18][18];
        for (int x = 0; x < 18; x++) {
            for (int z = 0; z < 18; z++) {
                heights[x][z] = worldGenLevel.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, minX + x - 1, minZ + z - 1);
            }
        }

        byte[] steepCache = new byte[18 * 18];
        Arrays.fill(steepCache, (byte) -1);

        boolean placed = false;

        BlockPos.MutableBlockPos testPos = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos placePos = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos below = new BlockPos.MutableBlockPos();

        Set<Block> replaceableBlocks = new HashSet<>();
        replaceable.forEach(holder -> replaceableBlocks.add(holder.value()));

        for (int x = 1; x <= 16; x++) {
            for (int z = 1; z <= 16; z++) {
                int dx = minX + x - 1;
                int dz = minZ + z - 1;
                int height =heights[x][z];
                testPos.set(dx, height, dz);

                Holder<Biome> currentBiome = worldGenLevel.getBiome(testPos);
                if (biomeBlacklist.contains(currentBiome) && !biomeWhitelist.contains(currentBiome)) {
                    continue;
                }


                boolean isSteep = steepCached(x, z, heights, steepCache, worldGenLevel, randomSource, minX, minZ, testPos);
                boolean skipTop;

                if (!isSteep) {
                    if (randomSource.nextIntBetweenInclusive(1, 4) > steepNeighbors(x, z, heights, steepCache, worldGenLevel, randomSource, minX, minZ, testPos)) {
                        continue;
                    }
                    skipTop = false;
                } else {
                    skipTop = verySteep(x, z, heights);
                }

                for (int dy = 0; dy <= 8; dy++) {
                    placePos.set(dx, height - dy - 1, dz);
                    BlockState currentBlock = worldGenLevel.getBlockState(placePos);
                    if (currentBlock.is(Blocks.SNOW_BLOCK) || currentBlock.is(Blocks.POWDER_SNOW)) continue;
                    if (!replaceableBlocks.contains(currentBlock.getBlock())) break;

                    below.set(dx, height - dy - 1, dz);
                    BlockState belowState = worldGenLevel.getBlockState(below);

                    if (nsCompat) {
                        if (belowState.is(NSBlocks.CHERT.getBase().get())) {
                            worldGenLevel.setBlock(placePos, NSBlocks.CHERT.getBase().get().defaultBlockState(), 2);
                            placed = true;
                            break;
                        }
                        if (belowState.is(NSBlocks.TRAVERTINE.getBase().get())) {
                            worldGenLevel.setBlock(placePos, NSBlocks.TRAVERTINE.getBase().get().defaultBlockState(), 2);
                            placed = true;
                            break;
                        }
                        if (belowState.is(NSBlocks.WHITE_CHALK.get())) {
                            worldGenLevel.setBlock(placePos, NSBlocks.WHITE_CHALK.get().defaultBlockState(), 2);
                            placed = true;
                            break;
                        }
                    }
                    if (belowState.is(Blocks.TERRACOTTA)) {
                        worldGenLevel.setBlock(placePos, Blocks.TERRACOTTA.defaultBlockState(), 2);
                        placed = true;
                        break;
                    }

                    if (dy == 0 && !skipTop) worldGenLevel.setBlock(placePos, topMaterial, 2);
                    else worldGenLevel.setBlock(placePos, lowerMaterial, 2);
                    placed = true;
                }
            }
        }

        return placed;
    }

    private boolean steepCached(int x, int z, int[][] heights, byte[] cache, WorldGenLevel level, RandomSource random, int minX, int minZ, BlockPos.MutableBlockPos testPos) {
        if (x < 1 || x > 16 || z < 1 || z > 16) return false;
        int index = x * 18 + z;
        if (cache[index] == -1) {
            cache[index] = (byte) (steep(x, z, heights, level, random, minX, minZ, testPos) ? 1 : 0);
        }
        return cache[index] == 1;
    }

    private boolean steep(int x, int z, int[][] heights, WorldGenLevel level, RandomSource random, int minX, int minZ, BlockPos.MutableBlockPos testPos) {
        int height = heights[x][z];

        int heightNorth = heights[x][z-1];
        int heightSouth = heights[x][z+1];
        int heightEast = heights[x+1][z];
        int heightWest = heights[x-1][z];
        int differenceNorth = heightNorth - height;
        int differenceSouth = heightSouth - height;
        int differenceEast = heightEast - height;
        int differenceWest = heightWest - height;

        if (Math.abs(heightNorth - heightSouth) >= 4) {
            if (differenceNorth <= 0) {
                return noOverhanging(x, z + 1, heights, level, differenceSouth, minX, minZ, testPos);
            } else {
                if (differenceSouth <= 0) {
                    return noOverhanging(x, z - 1, heights, level, differenceNorth, minX, minZ, testPos);
                } else {
                    return noOverhanging(x, z - 1, heights, level, differenceNorth, minX, minZ, testPos)
                            && noOverhanging(x, z + 1, heights, level, differenceSouth, minX, minZ, testPos);
                }
            }
        }
        if (Math.abs(heightEast - heightWest) >= 4) {
            if (differenceEast <= 0) {
                return noOverhanging(x - 1, z, heights, level, differenceWest, minX, minZ, testPos);
            } else {
                if (differenceWest <= 0) {
                    return noOverhanging(x + 1, z, heights, level, differenceEast, minX, minZ, testPos);
                } else {
                    return noOverhanging(x + 1, z, heights, level, differenceEast, minX, minZ, testPos)
                            && noOverhanging(x - 1, z, heights, level, differenceWest, minX, minZ, testPos);
                }
            }
        }
        int maxHeightDifference = Math.max(Math.max(-differenceNorth, -differenceSouth), Math.max(-differenceEast, -differenceWest));
        if (maxHeightDifference >= 3) return true;
        if (maxHeightDifference == 2) return random.nextBoolean();

        return false;
    }

    private boolean noOverhanging(int x, int z, int[][] heights, WorldGenLevel level, int heightDifference, int minX, int minZ, BlockPos.MutableBlockPos testPos) {
        int yPos = heights[x][z];
        int worldX = minX + x - 1;
        int worldZ = minZ + z - 1;

        for (int dy = 1; dy <= heightDifference; dy++) {
            testPos.set(worldX, yPos - dy, worldZ);
            BlockState state = level.getBlockState(testPos);
            if (state.isAir() || state.getFluidState().is(FluidTags.WATER)) return false;
        }
        return true;
    }

    private int steepNeighbors(int x, int z, int [][] heights, byte[] cache, WorldGenLevel level, RandomSource random, int minX, int minZ, BlockPos.MutableBlockPos testPos) {
        int count = 0;
        if (steepCached(x, z - 1, heights, cache, level, random, minX, minZ, testPos)) count++;
        if (steepCached(x, z + 1, heights, cache, level, random, minX, minZ, testPos)) count++;
        if (steepCached(x + 1, z, heights, cache, level, random, minX, minZ, testPos)) count++;
        if (steepCached(x - 1, z, heights, cache, level, random, minX, minZ, testPos)) count++;
        return count;
    }

    private boolean verySteep(int x, int z, int[][] heights) {

        int height = heights[x][z];

        int heightNorth = heights[x][z - 1];
        int heightSouth = heights[x][z + 1];
        int heightEast = heights[x + 1][z];
        int heightWest = heights[x - 1][z];

        if (Math.abs(heightNorth - heightSouth) >= 8) return true;
        if (Math.abs(heightEast - heightWest) >= 8) return true;

        if (height - heightNorth >= 5) return true;
        if (height - heightSouth >= 5) return true;
        if (height - heightEast >= 5) return true;
        return height - heightWest >= 5;
    }
}
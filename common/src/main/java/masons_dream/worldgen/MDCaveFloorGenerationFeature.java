package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.regions_unexplored.registry.RUBlocks;
import net.regions_unexplored.registry.data.RUBiomes;
import net.regions_unexplored.registry.tag.RUBiomeTags;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBiomeTags;
import masons_dream.registry.MDBlockTags;

import java.util.HashSet;
import java.util.Set;

public record MDCaveFloorGenerationFeature(BlockState material, HolderSet<Block> replaceable,
        IntProvider radius, int minY, int maxY, float fuzziness) implements Feature {
    // A feature replacing stones on the cave floor

    public static final MapCodec<MDCaveFloorGenerationFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockState.CODEC.fieldOf("material").forGetter(MDCaveFloorGenerationFeature::material),
            RegistryCodecs.holderSet(Registries.BLOCK).fieldOf("replaceable").forGetter(MDCaveFloorGenerationFeature::replaceable),
            IntProviders.codec(1, 15).fieldOf("radius").forGetter(MDCaveFloorGenerationFeature::radius),
            Codec.INT.optionalFieldOf("minY", -63).forGetter(MDCaveFloorGenerationFeature::minY),
            Codec.INT.optionalFieldOf("maxY", 320).forGetter(MDCaveFloorGenerationFeature::maxY),
            Codec.floatRange(0.0F, 1.0F).optionalFieldOf("fuzziness", 0.5F).forGetter(MDCaveFloorGenerationFeature::fuzziness)
    ).apply(instance, MDCaveFloorGenerationFeature::new));

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @SuppressWarnings("deprecation")
    @Override
    public boolean place(WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos origin) {

        if (!MDConfigAccess.customCaveFloorGeneration()) return false; // does not place feature if feature disabled

        int fixedRadius = Math.clamp(radius.sample(randomSource), 0, 14);
        int minYFixed = Math.clamp(minY, worldGenLevel.getMinY(), worldGenLevel.getMaxY());
        int maxYFixed = Math.clamp(maxY, worldGenLevel.getMinY(), worldGenLevel.getMaxY());
        int topY = Math.min(origin.getY(), maxYFixed);
        float fuzzinessFixed = Math.clamp(fuzziness, 0, 1);
        boolean ruCompat = MDConfigAccess.ruCompat();

        if (topY < minYFixed) return false;
        int originY = origin.getY();
        if (topY > minYFixed) {
            originY = randomSource.nextInt(minYFixed - worldGenLevel.getMinY(), topY - worldGenLevel.getMinY()) + worldGenLevel.getMinY();
        }
        int originX = origin.getX();
        int originZ = origin.getZ();

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos above = new BlockPos.MutableBlockPos();

        cursor.set(originX, originY, originZ);

        if (!worldGenLevel.hasChunkAt(cursor)) return false;

        Set<Block> replaceableBlocks = new HashSet<>();
        replaceable.forEach(holder -> replaceableBlocks.add(holder.value()));

        int distanceToUpperBound = maxYFixed - originY;
        int distanceToLowerBound = originY - minYFixed;

        if (replaceableBlocks.contains(worldGenLevel.getBlockState(cursor).getBlock())) {
            above.set(originX, originY + 1, originZ);
            if (!isNonsolid(above, worldGenLevel)) { // if both are true, origin stays the same
                for (int yAbove = 1; yAbove <= distanceToUpperBound; yAbove++) {
                    cursor.set(originX, originY + yAbove, originZ);
                    above.set(originX, originY + yAbove + 1, originZ);
                    if (replaceableBlocks.contains(worldGenLevel.getBlockState(cursor).getBlock()) && isNonsolid(above.above(), worldGenLevel)) {
                        originY += yAbove;
                        break;
                    }
                }
            }
        } else {
            for (int yBelow = 1; yBelow <= distanceToLowerBound; yBelow++) {
                cursor.set(originX, originY - yBelow, originZ);
                above.set(originX, originY - yBelow + 1, originZ);
                if (replaceableBlocks.contains(worldGenLevel.getBlockState(cursor).getBlock()) && isNonsolid(above.above(), worldGenLevel)) {
                    originY -= yBelow;
                    break;
                }
            }
        }

        boolean placed = false;
        BlockPos.MutableBlockPos testPos = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos placeAt = new BlockPos.MutableBlockPos();

        for (int dx = -fixedRadius; dx <= fixedRadius; dx++) {
            for (int dz = -fixedRadius; dz <= fixedRadius; dz++) {
                double distanceRelative = (double) (dx * dx + dz * dz) / ( fixedRadius * fixedRadius);
                if (distanceRelative > 1) continue;
                if (fuzzinessFixed > 0 && distanceRelative * fuzzinessFixed > randomSource.nextDouble()) continue;
                int depth = Math.clamp(Math.round(fixedRadius /2.0 * (1 - distanceRelative)), 0, 3);

                int testX = originX + dx;
                int testZ = originZ + dz;
                testPos.set(testX, originY, testZ);

                if (!worldGenLevel.hasChunkAt(testPos)) continue;
                if (worldGenLevel.getBiome(testPos).is(MDBiomeTags.NO_CUSTOM_CAVE_FLOOR)) continue;

                int height = worldGenLevel.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, testX, testZ);

                for (int yAbove = 0; yAbove <= fixedRadius; yAbove++) {
                    int testY = originY + yAbove;
                    if (testY > maxYFixed) break;
                    cursor.set(testX, testY, testZ);
                    if (worldGenLevel.getBiome(cursor).is(MDBiomeTags.NO_CUSTOM_CAVE_FLOOR)) break;
                    above.set(testX, testY + 1, testZ);
                    if (above.getY() >= height) break;
                    if (!isNonsolid(cursor, worldGenLevel) && isNonsolid(above, worldGenLevel)) {
                        placed |= placeColumn(worldGenLevel, cursor, placeAt, depth, replaceableBlocks, material, ruCompat);
                        break;
                    }
                }
                for (int yBelow = 1; yBelow <= fixedRadius; yBelow++) {
                    int testY = originY - yBelow;
                    if (testY < minYFixed) break;
                    cursor.set(testX, testY, testZ);
                    if (worldGenLevel.getBiome(cursor).is(MDBiomeTags.NO_CUSTOM_CAVE_FLOOR)) break;
                    above.set(testX, testY, testZ);
                    if (!isNonsolid(cursor, worldGenLevel) && isNonsolid(above, worldGenLevel)) {
                        placed |= placeColumn(worldGenLevel, cursor, placeAt, depth, replaceableBlocks, material, ruCompat);
                        break;
                    }
                }
            }
        }
        return placed;
    }

    private boolean placeColumn(WorldGenLevel level, BlockPos floorPos, BlockPos.MutableBlockPos placeAt,
                                int depth, Set<Block> replaceable, BlockState material, boolean ruCompat) {
        boolean placed = false;
        for (int dy = 0; dy <= depth; dy++) {
            placeAt.set(floorPos.getX(), floorPos.getY() - dy, floorPos.getZ());
            if (!level.ensureCanWrite(placeAt)) continue;
            if (!positonValidBelow(placeAt, level)) break;
            if (!replaceable.contains(level.getBlockState(placeAt).getBlock())) continue;
            BlockState toPlace = changeMaterial(material, floorPos, level, dy, ruCompat);
            level.setBlock(placeAt, toPlace, 2);
            placed = true;
        }
        return placed;
    }

    private static final Set<Block> REPLACE_BENEATH_WATER = Set.of(
      Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.MYCELIUM
    );
    private static final Set<Block> REPLACE_BENEATH_TOP_LAYER = Set.of(
      Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.MYCELIUM
    );

    private boolean positonValidBelow(BlockPos pos, WorldGenLevel level) {
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        int x = pos.getX(), y = pos.getY() - 1, z = pos.getZ();
        mutable.set(x-1, y, z);
        if (isNonsolid(mutable, level)) return false;
        mutable.set(x + 1, y, z);
        if (isNonsolid(mutable, level)) return false;
        mutable.set(x, y, z - 1);
        if (isNonsolid(mutable, level)) return false;
        mutable.set(x, y, z + 1);
        return !isNonsolid(mutable, level);
    }

    @SuppressWarnings("deprecation")
    private boolean isNonsolid(BlockPos pos, WorldGenLevel level) {
       if (!level.hasChunkAt(pos)) return false;
       BlockState state = level.getBlockState(pos);
       if (state.isAir() || state.getFluidState().is(FluidTags.WATER)) return true;
       if (state.is(MDBlockTags.NATURAL_UNDERGROUND_BLOCKS)) return false;
       if (state.is(BlockTags.REPLACEABLE)) return true;
       return !state.isSolidRender();
    }

    @SuppressWarnings("deprecation")
    private BlockState changeMaterial(BlockState material, BlockPos pos, WorldGenLevel level, int depth, boolean ruCompat) {
        if (!level.hasChunkAt(pos)) return material;
        BlockState toPlace = material;

        if (level.getFluidState(pos.above()).is(FluidTags.WATER)) {
            if (REPLACE_BENEATH_WATER.contains(toPlace.getBlock())) toPlace = Blocks.MUD.defaultBlockState();
        }
        if (depth > 0 && REPLACE_BENEATH_TOP_LAYER.contains(toPlace.getBlock())) toPlace = Blocks.DIRT.defaultBlockState();
        if (toPlace.is(Blocks.GRASS_BLOCK)) {
            int brightness = level.getMaxLocalRawBrightness(pos);
            if (4 <= brightness && brightness < 9) toPlace = Blocks.PODZOL.defaultBlockState();
            else if (4 > brightness) toPlace = Blocks.DIRT.defaultBlockState();
        }
        if (ruCompat) { // If Regions Unexplored Compatability is enabled, replaces dirtlike blocks with appropriate equivalents in RU-Biomes
            Holder<Biome> biome = level.getBiome(pos);
            if (biome.is(RUBiomeTags.SURFACE_PEAT)) {
                if (toPlace.is(Blocks.DIRT)) toPlace = RUBlocks.PEAT_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.COARSE_DIRT)) toPlace = RUBlocks.PEAT_COARSE_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.MUD)) toPlace = RUBlocks.PEAT_MUD.get().defaultBlockState();
                else if (toPlace.is(Blocks.PODZOL)) toPlace = RUBlocks.PEAT_PODZOL.get().defaultBlockState();
                else if (toPlace.is(Blocks.GRASS_BLOCK)) toPlace = RUBlocks.PEAT_GRASS_BLOCK.get().defaultBlockState();
            } else if (biome.is(RUBiomeTags.SURFACE_SILT)) {
                if (toPlace.is(Blocks.DIRT)) toPlace = RUBlocks.SILT_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.COARSE_DIRT)) toPlace = RUBlocks.SILT_COARSE_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.MUD)) toPlace = RUBlocks.SILT_MUD.get().defaultBlockState();
                else if (toPlace.is(Blocks.PODZOL)) toPlace = RUBlocks.SILT_PODZOL.get().defaultBlockState();
                else if (toPlace.is(Blocks.GRASS_BLOCK)) toPlace = RUBlocks.SILT_GRASS_BLOCK.get().defaultBlockState();
            } else if (biome.is(RUBiomes.ASHEN_WOODLAND)) {
                if (toPlace.is(Blocks.DIRT)) toPlace = RUBlocks.ASHEN_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.COARSE_DIRT)) toPlace = RUBlocks.ASHEN_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.PODZOL)) toPlace = RUBlocks.ASHEN_DIRT.get().defaultBlockState();
                else if (toPlace.is(Blocks.GRASS_BLOCK)) toPlace = RUBlocks.ASHEN_GRASS.get().defaultBlockState();
            }
        }
        return toPlace;
    }
}
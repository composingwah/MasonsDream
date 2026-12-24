package masons_dream.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.regions_unexplored.registry.RUBlocks;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlockTags;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;

import java.util.HashMap;
import java.util.Map;

public record MDMossyStoneGenerationFeature(int radius, float density) implements Feature {
    // A feature replacing stones with their mossy variants given a few details

    public static final MapCodec<MDMossyStoneGenerationFeature> CODEC = RecordCodecBuilder.mapCodec( inst -> inst.group(
            Codec.INT.optionalFieldOf("radius", 1000).forGetter(MDMossyStoneGenerationFeature::radius),
            Codec.FLOAT.optionalFieldOf("density", 0.8F).forGetter(MDMossyStoneGenerationFeature::density)
    ).apply(inst, MDMossyStoneGenerationFeature::new));

    @Override
    public MapCodec<MDMossyStoneGenerationFeature> codec() {
        return CODEC;
    }

    private static final Map<Block, BlockState> MOSSY_VARIANTS = new HashMap<>();

    static {
        MOSSY_VARIANTS.put(Blocks.STONE, MDBlocks.MOSSY_STONE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.DEEPSLATE, MDBlocks.MOSSY_DEEPSLATE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.TUFF, MDBlocks.MOSSY_TUFF.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.GRANITE, MDBlocks.MOSSY_GRANITE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.DIORITE, MDBlocks.MOSSY_DIORITE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.ANDESITE, MDBlocks.MOSSY_ANDESITE.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.DRIPSTONE_BLOCK, MDBlocks.MOSSY_DRIPSTONE_BLOCK.defaultBlockState());
        MOSSY_VARIANTS.put(Blocks.CALCITE, MDBlocks.MOSSY_CALCITE.defaultBlockState());
    }

    @Override
    public boolean place(WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos origin) {

        if (!MDConfigAccess.mossyStoneGeneration()) return false; // does not place feature if feature disabled

        int radiusFixed = Math.clamp(radius, 1, 16);
        float densityFixed = Math.clamp(density, 0.05F, 1.0F);

        Map<Block, BlockState> variants = new HashMap<>(MOSSY_VARIANTS);
        if (MDConfigAccess.ruCompat()) {
            variants.put(RUBlocks.ARGILLITE.get(), MDCompatRUBlocks.MOSSY_ARGILLITE.defaultBlockState());
            variants.put(RUBlocks.CHALK.get(), MDCompatRUBlocks.MOSSY_CHALK.defaultBlockState());
        }
        if (MDConfigAccess.naturesSpiritCompat()) {
            variants.put(NSBlocks.CHERT.getBase().get(), MDCompatNSBlocks.MOSSY_CHERT.defaultBlockState());
            variants.put(NSBlocks.TRAVERTINE.getBase().get(), MDCompatNSBlocks.MOSSY_TRAVERTINE.defaultBlockState());
        }

        int minY = worldGenLevel.getMinY();
        int maxY = worldGenLevel.getMaxY();
        int ox = origin.getX();
        int oy = origin.getY();
        int oz = origin.getZ();

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos neighbor = new BlockPos.MutableBlockPos();
        int newOriginY = Integer.MIN_VALUE;
        boolean originFound = false;

        for (int dy = 0; oy + dy < maxY || oy - dy > minY; dy++) {
            int yBelow = oy - dy;
            if (yBelow > minY) {
                cursor.set(ox, yBelow, oz);
                BlockState state = worldGenLevel.getBlockState(cursor);
                if (state.is(MDBlockTags.STONES_OVERWORLD) && isExposed(cursor, state, worldGenLevel, neighbor)) {
                    newOriginY = yBelow;
                    originFound = true;
                    break;
                }
            }
            int yAbove = oy + dy;
            if (yAbove < maxY) {
                cursor.set(ox, yAbove, oz);
                BlockState state = worldGenLevel.getBlockState(cursor);
                if (state.is(MDBlockTags.STONES_OVERWORLD) && isExposed(cursor, state, worldGenLevel, neighbor)) {
                    newOriginY = yAbove;
                    originFound = true;
                    break;
                }
            }
        }

        if (!originFound) return false;

        boolean placed = false;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        int loopMinY = Math.max(newOriginY - radiusFixed, minY);
        int loopMaxY = Math.min(newOriginY + radiusFixed, maxY - 1);
        int radiusSqr = radiusFixed * radiusFixed;

        for (int dx = -radiusFixed; dx <= radiusFixed; dx++) {
            for (int dy = loopMinY - newOriginY; dy <= loopMaxY - newOriginY; dy++) {
                for (int dz = -radiusFixed; dz <= radiusFixed; dz++) {
                    int distSqr = dx * dx + dy * dy + dz * dz;
                    if (distSqr >= radiusSqr) continue;

                    double distanceRelative = (double) distSqr / radiusSqr;
                    double densityRelative = densityFixed * Math.sqrt(1 - distanceRelative);
                    if (densityRelative < randomSource.nextDouble()) continue;

                    pos.set(ox + dx, newOriginY + dy, oz + dz);
                    if (!worldGenLevel.ensureCanWrite(pos)) continue;

                    BlockState current = worldGenLevel.getBlockState(pos);
                    BlockState toPlace = variants.get(current.getBlock());
                    if (toPlace == null) continue;

                    if (!isExposed(pos, current, worldGenLevel, neighbor)) continue;

                    worldGenLevel.setBlock(pos, toPlace, 2);
                    placed = true;
                }
            }
        }

        return placed;
    }

    private static boolean isExposed(BlockPos pos, BlockState state, WorldGenLevel level, BlockPos.MutableBlockPos neighbor) {
        if (!state.is(MDBlockTags.STONES_OVERWORLD)) return false;
        if (level.canSeeSkyFromBelowWater(pos)) return true;
        int x = pos.getX(), y = pos.getY(), z = pos.getZ();

        for (Direction direction : Direction.values()) {
            neighbor.set(x + direction.getStepX(), y + direction.getStepY(), z + direction.getStepZ());
            BlockState neighborState = level.getBlockState(neighbor);
            if (neighborState.isAir() || neighborState.getFluidState().is(FluidTags.WATER)) return true;
        }
        return false;
    }
}
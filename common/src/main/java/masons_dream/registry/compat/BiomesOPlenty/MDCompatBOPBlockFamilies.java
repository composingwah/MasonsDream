package masons_dream.registry.compat.BiomesOPlenty;

import biomesoplenty.api.block.BOPBlocks;
import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.stream.Stream;

@SuppressWarnings("unused")
public class MDCompatBOPBlockFamilies {
    public static final Map<Block, BlockFamily> BLOCK_BLOCK_FAMILY_MAP = Maps.newHashMap();

    private static BlockFamily.Builder familyBuilder(Block baseBlock) {
        BlockFamily.Builder blockFamily$Builder = new BlockFamily.Builder(baseBlock);
        BlockFamily blockFamily = BLOCK_BLOCK_FAMILY_MAP.put(baseBlock, blockFamily$Builder.getFamily());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + BuiltInRegistries.BLOCK.getKey(baseBlock));
        } else {
            return blockFamily$Builder;
        }
    }

    public static Stream<BlockFamily> getAllFamilies() {
        return BLOCK_BLOCK_FAMILY_MAP.values().stream();
    }

    public static final BlockFamily SMOOTH_WHITE_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_WHITE_SANDSTONE)
            .wall(MDCompatBOPBlocks.SMOOTH_WHITE_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_WHITE_SANDSTONE = familyBuilder(BOPBlocks.CUT_WHITE_SANDSTONE)
            .bricks(MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_STAIRS.block().get())
            .wall(MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_WALL.block().get())
            .button(MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_BUTTON.block().get())
            .pressurePlate(MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_SANDSTONE_BRICKS = familyBuilder(MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get())
            .bricks(MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get())
            .cracked(MDCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.WHITE_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.WHITE_SANDSTONE_BRICK_SLAB.block().get())
            .wall(MDCompatBOPBlocks.WHITE_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily WHITE_SANDSTONE_TILES = familyBuilder(MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get())
            .cracked(MDCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_TILES.block().get())
            .stairs(MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_SLAB.block().get())
            .wall(MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_WALL.block().get())
            .fence(MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_ORANGE_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_ORANGE_SANDSTONE)
            .wall(MDCompatBOPBlocks.SMOOTH_ORANGE_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_ORANGE_SANDSTONE = familyBuilder(BOPBlocks.CUT_ORANGE_SANDSTONE)
            .bricks(MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_STAIRS.block().get())
            .wall(MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_WALL.block().get())
            .button(MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_BUTTON.block().get())
            .pressurePlate(MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_SANDSTONE_BRICKS = familyBuilder(MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get())
            .bricks(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get())
            .cracked(MDCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_SLAB.block().get())
            .wall(MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORANGE_SANDSTONE_TILES = familyBuilder(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get())
            .cracked(MDCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_TILES.block().get())
            .stairs(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_SLAB.block().get())
            .wall(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_WALL.block().get())
            .fence(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SMOOTH_BLACK_SANDSTONE = familyBuilder(BOPBlocks.SMOOTH_BLACK_SANDSTONE)
            .wall(MDCompatBOPBlocks.SMOOTH_BLACK_SANDSTONE_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily CUT_BLACK_SANDSTONE = familyBuilder(BOPBlocks.CUT_BLACK_SANDSTONE)
            .bricks(MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_STAIRS.block().get())
            .wall(MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_WALL.block().get())
            .button(MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_BUTTON.block().get())
            .pressurePlate(MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_SANDSTONE_BRICKS = familyBuilder(MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get())
            .bricks(MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get())
            .cracked(MDCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.BLACK_SANDSTONE_BRICK_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.BLACK_SANDSTONE_BRICK_SLAB.block().get())
            .wall(MDCompatBOPBlocks.BLACK_SANDSTONE_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily BLACK_SANDSTONE_TILES = familyBuilder(MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get())
            .cracked(MDCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_TILES.block().get())
            .stairs(MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_SLAB.block().get())
            .wall(MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_WALL.block().get())
            .fence(MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.block().get())
            .fenceGate(MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_SPHALERITE = familyBuilder(BOPBlocks.POLISHED_SPHALERITE)
            .button(MDCompatBOPBlocks.POLISHED_SPHALERITE_BUTTON.block().get())
            .pressurePlate(MDCompatBOPBlocks.POLISHED_SPHALERITE_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily SPHALERITE_TILES = familyBuilder(MDCompatBOPBlocks.SPHALERITE_TILES.block().get())
            .stairs(MDCompatBOPBlocks.SPHALERITE_TILE_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.SPHALERITE_TILE_SLAB.block().get())
            .wall(MDCompatBOPBlocks.SPHALERITE_TILE_WALL.block().get())
            .fence(MDCompatBOPBlocks.SPHALERITE_TILE_FENCE.block().get())
            .fenceGate(MDCompatBOPBlocks.SPHALERITE_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ORPIMENT = familyBuilder(BOPBlocks.POLISHED_ORPIMENT)
            .button(MDCompatBOPBlocks.POLISHED_ORPIMENT_BUTTON.block().get())
            .pressurePlate(MDCompatBOPBlocks.POLISHED_ORPIMENT_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ORPIMENT_TILES = familyBuilder(MDCompatBOPBlocks.ORPIMENT_TILES.block().get())
            .stairs(MDCompatBOPBlocks.ORPIMENT_TILE_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.ORPIMENT_TILE_SLAB.block().get())
            .wall(MDCompatBOPBlocks.ORPIMENT_TILE_WALL.block().get())
            .fence(MDCompatBOPBlocks.ORPIMENT_TILE_FENCE.block().get())
            .fenceGate(MDCompatBOPBlocks.ORPIMENT_TILE_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ROSE_QUARTZ = familyBuilder(BOPBlocks.ROSE_QUARTZ_BLOCK)
            .stairs(MDCompatBOPBlocks.ROSE_QUARTZ_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.ROSE_QUARTZ_SLAB.block().get())
            .wall(MDCompatBOPBlocks.ROSE_QUARTZ_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ROSE_QUARTZ = familyBuilder(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get())
            .bricks(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get())
            .chiseled(MDCompatBOPBlocks.CHISELED_ROSE_QUARTZ_BLOCK.block().get())
            .stairs(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_SLAB.block().get())
            .wall(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_WALL.block().get())
            .fence(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.block().get())
            .fenceGate(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.block().get())
            .button(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BUTTON.block().get())
            .pressurePlate(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_PRESSURE_PLATE.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily POLISHED_ROSE_QUARTZ_BRICKS = familyBuilder(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_SLAB.block().get())
            .wall(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_WALL.block().get())
            .generateStonecutterRecipe().getFamily();
    public static final BlockFamily ROSE_QUARTZ_ADORNED_BRICKS = familyBuilder(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get())
            .stairs(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_STAIRS.block().get())
            .slab(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_SLAB.block().get())
            .wall(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_WALL.block().get())
            .fence(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.block().get())
            .fenceGate(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.block().get())
            .generateStonecutterRecipe().getFamily();
}

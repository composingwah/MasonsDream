package masons_dream.registry.compat.BiomesOPlenty;


import biomesoplenty.api.item.BOPItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import masons_dream.Constants;
import masons_dream.services.Services;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings({"SameParameterValue", "unused"})
public final class MDCompatBOPCreativeTabContents {
    private MDCompatBOPCreativeTabContents() {
    }

    static ResourceKey<CreativeModeTab> vanillaTab(String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace(name));
    }
    static ResourceKey<CreativeModeTab> modTab(String modID, String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(modID, name));
    }

    public static final ResourceKey<CreativeModeTab> BUILDING_BLOCKS = vanillaTab("building_blocks");
    public static final ResourceKey<CreativeModeTab> COLORED_BLOCKS = vanillaTab("colored_blocks");
    public static final ResourceKey<CreativeModeTab> NATURAL_BLOCKS = vanillaTab("natural_blocks");
    public static final ResourceKey<CreativeModeTab> FUNCTIONAL_BLOCKS = vanillaTab("functional_blocks");
    public static final ResourceKey<CreativeModeTab> REDSTONE_BLOCKS = vanillaTab("redstone_blocks");
    public static final ResourceKey<CreativeModeTab> TOOLS_UTILITIES = vanillaTab("tools_and_utilities");
    public static final ResourceKey<CreativeModeTab> COMBAT = vanillaTab("combat");
    public static final ResourceKey<CreativeModeTab> FOOD_AND_DRINKS = vanillaTab("food_and_drinks");
    public static final ResourceKey<CreativeModeTab> INGREDIENTS = vanillaTab("ingredients");
    public static final ResourceKey<CreativeModeTab> SPAWN_EGGS = vanillaTab("spawn_eggs");


    public static final ResourceKey<CreativeModeTab> BIOMES_O_PLENTY = modTab(Constants.BOP_ID, "main");


    private static void addBeforeToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.BEFORE, anchor, entries);
    }
    private static void addAfterToTab(ResourceKey<CreativeModeTab> tab, Supplier<ItemStack> anchor, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.AFTER, anchor, entries.reversed());
    }
    private static void addToStartOfTab(ResourceKey<CreativeModeTab> tab, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.PREPEND, () -> new ItemStack(Items.STONE), entries.reversed());
    }
    private static void addToEndOfTab(ResourceKey<CreativeModeTab> tab, List<? extends RegistryHandle<? extends ItemLike>> entries) {
        Services.REGISTRY.addHandlesToCreativeTab(tab, IRegistryHelper.TabInsertion.APPEND, () -> new ItemStack(Items.STONE), entries);
    }

    public static void modifyTabs() {

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_WHITE_SANDSTONE), List.of(
                MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_WHITE_SANDSTONE_SLAB), List.of(
                MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_WALL.item(),
                MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_PRESSURE_PLATE.item(),
                MDCompatBOPBlocks.CUT_WHITE_SANDSTONE_BUTTON.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.SMOOTH_WHITE_SANDSTONE_SLAB), List.of(
                MDCompatBOPBlocks.SMOOTH_WHITE_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(BOPItems.WHITE_SANDSTONE_WALL), List.of(
                MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.item(),
                MDCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_BRICKS.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_BRICK_STAIRS.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_BRICK_SLAB.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_BRICK_WALL.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.item(),
                MDCompatBOPBlocks.CRACKED_WHITE_SANDSTONE_TILES.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_STAIRS.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_SLAB.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_WALL.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.item(),
                MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_ORANGE_SANDSTONE), List.of(
                MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_ORANGE_SANDSTONE_SLAB), List.of(
                MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_WALL.item(),
                MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_PRESSURE_PLATE.item(),
                MDCompatBOPBlocks.CUT_ORANGE_SANDSTONE_BUTTON.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.SMOOTH_ORANGE_SANDSTONE_SLAB), List.of(
                MDCompatBOPBlocks.SMOOTH_ORANGE_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(BOPItems.ORANGE_SANDSTONE_WALL), List.of(
                MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.item(),
                MDCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_BRICKS.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_STAIRS.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_SLAB.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICK_WALL.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.item(),
                MDCompatBOPBlocks.CRACKED_ORANGE_SANDSTONE_TILES.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_STAIRS.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_SLAB.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_WALL.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.item(),
                MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_BLACK_SANDSTONE), List.of(
                MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CUT_BLACK_SANDSTONE_SLAB), List.of(
                MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_WALL.item(),
                MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_PRESSURE_PLATE.item(),
                MDCompatBOPBlocks.CUT_BLACK_SANDSTONE_BUTTON.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.SMOOTH_BLACK_SANDSTONE_SLAB), List.of(
                MDCompatBOPBlocks.SMOOTH_BLACK_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.BLACK_SANDSTONE_WALL), List.of(
                MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.item(),
                MDCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_BRICKS.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_BRICK_STAIRS.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_BRICK_SLAB.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_BRICK_WALL.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.item(),
                MDCompatBOPBlocks.CRACKED_BLACK_SANDSTONE_TILES.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_STAIRS.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_SLAB.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_WALL.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.item(),
                MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.POLISHED_SPHALERITE_WALL), List.of(
                MDCompatBOPBlocks.POLISHED_SPHALERITE_PRESSURE_PLATE.item(),
                MDCompatBOPBlocks.POLISHED_SPHALERITE_BUTTON.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CHISELED_SPHALERITE), List.of(
                MDCompatBOPBlocks.SPHALERITE_TILES.item(),
                MDCompatBOPBlocks.SPHALERITE_TILE_STAIRS.item(),
                MDCompatBOPBlocks.SPHALERITE_TILE_SLAB.item(),
                MDCompatBOPBlocks.SPHALERITE_TILE_WALL.item(),
                MDCompatBOPBlocks.SPHALERITE_TILE_FENCE.item(),
                MDCompatBOPBlocks.SPHALERITE_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.POLISHED_ORPIMENT_WALL), List.of(
                MDCompatBOPBlocks.POLISHED_ORPIMENT_PRESSURE_PLATE.item(),
                MDCompatBOPBlocks.POLISHED_ORPIMENT_BUTTON.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.CHISELED_ORPIMENT), List.of(
                MDCompatBOPBlocks.ORPIMENT_TILES.item(),
                MDCompatBOPBlocks.ORPIMENT_TILE_STAIRS.item(),
                MDCompatBOPBlocks.ORPIMENT_TILE_SLAB.item(),
                MDCompatBOPBlocks.ORPIMENT_TILE_WALL.item(),
                MDCompatBOPBlocks.ORPIMENT_TILE_FENCE.item(),
                MDCompatBOPBlocks.ORPIMENT_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BIOMES_O_PLENTY, () -> new ItemStack(BOPItems.ROSE_QUARTZ_BLOCK), List.of(
                MDCompatBOPBlocks.ROSE_QUARTZ_STAIRS.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_SLAB.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_WALL.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_STAIRS.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_SLAB.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_WALL.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_PRESSURE_PLATE.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BUTTON.item(),
                MDCompatBOPBlocks.CHISELED_ROSE_QUARTZ_BLOCK.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_STAIRS.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_SLAB.item(),
                MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICK_WALL.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_STAIRS.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_SLAB.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_WALL.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.item(),
                MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.item()
        ));
    }
}

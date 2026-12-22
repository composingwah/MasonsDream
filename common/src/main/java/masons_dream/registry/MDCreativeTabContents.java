package masons_dream.registry;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPCreativeTabContents;
import masons_dream.registry.compat.DropsBackport.MDCompatDBCreativeTabContents;
import masons_dream.registry.compat.DropsBackport.MDReplacedCreativeTabContents;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSCreativeTabContents;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUCreativeTabContents;
import masons_dream.services.Services;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public final class MDCreativeTabContents {
    private MDCreativeTabContents() {
    }

    @SuppressWarnings({"RedundantIfStatement"})
    public static boolean removeItemsFromTabs() {
        if (MDConfigAccess.biomeStaffDisabled()) return true;
        if (!MDConfigAccess.biomeStaffRequiresCatalyst()) return true;
        return false;
    }

    @SuppressWarnings("RedundantIfStatement")
    public static boolean itemDisabled(ItemStack itemStack) {
        if (MDConfigAccess.biomeStaffDisabled() && (
                itemStack.is(MDItemTags.BIOME_STAFF_ITEM)
        )) return true;
        else if (!MDConfigAccess.biomeStaffRequiresCatalyst() && (
                itemStack.is(MDItemTags.BIOME_CATALYST_ITEM)
        )) return true;
        else if (!MDConfigAccess.generateNSOreVariants() && (
                itemStack.is(MDItemTags.ORES_IN_GROUND_TRAVERTINE))
                || (itemStack.is(MDItemTags.ORES_IN_GROUND_CHERT) && itemStack.getItem().getDescriptionId().contains("masons_dream")
        )) return true;
        else if (!MDConfigAccess.generateRUOreVariants() && (
                itemStack.is(MDItemTags.ORES_IN_GROUND_ARGILLITE)
                        || itemStack.is(MDItemTags.ORES_IN_GROUND_CHALK)
        )) return true;
        else if (!MDConfigAccess.generateMoreOreVariants() && (
                itemStack.is(MDItemTags.ORES_IN_GROUND_ANDESITE)
                        || itemStack.is(MDItemTags.ORES_IN_GROUND_DIORITE)
                        || itemStack.is(MDItemTags.ORES_IN_GROUND_GRANITE)
                        || itemStack.is(MDItemTags.ORES_IN_GROUND_TUFF)
                        || itemStack.is(MDItemTags.ORES_IN_GROUND_BASALT)
                        || itemStack.is(MDItemTags.ORES_IN_GROUND_DRIPSTONE)
                        || itemStack.is(MDItemTags.ORES_IN_GROUND_CALCITE)
        )) return true;
        else if (MDConfigAccess.hideColoredBlocks() && (
                itemStack.is(MDItemTags.COLORED_BLOCK_ADDITIONS)
        )) return true;
        else if (MDConfigAccess.hideGemAndResourceBlocks() && (
                itemStack.is(MDItemTags.GEM_AND_RESOURCE_BLOCK_ADDITIONS)
        )) return true;
        else if (MDConfigAccess.hideSnowAndIceBlocks() && !MDConfigAccess.packedSnowGeneration() && (
                itemStack.is(MDItemTags.SNOW_AND_ICE_BLOCK_ADDITIONS)
        )) return true;
        else if (MDConfigAccess.hideSnowAndIceBlocks() && (
                itemStack.is(MDItemTags.SNOW_AND_ICE_BLOCK_ADDITIONS)
                        && !itemStack.is(MDBlocks.PACKED_SNOW.item().get())
        )) return true;
        else if (MDConfigAccess.hideMossyBlocks() && !MDConfigAccess.mossyStoneGeneration() && (
                itemStack.is(MDItemTags.MOSSY_BLOCK_ADDITIONS)
        )) return true;
        else if (MDConfigAccess.hideMossyBlocks() && (
                itemStack.is(MDItemTags.MOSSY_BLOCK_ADDITIONS)
                        && !itemStack.is(MDItemTags.MOSSY_BASE_STONE)
        )) return true;
        else if (MDConfigAccess.hideFences() && (
                itemStack.is(MDItemTags.FENCE_AND_FENCE_GATE_ADDITIONS)
                )) return true;
        else if (MDConfigAccess.hideButtonsAndPressurePlates() && (
                itemStack.is(MDItemTags.BUTTON_AND_PRESSURE_PLATE_ADDITIONS)
                )) return true;
        return false;
    }

    static ResourceKey<CreativeModeTab> vanillaTab(String name) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.withDefaultNamespace(name));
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

        // Building Blocks

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.STONE_SLAB), List.of(
                MDBlocks.STONE_WALL.item()));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.STONE_BUTTON), List.of(
                MDBlocks.MOSSY_STONE.item(),
                MDBlocks.MOSSY_STONE_STAIRS.item(),
                MDBlocks.MOSSY_STONE_SLAB.item(),
                MDBlocks.MOSSY_STONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_STONE), List.of(
                MDBlocks.SMOOTH_STONE_STAIRS.item()));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_STONE_SLAB), List.of(
                MDBlocks.SMOOTH_STONE_WALL.item(),
                MDBlocks.SMOOTH_STONE_PRESSURE_PLATE.item(),
                MDBlocks.SMOOTH_STONE_BUTTON.item(),
                MDBlocks.MOSSY_SMOOTH_STONE.item(),
                MDBlocks.MOSSY_SMOOTH_STONE_STAIRS.item(),
                MDBlocks.MOSSY_SMOOTH_STONE_SLAB.item(),
                MDBlocks.MOSSY_SMOOTH_STONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.MOSSY_STONE_BRICK_WALL), List.of(
                MDBlocks.STONE_TILES.item(),
                MDBlocks.CRACKED_STONE_TILES.item(),
                MDBlocks.STONE_TILE_STAIRS.item(),
                MDBlocks.STONE_TILE_SLAB.item(),
                MDBlocks.STONE_TILE_WALL.item(),
                MDBlocks.STONE_TILE_FENCE.item(),
                MDBlocks.STONE_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_STONE_TILES.item(),
                MDBlocks.MOSSY_STONE_TILE_STAIRS.item(),
                MDBlocks.MOSSY_STONE_TILE_SLAB.item(),
                MDBlocks.MOSSY_STONE_TILE_WALL.item(),
                MDBlocks.MOSSY_STONE_TILE_FENCE.item(),
                MDBlocks.MOSSY_STONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.GRANITE_WALL), List.of(
                MDBlocks.MOSSY_GRANITE.item(),
                MDBlocks.MOSSY_GRANITE_STAIRS.item(),
                MDBlocks.MOSSY_GRANITE_SLAB.item(),
                MDBlocks.MOSSY_GRANITE_WALL.item(),
                MDBlocks.COBBLED_GRANITE.item(),
                MDBlocks.COBBLED_GRANITE_STAIRS.item(),
                MDBlocks.COBBLED_GRANITE_SLAB.item(),
                MDBlocks.COBBLED_GRANITE_WALL.item(),
                MDBlocks.MOSSY_COBBLED_GRANITE.item(),
                MDBlocks.MOSSY_COBBLED_GRANITE_STAIRS.item(),
                MDBlocks.MOSSY_COBBLED_GRANITE_SLAB.item(),
                MDBlocks.MOSSY_COBBLED_GRANITE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_GRANITE_SLAB), List.of(
                MDBlocks.POLISHED_GRANITE_WALL.item(),
                MDBlocks.POLISHED_GRANITE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_GRANITE_BUTTON.item(),
                MDBlocks.MOSSY_POLISHED_GRANITE.item(),
                MDBlocks.MOSSY_POLISHED_GRANITE_STAIRS.item(),
                MDBlocks.MOSSY_POLISHED_GRANITE_SLAB.item(),
                MDBlocks.MOSSY_POLISHED_GRANITE_WALL.item(),
                MDBlocks.GRANITE_BRICKS.item(),
                MDBlocks.CRACKED_GRANITE_BRICKS.item(),
                MDBlocks.GRANITE_BRICK_STAIRS.item(),
                MDBlocks.GRANITE_BRICK_SLAB.item(),
                MDBlocks.GRANITE_BRICK_WALL.item(),
                MDBlocks.MOSSY_GRANITE_BRICKS.item(),
                MDBlocks.MOSSY_GRANITE_BRICK_STAIRS.item(),
                MDBlocks.MOSSY_GRANITE_BRICK_SLAB.item(),
                MDBlocks.MOSSY_GRANITE_BRICK_WALL.item(),
                MDBlocks.GRANITE_TILES.item(),
                MDBlocks.CRACKED_GRANITE_TILES.item(),
                MDBlocks.GRANITE_TILE_STAIRS.item(),
                MDBlocks.GRANITE_TILE_SLAB.item(),
                MDBlocks.GRANITE_TILE_WALL.item(),
                MDBlocks.GRANITE_TILE_FENCE.item(),
                MDBlocks.GRANITE_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_GRANITE_TILES.item(),
                MDBlocks.MOSSY_GRANITE_TILE_STAIRS.item(),
                MDBlocks.MOSSY_GRANITE_TILE_SLAB.item(),
                MDBlocks.MOSSY_GRANITE_TILE_WALL.item(),
                MDBlocks.MOSSY_GRANITE_TILE_FENCE.item(),
                MDBlocks.MOSSY_GRANITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DIORITE_WALL), List.of(
                MDBlocks.MOSSY_DIORITE.item(),
                MDBlocks.MOSSY_DIORITE_STAIRS.item(),
                MDBlocks.MOSSY_DIORITE_SLAB.item(),
                MDBlocks.MOSSY_DIORITE_WALL.item(),
                MDBlocks.COBBLED_DIORITE.item(),
                MDBlocks.COBBLED_DIORITE_STAIRS.item(),
                MDBlocks.COBBLED_DIORITE_SLAB.item(),
                MDBlocks.COBBLED_DIORITE_WALL.item(),
                MDBlocks.MOSSY_COBBLED_DIORITE.item(),
                MDBlocks.MOSSY_COBBLED_DIORITE_STAIRS.item(),
                MDBlocks.MOSSY_COBBLED_DIORITE_SLAB.item(),
                MDBlocks.MOSSY_COBBLED_DIORITE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_DIORITE_SLAB), List.of(
                MDBlocks.POLISHED_DIORITE_WALL.item(),
                MDBlocks.POLISHED_DIORITE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_DIORITE_BUTTON.item(),
                MDBlocks.MOSSY_POLISHED_DIORITE.item(),
                MDBlocks.MOSSY_POLISHED_DIORITE_STAIRS.item(),
                MDBlocks.MOSSY_POLISHED_DIORITE_SLAB.item(),
                MDBlocks.MOSSY_POLISHED_DIORITE_WALL.item(),
                MDBlocks.DIORITE_BRICKS.item(),
                MDBlocks.CRACKED_DIORITE_BRICKS.item(),
                MDBlocks.DIORITE_BRICK_STAIRS.item(),
                MDBlocks.DIORITE_BRICK_SLAB.item(),
                MDBlocks.DIORITE_BRICK_WALL.item(),
                MDBlocks.MOSSY_DIORITE_BRICKS.item(),
                MDBlocks.MOSSY_DIORITE_BRICK_STAIRS.item(),
                MDBlocks.MOSSY_DIORITE_BRICK_SLAB.item(),
                MDBlocks.MOSSY_DIORITE_BRICK_WALL.item(),
                MDBlocks.DIORITE_TILES.item(),
                MDBlocks.CRACKED_DIORITE_TILES.item(),
                MDBlocks.DIORITE_TILE_STAIRS.item(),
                MDBlocks.DIORITE_TILE_SLAB.item(),
                MDBlocks.DIORITE_TILE_WALL.item(),
                MDBlocks.DIORITE_TILE_FENCE.item(),
                MDBlocks.DIORITE_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_DIORITE_TILES.item(),
                MDBlocks.MOSSY_DIORITE_TILE_STAIRS.item(),
                MDBlocks.MOSSY_DIORITE_TILE_SLAB.item(),
                MDBlocks.MOSSY_DIORITE_TILE_WALL.item(),
                MDBlocks.MOSSY_DIORITE_TILE_FENCE.item(),
                MDBlocks.MOSSY_DIORITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.ANDESITE_WALL), List.of(
                MDBlocks.MOSSY_ANDESITE.item(),
                MDBlocks.MOSSY_ANDESITE_STAIRS.item(),
                MDBlocks.MOSSY_ANDESITE_SLAB.item(),
                MDBlocks.MOSSY_ANDESITE_WALL.item(),
                MDBlocks.COBBLED_ANDESITE.item(),
                MDBlocks.COBBLED_ANDESITE_STAIRS.item(),
                MDBlocks.COBBLED_ANDESITE_SLAB.item(),
                MDBlocks.COBBLED_ANDESITE_WALL.item(),
                MDBlocks.MOSSY_COBBLED_ANDESITE.item(),
                MDBlocks.MOSSY_COBBLED_ANDESITE_STAIRS.item(),
                MDBlocks.MOSSY_COBBLED_ANDESITE_SLAB.item(),
                MDBlocks.MOSSY_COBBLED_ANDESITE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_ANDESITE_SLAB), List.of(
                MDBlocks.POLISHED_ANDESITE_WALL.item(),
                MDBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_ANDESITE_BUTTON.item(),
                MDBlocks.MOSSY_POLISHED_ANDESITE.item(),
                MDBlocks.MOSSY_POLISHED_ANDESITE_STAIRS.item(),
                MDBlocks.MOSSY_POLISHED_ANDESITE_SLAB.item(),
                MDBlocks.MOSSY_POLISHED_ANDESITE_WALL.item(),
                MDBlocks.ANDESITE_BRICKS.item(),
                MDBlocks.CRACKED_ANDESITE_BRICKS.item(),
                MDBlocks.ANDESITE_BRICK_STAIRS.item(),
                MDBlocks.ANDESITE_BRICK_SLAB.item(),
                MDBlocks.ANDESITE_BRICK_WALL.item(),
                MDBlocks.MOSSY_ANDESITE_BRICKS.item(),
                MDBlocks.MOSSY_ANDESITE_BRICK_STAIRS.item(),
                MDBlocks.MOSSY_ANDESITE_BRICK_SLAB.item(),
                MDBlocks.MOSSY_ANDESITE_BRICK_WALL.item(),
                MDBlocks.ANDESITE_TILES.item(),
                MDBlocks.CRACKED_ANDESITE_TILES.item(),
                MDBlocks.ANDESITE_TILE_STAIRS.item(),
                MDBlocks.ANDESITE_TILE_SLAB.item(),
                MDBlocks.ANDESITE_TILE_WALL.item(),
                MDBlocks.ANDESITE_TILE_FENCE.item(),
                MDBlocks.ANDESITE_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_ANDESITE_TILES.item(),
                MDBlocks.MOSSY_ANDESITE_TILE_STAIRS.item(),
                MDBlocks.MOSSY_ANDESITE_TILE_SLAB.item(),
                MDBlocks.MOSSY_ANDESITE_TILE_WALL.item(),
                MDBlocks.MOSSY_ANDESITE_TILE_FENCE.item(),
                MDBlocks.MOSSY_ANDESITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DEEPSLATE), List.of(
                MDBlocks.DEEPSLATE_STAIRS.item(),
                MDBlocks.DEEPSLATE_SLAB.item(),
                MDBlocks.DEEPSLATE_WALL.item(),
                MDBlocks.MOSSY_DEEPSLATE.item(),
                MDBlocks.MOSSY_DEEPSLATE_STAIRS.item(),
                MDBlocks.MOSSY_DEEPSLATE_SLAB.item(),
                MDBlocks.MOSSY_DEEPSLATE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.COBBLED_DEEPSLATE_WALL), List.of(
                MDBlocks.MOSSY_COBBLED_DEEPSLATE.item(),
                MDBlocks.MOSSY_COBBLED_DEEPSLATE_STAIRS.item(),
                MDBlocks.MOSSY_COBBLED_DEEPSLATE_SLAB.item(),
                MDBlocks.MOSSY_COBBLED_DEEPSLATE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_DEEPSLATE_WALL), List.of(
                MDBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_DEEPSLATE_BUTTON.item(),
                MDBlocks.MOSSY_POLISHED_DEEPSLATE.item(),
                MDBlocks.MOSSY_POLISHED_DEEPSLATE_STAIRS.item(),
                MDBlocks.MOSSY_POLISHED_DEEPSLATE_SLAB.item(),
                MDBlocks.MOSSY_POLISHED_DEEPSLATE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_BRICK_WALL), List.of(
                MDBlocks.MOSSY_DEEPSLATE_BRICKS.item(),
                MDBlocks.MOSSY_DEEPSLATE_BRICK_STAIRS.item(),
                MDBlocks.MOSSY_DEEPSLATE_BRICK_SLAB.item(),
                MDBlocks.MOSSY_DEEPSLATE_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_TILE_WALL), List.of(
                MDBlocks.DEEPSLATE_TILE_FENCE.item(),
                MDBlocks.DEEPSLATE_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_DEEPSLATE_TILES.item(),
                MDBlocks.MOSSY_DEEPSLATE_TILE_STAIRS.item(),
                MDBlocks.MOSSY_DEEPSLATE_TILE_SLAB.item(),
                MDBlocks.MOSSY_DEEPSLATE_TILE_WALL.item(),
                MDBlocks.MOSSY_DEEPSLATE_TILE_FENCE.item(),
                MDBlocks.MOSSY_DEEPSLATE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CHISELED_TUFF), List.of(
                MDBlocks.MOSSY_TUFF.item(),
                MDBlocks.MOSSY_TUFF_STAIRS.item(),
                MDBlocks.MOSSY_TUFF_SLAB.item(),
                MDBlocks.MOSSY_TUFF_WALL.item(),
                MDBlocks.COBBLED_TUFF.item(),
                MDBlocks.COBBLED_TUFF_STAIRS.item(),
                MDBlocks.COBBLED_TUFF_SLAB.item(),
                MDBlocks.COBBLED_TUFF_WALL.item(),
                MDBlocks.MOSSY_COBBLED_TUFF.item(),
                MDBlocks.MOSSY_COBBLED_TUFF_STAIRS.item(),
                MDBlocks.MOSSY_COBBLED_TUFF_SLAB.item(),
                MDBlocks.MOSSY_COBBLED_TUFF_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_TUFF_WALL), List.of(
                MDBlocks.POLISHED_TUFF_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_TUFF_BUTTON.item(),
                MDBlocks.MOSSY_POLISHED_TUFF.item(),
                MDBlocks.MOSSY_POLISHED_TUFF_STAIRS.item(),
                MDBlocks.MOSSY_POLISHED_TUFF_SLAB.item(),
                MDBlocks.MOSSY_POLISHED_TUFF_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CHISELED_TUFF_BRICKS), List.of(
                MDBlocks.MOSSY_TUFF_BRICKS.item(),
                MDBlocks.MOSSY_TUFF_BRICK_STAIRS.item(),
                MDBlocks.MOSSY_TUFF_BRICK_SLAB.item(),
                MDBlocks.MOSSY_TUFF_BRICK_WALL.item(),
                MDBlocks.TUFF_TILES.item(),
                MDBlocks.CRACKED_TUFF_TILES.item(),
                MDBlocks.TUFF_TILE_STAIRS.item(),
                MDBlocks.TUFF_TILE_SLAB.item(),
                MDBlocks.TUFF_TILE_WALL.item(),
                MDBlocks.TUFF_TILE_FENCE.item(),
                MDBlocks.TUFF_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_TUFF_TILES.item(),
                MDBlocks.MOSSY_TUFF_TILE_STAIRS.item(),
                MDBlocks.MOSSY_TUFF_TILE_SLAB.item(),
                MDBlocks.MOSSY_TUFF_TILE_WALL.item(),
                MDBlocks.MOSSY_TUFF_TILE_FENCE.item(),
                MDBlocks.MOSSY_TUFF_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.BRICKS), List.of(
                () -> new ItemStack(Items.CALCITE),
                () -> new ItemStack(Items.DRIPSTONE_BLOCK)
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CALCITE), List.of(
                MDBlocks.CALCITE_STAIRS.item(),
                MDBlocks.CALCITE_SLAB.item(),
                MDBlocks.CALCITE_WALL.item(),
                MDBlocks.MOSSY_CALCITE.item(),
                MDBlocks.MOSSY_CALCITE_STAIRS.item(),
                MDBlocks.MOSSY_CALCITE_SLAB.item(),
                MDBlocks.MOSSY_CALCITE_WALL.item(),
                MDBlocks.COBBLED_CALCITE.item(),
                MDBlocks.COBBLED_CALCITE_STAIRS.item(),
                MDBlocks.COBBLED_CALCITE_SLAB.item(),
                MDBlocks.COBBLED_CALCITE_WALL.item(),
                MDBlocks.MOSSY_COBBLED_CALCITE.item(),
                MDBlocks.MOSSY_COBBLED_CALCITE_STAIRS.item(),
                MDBlocks.MOSSY_COBBLED_CALCITE_SLAB.item(),
                MDBlocks.MOSSY_COBBLED_CALCITE_WALL.item(),
                MDBlocks.POLISHED_CALCITE.item(),
                MDBlocks.POLISHED_CALCITE_STAIRS.item(),
                MDBlocks.POLISHED_CALCITE_SLAB.item(),
                MDBlocks.POLISHED_CALCITE_WALL.item(),
                MDBlocks.POLISHED_CALCITE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_CALCITE_BUTTON.item(),
                MDBlocks.MOSSY_POLISHED_CALCITE.item(),
                MDBlocks.MOSSY_POLISHED_CALCITE_STAIRS.item(),
                MDBlocks.MOSSY_POLISHED_CALCITE_SLAB.item(),
                MDBlocks.MOSSY_POLISHED_CALCITE_WALL.item(),
                MDBlocks.CALCITE_BRICKS.item(),
                MDBlocks.CRACKED_CALCITE_BRICKS.item(),
                MDBlocks.CALCITE_BRICK_STAIRS.item(),
                MDBlocks.CALCITE_BRICK_SLAB.item(),
                MDBlocks.CALCITE_BRICK_WALL.item(),
                MDBlocks.MOSSY_CALCITE_BRICKS.item(),
                MDBlocks.MOSSY_CALCITE_BRICK_STAIRS.item(),
                MDBlocks.MOSSY_CALCITE_BRICK_SLAB.item(),
                MDBlocks.MOSSY_CALCITE_BRICK_WALL.item(),
                MDBlocks.CALCITE_TILES.item(),
                MDBlocks.CRACKED_CALCITE_TILES.item(),
                MDBlocks.CALCITE_TILE_STAIRS.item(),
                MDBlocks.CALCITE_TILE_SLAB.item(),
                MDBlocks.CALCITE_TILE_WALL.item(),
                MDBlocks.CALCITE_TILE_FENCE.item(),
                MDBlocks.CALCITE_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_CALCITE_TILES.item(),
                MDBlocks.MOSSY_CALCITE_TILE_STAIRS.item(),
                MDBlocks.MOSSY_CALCITE_TILE_SLAB.item(),
                MDBlocks.MOSSY_CALCITE_TILE_WALL.item(),
                MDBlocks.MOSSY_CALCITE_TILE_FENCE.item(),
                MDBlocks.MOSSY_CALCITE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DRIPSTONE_BLOCK), List.of(
                MDBlocks.DRIPSTONE_STAIRS.item(),
                MDBlocks.DRIPSTONE_SLAB.item(),
                MDBlocks.DRIPSTONE_WALL.item(),
                MDBlocks.MOSSY_DRIPSTONE_BLOCK.item(),
                MDBlocks.MOSSY_DRIPSTONE_STAIRS.item(),
                MDBlocks.MOSSY_DRIPSTONE_SLAB.item(),
                MDBlocks.MOSSY_DRIPSTONE_WALL.item(),
                MDBlocks.COBBLED_DRIPSTONE.item(),
                MDBlocks.COBBLED_DRIPSTONE_STAIRS.item(),
                MDBlocks.COBBLED_DRIPSTONE_SLAB.item(),
                MDBlocks.COBBLED_DRIPSTONE_WALL.item(),
                MDBlocks.MOSSY_COBBLED_DRIPSTONE.item(),
                MDBlocks.MOSSY_COBBLED_DRIPSTONE_STAIRS.item(),
                MDBlocks.MOSSY_COBBLED_DRIPSTONE_SLAB.item(),
                MDBlocks.MOSSY_COBBLED_DRIPSTONE_WALL.item(),
                MDBlocks.POLISHED_DRIPSTONE.item(),
                MDBlocks.POLISHED_DRIPSTONE_STAIRS.item(),
                MDBlocks.POLISHED_DRIPSTONE_SLAB.item(),
                MDBlocks.POLISHED_DRIPSTONE_WALL.item(),
                MDBlocks.POLISHED_DRIPSTONE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_DRIPSTONE_BUTTON.item(),
                MDBlocks.MOSSY_POLISHED_DRIPSTONE.item(),
                MDBlocks.MOSSY_POLISHED_DRIPSTONE_STAIRS.item(),
                MDBlocks.MOSSY_POLISHED_DRIPSTONE_SLAB.item(),
                MDBlocks.MOSSY_POLISHED_DRIPSTONE_WALL.item(),
                MDBlocks.DRIPSTONE_BRICKS.item(),
                MDBlocks.CRACKED_DRIPSTONE_BRICKS.item(),
                MDBlocks.DRIPSTONE_BRICK_STAIRS.item(),
                MDBlocks.DRIPSTONE_BRICK_SLAB.item(),
                MDBlocks.DRIPSTONE_BRICK_WALL.item(),
                MDBlocks.MOSSY_DRIPSTONE_BRICKS.item(),
                MDBlocks.MOSSY_DRIPSTONE_BRICK_STAIRS.item(),
                MDBlocks.MOSSY_DRIPSTONE_BRICK_SLAB.item(),
                MDBlocks.MOSSY_DRIPSTONE_BRICK_WALL.item(),
                MDBlocks.DRIPSTONE_TILES.item(),
                MDBlocks.CRACKED_DRIPSTONE_TILES.item(),
                MDBlocks.DRIPSTONE_TILE_STAIRS.item(),
                MDBlocks.DRIPSTONE_TILE_SLAB.item(),
                MDBlocks.DRIPSTONE_TILE_WALL.item(),
                MDBlocks.DRIPSTONE_TILE_FENCE.item(),
                MDBlocks.DRIPSTONE_TILE_FENCE_GATE.item(),
                MDBlocks.MOSSY_DRIPSTONE_TILES.item(),
                MDBlocks.MOSSY_DRIPSTONE_TILE_STAIRS.item(),
                MDBlocks.MOSSY_DRIPSTONE_TILE_SLAB.item(),
                MDBlocks.MOSSY_DRIPSTONE_TILE_WALL.item(),
                MDBlocks.MOSSY_DRIPSTONE_TILE_FENCE.item(),
                MDBlocks.MOSSY_DRIPSTONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BRICKS), List.of(
                MDBlocks.BRICK_FENCE.item(),
                MDBlocks.BRICK_FENCE_GATE.item(),
                MDBlocks.PRIDE_BRICKS.item(),
                MDBlocks.PRIDE_BRICK_STAIRS.item(),
                MDBlocks.PRIDE_BRICK_SLAB.item(),
                MDBlocks.PRIDE_BRICK_WALL.item(),
                MDBlocks.PRIDE_BRICK_FENCE.item(),
                MDBlocks.PRIDE_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PACKED_MUD), List.of(
                MDBlocks.PACKED_MUD_STAIRS.item(),
                MDBlocks.PACKED_MUD_SLAB.item(),
                MDBlocks.PACKED_MUD_WALL.item(),
                MDBlocks.FIRED_MUD_BLOCK.item(),
                MDBlocks.FIRED_MUD_STAIRS.item(),
                MDBlocks.FIRED_MUD_SLAB.item(),
                MDBlocks.FIRED_MUD_WALL.item(),
                MDBlocks.FIRED_MUD_PRESSURE_PLATE.item(),
                MDBlocks.FIRED_MUD_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.MUD_BRICK_WALL), List.of(
                MDBlocks.MUD_TILES.item(),
                MDBlocks.MUD_TILE_STAIRS.item(),
                MDBlocks.MUD_TILE_SLAB.item(),
                MDBlocks.MUD_TILE_WALL.item(),
                MDBlocks.MUD_TILE_FENCE.item(),
                MDBlocks.MUD_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.RESIN_BRICKS), List.of(
                () -> new ItemStack(Items.RESIN_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RESIN_BLOCK), List.of(
                MDBlocks.RESIN_STAIRS.item(),
                MDBlocks.RESIN_STAIRS.item(),
                MDBlocks.RESIN_WALL.item(),
                MDBlocks.HARDENED_RESIN_BLOCK.item(),
                MDBlocks.HARDENED_RESIN_STAIRS.item(),
                MDBlocks.HARDENED_RESIN_SLAB.item(),
                MDBlocks.HARDENED_RESIN_WALL.item(),
                MDBlocks.HARDENED_RESIN_FENCE.item(),
                MDBlocks.HARDENED_RESIN_FENCE_GATE.item(),
                MDBlocks.HARDENED_RESIN_PRESSURE_PLATE.item(),
                MDBlocks.HARDENED_RESIN_BUTTON.item(),
                MDBlocks.HARDENED_RESIN_BRICKS.item(),
                MDBlocks.HARDENED_RESIN_BRICK_STAIRS.item(),
                MDBlocks.HARDENED_RESIN_BRICK_SLAB.item(),
                MDBlocks.HARDENED_RESIN_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RESIN_BRICK_SLAB), List.of(
                MDBlocks.RESIN_BRICK_FENCE.item(),
                MDBlocks.RESIN_BRICK_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_SANDSTONE_SLAB), List.of(
                MDBlocks.SMOOTH_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_SANDSTONE), List.of(
                MDBlocks.CUT_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_STANDSTONE_SLAB), List.of(
                MDBlocks.CUT_SANDSTONE_WALL.item(),
                MDBlocks.CUT_SANDSTONE_PRESSURE_PLATE.item(),
                MDBlocks.CUT_SANDSTONE_BUTTON.item(),
                MDBlocks.SANDSTONE_BRICKS.item(),
                MDBlocks.CRACKED_SANDSTONE_BRICKS.item(),
                MDBlocks.SANDSTONE_BRICK_STAIRS.item(),
                MDBlocks.SANDSTONE_BRICK_SLAB.item(),
                MDBlocks.SANDSTONE_BRICK_WALL.item(),
                MDBlocks.SANDSTONE_TILES.item(),
                MDBlocks.CRACKED_SANDSTONE_TILES.item(),
                MDBlocks.SANDSTONE_TILE_STAIRS.item(),
                MDBlocks.SANDSTONE_TILE_SLAB.item(),
                MDBlocks.SANDSTONE_TILE_WALL.item(),
                MDBlocks.SANDSTONE_TILE_FENCE.item(),
                MDBlocks.SANDSTONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_RED_SANDSTONE_SLAB), List.of(
                MDBlocks.SMOOTH_RED_SANDSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_RED_SANDSTONE), List.of(
                MDBlocks.CUT_RED_SANDSTONE_STAIRS.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CUT_RED_SANDSTONE_SLAB), List.of(
                MDBlocks.CUT_RED_SANDSTONE_WALL.item(),
                MDBlocks.CUT_RED_SANDSTONE_PRESSURE_PLATE.item(),
                MDBlocks.CUT_RED_SANDSTONE_BUTTON.item(),
                MDBlocks.RED_SANDSTONE_BRICKS.item(),
                MDBlocks.CRACKED_RED_SANDSTONE_BRICKS.item(),
                MDBlocks.RED_SANDSTONE_BRICK_STAIRS.item(),
                MDBlocks.RED_SANDSTONE_BRICK_SLAB.item(),
                MDBlocks.RED_SANDSTONE_BRICK_WALL.item(),
                MDBlocks.RED_SANDSTONE_TILES.item(),
                MDBlocks.CRACKED_RED_SANDSTONE_TILES.item(),
                MDBlocks.RED_SANDSTONE_TILE_STAIRS.item(),
                MDBlocks.RED_SANDSTONE_TILE_SLAB.item(),
                MDBlocks.RED_SANDSTONE_TILE_WALL.item(),
                MDBlocks.RED_SANDSTONE_TILE_FENCE.item(),
                MDBlocks.RED_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.SEA_LANTERN), List.of(
                () -> new ItemStack(Items.PACKED_ICE),
                () -> new ItemStack(Items.BLUE_ICE),
                () -> new ItemStack(Items.SNOW_BLOCK)
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PACKED_ICE), List.of(
                MDBlocks.PACKED_ICE_STAIRS.item(),
                MDBlocks.PACKED_ICE_SLAB.item(),
                MDBlocks.PACKED_ICE_WALL.item(),
                MDBlocks.CUT_PACKED_ICE.item(),
                MDBlocks.CUT_PACKED_ICE_STAIRS.item(),
                MDBlocks.CUT_PACKED_ICE_SLAB.item(),
                MDBlocks.CUT_PACKED_ICE_WALL.item(),
                MDBlocks.PACKED_ICE_BRICKS.item(),
                MDBlocks.PACKED_ICE_BRICK_STAIRS.item(),
                MDBlocks.PACKED_ICE_BRICK_SLAB.item(),
                MDBlocks.PACKED_ICE_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BLUE_ICE), List.of(
                MDBlocks.BLUE_ICE_STAIRS.item(),
                MDBlocks.BLUE_ICE_SLAB.item(),
                MDBlocks.BLUE_ICE_WALL.item(),
                MDBlocks.CUT_BLUE_ICE.item(),
                MDBlocks.CUT_BLUE_ICE_STAIRS.item(),
                MDBlocks.CUT_BLUE_ICE_SLAB.item(),
                MDBlocks.CUT_BLUE_ICE_WALL.item(),
                MDBlocks.BLUE_ICE_BRICKS.item(),
                MDBlocks.BLUE_ICE_BRICK_STAIRS.item(),
                MDBlocks.BLUE_ICE_BRICK_SLAB.item(),
                MDBlocks.BLUE_ICE_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SNOW_BLOCK), List.of(
                MDBlocks.SNOW_STAIRS.item(),
                MDBlocks.SNOW_SLAB.item(),
                MDBlocks.SNOW_WALL.item(),
                MDBlocks.PACKED_SNOW.item(),
                MDBlocks.PACKED_SNOW_STAIRS.item(),
                MDBlocks.PACKED_SNOW_SLAB.item(),
                MDBlocks.PACKED_SNOW_WALL.item(),
                MDBlocks.CUT_PACKED_SNOW.item(),
                MDBlocks.CUT_PACKED_SNOW_STAIRS.item(),
                MDBlocks.CUT_PACKED_SNOW_SLAB.item(),
                MDBlocks.CUT_PACKED_SNOW_WALL.item(),
                MDBlocks.PACKED_SNOW_BRICKS.item(),
                MDBlocks.PACKED_SNOW_BRICK_STAIRS.item(),
                MDBlocks.PACKED_SNOW_BRICK_SLAB.item(),
                MDBlocks.PACKED_SNOW_BRICK_WALL.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PRISMARINE_WALL), List.of(
                MDBlocks.POLISHED_PRISMARINE.item(),
                MDBlocks.POLISHED_PRISMARINE_STAIRS.item(),
                MDBlocks.POLISHED_PRISMARINE_SLAB.item(),
                MDBlocks.POLISHED_PRISMARINE_WALL.item(),
                MDBlocks.POLISHED_PRISMARINE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_PRISMARINE_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PRISMARINE_BRICK_SLAB), List.of(
                MDBlocks.PRISMARINE_BRICK_WALL.item(),
                MDBlocks.PRISMARINE_TILES.item(),
                MDBlocks.CRACKED_PRISMARINE_TILES.item(),
                MDBlocks.PRISMARINE_TILE_STAIRS.item(),
                MDBlocks.PRISMARINE_TILE_SLAB.item(),
                MDBlocks.PRISMARINE_TILE_WALL.item(),
                MDBlocks.PRISMARINE_TILE_FENCE.item(),
                MDBlocks.PRISMARINE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DARK_PRISMARINE_SLAB), List.of(
                MDBlocks.DARK_PRISMARINE_WALL.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.AFTER, () -> new ItemStack(Items.NETHERRACK), List.of(
                () -> new ItemStack(Items.GLOWSTONE),
                () -> new ItemStack(Items.MAGMA_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.NETHERRACK), List.of(
                MDBlocks.NETHERRACK_STAIRS.item(),
                MDBlocks.NETHERRACK_SLAB.item(),
                MDBlocks.NETHERRACK_WALL.item(),
                MDBlocks.POLISHED_NETHERRACK.item(),
                MDBlocks.POLISHED_NETHERRACK_STAIRS.item(),
                MDBlocks.POLISHED_NETHERRACK_SLAB.item(),
                MDBlocks.POLISHED_NETHERRACK_WALL.item(),
                MDBlocks.POLISHED_NETHERRACK_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_NETHERRACK_BUTTON.item(),
                MDBlocks.NETHERRACK_BRICKS.item(),
                MDBlocks.NETHERRACK_BRICK_STAIRS.item(),
                MDBlocks.NETHERRACK_BRICK_SLAB.item(),
                MDBlocks.NETHERRACK_BRICK_WALL.item(),
                MDBlocks.NETHERRACK_TILES.item(),
                MDBlocks.NETHERRACK_TILE_STAIRS.item(),
                MDBlocks.NETHERRACK_TILE_SLAB.item(),
                MDBlocks.NETHERRACK_TILE_WALL.item(),
                MDBlocks.NETHERRACK_TILE_FENCE.item(),
                MDBlocks.NETHERRACK_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.MAGMA_BLOCK), List.of(
                MDBlocks.MAGMA_STAIRS.item(),
                MDBlocks.MAGMA_SLAB.item(),
                MDBlocks.MAGMA_WALL.item(),
                MDBlocks.POLISHED_MAGMA_BLOCK.item(),
                MDBlocks.POLISHED_MAGMA_STAIRS.item(),
                MDBlocks.POLISHED_MAGMA_SLAB.item(),
                MDBlocks.POLISHED_MAGMA_WALL.item(),
                MDBlocks.MAGMA_BRICKS.item(),
                MDBlocks.MAGMA_BRICK_STAIRS.item(),
                MDBlocks.MAGMA_BRICK_SLAB.item(),
                MDBlocks.MAGMA_BRICK_WALL.item(),
                MDBlocks.MAGMA_TILES.item(),
                MDBlocks.MAGMA_TILE_STAIRS.item(),
                MDBlocks.MAGMA_TILE_SLAB.item(),
                MDBlocks.MAGMA_TILE_WALL.item(),
                MDBlocks.MAGMA_TILE_FENCE.item(),
                MDBlocks.MAGMA_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.GLOWSTONE), List.of(
                MDBlocks.GLOWSTONE_STAIRS.item(),
                MDBlocks.GLOWSTONE_SLAB.item(),
                MDBlocks.GLOWSTONE_WALL.item(),
                MDBlocks.POLISHED_GLOWSTONE.item(),
                MDBlocks.POLISHED_GLOWSTONE_STAIRS.item(),
                MDBlocks.POLISHED_GLOWSTONE_SLAB.item(),
                MDBlocks.POLISHED_GLOWSTONE_WALL.item(),
                MDBlocks.POLISHED_GLOWSTONE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_GLOWSTONE_BUTTON.item(),
                MDBlocks.GLOWSTONE_BRICKS.item(),
                MDBlocks.GLOWSTONE_BRICK_STAIRS.item(),
                MDBlocks.GLOWSTONE_BRICK_SLAB.item(),
                MDBlocks.GLOWSTONE_BRICK_WALL.item(),
                MDBlocks.GLOWSTONE_TILES.item(),
                MDBlocks.GLOWSTONE_TILE_STAIRS.item(),
                MDBlocks.GLOWSTONE_TILE_SLAB.item(),
                MDBlocks.GLOWSTONE_TILE_WALL.item(),
                MDBlocks.GLOWSTONE_TILE_FENCE.item(),
                MDBlocks.GLOWSTONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.NETHER_BRICK_FENCE), List.of(
                MDBlocks.NETHER_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RED_NETHER_BRICK_WALL), List.of(
                MDBlocks.RED_NETHER_BRICK_FENCE.item(),
                MDBlocks.RED_NETHER_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BASALT), List.of(
                MDBlocks.BASALT_STAIRS.item(),
                MDBlocks.BASALT_SLAB.item(),
                MDBlocks.BASALT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_BASALT), List.of(
                MDBlocks.SMOOTH_BASALT_STAIRS.item(),
                MDBlocks.SMOOTH_BASALT_SLAB.item(),
                MDBlocks.SMOOTH_BASALT_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_BASALT), List.of(
                MDBlocks.POLISHED_BASALT_STAIRS.item(),
                MDBlocks.POLISHED_BASALT_SLAB.item(),
                MDBlocks.POLISHED_BASALT_WALL.item(),
                MDBlocks.POLISHED_BASALT_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_BASALT_BUTTON.item(),
                MDBlocks.BASALT_BRICKS.item(),
                MDBlocks.CRACKED_BASALT_BRICKS.item(),
                MDBlocks.BASALT_BRICK_STAIRS.item(),
                MDBlocks.BASALT_BRICK_SLAB.item(),
                MDBlocks.BASALT_BRICK_WALL.item(),
                MDBlocks.BASALT_TILES.item(),
                MDBlocks.CRACKED_BASALT_TILES.item(),
                MDBlocks.BASALT_TILE_STAIRS.item(),
                MDBlocks.BASALT_TILE_SLAB.item(),
                MDBlocks.BASALT_TILE_WALL.item(),
                MDBlocks.BASALT_TILE_FENCE.item(),
                MDBlocks.BASALT_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.GILDED_BLACKSTONE), List.of(
                MDBlocks.GILDED_BLACKSTONE_STAIRS.item(),
                MDBlocks.GILDED_BLACKSTONE_SLAB.item(),
                MDBlocks.GILDED_BLACKSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_BLACKSTONE_BUTTON), List.of(
                MDBlocks.CHISELED_POLISHED_GILDED_BLACKSTONE.item(),
                MDBlocks.POLISHED_GILDED_BLACKSTONE.item(),
                MDBlocks.POLISHED_GILDED_BLACKSTONE_STAIRS.item(),
                MDBlocks.POLISHED_GILDED_BLACKSTONE_SLAB.item(),
                MDBlocks.POLISHED_GILDED_BLACKSTONE_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.POLISHED_BLACKSTONE_BRICK_WALL), List.of(
                MDBlocks.GILDED_BLACKSTONE_BRICKS.item(),
                MDBlocks.GILDED_BLACKSTONE_BRICK_STAIRS.item(),
                MDBlocks.GILDED_BLACKSTONE_BRICK_SLAB.item(),
                MDBlocks.GILDED_BLACKSTONE_BRICK_WALL.item(),
                MDBlocks.BLACKSTONE_TILES.item(),
                MDBlocks.CRACKED_BLACKSTONE_TILES.item(),
                MDBlocks.BLACKSTONE_TILE_STAIRS.item(),
                MDBlocks.BLACKSTONE_TILE_SLAB.item(),
                MDBlocks.BLACKSTONE_TILE_WALL.item(),
                MDBlocks.BLACKSTONE_TILE_FENCE.item(),
                MDBlocks.BLACKSTONE_TILE_FENCE_GATE.item(),
                MDBlocks.GILDED_BLACKSTONE_TILES.item(),
                MDBlocks.GILDED_BLACKSTONE_TILE_STAIRS.item(),
                MDBlocks.GILDED_BLACKSTONE_TILE_SLAB.item(),
                MDBlocks.GILDED_BLACKSTONE_TILE_WALL.item(),
                MDBlocks.GILDED_BLACKSTONE_TILE_FENCE.item(),
                MDBlocks.GILDED_BLACKSTONE_TILE_FENCE_GATE.item()
        ));
        addBeforeToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.END_STONE), List.of(
                MDBlocks.SOUL_SANDSTONE.item(),
                MDBlocks.SOUL_SANDSTONE_STAIRS.item(),
                MDBlocks.SOUL_SANDSTONE_SLAB.item(),
                MDBlocks.SOUL_SANDSTONE_WALL.item(),
                MDBlocks.CHISELED_SOUL_SANDSTONE.item(),
                MDBlocks.SMOOTH_SOUL_SANDSTONE.item(),
                MDBlocks.SMOOTH_SOUL_SANDSTONE_STAIRS.item(),
                MDBlocks.SMOOTH_SOUL_SANDSTONE_SLAB.item(),
                MDBlocks.SMOOTH_SOUL_SANDSTONE_WALL.item(),
                MDBlocks.CUT_SOUL_SANDSTONE.item(),
                MDBlocks.CUT_SOUL_SANDSTONE_STAIRS.item(),
                MDBlocks.CUT_SOUL_SANDSTONE_SLAB.item(),
                MDBlocks.CUT_SOUL_SANDSTONE_WALL.item(),
                MDBlocks.CUT_SOUL_SANDSTONE_PRESSURE_PLATE.item(),
                MDBlocks.CUT_SOUL_SANDSTONE_BUTTON.item(),
                MDBlocks.SOUL_SANDSTONE_BRICKS.item(),
                MDBlocks.CRACKED_SOUL_SANDSTONE_BRICKS.item(),
                MDBlocks.SOUL_SANDSTONE_BRICK_STAIRS.item(),
                MDBlocks.SOUL_SANDSTONE_BRICK_SLAB.item(),
                MDBlocks.SOUL_SANDSTONE_BRICK_WALL.item(),
                MDBlocks.SOUL_SANDSTONE_TILES.item(),
                MDBlocks.CRACKED_SOUL_SANDSTONE_TILES.item(),
                MDBlocks.SOUL_SANDSTONE_TILE_STAIRS.item(),
                MDBlocks.SOUL_SANDSTONE_TILE_SLAB.item(),
                MDBlocks.SOUL_SANDSTONE_TILE_WALL.item(),
                MDBlocks.SOUL_SANDSTONE_TILE_FENCE.item(),
                MDBlocks.SOUL_SANDSTONE_TILE_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.END_STONE), List.of(
                () -> new ItemStack(Items.OBSIDIAN),
                () -> new ItemStack(Items.CRYING_OBSIDIAN)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.OBSIDIAN), List.of(
                MDBlocks.OBSIDIAN_STAIRS.item(),
                MDBlocks.OBSIDIAN_SLAB.item(),
                MDBlocks.OBSIDIAN_WALL.item(),
                MDBlocks.POLISHED_OBSIDIAN.item(),
                MDBlocks.POLISHED_OBSIDIAN_STAIRS.item(),
                MDBlocks.POLISHED_OBSIDIAN_SLAB.item(),
                MDBlocks.POLISHED_OBSIDIAN_WALL.item(),
                MDBlocks.POLISHED_OBSIDIAN_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_OBSIDIAN_BUTTON.item(),
                MDBlocks.OBSIDIAN_BRICKS.item(),
                MDBlocks.OBSIDIAN_BRICK_STAIRS.item(),
                MDBlocks.OBSIDIAN_BRICK_SLAB.item(),
                MDBlocks.OBSIDIAN_BRICK_WALL.item(),
                MDBlocks.OBSIDIAN_TILES.item(),
                MDBlocks.OBSIDIAN_TILE_STAIRS.item(),
                MDBlocks.OBSIDIAN_TILE_SLAB.item(),
                MDBlocks.OBSIDIAN_TILE_WALL.item(),
                MDBlocks.OBSIDIAN_TILE_FENCE.item(),
                MDBlocks.OBSIDIAN_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.CRYING_OBSIDIAN), List.of(
                MDBlocks.CRYING_OBSIDIAN_STAIRS.item(),
                MDBlocks.CRYING_OBSIDIAN_SLAB.item(),
                MDBlocks.CRYING_OBSIDIAN_WALL.item(),
                MDBlocks.POLISHED_CRYING_OBSIDIAN.item(),
                MDBlocks.POLISHED_CRYING_OBSIDIAN_STAIRS.item(),
                MDBlocks.POLISHED_CRYING_OBSIDIAN_SLAB.item(),
                MDBlocks.POLISHED_CRYING_OBSIDIAN_WALL.item(),
                MDBlocks.CRYING_OBSIDIAN_BRICKS.item(),
                MDBlocks.CRYING_OBSIDIAN_BRICK_STAIRS.item(),
                MDBlocks.CRYING_OBSIDIAN_BRICK_SLAB.item(),
                MDBlocks.CRYING_OBSIDIAN_BRICK_WALL.item(),
                MDBlocks.CRYING_OBSIDIAN_TILES.item(),
                MDBlocks.CRYING_OBSIDIAN_TILE_STAIRS.item(),
                MDBlocks.CRYING_OBSIDIAN_TILE_SLAB.item(),
                MDBlocks.CRYING_OBSIDIAN_TILE_WALL.item(),
                MDBlocks.CRYING_OBSIDIAN_TILE_FENCE.item(),
                MDBlocks.CRYING_OBSIDIAN_TILE_FENCE_GATE.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.END_STONE), List.of(
                MDBlocks.END_STONE_STAIRS.item(),
                MDBlocks.END_STONE_SLAB.item(),
                MDBlocks.END_STONE_WALL.item(),
                MDBlocks.SMOOTH_END_STONE.item(),
                MDBlocks.SMOOTH_END_STONE_STAIRS.item(),
                MDBlocks.SMOOTH_END_STONE_SLAB.item(),
                MDBlocks.SMOOTH_END_STONE_WALL.item(),
                MDBlocks.SMOOTH_END_STONE_PRESSURE_PLATE.item(),
                MDBlocks.SMOOTH_END_STONE_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.END_STONE_BRICK_WALL), List.of(
                MDBlocks.END_STONE_TILES.item(),
                MDBlocks.CRACKED_END_STONE_TILES.item(),
                MDBlocks.END_STONE_TILE_STAIRS.item(),
                MDBlocks.END_STONE_TILE_SLAB.item(),
                MDBlocks.END_STONE_TILE_WALL.item(),
                MDBlocks.END_STONE_TILE_FENCE.item(),
                MDBlocks.END_STONE_TILE_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.PURPUR_SLAB), List.of(
                MDBlocks.PURPUR_WALL.item(),
                MDBlocks.PURPUR_FENCE.item(),
                MDBlocks.PURPUR_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.COAL_BLOCK), List.of(
                () -> new ItemStack(Items.BONE_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.BONE_BLOCK), List.of(
                MDBlocks.BONE_STAIRS.item(),
                MDBlocks.BONE_SLAB.item(),
                MDBlocks.BONE_WALL.item(),
                MDBlocks.BONE_BRICKS.item(),
                MDBlocks.BONE_BRICK_STAIRS.item(),
                MDBlocks.BONE_BRICK_SLAB.item(),
                MDBlocks.BONE_BRICK_WALL.item(),
                MDBlocks.BONE_FENCE.item(),
                MDBlocks.BONE_FENCE_GATE.item(),
                MDBlocks.BONE_MOSAIC.item(),
                MDBlocks.BONE_MOSAIC_STAIRS.item(),
                MDBlocks.BONE_MOSAIC_SLAB.item(),
                MDBlocks.BONE_MOSAIC_WALL.item(),
                MDBlocks.BONE_MOSAIC_PRESSURE_PLATE.item(),
                MDBlocks.BONE_MOSAIC_BUTTON.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.COAL_BLOCK), List.of(
                MDBlocks.COAL_STAIRS.item(),
                MDBlocks.COAL_SLAB.item(),
                MDBlocks.COAL_WALL.item(),
                MDBlocks.POLISHED_COAL_BLOCK.item(),
                MDBlocks.POLISHED_COAL_STAIRS.item(),
                MDBlocks.POLISHED_COAL_SLAB.item(),
                MDBlocks.POLISHED_COAL_WALL.item(),
                MDBlocks.POLISHED_COAL_FENCE.item(),
                MDBlocks.POLISHED_COAL_FENCE_GATE.item(),
                MDBlocks.POLISHED_COAL_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_COAL_BUTTON.item(),
                MDBlocks.CHISELED_COAL_BLOCK.item(),
                MDBlocks.POLISHED_COAL_BRICKS.item(),
                MDBlocks.POLISHED_COAL_BRICK_STAIRS.item(),
                MDBlocks.POLISHED_COAL_BRICK_SLAB.item(),
                MDBlocks.POLISHED_COAL_BRICK_WALL.item(),
                MDBlocks.COAL_ADORNED_BRICKS.item(),
                MDBlocks.COAL_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.COAL_ADORNED_BRICK_SLAB.item(),
                MDBlocks.COAL_ADORNED_BRICK_WALL.item(),
                MDBlocks.COAL_ADORNED_BRICK_FENCE.item(),
                MDBlocks.COAL_ADORNED_BRICK_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.IRON_BLOCK), List.of(
                () -> new ItemStack(Items.RAW_IRON_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RAW_IRON_BLOCK), List.of(
                MDBlocks.RAW_IRON_STAIRS.item(),
                MDBlocks.RAW_IRON_SLAB.item(),
                MDBlocks.RAW_IRON_WALL.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.GOLD_BLOCK), List.of(
                () -> new ItemStack(Items.RAW_GOLD_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RAW_GOLD_BLOCK), List.of(
                MDBlocks.RAW_GOLD_STAIRS.item(),
                MDBlocks.RAW_GOLD_SLAB.item(),
                MDBlocks.RAW_GOLD_WALL.item()
        ));

        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.REDSTONE_BLOCK), List.of(
                MDBlocks.REDSTONE_STAIRS.item(),
                MDBlocks.REDSTONE_SLAB.item(),
                MDBlocks.REDSTONE_WALL.item(),
                MDBlocks.POLISHED_REDSTONE_BLOCK.item(),
                MDBlocks.POLISHED_REDSTONE_STAIRS.item(),
                MDBlocks.POLISHED_REDSTONE_SLAB.item(),
                MDBlocks.POLISHED_REDSTONE_WALL.item(),
                MDBlocks.POLISHED_REDSTONE_FENCE.item(),
                MDBlocks.POLISHED_REDSTONE_FENCE_GATE.item(),
                MDBlocks.POLISHED_REDSTONE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_REDSTONE_BUTTON.item(),
                MDBlocks.CHISELED_REDSTONE_BLOCK.item(),
                MDBlocks.POLISHED_REDSTONE_BRICKS.item(),
                MDBlocks.POLISHED_REDSTONE_BRICK_STAIRS.item(),
                MDBlocks.POLISHED_REDSTONE_BRICK_SLAB.item(),
                MDBlocks.POLISHED_REDSTONE_BRICK_WALL.item(),
                MDBlocks.REDSTONE_ADORNED_BRICKS.item(),
                MDBlocks.REDSTONE_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.REDSTONE_ADORNED_BRICK_SLAB.item(),
                MDBlocks.REDSTONE_ADORNED_BRICK_WALL.item(),
                MDBlocks.REDSTONE_ADORNED_BRICK_FENCE.item(),
                MDBlocks.REDSTONE_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.EMERALD_BLOCK), List.of(
                MDBlocks.RAW_EMERALD.item(),
                MDBlocks.RAW_EMERALD_STAIRS.item(),
                MDBlocks.RAW_EMERALD_SLAB.item(),
                MDBlocks.RAW_EMERALD_WALL.item(),
                MDBlocks.POLISHED_EMERALD.item(),
                MDBlocks.POLISHED_EMERALD_STAIRS.item(),
                MDBlocks.POLISHED_EMERALD_SLAB.item(),
                MDBlocks.POLISHED_EMERALD_WALL.item(),
                MDBlocks.POLISHED_EMERALD_FENCE.item(),
                MDBlocks.POLISHED_EMERALD_FENCE_GATE.item(),
                MDBlocks.POLISHED_EMERALD_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_EMERALD_BUTTON.item(),
                MDBlocks.CHISELED_EMERALD.item(),
                MDBlocks.POLISHED_EMERALD_BRICKS.item(),
                MDBlocks.POLISHED_EMERALD_BRICK_STAIRS.item(),
                MDBlocks.POLISHED_EMERALD_BRICK_SLAB.item(),
                MDBlocks.POLISHED_EMERALD_BRICK_WALL.item(),
                MDBlocks.EMERALD_ADORNED_BRICKS.item(),
                MDBlocks.EMERALD_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.EMERALD_ADORNED_BRICK_SLAB.item(),
                MDBlocks.EMERALD_ADORNED_BRICK_WALL.item(),
                MDBlocks.EMERALD_ADORNED_BRICK_FENCE.item(),
                MDBlocks.EMERALD_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.LAPIS_BLOCK), List.of(
                MDBlocks.LAPIS_STAIRS.item(),
                MDBlocks.LAPIS_SLAB.item(),
                MDBlocks.LAPIS_WALL.item(),
                MDBlocks.LAPIS_FENCE.item(),
                MDBlocks.LAPIS_FENCE_GATE.item(),
                MDBlocks.LAPIS_PRESSURE_PLATE.item(),
                MDBlocks.LAPIS_BUTTON.item(),
                MDBlocks.CHISELED_LAPIS_BLOCK.item(),
                MDBlocks.LAPIS_BRICKS.item(),
                MDBlocks.LAPIS_BRICK_STAIRS.item(),
                MDBlocks.LAPIS_BRICK_SLAB.item(),
                MDBlocks.LAPIS_BRICK_WALL.item(),
                MDBlocks.LAPIS_ADORNED_BRICKS.item(),
                MDBlocks.LAPIS_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.LAPIS_ADORNED_BRICK_SLAB.item(),
                MDBlocks.LAPIS_ADORNED_BRICK_WALL.item(),
                MDBlocks.LAPIS_ADORNED_BRICK_FENCE.item(),
                MDBlocks.LAPIS_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addBeforeToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.DIAMOND_BLOCK), List.of(
                MDBlocks.MALACHITE_BLOCK.item(),
                MDBlocks.MALACHITE_STAIRS.item(),
                MDBlocks.MALACHITE_SLAB.item(),
                MDBlocks.MALACHITE_WALL.item(),
                MDBlocks.MALACHITE_FENCE.item(),
                MDBlocks.MALACHITE_FENCE_GATE.item(),
                MDBlocks.MALACHITE_PRESSURE_PLATE.item(),
                MDBlocks.MALACHITE_DOOR.item(),
                MDBlocks.MALACHITE_TRAPDOOR.item(),
                MDBlocks.MALACHITE_BUTTON.item(),
                MDBlocks.CHISELED_MALACHITE_BLOCK.item(),
                MDBlocks.MALACHITE_BRICKS.item(),
                MDBlocks.MALACHITE_BRICK_STAIRS.item(),
                MDBlocks.MALACHITE_BRICK_SLAB.item(),
                MDBlocks.MALACHITE_BRICK_WALL.item(),
                MDBlocks.MALACHITE_ADORNED_BRICKS.item(),
                MDBlocks.MALACHITE_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.MALACHITE_ADORNED_BRICK_SLAB.item(),
                MDBlocks.MALACHITE_ADORNED_BRICK_WALL.item(),
                MDBlocks.MALACHITE_ADORNED_BRICK_FENCE.item(),
                MDBlocks.MALACHITE_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.QUARTZ_SLAB), List.of(
                MDBlocks.QUARTZ_WALL.item(),
                MDBlocks.QUARTZ_FENCE.item(),
                MDBlocks.QUARTZ_FENCE_GATE.item(),
                MDBlocks.QUARTZ_PRESSURE_PLATE.item(),
                MDBlocks.QUARTZ_BUTTON.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.QUARTZ_BRICKS), List.of(
                MDBlocks.QUARTZ_BRICK_STAIRS.item(),
                MDBlocks.QUARTZ_BRICK_SLAB.item(),
                MDBlocks.QUARTZ_BRICK_WALL.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.SMOOTH_QUARTZ_SLAB), List.of(
                MDBlocks.SMOOTH_QUARTZ_WALL.item(),
                MDBlocks.QUARTZ_ADORNED_BRICKS.item(),
                MDBlocks.QUARTZ_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.QUARTZ_ADORNED_BRICK_SLAB.item(),
                MDBlocks.QUARTZ_ADORNED_BRICK_WALL.item(),
                MDBlocks.QUARTZ_ADORNED_BRICK_FENCE.item(),
                MDBlocks.QUARTZ_ADORNED_BRICK_FENCE_GATE.item()
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.AMETHYST_BLOCK), List.of(
                MDBlocks.AMETHYST_STAIRS.item(),
                MDBlocks.AMETHYST_SLAB.item(),
                MDBlocks.AMETHYST_WALL.item(),
                MDBlocks.POLISHED_AMETHYST_BLOCK.item(),
                MDBlocks.POLISHED_AMETHYST_STAIRS.item(),
                MDBlocks.POLISHED_AMETHYST_SLAB.item(),
                MDBlocks.POLISHED_AMETHYST_WALL.item(),
                MDBlocks.POLISHED_AMETHYST_FENCE.item(),
                MDBlocks.POLISHED_AMETHYST_FENCE_GATE.item(),
                MDBlocks.POLISHED_AMETHYST_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_AMETHYST_BUTTON.item(),
                MDBlocks.CHISELED_AMETHYST_BLOCK.item(),
                MDBlocks.POLISHED_AMETHYST_BRICKS.item(),
                MDBlocks.POLISHED_AMETHYST_BRICK_STAIRS.item(),
                MDBlocks.POLISHED_AMETHYST_BRICK_SLAB.item(),
                MDBlocks.POLISHED_AMETHYST_BRICK_WALL.item(),
                MDBlocks.AMETHYST_ADORNED_BRICKS.item(),
                MDBlocks.AMETHYST_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.AMETHYST_ADORNED_BRICK_SLAB.item(),
                MDBlocks.AMETHYST_ADORNED_BRICK_WALL.item(),
                MDBlocks.AMETHYST_ADORNED_BRICK_FENCE.item(),
                MDBlocks.AMETHYST_ADORNED_BRICK_FENCE_GATE.item(),
                MDBlocks.CITRINE_BLOCK.item(),
                MDBlocks.CITRINE_STAIRS.item(),
                MDBlocks.CITRINE_SLAB.item(),
                MDBlocks.CITRINE_WALL.item(),
                MDBlocks.POLISHED_CITRINE_BLOCK.item(),
                MDBlocks.POLISHED_CITRINE_STAIRS.item(),
                MDBlocks.POLISHED_CITRINE_SLAB.item(),
                MDBlocks.POLISHED_CITRINE_WALL.item(),
                MDBlocks.POLISHED_CITRINE_FENCE.item(),
                MDBlocks.POLISHED_CITRINE_FENCE_GATE.item(),
                MDBlocks.POLISHED_CITRINE_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_CITRINE_BUTTON.item(),
                MDBlocks.CHISELED_CITRINE_BLOCK.item(),
                MDBlocks.POLISHED_CITRINE_BRICKS.item(),
                MDBlocks.POLISHED_CITRINE_BRICK_STAIRS.item(),
                MDBlocks.POLISHED_CITRINE_BRICK_SLAB.item(),
                MDBlocks.POLISHED_CITRINE_BRICK_WALL.item(),
                MDBlocks.CITRINE_ADORNED_BRICKS.item(),
                MDBlocks.CITRINE_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.CITRINE_ADORNED_BRICK_SLAB.item(),
                MDBlocks.CITRINE_ADORNED_BRICK_WALL.item(),
                MDBlocks.CITRINE_ADORNED_BRICK_FENCE.item(),
                MDBlocks.CITRINE_ADORNED_BRICK_FENCE_GATE.item(),
                MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item(),
                MDBlocks.PRISMARINE_CRYSTAL_STAIRS.item(),
                MDBlocks.PRISMARINE_CRYSTAL_SLAB.item(),
                MDBlocks.PRISMARINE_CRYSTAL_WALL.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_STAIRS.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_SLAB.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_WALL.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE_GATE.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_PRESSURE_PLATE.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BUTTON.item(),
                MDBlocks.CHISELED_PRISMARINE_CRYSTAL_BLOCK.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICK_STAIRS.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICK_SLAB.item(),
                MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICK_WALL.item(),
                MDBlocks.PRISMARINE_ADORNED_BRICKS.item(),
                MDBlocks.PRISMARINE_ADORNED_BRICK_STAIRS.item(),
                MDBlocks.PRISMARINE_ADORNED_BRICK_SLAB.item(),
                MDBlocks.PRISMARINE_ADORNED_BRICK_WALL.item(),
                MDBlocks.PRISMARINE_ADORNED_BRICK_FENCE.item(),
                MDBlocks.PRISMARINE_ADORNED_BRICK_FENCE_GATE.item()
        ));

        Services.REGISTRY.addToCreativeTab(BUILDING_BLOCKS, IRegistryHelper.TabInsertion.BEFORE, () -> new ItemStack(Items.COPPER_BLOCK), List.of(
                () -> new ItemStack(Items.RAW_COPPER_BLOCK)
        ));
        addAfterToTab(BUILDING_BLOCKS, () -> new ItemStack(Items.RAW_COPPER_BLOCK), List.of(
                MDBlocks.RAW_COPPER_STAIRS.item(),
                MDBlocks.RAW_COPPER_SLAB.item(),
                MDBlocks.RAW_COPPER_WALL.item()
        ));


        //Colored Blocks

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Items.PINK_TERRACOTTA), List.of(
                MDBlocks.WHITE_TERRACOTTA_STAIRS.item(),
                MDBlocks.LIGHT_GRAY_TERRACOTTA_STAIRS.item(),
                MDBlocks.GRAY_TERRACOTTA_STAIRS.item(),
                MDBlocks.BLACK_TERRACOTTA_STAIRS.item(),
                MDBlocks.BROWN_TERRACOTTA_STAIRS.item(),
                MDBlocks.RED_TERRACOTTA_STAIRS.item(),
                MDBlocks.ORANGE_TERRACOTTA_STAIRS.item(),
                MDBlocks.YELLOW_TERRACOTTA_STAIRS.item(),
                MDBlocks.LIME_TERRACOTTA_STAIRS.item(),
                MDBlocks.GREEN_TERRACOTTA_STAIRS.item(),
                MDBlocks.CYAN_TERRACOTTA_STAIRS.item(),
                MDBlocks.LIGHT_BLUE_TERRACOTTA_STAIRS.item(),
                MDBlocks.BLUE_TERRACOTTA_STAIRS.item(),
                MDBlocks.PURPLE_TERRACOTTA_STAIRS.item(),
                MDBlocks.MAGENTA_TERRACOTTA_STAIRS.item(),
                MDBlocks.PINK_TERRACOTTA_STAIRS.item(),

                MDBlocks.WHITE_TERRACOTTA_SLAB.item(),
                MDBlocks.LIGHT_GRAY_TERRACOTTA_SLAB.item(),
                MDBlocks.GRAY_TERRACOTTA_SLAB.item(),
                MDBlocks.BLACK_TERRACOTTA_SLAB.item(),
                MDBlocks.BROWN_TERRACOTTA_SLAB.item(),
                MDBlocks.RED_TERRACOTTA_SLAB.item(),
                MDBlocks.ORANGE_TERRACOTTA_SLAB.item(),
                MDBlocks.YELLOW_TERRACOTTA_SLAB.item(),
                MDBlocks.LIME_TERRACOTTA_SLAB.item(),
                MDBlocks.GREEN_TERRACOTTA_SLAB.item(),
                MDBlocks.CYAN_TERRACOTTA_SLAB.item(),
                MDBlocks.LIGHT_BLUE_TERRACOTTA_SLAB.item(),
                MDBlocks.BLUE_TERRACOTTA_SLAB.item(),
                MDBlocks.PURPLE_TERRACOTTA_SLAB.item(),
                MDBlocks.MAGENTA_TERRACOTTA_SLAB.item(),
                MDBlocks.PINK_TERRACOTTA_SLAB.item(),

                MDBlocks.WHITE_TERRACOTTA_WALL.item(),
                MDBlocks.LIGHT_GRAY_TERRACOTTA_WALL.item(),
                MDBlocks.GRAY_TERRACOTTA_WALL.item(),
                MDBlocks.BLACK_TERRACOTTA_WALL.item(),
                MDBlocks.BROWN_TERRACOTTA_WALL.item(),
                MDBlocks.RED_TERRACOTTA_WALL.item(),
                MDBlocks.ORANGE_TERRACOTTA_WALL.item(),
                MDBlocks.YELLOW_TERRACOTTA_WALL.item(),
                MDBlocks.LIME_TERRACOTTA_WALL.item(),
                MDBlocks.GREEN_TERRACOTTA_WALL.item(),
                MDBlocks.CYAN_TERRACOTTA_WALL.item(),
                MDBlocks.LIGHT_BLUE_TERRACOTTA_WALL.item(),
                MDBlocks.BLUE_TERRACOTTA_WALL.item(),
                MDBlocks.PURPLE_TERRACOTTA_WALL.item(),
                MDBlocks.MAGENTA_TERRACOTTA_WALL.item(),
                MDBlocks.PINK_TERRACOTTA_WALL.item()
        ));

        addBeforeToTab(COLORED_BLOCKS, () -> new ItemStack(Items.WHITE_CONCRETE_POWDER), List.of(
                MDBlocks.WHITE_CONCRETE_WALL.item(),
                MDBlocks.LIGHT_GRAY_CONCRETE_WALL.item(),
                MDBlocks.GRAY_CONCRETE_WALL.item(),
                MDBlocks.BLACK_CONCRETE_WALL.item(),
                MDBlocks.BROWN_CONCRETE_WALL.item(),
                MDBlocks.RED_CONCRETE_WALL.item(),
                MDBlocks.ORANGE_CONCRETE_WALL.item(),
                MDBlocks.YELLOW_CONCRETE_WALL.item(),
                MDBlocks.LIME_CONCRETE_WALL.item(),
                MDBlocks.GREEN_CONCRETE_WALL.item(),
                MDBlocks.CYAN_CONCRETE_WALL.item(),
                MDBlocks.LIGHT_BLUE_CONCRETE_WALL.item(),
                MDBlocks.BLUE_CONCRETE_WALL.item(),
                MDBlocks.PURPLE_CONCRETE_WALL.item(),
                MDBlocks.MAGENTA_CONCRETE_WALL.item(),
                MDBlocks.PINK_CONCRETE_WALL.item()
        ));

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Items.PINK_STAINED_GLASS_PANE), List.of(

                MDBlocks.HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.WHITE_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.GRAY_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.BLACK_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.BROWN_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.RED_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.ORANGE_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.YELLOW_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.LIME_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.GREEN_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.CYAN_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.BLUE_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.PURPLE_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.item(),
                MDBlocks.PINK_HORIZONTAL_GLASS_PANE.item()
        ));

        Services.REGISTRY.addToCreativeTab(COLORED_BLOCKS, IRegistryHelper.TabInsertion.AFTER, () -> new ItemStack(Items.PINK_SHULKER_BOX), List.of(
                () -> new ItemStack(Items.REDSTONE_LAMP)
        ));

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Items.REDSTONE_LAMP), List.of(

                MDBlocks.WHITE_LAMP.item(),
                MDBlocks.LIGHT_GRAY_LAMP.item(),
                MDBlocks.GRAY_LAMP.item(),
                MDBlocks.BLACK_LAMP.item(),
                MDBlocks.BROWN_LAMP.item(),
                MDBlocks.RED_LAMP.item(),
                MDBlocks.ORANGE_LAMP.item(),
                MDBlocks.YELLOW_LAMP.item(),
                MDBlocks.LIME_LAMP.item(),
                MDBlocks.GREEN_LAMP.item(),
                MDBlocks.CYAN_LAMP.item(),
                MDBlocks.LIGHT_BLUE_LAMP.item(),
                MDBlocks.BLUE_LAMP.item(),
                MDBlocks.PURPLE_LAMP.item(),
                MDBlocks.MAGENTA_LAMP.item(),
                MDBlocks.PINK_LAMP.item(),

                MDBlocks.REDSTONE_LAMP_STAIRS.item(),
                MDBlocks.WHITE_LAMP_STAIRS.item(),
                MDBlocks.LIGHT_GRAY_LAMP_STAIRS.item(),
                MDBlocks.GRAY_LAMP_STAIRS.item(),
                MDBlocks.BLACK_LAMP_STAIRS.item(),
                MDBlocks.BROWN_LAMP_STAIRS.item(),
                MDBlocks.RED_LAMP_STAIRS.item(),
                MDBlocks.ORANGE_LAMP_STAIRS.item(),
                MDBlocks.YELLOW_LAMP_STAIRS.item(),
                MDBlocks.LIME_LAMP_STAIRS.item(),
                MDBlocks.GREEN_LAMP_STAIRS.item(),
                MDBlocks.CYAN_LAMP_STAIRS.item(),
                MDBlocks.LIGHT_BLUE_LAMP_STAIRS.item(),
                MDBlocks.BLUE_LAMP_STAIRS.item(),
                MDBlocks.PURPLE_LAMP_STAIRS.item(),
                MDBlocks.MAGENTA_LAMP_STAIRS.item(),
                MDBlocks.PINK_LAMP_STAIRS.item(),

                MDBlocks.REDSTONE_LAMP_SLAB.item(),
                MDBlocks.WHITE_LAMP_SLAB.item(),
                MDBlocks.LIGHT_GRAY_LAMP_SLAB.item(),
                MDBlocks.GRAY_LAMP_SLAB.item(),
                MDBlocks.BLACK_LAMP_SLAB.item(),
                MDBlocks.BROWN_LAMP_SLAB.item(),
                MDBlocks.RED_LAMP_SLAB.item(),
                MDBlocks.ORANGE_LAMP_SLAB.item(),
                MDBlocks.YELLOW_LAMP_SLAB.item(),
                MDBlocks.LIME_LAMP_SLAB.item(),
                MDBlocks.GREEN_LAMP_SLAB.item(),
                MDBlocks.CYAN_LAMP_SLAB.item(),
                MDBlocks.LIGHT_BLUE_LAMP_SLAB.item(),
                MDBlocks.BLUE_LAMP_SLAB.item(),
                MDBlocks.PURPLE_LAMP_SLAB.item(),
                MDBlocks.MAGENTA_LAMP_SLAB.item(),
                MDBlocks.PINK_LAMP_SLAB.item()
        ));

        Services.REGISTRY.addToCreativeTab(COLORED_BLOCKS, IRegistryHelper.TabInsertion.AFTER, () -> new ItemStack(MDBlocks.PINK_LAMP_SLAB.item().get()), List.of(
                () -> new ItemStack(Items.END_ROD)
        ));

        addAfterToTab(COLORED_BLOCKS, () -> new ItemStack(Items.END_ROD), List.of(
                MDBlocks.WHITE_GLOWING_ROD.item(),
                MDBlocks.LIGHT_GRAY_GLOWING_ROD.item(),
                MDBlocks.GRAY_GLOWING_ROD.item(),
                MDBlocks.BLACK_GLOWING_ROD.item(),
                MDBlocks.BROWN_GLOWING_ROD.item(),
                MDBlocks.RED_GLOWING_ROD.item(),
                MDBlocks.ORANGE_GLOWING_ROD.item(),
                MDBlocks.YELLOW_GLOWING_ROD.item(),
                MDBlocks.LIME_GLOWING_ROD.item(),
                MDBlocks.GREEN_GLOWING_ROD.item(),
                MDBlocks.CYAN_GLOWING_ROD.item(),
                MDBlocks.LIGHT_BLUE_GLOWING_ROD.item(),
                MDBlocks.BLUE_GLOWING_ROD.item(),
                MDBlocks.PURPLE_GLOWING_ROD.item(),
                MDBlocks.MAGENTA_GLOWING_ROD.item(),
                MDBlocks.PINK_GLOWING_ROD.item()
        ));

        //Natural Blocks

        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.SNOW), List.of(
                MDBlocks.PACKED_SNOW.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.POINTED_DRIPSTONE), List.of(
                MDBlocks.MOSSY_STONE.item(),
                MDBlocks.MOSSY_DEEPSLATE.item(),
                MDBlocks.MOSSY_GRANITE.item(),
                MDBlocks.MOSSY_DIORITE.item(),
                MDBlocks.MOSSY_ANDESITE.item(),
                MDBlocks.MOSSY_CALCITE.item(),
                MDBlocks.MOSSY_TUFF.item(),
                MDBlocks.MOSSY_DRIPSTONE_BLOCK.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_COAL_ORE), List.of(
                MDBlocks.GRANITE_COAL_ORE.item(),
                MDBlocks.DIORITE_COAL_ORE.item(),
                MDBlocks.ANDESITE_COAL_ORE.item(),
                MDBlocks.CALCITE_COAL_ORE.item(),
                MDBlocks.TUFF_COAL_ORE.item(),
                MDBlocks.DRIPSTONE_COAL_ORE.item(),
                MDBlocks.BASALT_COAL_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_IRON_ORE), List.of(
                MDBlocks.GRANITE_IRON_ORE.item(),
                MDBlocks.DIORITE_IRON_ORE.item(),
                MDBlocks.ANDESITE_IRON_ORE.item(),
                MDBlocks.CALCITE_IRON_ORE.item(),
                MDBlocks.TUFF_IRON_ORE.item(),
                MDBlocks.DRIPSTONE_IRON_ORE.item(),
                MDBlocks.BASALT_IRON_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_COPPER_ORE), List.of(
                MDBlocks.GRANITE_COPPER_ORE.item(),
                MDBlocks.DIORITE_COPPER_ORE.item(),
                MDBlocks.ANDESITE_COPPER_ORE.item(),
                MDBlocks.CALCITE_COPPER_ORE.item(),
                MDBlocks.TUFF_COPPER_ORE.item(),
                MDBlocks.DRIPSTONE_COPPER_ORE.item(),
                MDBlocks.BASALT_COPPER_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_GOLD_ORE), List.of(
                MDBlocks.GRANITE_GOLD_ORE.item(),
                MDBlocks.DIORITE_GOLD_ORE.item(),
                MDBlocks.ANDESITE_GOLD_ORE.item(),
                MDBlocks.CALCITE_GOLD_ORE.item(),
                MDBlocks.TUFF_GOLD_ORE.item(),
                MDBlocks.DRIPSTONE_GOLD_ORE.item(),
                MDBlocks.BASALT_GOLD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_REDSTONE_ORE), List.of(
                MDBlocks.GRANITE_REDSTONE_ORE.item(),
                MDBlocks.DIORITE_REDSTONE_ORE.item(),
                MDBlocks.ANDESITE_REDSTONE_ORE.item(),
                MDBlocks.CALCITE_REDSTONE_ORE.item(),
                MDBlocks.TUFF_REDSTONE_ORE.item(),
                MDBlocks.DRIPSTONE_REDSTONE_ORE.item(),
                MDBlocks.BASALT_REDSTONE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_EMERALD_ORE), List.of(
                MDBlocks.GRANITE_EMERALD_ORE.item(),
                MDBlocks.DIORITE_EMERALD_ORE.item(),
                MDBlocks.ANDESITE_EMERALD_ORE.item(),
                MDBlocks.CALCITE_EMERALD_ORE.item(),
                MDBlocks.TUFF_EMERALD_ORE.item(),
                MDBlocks.DRIPSTONE_EMERALD_ORE.item(),
                MDBlocks.BASALT_EMERALD_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_LAPIS_ORE), List.of(
                MDBlocks.GRANITE_LAPIS_ORE.item(),
                MDBlocks.DIORITE_LAPIS_ORE.item(),
                MDBlocks.ANDESITE_LAPIS_ORE.item(),
                MDBlocks.CALCITE_LAPIS_ORE.item(),
                MDBlocks.TUFF_LAPIS_ORE.item(),
                MDBlocks.DRIPSTONE_LAPIS_ORE.item(),
                MDBlocks.BASALT_LAPIS_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.DEEPSLATE_DIAMOND_ORE), List.of(
                MDBlocks.GRANITE_DIAMOND_ORE.item(),
                MDBlocks.DIORITE_DIAMOND_ORE.item(),
                MDBlocks.ANDESITE_DIAMOND_ORE.item(),
                MDBlocks.CALCITE_DIAMOND_ORE.item(),
                MDBlocks.TUFF_DIAMOND_ORE.item(),
                MDBlocks.DRIPSTONE_DIAMOND_ORE.item(),
                MDBlocks.BASALT_DIAMOND_ORE.item()
        ));
        addBeforeToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.NETHER_GOLD_ORE), List.of(
                MDBlocks.MALACHITE_ORE.item(),
                MDBlocks.DEEPSLATE_MALACHITE_ORE.item(),
                MDBlocks.GRANITE_MALACHITE_ORE.item(),
                MDBlocks.DIORITE_MALACHITE_ORE.item(),
                MDBlocks.ANDESITE_MALACHITE_ORE.item(),
                MDBlocks.CALCITE_MALACHITE_ORE.item(),
                MDBlocks.TUFF_MALACHITE_ORE.item(),
                MDBlocks.DRIPSTONE_MALACHITE_ORE.item(),
                MDBlocks.BASALT_MALACHITE_ORE.item()
        ));
        addAfterToTab(NATURAL_BLOCKS, () -> new ItemStack(Items.AMETHYST_CLUSTER), List.of(
                MDBlocks.CITRINE_BLOCK.item(),
                MDBlocks.BUDDING_CITRINE.item(),
                MDBlocks.SMALL_CITRINE_BUD.item(),
                MDBlocks.MEDIUM_CITRINE_BUD.item(),
                MDBlocks.LARGE_CITRINE_BUD.item(),
                MDBlocks.CITRINE_CLUSTER.item(),
                MDBlocks.RAW_EMERALD.item(),
                MDBlocks.BUDDING_EMERALD.item(),
                MDBlocks.SMALL_EMERALD_BUD.item(),
                MDBlocks.MEDIUM_EMERALD_BUD.item(),
                MDBlocks.LARGE_EMERALD_BUD.item(),
                MDBlocks.EMERALD_CLUSTER.item(),
                MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item(),
                MDBlocks.BUDDING_PRISMARINE_CRYSTAL.item(),
                MDBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.item(),
                MDBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.item(),
                MDBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.item(),
                MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.item()
        ));

        //Functional Blocks
        addAfterToTab(FUNCTIONAL_BLOCKS, () -> new ItemStack(Items.REDSTONE_LAMP), List.of(
                MDBlocks.WHITE_LAMP.item(),
                MDBlocks.LIGHT_GRAY_LAMP.item(),
                MDBlocks.GRAY_LAMP.item(),
                MDBlocks.BLACK_LAMP.item(),
                MDBlocks.BROWN_LAMP.item(),
                MDBlocks.RED_LAMP.item(),
                MDBlocks.ORANGE_LAMP.item(),
                MDBlocks.YELLOW_LAMP.item(),
                MDBlocks.LIME_LAMP.item(),
                MDBlocks.GREEN_LAMP.item(),
                MDBlocks.CYAN_LAMP.item(),
                MDBlocks.LIGHT_BLUE_LAMP.item(),
                MDBlocks.BLUE_LAMP.item(),
                MDBlocks.PURPLE_LAMP.item(),
                MDBlocks.MAGENTA_LAMP.item(),
                MDBlocks.PINK_LAMP.item()
        ));
        addAfterToTab(FUNCTIONAL_BLOCKS, () -> new ItemStack(Items.GLOWSTONE), List.of(
                MDBlocks.POLISHED_GLOWSTONE.item(),
                MDBlocks.GLOWSTONE_BRICKS.item(),
                MDBlocks.GLOWSTONE_TILES.item()
        ));

        //Redstone
        addAfterToTab(REDSTONE_BLOCKS, () -> new ItemStack(Items.REDSTONE_BLOCK), List.of(
                MDBlocks.REDSTONE_STAIRS.item(),
                MDBlocks.REDSTONE_SLAB.item(),
                MDBlocks.REDSTONE_WALL.item()
        ));
        addAfterToTab(REDSTONE_BLOCKS, () -> new ItemStack(Items.STONE_BUTTON), List.of(
                MDBlocks.POLISHED_REDSTONE_BUTTON.item(),
                MDBlocks.REDSTONE_BUTTON.item()
        ));
        addAfterToTab(REDSTONE_BLOCKS, () -> new ItemStack(Items.STONE_PRESSURE_PLATE), List.of(
                MDBlocks.POLISHED_REDSTONE_PRESSURE_PLATE.item(),
                MDBlocks.REDSTONE_PRESSURE_PLATE.item()
        ));

        //Tools
        addAfterToTab(TOOLS_UTILITIES, () -> new ItemStack(Items.SHEARS), List.of(
                MDItems.BASIC_BIOME_STAFF,
                MDItems.ADVANCED_BIOME_STAFF,
                MDItems.GREATER_BIOME_STAFF,
                MDItems.LEGENDARY_BIOME_STAFF,
                MDItems.BIOME_CATALYST
        ));

        //Ingredients
        addAfterToTab(INGREDIENTS, () -> new ItemStack(Items.LAPIS_LAZULI), List.of(
                MDItems.MALACHITE
        ));
        addAfterToTab(INGREDIENTS, () -> new ItemStack(Items.AMETHYST_SHARD), List.of(
                MDItems.CITRINE_SHARD
        ));
        addBeforeToTab(INGREDIENTS, () -> new ItemStack(Items.GLASS_BOTTLE), List.of(
                MDItems.POWDERED_BIOME_CATALYST,
                MDItems.BASIC_BIOME_STAFF_BASE,
                MDItems.ADVANCED_BIOME_STAFF_BASE,
                MDItems.GREATER_BIOME_STAFF_BASE,
                MDItems.BIOME_CRYSTAL
        ));

        //Compat Section:
        if (MDConfigAccess.dbpCompat()) {
            MDCompatDBCreativeTabContents.modifyTabs();
        } else {
            MDReplacedCreativeTabContents.modifyTabs();
        }

        if (MDConfigAccess.bopCompat()) {
            MDCompatBOPCreativeTabContents.modifyTabs();
        }

        if (MDConfigAccess.ruCompat()) {
            MDCompatRUCreativeTabContents.modifyTabs();
        }

        if (MDConfigAccess.naturesSpiritCompat()) {
            MDCompatNSCreativeTabContents.modifyTabs();
        }
    }
}

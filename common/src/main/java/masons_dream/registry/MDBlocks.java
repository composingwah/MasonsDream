package masons_dream.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import masons_dream.Constants;
import masons_dream.blocks.*;
import masons_dream.blocks.gem.*;
import masons_dream.blocks.magma.*;
import masons_dream.blocks.redstone.*;
import masons_dream.blocks.cryingObsidian.MDCryingObsidianSlabBlock;
import masons_dream.blocks.cryingObsidian.MDCryingObsidianStairBlock;
import masons_dream.blocks.cryingObsidian.MDCryingObsidianWallBlock;
import masons_dream.various.MDBlockSetTypes;
import masons_dream.various.MDWoodTypes;
import masons_dream.services.Services;
import masons_dream.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;


@SuppressWarnings({"SameParameterValue", "RedundantCast"})
public final class MDBlocks {
    private MDBlocks() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    // All the methods to simplify the registration in the main body

    static BlockWithItemRegistryHandle<MDBlock> block(String name, Function<BlockBehaviour.Properties, MDBlock> function) {
        return Services.REGISTRY.registerBlockWithItem(name, function);
    }

    static BlockWithItemRegistryHandle<MDBlock> block(String name, Supplier<Block> base) {
        return block(name, _ ->
                new MDBlock(BlockBehaviour.Properties
                        .ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDSlabBlock(BlockBehaviour.Properties
                .ofFullCopy(base.get())
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDFenceBlock> fence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceBlock(BlockBehaviour.Properties
                        .ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDFenceGateBlock> fenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceGateBlock(type, BlockBehaviour.Properties
                        .ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDFenceGateBlock> fenceGate(String name, Supplier<Block> base) {
        return fenceGate(name, base, WoodType.BAMBOO);
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, Supplier<Block> base, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDButtonBlock(type, pressedTime, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, Supplier<Block> base, BlockSetType type) {
        return button(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, Supplier<Block> base) {
        return button(name, base, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDPressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, Supplier<Block> base) {
        return pressurePlate(name, base, BlockSetType.STONE);
    }

    static BlockWithItemRegistryHandle<MDGemBlock> gemBlock(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemBlock> gemBlock(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemStairBlock> gemStairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemStairBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemSlabBlock> gemSlab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemSlabBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemWallBlock> gemWall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemWallBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemFenceBlock> gemFence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemFenceBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemFenceGateBlock> gemFenceGate(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemFenceGateBlock> gemFenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemFenceGateBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), type)
        );
    }
    @SuppressWarnings("deprecation")
    static BlockWithItemRegistryHandle<MDRodBlock> rodBlock(String color) {
        return Services.REGISTRY.registerBlockWithItem(color + "_glowing_rod", properties ->
                        new MDRodBlock(properties
                                .forceSolidOff()
                                .instabreak()
                                .lightLevel((_) -> 14)
                                .sound(SoundType.WOOD)
                                .noOcclusion()
                        )
                );
    }

    static BlockWithItemRegistryHandle<MDExperienceBlock> ores(String name, IntProvider intProvider, float strength) {
        //Gives ores different properties depending on their source material
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("deepslate")) {
            soundType = SoundType.DEEPSLATE;
            mapColor = MapColor.DEEPSLATE;
            destroyTime = strength * 1.5F;
            explosionResistance = strength;
        } else if (name.contains("tuff")) {
            soundType = SoundType.TUFF;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("granite") ){
            soundType = SoundType.STONE;
            mapColor = MapColor.DIRT;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("diorite")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.QUARTZ;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("andesite")) {
            soundType = SoundType.STONE;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("dripstone")) {
            soundType = SoundType.DRIPSTONE_BLOCK;
            mapColor = MapColor.TERRACOTTA_BROWN;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("calcite")) {
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_WHITE;
            destroyTime = strength * 0.75F;
            explosionResistance = strength;
        } else if (name.contains("basalt")) {
            soundType = SoundType.BASALT;
            mapColor = MapColor.COLOR_BLACK;
            destroyTime = strength * 0.9F;
            explosionResistance = strength;
        } else {
            soundType = SoundType.STONE;
            mapColor = MapColor.STONE;
            destroyTime = strength;
            explosionResistance = strength;
        }
        return Services.REGISTRY.registerBlockWithItem(name, _ -> new MDExperienceBlock(intProvider, BlockBehaviour.Properties
                .ofFullCopy(Blocks.STONE)
                .requiresCorrectToolForDrops()
                .sound(soundType)
                .mapColor(mapColor)
                .destroyTime(destroyTime)
                .explosionResistance(explosionResistance)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDRedstoneOreBlock> redstoneOres(String name, IntProvider intProvider, float strength) {
        //Same as for OreBlocks, but for RedstoneOreBlocks
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("deepslate")) {
            soundType = SoundType.DEEPSLATE;
            mapColor = MapColor.DEEPSLATE;
            destroyTime = strength * 1.5F;
            explosionResistance = strength;
        } else if (name.contains("tuff")){
            soundType = SoundType.TUFF;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("granite")){
            soundType = SoundType.STONE;
            mapColor = MapColor.DIRT;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("diorite")){
            soundType = SoundType.STONE;
            mapColor = MapColor.QUARTZ;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("andesite")){
            soundType = SoundType.STONE;
            mapColor = MapColor.TERRACOTTA_GRAY;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("dripstone")){
            soundType = SoundType.DRIPSTONE_BLOCK;
            mapColor = MapColor.TERRACOTTA_BROWN;
            destroyTime = strength;
            explosionResistance = strength;
        } else if (name.contains("calcite")){
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_WHITE;
            destroyTime = strength * 0.75F;
            explosionResistance = strength;
        } else {
            soundType = SoundType.STONE;
            mapColor = MapColor.STONE;
            destroyTime = strength;
            explosionResistance = strength;
        }
        return Services.REGISTRY.registerBlockWithItem(name, _ -> new MDRedstoneOreBlock(intProvider, BlockBehaviour.Properties
                .ofFullCopy(Blocks.REDSTONE_ORE)
                .requiresCorrectToolForDrops()
                .sound(soundType)
                .mapColor(mapColor)
                .destroyTime(destroyTime)
                .explosionResistance(explosionResistance)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDHorizontalPaneBlock> horizontalPane(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDHorizontalPaneBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    static DyeColor getDyeColor(String name) { // Sets the DyeColor
        DyeColor dyeColor;
        if (name.contains("white")) dyeColor = DyeColor.WHITE;
        else if (name.contains("light_gray_")) dyeColor = DyeColor.LIGHT_GRAY;
        else if (name.contains("gray_")) dyeColor = DyeColor.GRAY;
        else if (name.contains("black_")) dyeColor = DyeColor.BLACK;
        else if (name.contains("brown_")) dyeColor = DyeColor.BROWN;
        else if (name.contains("orange_")) dyeColor = DyeColor.ORANGE;
        else if (name.contains("yellow_")) dyeColor = DyeColor.YELLOW;
        else if (name.contains("lime_")) dyeColor = DyeColor.LIME;
        else if (name.contains("green_")) dyeColor = DyeColor.GREEN;
        else if (name.contains("cyan_")) dyeColor = DyeColor.CYAN;
        else if (name.contains("light_blue_")) dyeColor = DyeColor.LIGHT_BLUE;
        else if (name.contains("blue_")) dyeColor = DyeColor.BLUE;
        else if (name.contains("purple_")) dyeColor = DyeColor.PURPLE;
        else if (name.contains("magenta_")) dyeColor = DyeColor.MAGENTA;
        else if (name.contains("pink_")) dyeColor = DyeColor.PINK;
        else dyeColor = DyeColor.RED;
        return dyeColor;
    }

    static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> stainedHorizontalPane(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStainedHorizontalPaneBlock(
                        BlockBehaviour
                                .Properties.ofFullCopy(base.get())
                                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))),
                        getDyeColor(name)));
    }
    static BlockWithItemRegistryHandle<MDBlock> coloredLamp(String name) {
        return block(name, properties -> new MDBlock(properties
                .lightLevel((_) -> 15)
                .strength(0.3F)
                .sound(SoundType.GLASS)
                .mapColor(getDyeColor(name))
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }

    //Main Registry Body

    //Stone Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> STONE_WALL =
            wall("stone_wall", () -> Blocks.STONE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> SMOOTH_STONE_STAIRS =
           stairs("smooth_stone_stairs", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_STONE_WALL =
            wall("smooth_stone_wall", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> SMOOTH_STONE_BUTTON =
            button("smooth_stone_button", () -> Blocks.SMOOTH_STONE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> SMOOTH_STONE_PRESSURE_PLATE =
            pressurePlate("smooth_stone_pressure_plate", () -> Blocks.SMOOTH_STONE);

    public static final BlockWithItemRegistryHandle<MDBlock> STONE_TILES =
           block("stone_tiles",
            properties -> new MDBlock(
                    properties
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_STONE_TILES =
            block("cracked_stone_tiles", () -> MDBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> STONE_TILE_STAIRS =
            stairs("stone_tile_stairs", () -> MDBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> STONE_TILE_SLAB =
            slab("stone_tile_slab", () -> MDBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> STONE_TILE_WALL =
            wall("stone_tile_wall", () -> MDBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> STONE_TILE_FENCE =
            fence("stone_tile_fence", () -> MDBlocks.STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> STONE_TILE_FENCE_GATE =
            fenceGate("stone_tile_fence_gate", () -> MDBlocks.STONE_TILES.block().get(), MDWoodTypes.STONE);

    //Mossy Stone Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_STONE =
            block("mossy_stone",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_STONE_STAIRS =
            stairs("mossy_stone_stairs", () -> MDBlocks.MOSSY_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_STONE_SLAB =
            slab("mossy_stone_slab", () -> MDBlocks.MOSSY_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_STONE_WALL =
            wall("mossy_stone_wall", () -> MDBlocks.MOSSY_STONE.block().get());


    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_SMOOTH_STONE =
            block("mossy_smooth_stone",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_SMOOTH_STONE_STAIRS =
            stairs("mossy_smooth_stone_stairs", () -> MDBlocks.MOSSY_SMOOTH_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_SMOOTH_STONE_SLAB =
            slab("mossy_smooth_stone_slab", () -> MDBlocks.MOSSY_SMOOTH_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_SMOOTH_STONE_WALL =
            wall("mossy_smooth_stone_wall", () -> MDBlocks.MOSSY_SMOOTH_STONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_STONE_TILES =
            block("mossy_stone_tiles",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_STONE_TILE_STAIRS =
            stairs("mossy_stone_tile_stairs", () -> MDBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_STONE_TILE_SLAB =
            slab("mossy_stone_tile_slab", () -> MDBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_STONE_TILE_WALL =
            wall("mossy_stone_tile_wall", () -> MDBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_STONE_TILE_FENCE =
            fence("mossy_stone_tile_fence", () -> MDBlocks.MOSSY_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_STONE_TILE_FENCE_GATE =
            fenceGate("mossy_stone_tile_fence_gate", () -> MDBlocks.MOSSY_STONE_TILES.block().get(), MDWoodTypes.STONE);

    //Deepslate Blocks

    public static final BlockWithItemRegistryHandle<MDStairBlock> DEEPSLATE_STAIRS =
            stairs("deepslate_stairs", () -> Blocks.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> DEEPSLATE_SLAB =
            slab("deepslate_slab", () -> Blocks.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> DEEPSLATE_WALL =
            wall("deepslate_wall", () -> Blocks.DEEPSLATE);

    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_DEEPSLATE_BUTTON =
            button("polished_deepslate_button", () -> Blocks.POLISHED_DEEPSLATE, MDBlockSetTypes.DEEPSLATE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_DEEPSLATE_PRESSURE_PLATE =
            pressurePlate("polished_deepslate_pressure_plate", () -> Blocks.POLISHED_DEEPSLATE, MDBlockSetTypes.DEEPSLATE);

    public static final BlockWithItemRegistryHandle<MDFenceBlock> DEEPSLATE_TILE_FENCE =
            fence("deepslate_tile_fence", () -> Blocks.DEEPSLATE_TILES);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> DEEPSLATE_TILE_FENCE_GATE =
            fenceGate("deepslate_tile_fence_gate", () -> Blocks.DEEPSLATE_TILES, MDWoodTypes.DEEPSLATE);

    //Mossy Deepslate Blocks

    public static final BlockWithItemRegistryHandle<MDRotatedPillarBlock> MOSSY_DEEPSLATE =
            Services.REGISTRY.registerBlockWithItem("mossy_deepslate", _ ->
                    new MDRotatedPillarBlock(
                            BlockBehaviour.Properties
                                    .ofFullCopy(Blocks.DEEPSLATE)
                                    .setId(ResourceKey.create(
                                                    Registries.BLOCK, Identifier.fromNamespaceAndPath(
                                                            Constants.MOD_ID, "mossy_deepslate")
                                            )
                                    )
                    )
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DEEPSLATE_STAIRS =
            stairs("mossy_deepslate_stairs", () -> MDBlocks.MOSSY_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DEEPSLATE_SLAB =
            slab("mossy_deepslate_slab", () -> MDBlocks.MOSSY_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DEEPSLATE_WALL =
            wall("mossy_deepslate_wall", () -> MDBlocks.MOSSY_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_DEEPSLATE =
            block("mossy_cobbled_deepslate", () -> Blocks.COBBLED_DEEPSLATE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_DEEPSLATE_STAIRS =
            stairs("mossy_cobbled_deepslate_stairs", () -> MDBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_DEEPSLATE_SLAB =
            slab("mossy_cobbled_deepslate_slab", () -> MDBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_DEEPSLATE_WALL =
            wall("mossy_cobbled_deepslate_wall", () -> MDBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_DEEPSLATE =
            block("mossy_polished_deepslate", () -> Blocks.POLISHED_DEEPSLATE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_DEEPSLATE_STAIRS =
            stairs("mossy_polished_deepslate_stairs", () -> MDBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_DEEPSLATE_SLAB =
            slab("mossy_polished_deepslate_slab", () -> MDBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_DEEPSLATE_WALL =
            wall("mossy_polished_deepslate_wall", () -> MDBlocks.MOSSY_POLISHED_DEEPSLATE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DEEPSLATE_BRICKS =
            block("mossy_deepslate_bricks", () -> Blocks.DEEPSLATE_BRICKS);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DEEPSLATE_BRICK_STAIRS =
            stairs("mossy_deepslate_brick_stairs", () -> MDBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DEEPSLATE_BRICK_SLAB =
            slab("mossy_deepslate_brick_slab", () -> MDBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DEEPSLATE_BRICK_WALL =
            wall("mossy_deepslate_brick_wall", () -> MDBlocks.MOSSY_DEEPSLATE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DEEPSLATE_TILES =
            block("mossy_deepslate_tiles", () -> Blocks.DEEPSLATE_TILES);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DEEPSLATE_TILE_STAIRS =
            stairs("mossy_deepslate_tile_stairs", () -> MDBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DEEPSLATE_TILE_SLAB =
            slab("mossy_deepslate_tile_slab", () -> MDBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DEEPSLATE_TILE_WALL =
            wall("mossy_deepslate_tile_wall", () -> MDBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_DEEPSLATE_TILE_FENCE =
            fence("mossy_deepslate_tile_fence", () -> MDBlocks.MOSSY_DEEPSLATE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_DEEPSLATE_TILE_FENCE_GATE =
            fenceGate("mossy_deepslate_tile_fence_gate", () -> MDBlocks.MOSSY_DEEPSLATE_TILES.block().get(), MDWoodTypes.DEEPSLATE);

    //Blackstone Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> BLACKSTONE_TILES =
           block("blackstone_tiles",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_BLACKSTONE_TILES =
            block("cracked_blackstone_tiles", () -> MDBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> BLACKSTONE_TILE_STAIRS =
            stairs("blackstone_tile_stairs", () -> MDBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BLACKSTONE_TILE_SLAB =
            slab("blackstone_tile_slab", () -> MDBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BLACKSTONE_TILE_WALL =
            wall("blackstone_tile_wall", () -> MDBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> BLACKSTONE_TILE_FENCE =
            fence("blackstone_tile_fence", () -> MDBlocks.BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> BLACKSTONE_TILE_FENCE_GATE =
            fenceGate("blackstone_tile_fence_gate", () -> MDBlocks.BLACKSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Gilded Blackstone Blocks

    public static final BlockWithItemRegistryHandle<MDStairBlock> GILDED_BLACKSTONE_STAIRS =
            stairs("gilded_blackstone_stairs", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GILDED_BLACKSTONE_SLAB =
            slab("gilded_blackstone_slab", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> GILDED_BLACKSTONE_WALL =
            wall("gilded_blackstone_wall", () -> Blocks.GILDED_BLACKSTONE);

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_GILDED_BLACKSTONE =
            block("polished_gilded_blackstone", () -> Blocks.GILDED_BLACKSTONE);
    public static final BlockWithItemRegistryHandle<MDBlock> CHISELED_POLISHED_GILDED_BLACKSTONE =
            block("chiseled_polished_gilded_blackstone", () -> MDBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_GILDED_BLACKSTONE_STAIRS =
            stairs("polished_gilded_blackstone_stairs", () -> MDBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_GILDED_BLACKSTONE_SLAB =
            slab("polished_gilded_blackstone_slab", () -> MDBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_GILDED_BLACKSTONE_WALL =
            wall("polished_gilded_blackstone_wall", () -> MDBlocks.POLISHED_GILDED_BLACKSTONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> GILDED_BLACKSTONE_BRICKS =
            block("gilded_blackstone_bricks", () -> MDBlocks.POLISHED_GILDED_BLACKSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> GILDED_BLACKSTONE_BRICK_STAIRS =
            stairs("gilded_blackstone_brick_stairs", () -> MDBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GILDED_BLACKSTONE_BRICK_SLAB =
            slab("gilded_blackstone_brick_slab", () -> MDBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> GILDED_BLACKSTONE_BRICK_WALL =
            wall("gilded_blackstone_brick_wall", () -> MDBlocks.GILDED_BLACKSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> GILDED_BLACKSTONE_TILES =
            block("gilded_blackstone_tiles", () -> MDBlocks.GILDED_BLACKSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> GILDED_BLACKSTONE_TILE_STAIRS =
            stairs("gilded_blackstone_tile_stairs", () -> MDBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GILDED_BLACKSTONE_TILE_SLAB =
            slab("gilded_blackstone_tile_slab", () -> MDBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> GILDED_BLACKSTONE_TILE_WALL =
            wall("gilded_blackstone_tile_wall", () -> MDBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> GILDED_BLACKSTONE_TILE_FENCE =
            fence("gilded_blackstone_tile_fence", () -> MDBlocks.GILDED_BLACKSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> GILDED_BLACKSTONE_TILE_FENCE_GATE =
            fenceGate("gilded_blackstone_tile_fence_gate", () -> MDBlocks.GILDED_BLACKSTONE_TILES.block().get(), MDWoodTypes.GILDED_BLACKSTONE);

    //Tuff blocks

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_TUFF =
            block("cobbled_tuff", () -> Blocks.TUFF);
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_TUFF_STAIRS =
            stairs("cobbled_tuff_stairs", () -> MDBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_TUFF_SLAB =
            slab("cobbled_tuff_slab", () -> MDBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_TUFF_WALL =
            wall("cobbled_tuff_wall", () -> MDBlocks.COBBLED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_TUFF_BUTTON =
            button("polished_tuff_button", () -> Blocks.POLISHED_TUFF, MDBlockSetTypes.TUFF);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_TUFF_PRESSURE_PLATE =
            pressurePlate("polished_tuff_pressure_plate", () -> Blocks.POLISHED_TUFF, MDBlockSetTypes.TUFF);

    public static final BlockWithItemRegistryHandle<MDBlock> TUFF_TILES =
            block("tuff_tiles", () -> Blocks.TUFF_BRICKS);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_TUFF_TILES =
            block("cracked_tuff_tiles", () -> MDBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> TUFF_TILE_STAIRS =
            stairs("tuff_tile_stairs", () -> MDBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> TUFF_TILE_SLAB =
            slab("tuff_tile_slab", () -> MDBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> TUFF_TILE_WALL =
            wall("tuff_tile_wall", () -> MDBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> TUFF_TILE_FENCE =
            fence("tuff_tile_fence", () -> MDBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> TUFF_TILE_FENCE_GATE =
            fenceGate("tuff_tile_fence_gate", () -> MDBlocks.TUFF_TILES.block().get(), MDWoodTypes.TUFF);

    //Mossy Tuff Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_TUFF =
            block("mossy_tuff", () -> Blocks.TUFF);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_TUFF_STAIRS =
            stairs("mossy_tuff_stairs", () -> MDBlocks.MOSSY_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_TUFF_SLAB =
            slab("mossy_tuff_slab", () -> MDBlocks.MOSSY_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_TUFF_WALL =
            wall("mossy_tuff_wall", () -> MDBlocks.MOSSY_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_TUFF =
            block("mossy_cobbled_tuff", () -> MDBlocks.COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_TUFF_STAIRS =
            stairs("mossy_cobbled_tuff_stairs", () -> MDBlocks.MOSSY_COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_TUFF_SLAB =
            slab("mossy_cobbled_tuff_slab", () -> MDBlocks.MOSSY_COBBLED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_TUFF_WALL =
            wall("mossy_cobbled_tuff_wall", () -> MDBlocks.MOSSY_COBBLED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_TUFF =
            block("mossy_polished_tuff", () -> Blocks.POLISHED_TUFF);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_TUFF_STAIRS =
            stairs("mossy_polished_tuff_stairs", () -> MDBlocks.MOSSY_POLISHED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_TUFF_SLAB =
            slab("mossy_polished_tuff_slab", () -> MDBlocks.MOSSY_POLISHED_TUFF.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_TUFF_WALL =
            wall("mossy_polished_tuff_wall", () -> MDBlocks.MOSSY_POLISHED_TUFF.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_TUFF_BRICKS =
            block("mossy_tuff_bricks", () -> Blocks.TUFF_BRICKS);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_TUFF_BRICK_STAIRS =
            stairs("mossy_tuff_brick_stairs", () -> MDBlocks.MOSSY_TUFF_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_TUFF_BRICK_SLAB =
            slab("mossy_tuff_brick_slab", () -> MDBlocks.MOSSY_TUFF_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_TUFF_BRICK_WALL =
            wall("mossy_tuff_brick_wall", () -> MDBlocks.MOSSY_TUFF_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_TUFF_TILES =
            block("mossy_tuff_tiles", () -> MDBlocks.TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_TUFF_TILE_STAIRS =
            stairs("mossy_tuff_tile_stairs", () -> MDBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_TUFF_TILE_SLAB =
            slab("mossy_tuff_tile_slab", () -> MDBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_TUFF_TILE_WALL =
            wall("mossy_tuff_tile_wall", () -> MDBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_TUFF_TILE_FENCE =
            fence("mossy_tuff_tile_fence", () -> MDBlocks.MOSSY_TUFF_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_TUFF_TILE_FENCE_GATE =
            fenceGate("mossy_tuff_tile_fence_gate", () -> MDBlocks.MOSSY_TUFF_TILES.block().get(), MDWoodTypes.TUFF);

    //Granite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_GRANITE =
            block("cobbled_granite", () -> Blocks.GRANITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_GRANITE_STAIRS =
            stairs("cobbled_granite_stairs", () -> MDBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_GRANITE_SLAB =
            slab("cobbled_granite_slab", () -> MDBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_GRANITE_WALL =
            wall("cobbled_granite_wall", () -> MDBlocks.COBBLED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_GRANITE_WALL =
            wall("polished_granite_wall", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_GRANITE_BUTTON =
            button("polished_granite_button", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_GRANITE_PRESSURE_PLATE =
           pressurePlate("polished_granite_pressure_plate", () -> Blocks.POLISHED_GRANITE);

    public static final BlockWithItemRegistryHandle<MDBlock> GRANITE_BRICKS =
            block("granite_bricks", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_GRANITE_BRICKS =
            block("cracked_granite_bricks", () -> MDBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> GRANITE_BRICK_STAIRS =
            stairs("granite_brick_stairs", () -> MDBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GRANITE_BRICK_SLAB =
            slab("granite_brick_slab", () -> MDBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> GRANITE_BRICK_WALL =
            wall("granite_brick_wall", () -> MDBlocks.GRANITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> GRANITE_TILES =
            block("granite_tiles", () -> MDBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_GRANITE_TILES =
            block("cracked_granite_tiles", () -> MDBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> GRANITE_TILE_STAIRS =
            stairs("granite_tile_stairs", () -> MDBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GRANITE_TILE_SLAB =
            slab("granite_tile_slab", () -> MDBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> GRANITE_TILE_WALL =
            wall("granite_tile_wall", () -> MDBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> GRANITE_TILE_FENCE =
            fence("granite_tile_fence", () -> MDBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> GRANITE_TILE_FENCE_GATE =
            fenceGate("granite_tile_fence_gate", () -> MDBlocks.GRANITE_TILES.block().get());

    //Mossy Granite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_GRANITE =
            block("mossy_granite", () -> Blocks.GRANITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_GRANITE_STAIRS =
            stairs("mossy_granite_stairs", () -> MDBlocks.MOSSY_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_GRANITE_SLAB =
            slab("mossy_granite_slab", () -> MDBlocks.MOSSY_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_GRANITE_WALL =
            wall("mossy_granite_wall", () -> MDBlocks.MOSSY_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_GRANITE =
            block("mossy_cobbled_granite", () -> MDBlocks.COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_GRANITE_STAIRS =
            stairs("mossy_cobbled_granite_stairs", () -> MDBlocks.MOSSY_COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_GRANITE_SLAB =
            slab("mossy_cobbled_granite_slab", () -> MDBlocks.MOSSY_COBBLED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_GRANITE_WALL =
            wall("mossy_cobbled_granite_wall", () -> MDBlocks.MOSSY_COBBLED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_GRANITE =
            block("mossy_polished_granite", () -> Blocks.POLISHED_GRANITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_GRANITE_STAIRS =
            stairs("mossy_polished_granite_stairs", () -> MDBlocks.MOSSY_POLISHED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_GRANITE_SLAB =
            slab("mossy_polished_granite_slab", () -> MDBlocks.MOSSY_POLISHED_GRANITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_GRANITE_WALL =
            wall("mossy_polished_granite_wall", () -> MDBlocks.MOSSY_POLISHED_GRANITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_GRANITE_BRICKS =
            block("mossy_granite_bricks", () -> MDBlocks.GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_GRANITE_BRICK_STAIRS =
            stairs("mossy_granite_brick_stairs", () -> MDBlocks.MOSSY_GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_GRANITE_BRICK_SLAB =
            slab("mossy_granite_brick_slab", () -> MDBlocks.MOSSY_GRANITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_GRANITE_BRICK_WALL =
            wall("mossy_granite_brick_wall", () -> MDBlocks.MOSSY_GRANITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_GRANITE_TILES =
            block("mossy_granite_tiles", () -> MDBlocks.GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_GRANITE_TILE_STAIRS =
            stairs("mossy_granite_tile_stairs", () -> MDBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_GRANITE_TILE_SLAB =
            slab("mossy_granite_tile_slab", () -> MDBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_GRANITE_TILE_WALL =
            wall("mossy_granite_tile_wall", () -> MDBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_GRANITE_TILE_FENCE =
            fence("mossy_granite_tile_fence", () -> MDBlocks.MOSSY_GRANITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_GRANITE_TILE_FENCE_GATE =
            fenceGate("mossy_granite_tile_fence_gate", () -> MDBlocks.MOSSY_GRANITE_TILES.block().get(), MDWoodTypes.STONE);

    //Diorite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_DIORITE =
            block("cobbled_diorite", () -> Blocks.DIORITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_DIORITE_STAIRS =
            stairs("cobbled_diorite_stairs", () -> MDBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_DIORITE_SLAB =
            slab("cobbled_diorite_slab", () -> MDBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_DIORITE_WALL =
            wall("cobbled_diorite_wall", () -> MDBlocks.COBBLED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_DIORITE_WALL =
            wall("polished_diorite_wall", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_DIORITE_BUTTON =
            button("polished_diorite_button", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_DIORITE_PRESSURE_PLATE =
            pressurePlate("polished_diorite_pressure_plate", () -> Blocks.POLISHED_DIORITE);

    public static final BlockWithItemRegistryHandle<MDBlock> DIORITE_BRICKS =
            block("diorite_bricks", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_DIORITE_BRICKS =
            block("cracked_diorite_bricks", () -> MDBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> DIORITE_BRICK_STAIRS =
            stairs("diorite_brick_stairs", () -> MDBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> DIORITE_BRICK_SLAB =
            slab("diorite_brick_slab", () -> MDBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> DIORITE_BRICK_WALL =
            wall("diorite_brick_wall", () -> MDBlocks.DIORITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> DIORITE_TILES =
            block("diorite_tiles", () -> MDBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_DIORITE_TILES =
            block("cracked_diorite_tiles", () -> MDBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> DIORITE_TILE_STAIRS =
            stairs("diorite_tile_stairs", () -> MDBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> DIORITE_TILE_SLAB =
            slab("diorite_tile_slab", () -> MDBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> DIORITE_TILE_WALL =
            wall("diorite_tile_wall", () -> MDBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> DIORITE_TILE_FENCE =
            fence("diorite_tile_fence", () -> MDBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> DIORITE_TILE_FENCE_GATE =
            fenceGate("diorite_tile_fence_gate", () -> MDBlocks.DIORITE_TILES.block().get());

    //Mossy Diorite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DIORITE =
            block("mossy_diorite", () -> Blocks.DIORITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DIORITE_STAIRS =
            stairs("mossy_diorite_stairs", () -> MDBlocks.MOSSY_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DIORITE_SLAB =
            slab("mossy_diorite_slab", () -> MDBlocks.MOSSY_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DIORITE_WALL =
            wall("mossy_diorite_wall", () -> MDBlocks.MOSSY_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_DIORITE =
            block("mossy_cobbled_diorite", () -> MDBlocks.COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_DIORITE_STAIRS =
            stairs("mossy_cobbled_diorite_stairs", () -> MDBlocks.MOSSY_COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_DIORITE_SLAB =
            slab("mossy_cobbled_diorite_slab", () -> MDBlocks.MOSSY_COBBLED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_DIORITE_WALL =
            wall("mossy_cobbled_diorite_wall", () -> MDBlocks.MOSSY_COBBLED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_DIORITE =
            block("mossy_polished_diorite", () -> Blocks.POLISHED_DIORITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_DIORITE_STAIRS =
            stairs("mossy_polished_diorite_stairs", () -> MDBlocks.MOSSY_POLISHED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_DIORITE_SLAB =
            slab("mossy_polished_diorite_slab", () -> MDBlocks.MOSSY_POLISHED_DIORITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_DIORITE_WALL =
            wall("mossy_polished_diorite_wall", () -> MDBlocks.MOSSY_POLISHED_DIORITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DIORITE_BRICKS =
            block("mossy_diorite_bricks", () -> MDBlocks.DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DIORITE_BRICK_STAIRS =
            stairs("mossy_diorite_brick_stairs", () -> MDBlocks.MOSSY_DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DIORITE_BRICK_SLAB =
            slab("mossy_diorite_brick_slab", () -> MDBlocks.MOSSY_DIORITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DIORITE_BRICK_WALL =
            wall("mossy_diorite_brick_wall", () -> MDBlocks.MOSSY_DIORITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DIORITE_TILES =
            block("mossy_diorite_tiles", () -> MDBlocks.DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DIORITE_TILE_STAIRS =
            stairs("mossy_diorite_tile_stairs", () -> MDBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DIORITE_TILE_SLAB =
            slab("mossy_diorite_tile_slab", () -> MDBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DIORITE_TILE_WALL =
            wall("mossy_diorite_tile_wall", () -> MDBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_DIORITE_TILE_FENCE =
            fence("mossy_diorite_tile_fence", () -> MDBlocks.MOSSY_DIORITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_DIORITE_TILE_FENCE_GATE =
            fenceGate("mossy_diorite_tile_fence_gate", () -> MDBlocks.MOSSY_DIORITE_TILES.block().get(), MDWoodTypes.STONE);

    //Andesite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_ANDESITE =
            block("cobbled_andesite", () -> Blocks.ANDESITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_ANDESITE_STAIRS =
            stairs("cobbled_andesite_stairs", () -> MDBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_ANDESITE_SLAB =
            slab("cobbled_andesite_slab", () -> MDBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_ANDESITE_WALL =
            wall("cobbled_andesite_wall", () -> MDBlocks.COBBLED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_ANDESITE_WALL =
            wall("polished_andesite_wall", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_ANDESITE_BUTTON =
            button("polished_andesite_button", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_ANDESITE_PRESSURE_PLATE =
            pressurePlate("polished_andesite_pressure_plate", () -> Blocks.POLISHED_ANDESITE);

    public static final BlockWithItemRegistryHandle<MDBlock> ANDESITE_BRICKS =
            block("andesite_bricks", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_ANDESITE_BRICKS =
            block("cracked_andesite_bricks", () -> MDBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> ANDESITE_BRICK_STAIRS =
            stairs("andesite_brick_stairs", () -> MDBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ANDESITE_BRICK_SLAB =
            slab("andesite_brick_slab", () -> MDBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ANDESITE_BRICK_WALL =
            wall("andesite_brick_wall", () -> MDBlocks.ANDESITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> ANDESITE_TILES =
            block("andesite_tiles", () -> MDBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_ANDESITE_TILES =
            block("cracked_andesite_tiles", () -> MDBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> ANDESITE_TILE_STAIRS =
            stairs("andesite_tile_stairs", () -> MDBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ANDESITE_TILE_SLAB =
            slab("andesite_tile_slab", () -> MDBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ANDESITE_TILE_WALL =
            wall("andesite_tile_wall", () -> MDBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> ANDESITE_TILE_FENCE =
            fence("andesite_tile_fence", () -> MDBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> ANDESITE_TILE_FENCE_GATE =
            fenceGate("andesite_tile_fence_gate", () -> MDBlocks.ANDESITE_TILES.block().get(), MDWoodTypes.STONE);

    //Mossy Andesite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_ANDESITE =
            block("mossy_andesite", () -> Blocks.ANDESITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_ANDESITE_STAIRS =
            stairs("mossy_andesite_stairs", () -> MDBlocks.MOSSY_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_ANDESITE_SLAB =
            slab("mossy_andesite_slab", () -> MDBlocks.MOSSY_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_ANDESITE_WALL =
            wall("mossy_andesite_wall", () -> MDBlocks.MOSSY_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_ANDESITE =
            block("mossy_cobbled_andesite", () -> MDBlocks.COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_ANDESITE_STAIRS =
            stairs("mossy_cobbled_andesite_stairs", () -> MDBlocks.MOSSY_COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_ANDESITE_SLAB =
            slab("mossy_cobbled_andesite_slab", () -> MDBlocks.MOSSY_COBBLED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_ANDESITE_WALL =
            wall("mossy_cobbled_andesite_wall", () -> MDBlocks.MOSSY_COBBLED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_ANDESITE =
            block("mossy_polished_andesite", () -> Blocks.POLISHED_ANDESITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_ANDESITE_STAIRS =
            stairs("mossy_polished_andesite_stairs", () -> MDBlocks.MOSSY_POLISHED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_ANDESITE_SLAB =
            slab("mossy_polished_andesite_slab", () -> MDBlocks.MOSSY_POLISHED_ANDESITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_ANDESITE_WALL =
            wall("mossy_polished_andesite_wall", () -> MDBlocks.MOSSY_POLISHED_ANDESITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_ANDESITE_BRICKS =
            block("mossy_andesite_bricks", () -> MDBlocks.ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_ANDESITE_BRICK_STAIRS =
            stairs("mossy_andesite_brick_stairs", () -> MDBlocks.MOSSY_ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_ANDESITE_BRICK_SLAB =
            slab("mossy_andesite_brick_slab", () -> MDBlocks.MOSSY_ANDESITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_ANDESITE_BRICK_WALL =
            wall("mossy_andesite_brick_wall", () -> MDBlocks.MOSSY_ANDESITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_ANDESITE_TILES =
            block("mossy_andesite_tiles", () -> MDBlocks.ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_ANDESITE_TILE_STAIRS =
            stairs("mossy_andesite_tile_stairs", () -> MDBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_ANDESITE_TILE_SLAB =
            slab("mossy_andesite_tile_slab", () -> MDBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_ANDESITE_TILE_WALL =
            wall("mossy_andesite_tile_wall", () -> MDBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_ANDESITE_TILE_FENCE =
            fence("mossy_andesite_tile_fence", () -> MDBlocks.MOSSY_ANDESITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_ANDESITE_TILE_FENCE_GATE =
            fenceGate("mossy_andesite_tile_fence_gate", () -> MDBlocks.MOSSY_ANDESITE_TILES.block().get(), MDWoodTypes.STONE);

    //Dripstone Blocks

    public static final BlockWithItemRegistryHandle<MDSlabBlock> DRIPSTONE_SLAB =
            slab("dripstone_slab", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDStairBlock> DRIPSTONE_STAIRS =
            stairs("dripstone_stairs", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> DRIPSTONE_WALL =
            wall("dripstone_wall", () -> Blocks.DRIPSTONE_BLOCK);

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_DRIPSTONE =
            block("cobbled_dripstone", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_DRIPSTONE_STAIRS =
            stairs("cobbled_dripstone_stairs", () -> MDBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_DRIPSTONE_SLAB =
            slab("cobbled_dripstone_slab", () -> MDBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_DRIPSTONE_WALL =
            wall("cobbled_dripstone_wall", () -> MDBlocks.COBBLED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_DRIPSTONE =
            block("polished_dripstone", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_DRIPSTONE_STAIRS =
            stairs("polished_dripstone_stairs", () -> MDBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_DRIPSTONE_SLAB =
            slab("polished_dripstone_slab", () -> MDBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_DRIPSTONE_WALL =
            wall("polished_dripstone_wall", () -> MDBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_DRIPSTONE_BUTTON =
            button("polished_dripstone_button", () -> MDBlocks.POLISHED_DRIPSTONE.block().get(), MDBlockSetTypes.DRIPSTONE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_DRIPSTONE_PRESSURE_PLATE =
            pressurePlate("polished_dripstone_pressure_plate", () -> MDBlocks.POLISHED_DRIPSTONE.block().get(), MDBlockSetTypes.DRIPSTONE);

    public static final BlockWithItemRegistryHandle<MDBlock> DRIPSTONE_BRICKS =
            block("dripstone_bricks", () -> MDBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_DRIPSTONE_BRICKS =
            block("cracked_dripstone_bricks", () -> MDBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> DRIPSTONE_BRICK_STAIRS =
            stairs("dripstone_brick_stairs", () -> MDBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> DRIPSTONE_BRICK_SLAB =
            slab("dripstone_brick_slab", () -> MDBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> DRIPSTONE_BRICK_WALL =
            wall("dripstone_brick_wall", () -> MDBlocks.DRIPSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> DRIPSTONE_TILES =
            block("dripstone_tiles", () -> MDBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_DRIPSTONE_TILES =
            block("cracked_dripstone_tiles", () -> MDBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> DRIPSTONE_TILE_STAIRS =
            stairs("dripstone_tile_stairs", () -> MDBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> DRIPSTONE_TILE_SLAB =
            slab("dripstone_tile_slab", () -> MDBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> DRIPSTONE_TILE_WALL =
            wall("dripstone_tile_wall", () -> MDBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> DRIPSTONE_TILE_FENCE =
            fence("dripstone_tile_fence", () -> MDBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> DRIPSTONE_TILE_FENCE_GATE =
            fenceGate("dripstone_tile_fence_gate", () -> MDBlocks.DRIPSTONE_TILES.block().get(), MDWoodTypes.DRIPSTONE);

    //Mossy Dripstone Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DRIPSTONE_BLOCK =
            block("mossy_dripstone_block", () -> Blocks.DRIPSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DRIPSTONE_STAIRS =
            stairs("mossy_dripstone_stairs", () -> MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DRIPSTONE_SLAB =
            slab("mossy_dripstone_slab", () -> MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DRIPSTONE_WALL =
            wall("mossy_dripstone_wall", () -> MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_DRIPSTONE =
            block("mossy_cobbled_dripstone", () -> MDBlocks.COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_DRIPSTONE_STAIRS =
            stairs("mossy_cobbled_dripstone_stairs", () -> MDBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_DRIPSTONE_SLAB =
            slab("mossy_cobbled_dripstone_slab", () -> MDBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_DRIPSTONE_WALL =
            wall("mossy_cobbled_dripstone_wall", () -> MDBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_DRIPSTONE =
            block("mossy_polished_dripstone", () -> MDBlocks.POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_DRIPSTONE_STAIRS =
            stairs("mossy_polished_dripstone_stairs", () -> MDBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_DRIPSTONE_SLAB =
            slab("mossy_polished_dripstone_slab", () -> MDBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_DRIPSTONE_WALL =
            wall("mossy_polished_dripstone_wall", () -> MDBlocks.MOSSY_POLISHED_DRIPSTONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DRIPSTONE_BRICKS =
            block("mossy_dripstone_bricks", () -> MDBlocks.DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DRIPSTONE_BRICK_STAIRS =
            stairs("mossy_dripstone_brick_stairs", () -> MDBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DRIPSTONE_BRICK_SLAB =
            slab("mossy_dripstone_brick_slab", () -> MDBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DRIPSTONE_BRICK_WALL =
            wall("mossy_dripstone_brick_wall", () -> MDBlocks.MOSSY_DRIPSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_DRIPSTONE_TILES =
            block("mossy_dripstone_tiles", () -> MDBlocks.DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_DRIPSTONE_TILE_STAIRS =
            stairs("mossy_dripstone_tile_stairs", () -> MDBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_DRIPSTONE_TILE_SLAB =
            slab("mossy_dripstone_tile_slab", () -> MDBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_DRIPSTONE_TILE_WALL =
            wall("mossy_dripstone_tile_wall", () -> MDBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_DRIPSTONE_TILE_FENCE =
            fence("mossy_dripstone_tile_fence", () -> MDBlocks.MOSSY_DRIPSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_DRIPSTONE_TILE_FENCE_GATE =
            fenceGate("mossy_dripstone_tile_fence_gate", () -> MDBlocks.MOSSY_DRIPSTONE_TILES.block().get(), MDWoodTypes.DRIPSTONE);

    //Calcite Blocks

    public static final BlockWithItemRegistryHandle<MDSlabBlock> CALCITE_SLAB =
            slab("calcite_slab", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> CALCITE_STAIRS =
            stairs("calcite_stairs", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> CALCITE_WALL =
            wall("calcite_wall", () -> Blocks.CALCITE);

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_CALCITE =
            block("cobbled_calcite", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_CALCITE_STAIRS =
            stairs("cobbled_calcite_stairs", () -> MDBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_CALCITE_SLAB =
            slab("cobbled_calcite_slab", () -> MDBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_CALCITE_WALL =
            wall("cobbled_calcite_wall", () -> MDBlocks.COBBLED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_CALCITE =
            block("polished_calcite",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.CALCITE)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_CALCITE_STAIRS =
            stairs("polished_calcite_stairs", () -> MDBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_CALCITE_SLAB =
            slab("polished_calcite_slab", () -> MDBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_CALCITE_WALL =
            wall("polished_calcite_wall", () -> MDBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_CALCITE_BUTTON =
            button("polished_calcite_button", () -> MDBlocks.POLISHED_CALCITE.block().get(), MDBlockSetTypes.CALCITE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_CALCITE_PRESSURE_PLATE =
            pressurePlate("polished_calcite_pressure_plate", () -> MDBlocks.POLISHED_CALCITE.block().get(), MDBlockSetTypes.CALCITE);

    public static final BlockWithItemRegistryHandle<MDBlock> CALCITE_BRICKS =
            block("calcite_bricks", () -> MDBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_CALCITE_BRICKS =
            block("cracked_calcite_bricks", () -> MDBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> CALCITE_BRICK_STAIRS =
            stairs("calcite_brick_stairs", () -> MDBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CALCITE_BRICK_SLAB =
            slab("calcite_brick_slab", () -> MDBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CALCITE_BRICK_WALL =
            wall("calcite_brick_wall", () -> MDBlocks.CALCITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> CALCITE_TILES =
            block("calcite_tiles", () -> MDBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_CALCITE_TILES =
            block("cracked_calcite_tiles", () -> MDBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> CALCITE_TILE_STAIRS =
            stairs("calcite_tile_stairs", () -> MDBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CALCITE_TILE_SLAB =
            slab("calcite_tile_slab", () -> MDBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CALCITE_TILE_WALL =
            wall("calcite_tile_wall", () -> MDBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> CALCITE_TILE_FENCE =
            fence("calcite_tile_fence", () -> MDBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> CALCITE_TILE_FENCE_GATE =
            fenceGate("calcite_tile_fence_gate", () -> MDBlocks.CALCITE_TILES.block().get(), MDWoodTypes.CALCITE);

    //Mossy Andesite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_CALCITE =
            block("mossy_calcite", () -> Blocks.CALCITE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_CALCITE_STAIRS =
            stairs("mossy_calcite_stairs", () -> MDBlocks.MOSSY_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_CALCITE_SLAB =
            slab("mossy_calcite_slab", () -> MDBlocks.MOSSY_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_CALCITE_WALL =
            wall("mossy_calcite_wall", () -> MDBlocks.MOSSY_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_CALCITE =
            block("mossy_cobbled_calcite", () -> MDBlocks.COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_CALCITE_STAIRS =
            stairs("mossy_cobbled_calcite_stairs", () -> MDBlocks.MOSSY_COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_CALCITE_SLAB =
            slab("mossy_cobbled_calcite_slab", () -> MDBlocks.MOSSY_COBBLED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_CALCITE_WALL =
            wall("mossy_cobbled_calcite_wall", () -> MDBlocks.MOSSY_COBBLED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_CALCITE =
            block("mossy_polished_calcite", () -> MDBlocks.POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_CALCITE_STAIRS =
            stairs("mossy_polished_calcite_stairs", () -> MDBlocks.MOSSY_POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_CALCITE_SLAB =
            slab("mossy_polished_calcite_slab", () -> MDBlocks.MOSSY_POLISHED_CALCITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_CALCITE_WALL =
            wall("mossy_polished_calcite_wall", () -> MDBlocks.MOSSY_POLISHED_CALCITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_CALCITE_BRICKS =
            block("mossy_calcite_bricks", () -> MDBlocks.CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_CALCITE_BRICK_STAIRS =
            stairs("mossy_calcite_brick_stairs", () -> MDBlocks.MOSSY_CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_CALCITE_BRICK_SLAB =
            slab("mossy_calcite_brick_slab", () -> MDBlocks.MOSSY_CALCITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_CALCITE_BRICK_WALL =
            wall("mossy_calcite_brick_wall", () -> MDBlocks.MOSSY_CALCITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_CALCITE_TILES =
            block("mossy_calcite_tiles", () -> MDBlocks.CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_CALCITE_TILE_STAIRS =
            stairs("mossy_calcite_tile_stairs", () -> MDBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_CALCITE_TILE_SLAB =
            slab("mossy_calcite_tile_slab", () -> MDBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_CALCITE_TILE_WALL =
            wall("mossy_calcite_tile_wall", () -> MDBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_CALCITE_TILE_FENCE =
            fence("mossy_calcite_tile_fence", () -> MDBlocks.MOSSY_CALCITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_CALCITE_TILE_FENCE_GATE =
            fenceGate("mossy_calcite_tile_fence_gate", () -> MDBlocks.MOSSY_CALCITE_TILES.block().get(), MDWoodTypes.CALCITE);

//Basalt Blocks

    public static final BlockWithItemRegistryHandle<MDStairBlock> SMOOTH_BASALT_STAIRS =
            stairs("smooth_basalt_stairs", () -> Blocks.SMOOTH_BASALT);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SMOOTH_BASALT_SLAB =
            slab("smooth_basalt_slab", () -> Blocks.SMOOTH_BASALT);
    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_BASALT_WALL =
            wall("smooth_basalt_wall", () -> Blocks.SMOOTH_BASALT);

    public static final BlockWithItemRegistryHandle<MDStairBlock> BASALT_STAIRS =
            stairs("basalt_stairs", () -> Blocks.BASALT);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BASALT_SLAB =
            slab("basalt_slab", () -> Blocks.BASALT);
    public static final BlockWithItemRegistryHandle<MDWallBlock> BASALT_WALL =
            wall("basalt_wall", () -> Blocks.BASALT);

    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_BASALT_STAIRS =
            stairs("polished_basalt_stairs", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_BASALT_SLAB =
            slab("polished_basalt_slab", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_BASALT_WALL =
            wall("polished_basalt_wall", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_BASALT_BUTTON =
            button("polished_basalt_button", () -> Blocks.POLISHED_BASALT, MDBlockSetTypes.BASALT);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_BASALT_PRESSURE_PLATE =
            pressurePlate("polished_basalt_pressure_plate", () -> Blocks.POLISHED_BASALT, MDBlockSetTypes.BASALT);

    public static final BlockWithItemRegistryHandle<MDBlock> BASALT_BRICKS =
            block("basalt_bricks", () -> Blocks.POLISHED_BASALT);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_BASALT_BRICKS =
            block("cracked_basalt_bricks", () -> MDBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> BASALT_BRICK_STAIRS =
            stairs("basalt_brick_stairs", () -> MDBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BASALT_BRICK_SLAB =
            slab("basalt_brick_slab", () -> MDBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BASALT_BRICK_WALL =
            wall("basalt_brick_wall", () -> MDBlocks.BASALT_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> BASALT_TILES =
            block("basalt_tiles", () -> MDBlocks.BASALT_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_BASALT_TILES =
            block("cracked_basalt_tiles", () -> MDBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> BASALT_TILE_STAIRS =
            stairs("basalt_tile_stairs", () -> MDBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BASALT_TILE_SLAB =
            slab("basalt_tile_slab", () -> MDBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BASALT_TILE_WALL =
            wall("basalt_tile_wall", () -> MDBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> BASALT_TILE_FENCE =
            fence("basalt_tile_fence", () -> MDBlocks.BASALT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> BASALT_TILE_FENCE_GATE =
            fenceGate("basalt_tile_fence_gate", () -> MDBlocks.BASALT_TILES.block().get(), MDWoodTypes.BASALT);

    //Endstone Blocks

    public static final BlockWithItemRegistryHandle<MDStairBlock> END_STONE_STAIRS =
            stairs("end_stone_stairs", () -> Blocks.END_STONE);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> END_STONE_SLAB =
            slab("end_stone_slab", () -> Blocks.END_STONE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> END_STONE_WALL =
            wall("end_stone_wall", () -> Blocks.END_STONE);

    public static final BlockWithItemRegistryHandle<MDBlock> SMOOTH_END_STONE =
            block("smooth_end_stone",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(4.0F, 9.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> SMOOTH_END_STONE_STAIRS =
            stairs("smooth_end_stone_stairs", () -> MDBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SMOOTH_END_STONE_SLAB =
            slab("smooth_end_stone_slab", () -> MDBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_END_STONE_WALL =
            wall("smooth_end_stone_wall", () -> MDBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> SMOOTH_END_STONE_BUTTON =
            button("smooth_end_stone_button", () -> MDBlocks.SMOOTH_END_STONE.block().get());
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> SMOOTH_END_STONE_PRESSURE_PLATE =
            pressurePlate("smooth_end_stone_pressure_plate", () -> MDBlocks.SMOOTH_END_STONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> END_STONE_TILES =
            block("end_stone_tiles", () -> Blocks.END_STONE_BRICKS);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_END_STONE_TILES =
            block("cracked_end_stone_tiles", () -> MDBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> END_STONE_TILE_STAIRS =
            stairs("end_stone_tile_stairs", () -> MDBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> END_STONE_TILE_SLAB =
            slab("end_stone_tile_slab", () -> MDBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> END_STONE_TILE_WALL =
            wall("end_stone_tile_wall", () -> MDBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> END_STONE_TILE_FENCE =
            fence("end_stone_tile_fence", () -> MDBlocks.END_STONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> END_STONE_TILE_FENCE_GATE =
            fenceGate("end_stone_tile_fence_gate", () -> MDBlocks.END_STONE_TILES.block().get(), MDWoodTypes.STONE);

    //Netherrack Blocks

    public static final BlockWithItemRegistryHandle<MDStairBlock> NETHERRACK_STAIRS =
            stairs("netherrack_stairs", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> NETHERRACK_SLAB =
            slab("netherrack_slab", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> NETHERRACK_WALL =
            wall("netherrack_wall", () -> Blocks.NETHERRACK);

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_NETHERRACK =
            block("polished_netherrack", () -> Blocks.NETHERRACK);
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_NETHERRACK_STAIRS =
            stairs("polished_netherrack_stairs", () -> MDBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_NETHERRACK_SLAB =
            slab("polished_netherrack_slab", () -> MDBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_NETHERRACK_WALL =
            wall("polished_netherrack_wall", () -> MDBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_NETHERRACK_BUTTON =
            button("polished_netherrack_button", () -> MDBlocks.POLISHED_NETHERRACK.block().get(), MDBlockSetTypes.NETHERRACK);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_NETHERRACK_PRESSURE_PLATE =
            pressurePlate("polished_netherrack_pressure_plate", () -> MDBlocks.POLISHED_NETHERRACK.block().get(), MDBlockSetTypes.NETHERRACK);

    public static final BlockWithItemRegistryHandle<MDBlock> NETHERRACK_BRICKS =
            block("netherrack_bricks", () -> MDBlocks.POLISHED_NETHERRACK.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> NETHERRACK_BRICK_STAIRS =
            stairs("netherrack_brick_stairs", () -> MDBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> NETHERRACK_BRICK_SLAB =
            slab("netherrack_brick_slab", () -> MDBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> NETHERRACK_BRICK_WALL =
            wall("netherrack_brick_wall", () -> MDBlocks.NETHERRACK_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> NETHERRACK_TILES =
            block("netherrack_tiles", () -> MDBlocks.NETHERRACK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> NETHERRACK_TILE_STAIRS =
            stairs("netherrack_tile_stairs", () -> MDBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> NETHERRACK_TILE_SLAB =
            slab("netherrack_tile_slab", () -> MDBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> NETHERRACK_TILE_WALL =
            wall("netherrack_tile_wall", () -> MDBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> NETHERRACK_TILE_FENCE =
            fence("netherrack_tile_fence", () -> MDBlocks.NETHERRACK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> NETHERRACK_TILE_FENCE_GATE =
            fenceGate("netherrack_tile_fence_gate", () -> MDBlocks.NETHERRACK_TILES.block().get(), MDWoodTypes.NETHERRACK);

    //Magma Blocks

    public static final BlockWithItemRegistryHandle<MDMagmaStairBlock> MAGMA_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_stairs", MDMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaSlabBlock> MAGMA_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_slab", MDMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaWallBlock> MAGMA_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_wall", MDMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<MDMagmaBlock> POLISHED_MAGMA_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_magma_block", MDMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaStairBlock> POLISHED_MAGMA_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_magma_stairs", MDMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaSlabBlock> POLISHED_MAGMA_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_magma_slab", MDMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaWallBlock> POLISHED_MAGMA_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_magma_wall", MDMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<MDMagmaBlock> MAGMA_BRICKS =
            Services.REGISTRY.registerBlockWithItem("magma_bricks", MDMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaStairBlock> MAGMA_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_brick_stairs", MDMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaSlabBlock> MAGMA_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_brick_slab", MDMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaWallBlock> MAGMA_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_brick_wall", MDMagmaWallBlock::new);

    public static final BlockWithItemRegistryHandle<MDMagmaBlock> MAGMA_TILES =
            Services.REGISTRY.registerBlockWithItem("magma_tiles", MDMagmaBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaStairBlock> MAGMA_TILE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("magma_tile_stairs", MDMagmaStairBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaSlabBlock> MAGMA_TILE_SLAB =
            Services.REGISTRY.registerBlockWithItem("magma_tile_slab", MDMagmaSlabBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaWallBlock> MAGMA_TILE_WALL =
            Services.REGISTRY.registerBlockWithItem("magma_tile_wall", MDMagmaWallBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaFenceBlock> MAGMA_TILE_FENCE =
            Services.REGISTRY.registerBlockWithItem("magma_tile_fence", MDMagmaFenceBlock::new);
    public static final BlockWithItemRegistryHandle<MDMagmaFenceGateBlock> MAGMA_TILE_FENCE_GATE =
            Services.REGISTRY.registerBlockWithItem("magma_tile_fence_gate", MDMagmaFenceGateBlock::new);

    //Packed Mud Blocks

    public static final BlockWithItemRegistryHandle<MDStairBlock> PACKED_MUD_STAIRS =
            stairs("packed_mud_stairs", () -> Blocks.PACKED_MUD);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PACKED_MUD_SLAB =
            slab("packed_mud_slab", () -> Blocks.PACKED_MUD);
    public static final BlockWithItemRegistryHandle<MDWallBlock> PACKED_MUD_WALL =
            wall("packed_mud_wall", () -> Blocks.PACKED_MUD);

    public static final BlockWithItemRegistryHandle<MDBlock> FIRED_MUD_BLOCK =
            block("fired_mud_block",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(1.5F, 4.0F)
                                    .sound(SoundType.MUD_BRICKS)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> FIRED_MUD_STAIRS =
            stairs("fired_mud_stairs", () -> MDBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> FIRED_MUD_SLAB =
            slab("fired_mud_slab", () -> MDBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> FIRED_MUD_WALL =
            wall("fired_mud_wall", () -> MDBlocks.FIRED_MUD_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> FIRED_MUD_BUTTON =
            button("fired_mud_button", () -> MDBlocks.FIRED_MUD_BLOCK.block().get(), MDBlockSetTypes.MUD_BRICKS);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> FIRED_MUD_PRESSURE_PLATE =
            pressurePlate("fired_mud_pressure_plate", () -> MDBlocks.FIRED_MUD_BLOCK.block().get(), MDBlockSetTypes.MUD_BRICKS);

    public static final BlockWithItemRegistryHandle<MDBlock> MUD_TILES =
            block("mud_tiles", () -> Blocks.MUD_BRICKS);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_MUD_TILES =
            block("cracked_mud_tiles", () -> MDBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MUD_TILE_STAIRS =
            stairs("mud_tile_stairs", () -> MDBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MUD_TILE_SLAB =
            slab("mud_tile_slab", () -> MDBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MUD_TILE_WALL =
            wall("mud_tile_wall", () -> MDBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MUD_TILE_FENCE =
            fence("mud_tile_fence", () -> MDBlocks.MUD_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MUD_TILE_FENCE_GATE =
            fenceGate("mud_tile_gence_gate", () -> MDBlocks.MUD_TILES.block().get(), MDWoodTypes.MUD_BRICKS);

    //Sandstone Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_SANDSTONE_WALL =
            wall("smooth_sandstone_wall", () -> Blocks.SMOOTH_SANDSTONE);

    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_SANDSTONE_STAIRS =
            stairs("cut_sandstone_stairs", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_SANDSTONE_WALL =
            wall("cut_sandstone_wall", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> CUT_SANDSTONE_BUTTON =
            button("cut_sandstone_button", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> CUT_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_sandstone_pressure_plate", () -> Blocks.CUT_SANDSTONE);

    public static final BlockWithItemRegistryHandle<MDBlock> SANDSTONE_BRICKS =
            block("sandstone_bricks", () -> Blocks.CUT_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_SANDSTONE_BRICKS =
            block("cracked_sandstone_bricks", () -> MDBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> SANDSTONE_BRICK_STAIRS =
            stairs("sandstone_brick_stairs", () -> MDBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SANDSTONE_BRICK_SLAB =
            slab("sandstone_brick_slab", () -> MDBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SANDSTONE_BRICK_WALL =
            wall("sandstone_brick_wall", () -> MDBlocks.SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> SANDSTONE_TILES =
            block("sandstone_tiles", () -> MDBlocks.SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_SANDSTONE_TILES =
            block("cracked_sandstone_tiles", () -> MDBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> SANDSTONE_TILE_STAIRS =
            stairs("sandstone_tile_stairs", () -> MDBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SANDSTONE_TILE_SLAB =
            slab("sandstone_tile_slab", () -> MDBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SANDSTONE_TILE_WALL =
            wall("sandstone_tile_wall", () -> MDBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> SANDSTONE_TILE_FENCE =
            fence("sandstone_tile_fence", () -> MDBlocks.SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> SANDSTONE_TILE_FENCE_GATE =
            fenceGate("sandstone_tile_fence_gate", () -> MDBlocks.SANDSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Red Sandstone Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_RED_SANDSTONE_WALL =
            wall("smooth_red_sandstone_wall", () -> Blocks.SMOOTH_RED_SANDSTONE);

    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_RED_SANDSTONE_STAIRS =
            stairs("cut_red_sandstone_stairs", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_RED_SANDSTONE_WALL =
            wall("cut_red_sandstone_wall", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> CUT_RED_SANDSTONE_BUTTON =
            button("cut_red_sandstone_button", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> CUT_RED_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_red_sandstone_pressure_plate", () -> Blocks.CUT_RED_SANDSTONE);

    public static final BlockWithItemRegistryHandle<MDBlock> RED_SANDSTONE_BRICKS =
            block("red_sandstone_bricks", () -> Blocks.CUT_RED_SANDSTONE);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_RED_SANDSTONE_BRICKS =
            block("cracked_red_sandstone_bricks", () -> MDBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> RED_SANDSTONE_BRICK_STAIRS =
            stairs("red_sandstone_brick_stairs", () -> MDBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> RED_SANDSTONE_BRICK_SLAB =
            slab("red_sandstone_brick_slab", () -> MDBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> RED_SANDSTONE_BRICK_WALL =
            wall("red_sandstone_brick_wall", () -> MDBlocks.RED_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> RED_SANDSTONE_TILES =
            block("red_sandstone_tiles", () -> MDBlocks.RED_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_RED_SANDSTONE_TILES =
            block("cracked_red_sandstone_tiles", () -> MDBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> RED_SANDSTONE_TILE_STAIRS =
            stairs("red_sandstone_tile_stairs", () -> MDBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> RED_SANDSTONE_TILE_SLAB =
            slab("red_sandstone_tile_slab", () -> MDBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> RED_SANDSTONE_TILE_WALL =
            wall("red_sandstone_tile_wall", () -> MDBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> RED_SANDSTONE_TILE_FENCE =
            fence("red_sandstone_tile_fence", () -> MDBlocks.RED_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> RED_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("red_sandstone_tile_fence_gate", () -> MDBlocks.RED_SANDSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Soul Sandstone

    public static final BlockWithItemRegistryHandle<MDBlock> SOUL_SANDSTONE =
            block("soul_sandstone",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BROWN)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(0.8F)));
    public static final BlockWithItemRegistryHandle<MDBlock> CHISELED_SOUL_SANDSTONE =
            block("chiseled_soul_sandstone", () -> MDBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> SOUL_SANDSTONE_STAIRS =
            stairs("soul_sandstone_stairs", () -> MDBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SOUL_SANDSTONE_SLAB =
            slab("soul_sandstone_slab", () -> MDBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SOUL_SANDSTONE_WALL =
            wall("soul_sandstone_wall", () -> MDBlocks.SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> SMOOTH_SOUL_SANDSTONE =
            block("smooth_soul_sandstone",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BROWN)
                                    .requiresCorrectToolForDrops()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> SMOOTH_SOUL_SANDSTONE_STAIRS =
            stairs("smooth_soul_sandstone_stairs", () -> MDBlocks.SMOOTH_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SMOOTH_SOUL_SANDSTONE_SLAB =
            slab("smooth_soul_sandstone_slab", () -> MDBlocks.SMOOTH_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_SOUL_SANDSTONE_WALL =
            wall("smooth_soul_sandstone_wall", () -> MDBlocks.SMOOTH_SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> CUT_SOUL_SANDSTONE =
            block("cut_soul_sandstone", () -> MDBlocks.SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_SOUL_SANDSTONE_STAIRS =
            stairs("cut_soul_sandstone_stairs", () -> MDBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CUT_SOUL_SANDSTONE_SLAB =
            slab("cut_soul_sandstone_slab", () -> MDBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_SOUL_SANDSTONE_WALL =
            wall("cut_soul_sandstone_wall", () -> MDBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> CUT_SOUL_SANDSTONE_BUTTON =
            button("cut_soul_sandstone_button", () -> MDBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> CUT_SOUL_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_soul_sandstone_pressure_plate", () -> MDBlocks.CUT_SOUL_SANDSTONE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> SOUL_SANDSTONE_BRICKS =
            block("soul_sandstone_bricks", () -> MDBlocks.CUT_SOUL_SANDSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_SOUL_SANDSTONE_BRICKS =
            block("cracked_soul_sandstone_bricks", () -> MDBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> SOUL_SANDSTONE_BRICK_STAIRS =
            stairs("soul_sandstone_brick_stairs", () -> MDBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SOUL_SANDSTONE_BRICK_SLAB =
            slab("soul_sandstone_brick_slab", () -> MDBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SOUL_SANDSTONE_BRICK_WALL =
            wall("soul_sandstone_brick_wall", () -> MDBlocks.SOUL_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> SOUL_SANDSTONE_TILES =
            block("soul_sandstone_tiles", () -> MDBlocks.SOUL_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_SOUL_SANDSTONE_TILES =
            block("cracked_soul_sandstone_tiles", () -> MDBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> SOUL_SANDSTONE_TILE_STAIRS =
            stairs("soul_sandstone_tile_stairs", () -> MDBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SOUL_SANDSTONE_TILE_SLAB =
            slab("soul_sandstone_tile_slab", () -> MDBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SOUL_SANDSTONE_TILE_WALL =
            wall("soul_sandstone_tile_wall", () -> MDBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> SOUL_SANDSTONE_TILE_FENCE =
            fence("soul_sandstone_tile_fence", () -> MDBlocks.SOUL_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> SOUL_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("soul_sandstone_tile_fence_gate", () -> MDBlocks.SOUL_SANDSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Prismarine Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_PRISMARINE =
            block("polished_prismarine", () -> Blocks.PRISMARINE_BRICKS);
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_PRISMARINE_STAIRS =
            stairs("polished_prismarine_stairs", () -> MDBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_PRISMARINE_SLAB =
            slab("polished_prismarine_slab", () -> MDBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_PRISMARINE_WALL =
            wall("polished_prismarine_wall", () -> MDBlocks.POLISHED_PRISMARINE.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_PRISMARINE_BUTTON =
            button("polished_prismarine_button", () -> MDBlocks.POLISHED_PRISMARINE.block().get(), BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_PRISMARINE_PRESSURE_PLATE =
            pressurePlate("polished_prismarine_pressure_plate", () -> MDBlocks.POLISHED_PRISMARINE.block().get(), BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<MDWallBlock>  PRISMARINE_BRICK_WALL =
            wall("prismarine_brick_wall", () -> Blocks.PRISMARINE_BRICKS);

    public static final BlockWithItemRegistryHandle<MDBlock> PRISMARINE_TILES =
            block("prismarine_tiles", () -> Blocks.PRISMARINE_BRICKS);
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_PRISMARINE_TILES =
            block("cracked_prismarine_tiles", () -> MDBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> PRISMARINE_TILE_STAIRS =
            stairs("prismarine_tile_stairs", () -> MDBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PRISMARINE_TILE_SLAB =
            slab("prismarine_tile_slab", () -> MDBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> PRISMARINE_TILE_WALL =
            wall("prismarine_tile_wall", () -> MDBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> PRISMARINE_TILE_FENCE =
            fence("prismarine_tile_fence", () -> MDBlocks.PRISMARINE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> PRISMARINE_TILE_FENCE_GATE =
            fenceGate("prismarine_tile_fence_gate", () -> MDBlocks.PRISMARINE_TILES.block().get());

    //Dark Prismarine Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> DARK_PRISMARINE_WALL =
            wall("dark_prismarine_wall", () -> Blocks.DARK_PRISMARINE);

    //Obsidian

    public static final BlockWithItemRegistryHandle<MDStairBlock> OBSIDIAN_STAIRS =
            stairs("obsidian_stairs", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> OBSIDIAN_SLAB =
            slab("obsidian_slab", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<MDWallBlock> OBSIDIAN_WALL =
            wall("obsidian_wall", () -> Blocks.OBSIDIAN);

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_OBSIDIAN =
            block("polished_obsidian", () -> Blocks.OBSIDIAN);
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_OBSIDIAN_STAIRS =
            stairs("polished_obsidian_stairs", () -> MDBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_OBSIDIAN_SLAB =
            slab("polished_obsidian_slab", () -> MDBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_OBSIDIAN_WALL =
            wall("polished_obsidian_wall", () -> MDBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_OBSIDIAN_BUTTON =
            button("polished_obsidian_button", () -> MDBlocks.POLISHED_OBSIDIAN.block().get(), MDBlockSetTypes.OBSIDIAN, 40);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_OBSIDIAN_PRESSURE_PLATE =
            pressurePlate("polished_obsidian_pressure_plate", () -> MDBlocks.POLISHED_OBSIDIAN.block().get(), MDBlockSetTypes.OBSIDIAN, 40);

    public static final BlockWithItemRegistryHandle<MDBlock> OBSIDIAN_BRICKS =
            block("obsidian_bricks", () -> MDBlocks.POLISHED_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> OBSIDIAN_BRICK_STAIRS =
            stairs("obsidian_brick_stairs", () -> MDBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> OBSIDIAN_BRICK_SLAB =
            slab("obsidian_brick_slab", () -> MDBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> OBSIDIAN_BRICK_WALL =
            wall("obsidian_brick_wall", () -> MDBlocks.OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> OBSIDIAN_TILES =
            block("obsidian_tiles", () -> MDBlocks.OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> OBSIDIAN_TILE_STAIRS =
            stairs("obsidian_tile_stairs", () -> MDBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> OBSIDIAN_TILE_SLAB =
            slab("obsidian_tile_slab", () -> MDBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> OBSIDIAN_TILE_WALL =
            wall("obsidian_tile_wall", () -> MDBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> OBSIDIAN_TILE_FENCE =
            fence("obsidian_tile_fence", () -> MDBlocks.OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("obsidian_tile_fence_gate", () -> MDBlocks.OBSIDIAN_TILES.block().get(), MDWoodTypes.OBSIDIAN);

    //Crying Obsidian

    public static final BlockWithItemRegistryHandle<MDCryingObsidianStairBlock> CRYING_OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_stairs", MDCryingObsidianStairBlock::new);
    public static final BlockWithItemRegistryHandle<MDCryingObsidianSlabBlock> CRYING_OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_slab", MDCryingObsidianSlabBlock::new);
    public static final BlockWithItemRegistryHandle<MDCryingObsidianWallBlock> CRYING_OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("crying_obsidian_wall", MDCryingObsidianWallBlock::new);

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_CRYING_OBSIDIAN =
            block("polished_crying_obsidian", () -> Blocks.CRYING_OBSIDIAN);
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_CRYING_OBSIDIAN_STAIRS =
            stairs("polished_crying_obsidian_stairs", () -> MDBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_CRYING_OBSIDIAN_SLAB =
            slab("polished_crying_obsidian_slab", () -> MDBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_CRYING_OBSIDIAN_WALL =
            wall("polished_crying_obsidian_wall", () -> MDBlocks.POLISHED_CRYING_OBSIDIAN.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> CRYING_OBSIDIAN_BRICKS =
            block("crying_obsidian_bricks", () -> MDBlocks.POLISHED_CRYING_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> CRYING_OBSIDIAN_BRICK_STAIRS =
            stairs("crying_obsidian_brick_stairs", () -> MDBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CRYING_OBSIDIAN_BRICK_SLAB =
            slab("crying_obsidian_brick_slab", () -> MDBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CRYING_OBSIDIAN_BRICK_WALL =
            wall("crying_obsidian_brick_wall", () -> MDBlocks.CRYING_OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> CRYING_OBSIDIAN_TILES =
            block("crying_obsidian_tiles", () -> MDBlocks.CRYING_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> CRYING_OBSIDIAN_TILE_STAIRS =
            stairs("crying_obsidian_tile_stairs", () -> MDBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CRYING_OBSIDIAN_TILE_SLAB =
            slab("crying_obsidian_tile_slab", () -> MDBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CRYING_OBSIDIAN_TILE_WALL =
            wall("crying_obsidian_tile_wall", () -> MDBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> CRYING_OBSIDIAN_TILE_FENCE =
            fence("crying_obsidian_tile_fence", () -> MDBlocks.CRYING_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> CRYING_OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("crying_obsidian_tile_fence_gate", () -> MDBlocks.CRYING_OBSIDIAN_TILES.block().get(), MDWoodTypes.OBSIDIAN);

    //Glowstone

    public static final BlockWithItemRegistryHandle<MDStairBlock> GLOWSTONE_STAIRS =
            stairs("glowstone_stairs", () -> Blocks.GLOWSTONE);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GLOWSTONE_SLAB =
            slab("glowstone_slab", () -> Blocks.GLOWSTONE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> GLOWSTONE_WALL =
            wall("glowstone_wall", () -> Blocks.GLOWSTONE);

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_GLOWSTONE =
            block("polished_glowstone",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .strength(0.5F)
                                    .sound(SoundType.GLASS)
                                    .lightLevel((_) -> 15)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_GLOWSTONE_STAIRS =
            stairs("polished_glowstone_stairs", () -> MDBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_GLOWSTONE_SLAB =
            slab("polished_glowstone_slab", () -> MDBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_GLOWSTONE_WALL =
            wall("polished_glowstone_wall", () -> MDBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_GLOWSTONE_BUTTON =
            button("polished_glowstone_button", () -> MDBlocks.POLISHED_GLOWSTONE.block().get(), BlockSetType.STONE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_GLOWSTONE_PRESSURE_PLATE =
            pressurePlate("polished_glowstone_pressure_plate", () -> MDBlocks.POLISHED_GLOWSTONE.block().get(),  BlockSetType.STONE);

    public static final BlockWithItemRegistryHandle<MDBlock> GLOWSTONE_BRICKS =
            block("glowstone_bricks", () -> MDBlocks.POLISHED_GLOWSTONE.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_GLOWSTONE_BRICKS =
            block("cracked_glowstone_bricks", () -> MDBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> GLOWSTONE_BRICK_STAIRS =
            stairs("glowstone_brick_stairs", () -> MDBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GLOWSTONE_BRICK_SLAB =
            slab("glowstone_brick_slab", () -> MDBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> GLOWSTONE_BRICK_WALL =
            wall("glowstone_brick_wall", () -> MDBlocks.GLOWSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> GLOWSTONE_TILES =
            block("glowstone_tiles", () -> MDBlocks.GLOWSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_GLOWSTONE_TILES =
            block("cracked_glowstone_tiles", () -> MDBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> GLOWSTONE_TILE_STAIRS =
            stairs("glowstone_tile_stairs", () -> MDBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> GLOWSTONE_TILE_SLAB =
            slab("glowstone_tile_slab", () -> MDBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> GLOWSTONE_TILE_WALL =
            wall("glowstone_tile_wall", () -> MDBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> GLOWSTONE_TILE_FENCE =
            fence("glowstone_tile_fence", () -> MDBlocks.GLOWSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> GLOWSTONE_TILE_FENCE_GATE =
            fenceGate("glowstone_tile_fence_gate", () -> MDBlocks.GLOWSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Brick Blocks

    public static final BlockWithItemRegistryHandle<MDFenceBlock> BRICK_FENCE =
            fence("brick_fence", () -> Blocks.BRICKS);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> BRICK_FENCE_GATE =
            fenceGate("brick_fence_gate", () -> Blocks.BRICKS, MDWoodTypes.STONE);

    //Pride Brick Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> PRIDE_BRICKS =
            block("pride_bricks", () -> Blocks.BRICKS);
    public static final BlockWithItemRegistryHandle<MDStairBlock> PRIDE_BRICK_STAIRS =
            stairs("pride_brick_stairs", () -> MDBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PRIDE_BRICK_SLAB =
            slab("pride_brick_slab", () -> MDBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> PRIDE_BRICK_WALL =
            wall("pride_brick_wall", () -> MDBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> PRIDE_BRICK_FENCE =
            fence("pride_brick_fence", () -> MDBlocks.PRIDE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> PRIDE_BRICK_FENCE_GATE =
            fenceGate("pride_brick_fence_gate", () -> MDBlocks.PRIDE_BRICKS.block().get(), MDWoodTypes.STONE);

    //Resin Blocks

    public static final BlockWithItemRegistryHandle<MDStairBlock> RESIN_STAIRS =
            stairs("resin_stairs", () -> Blocks.RESIN_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> RESIN_SLAB =
            slab("resin_slab", () -> Blocks.RESIN_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> RESIN_WALL =
            wall("resin_wall", () -> Blocks.RESIN_BLOCK);

    public static final BlockWithItemRegistryHandle<MDBlock> HARDENED_RESIN_BLOCK =
            block("hardened_resin_block", () -> Blocks.RESIN_BRICKS);
    public static final BlockWithItemRegistryHandle<MDStairBlock> HARDENED_RESIN_STAIRS =
            stairs("hardened_resin_stairs", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> HARDENED_RESIN_SLAB =
            slab("hardened_resin_slab", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> HARDENED_RESIN_WALL =
            wall("hardened_resin_wall", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> HARDENED_RESIN_FENCE =
            fence("hardened_resin_fence", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> HARDENED_RESIN_FENCE_GATE =
            fenceGate("hardened_resin_fence_gate", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get(), MDWoodTypes.RESIN);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> HARDENED_RESIN_BUTTON =
            button("hardened_resin_button", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get(), MDBlockSetTypes.RESIN);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> HARDENED_RESIN_PRESSURE_PLATE =
            pressurePlate("hardened_resin_pressure_plate", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get(), MDBlockSetTypes.RESIN);

    public static final BlockWithItemRegistryHandle<MDBlock> HARDENED_RESIN_BRICKS =
            block("hardened_resin_bricks", () -> MDBlocks.HARDENED_RESIN_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> HARDENED_RESIN_BRICK_STAIRS =
            stairs("hardened_resin_brick_stairs", () -> MDBlocks.HARDENED_RESIN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> HARDENED_RESIN_BRICK_SLAB =
            slab("hardened_resin_brick_slab", () -> MDBlocks.HARDENED_RESIN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> HARDENED_RESIN_BRICK_WALL =
            wall("hardened_resin_brick_wall", () -> MDBlocks.HARDENED_RESIN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDFenceBlock> RESIN_BRICK_FENCE =
            fence("resin_brick_fence", () -> Blocks.RESIN_BRICKS);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> RESIN_BRICK_FENCE_GATE =
            fenceGate("resin_brick_fence_gate", () -> Blocks.RESIN_BRICKS, MDWoodTypes.RESIN);


    //Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> NETHER_BRICK_FENCE_GATE =
            fenceGate("nether_brick_fence_gate", () -> Blocks.NETHER_BRICKS, MDWoodTypes.NETHER_BRICKS);

    //Red Nether Brick Blocks

    public static final BlockWithItemRegistryHandle<MDFenceBlock> RED_NETHER_BRICK_FENCE =
            fence("red_nether_brick_fence", () -> Blocks.RED_NETHER_BRICKS);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> RED_NETHER_BRICK_FENCE_GATE =
            fenceGate("red_nether_brick_fence_gate", () -> Blocks.RED_NETHER_BRICKS, MDWoodTypes.NETHER_BRICKS);

    //Purpur Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> PURPUR_WALL =
            wall("purpur_wall", () -> Blocks.PURPUR_BLOCK);
    public static final BlockWithItemRegistryHandle<MDFenceBlock> PURPUR_FENCE =
            fence("purpur_fence", () -> Blocks.PURPUR_BLOCK);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> PURPUR_FENCE_GATE =
            fenceGate("purpur_gence_gate", () -> Blocks.PURPUR_BLOCK, MDWoodTypes.STONE);

    //Quartz Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_QUARTZ_WALL =
            wall("smooth_quartz_wall", () -> Blocks.SMOOTH_QUARTZ);

    public static final BlockWithItemRegistryHandle<MDWallBlock> QUARTZ_WALL =
            wall("quartz_wall", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<MDFenceBlock> QUARTZ_FENCE =
            fence("quartz_fence", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> QUARTZ_FENCE_GATE =
            fenceGate("quartz_fence_gate", () -> Blocks.QUARTZ_BLOCK, MDWoodTypes.STONE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> QUARTZ_BUTTON =
            button("quartz_button", () -> Blocks.QUARTZ_BLOCK);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> QUARTZ_PRESSURE_PLATE =
            pressurePlate("quartz_pressure_plate", () -> Blocks.QUARTZ_BLOCK);

    public static final BlockWithItemRegistryHandle<MDStairBlock> QUARTZ_BRICK_STAIRS =
            stairs("quartz_brick_stairs", () -> Blocks.QUARTZ_BRICKS);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> QUARTZ_BRICK_SLAB =
            slab("quartz_brick_slab", () -> Blocks.QUARTZ_BRICKS);
    public static final BlockWithItemRegistryHandle<MDWallBlock> QUARTZ_BRICK_WALL =
            wall("quartz_brick_wall", () -> Blocks.QUARTZ_BRICKS);

    public static final BlockWithItemRegistryHandle<MDBlock> QUARTZ_ADORNED_BRICKS =
            block("quartz_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.QUARTZ)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> QUARTZ_ADORNED_BRICK_STAIRS =
            stairs("quartz_adorned_brick_stairs", () -> MDBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> QUARTZ_ADORNED_BRICK_SLAB =
            slab("quartz_adorned_brick_slab", () -> MDBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> QUARTZ_ADORNED_BRICK_WALL =
            wall("quartz_adorned_brick_wall", () -> MDBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> QUARTZ_ADORNED_BRICK_FENCE =
            fence("quartz_adorned_brick_fence", () -> MDBlocks.QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> QUARTZ_ADORNED_BRICK_FENCE_GATE =
            fenceGate("quartz_adorned_brick_fence_gate", () -> MDBlocks.QUARTZ_ADORNED_BRICKS.block().get(), MDWoodTypes.NETHER_BRICKS);

    //Lapis Lazuli

    public static final BlockWithItemRegistryHandle<MDBlock> CHISELED_LAPIS_BLOCK =
            block("chiseled_lapis_block", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<MDStairBlock> LAPIS_STAIRS =
            stairs("lapis_stairs", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> LAPIS_SLAB =
            slab("lapis_slab", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> LAPIS_WALL =
            wall("lapis_wall", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<MDFenceBlock> LAPIS_FENCE =
            fence("lapis_fence", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> LAPIS_FENCE_GATE =
            fenceGate("lapis_fence_gate", () -> Blocks.LAPIS_BLOCK, MDWoodTypes.STONE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> LAPIS_BUTTON =
            button("lapis_button", () -> Blocks.LAPIS_BLOCK);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> LAPIS_PRESSURE_PLATE =
            pressurePlate("lapis_pressure_plate", () -> Blocks.LAPIS_BLOCK);

    public static final BlockWithItemRegistryHandle<MDBlock> LAPIS_BRICKS =
            block("lapis_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.LAPIS)
                                    .requiresCorrectToolForDrops()
                                    .strength(3.0F, 3.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> LAPIS_BRICK_STAIRS =
            stairs("lapis_brick_stairs", () -> MDBlocks.LAPIS_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> LAPIS_BRICK_SLAB =
            slab("lapis_brick_slab", () -> MDBlocks.LAPIS_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> LAPIS_BRICK_WALL =
            wall("lapis_brick_wall", () -> MDBlocks.LAPIS_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> LAPIS_ADORNED_BRICKS =
            block("lapis_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.LAPIS)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> LAPIS_ADORNED_BRICK_STAIRS =
            stairs("lapis_adorned_brick_stairs", () -> MDBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> LAPIS_ADORNED_BRICK_SLAB =
            slab("lapis_adorned_brick_slab", () -> MDBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> LAPIS_ADORNED_BRICK_WALL =
            wall("lapis_adorned_brick_wall", () -> MDBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> LAPIS_ADORNED_BRICK_FENCE =
            fence("lapis_adorned_brick_fence", () -> MDBlocks.LAPIS_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> LAPIS_ADORNED_BRICK_FENCE_GATE =
            fenceGate("lapis_adorned_brick_fence_gate", () -> MDBlocks.LAPIS_ADORNED_BRICKS.block().get(), MDWoodTypes.NETHER_BRICKS);

    //Redstone

    public static final BlockWithItemRegistryHandle<MDRedstoneStairBlock> REDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("redstone_stairs", MDRedstoneStairBlock::new);
    public static final BlockWithItemRegistryHandle<MDRedstoneSlabBlock> REDSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("redstone_slab", MDRedstoneSlabBlock::new);
    public static final BlockWithItemRegistryHandle<MDRedstoneWallBlock> REDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("redstone_wall", MDRedstoneWallBlock::new);
    public static final BlockWithItemRegistryHandle<MDRedstoneButtonBlock> REDSTONE_BUTTON =
            Services.REGISTRY.registerBlockWithItem("redstone_button", MDRedstoneButtonBlock::new);
    public static final BlockWithItemRegistryHandle<MDRedstonePressurePlateBlock> REDSTONE_PRESSURE_PLATE =
            Services.REGISTRY.registerBlockWithItem("redstone_pressure_plate", MDRedstonePressurePlateBlock::new);

    public static final BlockWithItemRegistryHandle<MDRedstoneBlock> POLISHED_REDSTONE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_block",
                    properties -> new MDRedstoneBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<MDRedstoneBlock> CHISELED_REDSTONE_BLOCK =
            Services.REGISTRY.registerBlockWithItem("chiseled_redstone_block",
                    properties -> new MDRedstoneBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<MDRedstoneStairBlock> POLISHED_REDSTONE_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_stairs",
                    properties -> new MDRedstoneStairBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<MDRedstoneSlabBlock> POLISHED_REDSTONE_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_slab",
                    properties -> new MDRedstoneSlabBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<MDRedstoneWallBlock> POLISHED_REDSTONE_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_wall",
                    properties -> new MDRedstoneWallBlock(properties, 7));
    public static final BlockWithItemRegistryHandle<MDFenceBlock> POLISHED_REDSTONE_FENCE =
            fence("polished_redstone_fence", () -> Blocks.REDSTONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> POLISHED_REDSTONE_FENCE_GATE =
            fenceGate("polished_redstone_fence_gate", () -> Blocks.REDSTONE_BLOCK, MDWoodTypes.REDSTONE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_REDSTONE_BUTTON =
            button("polished_redstone_button", () -> Blocks.REDSTONE_BLOCK, MDBlockSetTypes.REDSTONE, 40);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_REDSTONE_PRESSURE_PLATE =
            pressurePlate("polished_redstone_pressure_plate", () -> Blocks.REDSTONE_BLOCK, MDBlockSetTypes.REDSTONE, 40);

    public static final BlockWithItemRegistryHandle<MDRedstoneBlock> POLISHED_REDSTONE_BRICKS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_bricks",
                    properties -> new MDRedstoneBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<MDRedstoneStairBlock> POLISHED_REDSTONE_BRICK_STAIRS =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_stairs",
                    properties -> new MDRedstoneStairBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<MDRedstoneSlabBlock> POLISHED_REDSTONE_BRICK_SLAB =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_slab",
                    properties -> new MDRedstoneSlabBlock(properties, 3));
    public static final BlockWithItemRegistryHandle<MDRedstoneWallBlock> POLISHED_REDSTONE_BRICK_WALL =
            Services.REGISTRY.registerBlockWithItem("polished_redstone_brick_wall",
                    properties -> new MDRedstoneWallBlock(properties, 3));

    public static final BlockWithItemRegistryHandle<MDBlock> REDSTONE_ADORNED_BRICKS =
            block("redstone_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.FIRE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> REDSTONE_ADORNED_BRICK_STAIRS =
            stairs("redstone_adorned_brick_stairs", () -> MDBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> REDSTONE_ADORNED_BRICK_SLAB =
            slab("redstone_adorned_brick_slab", () -> MDBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> REDSTONE_ADORNED_BRICK_WALL =
            wall("redstone_adorned_brick_wall", () -> MDBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> REDSTONE_ADORNED_BRICK_FENCE =
            fence("redstone_adorned_brick_fence", () -> MDBlocks.REDSTONE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> REDSTONE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("redstone_adorned_brick_fence_gate", () -> MDBlocks.REDSTONE_ADORNED_BRICKS.block().get(), MDWoodTypes.NETHER_BRICKS);

    //Coal

    public static final BlockWithItemRegistryHandle<MDStairBlock> COAL_STAIRS =
            stairs("coal_stairs", () -> Blocks.COAL_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COAL_SLAB =
            slab("coal_slab", () -> Blocks.COAL_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> COAL_WALL =
            wall("coal_wall", () -> Blocks.COAL_BLOCK);

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_COAL_BLOCK =
            block("polished_coal_block",
            properties -> new MDBlock(
                    properties
                            .mapColor(MapColor.COLOR_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(5.0F)));
    public static final BlockWithItemRegistryHandle<MDBlock> CHISELED_COAL_BLOCK =
            block("chiseled_coal_block", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_COAL_STAIRS =
            stairs("polished_coal_stairs", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_COAL_SLAB =
            slab("polished_coal_slab", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_COAL_WALL =
            wall("polished_coal_wall", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> POLISHED_COAL_FENCE =
            fence("polished_coal_fence", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> POLISHED_COAL_FENCE_GATE =
            fenceGate("polished_coal_fence_gate", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_COAL_BUTTON =
            button("polished_coal_button", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_COAL_PRESSURE_PLATE =
            pressurePlate("polished_coal_pressure_plate", () -> MDBlocks.POLISHED_COAL_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_COAL_BRICKS =
            block("polished_coal_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(5.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_COAL_BRICK_STAIRS =
            stairs("polished_coal_brick_stairs", () -> MDBlocks.POLISHED_COAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_COAL_BRICK_SLAB =
            slab("polished_coal_brick_slab", () -> MDBlocks.POLISHED_COAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_COAL_BRICK_WALL =
            wall("polished_coal_brick_wall", () -> MDBlocks.POLISHED_COAL_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> COAL_ADORNED_BRICKS =
            block("coal_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_BLACK)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> COAL_ADORNED_BRICK_STAIRS =
            stairs("coal_adorned_brick_stairs", () -> MDBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COAL_ADORNED_BRICK_SLAB =
            slab("coal_adorned_brick_slab", () -> MDBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COAL_ADORNED_BRICK_WALL =
            wall("coal_adorned_brick_wall", () -> MDBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> COAL_ADORNED_BRICK_FENCE =
            fence("coal_adorned_brick_fence", () -> MDBlocks.COAL_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> COAL_ADORNED_BRICK_FENCE_GATE =
            fenceGate("coal_adorned_brick_fence_gate", () -> MDBlocks.COAL_ADORNED_BRICKS.block().get(), MDWoodTypes.NETHER_BRICKS);

    //Malachite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MALACHITE_BLOCK =
            block("malachite_block", properties -> new MDBlock(
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDBlock> CHISELED_MALACHITE_BLOCK =
            block("chiseled_malachite_block", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> MALACHITE_STAIRS =
            stairs("malachite_stairs", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> MALACHITE_SLAB =
            slab("malachite_slab", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDWallBlock> MALACHITE_WALL =
            wall("malachite_wall", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDFenceBlock> MALACHITE_FENCE =
            fence("malachite_fence", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDFenceGateBlock> MALACHITE_FENCE_GATE =
            fenceGate("malachite_fence_gate", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDButtonBlock> MALACHITE_BUTTON =
            button("malachite_button", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDPressurePlateBlock> MALACHITE_PRESSURE_PLATE =
            pressurePlate("malachite_pressure_plate", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDDoorBlock> MALACHITE_DOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_door",
            properties -> new MDDoorBlock(
                    MDBlockSetTypes.STONES,
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));
    public static BlockWithItemRegistryHandle<MDTrapdoorBlock> MALACHITE_TRAPDOOR =
            Services.REGISTRY.registerBlockWithItem("malachite_trapdoor",
            properties -> new MDTrapdoorBlock(
                    MDBlockSetTypes.STONES,
                    properties
                            .mapColor(MapColor.COLOR_GREEN)
                            .instrument(NoteBlockInstrument.CHIME)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
                            .strength(1.5F, 6.0F)));

    public static BlockWithItemRegistryHandle<MDBlock> MALACHITE_BRICKS =
            block("malachite_bricks", () -> MDBlocks.MALACHITE_BLOCK.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> MALACHITE_BRICK_SLAB =
            slab("malachite_brick_slab", () -> MDBlocks.MALACHITE_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> MALACHITE_BRICK_STAIRS =
            stairs("malachite_brick_stairs", () -> MDBlocks.MALACHITE_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<MDWallBlock> MALACHITE_BRICK_WALL =
            wall("malachite_brick_wall", () -> MDBlocks.MALACHITE_BRICKS.block().get());

    public static BlockWithItemRegistryHandle<MDBlock> MALACHITE_ADORNED_BRICKS =
            block("malachite_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_GREEN)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.NETHER_BRICKS)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static BlockWithItemRegistryHandle<MDSlabBlock> MALACHITE_ADORNED_BRICK_SLAB =
            slab("malachite_adorned_brick_slab", () -> MDBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> MALACHITE_ADORNED_BRICK_STAIRS =
            stairs("malachite_adorned_brick_stairs", () -> MDBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<MDWallBlock> MALACHITE_ADORNED_BRICK_WALL =
            wall("malachite_adorned_brick_wall", () -> MDBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<MDFenceBlock> MALACHITE_ADORNED_BRICK_FENCE =
            fence("malachite_adorned_brick_fence", () -> MDBlocks.MALACHITE_ADORNED_BRICKS.block().get());
    public static BlockWithItemRegistryHandle<MDFenceGateBlock> MALACHITE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("malachite_adorned_brick_fence_gate", () -> MDBlocks.MALACHITE_ADORNED_BRICKS.block().get());

    //Bone

    public static final BlockWithItemRegistryHandle<MDStairBlock> BONE_STAIRS =
            stairs("bone_stairs", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BONE_SLAB =
            slab("bone_slab", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> BONE_WALL =
            wall("bone_wall", () -> Blocks.BONE_BLOCK);

    public static final BlockWithItemRegistryHandle<MDBlock> BONE_BRICKS =
            block("bone_bricks", () -> Blocks.BONE_BLOCK);
    public static final BlockWithItemRegistryHandle<MDStairBlock> BONE_BRICK_STAIRS =
            stairs("bone_brick_stairs", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BONE_BRICK_SLAB =
            slab("bone_brick_slab", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BONE_BRICK_WALL =
            wall("bone_brick_wall", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> BONE_FENCE =
            fence("bone_fence", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> BONE_FENCE_GATE =
            fenceGate("bone_fence_gate", () -> MDBlocks.BONE_BRICKS.block().get(), MDWoodTypes.BONE);

    public static final BlockWithItemRegistryHandle<MDBlock> BONE_MOSAIC =
            block("bone_mosaic", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> BONE_MOSAIC_STAIRS =
            stairs("bone_mosaic_stairs", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BONE_MOSAIC_SLAB =
            slab("bone_mosaic_slab", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BONE_MOSAIC_WALL =
            wall("bone_mosaic_wall", () -> MDBlocks.BONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> BONE_MOSAIC_PRESSURE_PLATE =
            pressurePlate("bone_mosaic_pressure_plate", () -> MDBlocks.BONE_BRICKS.block().get(), MDBlockSetTypes.BONE);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> BONE_MOSAIC_BUTTON =
            button("bone_mosaic_button", () -> MDBlocks.BONE_BRICKS.block().get(), MDBlockSetTypes.BONE);

    //Amethyst

    public static final BlockWithItemRegistryHandle<MDGemStairBlock> AMETHYST_STAIRS =
            gemStairs("amethyst_stairs", () -> Blocks.AMETHYST_BLOCK);
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> AMETHYST_SLAB =
            gemSlab("amethyst_slab", () -> Blocks.AMETHYST_BLOCK);
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> AMETHYST_WALL =
            gemWall("amethyst_wall", () -> Blocks.AMETHYST_BLOCK);

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_AMETHYST_BLOCK =
            gemBlock("polished_amethyst_block", () -> Blocks.AMETHYST_BLOCK);
    public static final BlockWithItemRegistryHandle<MDGemBlock> CHISELED_AMETHYST_BLOCK =
            gemBlock("chiseled_amethyst_block", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_AMETHYST_STAIRS =
            gemStairs("polished_amethyst_stairs", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_AMETHYST_SLAB =
            gemSlab("polished_amethyst_slab", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_AMETHYST_WALL =
            gemWall("polished_amethyst_wall", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceBlock> POLISHED_AMETHYST_FENCE =
            gemFence("polished_amethyst_fence", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceGateBlock> POLISHED_AMETHYST_FENCE_GATE =
            gemFenceGate("polished_amethyst_fence_gate", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_AMETHYST_BUTTON =
            button("polished_amethyst_button", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_AMETHYST_PRESSURE_PLATE =
            pressurePlate("polished_amethyst_pressure_plate", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_AMETHYST_BRICKS =
            gemBlock("polished_amethyst_bricks", () -> MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_AMETHYST_BRICK_STAIRS =
            gemStairs("polished_amethyst_brick_stairs", () -> MDBlocks.POLISHED_AMETHYST_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_AMETHYST_BRICK_SLAB =
            gemSlab("polished_amethyst_brick_slab", () -> MDBlocks.POLISHED_AMETHYST_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_AMETHYST_BRICK_WALL =
            gemWall("polished_amethyst_brick_wall", () -> MDBlocks.POLISHED_AMETHYST_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> AMETHYST_ADORNED_BRICKS =
            block("amethyst_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_PURPLE)
                                    .instrument(NoteBlockInstrument.HARP)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> AMETHYST_ADORNED_BRICK_STAIRS =
            stairs("amethyst_adorned_brick_stairs", () -> MDBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> AMETHYST_ADORNED_BRICK_SLAB =
            slab("amethyst_adorned_brick_slab", () -> MDBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> AMETHYST_ADORNED_BRICK_WALL =
            wall("amethyst_adorned_brick_wall", () -> MDBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> AMETHYST_ADORNED_BRICK_FENCE =
            fence("amethyst_adorned_brick_fence", () -> MDBlocks.AMETHYST_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> AMETHYST_ADORNED_BRICK_FENCE_GATE =
            fenceGate("amethyst_adorned_brick_fence_gate", () -> MDBlocks.AMETHYST_ADORNED_BRICKS.block().get(), MDWoodTypes.AMETHYST);

    //Citrine Blocks

    public static final BlockWithItemRegistryHandle<MDGemBlock> CITRINE_BLOCK =
            gemBlock("citrine_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDBuddingGemBlock> BUDDING_CITRINE =
            Services.REGISTRY.registerBlockWithItem(
                    "budding_citrine",
                    properties -> new MDBuddingGemBlock(
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .strength(3F)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops(),
                            () -> MDBlocks.SMALL_CITRINE_BUD.block().get(),
                            () -> MDBlocks.MEDIUM_CITRINE_BUD.block().get(),
                            () -> MDBlocks.LARGE_CITRINE_BUD.block().get(),
                            () -> MDBlocks.CITRINE_CLUSTER.block().get()

                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> SMALL_CITRINE_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "small_citrine_bud",
                    properties -> new MDGemClusterBlock(
                            3.0F,
                            8.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.SMALL_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((_) -> 2)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> MEDIUM_CITRINE_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "medium_citrine_bud",
                    properties -> new MDGemClusterBlock(
                            4.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((_) -> 4)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> LARGE_CITRINE_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "large_citrine_bud",
                    properties -> new MDGemClusterBlock(
                            5.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.LARGE_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((_) -> 6)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> CITRINE_CLUSTER =
            Services.REGISTRY.registerBlockWithItem(
                    "citrine_cluster",
                    properties -> new MDGemClusterBlock(
                            7.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .sound(SoundType.AMETHYST_CLUSTER)
                                    .strength(1.5F)
                                    .lightLevel((_) -> 8)
                    )
            );

    public static final BlockWithItemRegistryHandle<MDGemStairBlock> CITRINE_STAIRS =
            gemStairs("citrine_stairs", () -> MDBlocks.CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> CITRINE_SLAB =
            gemSlab("citrine_slab", () -> MDBlocks.CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> CITRINE_WALL =
            gemWall("citrine_wall", () -> MDBlocks.CITRINE_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_CITRINE_BLOCK =
            gemBlock("polished_citrine_block", () -> MDBlocks.CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemBlock> CHISELED_CITRINE_BLOCK =
            gemBlock("chiseled_citrine_block", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_CITRINE_STAIRS =
            gemStairs("polished_citrine_stairs", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_CITRINE_SLAB =
            gemSlab("polished_citrine_slab", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_CITRINE_WALL =
            gemWall("polished_citrine_wall", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceBlock> POLISHED_CITRINE_FENCE =
            gemFence("polished_citrine_fence", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceGateBlock> POLISHED_CITRINE_FENCE_GATE =
            gemFenceGate("polished_citrine_fence_gate", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_CITRINE_BUTTON =
            button("polished_citrine_button", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_CITRINE_PRESSURE_PLATE =
            pressurePlate("polished_citrine_pressure_plate", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_CITRINE_BRICKS =
            gemBlock("polished_citrine_bricks", () -> MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_CITRINE_BRICK_STAIRS =
            gemStairs("polished_citrine_brick_stairs", () -> MDBlocks.POLISHED_CITRINE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_CITRINE_BRICK_SLAB =
            gemSlab("polished_citrine_brick_slab", () -> MDBlocks.POLISHED_CITRINE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_CITRINE_BRICK_WALL =
            gemWall("polished_citrine_brick_wall", () -> MDBlocks.POLISHED_CITRINE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> CITRINE_ADORNED_BRICKS =
            block("citrine_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> CITRINE_ADORNED_BRICK_STAIRS =
            stairs("citrine_adorned_brick_stairs", () -> MDBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CITRINE_ADORNED_BRICK_SLAB =
            slab("citrine_adorned_brick_slab", () -> MDBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CITRINE_ADORNED_BRICK_WALL =
            wall("citrine_adorned_brick_wall", () -> MDBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> CITRINE_ADORNED_BRICK_FENCE =
            fence("citrine_adorned_brick_fence", () -> MDBlocks.CITRINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> CITRINE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("citrine_adorned_brick_fence_gate", () -> MDBlocks.CITRINE_ADORNED_BRICKS.block().get(), MDWoodTypes.AMETHYST);

    //Emerald Blocks

    public static final BlockWithItemRegistryHandle<MDGemBlock> RAW_EMERALD =
            gemBlock("raw_emerald", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.EMERALD)
                    .instrument(NoteBlockInstrument.BIT)
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDBuddingGemBlock> BUDDING_EMERALD =
            Services.REGISTRY.registerBlockWithItem(
                    "budding_emerald",
                    properties -> new MDBuddingGemBlock(
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .instrument(NoteBlockInstrument.BIT)
                                    .strength(10.0F, 12.0F)
                                    .sound(SoundType.GLASS)
                                    .requiresCorrectToolForDrops(),
                            () -> MDBlocks.SMALL_EMERALD_BUD.block().get(),
                            () -> MDBlocks.MEDIUM_EMERALD_BUD.block().get(),
                            () -> MDBlocks.LARGE_EMERALD_BUD.block().get(),
                            () -> MDBlocks.EMERALD_CLUSTER.block().get()

                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> SMALL_EMERALD_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "small_emerald_bud",
                    properties -> new MDGemClusterBlock(
                            3.0F,
                            8.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((_) -> 2)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> MEDIUM_EMERALD_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "medium_emerald_bud",
                    properties -> new MDGemClusterBlock(
                            4.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((_) -> 4)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> LARGE_EMERALD_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "large_emerald_bud",
                    properties -> new MDGemClusterBlock(
                            5.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((_) -> 6)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> EMERALD_CLUSTER =
            Services.REGISTRY.registerBlockWithItem(
                    "emerald_cluster",
                    properties -> new MDGemClusterBlock(
                            7.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .sound(SoundType.GLASS)
                                    .strength(3.0F, 6.0F)
                                    .lightLevel((_) -> 8)
                    )
            );

    public static final BlockWithItemRegistryHandle<MDGemStairBlock> RAW_EMERALD_STAIRS =
            gemStairs("raw_emerald_stairs", () -> MDBlocks.RAW_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> RAW_EMERALD_SLAB =
            gemSlab("raw_emerald_slab", () -> MDBlocks.RAW_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> RAW_EMERALD_WALL =
            gemWall("raw_emerald_wall", () -> MDBlocks.RAW_EMERALD.block().get());

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_EMERALD =
            gemBlock("polished_emerald", () -> MDBlocks.RAW_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemBlock> CHISELED_EMERALD =
            gemBlock("chiseled_emerald", () -> MDBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_EMERALD_STAIRS =
            gemStairs("polished_emerald_stairs", () -> MDBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_EMERALD_SLAB =
            gemSlab("polished_emerald_slab", () -> MDBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_EMERALD_WALL =
            gemWall("polished_emerald_wall", () -> MDBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceBlock> POLISHED_EMERALD_FENCE =
            gemFence("polished_emerald_fence", () -> MDBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceGateBlock> POLISHED_EMERALD_FENCE_GATE =
            gemFenceGate("polished_emerald_fence_gate", () -> MDBlocks.POLISHED_EMERALD.block().get(), MDWoodTypes.GLASS);
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_EMERALD_BUTTON =
            button("polished_emerald_button", () -> MDBlocks.POLISHED_EMERALD.block().get(), MDBlockSetTypes.GLASS);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_EMERALD_PRESSURE_PLATE =
            pressurePlate("polished_emerald_pressure_plate", () -> MDBlocks.POLISHED_EMERALD.block().get(), MDBlockSetTypes.GLASS);

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_EMERALD_BRICKS =
            gemBlock("polished_emerald_bricks", () -> MDBlocks.POLISHED_EMERALD.block().get());
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_EMERALD_BRICK_STAIRS =
            gemStairs("polished_emerald_brick_stairs", () -> MDBlocks.POLISHED_EMERALD_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_EMERALD_BRICK_SLAB =
            gemSlab("polished_emerald_brick_slab", () -> MDBlocks.POLISHED_EMERALD_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_EMERALD_BRICK_WALL =
            gemWall("polished_emerald_brick_wall", () -> MDBlocks.POLISHED_EMERALD_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> EMERALD_ADORNED_BRICKS =
            block("emerald_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.EMERALD)
                                    .instrument(NoteBlockInstrument.BIT)
                                    .sound(SoundType.GLASS)
                                    .requiresCorrectToolForDrops()
                                    .strength(3.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> EMERALD_ADORNED_BRICK_STAIRS =
            stairs("emerald_adorned_brick_stairs", () -> MDBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> EMERALD_ADORNED_BRICK_SLAB =
            slab("emerald_adorned_brick_slab", () -> MDBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> EMERALD_ADORNED_BRICK_WALL =
            wall("emerald_adorned_brick_wall", () -> MDBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> EMERALD_ADORNED_BRICK_FENCE =
            fence("emerald_adorned_brick_fence", () -> MDBlocks.EMERALD_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> EMERALD_ADORNED_BRICK_FENCE_GATE =
            fenceGate("emerald_adorned_brick_fence_gate", () -> MDBlocks.EMERALD_ADORNED_BRICKS.block().get(), MDWoodTypes.GLASS);



    //Prismarine Crystal Blocks

    public static final BlockWithItemRegistryHandle<MDGemBlock> PRISMARINE_CRYSTAL_BLOCK =
            gemBlock("prismarine_crystal_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 6)
            );
    public static final BlockWithItemRegistryHandle<MDBuddingGemBlock> BUDDING_PRISMARINE_CRYSTAL =
            Services.REGISTRY.registerBlockWithItem(
                    "budding_prismarine_crystal",
                    properties -> new MDBuddingGemBlock(
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .strength(3F)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .lightLevel((_) -> 6),
                            () -> MDBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.block().get(),
                            () -> MDBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.block().get(),
                            () -> MDBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.block().get(),
                            () -> MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.block().get()

                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> SMALL_PRISMARINE_CRYSTAL_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "small_prismarine_crystal_bud",
                    properties -> new MDGemClusterBlock(
                            3.0F,
                            8.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.SMALL_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(MDGemClusterBlock.WATERLOGGED) ? 3 : 2)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> MEDIUM_PRISMARINE_CRYSTAL_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "medium_prismarine_crystal_bud",
                    properties -> new MDGemClusterBlock(
                            4.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(MDGemClusterBlock.WATERLOGGED) ? 6 : 4)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> LARGE_PRISMARINE_CRYSTAL_BUD =
            Services.REGISTRY.registerBlockWithItem(
                    "large_prismarine_crystal_bud",
                    properties -> new MDGemClusterBlock(
                            5.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.LARGE_AMETHYST_BUD)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(MDGemClusterBlock.WATERLOGGED) ? 9 : 6)
                    )
            );
    public static final BlockWithItemRegistryHandle<MDGemClusterBlock> PRISMARINE_CRYSTAL_CLUSTER =
            Services.REGISTRY.registerBlockWithItem(
                    "prismarine_crystal_cluster",
                    properties -> new MDGemClusterBlock(
                            7.0F,
                            10.0F,
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .sound(SoundType.AMETHYST_CLUSTER)
                                    .strength(1.5F)
                                    .lightLevel((statex) -> statex.getValue(MDGemClusterBlock.WATERLOGGED) ? 12 : 8)
                    )
            );



    public static final BlockWithItemRegistryHandle<MDGemStairBlock> PRISMARINE_CRYSTAL_STAIRS =
            gemStairs("prismarine_crystal_stairs", () -> MDBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> PRISMARINE_CRYSTAL_SLAB =
            gemSlab("prismarine_crystal_slab", () -> MDBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> PRISMARINE_CRYSTAL_WALL =
            gemWall("prismarine_crystal_wall", () -> MDBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_PRISMARINE_CRYSTAL_BLOCK =
            gemBlock("polished_prismarine_crystal_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 9)
            );
    public static final BlockWithItemRegistryHandle<MDGemBlock> CHISELED_PRISMARINE_CRYSTAL_BLOCK =
            gemBlock("chiseled_prismarine_crystal_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 12)
            );
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_PRISMARINE_CRYSTAL_STAIRS =
            gemStairs("polished_prismarine_crystal_stairs", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_PRISMARINE_CRYSTAL_SLAB =
            gemSlab("polished_prismarine_crystal_slab", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_PRISMARINE_CRYSTAL_WALL =
            gemWall("polished_prismarine_crystal_wall", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceBlock> POLISHED_PRISMARINE_CRYSTAL_FENCE =
            gemFence("polished_prismarine_crystal_fence", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceGateBlock> POLISHED_PRISMARINE_CRYSTAL_FENCE_GATE =
            gemFenceGate("polished_prismarine_crystal_fence_gate", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_PRISMARINE_CRYSTAL_BUTTON =
            button("polished_prismarine_crystal_button", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_PRISMARINE_CRYSTAL_PRESSURE_PLATE =
            pressurePlate("polished_prismarine_crystal_pressure_plate", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_PRISMARINE_CRYSTAL_BRICKS =
            gemBlock("polished_prismarine_crystal_bricks", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 3)
            );
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_PRISMARINE_CRYSTAL_BRICK_STAIRS =
            gemStairs("polished_prismarine_crystal_brick_stairs", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_PRISMARINE_CRYSTAL_BRICK_SLAB =
            gemSlab("polished_prismarine_crystal_brick_slab", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_PRISMARINE_CRYSTAL_BRICK_WALL =
            gemWall("polished_prismarine_crystal_brick_wall", () -> MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> PRISMARINE_ADORNED_BRICKS =
            block("prismarine_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.DIAMOND)
                                    .instrument(NoteBlockInstrument.PLING)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                                    .lightLevel((_) -> 2)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> PRISMARINE_ADORNED_BRICK_STAIRS =
            stairs("prismarine_adorned_brick_stairs", () -> MDBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PRISMARINE_ADORNED_BRICK_SLAB =
            slab("prismarine_adorned_brick_slab", () -> MDBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> PRISMARINE_ADORNED_BRICK_WALL =
            wall("prismarine_adorned_brick_wall", () -> MDBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> PRISMARINE_ADORNED_BRICK_FENCE =
            fence("prismarine_adorned_brick_fence", () -> MDBlocks.PRISMARINE_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> PRISMARINE_ADORNED_BRICK_FENCE_GATE =
            fenceGate("prismarine_adorned_brick_fence_gate", () -> MDBlocks.PRISMARINE_ADORNED_BRICKS.block().get(), MDWoodTypes.AMETHYST);

    //Raw Iron

    public static final BlockWithItemRegistryHandle<MDStairBlock> RAW_IRON_STAIRS =
            stairs("raw_iron_stairs", () -> Blocks.RAW_IRON_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> RAW_IRON_SLAB =
            slab("raw_iron_slab", () -> Blocks.RAW_IRON_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> RAW_IRON_WALL =
            wall("raw_iron_wall", () -> Blocks.RAW_IRON_BLOCK);

    //Raw Copper

    public static final BlockWithItemRegistryHandle<MDStairBlock> RAW_COPPER_STAIRS =
            stairs("raw_copper_stairs", () -> Blocks.RAW_COPPER_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> RAW_COPPER_SLAB =
            slab("raw_copper_slab", () -> Blocks.RAW_COPPER_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> RAW_COPPER_WALL =
            wall("raw_copper_wall", () -> Blocks.RAW_COPPER_BLOCK);

    //Raw Gold

    public static final BlockWithItemRegistryHandle<MDStairBlock> RAW_GOLD_STAIRS =
            stairs("raw_gold_stairs", () -> Blocks.RAW_GOLD_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> RAW_GOLD_SLAB =
            slab("raw_gold_slab", () -> Blocks.RAW_GOLD_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> RAW_GOLD_WALL =
            wall("raw_gold_wall", () -> Blocks.RAW_GOLD_BLOCK);

    //Packed Ice

    public static final BlockWithItemRegistryHandle<MDStairBlock> PACKED_ICE_STAIRS =
            stairs("packed_ice_stairs", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PACKED_ICE_SLAB =
            slab("packed_ice_slab", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> PACKED_ICE_WALL =
            wall("packed_ice_wall", () -> Blocks.PACKED_ICE);

    public static final BlockWithItemRegistryHandle<MDBlock> CUT_PACKED_ICE =
            block("cut_packed_ice", () -> Blocks.PACKED_ICE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_PACKED_ICE_STAIRS =
            stairs("cut_packed_ice_stairs", () -> MDBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CUT_PACKED_ICE_SLAB =
            slab("cut_packed_ice_slab", () -> MDBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_PACKED_ICE_WALL =
            wall("cut_packed_ice_wall", () -> MDBlocks.CUT_PACKED_ICE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> PACKED_ICE_BRICKS =
            block("packed_ice_bricks", () -> MDBlocks.CUT_PACKED_ICE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> PACKED_ICE_BRICK_STAIRS =
            stairs("packed_ice_brick_stairs", () -> MDBlocks.PACKED_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PACKED_ICE_BRICK_SLAB =
            slab("packed_ice_brick_slab", () -> MDBlocks.PACKED_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> PACKED_ICE_BRICK_WALL =
            wall("packed_ice_brick_wall", () -> MDBlocks.PACKED_ICE_BRICKS.block().get());

    //Blue Ice

    public static final BlockWithItemRegistryHandle<MDStairBlock> BLUE_ICE_STAIRS =
            stairs("blue_ice_stairs", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BLUE_ICE_SLAB =
            slab("blue_ice_slab", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<MDWallBlock> BLUE_ICE_WALL =
            wall("blue_ice_wall", () -> Blocks.BLUE_ICE);

    public static final BlockWithItemRegistryHandle<MDBlock> CUT_BLUE_ICE =
            block("cut_blue_ice", () -> Blocks.BLUE_ICE);
    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_BLUE_ICE_STAIRS =
            stairs("cut_blue_ice_stairs", () -> MDBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CUT_BLUE_ICE_SLAB =
            slab("cut_blue_ice_slab", () -> MDBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_BLUE_ICE_WALL =
            wall("cut_blue_ice_wall", () -> MDBlocks.CUT_BLUE_ICE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> BLUE_ICE_BRICKS =
            block("blue_ice_bricks", () -> MDBlocks.CUT_BLUE_ICE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> BLUE_ICE_BRICK_STAIRS =
            stairs("blue_ice_brick_stairs", () -> MDBlocks.BLUE_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BLUE_ICE_BRICK_SLAB =
            slab("blue_ice_brick_slab", () -> MDBlocks.BLUE_ICE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BLUE_ICE_BRICK_WALL =
            wall("blue_ice_brick_wall", () -> MDBlocks.BLUE_ICE_BRICKS.block().get());

    //Snow

    public static final BlockWithItemRegistryHandle<MDStairBlock> SNOW_STAIRS =
            stairs("snow_stairs", () -> Blocks.SNOW_BLOCK);
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SNOW_SLAB =
            slab("snow_slab", () -> Blocks.SNOW_BLOCK);
    public static final BlockWithItemRegistryHandle<MDWallBlock> SNOW_WALL =
            wall("snow_wall", () -> Blocks.SNOW_BLOCK);

    public static final BlockWithItemRegistryHandle<MDBlock> PACKED_SNOW =
            block("packed_snow", properties -> new MDBlock(
                    properties
                            .mapColor(MapColor.SNOW)
                            .requiresCorrectToolForDrops()
                            .strength(0.8F)
                            .sound(SoundType.SNOW)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> PACKED_SNOW_STAIRS =
            stairs("packed_snow_stairs", () -> MDBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PACKED_SNOW_SLAB =
            slab("packed_snow_slab", () -> MDBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> PACKED_SNOW_WALL =
            wall("packed_snow_wall", () -> MDBlocks.PACKED_SNOW.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> CUT_PACKED_SNOW =
            block("cut_packed_snow", () -> MDBlocks.PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_PACKED_SNOW_STAIRS =
            stairs("cut_packed_snow_stairs", () -> MDBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CUT_PACKED_SNOW_SLAB =
            slab("cut_packed_snow_slab", () -> MDBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_PACKED_SNOW_WALL =
            wall("cut_packed_snow_wall", () -> MDBlocks.CUT_PACKED_SNOW.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> PACKED_SNOW_BRICKS =
            block("packed_snow_bricks", () -> MDBlocks.CUT_PACKED_SNOW.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> PACKED_SNOW_BRICK_STAIRS =
            stairs("packed_snow_brick_stairs", () -> MDBlocks.PACKED_SNOW_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> PACKED_SNOW_BRICK_SLAB =
            slab("packed_snow_brick_slab", () -> MDBlocks.PACKED_SNOW_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> PACKED_SNOW_BRICK_WALL =
            wall("packed_snow_brick_wall", () -> MDBlocks.PACKED_SNOW_BRICKS.block().get());

    //Ore Variants:
        //Coal:

    public static IntProvider coalProvider = UniformInt.of(0, 2);
    public static float coalStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_COAL_ORE =
            ores("tuff_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_COAL_ORE =
            ores("granite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_COAL_ORE =
            ores("diorite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_COAL_ORE =
            ores("andesite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_COAL_ORE =
            ores("dripstone_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_COAL_ORE =
            ores("calcite_coal_ore", coalProvider, coalStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_COAL_ORE =
            ores("basalt_coal_ore", coalProvider, coalStrength);

    //Iron:

    public static IntProvider ironProvider = ConstantInt.of(0);
    public static float ironStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_IRON_ORE =
            ores("tuff_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_IRON_ORE =
            ores("granite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_IRON_ORE =
            ores("diorite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_IRON_ORE =
            ores("andesite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_IRON_ORE =
            ores("dripstone_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_IRON_ORE =
            ores("calcite_iron_ore", ironProvider, ironStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_IRON_ORE =
            ores("basalt_iron_ore", ironProvider, ironStrength);

    //Copper:

    public static IntProvider copperProvider = ConstantInt.of(0);
    public static float copperStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_COPPER_ORE =
            ores("tuff_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_COPPER_ORE =
            ores("granite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_COPPER_ORE =
            ores("diorite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_COPPER_ORE =
            ores("andesite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_COPPER_ORE =
            ores("dripstone_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_COPPER_ORE =
            ores("calcite_copper_ore", copperProvider, copperStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_COPPER_ORE =
            ores("basalt_copper_ore", copperProvider, copperStrength);

    //Gold:

    public static IntProvider goldProvider = ConstantInt.of(0);
    public static float goldStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_GOLD_ORE =
            ores("tuff_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_GOLD_ORE =
            ores("granite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_GOLD_ORE =
            ores("diorite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_GOLD_ORE =
            ores("andesite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_GOLD_ORE =
            ores("dripstone_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_GOLD_ORE =
            ores("calcite_gold_ore", goldProvider, goldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_GOLD_ORE =
            ores("basalt_gold_ore", goldProvider, goldStrength);

    //Redstone:

    public static IntProvider redstoneProvider = UniformInt.of(1, 5);
    public static float redstoneStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> TUFF_REDSTONE_ORE =
            redstoneOres("tuff_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> GRANITE_REDSTONE_ORE =
            redstoneOres("granite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> DIORITE_REDSTONE_ORE =
            redstoneOres("diorite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> ANDESITE_REDSTONE_ORE =
            redstoneOres("andesite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> DRIPSTONE_REDSTONE_ORE =
            redstoneOres("dripstone_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> CALCITE_REDSTONE_ORE =
            redstoneOres("calcite_redstone_ore", redstoneProvider, redstoneStrength);
    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> BASALT_REDSTONE_ORE =
            redstoneOres("basalt_redstone_ore", redstoneProvider, redstoneStrength);

    //Emerald:

    public static IntProvider emeraldProvider = UniformInt.of(3, 7);
    public static float emeraldStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_EMERALD_ORE =
            ores("tuff_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_EMERALD_ORE =
            ores("granite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_EMERALD_ORE =
            ores("diorite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_EMERALD_ORE =
            ores("andesite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_EMERALD_ORE =
            ores("dripstone_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_EMERALD_ORE =
            ores("calcite_emerald_ore", emeraldProvider, emeraldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_EMERALD_ORE =
            ores("basalt_emerald_ore", emeraldProvider, emeraldStrength);

    //Lapis:

    public static IntProvider lapisProvider = UniformInt.of(2, 5);
    public static float lapisStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_LAPIS_ORE =
            ores("tuff_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_LAPIS_ORE =
            ores("granite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_LAPIS_ORE =
            ores("diorite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_LAPIS_ORE =
            ores("andesite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_LAPIS_ORE =
            ores("dripstone_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_LAPIS_ORE =
            ores("calcite_lapis_ore", lapisProvider, lapisStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_LAPIS_ORE =
            ores("basalt_lapis_ore", lapisProvider, lapisStrength);

    //Diamond:

    public static IntProvider diamondProvider = UniformInt.of(3, 7);
    public static float diamondStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_DIAMOND_ORE =
            ores("tuff_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_DIAMOND_ORE =
            ores("granite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_DIAMOND_ORE =
            ores("diorite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_DIAMOND_ORE =
            ores("andesite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_DIAMOND_ORE =
            ores("dripstone_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_DIAMOND_ORE =
            ores("calcite_diamond_ore", diamondProvider, diamondStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_DIAMOND_ORE =
            ores("basalt_diamond_ore", diamondProvider, diamondStrength);

    //Malachite:

    public static IntProvider malachiteProvider = UniformInt.of(0, 3);
    public static float malachiteStrength = 3.0F;

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> MALACHITE_ORE =
            ores("malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DEEPSLATE_MALACHITE_ORE =
            ores("deepslate_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> TUFF_MALACHITE_ORE =
            ores("tuff_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> GRANITE_MALACHITE_ORE =
            ores("granite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DIORITE_MALACHITE_ORE =
            ores("diorite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ANDESITE_MALACHITE_ORE =
            ores("andesite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> DRIPSTONE_MALACHITE_ORE =
            ores("dripstone_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CALCITE_MALACHITE_ORE =
            ores("calcite_malachite_ore", malachiteProvider, malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> BASALT_MALACHITE_ORE =
            ores("basalt_malachite_ore", malachiteProvider, malachiteStrength);


    //Colored Blocks:
    //Concrete:

    public static BlockWithItemRegistryHandle<MDWallBlock> WHITE_CONCRETE_WALL =
            wall("white_concrete_wall", () -> Blocks.WHITE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> LIGHT_GRAY_CONCRETE_WALL =
            wall("light_gray_concrete_wall", () -> Blocks.LIGHT_GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> GRAY_CONCRETE_WALL =
            wall("gray_concrete_wall", () -> Blocks.GRAY_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> BLACK_CONCRETE_WALL =
            wall("black_concrete_wall", () -> Blocks.BLACK_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> BROWN_CONCRETE_WALL =
            wall("brown_concrete_wall", () -> Blocks.BROWN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> RED_CONCRETE_WALL =
            wall("red_concrete_wall", () -> Blocks.RED_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> ORANGE_CONCRETE_WALL =
            wall("orange_concrete_wall", () -> Blocks.ORANGE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> YELLOW_CONCRETE_WALL =
            wall("yellow_concrete_wall", () -> Blocks.YELLOW_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> LIME_CONCRETE_WALL =
            wall("lime_concrete_wall", () -> Blocks.LIME_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> GREEN_CONCRETE_WALL =
            wall("green_concrete_wall", () -> Blocks.GREEN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> CYAN_CONCRETE_WALL =
            wall("cyan_concrete_wall", () -> Blocks.CYAN_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> LIGHT_BLUE_CONCRETE_WALL =
            wall("light_blue_concrete_wall", () -> Blocks.LIGHT_BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> BLUE_CONCRETE_WALL =
            wall("blue_concrete_wall", () -> Blocks.BLUE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> PURPLE_CONCRETE_WALL =
            wall("purple_concrete_wall", () -> Blocks.PURPLE_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> MAGENTA_CONCRETE_WALL =
            wall("magenta_concrete_wall", () -> Blocks.MAGENTA_CONCRETE);
    public static BlockWithItemRegistryHandle<MDWallBlock> PINK_CONCRETE_WALL =
            wall("pink_concrete_wall", () -> Blocks.PINK_CONCRETE);

    //Terracotta:

    public static BlockWithItemRegistryHandle<MDStairBlock> TERRACOTTA_STAIRS =
            stairs("terracotta_stairs", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> WHITE_TERRACOTTA_STAIRS =
            stairs("white_terracotta_stairs", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_GRAY_TERRACOTTA_STAIRS =
            stairs("light_gray_terracotta_stairs", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> GRAY_TERRACOTTA_STAIRS =
            stairs("gray_terracotta_stairs", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> BLACK_TERRACOTTA_STAIRS =
            stairs("black_terracotta_stairs", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> BROWN_TERRACOTTA_STAIRS =
            stairs("brown_terracotta_stairs", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> RED_TERRACOTTA_STAIRS =
            stairs("red_terracotta_stairs", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> ORANGE_TERRACOTTA_STAIRS =
            stairs("orange_terracotta_stairs", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> YELLOW_TERRACOTTA_STAIRS =
            stairs("yellow_terracotta_stairs", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIME_TERRACOTTA_STAIRS =
            stairs("lime_terracotta_stairs", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> GREEN_TERRACOTTA_STAIRS =
            stairs("green_terracotta_stairs", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> CYAN_TERRACOTTA_STAIRS =
            stairs("cyan_terracotta_stairs", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_BLUE_TERRACOTTA_STAIRS =
            stairs("light_blue_terracotta_stairs", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> BLUE_TERRACOTTA_STAIRS =
            stairs("blue_terracotta_stairs", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> PURPLE_TERRACOTTA_STAIRS =
            stairs("purple_terracotta_stairs", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> MAGENTA_TERRACOTTA_STAIRS =
            stairs("magenta_terracotta_stairs", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDStairBlock> PINK_TERRACOTTA_STAIRS =
            stairs("pink_terracotta_stairs", () -> Blocks.PINK_TERRACOTTA);

    public static BlockWithItemRegistryHandle<MDSlabBlock> TERRACOTTA_SLAB =
            slab("terracotta_slab", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> WHITE_TERRACOTTA_SLAB =
            slab("white_terracotta_slab", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_GRAY_TERRACOTTA_SLAB =
            slab("light_gray_terracotta_slab", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> GRAY_TERRACOTTA_SLAB =
            slab("gray_terracotta_slab", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLACK_TERRACOTTA_SLAB =
            slab("black_terracotta_slab", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BROWN_TERRACOTTA_SLAB =
            slab("brown_terracotta_slab", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> RED_TERRACOTTA_SLAB =
            slab("red_terracotta_slab", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> ORANGE_TERRACOTTA_SLAB =
            slab("orange_terracotta_slab", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> YELLOW_TERRACOTTA_SLAB =
            slab("yellow_terracotta_slab", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIME_TERRACOTTA_SLAB =
            slab("lime_terracotta_slab", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> GREEN_TERRACOTTA_SLAB =
            slab("green_terracotta_slab", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> CYAN_TERRACOTTA_SLAB =
            slab("cyan_terracotta_slab", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_BLUE_TERRACOTTA_SLAB =
            slab("light_blue_terracotta_slab", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLUE_TERRACOTTA_SLAB =
            slab("blue_terracotta_slab", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> PURPLE_TERRACOTTA_SLAB =
            slab("purple_terracotta_slab", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> MAGENTA_TERRACOTTA_SLAB =
            slab("magenta_terracotta_slab", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDSlabBlock> PINK_TERRACOTTA_SLAB =
            slab("pink_terracotta_slab", () -> Blocks.PINK_TERRACOTTA);

    public static BlockWithItemRegistryHandle<MDWallBlock> TERRACOTTA_WALL =
            wall("terracotta_wall", () -> Blocks.TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> WHITE_TERRACOTTA_WALL =
            wall("white_terracotta_wall", () -> Blocks.WHITE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> LIGHT_GRAY_TERRACOTTA_WALL =
            wall("light_gray_terracotta_wall", () -> Blocks.LIGHT_GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> GRAY_TERRACOTTA_WALL =
            wall("gray_terracotta_wall", () -> Blocks.GRAY_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> BLACK_TERRACOTTA_WALL =
            wall("black_terracotta_wall", () -> Blocks.BLACK_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> BROWN_TERRACOTTA_WALL =
            wall("brown_terracotta_wall", () -> Blocks.BROWN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> RED_TERRACOTTA_WALL =
            wall("red_terracotta_wall", () -> Blocks.RED_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> ORANGE_TERRACOTTA_WALL =
            wall("orange_terracotta_wall", () -> Blocks.ORANGE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> YELLOW_TERRACOTTA_WALL =
            wall("yellow_terracotta_wall", () -> Blocks.YELLOW_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> LIME_TERRACOTTA_WALL =
            wall("lime_terracotta_wall", () -> Blocks.LIME_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> GREEN_TERRACOTTA_WALL =
            wall("green_terracotta_wall", () -> Blocks.GREEN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> CYAN_TERRACOTTA_WALL =
            wall("cyan_terracotta_wall", () -> Blocks.CYAN_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> LIGHT_BLUE_TERRACOTTA_WALL =
            wall("light_blue_terracotta_wall", () -> Blocks.LIGHT_BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> BLUE_TERRACOTTA_WALL =
            wall("blue_terracotta_wall", () -> Blocks.BLUE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> PURPLE_TERRACOTTA_WALL =
            wall("purple_terracotta_wall", () -> Blocks.PURPLE_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> MAGENTA_TERRACOTTA_WALL =
            wall("magenta_terracotta_wall", () -> Blocks.MAGENTA_TERRACOTTA);
    public static BlockWithItemRegistryHandle<MDWallBlock> PINK_TERRACOTTA_WALL =
            wall("pink_terracotta_wall", () -> Blocks.PINK_TERRACOTTA);

    //Horizontal Panes:

    public static BlockWithItemRegistryHandle<MDHorizontalPaneBlock> HORIZONTAL_GLASS_PANE =
            horizontalPane("horizontal_glass_pane", () -> Blocks.GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> WHITE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("white_horizontal_glass_pane", () -> Blocks.WHITE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> LIGHT_GRAY_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("light_gray_horizontal_glass_pane", () -> Blocks.LIGHT_GRAY_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> GRAY_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("gray_horizontal_glass_pane", () -> Blocks.GRAY_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> BLACK_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("black_horizontal_glass_pane", () -> Blocks.BLACK_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> BROWN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("brown_horizontal_glass_pane", () -> Blocks.BROWN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> RED_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("red_horizontal_glass_pane", () -> Blocks.RED_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> ORANGE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("orange_horizontal_glass_pane", () -> Blocks.ORANGE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> YELLOW_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("yellow_horizontal_glass_pane", () -> Blocks.YELLOW_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> LIME_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("lime_horizontal_glass_pane", () -> Blocks.LIME_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> GREEN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("green_horizontal_glass_pane", () -> Blocks.GREEN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> CYAN_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("cyan_horizontal_glass_pane", () -> Blocks.CYAN_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> LIGHT_BLUE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("light_blue_horizontal_glass_pane", () -> Blocks.LIGHT_BLUE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> BLUE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("blue_horizontal_glass_pane", () -> Blocks.BLUE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> PURPLE_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("purple_horizontal_glass_pane", () -> Blocks.PURPLE_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> MAGENTA_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("magenta_horizontal_glass_pane", () -> Blocks.MAGENTA_STAINED_GLASS);
    public static BlockWithItemRegistryHandle<MDStainedHorizontalPaneBlock> PINK_HORIZONTAL_GLASS_PANE =
            stainedHorizontalPane("pink_horizontal_glass_pane", () -> Blocks.PINK_STAINED_GLASS);

    //Colored Lamps:

    public static BlockWithItemRegistryHandle<MDBlock> WHITE_LAMP =
            coloredLamp("white_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> LIGHT_GRAY_LAMP =
            coloredLamp("light_gray_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> GRAY_LAMP =
            coloredLamp("gray_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> BLACK_LAMP =
            coloredLamp("black_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> BROWN_LAMP =
            coloredLamp("brown_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> RED_LAMP =
            coloredLamp("red_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> ORANGE_LAMP =
            coloredLamp("orange_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> YELLOW_LAMP =
            coloredLamp("yellow_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> LIME_LAMP =
            coloredLamp("lime_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> GREEN_LAMP =
            coloredLamp("green_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> CYAN_LAMP =
            coloredLamp("cyan_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> LIGHT_BLUE_LAMP =
            coloredLamp("light_blue_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> BLUE_LAMP =
            coloredLamp("blue_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> PURPLE_LAMP =
            coloredLamp("purple_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> MAGENTA_LAMP =
            coloredLamp("magenta_lamp");
    public static BlockWithItemRegistryHandle<MDBlock> PINK_LAMP =
            coloredLamp("pink_lamp");

    public static BlockWithItemRegistryHandle<MDStairBlock> REDSTONE_LAMP_STAIRS =
            Services.REGISTRY.registerBlockWithItem("redstone_lamp_stairs",
                    properties -> new MDStairBlock(
                            properties
                                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                                    .lightLevel((_) -> 15)
                                    .strength(0.3F)
                                    .sound(SoundType.GLASS)));

    public static BlockWithItemRegistryHandle<MDStairBlock> WHITE_LAMP_STAIRS =
            stairs("white_lamp_stairs", () -> MDBlocks.WHITE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_GRAY_LAMP_STAIRS =
            stairs("light_gray_lamp_stairs", () -> MDBlocks.LIGHT_GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> GRAY_LAMP_STAIRS =
            stairs("gray_lamp_stairs", () -> MDBlocks.GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> BLACK_LAMP_STAIRS =
            stairs("black_lamp_stairs", () -> MDBlocks.BLACK_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> BROWN_LAMP_STAIRS =
            stairs("brown_lamp_stairs", () -> MDBlocks.BROWN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> RED_LAMP_STAIRS =
            stairs("red_lamp_stairs", () -> MDBlocks.RED_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> ORANGE_LAMP_STAIRS =
            stairs("orange_lamp_stairs", () -> MDBlocks.ORANGE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> YELLOW_LAMP_STAIRS =
            stairs("yellow_lamp_stairs", () -> MDBlocks.YELLOW_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> LIME_LAMP_STAIRS =
            stairs("lime_lamp_stairs", () -> MDBlocks.LIME_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> GREEN_LAMP_STAIRS =
            stairs("green_lamp_stairs", () -> MDBlocks.GREEN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> CYAN_LAMP_STAIRS =
            stairs("cyan_lamp_stairs", () -> MDBlocks.CYAN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> LIGHT_BLUE_LAMP_STAIRS =
            stairs("light_blue_lamp_stairs", () -> MDBlocks.LIGHT_BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> BLUE_LAMP_STAIRS =
            stairs("blue_lamp_stairs", () -> MDBlocks.BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> PURPLE_LAMP_STAIRS =
            stairs("purple_lamp_stairs", () -> MDBlocks.PURPLE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> MAGENTA_LAMP_STAIRS =
            stairs("magenta_lamp_stairs", () -> MDBlocks.MAGENTA_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDStairBlock> PINK_LAMP_STAIRS =
            stairs("pink_lamp_stairs", () -> MDBlocks.PINK_LAMP.block().get());

    public static BlockWithItemRegistryHandle<MDSlabBlock> REDSTONE_LAMP_SLAB =
            slab("redstone_lamp_slab", () -> MDBlocks.REDSTONE_LAMP_STAIRS.block().get());

    public static BlockWithItemRegistryHandle<MDSlabBlock> WHITE_LAMP_SLAB =
            slab("white_lamp_slab", () -> MDBlocks.WHITE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_GRAY_LAMP_SLAB =
            slab("light_gray_lamp_slab", () -> MDBlocks.LIGHT_GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> GRAY_LAMP_SLAB =
            slab("gray_lamp_slab", () -> MDBlocks.GRAY_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLACK_LAMP_SLAB =
            slab("black_lamp_slab", () -> MDBlocks.BLACK_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> BROWN_LAMP_SLAB =
            slab("brown_lamp_slab", () -> MDBlocks.BROWN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> RED_LAMP_SLAB =
            slab("red_lamp_slab", () -> MDBlocks.RED_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> ORANGE_LAMP_SLAB =
            slab("orange_lamp_slab", () -> MDBlocks.ORANGE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> YELLOW_LAMP_SLAB =
            slab("yellow_lamp_slab", () -> MDBlocks.YELLOW_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIME_LAMP_SLAB =
            slab("lime_lamp_slab", () -> MDBlocks.LIME_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> GREEN_LAMP_SLAB =
            slab("green_lamp_slab", () -> MDBlocks.GREEN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> CYAN_LAMP_SLAB =
            slab("cyan_lamp_slab", () -> MDBlocks.CYAN_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> LIGHT_BLUE_LAMP_SLAB =
            slab("light_blue_lamp_slab", () -> MDBlocks.LIGHT_BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> BLUE_LAMP_SLAB =
            slab("blue_lamp_slab", () -> MDBlocks.BLUE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> PURPLE_LAMP_SLAB =
            slab("purple_lamp_slab", () -> MDBlocks.PURPLE_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> MAGENTA_LAMP_SLAB =
            slab("magenta_lamp_slab", () -> MDBlocks.MAGENTA_LAMP.block().get());
    public static BlockWithItemRegistryHandle<MDSlabBlock> PINK_LAMP_SLAB =
            slab("pink_lamp_slab", () -> MDBlocks.PINK_LAMP.block().get());

    public static BlockWithItemRegistryHandle<MDRodBlock> WHITE_GLOWING_ROD =
            rodBlock("white");
    public static BlockWithItemRegistryHandle<MDRodBlock> LIGHT_GRAY_GLOWING_ROD =
            rodBlock("light_gray");
    public static BlockWithItemRegistryHandle<MDRodBlock> GRAY_GLOWING_ROD =
            rodBlock("gray");
    public static BlockWithItemRegistryHandle<MDRodBlock> BLACK_GLOWING_ROD =
            rodBlock("black");
    public static BlockWithItemRegistryHandle<MDRodBlock> BROWN_GLOWING_ROD =
            rodBlock("brown");
    public static BlockWithItemRegistryHandle<MDRodBlock> RED_GLOWING_ROD =
            rodBlock("red");
    public static BlockWithItemRegistryHandle<MDRodBlock> ORANGE_GLOWING_ROD =
            rodBlock("orange");
    public static BlockWithItemRegistryHandle<MDRodBlock> YELLOW_GLOWING_ROD =
            rodBlock("yellow");
    public static BlockWithItemRegistryHandle<MDRodBlock> LIME_GLOWING_ROD =
            rodBlock("lime");
    public static BlockWithItemRegistryHandle<MDRodBlock> GREEN_GLOWING_ROD =
            rodBlock("green");
    public static BlockWithItemRegistryHandle<MDRodBlock> CYAN_GLOWING_ROD =
            rodBlock("cyan");
    public static BlockWithItemRegistryHandle<MDRodBlock> LIGHT_BLUE_GLOWING_ROD =
            rodBlock("light_blue");
    public static BlockWithItemRegistryHandle<MDRodBlock> BLUE_GLOWING_ROD =
            rodBlock("blue");
    public static BlockWithItemRegistryHandle<MDRodBlock> PURPLE_GLOWING_ROD =
            rodBlock("purple");
    public static BlockWithItemRegistryHandle<MDRodBlock> MAGENTA_GLOWING_ROD =
            rodBlock("magenta");
    public static BlockWithItemRegistryHandle<MDRodBlock> PINK_GLOWING_ROD =
            rodBlock("pink");
}
package masons_dream.registry.compat.RegionsUnexplored;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import masons_dream.Constants;
import masons_dream.blocks.*;
import masons_dream.blocks.cryingObsidian.MDCryingObsidianSlabBlock;
import masons_dream.blocks.cryingObsidian.MDCryingObsidianStairBlock;
import masons_dream.blocks.cryingObsidian.MDCryingObsidianWallBlock;
import masons_dream.blocks.redstone.MDRedstoneOreBlock;
import masons_dream.registry.MDBlocks;
import masons_dream.various.MDBlockSetTypes;
import masons_dream.various.MDWoodTypes;
import masons_dream.services.Services;
import masons_dream.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

@SuppressWarnings({"SameParameterValue", "RedundantCast"})
public final class MDCompatRUBlocks {
    private MDCompatRUBlocks() {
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
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }
    static BlockWithItemRegistryHandle<MDBlock> block(String name, BlockBehaviour.Properties properties) {
        return block(name, _ ->
                new MDBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }

    static BlockWithItemRegistryHandle<MDStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }
    static BlockWithItemRegistryHandle<MDStairBlock> stairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }

    static BlockWithItemRegistryHandle<MDSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }
    static BlockWithItemRegistryHandle<MDSlabBlock> slab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }

    static BlockWithItemRegistryHandle<MDWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }
    static BlockWithItemRegistryHandle<MDWallBlock> wall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDWallBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }

    static BlockWithItemRegistryHandle<MDFenceBlock> fence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }

    static BlockWithItemRegistryHandle<MDFenceGateBlock> fenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceGateBlock(type, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }

    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, Supplier<Block> base, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDButtonBlock(type, pressedTime, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, Supplier<Block> base, BlockSetType type) {
        return button(name, base, type, 20);
    }

    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDButtonBlock(type, pressedTime, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return button(name, properties, type, 20);
    }

    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDPressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name))), time));
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type) {
        return pressurePlate(name, base, type, 20);
    }

    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDPressurePlateBlock(type, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name))), time));
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return pressurePlate(name, properties, type, 20);
    }

    static BlockWithItemRegistryHandle<MDExperienceBlock> ores(String name, IntProvider intProvider, float strength) {
        //Gives ores different properties depending on their source material
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("chalk")) {
            soundType = SoundType.TUFF;
            mapColor = MapColor.STONE;
            destroyTime = strength * 0.8F;
            explosionResistance = strength;
        } else if (name.contains("argillite")) {
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_ORANGE;
            destroyTime = strength;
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
                .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }
    static BlockWithItemRegistryHandle<MDRedstoneOreBlock> redstoneOres(String name, IntProvider intProvider, float strength) {
        //Same as for OreBlocks, but for RedstoneOreBlocks
        SoundType soundType;
        MapColor mapColor;
        float destroyTime;
        float explosionResistance;
        if (name.contains("chalk")) {
            soundType = SoundType.TUFF;
            mapColor = MapColor.STONE;
            destroyTime = strength * 0.8F;
            explosionResistance = strength;
        } else if (name.contains("argillite")) {
            soundType = SoundType.CALCITE;
            mapColor = MapColor.TERRACOTTA_ORANGE;
            destroyTime = strength;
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
                .setId(ResourceKey.create(Registries.BLOCK, Constants.id(name)))));
    }

    //Main Registry Body
    //Chalk

    public static final BlockWithItemRegistryHandle<MDWallBlock> CHALK_WALL =
            wall("chalk_wall",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
                    );

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_CHALK =
            block("cobbled_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_CHALK_STAIRS =
            stairs("cobbled_chalk_stairs", () -> MDCompatRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_CHALK_SLAB =
            slab("cobbled_chalk_slab", () -> MDCompatRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_CHALK_WALL =
            wall("cobbled_chalk_wall", () -> MDCompatRUBlocks.COBBLED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_CHALK_WALL =
            wall("polished_chalk_wall",
                    BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF)
                    .strength(0.5F)
                    .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_CHALK_BUTTON =
            button("polished_chalk_button",
                    BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF)
                    .strength(0.5F)
                    .requiresCorrectToolForDrops(),
                    MDBlockSetTypes.TUFF);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_CHALK_PRESSURE_PLATE =
            pressurePlate("polished_chalk_pressure_plate",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops(),
                    MDBlockSetTypes.TUFF);

    public static final BlockWithItemRegistryHandle<MDWallBlock> CHALK_BRICK_WALL =
            wall("chalk_brick_wall",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );

    public static final BlockWithItemRegistryHandle<MDBlock> CHALK_TILES =
            block("chalk_tiles",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> CHALK_TILE_STAIRS =
            stairs("chalk_tile_stairs", () -> MDCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> CHALK_TILE_SLAB =
            slab("chalk_tile_slab", () -> MDCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> CHALK_TILE_WALL =
            wall("chalk_tile_wall", () -> MDCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> CHALK_TILE_FENCE =
            fence("chalk_tile_fence", () -> MDCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> CHALK_TILE_FENCE_GATE =
            fenceGate("chalk_tile_fence_gate", () -> MDCompatRUBlocks.CHALK_TILES.block().get(), MDWoodTypes.TUFF);

    //Mossy Chalk Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_CHALK =
            block("mossy_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_CHALK_STAIRS =
            stairs("mossy_chalk_stairs", () -> MDCompatRUBlocks.MOSSY_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_CHALK_SLAB =
            slab("mossy_chalk_slab", () -> MDCompatRUBlocks.MOSSY_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_CHALK_WALL =
            wall("mossy_chalk_wall", () -> MDCompatRUBlocks.MOSSY_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_CHALK =
            block("mossy_cobbled_chalk", () -> MDCompatRUBlocks.COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_CHALK_STAIRS =
            stairs("mossy_cobbled_chalk_stairs", () -> MDCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_CHALK_SLAB =
            slab("mossy_cobbled_chalk_slab", () -> MDCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_CHALK_WALL =
            wall("mossy_cobbled_chalk_wall", () -> MDCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_CHALK =
            block("mossy_polished_chalk",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_CHALK_STAIRS =
            stairs("mossy_polished_chalk_stairs", () -> MDCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_CHALK_SLAB =
            slab("mossy_polished_chalk_slab", () -> MDCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_CHALK_WALL =
            wall("mossy_polished_chalk_wall", () -> MDCompatRUBlocks.MOSSY_POLISHED_CHALK.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_CHALK_BRICKS =
            block("mossy_chalk_bricks",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .sound(SoundType.TUFF)
                            .strength(0.5F)
                            .requiresCorrectToolForDrops()
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_CHALK_BRICK_STAIRS =
            stairs("mossy_chalk_brick_stairs", () -> MDCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_CHALK_BRICK_SLAB =
            slab("mossy_chalk_brick_slab", () -> MDCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_CHALK_BRICK_WALL =
            wall("mossy_chalk_brick_wall", () -> MDCompatRUBlocks.MOSSY_CHALK_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDRotatedPillarBlock> MOSSY_CHALK_PILLAR =
            Services.REGISTRY.registerBlockWithItem("mossy_chalk_pillar", _ ->
                    new MDRotatedPillarBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .sound(SoundType.TUFF)
                                    .strength(0.5F)
                                    .requiresCorrectToolForDrops()
                                    .setId(ResourceKey.create(Registries.BLOCK, Constants.id("mossy_chalk_pillar")))
                    )
            );

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_CHALK_TILES =
            block("mossy_chalk_tiles", () -> MDCompatRUBlocks.CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_CHALK_TILE_STAIRS =
            stairs("mossy_chalk_tile_stairs", () -> MDCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_CHALK_TILE_SLAB =
            slab("mossy_chalk_tile_slab", () -> MDCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_CHALK_TILE_WALL =
            wall("mossy_chalk_tile_wall", () -> MDCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_CHALK_TILE_FENCE =
            fence("mossy_chalk_tile_fence", () -> MDCompatRUBlocks.MOSSY_CHALK_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_CHALK_TILE_FENCE_GATE =
            fenceGate("mossy_chalk_tile_fence_gate", () -> MDCompatRUBlocks.MOSSY_CHALK_TILES.block().get(), MDWoodTypes.TUFF);

    //Argillite

    public static final BlockWithItemRegistryHandle<MDStairBlock> ARGILLITE_STAIRS =
            stairs("argillite_stairs",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ARGILLITE_SLAB =
            slab("argillite_slab",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<MDWallBlock> ARGILLITE_WALL =
            wall("argillite_wall",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );

    public static final BlockWithItemRegistryHandle<MDBlock> COBBLED_ARGILLITE =
            block("cobbled_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBBLED_ARGILLITE_STAIRS =
            stairs("cobbled_argillite_stairs", () -> MDCompatRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBBLED_ARGILLITE_SLAB =
            slab("cobbled_argillite_slab", () -> MDCompatRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBBLED_ARGILLITE_WALL =
            wall("cobbled_argillite_wall", () -> MDCompatRUBlocks.COBBLED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_ARGILLITE =
            block("polished_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_ARGILLITE_STAIRS =
            stairs("polished_argillite_stairs", () -> MDCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_ARGILLITE_SLAB =
            slab("polished_argillite_slab", () -> MDCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_ARGILLITE_WALL =
            wall("polished_argillite_wall", () -> MDCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_ARGILLITE_BUTTON =
            button("polished_argillite_button", () -> MDCompatRUBlocks.POLISHED_ARGILLITE.block().get(), MDBlockSetTypes.CALCITE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_ARGILLITE_PRESSURE_PLATE =
            pressurePlate("polished_argillite_pressure_plate", () -> MDCompatRUBlocks.POLISHED_ARGILLITE.block().get(), MDBlockSetTypes.CALCITE);

    public static final BlockWithItemRegistryHandle<MDBlock> ARGILLITE_BRICKS =
            block("argillite_bricks", () -> MDCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> ARGILLITE_BRICK_STAIRS =
            stairs("argillite_brick_stairs", () -> MDCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ARGILLITE_BRICK_SLAB =
            slab("argillite_brick_slab", () -> MDCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ARGILLITE_BRICK_WALL =
            wall("argillite_brick_wall", () -> MDCompatRUBlocks.ARGILLITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> ARGILLITE_TILES =
            block("argillite_tiles", () -> MDCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> ARGILLITE_TILE_STAIRS =
            stairs("argillite_tile_stairs", () -> MDCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ARGILLITE_TILE_SLAB =
            slab("argillite_tile_slab", () -> MDCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ARGILLITE_TILE_WALL =
            wall("argillite_tile_wall", () -> MDCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> ARGILLITE_TILE_FENCE =
            fence("argillite_tile_fence", () -> MDCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> ARGILLITE_TILE_FENCE_GATE =
            fenceGate("argillite_tile_fence_gate", () -> MDCompatRUBlocks.ARGILLITE_TILES.block().get(), MDWoodTypes.CALCITE);

    //Mossy Argillite Blocks

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_ARGILLITE =
            block("mossy_argillite",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                            .mapColor(MapColor.TERRACOTTA_ORANGE)
                            .sound(SoundType.CALCITE)
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_ARGILLITE_STAIRS =
            stairs("mossy_argillite_stairs", () -> MDCompatRUBlocks.MOSSY_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_ARGILLITE_SLAB =
            slab("mossy_argillite_slab", () -> MDCompatRUBlocks.MOSSY_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_ARGILLITE_WALL =
            wall("mossy_argillite_wall", () -> MDCompatRUBlocks.MOSSY_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_COBBLED_ARGILLITE =
            block("mossy_cobbled_argillite", () -> MDCompatRUBlocks.COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_COBBLED_ARGILLITE_STAIRS =
            stairs("mossy_cobbled_argillite_stairs", () -> MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_COBBLED_ARGILLITE_SLAB =
            slab("mossy_cobbled_argillite_slab", () -> MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_COBBLED_ARGILLITE_WALL =
            wall("mossy_cobbled_argillite_wall", () -> MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_POLISHED_ARGILLITE =
            block("mossy_polished_argillite", () -> MDCompatRUBlocks.POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_POLISHED_ARGILLITE_STAIRS =
            stairs("mossy_polished_argillite_stairs", () -> MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_POLISHED_ARGILLITE_SLAB =
            slab("mossy_polished_argillite_slab", () -> MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_POLISHED_ARGILLITE_WALL =
            wall("mossy_polished_argillite_wall", () -> MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_ARGILLITE_BRICKS =
            block("mossy_argillite_bricks", () -> MDCompatRUBlocks.ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_ARGILLITE_BRICK_STAIRS =
            stairs("mossy_argillite_brick_stairs", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_ARGILLITE_BRICK_SLAB =
            slab("mossy_argillite_brick_slab", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_ARGILLITE_BRICK_WALL =
            wall("mossy_argillite_brick_wall", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> MOSSY_ARGILLITE_TILES =
            block("mossy_argillite_tiles", () -> MDCompatRUBlocks.ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> MOSSY_ARGILLITE_TILE_STAIRS =
            stairs("mossy_argillite_tile_stairs", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> MOSSY_ARGILLITE_TILE_SLAB =
            slab("mossy_argillite_tile_slab", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> MOSSY_ARGILLITE_TILE_WALL =
            wall("mossy_argillite_tile_wall", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> MOSSY_ARGILLITE_TILE_FENCE =
            fence("mossy_argillite_tile_fence", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> MOSSY_ARGILLITE_TILE_FENCE_GATE =
            fenceGate("mossy_argillite_tile_fence_gate", () -> MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.block().get(), MDWoodTypes.TUFF);

    //Cobalt Obsidian

    public static final BlockWithItemRegistryHandle<MDCryingObsidianStairBlock> COBALT_OBSIDIAN_STAIRS =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_stairs",
                    properties -> new MDCryingObsidianStairBlock(properties, 0));
    public static final BlockWithItemRegistryHandle<MDCryingObsidianSlabBlock> COBALT_OBSIDIAN_SLAB =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_slab",
                    properties -> new MDCryingObsidianSlabBlock(properties, 0));
    public static final BlockWithItemRegistryHandle<MDCryingObsidianWallBlock> COBALT_OBSIDIAN_WALL =
            Services.REGISTRY.registerBlockWithItem("cobalt_obsidian_wall",
                    properties -> new MDCryingObsidianWallBlock(properties, 0));

    public static final BlockWithItemRegistryHandle<MDBlock> POLISHED_COBALT_OBSIDIAN =
            block("polished_cobalt_obsidian",
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)
                            .mapColor(MapColor.COLOR_BLACK)
                            .requiresCorrectToolForDrops()
                            .strength(50.0F, 1200.0F)
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> POLISHED_COBALT_OBSIDIAN_STAIRS =
            stairs("polished_cobalt_obsidian_stairs", () -> MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> POLISHED_COBALT_OBSIDIAN_SLAB =
            slab("polished_cobalt_obsidian_slab", () -> MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> POLISHED_COBALT_OBSIDIAN_WALL =
            wall("polished_cobalt_obsidian_wall", () -> MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> COBALT_OBSIDIAN_BRICKS =
            block("cobalt_obsidian_bricks", () -> MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBALT_OBSIDIAN_BRICK_STAIRS =
            stairs("cobalt_obsidian_brick_stairs", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBALT_OBSIDIAN_BRICK_SLAB =
            slab("cobalt_obsidian_brick_slab", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBALT_OBSIDIAN_BRICK_WALL =
            wall("cobalt_obsidian_brick_wall", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> COBALT_OBSIDIAN_TILES =
            block("cobalt_obsidian_tiles", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> COBALT_OBSIDIAN_TILE_STAIRS =
            stairs("cobalt_obsidian_tile_stairs", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> COBALT_OBSIDIAN_TILE_SLAB =
            slab("cobalt_obsidian_tile_slab", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> COBALT_OBSIDIAN_TILE_WALL =
            wall("cobalt_obsidian_tile_wall", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> COBALT_OBSIDIAN_TILE_FENCE =
            fence("cobalt_obsidian_tile_fence", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> COBALT_OBSIDIAN_TILE_FENCE_GATE =
            fenceGate("cobalt_obsidian_tile_fence_gate", () -> MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.block().get(), MDWoodTypes.OBSIDIAN);

    //Ore Variants:

    //Coal

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_COAL_ORE =
            ores("chalk_coal_ore", MDBlocks.coalProvider, MDBlocks.coalStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_COAL_ORE =
            ores("argillite_coal_ore", MDBlocks.coalProvider, MDBlocks.coalStrength);

    //Iron

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_IRON_ORE =
            ores("chalk_iron_ore", MDBlocks.ironProvider, MDBlocks.ironStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_IRON_ORE =
            ores("argillite_iron_ore", MDBlocks.ironProvider, MDBlocks.ironStrength);

    //Copper

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_COPPER_ORE =
            ores("chalk_copper_ore", MDBlocks.copperProvider, MDBlocks.copperStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_COPPER_ORE =
            ores("argillite_copper_ore", MDBlocks.copperProvider, MDBlocks.copperStrength);

    //Gold

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_GOLD_ORE =
            ores("chalk_gold_ore", MDBlocks.goldProvider, MDBlocks.goldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_GOLD_ORE =
            ores("argillite_gold_ore", MDBlocks.goldProvider, MDBlocks.goldStrength);

    //Redstone

    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> CHALK_REDSTONE_ORE =
            redstoneOres("chalk_redstone_ore", MDBlocks.redstoneProvider, MDBlocks.redstoneStrength);
    public static final BlockWithItemRegistryHandle<MDRedstoneOreBlock> ARGILLITE_REDSTONE_ORE =
            redstoneOres("argillite_redstone_ore", MDBlocks.redstoneProvider, MDBlocks.redstoneStrength);

    //Emerald

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_EMERALD_ORE =
            ores("chalk_emerald_ore", MDBlocks.emeraldProvider, MDBlocks.emeraldStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_EMERALD_ORE =
            ores("argillite_emerald_ore", MDBlocks.emeraldProvider, MDBlocks.emeraldStrength);

    //Lapis

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_LAPIS_ORE =
            ores("chalk_lapis_ore", MDBlocks.lapisProvider, MDBlocks.lapisStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_LAPIS_ORE =
            ores("argillite_lapis_ore", MDBlocks.lapisProvider, MDBlocks.lapisStrength);

    //Diamond

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_DIAMOND_ORE =
            ores("chalk_diamond_ore", MDBlocks.diamondProvider, MDBlocks.diamondStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_DIAMOND_ORE =
            ores("argillite_diamond_ore", MDBlocks.diamondProvider, MDBlocks.diamondStrength);

    //Malachite

    public static final BlockWithItemRegistryHandle<MDExperienceBlock> CHALK_MALACHITE_ORE =
            ores("chalk_malachite_ore", MDBlocks.malachiteProvider, MDBlocks.malachiteStrength);
    public static final BlockWithItemRegistryHandle<MDExperienceBlock> ARGILLITE_MALACHITE_ORE =
            ores("argillite_malachite_ore", MDBlocks.malachiteProvider, MDBlocks.malachiteStrength);

}

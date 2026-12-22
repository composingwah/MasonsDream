package masons_dream.registry.compat.BiomesOPlenty;

import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import masons_dream.Constants;
import masons_dream.blocks.*;
import masons_dream.blocks.gem.*;
import masons_dream.various.MDBlockSetTypes;
import masons_dream.various.MDWoodTypes;
import masons_dream.services.Services;
import masons_dream.services.util.BlockWithItemRegistryHandle;

import java.util.function.Function;
import java.util.function.Supplier;

@SuppressWarnings({"SameParameterValue", "RedundantCast"})
public final class MDCompatBOPBlocks {
    private MDCompatBOPBlocks() {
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
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDBlock> block(String name, BlockBehaviour.Properties properties) {
        return block(name, _ ->
                new MDBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDStairBlock> stairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStairBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDStairBlock> stairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDSlabBlock> slab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDSlabBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDSlabBlock> slab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDWallBlock> wall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDWallBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDWallBlock> wall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDWallBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDFenceBlock> fence(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceBlock(BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDFenceGateBlock> fenceGate(String name, Supplier<Block> base, WoodType type) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDFenceGateBlock(type, BlockBehaviour.Properties
                        .ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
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
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type, int pressedTime) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDButtonBlock(type, pressedTime, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name)))));
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return button(name, properties, type, 20);
    }
    static BlockWithItemRegistryHandle<MDButtonBlock> button(String name, BlockBehaviour.Properties properties) {
        return button(name, properties, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDPressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy((BlockBehaviour) base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, Supplier<Block> base, BlockSetType type) {
        return pressurePlate(name, base, type, 20);
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type, int time) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDPressurePlateBlock(type, properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))), time));
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties, BlockSetType type) {
        return pressurePlate(name, properties, type, 20);
    }
    static BlockWithItemRegistryHandle<MDPressurePlateBlock> pressurePlate(String name, BlockBehaviour.Properties properties) {
        return pressurePlate(name, properties, BlockSetType.STONE);
    }
    static BlockWithItemRegistryHandle<MDGemBlock> gemBlock(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemStairBlock> gemStairs(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemStairBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemStairBlock> gemStairs(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemStairBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemSlabBlock> gemSlab(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemSlabBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemSlabBlock> gemSlab(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemSlabBlock(properties
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemWallBlock> gemWall(String name, Supplier<Block> base) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemWallBlock(BlockBehaviour.Properties.ofFullCopy(base.get())
                        .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name))))
        );
    }
    static BlockWithItemRegistryHandle<MDGemWallBlock> gemWall(String name, BlockBehaviour.Properties properties) {
        return Services.REGISTRY.registerBlockWithItem(name, _ ->
                new MDGemWallBlock(properties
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

    //Main Registry Body

    //White Sandstone Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_WHITE_SANDSTONE_WALL =
            wall("smooth_white_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_WHITE_SANDSTONE_STAIRS =
            stairs("cut_white_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_WHITE_SANDSTONE_WALL =
            wall("cut_white_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDButtonBlock> CUT_WHITE_SANDSTONE_BUTTON =
            button("cut_white_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> CUT_WHITE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_white_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<MDBlock> WHITE_SANDSTONE_BRICKS =
            block("white_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_WHITE_SANDSTONE_BRICKS =
            block("cracked_white_sandstone_bricks", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> WHITE_SANDSTONE_BRICK_STAIRS =
            stairs("white_sandstone_brick_stairs", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> WHITE_SANDSTONE_BRICK_SLAB =
            slab("white_sandstone_brick_slab", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> WHITE_SANDSTONE_BRICK_WALL =
            wall("white_sandstone_brick_wall", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> WHITE_SANDSTONE_TILES =
            block("white_sandstone_tiles", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_WHITE_SANDSTONE_TILES =
            block("cracked_white_sandstone_tiles", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> WHITE_SANDSTONE_TILE_STAIRS =
            stairs("white_sandstone_tile_stairs", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> WHITE_SANDSTONE_TILE_SLAB =
            slab("white_sandstone_tile_slab", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> WHITE_SANDSTONE_TILE_WALL =
            wall("white_sandstone_tile_wall", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> WHITE_SANDSTONE_TILE_FENCE =
            fence("white_sandstone_tile_fence", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> WHITE_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("white_sandstone_tile_fence_gate", () -> MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Orange Sandstone Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_ORANGE_SANDSTONE_WALL =
            wall("smooth_orange_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_ORANGE_SANDSTONE_STAIRS =
            stairs("cut_orange_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_ORANGE_SANDSTONE_WALL =
            wall("cut_orange_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDButtonBlock> CUT_ORANGE_SANDSTONE_BUTTON =
            button("cut_orange_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> CUT_ORANGE_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_orange_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<MDBlock> ORANGE_SANDSTONE_BRICKS =
            block("orange_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_ORANGE_SANDSTONE_BRICKS =
            block("cracked_orange_sandstone_bricks", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> ORANGE_SANDSTONE_BRICK_STAIRS =
            stairs("orange_sandstone_brick_stairs", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ORANGE_SANDSTONE_BRICK_SLAB =
            slab("orange_sandstone_brick_slab", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ORANGE_SANDSTONE_BRICK_WALL =
            wall("orange_sandstone_brick_wall", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> ORANGE_SANDSTONE_TILES =
            block("orange_sandstone_tiles", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_ORANGE_SANDSTONE_TILES =
            block("cracked_orange_sandstone_tiles", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> ORANGE_SANDSTONE_TILE_STAIRS =
            stairs("orange_sandstone_tile_stairs", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ORANGE_SANDSTONE_TILE_SLAB =
            slab("orange_sandstone_tile_slab", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ORANGE_SANDSTONE_TILE_WALL =
            wall("orange_sandstone_tile_wall", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> ORANGE_SANDSTONE_TILE_FENCE =
            fence("orange_sandstone_tile_fence", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> ORANGE_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("orange_sandstone_tile_fence_gate", () -> MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Black Sandstone Blocks

    public static final BlockWithItemRegistryHandle<MDWallBlock> SMOOTH_BLACK_SANDSTONE_WALL =
            wall("smooth_black_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            );

    public static final BlockWithItemRegistryHandle<MDStairBlock> CUT_BLACK_SANDSTONE_STAIRS =
            stairs("cut_black_sandstone_stairs", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDWallBlock> CUT_BLACK_SANDSTONE_WALL =
            wall("cut_black_sandstone_wall", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDButtonBlock> CUT_BLACK_SANDSTONE_BUTTON =
            button("cut_black_sandstone_button", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> CUT_BLACK_SANDSTONE_PRESSURE_PLATE =
            pressurePlate("cut_black_sandstone_pressure_plate", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            );

    public static final BlockWithItemRegistryHandle<MDBlock> BLACK_SANDSTONE_BRICKS =
            block("black_sandstone_bricks", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.QUARTZ)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_BLACK_SANDSTONE_BRICKS =
            block("cracked_black_sandstone_bricks", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> BLACK_SANDSTONE_BRICK_STAIRS =
            stairs("black_sandstone_brick_stairs", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BLACK_SANDSTONE_BRICK_SLAB =
            slab("black_sandstone_brick_slab", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BLACK_SANDSTONE_BRICK_WALL =
            wall("black_sandstone_brick_wall", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> BLACK_SANDSTONE_TILES =
            block("black_sandstone_tiles", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDBlock> CRACKED_BLACK_SANDSTONE_TILES =
            block("cracked_black_sandstone_tiles", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDStairBlock> BLACK_SANDSTONE_TILE_STAIRS =
            stairs("black_sandstone_tile_stairs", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> BLACK_SANDSTONE_TILE_SLAB =
            slab("black_sandstone_tile_slab", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> BLACK_SANDSTONE_TILE_WALL =
            wall("black_sandstone_tile_wall", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> BLACK_SANDSTONE_TILE_FENCE =
            fence("black_sandstone_tile_fence", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> BLACK_SANDSTONE_TILE_FENCE_GATE =
            fenceGate("black_sandstone_tile_fence_gate", () -> MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.block().get(), MDWoodTypes.STONE);

    //Sphalerite Blocks

    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_SPHALERITE_BUTTON =
            button("polished_sphalerite_button", () -> BOPBlocks.POLISHED_SPHALERITE, MDBlockSetTypes.CALCITE);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_SPHALERITE_PRESSURE_PLATE =
            pressurePlate("polished_sphalerite_pressure_plate", () -> BOPBlocks.POLISHED_SPHALERITE, MDBlockSetTypes.CALCITE);

    public static final BlockWithItemRegistryHandle<MDBlock> SPHALERITE_TILES =
            block("sphalerite_tiles", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GLOW_LICHEN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.CALCITE)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F)
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> SPHALERITE_TILE_STAIRS =
            stairs("sphalerite_tile_stairs", () -> MDCompatBOPBlocks.SPHALERITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> SPHALERITE_TILE_SLAB =
            slab("sphalerite_tile_slab", () -> MDCompatBOPBlocks.SPHALERITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> SPHALERITE_TILE_WALL =
            wall("sphalerite_tile_wall", () -> MDCompatBOPBlocks.SPHALERITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> SPHALERITE_TILE_FENCE =
            fence("sphalerite_tile_fence", () -> MDCompatBOPBlocks.SPHALERITE_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> SPHALERITE_TILE_FENCE_GATE =
            fenceGate("sphalerite_tile_fence_gate", () -> MDCompatBOPBlocks.SPHALERITE_TILES.block().get(), MDWoodTypes.CALCITE);

    //Orpiment Blocks

    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_ORPIMENT_BUTTON =
            button("polished_orpiment_button", () -> BOPBlocks.POLISHED_ORPIMENT, MDBlockSetTypes.STONES);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_ORPIMENT_PRESSURE_PLATE =
            pressurePlate("polished_orpiment_pressure_plate", () -> BOPBlocks.POLISHED_ORPIMENT, MDBlockSetTypes.STONES);

    public static final BlockWithItemRegistryHandle<MDBlock> ORPIMENT_TILES =
            block("orpiment_tiles", BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(1.0F, 3.0F)
            );
    public static final BlockWithItemRegistryHandle<MDStairBlock> ORPIMENT_TILE_STAIRS =
            stairs("orpiment_tile_stairs", () -> MDCompatBOPBlocks.ORPIMENT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ORPIMENT_TILE_SLAB =
            slab("orpiment_tile_slab", () -> MDCompatBOPBlocks.ORPIMENT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ORPIMENT_TILE_WALL =
            wall("orpiment_tile_wall", () -> MDCompatBOPBlocks.ORPIMENT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> ORPIMENT_TILE_FENCE =
            fence("orpiment_tile_fence", () -> MDCompatBOPBlocks.ORPIMENT_TILES.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> ORPIMENT_TILE_FENCE_GATE =
            fenceGate("orpiment_tile_fence_gate", () -> MDCompatBOPBlocks.ORPIMENT_TILES.block().get(), MDWoodTypes.STONE);

    //Rose Quartz Blocks

    public static final BlockWithItemRegistryHandle<MDGemStairBlock> ROSE_QUARTZ_STAIRS =
            gemStairs("rose_quartz_stairs", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 10)
            );
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> ROSE_QUARTZ_SLAB =
            gemSlab("rose_quartz_slab", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 10)
            );
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> ROSE_QUARTZ_WALL =
            gemWall("rose_quartz_wall", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 10)
            );

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_ROSE_QUARTZ_BLOCK =
            gemBlock("polished_rose_quartz_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 6)
            );
    public static final BlockWithItemRegistryHandle<MDGemBlock> CHISELED_ROSE_QUARTZ_BLOCK =
            gemBlock("chiseled_rose_quartz_block", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 11)
            );
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_ROSE_QUARTZ_STAIRS =
            gemStairs("polished_rose_quartz_stairs", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_ROSE_QUARTZ_SLAB =
            gemSlab("polished_rose_quartz_slab", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_ROSE_QUARTZ_WALL =
            gemWall("polished_rose_quartz_wall", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceBlock> POLISHED_ROSE_QUARTZ_FENCE =
            gemFence("polished_rose_quartz_fence", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDGemFenceGateBlock> POLISHED_ROSE_QUARTZ_FENCE_GATE =
            gemFenceGate("polished_rose_quartz_fence_gate", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
    public static final BlockWithItemRegistryHandle<MDButtonBlock> POLISHED_ROSE_QUARTZ_BUTTON =
            button("polished_rose_quartz_button", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);
    public static final BlockWithItemRegistryHandle<MDPressurePlateBlock> POLISHED_ROSE_QUARTZ_PRESSURE_PLATE =
            pressurePlate("polished_rose_quartz_pressure_plate", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get(), MDBlockSetTypes.AMETHYST);

    public static final BlockWithItemRegistryHandle<MDGemBlock> POLISHED_ROSE_QUARTZ_BRICKS =
            gemBlock("polished_rose_quartz_bricks", BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .lightLevel((_) -> 4)
            );
    public static final BlockWithItemRegistryHandle<MDGemStairBlock> POLISHED_ROSE_QUARTZ_BRICK_STAIRS =
            gemStairs("polished_rose_quartz_brick_stairs", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemSlabBlock> POLISHED_ROSE_QUARTZ_BRICK_SLAB =
            gemSlab("polished_rose_quartz_brick_slab", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDGemWallBlock> POLISHED_ROSE_QUARTZ_BRICK_WALL =
            gemWall("polished_rose_quartz_brick_wall", () -> MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BRICKS.block().get());

    public static final BlockWithItemRegistryHandle<MDBlock> ROSE_QUARTZ_ADORNED_BRICKS =
            block("rose_quartz_adorned_bricks",
                    properties -> new MDBlock(
                            properties
                                    .mapColor(MapColor.CRIMSON_STEM)
                                    .instrument(NoteBlockInstrument.HARP)
                                    .sound(SoundType.AMETHYST)
                                    .requiresCorrectToolForDrops()
                                    .lightLevel((_) -> 2)
                                    .strength(2.0F, 6.0F)));
    public static final BlockWithItemRegistryHandle<MDStairBlock> ROSE_QUARTZ_ADORNED_BRICK_STAIRS =
            stairs("rose_quartz_adorned_brick_stairs", () -> MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDSlabBlock> ROSE_QUARTZ_ADORNED_BRICK_SLAB =
            slab("rose_quartz_adorned_brick_slab", () -> MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDWallBlock> ROSE_QUARTZ_ADORNED_BRICK_WALL =
            wall("rose_quartz_adorned_brick_wall", () -> MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceBlock> ROSE_QUARTZ_ADORNED_BRICK_FENCE =
            fence("rose_quartz_adorned_brick_fence", () -> MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());
    public static final BlockWithItemRegistryHandle<MDFenceGateBlock> ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE =
            fenceGate("rose_quartz_adorned_brick_fence_gate", () -> MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get(), MDWoodTypes.AMETHYST);





}

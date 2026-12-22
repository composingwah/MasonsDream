package masons_dream.datagen;

import biomesoplenty.api.block.BOPBlocks;
import masons_dream.blocks.MDRodBlock;
import masons_dream.registry.compat.DropsBackport.MDCompatDBBlocks;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;
import masons_dream.CommonClass;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlockFamilies;
import masons_dream.blocks.MDHorizontalPaneBlock;
import masons_dream.blocks.gem.MDGemClusterBlock;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlockFamilies;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlocks;
import masons_dream.registry.compat.DropsBackport.MDCompatDBBlockFamilies;
import masons_dream.registry.compat.DropsBackport.MDReplacedBlockFamilies;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlockFamilies;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlockFamilies;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;
import masons_dream.services.util.BlockWithItemRegistryHandle;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class MDBlockModelGenerators extends BlockModelGenerators {

    public MDBlockModelGenerators(Consumer<BlockModelDefinitionGenerator> blockStateOutput, ItemModelOutput itemModelOutput, BiConsumer<Identifier, ModelInstance> modelOutput) {
        super(blockStateOutput, itemModelOutput, modelOutput);
    }

    public static Material magma() {
        Identifier id = BuiltInRegistries.BLOCK.getKey(Blocks.MAGMA_BLOCK);
        return new Material(id.withPath("block/magma"));
    }

    private static final Map<Block, String> TEXTURE_FOLDERS = Map.of(
            MDBlocks.MALACHITE_ORE.block().get(), "",
            MDBlocks.DEEPSLATE_MALACHITE_ORE.block().get(), "",
            Blocks.REDSTONE_LAMP, ""
    );

    private static final Set<Block> BOP_COMPAT_BLOCKS = collectBlocks(MDCompatBOPBlocks.class);
    private static final Set<Block> DB_COMPAT_BLOCKS = collectBlocks(MDCompatDBBlocks.class);
    private static final Set<Block> NS_COMPAT_BLOCKS = collectBlocks(MDCompatNSBlocks.class);
    private static final Set<Block> RU_COMPAT_BLOCKS = collectBlocks(MDCompatRUBlocks.class);

    private static Set<Block> collectBlocks(Class<?> registryClass) {
        Set<Block> blocks = new HashSet<>();
        for (Field field : registryClass.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers())
                    && BlockWithItemRegistryHandle.class.isAssignableFrom(field.getType())) {
                try {
                    BlockWithItemRegistryHandle<?> handle = (BlockWithItemRegistryHandle<?>) field.get(null);
                    blocks.add(handle.block().get());
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return blocks;
    }

    private static String folder (Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        String path = id.getPath();
        String correctFolder = BOP_COMPAT_BLOCKS.contains(block) ? "bop_compat/"
                : DB_COMPAT_BLOCKS.contains(block) ? "drop_backport_compat/"
                  : NS_COMPAT_BLOCKS.contains(block) ? "natures_spirit_compat/"
                    : RU_COMPAT_BLOCKS.contains(block) ? "ru_compat/"
                      : path.endsWith("_lamp") || path.endsWith("glowing_rod") ? "colored_blocks/"
                        : path.endsWith("_ore") ? "extra_ores/"
                          : "";
        return TEXTURE_FOLDERS.getOrDefault(block, correctFolder);
    }

    private static Material texture(Block block, String suffix) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        String folder = folder(block);
        return new Material(id.withPath(
                p ->
                        folder == null
                                ? "block/" + p + suffix
                                : "block/" + folder + p + suffix
        ));
    }
    private static Material texture(Block block) {
        return texture(block, "");
    }

    private static final Set<BlockFamily.Variant> OWN_TEXTURE_VARIANTS = Set.of(
            BlockFamily.Variant.BRICKS, BlockFamily.Variant.CHISELED, BlockFamily.Variant.COBBLED,
            BlockFamily.Variant.CRACKED, BlockFamily.Variant.CUT, BlockFamily.Variant.MOSAIC,
            BlockFamily.Variant.POLISHED, BlockFamily.Variant.TILES
    );

    public void folderedCubeModel(Block block) {
        Material texture = texture(block);
        Identifier model = ModelTemplates.CUBE_ALL.create(
                block,
                TextureMapping.cube(texture),
                modelOutput
        );
        blockStateOutput.accept(
                createSimpleBlock(block, plainVariant(model))
        );
        registerSimpleItemModel(block, model);
    }

    public void folderedPillarModel(Block pillar, String suffixSide, String suffixTop) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.SIDE, texture(pillar, suffixSide))
                .put(TextureSlot.END, texture(pillar, suffixTop));
        Identifier model = ModelTemplates.CUBE_COLUMN.create(
                pillar, textures, modelOutput
        );
        blockStateOutput.accept(
                createAxisAlignedPillarBlock(pillar, plainVariant(model))
        );
    }
    public void folderedPillarModel(Block pillar, String suffixTop) {
        folderedPillarModel(pillar, "", suffixTop);
    }
    public void folderedPillarModel(Block pillar) {
        folderedPillarModel(pillar,  "_top");
    }

    public void createGemCluster(MDGemClusterBlock clusterBlock) {
        Material texture = texture(clusterBlock);
        MultiVariant model = plainVariant(
                ModelTemplates.CROSS.create(
                        clusterBlock,
                        TextureMapping.cross(texture),
                        this.modelOutput));
        this.blockStateOutput.accept(
                MultiVariantGenerator
                        .dispatch(clusterBlock, model)
                        .with(ROTATIONS_COLUMN_WITH_FACING));
        Identifier itemModel = ModelTemplates.FLAT_ITEM.create(
                clusterBlock.asItem(),
                TextureMapping.layer0(texture),
                modelOutput);
        registerSimpleItemModel(clusterBlock, itemModel);
    }

    public static final TextureSlot END_ROD = TextureSlot.create("end_rod", TextureSlot.ALL);

    public static final ModelTemplate ROD = new ModelTemplate(
            Optional.of(ModelLocationUtils.getModelLocation(Blocks.END_ROD)),
            Optional.of(""),
            END_ROD,
            TextureSlot.PARTICLE
    );

    public void createRod(MDRodBlock rod) {
        Material texture = texture(rod);
        MultiVariant model = plainVariant(
                ROD.create(
                        rod,
                        new TextureMapping().put(END_ROD, texture).put(TextureSlot.PARTICLE, texture),
                        this.modelOutput
                )
        );
        this.blockStateOutput.accept(
                MultiVariantGenerator
                        .dispatch(rod,model)
                        .with(ROTATIONS_COLUMN_WITH_FACING)
        );
    }

    public void createSmoothSlab(Block base, Block slab) { // Creates a Slab similar to the vanilla smooth stone slab
        TextureMapping textureMappingBase = TextureMapping.cube(base);
        TextureMapping textureMappingSlab = TextureMapping.column(texture(slab, "_side"), textureMappingBase.get(TextureSlot.TOP));
        MultiVariant multiVariantBottom = plainVariant(ModelTemplates.SLAB_BOTTOM.create(slab, textureMappingSlab, this.modelOutput));
        MultiVariant multiVariantTop = plainVariant(ModelTemplates.SLAB_TOP.create(slab, textureMappingSlab, this.modelOutput));
        MultiVariant multiVariantDouble = plainVariant(ModelTemplates.CUBE_COLUMN.createWithOverride(slab, "_double", textureMappingSlab, this.modelOutput));
        this.blockStateOutput.accept(createSlab(slab, multiVariantBottom, multiVariantTop, multiVariantDouble));
    }

    @SuppressWarnings("deprecation")
    public static final ModelTemplate HORIZONTAL_GLASS_PANE = new ModelTemplate(
            Optional.of(ModelLocationUtils.decorateBlockModelLocation("masons_dream:horizontal_glass_pane_template")),
            Optional.of(""),
            TextureSlot.EDGE,
            TextureSlot.PANE
    );

    public void createHorizontalGlassPane(MDHorizontalPaneBlock pane, Block base) { // Creates the Model of Horizontal Glass Panes

        this.blockStateOutput.accept(
                createSimpleBlock(
                        pane,
                        plainVariant(
                                HORIZONTAL_GLASS_PANE.create(
                                        pane,
                                        new TextureMapping().forceAllTranslucent()
                                                .put(TextureSlot.PANE, texture(base))
                                                .put(TextureSlot.EDGE, texture(base, "_pane_top")),
                                        modelOutput
                                )
                        )
                )
        );
    }


    @Override
    public @NonNull BlockFamilyProvider familyWithExistingFullBlock(@NonNull Block fullBlock) {
        // Provides the TextureMappings for BlockFamilies, derived from the full block
        TextureMapping mapping;
        if (fullBlock == Blocks.BASALT || fullBlock == Blocks.POLISHED_BASALT || fullBlock == Blocks.BONE_BLOCK) {
            mapping = TexturedModel.COLUMN_WITH_WALL.get(fullBlock).getMapping();
            mapping.put(TextureSlot.SIDE, texture(fullBlock, "_side"));
        } else if (fullBlock == Blocks.SMOOTH_STONE) {
            mapping = TexturedModel.COLUMN.get(Blocks.SMOOTH_STONE_SLAB).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.SMOOTH_STONE_SLAB, "_side"));
            mapping.put(TextureSlot.TOP, texture(Blocks.SMOOTH_STONE, ""));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.SMOOTH_STONE, ""));
        } else if (fullBlock == MDBlocks.MOSSY_SMOOTH_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(MDBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(MDBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, texture(MDBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, texture(MDBlocks.MOSSY_SMOOTH_STONE.block().get(), ""));
        } else if (fullBlock == MDBlocks.SMOOTH_END_STONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(MDBlocks.SMOOTH_END_STONE_SLAB.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(MDBlocks.SMOOTH_END_STONE_SLAB.block().get(), "_side"));
            mapping.put(TextureSlot.TOP, texture(MDBlocks.SMOOTH_END_STONE.block().get(), ""));
            mapping.put(TextureSlot.BOTTOM, texture(MDBlocks.SMOOTH_END_STONE.block().get(), ""));
        } else if (fullBlock == Blocks.SNOW_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.SNOW).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.TOP, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.SNOW, ""));
        } else if (fullBlock == Blocks.CUT_SANDSTONE) {
            mapping = TexturedModel.COLUMN.get(Blocks.CUT_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.CUT_SANDSTONE, ""));
            mapping.put(TextureSlot.TOP, texture(Blocks.SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.SANDSTONE, "_top"));
        } else if (fullBlock == Blocks.CUT_RED_SANDSTONE) {
            mapping = TexturedModel.COLUMN.get(Blocks.CUT_RED_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.CUT_RED_SANDSTONE, ""));
            mapping.put(TextureSlot.TOP, texture(Blocks.RED_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.RED_SANDSTONE, "_top"));
        } else if (fullBlock == MDBlocks.SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE_TOP_BOTTOM.get(MDBlocks.SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(MDBlocks.SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_bottom"));
        } else if (fullBlock == MDBlocks.CUT_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.COLUMN.get(MDBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(MDBlocks.CUT_SOUL_SANDSTONE.block().get(), ""));
            mapping.put(TextureSlot.TOP, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == MDBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping = TexturedModel.CUBE.get(MDBlocks.CUT_SOUL_SANDSTONE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TOP, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == Blocks.REDSTONE_LAMP) {
            mapping = TexturedModel.CUBE.get(Blocks.REDSTONE_LAMP).getMapping();
            mapping.put(TextureSlot.SIDE, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.TOP, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.BOTTOM, texture(Blocks.REDSTONE_LAMP, "_on"));
        } else if (fullBlock == MDBlocks.MOSSY_DEEPSLATE.block().get()) {
            mapping = TexturedModel.COLUMN_WITH_WALL.get(MDBlocks.MOSSY_DEEPSLATE.block().get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(fullBlock));
            mapping.put(TextureSlot.TOP, texture(fullBlock, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(fullBlock, "_top"));
        } else if (fullBlock == Blocks.MAGMA_BLOCK) {
            mapping = TexturedModel.CUBE.get(Blocks.MAGMA_BLOCK).getMapping();
            mapping.put(TextureSlot.SIDE, magma());
            mapping.put(TextureSlot.TOP, magma());
            mapping.put(TextureSlot.BOTTOM, magma());

            //BOP Compat

        } else if (fullBlock == BOPBlocks.CUT_WHITE_SANDSTONE) {
            mapping = TexturedModel.CUBE.get(BOPBlocks.CUT_WHITE_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(BOPBlocks.CUT_WHITE_SANDSTONE));
            mapping.put(TextureSlot.TOP, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.CUT_ORANGE_SANDSTONE) {
            mapping = TexturedModel.CUBE.get(BOPBlocks.CUT_ORANGE_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(BOPBlocks.CUT_ORANGE_SANDSTONE));
            mapping.put(TextureSlot.TOP, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.CUT_BLACK_SANDSTONE) {
            mapping = TexturedModel.CUBE.get(BOPBlocks.CUT_BLACK_SANDSTONE).getMapping();
            mapping.put(TextureSlot.SIDE, texture(BOPBlocks.CUT_BLACK_SANDSTONE));
            mapping.put(TextureSlot.TOP, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));

            //NS Compat

        } else if (fullBlock == NSBlocks.CUT_PINK_SANDSTONE.get()) {
            mapping = TexturedModel.CUBE.get(NSBlocks.CUT_PINK_SANDSTONE.get()).getMapping();
            mapping.put(TextureSlot.SIDE, texture(NSBlocks.CUT_PINK_SANDSTONE.get()));
            mapping.put(TextureSlot.TOP, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));
            mapping.put(TextureSlot.BOTTOM, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));

        } else {
            TexturedModel texturedModel = BlockModelGenerators.TEXTURED_MODELS.getOrDefault(fullBlock, TexturedModel.CUBE.get(fullBlock));
            mapping = texturedModel.getMapping()
                    .put(TextureSlot.SIDE, texture(fullBlock))
                    .put(TextureSlot.TOP, texture(fullBlock))
                    .put(TextureSlot.BOTTOM, texture(fullBlock));
        }
        if (fullBlock == Blocks.BASALT || fullBlock == Blocks.POLISHED_BASALT || fullBlock == Blocks.QUARTZ_BLOCK || fullBlock == Blocks.BONE_BLOCK) {
            mapping.put(TextureSlot.WALL, texture(fullBlock, "_side"));
            mapping.put(TextureSlot.TEXTURE, texture(fullBlock, "_side"));
        } else if (fullBlock == Blocks.SMOOTH_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(Blocks.SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.SANDSTONE, "_top"));
        } else if (fullBlock == Blocks.SMOOTH_RED_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(Blocks.RED_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.RED_SANDSTONE, "_top"));
        } else if (fullBlock == MDBlocks.SMOOTH_SOUL_SANDSTONE.block().get()) {
            mapping.put(TextureSlot.WALL, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"));
        } else if (fullBlock == Blocks.SMOOTH_QUARTZ) {
            mapping.put(TextureSlot.WALL, texture(Blocks.QUARTZ_BLOCK, "_bottom"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.QUARTZ_BLOCK, "_bottom"));
        } else if (fullBlock == Blocks.SNOW_BLOCK) {
            mapping.put(TextureSlot.WALL, texture(Blocks.SNOW, ""));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.SNOW, ""));
        } else if (fullBlock == Blocks.REDSTONE_LAMP) {
            mapping.put(TextureSlot.WALL, texture(Blocks.REDSTONE_LAMP, "_on"));
            mapping.put(TextureSlot.TEXTURE, texture(Blocks.REDSTONE_LAMP, "_on"));
        } else if (fullBlock == Blocks.MAGMA_BLOCK){
            mapping.put(TextureSlot.WALL, magma());
            mapping.put(TextureSlot.TEXTURE, magma());

            //BOP Compat

        } else if (fullBlock == BOPBlocks.SMOOTH_WHITE_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(BOPBlocks.WHITE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.SMOOTH_ORANGE_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(BOPBlocks.ORANGE_SANDSTONE, "_top"));
        } else if (fullBlock == BOPBlocks.SMOOTH_BLACK_SANDSTONE) {
            mapping.put(TextureSlot.WALL, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(BOPBlocks.BLACK_SANDSTONE, "_top"));

            //NS Compat

        } else if (fullBlock == NSBlocks.SMOOTH_PINK_SANDSTONE.get()) {
            mapping.put(TextureSlot.WALL, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));
            mapping.put(TextureSlot.TEXTURE, texture(NSBlocks.PINK_SANDSTONE.get(), "_top"));

        } else {
            mapping.put(TextureSlot.WALL, texture(fullBlock, ""));
            mapping.put(TextureSlot.TEXTURE, texture(fullBlock, ""));
        }

        var provider = new BlockFamilyProvider(mapping);

        try {
            Field field = BlockFamilyProvider.class.getDeclaredField("fullBlock");
            field.setAccessible(true);
            field.set(provider, plainModel(ModelLocationUtils.getModelLocation(fullBlock)));
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return provider;
    }

    @SuppressWarnings("DataFlowIssue")
    @Override
    public void run() {
        // Creating Models of single blocks:

        this.folderedCubeModel(MDBlocks.STONE_TILES.block().get());

        this.folderedCubeModel(MDBlocks.MOSSY_STONE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_SMOOTH_STONE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_STONE_TILES.block().get());

        this.folderedPillarModel(MDBlocks.MOSSY_DEEPSLATE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_COBBLED_DEEPSLATE.block().get());

        this.folderedCubeModel(MDBlocks.BLACKSTONE_TILES.block().get());

        this.folderedCubeModel(MDBlocks.POLISHED_GILDED_BLACKSTONE.block().get());

        this.folderedCubeModel(MDBlocks.COBBLED_TUFF.block().get());
        this.folderedCubeModel(MDBlocks.TUFF_TILES.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_TUFF.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_COBBLED_TUFF.block().get());

        this.folderedCubeModel(MDBlocks.COBBLED_GRANITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_GRANITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_COBBLED_GRANITE.block().get());

        this.folderedCubeModel(MDBlocks.COBBLED_DIORITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_DIORITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_COBBLED_DIORITE.block().get());

        this.folderedCubeModel(MDBlocks.COBBLED_ANDESITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_ANDESITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_COBBLED_ANDESITE.block().get());

        this.folderedCubeModel(MDBlocks.COBBLED_DRIPSTONE.block().get());
        this.folderedCubeModel(MDBlocks.POLISHED_DRIPSTONE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_COBBLED_DRIPSTONE.block().get());

        this.folderedCubeModel(MDBlocks.COBBLED_CALCITE.block().get());
        this.folderedCubeModel(MDBlocks.POLISHED_CALCITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_CALCITE.block().get());
        this.folderedCubeModel(MDBlocks.MOSSY_COBBLED_CALCITE.block().get());

        this.folderedCubeModel(MDBlocks.SMOOTH_END_STONE.block().get());
        this.folderedCubeModel(MDBlocks.END_STONE_TILES.block().get());

        this.folderedCubeModel(MDBlocks.POLISHED_NETHERRACK.block().get());

        this.folderedCubeModel(MDBlocks.FIRED_MUD_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.MUD_TILES.block().get());

        this.createTrivialBlock(MDBlocks.SOUL_SANDSTONE.block().get(), TexturedModel.CUBE_TOP_BOTTOM.updateTexture(
                (mapping) -> mapping.put(TextureSlot.SIDE, texture(MDBlocks.SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_bottom"))
        ));
        this.createTrivialBlock(MDBlocks.CUT_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(MDBlocks.CUT_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(MDBlocks.CHISELED_SOUL_SANDSTONE.block().get(), TexturedModel.COLUMN.updateTexture(
                (mapping) -> mapping.put(TextureSlot.END, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(MDBlocks.CHISELED_SOUL_SANDSTONE.block().get()))
                        .put(TextureSlot.TOP, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));
        this.createTrivialBlock(MDBlocks.SMOOTH_SOUL_SANDSTONE.block().get(), TexturedModel.CUBE.updateTexture(
                (mapping) -> mapping.put(TextureSlot.ALL, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.SIDE, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.TOP, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
                        .put(TextureSlot.BOTTOM, texture(MDBlocks.SOUL_SANDSTONE.block().get(), "_top"))
        ));

        this.folderedCubeModel(MDBlocks.POLISHED_PRISMARINE.block().get());
        this.folderedCubeModel(MDBlocks.PRISMARINE_TILES.block().get());

        this.folderedCubeModel(MDBlocks.POLISHED_GLOWSTONE.block().get());

        this.folderedCubeModel(MDBlocks.POLISHED_OBSIDIAN.block().get());
        this.folderedCubeModel(MDBlocks.POLISHED_CRYING_OBSIDIAN.block().get());

        this.folderedCubeModel(MDBlocks.PRIDE_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.QUARTZ_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.LAPIS_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.POLISHED_COAL_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.COAL_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.POLISHED_REDSTONE_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.REDSTONE_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.BONE_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.CUT_PACKED_ICE.block().get());
        this.folderedCubeModel(MDBlocks.CUT_BLUE_ICE.block().get());
        this.folderedCubeModel(MDBlocks.PACKED_SNOW.block().get());
        this.folderedCubeModel(MDBlocks.CUT_PACKED_SNOW.block().get());

        this.folderedCubeModel(MDBlocks.MALACHITE_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.MALACHITE_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.POLISHED_AMETHYST_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.AMETHYST_ADORNED_BRICKS.block().get());

        this.folderedCubeModel(MDBlocks.CITRINE_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.BUDDING_CITRINE.block().get());
        this.folderedCubeModel(MDBlocks.POLISHED_CITRINE_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.CITRINE_ADORNED_BRICKS.block().get());

        createGemCluster(MDBlocks.SMALL_CITRINE_BUD.block().get());
        createGemCluster(MDBlocks.MEDIUM_CITRINE_BUD.block().get());
        createGemCluster(MDBlocks.LARGE_CITRINE_BUD.block().get());
        createGemCluster(MDBlocks.CITRINE_CLUSTER.block().get());

        this.folderedCubeModel(MDBlocks.RAW_EMERALD.block().get());
        this.folderedCubeModel(MDBlocks.BUDDING_EMERALD.block().get());
        this.folderedCubeModel(MDBlocks.POLISHED_EMERALD.block().get());
        this.folderedCubeModel(MDBlocks.EMERALD_ADORNED_BRICKS.block().get());

        createGemCluster(MDBlocks.SMALL_EMERALD_BUD.block().get());
        createGemCluster(MDBlocks.MEDIUM_EMERALD_BUD.block().get());
        createGemCluster(MDBlocks.LARGE_EMERALD_BUD.block().get());
        createGemCluster(MDBlocks.EMERALD_CLUSTER.block().get());

        this.folderedCubeModel(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.BUDDING_PRISMARINE_CRYSTAL.block().get());
        this.folderedCubeModel(MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.block().get());
        this.folderedCubeModel(MDBlocks.PRISMARINE_ADORNED_BRICKS.block().get());

        createGemCluster(MDBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.block().get());
        createGemCluster(MDBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.block().get());
        createGemCluster(MDBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.block().get());
        createGemCluster(MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.block().get());

        this.folderedCubeModel(MDBlocks.HARDENED_RESIN_BLOCK.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_COAL_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_COAL_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_COAL_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_COAL_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_COAL_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_COAL_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_COAL_ORE.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_IRON_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_IRON_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_IRON_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_IRON_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_IRON_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_IRON_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_IRON_ORE.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_COPPER_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_COPPER_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_COPPER_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_COPPER_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_COPPER_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_COPPER_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_COPPER_ORE.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_GOLD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_GOLD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_GOLD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_GOLD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_GOLD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_GOLD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_GOLD_ORE.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_REDSTONE_ORE.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_EMERALD_ORE.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_LAPIS_ORE.block().get());

        this.folderedCubeModel(MDBlocks.TUFF_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_DIAMOND_ORE.block().get());

        this.folderedCubeModel(MDBlocks.MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DEEPSLATE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.TUFF_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.GRANITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DIORITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.ANDESITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.DRIPSTONE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.CALCITE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDBlocks.BASALT_MALACHITE_ORE.block().get());

        this.createHorizontalGlassPane(MDBlocks.HORIZONTAL_GLASS_PANE.block().get(), Blocks.GLASS);
        this.createHorizontalGlassPane(MDBlocks.WHITE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.WHITE_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIGHT_GRAY_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.GRAY_HORIZONTAL_GLASS_PANE.block().get(), Blocks.GRAY_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.BLACK_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BLACK_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.BROWN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BROWN_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.RED_HORIZONTAL_GLASS_PANE.block().get(), Blocks.RED_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.ORANGE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.ORANGE_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.YELLOW_HORIZONTAL_GLASS_PANE.block().get(), Blocks.YELLOW_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.LIME_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIME_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.GREEN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.GREEN_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.CYAN_HORIZONTAL_GLASS_PANE.block().get(), Blocks.CYAN_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.LIGHT_BLUE_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.BLUE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.BLUE_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.PURPLE_HORIZONTAL_GLASS_PANE.block().get(), Blocks.PURPLE_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.block().get(), Blocks.MAGENTA_STAINED_GLASS);
        this.createHorizontalGlassPane(MDBlocks.PINK_HORIZONTAL_GLASS_PANE.block().get(), Blocks.PINK_STAINED_GLASS);

        this.folderedCubeModel(MDBlocks.WHITE_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.LIGHT_GRAY_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.GRAY_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.BLACK_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.BROWN_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.RED_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.ORANGE_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.YELLOW_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.LIME_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.GREEN_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.CYAN_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.LIGHT_BLUE_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.BLUE_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.PURPLE_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.MAGENTA_LAMP.block().get());
        this.folderedCubeModel(MDBlocks.PINK_LAMP.block().get());

        this.createRod(MDBlocks.WHITE_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.LIGHT_GRAY_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.GRAY_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.BLACK_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.BROWN_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.RED_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.ORANGE_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.YELLOW_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.LIME_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.GREEN_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.CYAN_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.LIGHT_BLUE_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.BLUE_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.PURPLE_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.MAGENTA_GLOWING_ROD.block().get());
        this.createRod(MDBlocks.PINK_GLOWING_ROD.block().get());

        //Compat
        //BOP

        this.folderedCubeModel(MDCompatBOPBlocks.SMOOTH_BRIMSTONE.block().get());
        this.folderedCubeModel(MDCompatBOPBlocks.BRIMSTONE_TILES.block().get());

        this.folderedCubeModel(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.block().get());
        this.folderedCubeModel(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.block().get());

        //RU

        this.folderedCubeModel(MDCompatRUBlocks.COBBLED_CHALK.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.MOSSY_CHALK.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.MOSSY_COBBLED_CHALK.block().get());
        this.folderedPillarModel(MDCompatRUBlocks.MOSSY_CHALK_PILLAR.block().get());

        this.folderedCubeModel(MDCompatRUBlocks.COBBLED_ARGILLITE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.MOSSY_ARGILLITE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.block().get());

        this.folderedCubeModel(MDCompatRUBlocks.CHALK_COAL_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_IRON_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_COPPER_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_GOLD_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.CHALK_MALACHITE_ORE.block().get());

        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_COAL_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_IRON_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_COPPER_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_GOLD_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDCompatRUBlocks.ARGILLITE_MALACHITE_ORE.block().get());

        //DropsBackport

        this.folderedCubeModel(MDCompatDBBlocks.SULFUR_TILES.block().get());
        this.folderedCubeModel(MDCompatDBBlocks.CINNABAR_TILES.block().get());

        //Natures Spirit

        this.folderedCubeModel(MDCompatNSBlocks.MOSSY_TRAVERTINE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.block().get());

        this.folderedCubeModel(MDCompatNSBlocks.COBBLED_CHERT.block().get());

        this.folderedPillarModel(MDCompatNSBlocks.MOSSY_CHERT.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.MOSSY_COBBLED_CHERT.block().get());

        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_COAL_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_IRON_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_COPPER_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_GOLD_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_EMERALD_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_LAPIS_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.block().get());
        this.folderedCubeModel(MDCompatNSBlocks.CHERT_MALACHITE_ORE.block().get());

        // Creates Models for each Block in every BlockFamily
        MDBlockFamilies.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(
                        family -> {
                            var provider = familyWithExistingFullBlock(family.getBaseBlock());
                            family.getVariants().forEach(
                                    (variant, block) -> {
                                        if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            folderedCubeModel(block);
                                        }
                                        if (block == MDBlocks.CHISELED_SOUL_SANDSTONE.block().get())
                                            provider.skipGeneratingModelsFor.add(block);
                                        else if (block == MDBlocks.MOSSY_SMOOTH_STONE_SLAB.block().get()
                                                || block == MDBlocks.CUT_PACKED_SNOW_SLAB.block().get()
                                                || block == MDBlocks.SMOOTH_END_STONE_SLAB.block().get()) {
                                            provider.skipGeneratingModelsFor.add(block);
                                            createSmoothSlab(family.getBaseBlock(), block);
                                        }
                                    }
                            );
                            provider.generateFor(family);
                        }
                );
        if (MDConfigAccess.dbpCompat()) {
            MDCompatDBBlockFamilies.getAllFamilies()
                    .filter(BlockFamily::shouldGenerateModel)
                    .forEach(family -> {
                                var provider = familyWithExistingFullBlock(family.getBaseBlock());
                                family.getVariants().forEach(
                                        (variant, block) -> {
                                            if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                                provider.skipGeneratingModelsFor.add(block);
                                                folderedCubeModel(block);
                                            }
                                        }
                                );
                                provider.generateFor(family);
                            }
                    );
        }
        if (!MDConfigAccess.dbpCompat() || CommonClass.datagenRun()){
            MDReplacedBlockFamilies.getAllFamilies()
                    .filter(BlockFamily::shouldGenerateModel)
                    .forEach(family -> {
                                var provider = familyWithExistingFullBlock(family.getBaseBlock());
                                family.getVariants().forEach(
                                        (variant, block) -> {
                                            if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                                provider.skipGeneratingModelsFor.add(block);
                                                folderedCubeModel(block);
                                            }
                                        }
                                );
                                provider.generateFor(family);
                            }
                    );
        }
        if (MDConfigAccess.bopCompat()) {
            MDCompatBOPBlockFamilies.getAllFamilies()
                    .filter(BlockFamily::shouldGenerateModel)
                    .forEach(family -> {
                                var provider = familyWithExistingFullBlock(family.getBaseBlock());
                                family.getVariants().forEach(
                                        (variant, block) -> {
                                            if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                                provider.skipGeneratingModelsFor.add(block);
                                                folderedCubeModel(block);
                                            }
                                        }
                                );
                                provider.generateFor(family);
                            }
                    );
        }
        if (MDConfigAccess.naturesSpiritCompat()) {
            MDCompatNSBlockFamilies.getAllFamilies()
                    .filter(BlockFamily::shouldGenerateModel)
                    .forEach(family -> {
                                var provider = familyWithExistingFullBlock(family.getBaseBlock());
                                family.getVariants().forEach(
                                        (variant, block) -> {
                                            if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                                provider.skipGeneratingModelsFor.add(block);
                                                folderedCubeModel(block);
                                            }
                                        }
                                );
                                provider.generateFor(family);
                            }
                    );
        }
        if (MDConfigAccess.ruCompat()) {
            MDCompatRUBlockFamilies.getAllFamilies()
                    .filter(BlockFamily::shouldGenerateModel)
                    .forEach(family -> {
                                var provider = familyWithExistingFullBlock(family.getBaseBlock());
                                family.getVariants().forEach(
                                        (variant, block) -> {
                                            if (OWN_TEXTURE_VARIANTS.contains(variant) && !folder(block).isBlank()) {
                                                provider.skipGeneratingModelsFor.add(block);
                                                folderedCubeModel(block);
                                            }
                                        }
                                );
                                provider.generateFor(family);
                            }
                    );
        }
    }
}

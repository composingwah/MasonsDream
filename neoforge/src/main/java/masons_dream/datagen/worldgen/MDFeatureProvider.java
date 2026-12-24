package masons_dream.datagen.worldgen;

import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraft.world.level.material.Fluids;
import masons_dream.registry.MDBiomeTags;
import masons_dream.registry.MDBlockTags;
import masons_dream.registry.MDBlocks;
import masons_dream.worldgen.*;

import java.util.List;

public final class MDFeatureProvider {
    private MDFeatureProvider() {
    }

    public static void bootstrapFeatures(BootstrapContext<Feature> context) {
        List<BlockReplacement> malachiteList = List.of(
                BlockReplacement.replace(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES),
                        MDBlocks.MALACHITE_ORE.block().get().defaultBlockState()),
                BlockReplacement.replace(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES),
                        MDBlocks.DEEPSLATE_MALACHITE_ORE.block().get().defaultBlockState()));

        context.register(MDWorldGenFeatures.MALACHITE_ORE, new OreFeature(malachiteList, 11));
        context.register(MDWorldGenFeatures.MALACHITE_ORE_DRIPSTONE_CAVE, new ScatteredOreFeature(malachiteList, 25, 0.3F));

        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

        context.register(MDWorldGenFeatures.CALCITE_MALACHITE_VEINS, new MDSmallNoiseVeinFeature(
                MDBlocks.CALCITE_MALACHITE_ORE.defaultBlockState(),
                MDBlocks.CALCITE_GOLD_ORE.defaultBlockState(),
                Blocks.CALCITE.defaultBlockState(),
                blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                biomes.getOrThrow(MDBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                14, 25, -10, 320, 4F, 15F,
                0.0F, 0.2F, 0.2F, 0.3F
        ));
        context.register(MDWorldGenFeatures.CALCITE_COAL_VEINS, new MDSmallNoiseVeinFeature(
                Blocks.CALCITE.defaultBlockState(),
                MDBlocks.CALCITE_COAL_ORE.defaultBlockState(),
                Blocks.CALCITE.defaultBlockState(),
                blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                biomes.getOrThrow(MDBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                16, 15, 20, 320, 16F, 2F,
                0.0F, 0.9F, 0.25F, 0.4F
        ));
        context.register(MDWorldGenFeatures.DRIPSTONE_VEINS, new MDSmallNoiseVeinFeature(
                MDBlocks.DRIPSTONE_COPPER_ORE.defaultBlockState(),
                MDBlocks.DRIPSTONE_IRON_ORE.defaultBlockState(),
                Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                blocks.getOrThrow(BlockTags.STONE_ORE_REPLACEABLES),
                biomes.getOrThrow(MDBiomeTags.GENERATES_DRIPSTONE_VEINS),
                13, 12, -5, 320, 6F, 3F,
                0.1F, 0.5F, 0.3F, 0.9F
        ));
        context.register(MDWorldGenFeatures.STONE_VARIANTS, new MDCustomStoneGenerationFeature(
                blocks.getOrThrow(MDBlockTags.STONE_VARIANTS_REPLACEABLE),
                List.of(
                        new MDCustomStoneGenerationFeature.StoneTarget(
                                Blocks.DRIPSTONE_BLOCK.defaultBlockState(),
                                60, 16, 160,
                                0.10F, 0.10F, 4, 10, 1.3F
                        ),
                        new MDCustomStoneGenerationFeature.StoneTarget(
                                Blocks.CALCITE.defaultBlockState(),
                                70, 0, 320,
                                0.08F, 0.60F, 10, 15, 3
                        ),
                        new MDCustomStoneGenerationFeature.StoneTarget(
                                Blocks.ANDESITE.defaultBlockState(),
                                30, -15, 320,
                                0.40F, 0.30F, 7, 14, 3
                        ),
                        new MDCustomStoneGenerationFeature.StoneTarget(
                                Blocks.TUFF.defaultBlockState(),
                                40, -64, 64,
                                0.50F, 0.32F, 6, 16, 1.6F
                        ),
                        new MDCustomStoneGenerationFeature.StoneTarget(
                                Blocks.SMOOTH_BASALT.defaultBlockState(),
                                50, -20, 100,
                                0.12F, 0.15F, 10, 14, 1.5F
                        ),
                        new MDCustomStoneGenerationFeature.StoneTarget(
                                Blocks.GRANITE.defaultBlockState(),
                                10, -15, 320,
                                0.3F, 0.40F, 7, 15, 14
                        ),
                        new MDCustomStoneGenerationFeature.StoneTarget(
                                Blocks.DIORITE.defaultBlockState(),
                                20, -15, 320,
                                0.3F, 0.40F, 6, 8, 10
                        )
                )
        ));
        context.register(MDWorldGenFeatures.CAVE_DIRT, new MDCaveFloorGenerationFeature(
                Blocks.DIRT.defaultBlockState(),
                blocks.getOrThrow(MDBlockTags.STONES_OVERWORLD),
                UniformInt.of(3, 12),
                16,
                320,
                0.05F
        ));
        context.register(MDWorldGenFeatures.CAVE_GRAVEL, new MDCaveFloorGenerationFeature(
                Blocks.GRAVEL.defaultBlockState(),
                blocks.getOrThrow(MDBlockTags.STONES_OVERWORLD),
                UniformInt.of(2, 14),
                -63,
                320,
                0.4F
        ));
        context.register(MDWorldGenFeatures.CAVE_MUD, new MDCaveFloorGenerationFeature(
                Blocks.MUD.defaultBlockState(),
                blocks.getOrThrow(MDBlockTags.STONES_OVERWORLD),
                UniformInt.of(3, 12),
                0,
                320,
                0.1F
        ));
        context.register(MDWorldGenFeatures.CAVE_COARSE_DIRT, new MDCaveFloorGenerationFeature(
                Blocks.COARSE_DIRT.defaultBlockState(),
                blocks.getOrThrow(MDBlockTags.STONES_OVERWORLD),
                UniformInt.of(2, 10),
                16,
                320,
                0.15F
        ));
        context.register(MDWorldGenFeatures.MOSSY_STONES, new MDMossyStoneGenerationFeature(5, 0.7F));
        context.register(MDWorldGenFeatures.STONY_CLIFFS, new MDBetterCliffFacesFeature(
                Blocks.STONE.defaultBlockState(),
                Blocks.STONE.defaultBlockState(),
                blocks.getOrThrow(MDBlockTags.STONY_CLIFFS_REPLACEABLE),
                biomes.getOrThrow(MDBiomeTags.STONY_CLIFFS_WHITELIST),
                biomes.getOrThrow(MDBiomeTags.STONY_CLIFFS_BLACKLIST)
        ));
        context.register(MDWorldGenFeatures.PACKED_SNOW, MDPackedSnowGenerationFeature.INSTANCE);
        context.register(MDWorldGenFeatures.CITRINE_GEODE, new GeodeFeature(
                new GeodeBlockSettings(
                        BlockStateProvider.holderOf(Blocks.CAVE_AIR),
                        BlockStateProvider.holderOf(MDBlocks.CITRINE_BLOCK.defaultBlockState()),
                        BlockStateProvider.holderOf(MDBlocks.BUDDING_CITRINE.defaultBlockState()),
                        BlockStateProvider.holderOf(Blocks.SMOOTH_QUARTZ.defaultBlockState()),
                        BlockStateProvider.holderOf(Blocks.SMOOTH_BASALT.defaultBlockState()),
                        List.of(
                                MDBlocks.SMALL_CITRINE_BUD.defaultBlockState(),
                                MDBlocks.MEDIUM_CITRINE_BUD.defaultBlockState(),
                                MDBlocks.LARGE_CITRINE_BUD.defaultBlockState(),
                                MDBlocks.CITRINE_CLUSTER.defaultBlockState()
                        ),
                        blocks.getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE),
                        blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)
                ),
                new GeodeLayerSettings(
                        1.5,
                        2.0,
                        3.0,
                        4.0
                ),
                new GeodeCrackSettings(
                        0.8,
                        3.0,
                        2
                ),
                0.038,
                0.09,
                false,
                UniformInt.of(4, 6),
                UniformInt.of(3, 4),
                UniformInt.of(1, 2),
                -16,
                16,
                0.06,
                1
        ));
        context.register(MDWorldGenFeatures.EMERALD_GEODE, new GeodeFeature(
                new GeodeBlockSettings(
                        BlockStateProvider.holderOf(Blocks.CAVE_AIR),
                        Holder.direct(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                .add(Blocks.CALCITE.defaultBlockState(), 10)
                                .add(MDBlocks.CALCITE_EMERALD_ORE.defaultBlockState(), 3)
                                .build()
                        )),
                        Holder.direct(RuleBasedStateProvider
                                .builder(
                                        BlockStateProvider.of(Blocks.CALCITE)
                                )
                                .ifTrueThenProvide(
                                        BlockPredicate.not(
                                                BlockPredicate.anyOf(
                                                        BlockPredicate.matchesFluids(Direction.UP, Fluids.LAVA),
                                                        BlockPredicate.matchesFluids(Direction.DOWN, Fluids.LAVA),
                                                        BlockPredicate.matchesFluids(Direction.NORTH, Fluids.LAVA),
                                                        BlockPredicate.matchesFluids(Direction.EAST, Fluids.LAVA),
                                                        BlockPredicate.matchesFluids(Direction.SOUTH, Fluids.LAVA),
                                                        BlockPredicate.matchesFluids(Direction.WEST, Fluids.LAVA)
                                                )
                                        ),
                                        new WeightedStateProvider(WeightedList.<BlockState>builder()
                                                .add(MDBlocks.RAW_EMERALD.defaultBlockState(), 20)
                                                .add(MDBlocks.CALCITE_EMERALD_ORE.defaultBlockState(), 10)
                                                .add(MDBlocks.BUDDING_EMERALD.defaultBlockState(), 3)
                                                .build()
                                        )
                                )
                                .build()),
                        Holder.direct(RuleBasedStateProvider.ifTrueThenProvide(
                                BlockPredicate.solid(),
                                new WeightedStateProvider(WeightedList.<BlockState>builder()
                                        .add(Blocks.CALCITE.defaultBlockState(), 30)
                                        .add(MDBlocks.CALCITE_EMERALD_ORE.defaultBlockState(), 1)
                                        .build()
                                )
                        )),
                        Holder.direct(RuleBasedStateProvider.ifTrueThenProvide(
                                BlockPredicate.solid(),
                                BlockStateProvider.of(Blocks.SMOOTH_BASALT.defaultBlockState())
                        )),
                        List.of(
                                MDBlocks.SMALL_EMERALD_BUD.defaultBlockState(),
                                MDBlocks.MEDIUM_EMERALD_BUD.defaultBlockState(),
                                MDBlocks.LARGE_EMERALD_BUD.defaultBlockState(),
                                MDBlocks.EMERALD_CLUSTER.defaultBlockState()
                        ),
                        blocks.getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE),
                        blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)
                ),
                new GeodeLayerSettings(
                        1.5,
                        2.0,
                        2.5,
                        3.2
                ),
                new GeodeCrackSettings(
                        0.5,
                        2.5,
                        2
                ),
                0.06,
                0.1,
                true,
                UniformInt.of(4, 6),
                UniformInt.of(3, 4),
                UniformInt.of(1, 2),
                -16,
                16,
                0.03,
                1
        ));
        context.register(MDWorldGenFeatures.PRISMARINE_GEODE, new GeodeFeature(
                new GeodeBlockSettings(
                        BlockStateProvider.holderOf(Blocks.CAVE_AIR),
                        BlockStateProvider.holderOf(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.defaultBlockState()),
                        BlockStateProvider.holderOf(MDBlocks.BUDDING_PRISMARINE_CRYSTAL.defaultBlockState()),
                        BlockStateProvider.holderOf(Blocks.CALCITE.defaultBlockState()),
                        BlockStateProvider.holderOf(Blocks.SMOOTH_BASALT.defaultBlockState()),
                        List.of(
                                MDBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                MDBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                MDBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.defaultBlockState()
                        ),
                        blocks.getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE),
                        blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)
                ),
                new GeodeLayerSettings(
                        1.4,
                        2.0,
                        2.8,
                        3.9
                ),
                new GeodeCrackSettings(
                        0.2,
                        3.0,
                        2
                ),
                0.9,
                0.04,
                true,
                UniformInt.of(3, 6),
                UniformInt.of(3, 4),
                UniformInt.of(1, 2),
                -16,
                16,
                0.04,
                1
        ));
        context.register(MDWorldGenFeatures.EXPOSED_PRISMARINE_GEODE, new GeodeFeature(
                new GeodeBlockSettings(
                        BlockStateProvider.holderOf(Blocks.WATER),
                        Holder.direct(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                .add(Blocks.PRISMARINE.defaultBlockState())
                                .add(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.defaultBlockState())
                                .build()
                        )),
                        BlockStateProvider.holderOf(MDBlocks.BUDDING_PRISMARINE_CRYSTAL.defaultBlockState()),
                        BlockStateProvider.holderOf(Blocks.CALCITE),
                        BlockStateProvider.holderOf(Blocks.SMOOTH_BASALT),
                        List.of(
                                MDBlocks.SMALL_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                MDBlocks.MEDIUM_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                MDBlocks.LARGE_PRISMARINE_CRYSTAL_BUD.defaultBlockState(),
                                MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.defaultBlockState()
                        ),
                        blocks.getOrThrow(MDBlockTags.EXPOSED_PRISMARINE_GEODE_CANNOT_REPLACE),
                        blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)
                ),
                new GeodeLayerSettings(
                        1.8,
                        2.3,
                        3.1,
                        3.9
                ),
                new GeodeCrackSettings(
                        0.0,
                        3.0,
                        2
                ),
                0.9,
                0.08,
                true,
                UniformInt.of(4, 6),
                UniformInt.of(3, 4),
                UniformInt.of(1, 2),
                -16,
                16,
                0.03,
                1
        ));
    }

    public static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> configuredFeatures = context.lookup(Registries.FEATURE);

        context.register(MDWorldGenFeatures.MALACHITE_ORE_PLACED_OVERWORLD,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.MALACHITE_ORE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(15)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.triangle(VerticalAnchor.absolute(-25), VerticalAnchor.absolute(25)),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.MALACHITE_ORE_DRIPSTONE_CAVE),
                        List.of(
                                CountPlacement.of(ConstantInt.of(20)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )
                )
        );

        context.register(MDWorldGenFeatures.CALCITE_MALACHITE_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.CALCITE_MALACHITE_VEINS),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 3)),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.absolute(-10), VerticalAnchor.top()),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.CALCITE_COAL_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.CALCITE_COAL_VEINS),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 3)),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                OffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                OffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                OffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                BlockPredicateFilter.forPredicate(BlockPredicate.insideWorld(new Vec3i(0, 0, 0))),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.DRIPSTONE_VEINS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.DRIPSTONE_VEINS),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 4)),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                OffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                BlockPredicateFilter.forPredicate(BlockPredicate.insideWorld(new Vec3i(0, 0, 0))),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.STONE_VARIANTS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.STONE_VARIANTS),
                        List.of(
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.CAVE_DIRT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.CAVE_DIRT),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 4)),
                                RarityFilter.onAverageOnceEvery(4),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.CAVE_GRAVEL_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.CAVE_GRAVEL),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 18)),
                                RarityFilter.onAverageOnceEvery(5),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.CAVE_MUD_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.CAVE_MUD),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 6)),
                                RarityFilter.onAverageOnceEvery(9),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.CAVE_COARSE_DIRT_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.CAVE_COARSE_DIRT),
                        List.of(
                                CountPlacement.of(UniformInt.of(1, 12)),
                                RarityFilter.onAverageOnceEvery(6),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.MOSSY_STONES_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.MOSSY_STONES),
                        List.of(
                                CountPlacement.of(UniformInt.of(0, 4)),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                OffsetPlacement.vertical(UniformInt.of(-16, 0)),
                                BlockPredicateFilter.forPredicate(BlockPredicate.insideWorld(new Vec3i(0, 0, 0))),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.MOSSY_STONES_LUSH_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.MOSSY_STONES),
                        List.of(
                                NoiseBasedCountPlacement.of(5, 2, 0.1),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
                                EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.matchesTag(MDBlockTags.STONES_OVERWORLD),
                                        BlockPredicate.insideWorld(new Vec3i(0, 0, 0)), 32),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.STONY_CLIFFS_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.STONY_CLIFFS),
                        List.of(
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.PACKED_SNOW_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.PACKED_SNOW),
                        List.of(
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.CITRINE_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.CITRINE_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(16),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(40)),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.EMERALD_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.EMERALD_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(20),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(40)),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.PRISMARINE_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.PRISMARINE_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(20),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(10)),
                                BlockPredicateFilter.forPredicate(
                                        BlockPredicate.volumeMatch(new Vec3i(0, 15, 0), new Vec3i(0, 15, 0), BlockPredicate.solid())
                                ),
                                BiomeFilter.biome()
                        )
                )
        );
        context.register(MDWorldGenFeatures.EXPOSED_PRISMARINE_GEODE_PLACED,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(MDWorldGenFeatures.EXPOSED_PRISMARINE_GEODE),
                        List.of(
                                RarityFilter.onAverageOnceEvery(16),
                                InSquarePlacement.spread(),
                                HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                                EnvironmentScanPlacement.scanningFor(
                                        Direction.DOWN,
                                        BlockPredicate.not(
                                                BlockPredicate.matchesTag(BlockTags.GEODE_INVALID_BLOCKS)
                                        ), 16
                                        ),
                                OffsetPlacement.vertical(UniformInt.of(-8, 8)),
                                BlockPredicateFilter.forPredicate(
                                        BlockPredicate.not(
                                                BlockPredicate.matchesTag(new Vec3i(0, 15, 0), BlockTags.AIR)
                                        )
                                ),
                                BiomeFilter.biome()
                        )
                )
        );
    }
}

package masons_dream.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModificationContext;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import masons_dream.Constants;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBiomeTags;

public final class MDFabricBiomeModifiers { // Modifies Biomes so that they place the specified features
    private MDFabricBiomeModifiers() {
    }

    public static void load() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                MDWorldGenFeatures.MALACHITE_ORE_PLACED_OVERWORLD
        );
        BiomeModifications.addFeature(
                BiomeSelectors.tag(MDBiomeTags.GENERATES_DRIPSTONE_MALACHITE),
                GenerationStep.Decoration.UNDERGROUND_ORES,
                MDWorldGenFeatures.MALACHITE_ORE_PLACED_DRIPSTONE_CAVE
        );
        if (MDConfigAccess.generateCustomOreVeins()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.CALCITE_MALACHITE_VEINS_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_CALCITE_COAL_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.CALCITE_COAL_VEINS_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_DRIPSTONE_VEINS),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.DRIPSTONE_VEINS_PLACED
            );
        }
        if (MDConfigAccess.customStoneGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.OVERWORLD_BIOMES),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.STONE_VARIANTS_PLACED
            );
        }
        if (MDConfigAccess.customCaveFloorGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_CAVE_DIRT),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    MDWorldGenFeatures.CAVE_DIRT_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_CAVE_GRAVEL),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    MDWorldGenFeatures.CAVE_GRAVEL_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_CAVE_MUD),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    MDWorldGenFeatures.CAVE_MUD_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_CAVE_COARSE_DIRT),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    MDWorldGenFeatures.CAVE_COARSE_DIRT_PLACED
            );
        }
        if (MDConfigAccess.mossyStoneGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_MOSSY_STONES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    MDWorldGenFeatures.MOSSY_STONES_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_LUSH_MOSSY_STONES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION,
                    MDWorldGenFeatures.MOSSY_STONES_LUSH_PLACED
            );
        }
        if (MDConfigAccess.stonyCliffs()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.OVERWORLD_BIOMES),
                    GenerationStep.Decoration.RAW_GENERATION,
                    MDWorldGenFeatures.STONY_CLIFFS_PLACED
            );
        }
        if (MDConfigAccess.packedSnowGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.OVERWORLD_BIOMES),
                    GenerationStep.Decoration.RAW_GENERATION,
                    MDWorldGenFeatures.PACKED_SNOW_PLACED
            );
        }
        if (MDConfigAccess.citrineGeodeGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_CITRINE_GEODES),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.CITRINE_GEODE_PLACED
            );
        }
        if (MDConfigAccess.emeraldGeodeGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_EMERALD_GEODES),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.EMERALD_GEODE_PLACED
            );
        }
        if (MDConfigAccess.prismarineGeodeGeneration()) {
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(MDBiomeTags.GENERATES_PRISMARINE_GEODES),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.PRISMARINE_GEODE_PLACED
            );
            BiomeModifications.addFeature(
                    BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN),
                    GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                    MDWorldGenFeatures.EXPOSED_PRISMARINE_GEODE_PLACED
            );
        }
        if (MDConfigAccess.disableVanillaStoneBlobs()) {
            BiomeModifications.create(Constants.id("remove_vanilla_stone_blobs"))
                    .add(ModificationPhase.REMOVALS,
                            BiomeSelectors.tag(MDBiomeTags.OVERWORLD_BIOMES),
                            context -> {
                                BiomeModificationContext.GenerationSettingsContext genSettings = context.getGenerationSettings();
                                GenerationStep.Decoration step = GenerationStep.Decoration.UNDERGROUND_ORES;

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_granite_upper")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_granite_lower")));

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_diorite_upper")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_diorite_lower")));

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_andesite_upper")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_andesite_lower")));

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_tuff")));
                            }
                    );
        }
        if (MDConfigAccess.disableVanillaDirtBlobs()) {
            BiomeModifications.create(Constants.id("remove_vanilla_dirt_blobs"))
                    .add(ModificationPhase.REMOVALS,
                            BiomeSelectors.tag(MDBiomeTags.OVERWORLD_BIOMES),
                            context -> {
                                BiomeModificationContext.GenerationSettingsContext genSettings = context.getGenerationSettings();
                                GenerationStep.Decoration step = GenerationStep.Decoration.UNDERGROUND_ORES;

                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_gravel")));
                                genSettings.removeFeature(step, ResourceKey.create(Registries.PLACED_FEATURE, Identifier.withDefaultNamespace("ore_dirt")));
                            }
                    );
        }
    }
}

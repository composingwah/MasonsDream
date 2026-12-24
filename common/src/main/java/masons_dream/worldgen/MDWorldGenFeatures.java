package masons_dream.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import masons_dream.Constants;

public final class MDWorldGenFeatures {
    @SuppressWarnings("unused")
    public static final ResourceKey<Feature> NO_OP_CF = featureKey("no_op_cf");

    public static final ResourceKey<Feature> MALACHITE_ORE = featureKey("malachite_ore");
    public static final ResourceKey<Feature> MALACHITE_ORE_DRIPSTONE_CAVE = featureKey("malachite_ore_dripstone_cave");

    public static final ResourceKey<Feature> CALCITE_MALACHITE_VEINS = featureKey("calcite_malachite_veins");
    public static final ResourceKey<Feature> CALCITE_COAL_VEINS = featureKey("calcite_coal_veins");
    public static final ResourceKey<Feature> DRIPSTONE_VEINS = featureKey("dripstone_veins");

    public static final ResourceKey<Feature> STONE_VARIANTS = featureKey("stone_variants");

    public static final ResourceKey<Feature> CAVE_GRAVEL = featureKey("cave_gravel");
    public static final ResourceKey<Feature> CAVE_DIRT = featureKey("cave_dirt");
    public static final ResourceKey<Feature> CAVE_MUD = featureKey("cave_mud");
    public static final ResourceKey<Feature> CAVE_COARSE_DIRT = featureKey("cave_coarse_dirt");

    public static final ResourceKey<Feature> MOSSY_STONES = featureKey("mossy_stones");

    public static final ResourceKey<Feature> STONY_CLIFFS = featureKey("stony_cliffs");

    public static final ResourceKey<Feature> PACKED_SNOW = featureKey("packed_snow");

    public static final ResourceKey<Feature> CITRINE_GEODE = featureKey("citrine_geode");
    public static final ResourceKey<Feature> EMERALD_GEODE = featureKey("emerald_geode");
    public static final ResourceKey<Feature> PRISMARINE_GEODE = featureKey("prismarine_geode");
    public static final ResourceKey<Feature> EXPOSED_PRISMARINE_GEODE = featureKey("exposed_prismarine_geode");


    @SuppressWarnings("unused")
    public static final ResourceKey<PlacedFeature> NO_OP_PF = placedFeatureKey("no_op_pf");

    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_OVERWORLD = placedFeatureKey("malachite_ore_placed");
    public static final ResourceKey<PlacedFeature> MALACHITE_ORE_PLACED_DRIPSTONE_CAVE = placedFeatureKey("malachite_ore_dripstone_cave_placed");

    public static final ResourceKey<PlacedFeature> CALCITE_MALACHITE_VEINS_PLACED = placedFeatureKey("calcite_malachite_veins_placed");
    public static final ResourceKey<PlacedFeature> CALCITE_COAL_VEINS_PLACED = placedFeatureKey("calcite_coal_veins_placed");
    public static final ResourceKey<PlacedFeature> DRIPSTONE_VEINS_PLACED = placedFeatureKey("dripstone_veins_placed");

    public static final ResourceKey<PlacedFeature> STONE_VARIANTS_PLACED = placedFeatureKey("stone_variants_placed");

    public static final ResourceKey<PlacedFeature> CAVE_GRAVEL_PLACED = placedFeatureKey("cave_gravel_placed");
    public static final ResourceKey<PlacedFeature> CAVE_DIRT_PLACED = placedFeatureKey("cave_dirt_placed");
    public static final ResourceKey<PlacedFeature> CAVE_MUD_PLACED = placedFeatureKey("cave_mud_placed");
    public static final ResourceKey<PlacedFeature> CAVE_COARSE_DIRT_PLACED = placedFeatureKey("cave_coarse_dirt_placed");

    public static final ResourceKey<PlacedFeature> MOSSY_STONES_PLACED = placedFeatureKey("mossy_stones_placed");
    public static final ResourceKey<PlacedFeature> MOSSY_STONES_LUSH_PLACED = placedFeatureKey("mossy_stones_placed_lush");

    public static final ResourceKey<PlacedFeature> STONY_CLIFFS_PLACED = placedFeatureKey("stony_cliffs_placed");

    public static final ResourceKey<PlacedFeature> PACKED_SNOW_PLACED = placedFeatureKey("packed_snow_placed");

    public static final ResourceKey<PlacedFeature> CITRINE_GEODE_PLACED = placedFeatureKey("citrine_geode_placed");
    public static final ResourceKey<PlacedFeature> EMERALD_GEODE_PLACED = placedFeatureKey("emerald_geode_placed");
    public static final ResourceKey<PlacedFeature> PRISMARINE_GEODE_PLACED = placedFeatureKey("prismarine_geode_placed");
    public static final ResourceKey<PlacedFeature> EXPOSED_PRISMARINE_GEODE_PLACED = placedFeatureKey("exposed_prismarine_geode_placed");

    private MDWorldGenFeatures() {
    }

    public static void load() {
    }

    private static ResourceKey<Feature> featureKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Constants.id(name));
    }

    private static ResourceKey<PlacedFeature> placedFeatureKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Constants.id(name));
    }
}

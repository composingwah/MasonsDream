package masons_dream.registry;

import com.mojang.serialization.MapCodec;
import masons_dream.services.Services;
import masons_dream.services.util.RegistryHandle;
import masons_dream.worldgen.*;

@SuppressWarnings("unused")
public class MDFeatureTypes {
    private MDFeatureTypes() {
        throw new UnsupportedOperationException("This class is a registry class");
    }

    public static void load() {
    }

    public static final RegistryHandle<MapCodec<MDSmallNoiseVeinFeature>> SMALL_NOISE_VEIN_FEATURE =
            Services.REGISTRY.registerFeatureType(
                    "small_noise_vein_feature", () -> MDSmallNoiseVeinFeature.CODEC);
    public static final RegistryHandle<MapCodec<MDCustomStoneGenerationFeature>> CUSTOM_STONE_GENERATION_FEATURE =
            Services.REGISTRY.registerFeatureType(
                    "custom_stone_generation_feature",
                    () -> MDCustomStoneGenerationFeature.CODEC);
    public static final RegistryHandle<MapCodec<MDMossyStoneGenerationFeature>> MOSSY_STONE_FEATURE =
            Services.REGISTRY.registerFeatureType(
                    "mossy_stones_feature",
                    () -> MDMossyStoneGenerationFeature.CODEC);
    public static final RegistryHandle<MapCodec<MDCaveFloorGenerationFeature>> CAVE_FLOOR_FEATURE =
            Services.REGISTRY.registerFeatureType(
                    "cave_floor_feature",
                    () -> MDCaveFloorGenerationFeature.CODEC);
    public static final RegistryHandle<MapCodec<MDBetterCliffFacesFeature>> STONY_CLIFFS_FEATURE =
            Services.REGISTRY.registerFeatureType(
                    "stony_cliffs_feature",
                    () -> MDBetterCliffFacesFeature.CODEC);
    public static final RegistryHandle<MapCodec<MDPackedSnowGenerationFeature>> PACKED_SNOW_FEATURE =
            Services.REGISTRY.registerFeatureType(
                    "packed_snow_feature",
                    () -> MDPackedSnowGenerationFeature.CODEC);
}

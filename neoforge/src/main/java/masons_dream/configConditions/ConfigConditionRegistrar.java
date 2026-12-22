package masons_dream.configConditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import masons_dream.Constants;

@SuppressWarnings("unused")
public class ConfigConditionRegistrar {

    // Config Conditions for better handling of worldGen features

    public static DeferredRegister<MapCodec<? extends ICondition>> CONDITION_CODECS =
            DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, Constants.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<ModuleEnabledCondition>> MODULE_ENABLED_CONDITION =
            CONDITION_CODECS.register("module_enabled", () -> ModuleEnabledCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<DisableVanillaDirtBlobsCondition>> VANILLA_DIRT_BLOBS_DISABLE =
            CONDITION_CODECS.register("remove_dirt_and_gravel", () -> DisableVanillaDirtBlobsCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<DisableVanillaStoneBlobsCondition>> VANILLA_STONE_BLOBS_DISABLE =
            CONDITION_CODECS.register("remove_stone_variants", () -> DisableVanillaStoneBlobsCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnableCustomOreVeinsCondition>> CUSTOM_ORE_VEINS_ENABLE =
            CONDITION_CODECS.register("enable_custom_ore_veins", () -> EnableCustomOreVeinsCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnableCustomStoneGenerationCondition>> CUSTOM_STONE_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_custom_stone_generation", () -> EnableCustomStoneGenerationCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnableMossyStoneGenerationCondition>> MOSSY_STONE_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_mossy_stone_generation", () -> EnableMossyStoneGenerationCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnableCaveDirtCondition>> CAVE_DIRT_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_cave_dirt_generation", () -> EnableCaveDirtCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnableStonyCliffsCondition>> STONY_CLIFFS_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_stony_cliffs_generation", () -> EnableStonyCliffsCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnablePackedSnowCondition>> PACKED_SNOW_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_packed_snow_generation", () -> EnablePackedSnowCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnableCitrineGeodeCondition>> CITRINE_GEODE_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_citrine_geode_generation", () -> EnableCitrineGeodeCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnableEmeraldGeodeCondition>> EMERALD_GEODE_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_emerald_geode_generation", () -> EnableEmeraldGeodeCondition.CODEC);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<EnablePrismarineGeodeCondition>> PRISMARINE_GEODE_GENERATION_ENABLE =
            CONDITION_CODECS.register("enable_prismarine_geode_generation", () -> EnablePrismarineGeodeCondition.CODEC);
}

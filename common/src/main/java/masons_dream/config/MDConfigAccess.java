package masons_dream.config;

import masons_dream.CommonClass;
import masons_dream.Constants;
import masons_dream.registry.MDConfigs;

@SuppressWarnings("BooleanMethodIsAlwaysInverted")
public class MDConfigAccess {
    public static boolean biomeStaffDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !MDConfigs.CONFIG.biomeStaffEnabled.get();
        else return false;
    }

    public static boolean biomeStaffRestrictedToOverworld() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.biomeStaffSection.biomeStaffRestrictedToOverworld.get();
        return true;
    }

    public static boolean biomeStaffRequiresCatalyst() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.biomeStaffSection.biomeStaffRequiresCatalyst.get();
        return true;
    }

    public static float biomeStaffRange() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.biomeStaffSection.biomeStaffRangeMultiplier.get();
        return 1;
    }

    public static boolean extraCobblestoneDrops() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.extraCobblestoneDrops.get();
        return true;
    }

    public static boolean modifyCreativeModeTabs() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.modifyExistingTabs.get();
        return true;
    }

    public static boolean resourceBlockRecycling() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.resourceBlockRecycling.get();
        return true;
    }

    public static boolean hideColoredBlocks() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.hideColoredBlocks.get();
        return false;
    }

    public static boolean hideGemAndResourceBlocks() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.hideGemAndResourceBlocks.get();
        return false;
    }

    public static boolean hideSnowAndIceBlocks() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.hideSnowAndIceBlocks.get();
        return false;
    }

    public static boolean hideMossyBlocks() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.hideMossyBlocks.get();
        return false;
    }

    public static boolean hideFences() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.hideFencesAndFenceGates.get();
        return false;
    }

    public static boolean hideButtonsAndPressurePlates() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.hideButtonsAndPressurePlates.get();
        return false;
    }

    public static boolean worldgenChangesDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !MDConfigs.CONFIG.worldGenFeaturesEnabled.get();
        return false;
    }

    public static boolean generateMoreOreVariants() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.generateMoreOreVariants.get();
        return true;
    }

    public static boolean generateRUOreVariants() {
        if (!generateMoreOreVariants() || !ruCompat()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.generateRegionsUnexploredOreVariants.get();
        return true;
    }

    public static boolean generateNSOreVariants() {
        if (!generateMoreOreVariants() || !naturesSpiritCompat()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.generateNaturesSpiritOreVariants.get();
        return true;
    }

    public static boolean generateCustomOreVeins() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.generateCustomOreVeins.get();
        return true;
    }

    public static boolean disableVanillaStoneBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.disableVanillaStoneBlobs.get();
        return true;
    }

    public static boolean customStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.customStoneGeneration.get();
        return true;
    }

    public static boolean disableVanillaDirtBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.disableVanillaDirtBlobs.get();
        return true;
    }

    public static Boolean customCaveFloorGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.customCaveFloorGeneration.get();
        return true;
    }

    public static boolean mossyStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.mossyExposedStones.get();
        return true;
    }

    public static boolean stonyCliffs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.stonyCliffs.get();
        return true;
    }

    public static boolean packedSnowGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.packedSnowGeneration.get();
        return true;
    }

    public static boolean citrineGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.citrineGeodes.get();
        return true;
    }

    public static int citrineGrowth() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.citrineGrowth.get();
        return 5;
    }

    public static boolean emeraldGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.emeraldGeodes.get();
        return true;
    }

    public static int emeraldGrowth() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.emeraldGrowth.get();
        return 5;
    }

    public static boolean prismarineGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.worldgenSection.prismarineGeodes.get();
        return true;
    }

    public static int prismarineCrystalGrowth() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.CONFIG.blocksSection.prismarineCrystalGrowth.get();
        return 5;
    }

    public static boolean bopCompat() {
        if (!CommonClass.bopLoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.REGISTRY_CONFIG.bopCompatibility.get();
        return true;
    }
    public static boolean ruCompat() {
        if (!CommonClass.regionsUELoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.REGISTRY_CONFIG.ruCompatibility.get();
        return true;
    }
    public static boolean dbpCompat() {
        if (!CommonClass.dropsBackportLoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.REGISTRY_CONFIG.dbpCompatibility.get();
        return true;
    }
    public static boolean naturesSpiritCompat() {
        if (!CommonClass.naturesSpiritLoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.REGISTRY_CONFIG.naturesSpiritCompatibility.get();
        return true;
    }

    public static boolean moduleEnabled(String moduleName) {
        return switch (moduleName) {
            case "biome_staff_enabled" -> !MDConfigAccess.biomeStaffDisabled();
            case "biome_catalyst_required" -> MDConfigAccess.biomeStaffRequiresCatalyst();
            case "colored_blocks_enabled" -> !MDConfigAccess.hideColoredBlocks();
            case "gem_and_resource_blocks_enabled" -> !MDConfigAccess.hideGemAndResourceBlocks();
            case "snow_and_ice_blocks_enabled"  -> !MDConfigAccess.hideSnowAndIceBlocks();
            case "mossy_blocks_enabled" -> !MDConfigAccess.hideMossyBlocks();
            case "fences_enabled" -> !MDConfigAccess.hideFences();
            case "buttons_and_pressure_plates_enabled" -> !MDConfigAccess.hideButtonsAndPressurePlates();
            case "resource_block_recycling" -> MDConfigAccess.resourceBlockRecycling();
            default -> {
                Constants.LOG.warn("Unknown module '{}' in resource condition", moduleName);
                yield true;
            }
        };
    }
}

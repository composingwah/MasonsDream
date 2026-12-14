package masons_dream.config;

import masons_dream.CommonClass;
import masons_dream.registry.MDConfigs;

public class MDConfigAccess {
    public static boolean biomeStaffDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !MDConfigs.masonsDreamConfig.biomeStaffEnabled.get();
        else return false;
    }

    public static boolean biomeStaffRestrictedToOverworld() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.biomeStaffSection.biomeStaffRestrictedToOverworld.get();
        return true;
    }

    public static boolean biomeStaffRequiresCatalyst() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.biomeStaffSection.biomeStaffRequiresCatalyst.get();
        return true;
    }

    public static float biomeStaffRange() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.biomeStaffSection.biomeStaffRangeMultiplier.get();
        return 1;
    }

    public static boolean extraCobblestoneDrops() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.extraCobblestoneDrops.get();
        return true;
    }

    public static boolean modifyCreativeModeTabs() {
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.modifyExistingTabs.get();
        return true;
    }

    public static boolean worldgenChangesDisabled() {
        if (CommonClass.fzzyConfigLoaded()) return !MDConfigs.masonsDreamConfig.worldGenFeaturesEnabled.get();
        return false;
    }

    public static boolean generateMoreOreVariants() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.generateMoreOreVariants.get();
        return true;
    }

    public static boolean generateRUOreVariants() {
        if (!generateMoreOreVariants() || !ruCompat()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.generateRegionsUnexploredOreVariants.get();
        return true;
    }

    public static boolean generateNSOreVariants() {
        if (!generateMoreOreVariants() || !naturesSpiritCompat()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.generateNaturesSpiritOreVariants.get();
        return true;
    }

    public static boolean generateCustomOreVeins() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.generateCustomOreVeins.get();
        return true;
    }

    public static boolean disableVanillaStoneBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.disableVanillaStoneBlobs.get();
        return true;
    }

    public static boolean customStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.customStoneGeneration.get();
        return true;
    }

    public static boolean disableVanillaDirtBlobs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.disableVanillaDirtBlobs.get();
        return true;
    }

    public static Boolean customCaveFloorGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.customCaveFloorGeneration.get();
        return true;
    }

    public static boolean mossyStoneGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.mossyExposedStones.get();
        return true;
    }

    public static boolean stonyCliffs() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.stonyCliffs.get();
        return true;
    }

    public static boolean packedSnowGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.packedSnowGeneration.get();
        return true;
    }

    public static boolean citrineGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.citrineGeodes.get();
        return true;
    }

    public static boolean emeraldGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.emeraldGeodes.get();
        return true;
    }

    public static boolean prismarineGeodeGeneration() {
        if (worldgenChangesDisabled()) return false;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.worldgenSection.prismarineGeodes.get();
        return true;
    }

    public static boolean bopCompat() {
        if (!CommonClass.bopLoaded()) return false;
        if (CommonClass.datagenRun()) return true;
        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.compatibilitySection.bopCompatibility.get();
        return true;
    }
    public static boolean ruCompat() {
        return false;
//        if (!CommonClass.regionsUELoaded()) return false;
//        if (CommonClass.datagenRun()) return true;
//        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.compatibilitySection.ruCompatibility.get();
//        return true;
    }
    public static boolean naturesSpiritCompat() {
        return false;
//        if (!CommonClass.naturesSpiritLoaded()) return false;
//        if (CommonClass.datagenRun()) return true;
//        if (CommonClass.fzzyConfigLoaded()) return MDConfigs.masonsDreamConfig.compatibilitySection.naturesSpiritCompatibility.get();
//        return true;
    }
}

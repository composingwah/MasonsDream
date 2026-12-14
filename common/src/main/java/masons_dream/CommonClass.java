package masons_dream;

import masons_dream.config.MDConfigAccess;
import masons_dream.items.MDDataComponents;
import masons_dream.registry.*;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;
import masons_dream.services.Services;
import masons_dream.various.MDAliases;
import masons_dream.worldgen.MDWorldGenFeatures;

public class CommonClass {

    public static boolean fzzyConfigLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.FZZY_CONFIG_ID);
    }
    public static boolean bopLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.BOP_ID);
    }
    public static boolean regionsUELoaded() {
        return Services.PLATFORM.isModLoaded(Constants.REGIONS_UE_ID);
    }
    public static boolean naturesSpiritLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.NATURES_SPIRIT_ID);
    }
    public static boolean datagenRun() {
        return Services.PLATFORM.isDatagenEnvironment();
    }


    public static void init() {

        if (Services.PLATFORM.isModLoaded(Constants.MOD_ID)) {

            Constants.LOG.info("Hello to Mason's Dream");
        }
        if (fzzyConfigLoaded()) {
            MDConfigs.load();

            Constants.LOG.info("Fzzy Config found, generating config");
        } else Constants.LOG.warn("Fzzy Config not found, defaulting to standard behavior, not using config may cause unwanted behavior in certain circumstances");

        MDBlocks.load();
        if (bopLoaded() && MDConfigAccess.bopCompat()) {
            MDCompatBOPBlocks.load();

            Constants.LOG.info("Biomes O'Plenty found, loading compatibility blocks");
        }
        if (regionsUELoaded() && MDConfigAccess.ruCompat()) {
            MDCompatRUBlocks.load();

            Constants.LOG.info("Regions Unexplored found, loading compatibility blocks");
        }
        if (naturesSpiritLoaded() && MDConfigAccess.naturesSpiritCompat()) {
            MDCompatNSBlocks.load();

            Constants.LOG.info("Nature's Spirit found, loading compatibility blocks");
        }
        MDItems.load();
        MDAliases.load();
        MDCreativeTabs.load();
        MDFeatureTypes.load();
        MDWorldGenFeatures.load();
        MDDataComponents.load();
        if (MDConfigAccess.modifyCreativeModeTabs()) {
            MDCreativeTabContents.modifyTabs();
        }
    }
}
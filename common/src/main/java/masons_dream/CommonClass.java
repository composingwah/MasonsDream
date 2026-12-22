package masons_dream;

import masons_dream.config.MDConfigAccess;
import masons_dream.items.MDDataComponents;
import masons_dream.registry.*;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlocks;
import masons_dream.registry.compat.DropsBackport.MDCompatDBBlocks;
import masons_dream.registry.compat.DropsBackport.MDReplacedBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;
import masons_dream.services.Services;
import masons_dream.various.MDRenameAliases;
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
    public static boolean dropsBackportLoaded() {
        return Services.PLATFORM.isModLoaded(Constants.DROPS_BP_ID);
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

        if (dropsBackportLoaded() && MDConfigAccess.dbpCompat()) {
            MDCompatDBBlocks.load();

            Constants.LOG.info("Drops Backport found, loading compatibility blocks");
            if (datagenRun()) MDReplacedBlocks.load();
            else MDCompatDBBlocks.aliasForEachType();
        } else {
            // Only registers Concrete and Wool stairs and slabs if drops Backport is not loaded, since that also adds those Blocks
            // MDCompatDBBlocks contains aliases for each of the MDReplacedBlocks, so that the Concrete/Wool slabs/stairs from stone_walls get replaced with the
            // Concrete/Wool slabs/stairs from Drops Backport if that is added in an existing world, and vice versa
            MDReplacedBlocks.load();
            if (!dropsBackportLoaded()) {
                MDReplacedBlocks.aliasForEachType();
            }
        }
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
        MDRenameAliases.load();
        MDCreativeTabs.load();
        MDFeatureTypes.load();
        MDWorldGenFeatures.load();
        MDDataComponents.load();
        MDCreativeTabContents.modifyTabs();
    }
}
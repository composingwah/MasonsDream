package masons_dream.config;

import me.fzzyhmstrs.fzzy_config.annotations.Action;
import me.fzzyhmstrs.fzzy_config.annotations.RequiresAction;
import me.fzzyhmstrs.fzzy_config.annotations.RootConfig;
import me.fzzyhmstrs.fzzy_config.api.SaveType;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import me.fzzyhmstrs.fzzy_config.util.Translatable;
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedBoolean;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedFloat;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedNumber;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.SessionSearchTrees;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import masons_dream.Constants;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.List;

@Translatable.Name("Mason's Dream - Configuration")
@RootConfig
public class MasonsDreamConfig extends Config {

    public MasonsDreamConfig() {
        super(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "masons_dream_config"));
    }

    @Override
    public void onUpdateClient() {
        Minecraft instance = Minecraft.getInstance();
        ClientPacketListener conn = instance.getConnection();
        if (conn == null || instance.player == null) return;

        boolean hasPermissions = instance.options.operatorItemsTab().get()
                && instance.player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER);

        var params = new CreativeModeTab.ItemDisplayParameters(
                conn.enabledFeatures(),
                hasPermissions,
                conn.registryAccess()
        );

        for (CreativeModeTab tab : CreativeModeTabs.allTabs()) {
            if (tab.getType() != CreativeModeTab.Type.SEARCH) tab.buildContents(params);
        }
        CreativeModeTabs.searchTab().buildContents(params);

        SessionSearchTrees searchTrees = conn.searchTrees();
        HolderLookup.Provider holders = conn.registryAccess();
        List<ItemStack> list = List.copyOf(CreativeModeTabs.searchTab().getDisplayItems());
        searchTrees.updateCreativeTooltips(holders, list);
        searchTrees.updateCreativeTags(list);
    }

    @Name("Biome Staff enabled")
    @Desc("If the biome Staff should be functional, does not disable the associated items themself")
    public ValidatedBoolean biomeStaffEnabled = new ValidatedBoolean(true);

    @Name("Biome Staff Settings")
    @Desc("Settings related to the Biome Staff")
    public BiomeStaffSection biomeStaffSection = new BiomeStaffSection();

    public static class BiomeStaffSection extends ConfigSection {

        @Name("Biome Staff Range multiplier")
        @Desc("Modifies the radius of Biome Staff items:")
        public ValidatedFloat biomeStaffRangeMultiplier = new ValidatedFloat(1F, 100F, 0.01F, ValidatedNumber.WidgetType.TEXTBOX);

        @Name("Overworld only")
        @Desc("Whether the Biome Staff should only be able to work with overworld biomes:")
        public ValidatedBoolean biomeStaffRestrictedToOverworld = new ValidatedBoolean(true);

        @Name("Catalyst required")
        @Desc("Whether the Biome Staff should need the catalyst to work in Survival. If set to false, uses durability instead:")
        public ValidatedBoolean biomeStaffRequiresCatalyst = new ValidatedBoolean(true);
    }

    @Name("Block and Item Settings")
    @Desc("Settings related to the block additions")
    public DecorativeBlocks blocksSection = new DecorativeBlocks();

    public static class DecorativeBlocks extends ConfigSection {

        @Name("Add to existing Creative Mode Tabs")
        @Desc("If true, should add Mason's Dream blocks and items to existing creative mode tabs in addition to its own tab")
        public ValidatedBoolean modifyExistingTabs = new ValidatedBoolean(true);

        @Name("Extra cobblestone drops")
        @Desc("If active, stone variants will drop their cobblestone variants if mined without Silktouch, like vanilla stone")
        public ValidatedBoolean extraCobblestoneDrops = new ValidatedBoolean(true);

        @Name("Resource block recycling")
        @Desc("Allows to recycle decorative resource blocks back to their raw material, e.g. to get redstone from redstone brick slabs")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean resourceBlockRecycling = new ValidatedBoolean(true);

        @Name("Hide colored blocks")
        @Desc("Controls if added colored blocks should be hidden in the creative menu and not be craftable, won't disable registration")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean hideColoredBlocks = new ValidatedBoolean(false);

        @Name("Hide gem and resource blocks")
        @Desc("Controls if added gem and resource blocks should be hidden in the creative menu and not be craftable, won't disable registration")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean hideGemAndResourceBlocks = new ValidatedBoolean(false);

        @Name("Hide snow and ice blocks")
        @Desc("Controls if added snow and ice blocks should be hidden in the creative menu and not be craftable, won't disable registration")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean hideSnowAndIceBlocks = new ValidatedBoolean(false);

        @Name("Hide mossy blocks")
        @Desc("Controls if added mossy blocks should be hidden in the creative menu and not be craftable, won't disable registration")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean hideMossyBlocks = new ValidatedBoolean(false);

        @Name("Hide fences and fence gates")
        @Desc("Controls if added fences and fence gates should be hidden in the creative menu and not be craftable, won't disable registration")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean hideFencesAndFenceGates = new ValidatedBoolean(false);

        @Name("Hide buttons and pressure plates")
        @Desc("Controls if added buttons and pressure plates should be hidden in the creative menu and not be craftable, won't disable registration")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean hideButtonsAndPressurePlates = new ValidatedBoolean(false);

        @Name("Citrine growth")
        @Desc("Controls citrine growth chance, higher values -> lower growth chance, -1 disables growth, 0 forces growth with every random tick")
        public ValidatedInt citrineGrowth = new ValidatedInt(5, 50, -1);

        @Name("Emerald growth")
        @Desc("Controls emerald growth chance, higher values -> lower growth chance, -1 disables growth, 0 forces growth with every random tick")
        public ValidatedInt emeraldGrowth = new ValidatedInt(5, 50, -1);

        @Name("Prismarine crystal growth")
        @Desc("Controls prismarine growth chance, higher values -> lower growth chance, -1 disables growth, 0 forces growth with every random tick")
        public ValidatedInt prismarineCrystalGrowth = new ValidatedInt(5, 50, -1);

    }


    @Name("Worldgen changes enabled")
    @Desc("If stone_walls should change the worldgen in any way, only affects newly generated Chunks. On Fabric a complete restart is necessary for changes to take effect!")
    @RequiresAction(action = Action.RELOAD_DATA)
    public ValidatedBoolean worldGenFeaturesEnabled = new ValidatedBoolean(true);

    @Name("Worldgen Settings")
    @Desc("Settings related to how Mason's Dream changes worldgen")
    public WorldgenSection worldgenSection = new WorldgenSection();

    public static class WorldgenSection extends ConfigSection {

        @Name("More ore variants")
        @Desc("Whether other variants of vanilla ores in different stones should generate. If disabled, extra ore variants are removed from creative inventory tabs")
        public ValidatedBoolean generateMoreOreVariants = new ValidatedBoolean(true);

        @Name("Regions unexplored ore variants")
        @Desc("If regions unexplored is installed, should chalk and argillite ores generate. If disabled, extra ore variants are removed from creative inventory tabs")
        public ValidatedBoolean generateRegionsUnexploredOreVariants = new ValidatedBoolean(true);

        @Name("Nature's Spirit ore variants")
        @Desc("If nature's spirit is installed, should travertine ores generate (vanilla chert ores are provided through nature's spirit itself). If disabled, extra ore variants are removed from creative inventory tabs")
        public ValidatedBoolean generateNaturesSpiritOreVariants = new ValidatedBoolean(true);

        @Name("Custom ore veins")
        @Desc("Whether any custom ore vein should generate. On Fabric a complete restart is necessary for changes to take effect!")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean generateCustomOreVeins = new ValidatedBoolean(true);

        @Name("Disable stone blobs")
        @Desc("If true, removes generation of vanilla blobs of andesite, diorite, granite, tuff. On Fabric a complete restart is necessary for changes to take effect!")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean disableVanillaStoneBlobs = new ValidatedBoolean(true);

        @Name("Enable custom stone Veins")
        @Desc("Replacement for vanilla stone blobs, for less spotty undergrounds")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean customStoneGeneration = new ValidatedBoolean(true);

        @Name("Disable dirt blobs")
        @Desc("If true, removes generation of vanilla blobs of dirt and gravel in the underground. On Fabric a complete restart is necessary for changes to take effect!")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean disableVanillaDirtBlobs = new ValidatedBoolean(true);

        @Name("Enable custom dirt/gravel generation")
        @Desc("Replacement for vanilla dirt/gravel generation, for less spotty undergrounds")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean customCaveFloorGeneration = new ValidatedBoolean(true);

        @Name("Mossy stone generation")
        @Desc("Naturally generates mossy stones in a few places, replacing the normal stones")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean mossyExposedStones = new ValidatedBoolean(true);

        @Name("Stony cliffs")
        @Desc("Replaces unsightly dirt cliffs with much more realistic stony cliffs")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean stonyCliffs = new ValidatedBoolean(true);

        @Name("Packed Snow generation")
        @Desc("If Packed Snow should generate in locations such as Icebergs, Mountaintops")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean packedSnowGeneration = new ValidatedBoolean(true);

        @Name("Citrine Geodes")
        @Desc("If Citrine Geodes should generate. On Fabric a complete restart is necessary for changes to take effect")
        @RequiresAction(action = Action.RELOAD_DATA)
        public ValidatedBoolean citrineGeodes = new ValidatedBoolean(true);

        @Name("Emerald Geodes")
        @Desc("If Emerald Geodes should generate. On Fabric a complete restart is necessary for changes to take effect")
        @RequiresAction(action =  Action.RELOAD_DATA)
        public ValidatedBoolean emeraldGeodes = new ValidatedBoolean(true);

        @Name("Prismarine Crystal Geodes")
        @Desc("If Prismarine Crystal Geodes should generate. On Fabric a complete restart is necessary for changes to take effect")
        @RequiresAction(action =  Action.RELOAD_DATA)
        public ValidatedBoolean prismarineGeodes = new ValidatedBoolean(true);
    }

    @Override
    public @NonNull SaveType saveType() {
        return SaveType.SEPARATE;
    }

}

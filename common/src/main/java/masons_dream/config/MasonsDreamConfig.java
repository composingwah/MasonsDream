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
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedNumber;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;
import masons_dream.Constants;

@Translatable.Name("Mason's Dream - Configuration")
@RootConfig
public class MasonsDreamConfig extends Config {

    public MasonsDreamConfig() {
        super(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "masons_dream_config"));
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

    @Name("Extra cobblestone drops")
    @Desc("If active, stone variants will drop their cobblestone variants if mined without Silktouch, like vanilla stone")
    public ValidatedBoolean extraCobblestoneDrops = new ValidatedBoolean(true);

    @Name("Modify existing Creative Mode Tabs")
    @Desc("If true, should add Mason's Dream blocks and items to existing creative mode tabs in addition to its own tab")
    public ValidatedBoolean modifyExistingTabs = new ValidatedBoolean(true);

    @Name("Worldgen changes enabled")
    @Desc("If stone_walls should change the worldgen in any way, only affects newly generated Chunks. On Fabric a complete restart is necessary for changes to take effect!")
    @RequiresAction(action = Action.RELOAD_DATA)
    public ValidatedBoolean worldGenFeaturesEnabled = new ValidatedBoolean(true);

    @Name("Worldgen Settings")
    @Desc("Settings related to how Mason's Dream changes worldgen")
    public WorldgenSection worldgenSection = new WorldgenSection();

    public static class WorldgenSection extends ConfigSection {

        @Name("More ore variants")
        @Desc("Whether other variants of vanilla ores in different stones should generate:")
        public ValidatedBoolean generateMoreOreVariants = new ValidatedBoolean(true);

        @Name("Regions unexplored ore variants")
        @Desc("If regions unexplored is installed, should chalk and argillite ores generate")
        public ValidatedBoolean generateRegionsUnexploredOreVariants = new ValidatedBoolean(true);

        @Name("Nature's Spirit ore variants")
        @Desc("If nature's spirit is installed, should travertine ores generate (vanilla chert ores are provided through nature's spirit itself)")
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

    @Name("Compatibility Settings")
    @Desc("Warning! Touches the registry, not advised to do in existing worlds, blocks can go missing!")
    @RequiresAction(action = Action.RESTART)
    public CompatibilitySection compatibilitySection = new CompatibilitySection();

    public static class CompatibilitySection extends ConfigSection {

        @Name("Biomes O'Plenty compatibility")
        @Desc("If false, disables additions to the BOP-Blocksets. Does nothing if Biomes O'Plenty is not loaded")
        public ValidatedBoolean bopCompatibility = new ValidatedBoolean(true);

        @Name("Regions Unexplored compatibility")
        @Desc("If false, disables additions to the RU-Blocksets. Does nothing if Regions Unexplored is not loaded. Currently unused, since Regions Unexplored is not updated for 26.2")
        public ValidatedBoolean ruCompatibility = new ValidatedBoolean(true);

        @Name("Natures Spirit compatibility")
        @Desc("If false, disables additions to the Natures Spirit Blocksets. Does nothing if DropsBackport is not loaded. Currently unused, since Nature's Spirit is not updated for 26.2")
        public ValidatedBoolean naturesSpiritCompatibility = new ValidatedBoolean(true);
    }

    @Override
    public @NonNull SaveType saveType() {
        return SaveType.SEPARATE;
    }

}

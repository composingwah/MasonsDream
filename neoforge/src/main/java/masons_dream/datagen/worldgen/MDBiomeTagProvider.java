package masons_dream.datagen.worldgen;

import biomesoplenty.api.biome.BOPBiomes;
import net.hibiscus.naturespirit.registration.NSBiomes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.Tags;
import net.rebel459.drops_backport.registry.DBBiomes;
import net.regions_unexplored.registry.data.RUBiomes;
import net.regions_unexplored.registry.tag.RUBiomeTags;
import org.jspecify.annotations.NonNull;
import masons_dream.Constants;
import masons_dream.registry.MDBiomeTags;

import java.util.concurrent.CompletableFuture;

public class MDBiomeTagProvider extends BiomeTagsProvider {
    public MDBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        tag(MDBiomeTags.OVERWORLD_BIOMES)
                .addOptionalTag(BiomeTags.IS_OVERWORLD)
                .addOptionalTag(Tags.Biomes.IS_OVERWORLD)
                .addOptionalTag(RUBiomeTags.ALL_OVERWORLD);
        tag(MDBiomeTags.BIOME_STAFF_WHITELIST)
                .addOptionalTag(BiomeTags.IS_OVERWORLD)
                .addOptionalTag(Tags.Biomes.IS_OVERWORLD)
                .addOptionalTag(RUBiomeTags.ALL_OVERWORLD);
        tag(MDBiomeTags.GENERATES_DRIPSTONE_MALACHITE)
                .addOptional(Biomes.DRIPSTONE_CAVES);
        tag(MDBiomeTags.GENERATES_CALCITE_MALACHITE_VEINS)
                .addOptional(Biomes.MEADOW)
                .addOptional(Biomes.STONY_PEAKS)
                .addOptional(Biomes.DESERT)
                .addOptionalTag(Tags.Biomes.IS_DESERT);
        tag(MDBiomeTags.GENERATES_CALCITE_COAL_VEINS)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptional(Biomes.BIRCH_FOREST)
                .addOptional(Biomes.OLD_GROWTH_BIRCH_FOREST)
                .addOptionalTag(Tags.Biomes.IS_BIRCH_FOREST)
                .addOptional(Biomes.JUNGLE)
                .addOptional(Biomes.BAMBOO_JUNGLE)
                .addOptional(Biomes.SPARSE_JUNGLE)
                .addOptionalTag(BiomeTags.IS_JUNGLE);
        tag(MDBiomeTags.GENERATES_DRIPSTONE_VEINS)
                .addOptional(Biomes.SWAMP)
                .addOptional(Biomes.MANGROVE_SWAMP)
                .addOptionalTag(Tags.Biomes.IS_SWAMP);
        tag(MDBiomeTags.GENERATES_MOSSY_STONES)
                .addOptionalTag(Tags.Biomes.IS_TEMPERATE_OVERWORLD)
                .addOptionalTag(Tags.Biomes.IS_PLAINS)
                .addOptionalTag(Tags.Biomes.IS_FOREST)
                .addOptionalTag(BiomeTags.IS_FOREST)
                .addOptionalTag(BiomeTags.IS_JUNGLE)
                .addOptionalTag(Tags.Biomes.IS_JUNGLE)
                .addOptionalTag(Tags.Biomes.IS_SWAMP)
                .addOptionalTag(Tags.Biomes.IS_STONY_SHORES)
                .addOptionalTag(Tags.Biomes.IS_FLORAL)
                .addOptional(BOPBiomes.CRAG)
                .addOptional(BOPBiomes.JADE_CLIFFS)
                .addOptional(BOPBiomes.HIGHLAND)
                .addOptional(RUBiomes.CHALK_CLIFFS)
                .addOptional(RUBiomes.TROPICAL_RIVER)
                .addOptional(RUBiomes.MUDDY_RIVER)
                .addOptional(RUBiomes.ANCIENT_DELTA)
                .addOptional(Biomes.RIVER)
                .addOptional(Biomes.DRIPSTONE_CAVES)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptional(Biomes.WINDSWEPT_GRAVELLY_HILLS)
                .addOptional(Biomes.WINDSWEPT_HILLS)
                .addOptional(Biomes.WINDSWEPT_FOREST);
        tag(MDBiomeTags.GENERATES_LUSH_MOSSY_STONES)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptional(RUBiomes.ANCIENT_DELTA);
        tag(MDBiomeTags.GENERATES_CAVE_DIRT)
                .addOptionalTag(RUBiomeTags.SURFACE_PEAT)
                .addOptionalTag(RUBiomeTags.SURFACE_SILT)
                .addOptionalTag(Tags.Biomes.IS_TEMPERATE_OVERWORLD)
                .addOptionalTag(Tags.Biomes.IS_PLAINS)
                .addOptionalTag(Tags.Biomes.IS_FOREST)
                .addOptionalTag(BiomeTags.IS_RIVER)
                .addOptionalTag(BiomeTags.IS_FOREST)
                .addOptionalTag(BiomeTags.IS_JUNGLE)
                .addOptionalTag(Tags.Biomes.IS_JUNGLE)
                .addOptionalTag(Tags.Biomes.IS_SWAMP)
                .addOptionalTag(Tags.Biomes.IS_TAIGA)
                .addOptionalTag(Tags.Biomes.IS_CONIFEROUS_TREE)
                .addOptionalTag(Tags.Biomes.IS_FLORAL)
                .addOptional(Biomes.MUSHROOM_FIELDS)
                .addOptional(Biomes.WINDSWEPT_FOREST)
                .addOptional(DBBiomes.DAPPLED_FOREST);
        tag(MDBiomeTags.GENERATES_CAVE_MUD)
                .addOptionalTag(BiomeTags.IS_RIVER)
                .addOptionalTag(BiomeTags.IS_OCEAN)
                .addOptionalTag(Tags.Biomes.IS_AQUATIC)
                .addOptionalTag(Tags.Biomes.IS_WET)
                .addOptionalTag(Tags.Biomes.IS_SWAMP)
                .addOptional(Biomes.MUSHROOM_FIELDS);
        tag(MDBiomeTags.GENERATES_CAVE_COARSE_DIRT)
                .addOptionalTag(BiomeTags.IS_BADLANDS)
                .addOptionalTag(Tags.Biomes.IS_DESERT)
                .addOptionalTag(Tags.Biomes.IS_BADLANDS)
                .addOptionalTag(Tags.Biomes.IS_SAVANNA)
                .addOptionalTag(Tags.Biomes.IS_DRY_OVERWORLD)
                .addOptionalTag(Tags.Biomes.IS_HOT_OVERWORLD);
        tag(MDBiomeTags.GENERATES_CAVE_GRAVEL)
                .addOptionalTag(MDBiomeTags.GENERATES_CAVE_DIRT)
                .addOptionalTag(MDBiomeTags.GENERATES_CAVE_MUD)
                .addOptionalTag(MDBiomeTags.GENERATES_CAVE_COARSE_DIRT)
                .addOptionalTag(BiomeTags.IS_HILL)
                .addOptionalTag(BiomeTags.IS_MOUNTAIN)
                .addOptionalTag(Tags.Biomes.IS_OVERWORLD);
        tag(MDBiomeTags.NO_CUSTOM_CAVE_FLOOR)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptional(Biomes.DRIPSTONE_CAVES)
                .addOptional(DBBiomes.SULFUR_CAVES)
                .addOptional(BOPBiomes.GLOWING_GROTTO)
                .addOptional(BOPBiomes.VOLCANO)
                .addOptional(RUBiomes.INFERNO)
                .addOptional(RUBiomes.REMOVED_SCORCHING_CAVES)
                .addOptional(RUBiomes.REDSTONE_CAVES)
                .addOptional(RUBiomes.PRISMACHASM)
                .addOptional(RUBiomes.BIOSHROOM_CAVES)
                .addOptional(RUBiomes.ANCIENT_DELTA);
        tag(MDBiomeTags.STONY_CLIFFS_BLACKLIST)
                .addOptionalTag(BiomeTags.IS_END)
                .addOptionalTag(BiomeTags.IS_NETHER)
                .addOptionalTag(BiomeTags.IS_BADLANDS)
                .addOptionalTag(Tags.Biomes.IS_CAVE)
                .addOptionalTag(Tags.Biomes.IS_NETHER)
                .addOptionalTag(Tags.Biomes.IS_END)
                .addOptionalTag(Tags.Biomes.IS_BADLANDS)
                .addOptionalTag(Tags.Biomes.IS_DESERT)
                .addOptionalTag(Tags.Biomes.IS_SANDY)
                .addOptionalTag(Tags.Biomes.IS_UNDERGROUND)
                .addOptional(Biomes.WINDSWEPT_SAVANNA)
                .addOptional(Biomes.DESERT)
                .addOptional(Biomes.BADLANDS)
                .addOptional(Biomes.ERODED_BADLANDS)
                .addOptional(Biomes.WOODED_BADLANDS)
                .addOptional(DBBiomes.SULFUR_CAVES)
                .addOptional(BOPBiomes.VOLCANO)
                .addOptional(BOPBiomes.HOT_SPRINGS)
                .addOptional(BOPBiomes.CRAG)
                .addOptional(BOPBiomes.WASTELAND)
                .addOptional(RUBiomes.CHALK_CLIFFS)
                .addOptional(NSBiomes.WHITE_CLIFFS);
        tag(MDBiomeTags.STONY_CLIFFS_WHITELIST)
                .addOptional(RUBiomes.DRY_BUSHLAND)
                .addOptional(RUBiomes.OLD_GROWTH_FOREST)
                .addOptional(BOPBiomes.DRYLAND)
                .addOptional(BOPBiomes.TUNDRA)
                .addOptional(BOPBiomes.WASTELAND_STEPPE);
        tag(MDBiomeTags.HAS_ICEBERGS)
                .addOptional(Biomes.FROZEN_OCEAN)
                .addOptional(Biomes.DEEP_FROZEN_OCEAN);
        tag(MDBiomeTags.GENERATES_PACKED_SNOW)
                .addOptional(Biomes.SNOWY_SLOPES)
                .addOptional(Biomes.FROZEN_PEAKS)
                .addOptional(Biomes.JAGGED_PEAKS)
                .addOptional(Biomes.ICE_SPIKES)
                .addOptional(NSBiomes.SNOWCAPPED_RED_PEAKS)
                .addOptional(BOPBiomes.COLD_DESERT);
        tag(MDBiomeTags.SPARSE_PACKED_SNOW)
                .addOptional(Biomes.WINDSWEPT_HILLS)
                .addOptional(Biomes.WINDSWEPT_GRAVELLY_HILLS)
                .addOptional(Biomes.GROVE)
                .addOptional(BOPBiomes.MUSKEG)
                .addOptional(BOPBiomes.SNOWY_FIR_CLEARING)
                .addOptional(BOPBiomes.TUNDRA)
                .addOptional(RUBiomes.REMOVED_FROZEN_TUNDRA)
                .addOptional(RUBiomes.ICY_HEIGHTS)
                .addOptional(RUBiomes.SPIRES)
                .addOptional(NSBiomes.TUNDRA)
                .addOptional(NSBiomes.BOREAL_TAIGA);
        tag(MDBiomeTags.GENERATES_CITRINE_GEODES)
                .addOptionalTag(BiomeTags.IS_JUNGLE)
                .addOptionalTag(BiomeTags.IS_SAVANNA)
                .addOptional(Biomes.DESERT)
                .addOptional(Biomes.FLOWER_FOREST)
                .addOptional(Biomes.PLAINS)
                .addOptional(Biomes.SUNFLOWER_PLAINS)
                .addOptional(Biomes.WINDSWEPT_FOREST)
                .addOptional(Biomes.WINDSWEPT_HILLS)
                .addOptional(Biomes.WINDSWEPT_GRAVELLY_HILLS)
                .addOptional(Biomes.CHERRY_GROVE)
                .addOptional(Biomes.BEACH)
                .addOptional(Biomes.SNOWY_BEACH)
                .addOptional(Biomes.SNOWY_PLAINS)
                .addOptional(Biomes.LUSH_CAVES)
                .addOptionalTag(Tags.Biomes.IS_FLORAL)
                .addOptionalTag(Tags.Biomes.IS_PLAINS)
                .addOptionalTag(Tags.Biomes.IS_MAGICAL)
                .addOptionalTag(Tags.Biomes.IS_SAVANNA)
                .addOptionalTag(Tags.Biomes.IS_DESERT)
                .addOptionalTag(Tags.Biomes.IS_SANDY)
                .addOptionalTag(Tags.Biomes.IS_FLOWER_FOREST)
                .addOptionalTag(Tags.Biomes.IS_DRY_OVERWORLD)
                .addOptional(BOPBiomes.HOT_SPRINGS)
                .addOptional(BOPBiomes.MEDITERRANEAN_FOREST)
                .addOptional(RUBiomes.FLOWER_FIELDS)
                .addOptional(RUBiomes.ANCIENT_DELTA)
                .addOptional(RUBiomes.PRISMACHASM)
                .addOptional(DBBiomes.DAPPLED_FOREST);
        tag(MDBiomeTags.GENERATES_EMERALD_GEODES)
                .addOptional(Biomes.MEADOW)
                .addOptional(Biomes.CHERRY_GROVE)
                .addOptional(Biomes.GROVE)
                .addOptional(Biomes.SNOWY_SLOPES)
                .addOptional(Biomes.JAGGED_PEAKS)
                .addOptional(Biomes.FROZEN_PEAKS)
                .addOptional(Biomes.STONY_PEAKS)
                .addOptional(Biomes.WINDSWEPT_HILLS)
                .addOptional(Biomes.WINDSWEPT_GRAVELLY_HILLS)
                .addOptional(Biomes.WINDSWEPT_FOREST)
                .addOptionalTag(BiomeTags.IS_MOUNTAIN)
                .addOptionalTag(BiomeTags.IS_HILL)
                .addOptionalTag(Tags.Biomes.IS_MOUNTAIN)
                .addOptionalTag(Tags.Biomes.IS_MOUNTAIN_PEAK)
                .addOptionalTag(Tags.Biomes.IS_MOUNTAIN_SLOPE)
                .addOptional(RUBiomes.PRISMACHASM);
        tag(MDBiomeTags.GENERATES_PRISMARINE_GEODES)
                .addOptionalTag(BiomeTags.IS_OCEAN)
                .addOptionalTag(BiomeTags.IS_BEACH)
                .addOptional(Biomes.MUSHROOM_FIELDS)
                .addOptional(Biomes.MANGROVE_SWAMP)
                .addOptionalTag(Tags.Biomes.IS_OCEAN)
                .addOptionalTag(Tags.Biomes.IS_BEACH)
                .addOptional(RUBiomes.PRISMACHASM);
        tag(MDBiomeTags.GENERATES_EXPOSED_PRISMARINE_GEODES)
                .addOptionalTag(BiomeTags.IS_DEEP_OCEAN)
                .addOptionalTag(Tags.Biomes.IS_DEEP_OCEAN)
                .addOptional(Biomes.OCEAN)
                .addOptional(Biomes.COLD_OCEAN)
                .addOptional(RUBiomes.HYACINTH_DEEPS);

    }
}

package masons_dream.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import masons_dream.Constants;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MDBlockTags {
    private MDBlockTags() {
    }

    private static final List<TagKey<Block>> BLOCK_TAGS = new ArrayList<>();

    public static final TagKey<Block> COBBLESTONES_GRANITE = createCommon("cobblestones/granite");
    public static final TagKey<Block> COBBLESTONES_DIORITE = createCommon("cobblestones/diorite");
    public static final TagKey<Block> COBBLESTONES_ANDESITE = createCommon("cobblestones/andesite");
    public static final TagKey<Block> COBBLESTONES_TUFF = createCommon("cobblestones/tuff");
    public static final TagKey<Block> COBBLESTONES_DRIPSTONE = createCommon("cobblestones/dripstone");
    public static final TagKey<Block> COBBLESTONES_CALCITE = createCommon("cobblestones/calcite");
    public static final TagKey<Block> COBBLESTONES_CHALK = createCommon("cobblestones/chalk");
    public static final TagKey<Block> COBBLESTONES_ARGILLITE = createCommon("cobblestones/argillite");
    public static final TagKey<Block> COBBLESTONES_TRAVERTINE = createCommon("cobblestones/travertine");
    public static final TagKey<Block> COBBLESTONES_CHERT = createCommon("cobblestones/chert");

    public static final TagKey<Block> MOSSY_STONES = create("mossy_stones");
    public static final TagKey<Block> MOSSY = create("mossy");

    public static final TagKey<Block> SANDSTONE_WALLS = createCommon("sandstone/walls");
    public static final TagKey<Block> UNCOLORED_SANDSTONE_WALLS = createCommon("sandstone/uncolored_walls");
    public static final TagKey<Block> RED_SANDSTONE_WALLS = createCommon("sandstone/red_walls");

    public static final TagKey<Block> SOUL_SANDSTONE_BLOCKS = createCommon("sandstone/soul_blocks");
    public static final TagKey<Block> SOUL_SANDSTONE_STAIRS = createCommon("sandstone/soul_stairs");
    public static final TagKey<Block> SOUL_SANDSTONE_SLABS = createCommon("sandstone/soul_slabs");
    public static final TagKey<Block> SOUL_SANDSTONE_WALLS = createCommon("sandstone/soul_walls");

    public static final TagKey<Block> MALACHITE_ORES = create("malachite_ores");
    public static final TagKey<Block> C_MALACHITE_ORES = createCommon("ores/malachite");

    public static final TagKey<Block> ORES_IN_GROUND_TUFF = createCommon("ores_in_ground/tuff");
    public static final TagKey<Block> ORES_IN_GROUND_GRANITE = createCommon("ores_in_ground/granite");
    public static final TagKey<Block> ORES_IN_GROUND_DIORITE = createCommon("ores_in_ground/diorite");
    public static final TagKey<Block> ORES_IN_GROUND_ANDESITE = createCommon("ores_in_ground/andesite");
    public static final TagKey<Block> ORES_IN_GROUND_DRIPSTONE = createCommon("ores_in_ground/dripstone");
    public static final TagKey<Block> ORES_IN_GROUND_CALCITE = createCommon("ores_in_ground/calcite");
    public static final TagKey<Block> ORES_IN_GROUND_BASALT = createCommon("ores_in_ground/basalt");
    public static final TagKey<Block> ORES_IN_GROUND_CHALK = createCommon("ores_in_ground/chalk");
    public static final TagKey<Block> ORES_IN_GROUND_ARGILLITE = createCommon("ores_in_ground/argillite");
    public static final TagKey<Block> ORES_IN_GROUND_TRAVERTINE = createCommon("ores_in_ground/travertine");
    public static final TagKey<Block> ORES_IN_GROUND_CHERT = createCommon("ores_in_ground/chert");

    public static final TagKey<Block> TUFF_ORE_REPLACEABLE = createCommon("tuff_ore_replaceable");
    public static final TagKey<Block> GRANITE_ORE_REPLACEABLE = createCommon("granite_ore_replaceable");
    public static final TagKey<Block> DIORITE_ORE_REPLACEABLE = createCommon("diorite_ore_replaceable");
    public static final TagKey<Block> ANDESITE_ORE_REPLACEABLE = createCommon("andesite_ore_replaceable");
    public static final TagKey<Block> DRIPSTONE_ORE_REPLACEABLE = createCommon("dripstone_ore_replaceable");
    public static final TagKey<Block> CALCITE_ORE_REPLACEABLE = createCommon("calcite_ore_replaceable");
    public static final TagKey<Block> BASALT_ORE_REPLACEABLE = createCommon("basalt_ore_replaceable");
    public static final TagKey<Block> CHALK_ORE_REPLACEABLE = createCommon("chalk_ore_replaceable");
    public static final TagKey<Block> ARGILLITE_ORE_REPLACEABLE = createCommon("argillite_ore_replaceable");
    public static final TagKey<Block> TRAVERTINE_ORE_REPLACEABLE = createCommon("travertine_ore_replaceable");
    public static final TagKey<Block> CHERT_ORE_REPLACEABLE = createCommon("chert_ore_replaceable");
    public static final TagKey<Block> NS_MIRROR_CHERT_ORE_REPLACEABLE = TagKey.create(
            Registries.BLOCK,
            Identifier.fromNamespaceAndPath("natures_spirit", "chert_ore_replaceables")
    );

    public static final TagKey<Block> STONE_VARIANTS_REPLACEABLE = create("stone_variants_replaceable");
    public static final TagKey<Block> STONES_OVERWORLD = create("stones_overworld");
    public static final TagKey<Block> NATURAL_UNDERGROUND_BLOCKS = create("natural_underground_block");

    public static final TagKey<Block> STONY_CLIFFS_REPLACEABLE = create("stony_cliffs_replaceable");

    public static final TagKey<Block> PACKED_SNOW_REPLACEABLE = create("packed_snow_replaceable");

    public static final TagKey<Block> EXPOSED_PRISMARINE_GEODE_CANNOT_REPLACE = create("exposed_prismarine_geode_cannot_replace");

    public static final TagKey<Block> LAMPS = create("lamps");

    public static TagKey<Block> create(String name) {
        TagKey<Block> key = TagKey.create(Registries.BLOCK, Constants.id(name));
        BLOCK_TAGS.add(key);
        return key;
    }
    public static TagKey<Block> createCommon(String name) {
        TagKey<Block> key = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", name));
        BLOCK_TAGS.add(key);
        return key;
    }

    public static Iterable<TagKey<Block>> allBlockTags() {
        return Collections.unmodifiableList(BLOCK_TAGS);
    }
}

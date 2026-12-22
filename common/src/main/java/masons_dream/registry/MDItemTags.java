package masons_dream.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import masons_dream.Constants;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MDItemTags {
    private MDItemTags() {
    }

    private static final List<TagKey<Item>> ITEM_TAGS = new ArrayList<>();


    public static final TagKey<Item> COBBLESTONES_GRANITE = createCommon("cobblestones/granite");
    public static final TagKey<Item> COBBLESTONES_DIORITE = createCommon("cobblestones/diorite");
    public static final TagKey<Item> COBBLESTONES_ANDESITE = createCommon("cobblestones/andesite");
    public static final TagKey<Item> COBBLESTONES_TUFF = createCommon("cobblestones/tuff");
    public static final TagKey<Item> COBBLESTONES_DRIPSTONE = createCommon("cobblestones/dripstone");
    public static final TagKey<Item> COBBLESTONES_CALCITE = createCommon("cobblestones/calcite");
    public static final TagKey<Item> COBBLESTONES_CHALK = createCommon("cobblestones/chalk");
    public static final TagKey<Item> COBBLESTONES_ARGILLITE = createCommon("cobblestones/argillite");
    public static final TagKey<Item> COBBLESTONES_TRAVERTINE = createCommon("cobblestones/travertine");
    public static final TagKey<Item> COBBLESTONES_CHERT = createCommon("cobblestones/chert");

    public static final TagKey<Item> SANDSTONE_WALLS = createCommon("sandstone/walls");
    public static final TagKey<Item> UNCOLORED_SANDSTONE_WALLS = createCommon("sandstone/uncolored_walls");
    public static final TagKey<Item> RED_SANDSTONE_WALLS = createCommon("sandstone/red_walls");

    public static final TagKey<Item> MOSSY = create("mossy");
    public static final TagKey<Item> MOSSY_BASE_STONE = create("mossy_base_stone");

    public static final TagKey<Item> SOUL_SANDSTONE_BLOCKS = createCommon("sandstone/soul_blocks");
    public static final TagKey<Item> SOUL_SANDSTONE_STAIRS = createCommon("sandstone/soul_stairs");
    public static final TagKey<Item> SOUL_SANDSTONE_SLABS = createCommon("sandstone/soul_slabs");
    public static final TagKey<Item> SOUL_SANDSTONE_WALLS = createCommon("sandstone/soul_walls");

    public static final TagKey<Item> ORES_IN_GROUND_TUFF = createCommon("ores_in_ground/tuff");
    public static final TagKey<Item> ORES_IN_GROUND_GRANITE = createCommon("ores_in_ground/granite");
    public static final TagKey<Item> ORES_IN_GROUND_DIORITE = createCommon("ores_in_ground/diorite");
    public static final TagKey<Item> ORES_IN_GROUND_ANDESITE = createCommon("ores_in_ground/andesite");
    public static final TagKey<Item> ORES_IN_GROUND_DRIPSTONE = createCommon("ores_in_ground/dripstone");
    public static final TagKey<Item> ORES_IN_GROUND_CALCITE = createCommon("ores_in_ground/calcite");
    public static final TagKey<Item> ORES_IN_GROUND_BASALT = createCommon("ores_in_ground/basalt");
    public static final TagKey<Item> ORES_IN_GROUND_CHALK = createCommon("ores_in_ground/chalk");
    public static final TagKey<Item> ORES_IN_GROUND_ARGILLITE = createCommon("ores_in_ground/argillite");
    public static final TagKey<Item> ORES_IN_GROUND_TRAVERTINE = createCommon("ores_in_ground/travertine");
    public static final TagKey<Item> ORES_IN_GROUND_CHERT = createCommon("ores_in_ground/chert");

    public static final TagKey<Item> AMETHYST_BLOCKS = create("amethyst_blocks");
    public static final TagKey<Item> AMETHYST_SLABS = create("amethyst_slabs");

    public static final TagKey<Item> MALACHITE_ORES = create("malachite_ores");
    public static final TagKey<Item> C_MALACHITE_ORES = createCommon("ores/malachite");
    public static final TagKey<Item> MALACHITE_BLOCKS = create("malachite_blocks");
    public static final TagKey<Item> MALACHITE_SLABS = create("malachite_slabs");
    public static final TagKey<Item> C_MALACHITE = createCommon("gems/malachite");

    public static final TagKey<Item> COAL_BLOCKS = create("coal_blocks");
    public static final TagKey<Item> COAL_SLABS = create("coal_slabs");

    public static final TagKey<Item> REDSTONE_BLOCKS = create("redstone_blocks");
    public static final TagKey<Item> REDSTONE_SLABS = create("redstone_slabs");

    public static final TagKey<Item> LAPIS_BLOCKS = create("lapis_blocks");
    public static final TagKey<Item> LAPIS_SLABS = create("lapis_slabs");

    public static final TagKey<Item> QUARTZ_BLOCKS = create("quartz_blocks");
    public static final TagKey<Item> QUARTZ_SLABS = create("quartz_slabs");

    public static final TagKey<Item> C_CITRINE = createCommon("gems/citrine");
    public static final TagKey<Item> CITRINE_BLOCKS = create("citrine_blocks");
    public static final TagKey<Item> CITRINE_SLABS = create("citrine_slabs");

    public static final TagKey<Item> EMERALD_BLOCKS = create("emerald_blocks");
    public static final TagKey<Item> EMERALD_SLABS = create("emerald_slabs");

    public static final TagKey<Item> PRISMARINE_CRYSTAL_BLOCKS = create("prismarine_crystal_blocks");
    public static final TagKey<Item> PRISMARINE_CRYSTAL_SLABS = create("prismarine_crystal_slabs");

    public static final TagKey<Item> ROSE_QUARTZ_BLOCKS = create("rose_quartz_blocks");
    public static final TagKey<Item> ROSE_QUARTZ_SLABS = create("rose_quartz_slabs");

    public static final TagKey<Item> WOOL_STAIRS = create("wool_stairs");
    public static final TagKey<Item> WOOL_SLABS = create("wool_slabs");

    public static final TagKey<Item> LAMPS = create("lamps");
    public static final TagKey<Item> LAMP_STAIRS = create("lamp_stairs");
    public static final TagKey<Item> LAMP_SLABS = create("lamp_slabs");
    public static final TagKey<Item> GLOWING_RODS = create("glowing_rods");

    public static final TagKey<Item> BIOME_STAFF_ITEM = create("biome_staff_item");
    public static final TagKey<Item> BIOME_CATALYST_ITEM = create("biome_catalyst_item");

    public static final TagKey<Item> COLORED_BLOCK_ADDITIONS = create("colored_block_additions");
    public static final TagKey<Item> GEM_AND_RESOURCE_BLOCK_ADDITIONS = create("gem_and_resource_block_additions");
    public static final TagKey<Item> SNOW_AND_ICE_BLOCK_ADDITIONS = create("snow_and_ice_block_additions");
    public static final TagKey<Item> MOSSY_BLOCK_ADDITIONS = create("mossy_block_additions");
    public static final TagKey<Item> FENCE_AND_FENCE_GATE_ADDITIONS = create("fence_and_fence_gate_additions");
    public static final TagKey<Item> BUTTON_AND_PRESSURE_PLATE_ADDITIONS = create("button_and_pressure_plate_additions");

    public static TagKey<Item> create(String name) {
        TagKey<Item> key = TagKey.create(Registries.ITEM, Constants.id(name));
        ITEM_TAGS.add(key);
        return key;
    }
    public static TagKey<Item> createCommon(String name) {
        TagKey<Item> key = TagKey.create(Registries.ITEM,  Identifier.fromNamespaceAndPath("c", name));
        ITEM_TAGS.add(key);
        return key;
    }

    public static Iterable<TagKey<Item>> allItemTags() {
        return Collections.unmodifiableList(ITEM_TAGS);
    }

}

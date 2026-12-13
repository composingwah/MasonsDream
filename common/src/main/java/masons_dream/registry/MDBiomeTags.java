package masons_dream.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import masons_dream.Constants;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MDBiomeTags {
    private MDBiomeTags() {
    }

    private static final List<TagKey<Biome>> BIOME_TAGS = new ArrayList<>();

    public static final TagKey<Biome> OVERWORLD_BIOMES = create("overworld_biomes");
    public static final TagKey<Biome> BIOME_STAFF_WHITELIST = create("biome_staff_whitelist");

    public static final TagKey<Biome> GENERATES_CALCITE_MALACHITE_VEINS = create("generates_calcite_malachite_veins");
    public static final TagKey<Biome> GENERATES_DRIPSTONE_MALACHITE = create("generates_dripstone_malachite");
    public static final TagKey<Biome> GENERATES_CALCITE_COAL_VEINS = create("generates_calcite_coal_veins");
    public static final TagKey<Biome> GENERATES_DRIPSTONE_VEINS = create("generates_dripstone_veins");

    public static final TagKey<Biome> GENERATES_MOSSY_STONES = create("generates_mossy_stones");
    public static final TagKey<Biome> GENERATES_LUSH_MOSSY_STONES = create("generates_lush_mossy_stones");

    public static final TagKey<Biome> GENERATES_CAVE_DIRT = create("generates_cave_dirt");
    public static final TagKey<Biome> GENERATES_CAVE_GRAVEL = create("generates_cave_gravel");
    public static final TagKey<Biome> GENERATES_CAVE_MUD = create("generates_cave_mud");
    public static final TagKey<Biome> GENERATES_CAVE_COARSE_DIRT = create("generates_cave_coarse_dirt");
    public static final TagKey<Biome> NO_CUSTOM_CAVE_FLOOR = create("no_custom_cave_floor");

    public static final TagKey<Biome> STONY_CLIFFS_BLACKLIST = create("stony_cliffs_blacklist");
    public static final TagKey<Biome> STONY_CLIFFS_WHITELIST = create("stony_cliffs_whitelist");

    public static final TagKey<Biome> HAS_ICEBERGS = create("has_icebergs");
    public static final TagKey<Biome> GENERATES_PACKED_SNOW = create("generates_packed_snow");
    public static final TagKey<Biome> SPARSE_PACKED_SNOW = create("sparse_packed_snow");

    public static final TagKey<Biome> GENERATES_CITRINE_GEODES = create("generates_citrine_geodes");
    public static final TagKey<Biome> GENERATES_EMERALD_GEODES = create("generates_emerald_geodes");
    public static final TagKey<Biome> GENERATES_PRISMARINE_GEODES = create("generates_prismarine_geodes");
    public static final TagKey<Biome> GENERATES_EXPOSED_PRISMARINE_GEODES = create("generates_exposed_prismarine_geodes");

    public static TagKey<Biome> create(String name) {
        TagKey<Biome> key = TagKey.create(Registries.BIOME, Constants.id(name));
        BIOME_TAGS.add(key);
        return key;
    }

    @SuppressWarnings("unused")
    public static TagKey<Biome> createCommon(String name) {
        TagKey<Biome> key = TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("c", name));
        BIOME_TAGS.add(key);
        return key;
    }

    public static Iterable<TagKey<Biome>> allBiomeTags() {
        return Collections.unmodifiableList(BIOME_TAGS);
    }
}

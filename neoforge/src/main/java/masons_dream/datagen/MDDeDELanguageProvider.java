package masons_dream.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import masons_dream.Constants;
import masons_dream.registry.MDItems;
import masons_dream.registry.MDCreativeTabs;
import masons_dream.services.NeoForgeRegistryHelper;

@SuppressWarnings("SpellCheckingInspection")
public class MDDeDELanguageProvider extends LanguageProvider {
    public MDDeDELanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "de_de");
    }

    public static Boolean isFeminine(String string) {
        return string.endsWith("stufe")
                || string.endsWith("treppe")
                || string.endsWith("mauer")
                || string.endsWith("tür")
                || string.endsWith("druckplatte")
                || string.endsWith("säule")
                || string.endsWith("scheibe")
                || string.endsWith("lampe")
                || string.endsWith("kreide")
                || string.endsWith("knospe")
                || string.endsWith("scherbe");
    }

    public static Boolean isNeutrum(String string) {
        return string.endsWith("zauntor")
                || string.endsWith("gitter")
                || string.endsWith("mosaik");
    }

    public static Boolean isPlural(String string) {
        if (isFeminine(string) || isNeutrum(string)) {
            return false;
        } else return string.endsWith("ziegel")
                || string.endsWith("fliesen");
    }

    public static Boolean isAdverb(String string) {
        return string.contains("leuchtend");
    }

    protected Iterable<Block> getKnownBlocks() { // gets every new block from Masons Dream
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry ->(Block) entry.value())
                .toList();
    }

    protected Iterable<Item> getKnownItems() { // gets every new item from Masons Dream
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    @SuppressWarnings("UnusedAssignment")
    public static String translateString(String input) { // Translates the input to a reasonable output bit by bit
        String replaced = input.replace('_', ' ');
        String reformatted = "";
        String translatedType = "";
        String translatedVariant = "";
        String translatedMaterial = "";
        String translatedQualifier = "";
        String translated = "";
        String fixed = "";

        if (replaced.contains("item")) {
            reformatted = replaced.replace("item.masons dream.", "");
        } else if (replaced.contains("block")) {
            reformatted = replaced.replace("block.masons dream.", "");
        } else {
            reformatted = replaced;
        }

        if (reformatted.contains("wall")) {
            translatedType = reformatted.replace(" wall", "mauer");
        } else if (reformatted.contains("slab")) {
            translatedType = reformatted.replace(" slab", "stufe");
        } else if (reformatted.contains("stairs")) {
            translatedType = reformatted.replace(" stairs", "treppe");
        } else if (reformatted.contains("button")) {
            translatedType = reformatted.replace(" button", "knopf");
        } else if (reformatted.contains("pressure plate")) {
            translatedType = reformatted.replace(" pressure plate", "druckplatte");
        } else if (reformatted.contains("trapdoor")) {
            translatedType = reformatted.replace(" trapdoor", "falltür");
        } else if (reformatted.contains("door")) {
            translatedType = reformatted.replace(" door", "tür");
        } else if (reformatted.contains("fence gate")) {
            translatedType = reformatted.replace(" fence gate", "zauntor");
        } else if (reformatted.contains("fence")) {
            translatedType = reformatted.replace(" fence", "zaun");
        } else if (reformatted.contains("block")) {
            translatedType = reformatted.replace(" block", "block");
        } else if (reformatted.contains("pillar")) {
            translatedType = reformatted.replace(" pillar", "säule");
        } else if (reformatted.contains("ore")) {
            translatedType = reformatted.replace(" ore", "erz");
        } else {
            translatedType = reformatted;
        }

        if (translatedType.contains("cobbled ")) {
            translatedVariant = translatedType.replace("cobbled ", "bruch");
        } else if (translatedType.contains("cobble")) {
            translatedVariant = translatedType.replace("cobble", "bruch");
        } else if (translatedType.contains(" adorned bricks")) {
            translatedVariant = translatedType.replace(" adorned bricks", "verzierte ziegel");
        } else if (translatedType.contains(" adorned brick")) {
            translatedVariant = translatedType.replace(" adorned brick", "verzierte ziegel");
        } else if (translatedType.contains(" bricks") && !translatedType.contains(" brickstufe")) {
            translatedVariant = translatedType.replace(" bricks", "ziegel");
        } else if (translatedType.contains(" brick")) {
            translatedVariant = translatedType.replace(" brick", "ziegel");
        } else if (translatedType.contains("bricks") && !translatedType.contains(" brickstufe")) {
            translatedVariant = translatedType.replace("bricks", "ziegelsteine");
        } else if (translatedType.contains("brick")) {
            translatedVariant = translatedType.replace("brick", "ziegelstein");
        } else if (translatedType.contains(" tiles") && !translatedType.contains("stufe")) {
            translatedVariant = translatedType.replace(" tiles", "fliesen");
        } else if (translatedType.contains(" tile")) {
            translatedVariant = translatedType.replace(" tile", "fliesen");
        } else if (translatedType.contains(" mosaic")) {
            translatedVariant = translatedType.replace(" mosaic", "mosaik");
        } else {
            translatedVariant = translatedType;
        }

        if (translatedVariant.contains("citrine")) {
            if (translatedVariant.contains("budding citrine")) {
                translatedMaterial = translatedVariant.replace("budding citrine", "Citrinknospenblock");
            } else if (translatedVariant.contains("citrine bud")) {
                translatedMaterial = translatedVariant.replace("citrine bud", "citrinknospe");
            } else if (translatedVariant.contains("citrine cluster")) {
                translatedMaterial = translatedVariant.replace("citrine cluster", "citrinhaufen");
            } else if (translatedVariant.contains("citrine shard")) {
                translatedMaterial = translatedVariant.replace("citrine shard", "citrinscherbe");
            } else {
                translatedMaterial = translatedVariant.replace("citrine", "citrin");
            }
        } else if (translatedVariant.contains("raw gold")) {
            translatedMaterial = translatedVariant.replace("raw gold", "rohgold");
        } else if (translatedVariant.contains("gold")) {
            translatedMaterial = translatedVariant;
        } else if (translatedVariant.contains("raw copper")) {
            translatedMaterial = translatedVariant.replace("raw copper", "rohkupfer");
        } else if (translatedVariant.contains("copper")) {
            translatedMaterial = translatedVariant.replace("copper", "kupfer");
        } else if (translatedVariant.contains("raw iron")) {
            translatedMaterial = translatedVariant.replace("raw iron", "roheisen");
        } else if (translatedVariant.contains("iron")) {
            translatedMaterial = translatedVariant.replace("iron", "eisen");
        } else if (translatedVariant.contains("raw emerald")) {
            translatedMaterial = translatedVariant.replace("raw emerald", "rohsmaragd");
        } else if (translatedVariant.contains("emerald")) {
            if (translatedVariant.contains("budding emerald")) {
                translatedMaterial = translatedVariant.replace("budding emerald", "smaragdknospenblock");
            } else if (translatedVariant.contains("emerald bud")) {
                translatedMaterial = translatedVariant.replace("emerald bud", "smaragdknospe");
            } else if (translatedVariant.contains("emerald cluster")) {
                translatedMaterial = translatedVariant.replace("emerald cluster", "smaragdhaufen");
            } else {
                translatedMaterial = translatedVariant.replace("emerald", "smaragd");
            }
        } else if (translatedVariant.contains("diamond")) {
            translatedMaterial = translatedVariant.replace("diamond", "diamant");
        } else if (translatedVariant.contains("glowstone")) {
            translatedMaterial = translatedVariant.replace("glowstone", "leuchtstein");
        } else if (translatedVariant.contains("bone")) {
            translatedMaterial = translatedVariant.replace("bone", "knochen");
        } else if (translatedVariant.contains("crying obsidian")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("crying obsidian", "weinende obsidian");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("crying obsidian", "weinendes obsidian");
            } else {
                translatedMaterial = translatedVariant.replace("crying obsidian", "weinender obsidian");
            }
        } else if (translatedVariant.contains("coal")) {
            if (translatedVariant.contains("coalerz")) {
                translatedMaterial = translatedVariant.replace("coalerz", "steinkohle");
            } else {
                translatedMaterial = translatedVariant.replace("coal", "kohle");
            }
        } else if (translatedVariant.contains("packed snow")) {
            translatedMaterial = translatedVariant.replace("packed snow", "firn");
        } else if (translatedVariant.contains("snow")) {
            translatedMaterial = translatedVariant.replace("snow", "schnee");
        } else if (translatedVariant.contains("blue ice")) {
            translatedMaterial = translatedVariant.replace("blue ice", "blaueis");
        } else if (translatedVariant.contains("packed ice")) {
            translatedMaterial = translatedVariant.replace("packed ice", "packeis");
        } else if (translatedVariant.contains("redstone") && !translatedVariant.contains("lamp")) {
            translatedMaterial = translatedVariant.replace("redstone", "redstone -");
        } else if (translatedVariant.contains("lapis")) {
            translatedMaterial = translatedVariant.replace("lapis", "lapislazuli");
        } else if (translatedVariant.contains("malachite")) {
            translatedMaterial = translatedVariant.replace("malachite", "malachit");
        } else if (translatedVariant.contains("rose quartz")) {
            translatedMaterial = translatedVariant.replace("rose quartz", "rosenquarz");
        } else if (translatedVariant.contains("quartz")) {
            translatedMaterial = translatedVariant.replace("quartz", "quarz");
        } else if (translatedVariant.contains("red nether")) {
            translatedMaterial = translatedVariant.replace("red nether", "rote nether");
        } else if (translatedVariant.contains("resin")) {
            translatedMaterial = translatedVariant.replace("resin", "harz");
        } else if (translatedVariant.contains("dark prismarine")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("dark prismarine", "dunkle prismarin");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("dark prismarine", "dunkles prismarin");
            } else {
                translatedMaterial = translatedVariant.replace("dark prismarinen", "dunkler prismarin");
            }
        } else if (translatedVariant.contains("prismarine crystal")) {
            if (translatedVariant.contains("budding prismarine crystal")) {
                translatedMaterial = translatedVariant.replace("budding prismarine crystal", "prismarinkristallknospenblock");
            } else if (translatedVariant.contains("prismarine crystal bud")) {
                translatedMaterial = translatedVariant.replace("prismarine crystal bud", "prismarinkristallknospe");
            } else if (translatedVariant.contains("prismarine crystal cluster")) {
                translatedMaterial = translatedVariant.replace("prismarine crystal cluster", "prismarinkristallhaufen");
            } else {
                translatedMaterial = translatedVariant.replace("prismarine crystal", "prismarinkristall");
            }
        } else if (translatedVariant.contains("prismarine")) {
            translatedMaterial = translatedVariant.replace("prismarine", "prismarin");
        } else if (translatedVariant.contains("soul sandstone")) {
            translatedMaterial = translatedVariant.replace("soul sandstone", "seelensandstein");
        } else if (translatedVariant.contains("red sandstone")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("red sandstone", "rote sandstein");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("red sandstone", "rotes sandstein");
            } else {
                translatedMaterial = translatedVariant.replace("red sandstone", "roter sandstein");
            }
        } else if (translatedVariant.contains("black sandstone")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("black sandstone", "schwarze sandstein");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("black sandstone", "schwarzes sandstein");
            } else {
                translatedMaterial = translatedVariant.replace("black sandstone", "schwarzer sandstein");
            }
        } else if (translatedVariant.contains("orange sandstone")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("orange sandstone", "orangene sandstein");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("orange sandstone", "orangenes sandstein");
            } else {
                translatedMaterial = translatedVariant.replace("orange sandstone", "orangener sandstein");
            }
        } else if (translatedVariant.contains("white sandstone")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("white sandstone", "weiße sandstein");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("white sandstone", "weißes sandstein");
            } else {
                translatedMaterial = translatedVariant.replace("white sandstone", "weißer sandstein");
            }
        } else if (translatedVariant.contains("pink sandstone")) {
                translatedMaterial = translatedVariant.replace("pink sandstone", "rosa sandstein");
        } else if (translatedVariant.contains("sandstone")) {
            translatedMaterial = translatedVariant.replace("sandstone", "sandstein");
        } else if (translatedVariant.contains("sphalerite")) {
            translatedMaterial = translatedVariant.replace("sphalerite", "sphalerit");
        } else if (translatedVariant.contains("orpiment")) {
            translatedMaterial = translatedVariant.replace("orpiment", "auripigment");
        } else if (translatedVariant.contains("fired mud")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("fired mud", "gebrannte schlamm");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("fired mud", "gebranntes schlamm");
            } else {
                translatedMaterial = translatedVariant.replace("fired mud", "gebrannter schlamm");
            }
        } else if (translatedVariant.contains("packed mud")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("packed mud", "feste schlamm");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("packed mud", "festes schlamm");
            } else {
                translatedMaterial = translatedVariant.replace("packed mud", "fester schlamm");
            }
        } else if (translatedVariant.contains("mud")) {
            translatedMaterial = translatedVariant.replace("mud", "schlamm");
        } else if (translatedVariant.contains("end stone")) {
            translatedMaterial = translatedVariant.replace("end stone", "endstein");
        } else if (translatedVariant.contains("calcite")) {
            translatedMaterial = translatedVariant.replace("calcite", "kalzit");
        } else if (translatedVariant.contains("dripstone")) {
            translatedMaterial = translatedVariant.replace("dripstone", "tropfstein");
        } else if (translatedVariant.contains("andesite")) {
            translatedMaterial = translatedVariant.replace("andesite", "andesit");
        } else if (translatedVariant.contains("diorite")) {
            translatedMaterial = translatedVariant.replace("diorite", "diorit");
        } else if (translatedVariant.contains("granite")) {
            translatedMaterial = translatedVariant.replace("granite", "granit");
        } else if (translatedVariant.contains("tuff")) {
            translatedMaterial = translatedVariant.replace("tuff", "tuffstein");
        } else if (translatedVariant.contains("gilded blackstone")) {
            if (isFeminine(translatedVariant) || isPlural(translatedVariant)) {
                translatedMaterial = translatedVariant.replace("gilded blackstone", "golddurchzogene schwarzstein");
            } else if (isNeutrum(translatedVariant)){
                translatedMaterial = translatedVariant.replace("gilded blackstone", "golddurchzogenes schwarzstein");
            } else {
                translatedMaterial = translatedVariant.replace("gilded blackstone", "golddurchzogener schwarzstein");
            }
        } else if (translatedVariant.contains("blackstone")) {
            translatedMaterial = translatedVariant.replace("blackstone", "schwarzstein");
        } else if (translatedVariant.contains("deepslate")) {
                translatedMaterial = translatedVariant.replace("deepslate", "tiefenschiefer");
        } else if (translatedVariant.contains("stone") && !translatedVariant.contains("redstone")) {
            translatedMaterial = translatedVariant.replace("stone", "stein");
        } else if (translatedVariant.contains("wool")) {
            translatedMaterial = translatedVariant.replace("wool", "woll");
        } else if (translatedVariant.contains("concrete")) {
            translatedMaterial = translatedVariant.replace("concrete", "beton");
        } else if (translatedVariant.contains("glazed terracotta")) {
            translatedMaterial = translatedVariant.replace("glazed terracotta", "glasierte Keramik");
        } else if (translatedVariant.contains("terracotta")) {
            translatedMaterial = translatedVariant.replace("terracotta", "keramik");
        } else if (translatedVariant.contains("glass pane")) {
            translatedMaterial = translatedVariant.replace("glass pane", "glasscheibe");
        } else if (translatedVariant.contains("glass")) {
            translatedMaterial = translatedVariant.replace("glass", "glas");
        } else if (translatedVariant.contains("lamp")) {
            if (translatedVariant.endsWith("lamp")) {
                translatedMaterial = translatedVariant.replace("lamp", "lampe");
            } else if (translatedVariant.contains("redstone lamp")) {
                translatedMaterial = translatedVariant.replace("redstone lamp", "redstone -lampen");
            } else {
                translatedMaterial = translatedVariant.replace("lamp", "lampen");
            }
        } else if (translatedVariant.contains("chalk")) {
            translatedMaterial = translatedVariant.replace("chalk", "kreide");
        } else if (translatedVariant.contains("argillite")) {
            translatedMaterial = translatedVariant.replace("argillite", "argillit");
        } else if (translatedVariant.contains("sulfur")) {
            translatedMaterial = translatedVariant.replace("sulfur", "schwefel");
        } else if (translatedVariant.contains("cinnabar")) {
            translatedMaterial = translatedVariant.replace("cinnabar", "zinnober");
        } else if (translatedVariant.contains("travertine")) {
            translatedMaterial = translatedVariant.replace("travertine", "kalktuff");
        } else if (translatedVariant.contains("chert")) {
            translatedMaterial = translatedVariant.replace("chert", "hornstein");
        } else if (translatedVariant.contains("glowing rod")) {
            translatedMaterial = translatedVariant.replace("glowing rod", "leuchtender stab");
        } else {
            translatedMaterial = translatedVariant;
        }

        if (translatedMaterial.contains("mossy")) {
            if (translatedMaterial.contains("smooth")) {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("mossy smooth", "glatte bemooste");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("mossy smooth", "glattes bemoostes");
                } else {
                    translatedQualifier = translatedMaterial.replace("mossy smooth", "glatter bemooster");
                }
            } else if (translatedMaterial.contains("cut")) {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("mossy cut", "geschnittene bemooste");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("mossy cut", "geschnittenes bemoostes");
                } else {
                    translatedQualifier = translatedMaterial.replace("mossy cut", "geschnittener bemooster");
                }
            } else if (translatedMaterial.contains("polished")) {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("mossy polished", "polierte bemooste");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("mossy polished", "poliertes bemoostes");
                } else {
                    translatedQualifier = translatedMaterial.replace("mossy polished", "polierter bemooster");
                }
            } else {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("mossy", "bemooste");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("mossy", "bemoostes");
                } else {
                    translatedQualifier = translatedMaterial.replace("mossy", "bemooster");
                }
            }
        } else if (translatedMaterial.contains("cracked")) {
            if (translatedMaterial.contains("smooth")) {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("cracked smooth", "glatte rissige");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("cracked smooth", "glattes rissiges");
                } else {
                    translatedQualifier = translatedMaterial.replace("cracked smooth", "glatter rissiger");
                }
            } else if (translatedMaterial.contains("cut")) {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("cracked cut", "geschnittene rissige");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("cracked cut", "geschnittenes rissiges");
                } else {
                    translatedQualifier = translatedMaterial.replace("cracked cut", "geschnittener rissiger");
                }
            } else if (translatedMaterial.contains("polished")) {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("cracked polished", "polierte rissige");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("cracked polished", "poliertes rissiges");
                } else {
                    translatedQualifier = translatedMaterial.replace("cracked polished", "polierter rissiger");
                }
            } else {
                if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                    translatedQualifier = translatedMaterial.replace("cracked", "rissige");
                } else if (isNeutrum(translatedMaterial)){
                    translatedQualifier = translatedMaterial.replace("cracked", "rissiges");
                } else {
                    translatedQualifier = translatedMaterial.replace("cracked", "rissiger");
                }
            }
        } else if (translatedMaterial.contains("smooth")) {
            if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                translatedQualifier = translatedMaterial.replace("smooth", "glatte");
            } else if (isNeutrum(translatedMaterial)){
                translatedQualifier = translatedMaterial.replace("smooth", "glattes");
            } else {
                translatedQualifier = translatedMaterial.replace("smooth", "glatter");
            }
        } else if (translatedMaterial.contains("cut")) {
            if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                translatedQualifier = translatedMaterial.replace("cut", "geschnittene");
            } else if (isNeutrum(translatedMaterial)){
                translatedQualifier = translatedMaterial.replace("cut", "geschnittenes");
            } else {
                translatedQualifier = translatedMaterial.replace("cut", "geschnittener");
            }
        } else if (translatedMaterial.contains("polished")) {
            if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                translatedQualifier = translatedMaterial.replace("polished", "polierte");
            } else if (isNeutrum(translatedMaterial)){
                translatedQualifier = translatedMaterial.replace("polished", "poliertes");
            } else {
                translatedQualifier = translatedMaterial.replace("polished", "polierter");
            }
        } else if (translatedMaterial.contains("erz") || translatedMaterial.contains("steinkohle")) {
            if (translatedMaterial.contains("deepslate ")) {
                translatedQualifier = translatedMaterial.replace("deepslate ", "tiefenschiefer -");
            } else if (translatedMaterial.contains("tuff ")) {
                translatedQualifier = translatedMaterial.replace("tuff ", "tuff -");
            } else if (translatedMaterial.contains("granite ")) {
                translatedQualifier = translatedMaterial.replace("granite ", "granit -");
            } else if (translatedMaterial.contains("diorite ")) {
                translatedQualifier = translatedMaterial.replace("diorite ", "diorit -");
            } else if (translatedMaterial.contains("andesite ")) {
                translatedQualifier = translatedMaterial.replace("andesite ", "andesit -");
            } else if (translatedMaterial.contains("dripstone ")) {
                translatedQualifier = translatedMaterial.replace("dripstone ", "tropfstein -");
            } else if (translatedMaterial.contains("calcite ")) {
                translatedQualifier = translatedMaterial.replace("calcite ", "kalzit -");
            } else if (translatedMaterial.contains("chalk ")) {
                translatedQualifier = translatedMaterial.replace("chalk ", "kreide -");
            } else if (translatedMaterial.contains("argillite ")) {
                translatedQualifier = translatedMaterial.replace("argillite ", "argillit -");
            } else if (translatedMaterial.contains("travertine ")) {
                translatedQualifier = translatedMaterial.replace("travertine ", "kalktuff -");
            } else if (translatedMaterial.contains("chert ")) {
                translatedQualifier = translatedMaterial.replace("chert ", "hornstein -");
            } else {
                translatedQualifier = translatedMaterial;
            }
        } else if (translatedMaterial.contains("horizontal")) {
            if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                translatedQualifier = translatedMaterial.replace("horizontal", "horizontale");
            } else if (isNeutrum(translatedMaterial)){
                translatedQualifier = translatedMaterial.replace("horizontal", "horizontales");
            } else {
                translatedQualifier = translatedMaterial.replace("horizontal", "horizontaler");
            }
        } else if (translatedMaterial.contains("pride")) {
            if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                translatedQualifier = translatedMaterial.replace("pride", "bunte ");
            } else if (isNeutrum(translatedMaterial)){
                translatedQualifier = translatedMaterial.replace("pride", "buntes ");
            } else {
                translatedQualifier = translatedMaterial.replace("pride", "bunter ");
            }
        } else if (translatedMaterial.contains("hardened")) {
            if (isFeminine(translatedMaterial) || isPlural(translatedMaterial)) {
                translatedQualifier = translatedMaterial.replace("hardened", "gehärtete");
            } else if (isNeutrum(translatedMaterial)){
                translatedQualifier = translatedMaterial.replace("hardened", "gehärtetes");
            } else {
                translatedQualifier = translatedMaterial.replace("hardened", "gehärteter");
            }
        } else {
            translatedQualifier = translatedMaterial;
        }

        if (translatedQualifier.contains("cracked")) {
            if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("cracked", "rissige");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("cracked", "rissiges");
            } else {
                translated = translatedQualifier.replace("cracked", "rissiger");
            }
        } else if (translatedQualifier.contains("chiseled")) {
            if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("chiseled", "gemeißelte");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("chiseled", "gemeißeltes");
            } else {
                translated = translatedQualifier.replace("chiseled", "gemeißelter");
            }
        } else if (translatedQualifier.contains("white ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("white", "weiß");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("white", "weiße");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("white", "weißes");
            } else {
                translated = translatedQualifier.replace("white", "weißer");
            }
        } else if (translatedQualifier.contains("light gray ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("light gray", "hellgrau");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("light gray", "hellgraue");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("light gray", "hellgraues");
            } else {
                translated = translatedQualifier.replace("light gray", "hellgrauer");
            }
        } else if (translatedQualifier.contains("gray ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("gray", "grau");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("gray", "graue");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("gray", "graues");
            } else {
                translated = translatedQualifier.replace("gray", "grauer");
            }
        } else if (translatedQualifier.contains("black ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("black", "schwarz");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("black", "schwarze");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("black", "schwarzes");
            } else {
                translated = translatedQualifier.replace("black", "schwarzer");
            }
        } else if (translatedQualifier.contains("brown ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("brown", "braun");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("brown", "braune");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("brown", "braunes");
            } else {
                translated = translatedQualifier.replace("brown", "brauner");
            }
        } else if (translatedQualifier.contains("red ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("red", "rot");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("red", "rote");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("red", "rotes");
            } else {
                translated = translatedQualifier.replace("red", "roter");
            }
        } else if (translatedQualifier.contains("orange ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier;
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier;
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("orange", "oranges");
            } else {
                translated = translatedQualifier.replace("orange", "oranger");
            }
        } else if (translatedQualifier.contains("yellow ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("yellow", "gelb");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("yellow", "gelbe");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("yellow", "gelbes");
            } else {
                translated = translatedQualifier.replace("yellow", "gelber");
            }
        } else if (translatedQualifier.contains("lime ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("lime", "hellgrün");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("lime", "hellgrüne");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("lime", "hellgrünes");
            } else {
                translated = translatedQualifier.replace("lime", "hellgrüner");
            }
        } else if (translatedQualifier.contains("green ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("green", "grün");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("green", "grüne");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("green", "grünes");
            } else {
                translated = translatedQualifier.replace("green", "grüner");
            }
        } else if (translatedQualifier.contains("cyan ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("cyan", "türkis");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("cyan", "türkise");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("cyan", "türkises");
            } else {
                translated = translatedQualifier.replace("cyan", "türkiser");
            }
        } else if (translatedQualifier.contains("light blue ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("light blue", "hellblau");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("light blue", "hellblaue");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("light blue", "hellblaues");
            } else {
                translated = translatedQualifier.replace("light blue", "hellblauer");
            }
        } else if (translatedQualifier.contains("blue ")) {
            if (isAdverb(translatedQualifier)){
                translated = translatedQualifier.replace("blue", "blau");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("blue", "blaue");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("blue", "blaues");
            } else {
                translated = translatedQualifier.replace("blue", "blauer");
            }
        } else if (translatedQualifier.contains("purple ")) {
            if (isAdverb(translatedQualifier)) {
                translated = translatedQualifier.replace("purple", "violett");
            } else if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("purple", "violette");
            } else if (isNeutrum(translatedQualifier)) {
                translated = translatedQualifier.replace("purple", "violettes");
            } else {
                translated = translatedQualifier.replace("purple", "violetter");
            }
        } else if (translatedQualifier.contains("magenta ")) {
                translated = translatedQualifier;
        } else if (translatedQualifier.contains("pink ")) {
                translated = translatedQualifier.replace("pink", "rosa");
        } else if (translatedQualifier.contains("small")) {
            if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("small", "kleine");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("small", "kleines");
            } else {
                translated = translatedQualifier.replace("small", "kleiner");
            }
        } else if (translatedQualifier.contains("medium")) {
            if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("medium", "mittlere");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("medium", "mittleres");
            } else {
                translated = translatedQualifier.replace("medium", "mittlerer");
            }
        } else if (translatedQualifier.contains("large")) {
            if (isFeminine(translatedQualifier) || isPlural(translatedQualifier)) {
                translated = translatedQualifier.replace("large", "große");
            } else if (isNeutrum(translatedQualifier)){
                translated = translatedQualifier.replace("large", "großes");
            } else {
                translated = translatedQualifier.replace("large", "großer");
            }
        } else {
            translated = translatedQualifier;
        }

        if (translated.contains("- ")) {
            fixed = translated.replace("- ", "-");
        } else {
            fixed = translated;
        }

        String[] words = fixed.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                if (word.startsWith("-")) {
                    if (word.length() < 2) {
                        Constants.LOG.warn("MDDeDELanguageProvider somehow produced an invalid word: {}", fixed);
                        result.append(word);
                    } else {
                        result.append("-")
                                .append(Character.toUpperCase(word.charAt(1)))
                                .append(word.substring(2));
                    }
                } else {
                    result.append(" ").append(Character.toUpperCase(word.charAt(0)))
                            .append(word.substring(1));
                }
            }
        }

        return result.toString().trim();
    }

    @SuppressWarnings("SameParameterValue")
    private void add (Component component, String value) {
        if (component.getContents() instanceof TranslatableContents translatableContents) {

            add(translatableContents.getKey(), value);
        }
    }


    @Override
    protected void addTranslations() { // Provides reasonable translations vor every new Block and Item
        getKnownBlocks().forEach(
                block -> this.add(block, translateString(block.getDescriptionId()))
        );
        getKnownItems().forEach(
                item -> {
                    if (item.getDescriptionId().contains("biome")) {
                        if (item == MDItems.BIOME_CRYSTAL.get()) this.add(item, "Biomkristall");
                        if (item == MDItems.POWDERED_BIOME_CATALYST.get()) this.add(item, "Biomkatalysatorpulver");
                        if (item == MDItems.BIOME_CATALYST.get()) this.add(item, "Biomkatalysator");
                        if (item == MDItems.BASIC_BIOME_STAFF_BASE.get()) this.add(item, "Einfacher Biomwandlergriff");
                        if (item == MDItems.ADVANCED_BIOME_STAFF_BASE.get()) this.add(item, "Fortgeschrittener Biomwandlergriff");
                        if (item == MDItems.GREATER_BIOME_STAFF_BASE.get()) this.add(item, "Mächtiger Biomwandlergriff");
                        if (item == MDItems.BASIC_BIOME_STAFF.get()) this.add(item, "Einfacher Biomwandler");
                        if (item == MDItems.ADVANCED_BIOME_STAFF.get()) this.add(item, "Fortgeschrittener Biomwandler");
                        if (item == MDItems.GREATER_BIOME_STAFF.get()) this.add(item, "Mächtiger Biomwandler");
                        if (item == MDItems.LEGENDARY_BIOME_STAFF.get()) this.add(item, "Legendärer Biomwandler");
                    } else {
                        this.add(item, translateString(item.getDescriptionId()));
                    }
                }
        );

        add(MDCreativeTabs.MASONS_DREAM_TAB.get().getDisplayName(), Constants.MOD_NAME);


        add("masons_dream.biomeStaff.biomeStaffDisabled", "Der Biomwandler ist aktuell funktionslos");
        add("masons_dream.biomeStaff.hoverTextStart", "Gespeichertes Biom: ");
        add("masons_dream.biomestaff.hoverTextRadius", "Aktueller Radius:");
        add("masons_dream.biomeStaff.topToBottomEnabled", "Ändert das Biom in kompletter Säule");
        add("masons_dream.biomeStaff.wrongBiome", "Der Biomwandler funktioniert nur in der Oberwelt");
        add("masons_dream.biomeStaff.sameBiome", "Gespeichertes und aktuelles Biom sind dieselben");
        add("masons_dream.biomeStaff.noBiomeCatalystFound", "Kein Biomkatalysator vorhanden!");
        add("masons_dream.biomeStaffCatalyst.useless", "Ohne Nutzen mit aktueller Modkonfiguration");

        add("masons_dream.masonsDreamConfig", "Konfigurierung für Mason's Dream");
        add("masons_dream.masonsDreamConfig.biomeStaffRangeMultiplier", "Biomstabreichweitenfaktor");
        add("masons_dream.masonsDreamConfig.biomeStaffRangeMultiplier.desc", "Modifiziert den Radius des Biomstabs");
        add("masons_dream.masonsDreamConfig.biomeStaffRestrictedToOverworld", "Nur Oberwelt");
        add("masons_dream.masonsDreamConfig.biomeStaffRestrictedToOverworld.desc", "Legt fest, ob der Biomstab nur mit Oberweltbiomen funktionieren soll");
        add("masons_dream.masonsDreamConfig.biomeStaffRequiresCatalyst", "Katalysator benötigt");
        add("masons_dream.masonsDreamConfig.biomeStaffRequiresCatalyst.desc", "Legt fest, ob der Biomkatalysator benötigt wird");

        add("trim_material.masons_dream.malachite", "Rüstungsbesatz Malachit");
        add("trim_material.masons_dream.citrine", "Rüstungsbesatz Citrin");
    }
}

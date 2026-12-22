package masons_dream.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import masons_dream.Constants;
import masons_dream.registry.MDBiomeTags;
import masons_dream.registry.MDBlockTags;
import masons_dream.registry.MDItemTags;
import masons_dream.registry.MDCreativeTabs;
import masons_dream.services.NeoForgeRegistryHelper;

public class MDEnUSLanguageProvider extends LanguageProvider {
    public MDEnUSLanguageProvider(PackOutput output) {
        super(output, Constants.MOD_ID, "en_us");
    }

    protected Iterable<Block> getKnownBlocks() {
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry ->(Block) entry.value())
                .toList();
    }

    protected Iterable<Item> getKnownItems() {
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    @SuppressWarnings("UnusedAssignment")
    public static String formatString(String input) {
        String replaced = input.replace('_', ' ');
        String reformatted = "";
        String readjusted = "";

        if (replaced.startsWith("tag.worldgen.biome.c.")) {
            reformatted = replaced.replace("tag.worldgen.biome.c.", "");
        } else if (replaced.startsWith("tag.worldgen.biome.masons dream.")) {
            reformatted = replaced.replace("tag.worldgen.biome.masons dream.", "");
        } else if (replaced.startsWith("tag.block.c.")) {
            reformatted = replaced.replace("tag.block.c.", "");
        } else if (replaced.startsWith("tag.block.masons dream.")) {
            reformatted = replaced.replace("tag.block.masons dream.", "");
        } else if (replaced.startsWith("tag.item.c.")) {
            reformatted = replaced.replace("tag.item.c.", "");
        } else if (replaced.startsWith("tag.item.masons dream.")) {
            reformatted = replaced.replace("tag.item.masons dream.", "");
        } else if (replaced.startsWith("item.masons dream.")) {
            reformatted = replaced.replace("item.masons dream.", "");
        } else if (replaced.startsWith("block.masons dream.")) {
            reformatted = replaced.replace("block.masons dream.", "");
        } else {
            reformatted = replaced.replace('.', ' ');
        }

        if (reformatted.contains("/")) {
            if (reformatted.contains("cobblestones/")) {
                readjusted = reformatted.replace("cobblestones/", "") + " cobblestones";
            } else if (reformatted.contains("sandstone/")) {
                if (reformatted.contains("sandstone/soul")) {
                    readjusted = reformatted.replace("sandstone/soul", "soul sandstone");
                } else if (reformatted.contains("sandstone/red")) {
                    readjusted = reformatted.replace("sandstone/red", "red sandstone");
                } else if (reformatted.contains("sandstone_uncolored")) {
                    readjusted = reformatted.replace("sandstone/uncolored", "uncolored sandstone");
                } else {
                    readjusted = reformatted.replace("/", " ");
                }
            } else if (reformatted.contains("ores/")) {
                readjusted = reformatted.replace("ores/", "") + " ores";
            } else if (reformatted.contains("ground/")) {
                readjusted = reformatted.replace("ground/", "");
            } else if (reformatted.contains("gems/")) {
                readjusted = reformatted.replace("gems/", "") + " gems";
            }
        } else if (reformatted.contains("blacklist")) {
            readjusted = "blacklisted for " + reformatted.replace(" blacklist", "");
        } else if (reformatted.contains("whitelist")) {
            readjusted = "whitelisted for " + reformatted.replace(" whitelist", "");
        } else if (reformatted.equals("mossy")) {
            readjusted = "mossy blocks";
        } else if (reformatted.contains("lapis")) {
            readjusted = reformatted.replace("lapis", "lapis lazuli");
        } else if (reformatted.equals("malachite block")) {
            readjusted = "block of malachite";
        } else {
            readjusted = reformatted;
        }

        String[] words = readjusted.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                if (word.equals("of") || word.equals("with")) {
                    result.append(word).append(" ");
                } else {
                    result.append(Character.toUpperCase(word.charAt(0)))
                            .append(word.substring(1))
                            .append(" ");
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
    protected void addTranslations() {
        getKnownBlocks().forEach(
                block -> this.add(block, formatString(block.getDescriptionId()))
        );
        getKnownItems().forEach(
                item -> this.add(item, formatString(item.getDescriptionId()))
        );
        for (TagKey<Biome> biomeTag : MDBiomeTags.allBiomeTags()) {
            add(biomeTag, formatString(biomeTag.location().getPath()));
        }
        for (TagKey<Block> blockTag : MDBlockTags.allBlockTags()) {
            if (blockTag != MDBlockTags.NS_MIRROR_CHERT_ORE_REPLACEABLE) add(blockTag, formatString(blockTag.location().getPath()));
        }
        for (TagKey<Item> itemTag : MDItemTags.allItemTags()) {
            add(itemTag, formatString(itemTag.location().getPath()));
        }

        add(MDCreativeTabs.MASONS_DREAM_TAB.get().getDisplayName(), Constants.MOD_NAME);

        add("masons_dream.biomeStaff.biomeStaffDisabled", "The Biome Staff features are currently disabled");
        add("masons_dream.biomeStaff.hoverTextStart", "Saved biome: ");
        add("masons_dream.biomestaff.hoverTextRadius", "Current radius:");
        add("masons_dream.biomeStaff.topToBottomEnabled", "Works in complete column");
        add("masons_dream.biomeStaff.wrongBiome", "The Biome Staff only works in the Overworld");
        add("masons_dream.biomeStaff.sameBiome", "Saved biome and current biome are the same!");
        add("masons_dream.biomeStaff.noBiomeCatalystFound", "No Biome Catalyst found!");
        add("masons_dream.biomeStaffCatalyst.useless", "Useless with current mod config");

        add("trim_material.masons_dream.malachite", "Malachite Material");
        add("trim_material.masons_dream.citrine", "Citrine Material");
    }
}

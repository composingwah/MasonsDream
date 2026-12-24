package masons_dream.datagen;

import com.google.common.collect.Sets;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.MDItems;
import masons_dream.services.NeoForgeRegistryHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.NonNull;

import java.util.Set;

public final class MDItemClassifications {

    @NonNull
    private static Iterable<Item> getKnownItems() {
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry -> (Item) entry.value())
                .toList();
    }

    public static final Set<Item> coloredBlocksHidden = Sets.newHashSet();
    public static final Set<Item> gemAndResourceBlocksHidden = Sets.newHashSet();
    public static final Set<Item> snowAndIceBlocksHidden = Sets.newHashSet();
    public static final Set<Item> mossyBlocksHidden = Sets.newHashSet();
    public static final Set<Item> fencesAndFenceGatesHidden = Sets.newHashSet();
    public static final Set<Item> buttonsAndPressurePlatesHidden = Sets.newHashSet();

    public static Boolean addedAllItems = false;

    public static boolean isColoredBlock(ItemLike itemLike) {
        if (coloredBlocksHidden.isEmpty()) addToSet();
        return coloredBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isGemOrResourcesBlock(ItemLike itemLike) {
        if (gemAndResourceBlocksHidden.isEmpty()) addToSet();
        return gemAndResourceBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isSnowOrIceBlock(ItemLike itemLike) {
        if (snowAndIceBlocksHidden.isEmpty()) addToSet();
        return snowAndIceBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isMossyBlock(ItemLike itemLike) {
        if (mossyBlocksHidden.isEmpty()) addToSet();
        return mossyBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isFenceOrFenceGate(ItemLike itemLike) {
        if (fencesAndFenceGatesHidden.isEmpty()) addToSet();
        return fencesAndFenceGatesHidden.contains(itemLike.asItem());
    }
    public static boolean isButtonOrPressurePlate(ItemLike itemLike) {
        if (buttonsAndPressurePlatesHidden.isEmpty()) addToSet();
        return buttonsAndPressurePlatesHidden.contains(itemLike.asItem());
    }

    public static void addToSet() {

        if (addedAllItems) return;

        getKnownItems().forEach(
                item -> {

                    String itemName = item.getDescriptionId().replace("item.masons_dream.", "");

                    if (itemName.contains("amethyst")) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("malachite") && !(item.equals(MDItems.MALACHITE)
                            || item.equals(MDBlocks.MALACHITE_BLOCK.item().get())
                            || itemName.contains("ore"))) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("coal") && !itemName.contains("_ore")) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("redstone") && !itemName.contains("_ore") && !itemName.contains("lamp")) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("lapis") && !itemName.contains("_ore")) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("rose_quartz")) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("citrone") && !(item.equals(MDItems.CITRINE_SHARD)
                            || item.equals(MDBlocks.CITRINE_BLOCK.item().get())
                            || item.equals(MDBlocks.BUDDING_CITRINE.item().get())
                            || item.equals(MDBlocks.CITRINE_CLUSTER.item().get())
                            || itemName.contains("citrine_bud"))) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("emerald") && !(itemName.contains("ore")
                            || itemName.contains("emerald_bud")
                            || item.equals(MDBlocks.EMERALD_CLUSTER.item().get())
                            || item.equals(MDBlocks.BUDDING_EMERALD.item().get())
                            || item.equals(MDBlocks.RAW_EMERALD.item().get()))) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("prismarine_crystal") && !(itemName.contains("prismarine_crystal_bud")
                            || item.equals(MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.item().get())
                            || item.equals(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get())
                            || item.equals(MDBlocks.BUDDING_PRISMARINE_CRYSTAL.item().get()))) {
                        gemAndResourceBlocksHidden.add(item);
                    }
                    if (itemName.contains("raw_copper") || itemName.contains("raw_iron") || itemName.contains("raw_gold")) {
                        gemAndResourceBlocksHidden.add(item);
                    }

                    if (itemName.contains("wool")
                            || itemName.contains("concrete")
                            || itemName.contains("terracotta")
                            || itemName.contains("glass")
                            || itemName.contains("kaolin")
                            || itemName.contains("lamp")) {
                        if (itemName.contains("white")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("light_gray")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("gray")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("black")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("brown")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("red")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("orange")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("yellow")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("lime")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("green")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("cyan")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("light_blue")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("blue")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("purple")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("magenta")) {
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("pink")) {
                            coloredBlocksHidden.add(item);
                        }
                    }

                    if (itemName.contains("moss")) {
                        mossyBlocksHidden.add(item);
                    }
                    if (itemName.contains("snow") || itemName.contains("ice")) {
                        snowAndIceBlocksHidden.add(item);
                    }

                    if (itemName.contains("trapdoor")) {
                        fencesAndFenceGatesHidden.add(item);
                    } else if (itemName.contains("door")) {
                        fencesAndFenceGatesHidden.add(item);
                    } else if (itemName.contains("fence_gate")) {
                        fencesAndFenceGatesHidden.add(item);
                    } else if (itemName.contains("fence")) {
                        fencesAndFenceGatesHidden.add(item);
                    } else if (itemName.contains("button")) {
                        buttonsAndPressurePlatesHidden.add(item);
                    } else if (itemName.contains("pressure_plate")) {
                        buttonsAndPressurePlatesHidden.add(item);
                    }
                }
        );

        addedAllItems = true;
    }
}

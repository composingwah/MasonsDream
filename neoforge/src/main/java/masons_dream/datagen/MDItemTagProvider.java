package masons_dream.datagen;

import biomesoplenty.api.item.BOPItems;
import com.google.common.collect.Sets;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jspecify.annotations.NonNull;
import masons_dream.Constants;
import masons_dream.registry.MDItemTags;
import masons_dream.registry.MDItems;
import masons_dream.services.NeoForgeRegistryHelper;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class MDItemTagProvider extends ItemTagsProvider {
    public MDItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }


    private static ResourceKey<Item> key(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
    }

    protected @NonNull Iterable<Item> getKnownItems() { // gets every new item from Masons Dream
        return NeoForgeRegistryHelper.ITEMS.getEntries()
                .stream()
                .map(entry ->(Item) entry.value())
                .toList();
    }

    private static final Set<Item> coloredBlocksHidden = Sets.newHashSet();
    private static final Set<Item> gemAndResourceBlocksHidden = Sets.newHashSet();
    private static final Set<Item> snowAndIceBlocksHidden = Sets.newHashSet();
    private static final Set<Item> mossyBlocksHidden = Sets.newHashSet();
    private static final Set<Item> fencesAndFenceGates = Sets.newHashSet();
    private static final Set<Item> buttonsAndPressurePlates = Sets.newHashSet();

    public static boolean isColoredBlock(ItemLike itemLike) {
        return coloredBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isGemOrResourcesBlock(ItemLike itemLike) {
        return gemAndResourceBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isSnowOrIceBlock(ItemLike itemLike) {
        return snowAndIceBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isMossyBlock(ItemLike itemLike) {
        return mossyBlocksHidden.contains(itemLike.asItem());
    }
    public static boolean isFenceOrFenceGate(ItemLike itemLike) {
        return fencesAndFenceGates.contains(itemLike.asItem());
    }
    public static boolean isButtonOrPressurePlate(ItemLike itemLike) {
        return buttonsAndPressurePlates.contains(itemLike.asItem());
    }

    protected Boolean isStone(String itemName) { // Checks if the item is from a stonelike material
        boolean isStone = false;
        if (itemName.contains("deepslate")
                || itemName.contains("granite")
                || itemName.contains("diorite")
                || itemName.contains("andesite")
                || itemName.contains("calcite")
                || itemName.contains("netherrack")
                || itemName.contains("basalt")
                || itemName.contains("prismarine")
                || itemName.contains("purpur")
                || itemName.contains("quartz")
                || itemName.contains("malachite")
                || itemName.contains("lapis")
                || itemName.contains("ice")
                || itemName.contains("coal")
                || itemName.contains("obsidian")
                || itemName.contains("bone")
                || itemName.contains("amethyst")
                || itemName.contains("citrine")
                || itemName.contains("emerald")
                || itemName.contains("diamond")
                || itemName.contains("iron")
                || itemName.contains("copper")
                || itemName.contains("gold")
                || itemName.contains("stone")
                || itemName.contains("brick")
                || itemName.contains("tiles")
                || itemName.contains("chalk")
                || itemName.contains("argillite")
                || itemName.contains("travertine")
                || itemName.contains("chert")
        ) {
            if (!itemName.contains("snow")
                    && !itemName.contains("glow")) {
                isStone = true;
            }
        }
        return isStone;
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        // provides each item with reasonable tags
        getKnownItems().forEach(
                item -> {

                    String itemName = item.getDescriptionId().replace("item.masons_dream.", "");

                    if (isStone(itemName)) {
                        if (itemName.contains("button")) {
                            tag(BlockItemTags.STONE_BUTTONS.item()).addOptional(key(item));
                        }

                        if (itemName.contains("cobbled")
                                && !itemName.contains("stairs")
                                && !itemName.contains("slab")
                                && !itemName.contains("wall")
                                && !itemName.contains("button")
                                && !itemName.contains("pressure_plate")
                                && !itemName.contains("fence")
                                && !itemName.contains("door")) {
                            tag(Tags.Items.COBBLESTONES).addOptional(key(item));
                            if (itemName.contains("granite"))
                                tag(MDItemTags.COBBLESTONES_GRANITE).addOptional(key(item));
                            else if (itemName.contains("diorite"))
                                tag(MDItemTags.COBBLESTONES_DIORITE).addOptional(key(item));
                            else if (itemName.contains("andesite"))
                                tag(MDItemTags.COBBLESTONES_ANDESITE).addOptional(key(item));
                            else if (itemName.contains("tuff"))
                                tag(MDItemTags.COBBLESTONES_TUFF).addOptional(key(item));
                            else if (itemName.contains("dripstone"))
                                tag(MDItemTags.COBBLESTONES_DRIPSTONE).addOptional(key(item));
                            else if (itemName.contains("calcite"))
                                tag(MDItemTags.COBBLESTONES_CALCITE).addOptional(key(item));
                            else if (itemName.contains("chalk"))
                                tag(MDItemTags.COBBLESTONES_CHALK).addOptional(key(item));
                            else if (itemName.contains("argillite"))
                                tag(MDItemTags.COBBLESTONES_ARGILLITE).addOptional(key(item));
                            else if (itemName.contains("travertine"))
                                tag(MDItemTags.COBBLESTONES_TRAVERTINE).addOptional(key(item));
                            else if (itemName.contains("chert"))
                                tag(MDItemTags.COBBLESTONES_CHERT).addOptional(key(item));
                        }

                        if (!itemName.contains("adorned")
                                && !itemName.contains("budding")
                                && !itemName.contains("cluster")
                                && !itemName.contains("_bud")
                                && !itemName.contains("_ore")
                                && !itemName.contains("lamp")
                                && !itemName.contains("button")
                                && !itemName.contains("pressure_plate")
                                && !itemName.contains("fence")) {
                            if (itemName.contains("slab")) {
                                if (itemName.contains("amethyst")) tag(MDItemTags.AMETHYST_SLABS).addOptional(key(item));
                                else if (itemName.contains("malachite")) tag(MDItemTags.MALACHITE_SLABS).addOptional(key(item));
                                else if (itemName.contains("coal")) tag(MDItemTags.COAL_SLABS).addOptional(key(item));
                                else if (itemName.contains("redstone")) tag(MDItemTags.REDSTONE_SLABS).addOptional(key(item));
                                else if (itemName.contains("lapis")) tag(MDItemTags.LAPIS_SLABS).addOptional(key(item));
                                else if (itemName.contains("rose_quartz")) tag(MDItemTags.ROSE_QUARTZ_SLABS).addOptional(key(item));
                                else if (itemName.contains("quartz")) tag(MDItemTags.QUARTZ_SLABS).addOptional(key(item));
                                else if (itemName.contains("citrine")) tag(MDItemTags.CITRINE_SLABS).addOptional(key(item));
                                else if (itemName.contains("emerald")) tag(MDItemTags.EMERALD_SLABS).addOptional(key(item));
                                else if (itemName.contains("prismarine_crystal")) tag(MDItemTags.PRISMARINE_CRYSTAL_SLABS).addOptional(key(item));
                            } else {
                                if (itemName.contains("amethyst")) tag(MDItemTags.AMETHYST_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("malachite") && !itemName.startsWith("malachite_block")) tag(MDItemTags.MALACHITE_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("coal")) tag(MDItemTags.COAL_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("redstone")) tag(MDItemTags.REDSTONE_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("lapis")) tag(MDItemTags.LAPIS_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("rose_quartz")) tag(MDItemTags.ROSE_QUARTZ_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("quartz")) tag(MDItemTags.QUARTZ_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("citrine")) tag(MDItemTags.CITRINE_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("emerald")) tag(MDItemTags.EMERALD_BLOCKS).addOptional(key(item));
                                else if (itemName.contains("prismarine_crystal")) tag(MDItemTags.PRISMARINE_CRYSTAL_BLOCKS).addOptional(key(item));
                            }

                        }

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
                    }

                    if (itemName.contains("wool")
                            || itemName.contains("concrete")
                            || itemName.contains("terracotta")
                            || itemName.contains("glass")
                            || itemName.contains("kaolin")
                            || itemName.contains("lamp")) {
                        if (itemName.contains("wool"))
                            tag(BlockItemTags.DAMPENS_VIBRATIONS.item()).addOptional(key(item));
                        if (itemName.contains("white")) {
                            tag(Tags.Items.DYED_WHITE).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("light_gray")) {
                            tag(Tags.Items.DYED_LIGHT_GRAY).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("gray")) {
                            tag(Tags.Items.DYED_GRAY).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("black")) {
                            tag(Tags.Items.DYED_BLACK).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("brown")) {
                            tag(Tags.Items.DYED_BROWN).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("red")) {
                            tag(Tags.Items.DYED_RED).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("orange")) {
                            tag(Tags.Items.DYED_ORANGE).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("yellow")) {
                            tag(Tags.Items.DYED_YELLOW).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("lime")) {
                            tag(Tags.Items.DYED_LIME).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("green")) {
                            tag(Tags.Items.DYED_GREEN).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("cyan")) {
                            tag(Tags.Items.DYED_CYAN).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("light_blue")) {
                            tag(Tags.Items.DYED_LIGHT_BLUE).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("blue")) {
                            tag(Tags.Items.DYED_BLUE).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("purple")) {
                            tag(Tags.Items.DYED_PURPLE).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("magenta")) {
                            tag(Tags.Items.DYED_MAGENTA).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                        else if (itemName.contains("pink")) {
                            tag(Tags.Items.DYED_PINK).addOptional(key(item));
                            coloredBlocksHidden.add(item);
                        }
                    }

                    if (itemName.contains("moss")) {
                        mossyBlocksHidden.add(item);
                    }
                    if (itemName.contains("snow") || itemName.contains("ice")) {
                        snowAndIceBlocksHidden.add(item);
                    }

                    if (itemName.contains("slab")) {
                        tag(BlockItemTags.SLABS.item()).addOptional(key(item));
                        if (itemName.contains("lamp")) tag(MDItemTags.LAMP_SLABS).addOptional(key(item));
                        else if (itemName.contains("wool")) tag(MDItemTags.WOOL_SLABS).addOptional(key(item));
                        else if (itemName.contains("sandstone")) {
                            tag(Tags.Items.SANDSTONE_SLABS).addOptional(key(item));
                            if (itemName.contains("red_sandstone"))
                                tag(Tags.Items.SANDSTONE_RED_SLABS).addOptional(key(item));
                            else if (itemName.contains("soul_sandstone"))
                                tag(MDItemTags.SOUL_SANDSTONE_SLABS).addOptional(key(item));
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(Tags.Items.SANDSTONE_UNCOLORED_SLABS).addOptional(key(item));
                        }
                    } else if (itemName.contains("stair")) {
                        tag(BlockItemTags.STAIRS.item()).addOptional(key(item));
                        if (itemName.contains("lamp")) tag(MDItemTags.LAMP_STAIRS).addOptional(key(item));
                        else if (itemName.contains("wool")) tag(MDItemTags.WOOL_STAIRS).addOptional(key(item));
                        else if (itemName.contains("sandstone")) {
                            tag(Tags.Items.SANDSTONE_STAIRS).addOptional(key(item));
                            if (itemName.contains("red_sandstone"))
                                tag(Tags.Items.SANDSTONE_RED_STAIRS).addOptional(key(item));
                            else if (itemName.contains("soul_sandstone"))
                                tag(MDItemTags.SOUL_SANDSTONE_STAIRS).addOptional(key(item));
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(Tags.Items.SANDSTONE_UNCOLORED_STAIRS).addOptional(key(item));
                        }
                    } else if (itemName.contains("wall")) {
                        tag(BlockItemTags.WALLS.item()).addOptional(key(item));
                        if (itemName.contains("sandstone")) {
                            tag(MDItemTags.SANDSTONE_WALLS).addOptional(key(item));
                            if (itemName.contains("red_sandstone"))
                                tag(MDItemTags.RED_SANDSTONE_WALLS).addOptional(key(item));
                            else if (itemName.contains("soul_sandstone"))
                                tag(MDItemTags.SOUL_SANDSTONE_WALLS).addOptional(key(item));
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(MDItemTags.UNCOLORED_SANDSTONE_WALLS).addOptional(key(item));
                        }
                    } else if (itemName.contains("trapdoor")) {
                        fencesAndFenceGates.add(item);
                        tag(BlockItemTags.TRAPDOORS.item()).addOptional(key(item));
                    } else if (itemName.contains("door")) {
                        fencesAndFenceGates.add(item);
                        tag(BlockItemTags.DOORS.item()).addOptional(key(item));
                    } else if (itemName.contains("fence_gate")) {
                        fencesAndFenceGates.add(item);
                        tag(BlockItemTags.FENCE_GATES.item()).addOptional(key(item));
                    } else if (itemName.contains("fence")) {
                        fencesAndFenceGates.add(item);
                        tag(BlockItemTags.FENCES.item()).addOptional(key(item));
                    } else if (itemName.contains("button")) {
                        buttonsAndPressurePlates.add(item);
                        tag(BlockItemTags.BUTTONS.item()).addOptional(key(item));
                    } else if (itemName.contains("pressure_plate")) {
                        buttonsAndPressurePlates.add(item);
                    } else if (itemName.contains("ore")) {
                        tag(Tags.Items.ORES).addOptional(key(item));
                        if (itemName.contains("coal")) {
                            tag(BlockItemTags.COAL_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_COAL).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(key(item));
                        } else if (itemName.contains("iron")) {
                            tag(BlockItemTags.IRON_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_IRON).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(key(item));
                        } else if (itemName.contains("copper")) {
                            tag(BlockItemTags.COPPER_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_COPPER).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(key(item));
                        } else if (itemName.contains("gold")) {
                            tag(BlockItemTags.GOLD_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_GOLD).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(key(item));
                        } else if (itemName.contains("redstone")) {
                            tag(BlockItemTags.REDSTONE_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_REDSTONE).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(key(item));
                        } else if (itemName.contains("emerald")) {
                            tag(BlockItemTags.EMERALD_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_EMERALD).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(key(item));
                        } else if (itemName.contains("lapis")) {
                            tag(BlockItemTags.LAPIS_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_LAPIS).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(key(item));
                        } else if (itemName.contains("diamond")) {
                            tag(BlockItemTags.DIAMOND_ORES.item()).addOptional(key(item));
                            tag(Tags.Items.ORES_DIAMOND).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_SINGULAR).addOptional(key(item));
                        } else if (itemName.contains("malachite")) {
                            tag(MDItemTags.MALACHITE_ORES).addOptional(key(item));
                            tag(MDItemTags.C_MALACHITE_ORES).addOptional(key(item));
                            tag(Tags.Items.ORE_RATES_DENSE).addOptional(key(item));
                        }
                        if (itemName.contains("deepslate")) {
                            tag(Tags.Items.ORES_IN_GROUND_DEEPSLATE).addOptional(key(item));
                        } else if (itemName.contains("tuff")) {
                            tag(MDItemTags.ORES_IN_GROUND_TUFF).addOptional(key(item));
                        } else if (itemName.contains("granite")) {
                            tag(MDItemTags.ORES_IN_GROUND_GRANITE).addOptional(key(item));
                        } else if (itemName.contains("diorite")) {
                            tag(MDItemTags.ORES_IN_GROUND_DIORITE).addOptional(key(item));
                        } else if (itemName.contains("andesite")) {
                            tag(MDItemTags.ORES_IN_GROUND_ANDESITE).addOptional(key(item));
                        } else if (itemName.contains("dripstone")) {
                            tag(MDItemTags.ORES_IN_GROUND_DRIPSTONE).addOptional(key(item));
                        } else if (itemName.contains("calcite")) {
                            tag(MDItemTags.ORES_IN_GROUND_CALCITE).addOptional(key(item));
                        } else if (itemName.contains("basalt")) {
                            tag(MDItemTags.ORES_IN_GROUND_BASALT).addOptional(key(item));
                        } else if (itemName.contains("chalk")) {
                            tag(MDItemTags.ORES_IN_GROUND_CHALK).addOptional(key(item));
                        } else if (itemName.contains("argillite")) {
                            tag(MDItemTags.ORES_IN_GROUND_ARGILLITE).addOptional(key(item));
                        } else if (itemName.contains("travertine")) {
                            tag(MDItemTags.ORES_IN_GROUND_TRAVERTINE).addOptional(key(item));
                        } else if (itemName.contains("chert")) {
                            tag(MDItemTags.ORES_IN_GROUND_CHERT).addOptional(key(item));
                        } else {
                            tag(Tags.Items.ORES_IN_GROUND_STONE).addOptional(key(item));
                        }

                    } else if (itemName.contains("sandstone")) {
                        tag(Tags.Items.SANDSTONE_BLOCKS).addOptional(key(item));
                        if (itemName.contains("red_sandstone"))
                            tag(Tags.Items.SANDSTONE_RED_BLOCKS).addOptional(key(item));
                        else if (itemName.contains("soul_sandstone"))
                            tag(MDItemTags.SOUL_SANDSTONE_BLOCKS).addOptional(key(item));
                        else if (itemName.contains("white_sandstone")) ;
                        else if (itemName.contains("orange_sandstone")) ;
                        else if (itemName.contains("black_sandstone")) ;
                        else if (itemName.contains("pink_sandstone")) ;
                        else tag(Tags.Items.SANDSTONE_UNCOLORED_BLOCKS).addOptional(key(item));
                    } else if (itemName.contains("lamp")) {
                        tag(MDItemTags.LAMPS).addOptional(key(item));
                    } else if (itemName.contains("mossy_")) {
                        tag(MDItemTags.MOSSY).addOptional(key(item));
                    } else if (itemName.contains("glowing_rod")) {
                        tag(MDItemTags.GLOWING_RODS).addOptional(key(item));
                    }
                }
        );
        // Adds items to tags manually
        tag(MDItemTags.SANDSTONE_WALLS)
                .addOptional(key(Items.SANDSTONE_WALL))
                .addOptional(key(Items.RED_SANDSTONE_WALL));
        tag(MDItemTags.UNCOLORED_SANDSTONE_WALLS)
                .addOptional(key(Items.SANDSTONE_WALL));
        tag(MDItemTags.RED_SANDSTONE_WALLS)
                .addOptional(key(Items.RED_SANDSTONE_WALL));
        tag(MDItemTags.MOSSY)
                .addOptional(key(Items.MOSSY_COBBLESTONE))
                .addOptional(key(Items.MOSSY_STONE_BRICKS))
//                .addOptional(key(RUBlocks.MOSSY_STONE.get().asItem()))
//                .addOptional(key(NSBlocks.TRAVERTINE.getMossyBricks().asItem()))
//                .addOptional(key(NSBlocks.TRAVERTINE.getMossyCobbled().asItem()))
        ;
//        tag(MDItemTags.ORES_IN_GROUND_CHERT)
//                .addOptional(key(NSBlocks.CHERT_COAL_ORE.asItem()))
//                .addOptional(key(NSBlocks.CHERT_COPPER_ORE.asItem()))
//                .addOptional(key(NSBlocks.CHERT_IRON_ORE.asItem()))
//                .addOptional(key(NSBlocks.CHERT_GOLD_ORE.asItem()))
//                .addOptional(key(NSBlocks.CHERT_REDSTONE_ORE.asItem()))
//                .addOptional(key(NSBlocks.CHERT_LAPIS_ORE.asItem()))
//                .addOptional(key(NSBlocks.CHERT_EMERALD_ORE.asItem()))
//                .addOptional(key(NSBlocks.CHERT_DIAMOND_ORE.asItem()));
        tag(Tags.Items.DYED)
                .addOptionalTag(Tags.Items.DYED_WHITE)
                .addOptionalTag(Tags.Items.DYED_LIGHT_GRAY)
                .addOptionalTag(Tags.Items.DYED_GRAY)
                .addOptionalTag(Tags.Items.DYED_BLACK)
                .addOptionalTag(Tags.Items.DYED_BROWN)
                .addOptionalTag(Tags.Items.DYED_RED)
                .addOptionalTag(Tags.Items.DYED_ORANGE)
                .addOptionalTag(Tags.Items.DYED_YELLOW)
                .addOptionalTag(Tags.Items.DYED_LIME)
                .addOptionalTag(Tags.Items.DYED_GREEN)
                .addOptionalTag(Tags.Items.DYED_CYAN)
                .addOptionalTag(Tags.Items.DYED_LIGHT_BLUE)
                .addOptionalTag(Tags.Items.DYED_BLUE)
                .addOptionalTag(Tags.Items.DYED_PURPLE)
                .addOptionalTag(Tags.Items.DYED_MAGENTA)
                .addOptionalTag(Tags.Items.DYED_PINK);
        tag(MDItemTags.C_MALACHITE)
                .addOptional(key(MDItems.MALACHITE.get()));
        tag(Tags.Items.GEMS)
                .addOptional(key(MDItems.MALACHITE.get()));
        tag(MDItemTags.LAMPS)
                .addOptional(key(Items.REDSTONE_LAMP));
        tag(MDItemTags.C_CITRINE)
                .addOptional(key(MDItems.CITRINE_SHARD.get()));
        tag(MDItemTags.AMETHYST_BLOCKS)
                .addOptional(key(Items.AMETHYST_BLOCK));
        tag(MDItemTags.QUARTZ_BLOCKS)
                .addOptional(key(Items.QUARTZ_BLOCK))
                .addOptional(key(Items.QUARTZ_PILLAR))
                .addOptional(key(Items.QUARTZ_BRICKS))
                .addOptional(key(Items.QUARTZ_STAIRS))
                .addOptional(key(Items.SMOOTH_QUARTZ))
                .addOptional(key(Items.SMOOTH_QUARTZ_STAIRS))
                .addOptional(key(Items.CHISELED_QUARTZ_BLOCK));
        tag(MDItemTags.QUARTZ_SLABS)
                .addOptional(key(Items.QUARTZ_SLAB))
                .addOptional(key(Items.SMOOTH_QUARTZ_SLAB));
        tag(MDItemTags.ROSE_QUARTZ_BLOCKS)
                .addOptional(key(BOPItems.ROSE_QUARTZ_BLOCK));
        tag(ItemTags.TRIM_MATERIALS)
                .addOptional(key(MDItems.MALACHITE.get()))
                .addOptional(key(MDItems.CITRINE_SHARD.get()));
        tag(MDItemTags.GLOWING_RODS)
                .addOptional(key(Items.END_ROD));

        tag(MDItemTags.BIOME_STAFF_ITEM)
                .addOptional(key(MDItems.BIOME_CRYSTAL.get()))
                .addOptional(key(MDItems.BASIC_BIOME_STAFF_BASE.get()))
                .addOptional(key(MDItems.BASIC_BIOME_STAFF.get()))
                .addOptional(key(MDItems.ADVANCED_BIOME_STAFF_BASE.get()))
                .addOptional(key(MDItems.ADVANCED_BIOME_STAFF.get()))
                .addOptional(key(MDItems.GREATER_BIOME_STAFF_BASE.get()))
                .addOptional(key(MDItems.GREATER_BIOME_STAFF.get()))
                .addOptional(key(MDItems.LEGENDARY_BIOME_STAFF.get()))
                .addOptionalTag(MDItemTags.BIOME_CATALYST_ITEM);
        tag(MDItemTags.BIOME_CATALYST_ITEM)
                .addOptional(key(MDItems.POWDERED_BIOME_CATALYST.get()))
                .addOptional(key(MDItems.BIOME_CATALYST.get()));
        tag(MDItemTags.MOSSY_BASE_STONE)
                .addOptional(key(MDBlocks.MOSSY_STONE.item().get()))
                .addOptional(key(MDBlocks.MOSSY_DEEPSLATE.item().get()))
                .addOptional(key(MDBlocks.MOSSY_TUFF.item().get()))
                .addOptional(key(MDBlocks.MOSSY_GRANITE.item().get()))
                .addOptional(key(MDBlocks.MOSSY_DIORITE.item().get()))
                .addOptional(key(MDBlocks.MOSSY_ANDESITE.item().get()))
                .addOptional(key(MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get()))
                .addOptional(key(MDBlocks.MOSSY_CALCITE.item().get()))
//                .addOptional(key(MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get()))
//                .addOptional(key(MDCompatNSBlocks.MOSSY_CHERT.item().get()))
//                .addOptional(key(MDCompatRUBlocks.MOSSY_ARGILLITE.item().get()))
//                .addOptional(key(MDCompatRUBlocks.MOSSY_CHALK.item().get()))
                ;


        for (Item item : coloredBlocksHidden) tag(MDItemTags.COLORED_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : gemAndResourceBlocksHidden) tag(MDItemTags.GEM_AND_RESOURCE_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : snowAndIceBlocksHidden) tag(MDItemTags.SNOW_AND_ICE_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : mossyBlocksHidden) tag(MDItemTags.MOSSY_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : fencesAndFenceGates) tag(MDItemTags.FENCE_AND_FENCE_GATE_ADDITIONS).addOptional(key(item));
        for (Item item : buttonsAndPressurePlates) tag(MDItemTags.BUTTON_AND_PRESSURE_PLATE_ADDITIONS).addOptional(key(item));
    }
}

package masons_dream.datagen;

import biomesoplenty.api.item.BOPItems;
import masons_dream.registry.MDBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jspecify.annotations.NonNull;
import masons_dream.Constants;
import masons_dream.registry.MDItemTags;
import masons_dream.registry.MDItems;
import masons_dream.services.NeoForgeRegistryHelper;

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

        MDItemClassifications.addToSet();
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
                            tag(Tags.BlockItems.COBBLESTONES.item()).addOptional(key(item));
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
                            tag(Tags.BlockItems.DYED_WHITE.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("light_gray")) {
                            tag(Tags.BlockItems.DYED_LIGHT_GRAY.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("gray")) {
                            tag(Tags.BlockItems.DYED_GRAY.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("black")) {
                            tag(Tags.BlockItems.DYED_BLACK.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("brown")) {
                            tag(Tags.BlockItems.DYED_BROWN.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("red")) {
                            tag(Tags.BlockItems.DYED_RED.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("orange")) {
                            tag(Tags.BlockItems.DYED_ORANGE.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("yellow")) {
                            tag(Tags.BlockItems.DYED_YELLOW.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("lime")) {
                            tag(Tags.BlockItems.DYED_LIME.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("green")) {
                            tag(Tags.BlockItems.DYED_GREEN.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("cyan")) {
                            tag(Tags.BlockItems.DYED_CYAN.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("light_blue")) {
                            tag(Tags.BlockItems.DYED_LIGHT_BLUE.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("blue")) {
                            tag(Tags.BlockItems.DYED_BLUE.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("purple")) {
                            tag(Tags.BlockItems.DYED_PURPLE.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("magenta")) {
                            tag(Tags.BlockItems.DYED_MAGENTA.item()).addOptional(key(item));
                        }
                        else if (itemName.contains("pink")) {
                            tag(Tags.BlockItems.DYED_PINK.item()).addOptional(key(item));
                        }
                    }

                    if (itemName.contains("slab")) {
                        tag(BlockItemTags.SLABS.item()).addOptional(key(item));
                        if (itemName.contains("lamp")) tag(MDItemTags.LAMP_SLABS).addOptional(key(item));
                        else if (itemName.contains("wool")) tag(MDItemTags.WOOL_SLABS).addOptional(key(item));
                        else if (itemName.contains("sandstone")) {
                            tag(Tags.BlockItems.SANDSTONE_SLABS.item()).addOptional(key(item));
                            if (itemName.contains("red_sandstone"))
                                tag(Tags.BlockItems.SANDSTONE_RED_SLABS.item()).addOptional(key(item));
                            else if (itemName.contains("soul_sandstone"))
                                tag(MDItemTags.SOUL_SANDSTONE_SLABS).addOptional(key(item));
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(Tags.BlockItems.SANDSTONE_UNCOLORED_SLABS.item()).addOptional(key(item));
                        }
                    } else if (itemName.contains("stair")) {
                        tag(BlockItemTags.STAIRS.item()).addOptional(key(item));
                        if (itemName.contains("lamp")) tag(MDItemTags.LAMP_STAIRS).addOptional(key(item));
                        else if (itemName.contains("wool")) tag(MDItemTags.WOOL_STAIRS).addOptional(key(item));
                        else if (itemName.contains("sandstone")) {
                            tag(Tags.BlockItems.SANDSTONE_STAIRS.item()).addOptional(key(item));
                            if (itemName.contains("red_sandstone"))
                                tag(Tags.BlockItems.SANDSTONE_RED_STAIRS.item()).addOptional(key(item));
                            else if (itemName.contains("soul_sandstone"))
                                tag(MDItemTags.SOUL_SANDSTONE_STAIRS).addOptional(key(item));
                            else if (itemName.contains("white_sandstone")) ;
                            else if (itemName.contains("orange_sandstone")) ;
                            else if (itemName.contains("black_sandstone")) ;
                            else if (itemName.contains("pink_sandstone")) ;
                            else tag(Tags.BlockItems.SANDSTONE_UNCOLORED_STAIRS.item()).addOptional(key(item));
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
                        tag(BlockItemTags.TRAPDOORS.item()).addOptional(key(item));
                    } else if (itemName.contains("door")) {
                        tag(BlockItemTags.DOORS.item()).addOptional(key(item));
                    } else if (itemName.contains("fence_gate")) {
                        tag(BlockItemTags.FENCE_GATES.item()).addOptional(key(item));
                    } else if (itemName.contains("fence")) {
                        tag(BlockItemTags.FENCES.item()).addOptional(key(item));
                    } else if (itemName.contains("button")) {
                        tag(BlockItemTags.BUTTONS.item()).addOptional(key(item));
                    } else if (itemName.contains("pressure_plate")) {
                    } else if (itemName.contains("ore")) {
                        tag(Tags.BlockItems.ORES.item()).addOptional(key(item));
                        if (itemName.contains("coal")) {
                            tag(BlockItemTags.COAL_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_COAL.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_SINGULAR.item()).addOptional(key(item));
                        } else if (itemName.contains("iron")) {
                            tag(BlockItemTags.IRON_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_IRON.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_SINGULAR.item()).addOptional(key(item));
                        } else if (itemName.contains("copper")) {
                            tag(BlockItemTags.COPPER_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_COPPER.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_DENSE.item()).addOptional(key(item));
                        } else if (itemName.contains("gold")) {
                            tag(BlockItemTags.GOLD_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_GOLD.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_SINGULAR.item()).addOptional(key(item));
                        } else if (itemName.contains("redstone")) {
                            tag(BlockItemTags.REDSTONE_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_REDSTONE.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_DENSE.item()).addOptional(key(item));
                        } else if (itemName.contains("emerald")) {
                            tag(BlockItemTags.EMERALD_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_EMERALD.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_SINGULAR.item()).addOptional(key(item));
                        } else if (itemName.contains("lapis")) {
                            tag(BlockItemTags.LAPIS_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_LAPIS.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_DENSE.item()).addOptional(key(item));
                        } else if (itemName.contains("diamond")) {
                            tag(BlockItemTags.DIAMOND_ORES.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORES_DIAMOND.item()).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_SINGULAR.item()).addOptional(key(item));
                        } else if (itemName.contains("malachite")) {
                            tag(MDItemTags.MALACHITE_ORES).addOptional(key(item));
                            tag(MDItemTags.C_MALACHITE_ORES).addOptional(key(item));
                            tag(Tags.BlockItems.ORE_RATES_DENSE.item()).addOptional(key(item));
                        }
                        if (itemName.contains("deepslate")) {
                            tag(Tags.BlockItems.ORES_IN_GROUND_DEEPSLATE.item()).addOptional(key(item));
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
                            tag(Tags.BlockItems.ORES_IN_GROUND_STONE.item()).addOptional(key(item));
                        }

                    } else if (itemName.contains("sandstone")) {
                        tag(Tags.BlockItems.SANDSTONE_BLOCKS.item()).addOptional(key(item));
                        if (itemName.contains("red_sandstone"))
                            tag(Tags.BlockItems.SANDSTONE_RED_BLOCKS.item()).addOptional(key(item));
                        else if (itemName.contains("soul_sandstone"))
                            tag(MDItemTags.SOUL_SANDSTONE_BLOCKS).addOptional(key(item));
                        else if (itemName.contains("white_sandstone")) ;
                        else if (itemName.contains("orange_sandstone")) ;
                        else if (itemName.contains("black_sandstone")) ;
                        else if (itemName.contains("pink_sandstone")) ;
                        else tag(Tags.BlockItems.SANDSTONE_UNCOLORED_BLOCKS.item()).addOptional(key(item));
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
        tag(Tags.BlockItems.DYED.item())
                .addOptionalTag(Tags.BlockItems.DYED_WHITE.item())
                .addOptionalTag(Tags.BlockItems.DYED_LIGHT_GRAY.item())
                .addOptionalTag(Tags.BlockItems.DYED_GRAY.item())
                .addOptionalTag(Tags.BlockItems.DYED_BLACK.item())
                .addOptionalTag(Tags.BlockItems.DYED_BROWN.item())
                .addOptionalTag(Tags.BlockItems.DYED_RED.item())
                .addOptionalTag(Tags.BlockItems.DYED_ORANGE.item())
                .addOptionalTag(Tags.BlockItems.DYED_YELLOW.item())
                .addOptionalTag(Tags.BlockItems.DYED_LIME.item())
                .addOptionalTag(Tags.BlockItems.DYED_GREEN.item())
                .addOptionalTag(Tags.BlockItems.DYED_CYAN.item())
                .addOptionalTag(Tags.BlockItems.DYED_LIGHT_BLUE.item())
                .addOptionalTag(Tags.BlockItems.DYED_BLUE.item())
                .addOptionalTag(Tags.BlockItems.DYED_PURPLE.item())
                .addOptionalTag(Tags.BlockItems.DYED_MAGENTA.item())
                .addOptionalTag(Tags.BlockItems.DYED_PINK.item());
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


        for (Item item : MDItemClassifications.coloredBlocksHidden) tag(MDItemTags.COLORED_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : MDItemClassifications.gemAndResourceBlocksHidden) tag(MDItemTags.GEM_AND_RESOURCE_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : MDItemClassifications.snowAndIceBlocksHidden) tag(MDItemTags.SNOW_AND_ICE_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : MDItemClassifications.mossyBlocksHidden) tag(MDItemTags.MOSSY_BLOCK_ADDITIONS).addOptional(key(item));
        for (Item item : MDItemClassifications.fencesAndFenceGatesHidden) tag(MDItemTags.FENCE_AND_FENCE_GATE_ADDITIONS).addOptional(key(item));
        for (Item item : MDItemClassifications.buttonsAndPressurePlatesHidden) tag(MDItemTags.BUTTON_AND_PRESSURE_PLATE_ADDITIONS).addOptional(key(item));
    }
}

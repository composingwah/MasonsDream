package masons_dream.datagen;

import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jspecify.annotations.NonNull;
import masons_dream.Constants;
import masons_dream.blocks.*;
import masons_dream.blocks.gem.MDBuddingGemBlock;
import masons_dream.blocks.gem.MDGemClusterBlock;
import masons_dream.registry.MDBlockTags;
import masons_dream.registry.MDBlocks;
import masons_dream.services.NeoForgeRegistryHelper;

import java.util.concurrent.CompletableFuture;

public class MDBlockTagProvider extends BlockTagsProvider {
    public MDBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    private static ResourceKey<Block> key(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
    }

    protected @NonNull Iterable<Block> getKnownBlocks() { // gets every new block from Mason's Dream
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry ->(Block) entry.value())
                .toList();
    }

    protected Boolean isStone(String blockName) { // Checks if the block is from a stonelike material
        boolean isStone = false;
        if (blockName.contains("deepslate")
                || blockName.contains("granite")
                || blockName.contains("diorite")
                || blockName.contains("andesite")
                || blockName.contains("calcite")
                || blockName.contains("netherrack")
                || blockName.contains("basalt")
                || blockName.contains("prismarine")
                || blockName.contains("purpur")
                || blockName.contains("quartz")
                || blockName.contains("malachite")
                || blockName.contains("lapis")
                || blockName.contains("ice")
                || blockName.contains("coal")
                || blockName.contains("obsidian")
                || blockName.contains("amethyst")
                || blockName.contains("emerald")
                || blockName.contains("diamond")
                || blockName.contains("citrine")
                || blockName.contains("iron")
                || blockName.contains("copper")
                || blockName.contains("gold")
                || blockName.contains("stone")
                || blockName.contains("brick")
                || blockName.contains("concrete")
                || blockName.contains("terracotta")
                || blockName.contains("glass")
                || blockName.contains("tiles")
                || blockName.contains("lamp")
                || blockName.contains("chalk")
                || blockName.contains("argillite")
                || blockName.contains("travertine")
                || blockName.contains("chert")
        ) {
            if (!blockName.contains("snow")
                    && !blockName.contains("glow")) {
                if (blockName.contains("resin")) {
                    if (blockName.contains("brick") || blockName.contains("tiles")) {
                        isStone = true;
                    }
                } else {
                    isStone = true;
                }
            }
        }
        return isStone;
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    protected void addTags(HolderLookup.@NonNull Provider provider) {
        // provides each block with reasonable tags
        getKnownBlocks().forEach(
                block -> {

                    String blockName = block.getDescriptionId().replace("block.masons_dream.", "");

                    if (block instanceof MDBuddingGemBlock) tag(Tags.Blocks.BUDDING_BLOCKS).addOptional(key(block));
                    if (block instanceof MDGemClusterBlock) {
                        if (blockName.contains("cluster")) tag(Tags.Blocks.CLUSTERS).addOptional(key(block));
                        else tag(Tags.Blocks.BUDS).addOptional(key(block));
                    }
                    if (isStone(blockName)) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(key(block));
                        switch (block) {
                            case MDButtonBlock _ ->
                                    tag(BlockItemTags.STONE_BUTTONS.block()).addOptional(key(block));
                            case MDPressurePlateBlock _ ->
                                    tag(BlockTags.STONE_PRESSURE_PLATES).addOptional(key(block));
                            case MDBlock _ when blockName.contains("cobbled") -> {
                                tag(Tags.Blocks.COBBLESTONES).addOptional(key(block));
                                if (blockName.contains("granite"))
                                    tag(MDBlockTags.COBBLESTONES_GRANITE).addOptional(key(block));
                                else if (blockName.contains("diorite"))
                                    tag(MDBlockTags.COBBLESTONES_DIORITE).addOptional(key(block));
                                else if (blockName.contains("andesite"))
                                    tag(MDBlockTags.COBBLESTONES_ANDESITE).addOptional(key(block));
                                else if (blockName.contains("tuff"))
                                    tag(MDBlockTags.COBBLESTONES_TUFF).addOptional(key(block));
                                else if (blockName.contains("dripstone"))
                                    tag(MDBlockTags.COBBLESTONES_DRIPSTONE).addOptional(key(block));
                                else if (blockName.contains("calcite"))
                                    tag(MDBlockTags.COBBLESTONES_CALCITE).addOptional(key(block));
                                else if (blockName.contains("chalk"))
                                    tag(MDBlockTags.COBBLESTONES_CHALK).addOptional(key(block));
                                else if (blockName.contains("argillite"))
                                    tag(MDBlockTags.COBBLESTONES_ARGILLITE).addOptional(key(block));
                                else if (blockName.contains("travertine"))
                                    tag(MDBlockTags.COBBLESTONES_TRAVERTINE).addOptional(key(block));
                                else if (blockName.contains("chert"))
                                    tag(MDBlockTags.COBBLESTONES_CHERT).addOptional(key(block));
                            }
                            default -> {
                            }
                        }
                        if (blockName.contains("obsidian")) {
                            tag(BlockTags.NEEDS_DIAMOND_TOOL).addOptional(key(block));
                            tag(BlockTags.DRAGON_IMMUNE).addOptional(key(block));
                        } else if (blockName.contains("diamond")
                                || blockName.contains("emerald")
                                || blockName.contains("gold")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(key(block));
                        } else if (blockName.contains("malachite")
                                || blockName.contains("lapis")
                                || blockName.contains("copper")
                                || blockName.contains("iron")) {
                            if (!blockName.contains("_ore")) {
                                tag(BlockTags.NEEDS_STONE_TOOL).addOptional(key(block));
                            }
                        } else if (blockName.contains("end")
                                || blockName.contains("purpur")) {
                            tag(BlockTags.DRAGON_IMMUNE).addOptional(key(block));
                        } else if (blockName.contains("netherrack") && (block instanceof MDBlock || block instanceof MDStairBlock || block instanceof MDSlabBlock)) {
                            tag(BlockTags.INFINIBURN_OVERWORLD).addOptional(key(block));
                            tag(BlockTags.INFINIBURN_NETHER).addOptional(key(block));
                            tag(BlockTags.INFINIBURN_END).addOptional(key(block));
                        } else if (blockName.contains("soul_sandstone")) {
                            if (block instanceof MDBlock || block instanceof MDStairBlock || block instanceof MDSlabBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(key(block));
                                tag(BlockTags.SOUL_SPEED_BLOCKS).addOptional(key(block));
                            } else if (block instanceof MDWallBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(key(block));
                            }

                        } else if ((blockName.contains("amethyst")
                                || blockName.contains("citrine")
                                || blockName.contains("rose_quartz"))
                                && !blockName.contains("adorned")) {
                            tag(BlockTags.CRYSTAL_SOUND_BLOCKS).addOptional(key(block));
                            if (!(block instanceof MDButtonBlock || block instanceof MDPressurePlateBlock)) {
                                tag(BlockTags.VIBRATION_RESONATORS).addOptional(key(block));
                            }
                        }
                    } else if (blockName.contains("snow")) {
                        tag(BlockTags.MINEABLE_WITH_SHOVEL).addOptional(key(block));
                        if (blockName.contains("packed_snow")) {
                            tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(key(block));
                        }
                    } else if (blockName.contains("bone")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(key(block));
                    }

                    if (blockName.contains("wool")
                    || blockName.contains("concrete")
                    || blockName.contains("terracotta")
                    || blockName.contains("glass")
                    || blockName.contains("lamp")) {
                        if (blockName.contains("wool")) {
                            tag(BlockTags.DAMPENS_VIBRATIONS).addOptional(key(block));
                            tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).addOptional(key(block));
                        }
                        if (blockName.contains("lamp")) {
                            tag(MDBlockTags.LAMPS).addOptional(key(block));
                        }
                        if (blockName.contains("white")) tag(Tags.Blocks.DYED_WHITE).addOptional(key(block));
                        else if (blockName.contains("light_gray")) tag(Tags.Blocks.DYED_LIGHT_GRAY).addOptional(key(block));
                        else if (blockName.contains("gray")) tag(Tags.Blocks.DYED_GRAY).addOptional(key(block));
                        else if (blockName.contains("black")) tag(Tags.Blocks.DYED_BLACK).addOptional(key(block));
                        else if (blockName.contains("brown")) tag(Tags.Blocks.DYED_BROWN).addOptional(key(block));
                        else if (blockName.contains("red")) tag(Tags.Blocks.DYED_RED).addOptional(key(block));
                        else if (blockName.contains("orange")) tag(Tags.Blocks.DYED_ORANGE).addOptional(key(block));
                        else if (blockName.contains("yellow")) tag(Tags.Blocks.DYED_YELLOW).addOptional(key(block));
                        else if (blockName.contains("lime")) tag(Tags.Blocks.DYED_LIME).addOptional(key(block));
                        else if (blockName.contains("green")) tag(Tags.Blocks.DYED_GREEN).addOptional(key(block));
                        else if (blockName.contains("cyan")) tag(Tags.Blocks.DYED_CYAN).addOptional(key(block));
                        else if (blockName.contains("light_blue")) tag(Tags.Blocks.DYED_LIGHT_BLUE).addOptional(key(block));
                        else if (blockName.contains("blue")) tag(Tags.Blocks.DYED_BLUE).addOptional(key(block));
                        else if (blockName.contains("purple")) tag(Tags.Blocks.DYED_PURPLE).addOptional(key(block));
                        else if (blockName.contains("magenta")) tag(Tags.Blocks.DYED_MAGENTA).addOptional(key(block));
                        else if (blockName.contains("pink")) tag(Tags.Blocks.DYED_PINK).addOptional(key(block));
                    }

                    if (block instanceof MDSlabBlock) {
                        tag(BlockItemTags.SLABS.block()).addOptional(key(block));
                        if (blockName.contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_SLABS).addOptional(key(block));
                            if (blockName.contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_SLABS).addOptional(key(block));
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_SLABS).addOptional(key(block));
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_SLABS).addOptional(key(block));
                        }
                    } else if (block instanceof MDStairBlock) {
                        tag(BlockItemTags.STAIRS.block()).addOptional(key(block));
                        if (blockName.contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_STAIRS).addOptional(key(block));
                            if (blockName.contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_STAIRS).addOptional(key(block));
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_STAIRS).addOptional(key(block));
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_STAIRS).addOptional(key(block));
                        }
                    } else if (block instanceof MDWallBlock) {
                        tag(BlockItemTags.WALLS.block()).addOptional(key(block));
                        if (blockName.contains("sandstone")) {
                            tag(MDBlockTags.SANDSTONE_WALLS).addOptional(key(block));
                            if (blockName.contains("red_sandstone")) tag(MDBlockTags.RED_SANDSTONE_WALLS).addOptional(key(block));
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_WALLS).addOptional(key(block));
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(MDBlockTags.UNCOLORED_SANDSTONE_WALLS).addOptional(key(block));
                        }
                    } else if (block instanceof MDFenceBlock) {
                        tag(BlockItemTags.FENCES.block()).addOptional(key(block));
                    } else if (block instanceof MDFenceGateBlock) {
                        tag(BlockItemTags.FENCE_GATES.block()).addOptional(key(block));
                    } else if (block instanceof MDDoorBlock) {
                        tag(BlockItemTags.DOORS.block()).addOptional(key(block));
                    } else if (block instanceof MDTrapdoorBlock) {
                        tag(BlockItemTags.TRAPDOORS.block()).addOptional(key(block));
                    } else if (block instanceof MDButtonBlock) {
                        tag(BlockItemTags.BUTTONS.block()).addOptional(key(block));
                    } else if (block instanceof MDPressurePlateBlock) {
                        tag(BlockTags.PRESSURE_PLATES).addOptional(key(block));
                    } else if (blockName.contains("ore")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(key(block));
                        tag(Tags.Blocks.ORES).addOptional(key(block));
                        if (blockName.contains("deepslate")) {
                            tag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).addOptional(key(block));
                        } else if (blockName.contains("tuff")){
                            tag(MDBlockTags.ORES_IN_GROUND_TUFF).addOptional(key(block));
                        } else if (blockName.contains("granite")){
                            tag(MDBlockTags.ORES_IN_GROUND_GRANITE).addOptional(key(block));
                        } else if (blockName.contains("diorite")){
                            tag(MDBlockTags.ORES_IN_GROUND_DIORITE).addOptional(key(block));
                        } else if (blockName.contains("andesite")){
                            tag(MDBlockTags.ORES_IN_GROUND_ANDESITE).addOptional(key(block));
                        } else if (blockName.contains("dripstone")){
                            tag(MDBlockTags.ORES_IN_GROUND_DRIPSTONE).addOptional(key(block));
                        } else if (blockName.contains("calcite")){
                            tag(MDBlockTags.ORES_IN_GROUND_CALCITE).addOptional(key(block));
                        } else if (blockName.contains("basalt")){
                            tag(MDBlockTags.ORES_IN_GROUND_BASALT).addOptional(key(block));
                        } else if (blockName.contains("chalk")){
                            tag(MDBlockTags.ORES_IN_GROUND_CHALK).addOptional(key(block));
                        } else if (blockName.contains("argillite")){
                            tag(MDBlockTags.ORES_IN_GROUND_ARGILLITE).addOptional(key(block));
                        } else if (blockName.contains("travertine")){
                            tag(MDBlockTags.ORES_IN_GROUND_TRAVERTINE).addOptional(key(block));
                        } else if (blockName.contains("chert")){
                            tag(MDBlockTags.ORES_IN_GROUND_CHERT).addOptional(key(block));
                        } else {
                            tag(Tags.Blocks.ORES_IN_GROUND_STONE).addOptional(key(block));
                        }
                        if (blockName.contains("coal")) {
                            tag(BlockItemTags.COAL_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(key(block));
                            tag(Tags.Blocks.ORES_COAL).addOptional(key(block));
                        } else if (blockName.contains("iron")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(key(block));
                            tag(BlockItemTags.IRON_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(key(block));
                            tag(Tags.Blocks.ORES_IRON).addOptional(key(block));
                        } else if (blockName.contains("copper")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(key(block));
                            tag(BlockItemTags.COPPER_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(key(block));
                            tag(Tags.Blocks.ORES_COPPER).addOptional(key(block));
                        } else if (blockName.contains("gold")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(key(block));
                            tag(BlockItemTags.GOLD_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(key(block));
                            tag(Tags.Blocks.ORES_GOLD).addOptional(key(block));
                            tag(BlockTags.GUARDED_BY_PIGLINS).addOptional(key(block));
                        } else if (blockName.contains("redstone")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(key(block));
                            tag(BlockItemTags.REDSTONE_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(key(block));
                            tag(Tags.Blocks.ORES_REDSTONE).addOptional(key(block));
                        } else if (blockName.contains("emerald")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(key(block));
                            tag(BlockItemTags.EMERALD_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(key(block));
                            tag(Tags.Blocks.ORES_EMERALD).addOptional(key(block));
                        } else if (blockName.contains("lapis")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(key(block));
                            tag(BlockItemTags.LAPIS_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(key(block));
                            tag(Tags.Blocks.ORES_LAPIS).addOptional(key(block));
                        } else if (blockName.contains("diamond")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(key(block));
                            tag(BlockItemTags.DIAMOND_ORES.block()).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(key(block));
                            tag(Tags.Blocks.ORES_DIAMOND).addOptional(key(block));
                        } else if (blockName.contains("malachite")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(key(block));
                            tag(MDBlockTags.C_MALACHITE_ORES).addOptional(key(block));
                            tag(MDBlockTags.MALACHITE_ORES).addOptional(key(block));
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(key(block));
                        }
                    } else if (block instanceof MDBlock){
                        if (blockName.contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_BLOCKS).addOptional(key(block));
                            if (blockName.contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_BLOCKS).addOptional(key(block));
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_BLOCKS).addOptional(key(block));
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_BLOCKS).addOptional(key(block));
                        }
                        if (blockName.contains("mossy_")) {
                            tag(MDBlockTags.MOSSY).addOptional(key(block));
                        }
                    }
                }
        );

        // Adds blocks to tags manually
        tag(BlockTags.FOXES_SPAWNABLE_ON)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.GOATS_SPAWNABLE_ON)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.RABBITS_SPAWNABLE_ON)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.WOLVES_SPAWNABLE_ON)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.GEODE_INVALID_BLOCKS)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.AZALEA_ROOT_REPLACEABLE)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.ICE_SPIKE_REPLACEABLE)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(BlockTags.AZALEA_GROWS_ON)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(MDBlockTags.SANDSTONE_WALLS)
                .addOptional(key(Blocks.SANDSTONE_WALL))
                .addOptional(key(Blocks.RED_SANDSTONE_WALL))
                .addOptional(key(BOPBlocks.WHITE_SANDSTONE_WALL))
                .addOptional(key(BOPBlocks.ORANGE_SANDSTONE_WALL))
                .addOptional(key(BOPBlocks.BLACK_SANDSTONE_WALL))
//                .addOptional(key(NSBlocks.PINK_SANDSTONE_WALL.get()))
        ;
        tag(MDBlockTags.UNCOLORED_SANDSTONE_WALLS)
                .addOptional(key(Blocks.SANDSTONE_WALL));
        tag(MDBlockTags.RED_SANDSTONE_WALLS)
                .addOptional(key(Blocks.RED_SANDSTONE_WALL));
        tag(BlockTags.DRAGON_IMMUNE)
                .addOptional(key(Blocks.END_STONE_BRICKS))
                .addOptional(key(Blocks.END_STONE_BRICK_SLAB))
                .addOptional(key(Blocks.END_STONE_BRICK_STAIRS))
                .addOptional(key(Blocks.END_STONE_BRICK_WALL))
                .addOptional(key(Blocks.PURPUR_BLOCK))
                .addOptional(key(Blocks.PURPUR_PILLAR))
                .addOptional(key(Blocks.PURPUR_SLAB))
                .addOptional(key(Blocks.PURPUR_STAIRS));
        tag(Tags.Blocks.DYED)
                .addOptionalTag(Tags.Blocks.DYED_WHITE)
                .addOptionalTag(Tags.Blocks.DYED_LIGHT_GRAY)
                .addOptionalTag(Tags.Blocks.DYED_GRAY)
                .addOptionalTag(Tags.Blocks.DYED_BLACK)
                .addOptionalTag(Tags.Blocks.DYED_BROWN)
                .addOptionalTag(Tags.Blocks.DYED_RED)
                .addOptionalTag(Tags.Blocks.DYED_ORANGE)
                .addOptionalTag(Tags.Blocks.DYED_YELLOW)
                .addOptionalTag(Tags.Blocks.DYED_LIME)
                .addOptionalTag(Tags.Blocks.DYED_GREEN)
                .addOptionalTag(Tags.Blocks.DYED_CYAN)
                .addOptionalTag(Tags.Blocks.DYED_LIGHT_BLUE)
                .addOptionalTag(Tags.Blocks.DYED_BLUE)
                .addOptionalTag(Tags.Blocks.DYED_PURPLE)
                .addOptionalTag(Tags.Blocks.DYED_MAGENTA)
                .addOptionalTag(Tags.Blocks.DYED_PINK);
        tag(MDBlockTags.LAMPS)
                .addOptional(key(Blocks.REDSTONE_LAMP));
        tag(MDBlockTags.MOSSY)
                .addOptional(key(Blocks.MOSSY_COBBLESTONE))
                .addOptional(key(Blocks.MOSSY_STONE_BRICKS))
//                .addOptional(key(RUBlocks.MOSSY_STONE.get()))
//                .addOptional(key(NSBlocks.TRAVERTINE.getMossyCobbled().get()))
//                .addOptional(key(NSBlocks.TRAVERTINE.getMossyBricks().get()))
        ;
        tag(BlockTags.STONE_ORE_REPLACEABLES)
                .addOptional(key(MDBlocks.MOSSY_STONE.block().get()));
        tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
                .addOptional(key(MDBlocks.MOSSY_DEEPSLATE.block().get()));
        tag(MDBlockTags.TUFF_ORE_REPLACEABLE)
                .addOptional(key(Blocks.TUFF))
                .addOptional(key(MDBlocks.MOSSY_TUFF.block().get()));
        tag(MDBlockTags.GRANITE_ORE_REPLACEABLE)
                .addOptional(key(Blocks.GRANITE))
                .addOptional(key(MDBlocks.MOSSY_GRANITE.block().get()));
        tag(MDBlockTags.DIORITE_ORE_REPLACEABLE)
                .addOptional(key(Blocks.DIORITE))
                .addOptional(key(MDBlocks.MOSSY_DIORITE.block().get()));
        tag(MDBlockTags.ANDESITE_ORE_REPLACEABLE)
                .addOptional(key(Blocks.ANDESITE))
                .addOptional(key(MDBlocks.MOSSY_ANDESITE.block().get()));
        tag(MDBlockTags.DRIPSTONE_ORE_REPLACEABLE)
                .addOptional(key(Blocks.DRIPSTONE_BLOCK))
                .addOptional(key(MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get()));
        tag(MDBlockTags.CALCITE_ORE_REPLACEABLE)
                .addOptional(key(Blocks.CALCITE))
                .addOptional(key(MDBlocks.MOSSY_CALCITE.block().get()));
        tag(MDBlockTags.BASALT_ORE_REPLACEABLE)
                .addOptional(key(Blocks.SMOOTH_BASALT));
//        tag(MDBlockTags.CHALK_ORE_REPLACEABLE)
//                .addOptional(key(RUBlocks.CHALK.get()))
//                .addOptional(key(MDCompatRUBlocks.MOSSY_CHALK.block().get()));
//        tag(MDBlockTags.ARGILLITE_ORE_REPLACEABLE)
//                .addOptional(key(RUBlocks.ARGILLITE.get()))
//                .addOptional(key(MDCompatRUBlocks.MOSSY_ARGILLITE.block().get()));
//        tag(MDBlockTags.TRAVERTINE_ORE_REPLACEABLE)
//                .addOptional(key(NSBlocks.TRAVERTINE.getBase().get()))
//                .addOptional(key(MDCompatNSBlocks.MOSSY_TRAVERTINE.block().get()));
//        tag(MDBlockTags.CHERT_ORE_REPLACEABLE)
//                .addOptional(key(NSBlocks.CHERT.getBase().get()))
//                .addOptional(key(NSBlocks.KAOLIN.get()))
//                .addOptional(key(NSBlocks.YELLOW_KAOLIN.get()))
//                .addOptional(key(MDCompatNSBlocks.MOSSY_CHERT.block().get()));
//        tag(MDBlockTags.NS_MIRROR_CHERT_ORE_REPLACEABLE)
//                .addOptionalTag(MDBlockTags.CHERT_ORE_REPLACEABLE);
//        tag(MDBlockTags.ORES_IN_GROUND_CHERT)
//                .addOptional(key(NSBlocks.CHERT_COAL_ORE.get()))
//                .addOptional(key(NSBlocks.CHERT_COPPER_ORE.get()))
//                .addOptional(key(NSBlocks.CHERT_IRON_ORE.get()))
//                .addOptional(key(NSBlocks.CHERT_GOLD_ORE.get()))
//                .addOptional(key(NSBlocks.CHERT_REDSTONE_ORE.get()))
//                .addOptional(key(NSBlocks.CHERT_LAPIS_ORE.get()))
//                .addOptional(key(NSBlocks.CHERT_EMERALD_ORE.get()))
//                .addOptional(key(NSBlocks.CHERT_DIAMOND_ORE.get()));
        tag(MDBlockTags.MOSSY_STONES)
                .addOptional(key(MDBlocks.MOSSY_STONE.block().get()))
                .addOptional(key(MDBlocks.MOSSY_DEEPSLATE.block().get()))
                .addOptional(key(MDBlocks.MOSSY_TUFF.block().get()))
                .addOptional(key(MDBlocks.MOSSY_GRANITE.block().get()))
                .addOptional(key(MDBlocks.MOSSY_DIORITE.block().get()))
                .addOptional(key(MDBlocks.MOSSY_ANDESITE.block().get()))
                .addOptional(key(MDBlocks.MOSSY_CALCITE.block().get()))
                .addOptional(key(MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get()))
//                .addOptional(key(MDCompatRUBlocks.MOSSY_CHALK.block().get()))
//                .addOptional(key(MDCompatRUBlocks.MOSSY_ARGILLITE.block().get()));
        ;
        tag(BlockTags.DRIPSTONE_REPLACEABLE)
                .addOptional(key(Blocks.CALCITE))
                .addOptional(key(Blocks.DRIPSTONE_BLOCK))
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.LUSH_GROUND_REPLACEABLE)
                .addOptional(key(Blocks.CALCITE))
                .addOptional(key(Blocks.DRIPSTONE_BLOCK))
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.BATS_SPAWNABLE_ON)
                .addOptional(key(Blocks.CALCITE))
                .addOptional(key(Blocks.DRIPSTONE_BLOCK))
                .addOptionalTag(MDBlockTags.MOSSY_STONES)
                .addOptional(key(Blocks.AMETHYST_BLOCK))
                .addOptional(key(MDBlocks.CITRINE_BLOCK.block().get()))
                .addOptional(key(MDBlocks.RAW_EMERALD.block().get()))
                .addOptional(key(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get()))
                .addOptionalTag(MDBlockTags.MOSSY_STONES)
                .addOptionalTag(Tags.Blocks.ORES)
                .addOptionalTag(Tags.Blocks.BUDDING_BLOCKS)
                .addOptionalTag(Tags.Blocks.BUDS)
                .addOptionalTag(Tags.Blocks.CLUSTERS);
        tag(MDBlockTags.STONE_VARIANTS_REPLACEABLE)
                .addOptional(key(Blocks.STONE))
                .addOptional(key(Blocks.DEEPSLATE));
        tag(MDBlockTags.STONES_OVERWORLD)
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .addOptionalTag(MDBlockTags.MOSSY_STONES)
                .addOptionalTag(Tags.Blocks.STONES)
                .addOptional(key(Blocks.TUFF))
                .addOptional(key(Blocks.GRANITE))
                .addOptional(key(Blocks.DIORITE))
                .addOptional(key(Blocks.ANDESITE))
                .addOptional(key(Blocks.DRIPSTONE_BLOCK))
                .addOptional(key(Blocks.CALCITE))
                .addOptional(key(Blocks.SMOOTH_BASALT))
//                .addOptional(key(RUBlocks.ARGILLITE.get()))
//                .addOptional(key(RUBlocks.CHALK.get()))
//                .addOptional(key(NSBlocks.CHERT.getBase().get()))
//                .addOptional(key(NSBlocks.TRAVERTINE.getBase().get()))
//                .addOptionalTag(NSTags.Blocks.KAOLIN)
//                .addOptionalTag(NSTags.Blocks.CHALK)
        ;
        tag(MDBlockTags.NATURAL_UNDERGROUND_BLOCKS)
                .addOptionalTag(MDBlockTags.STONES_OVERWORLD)
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .addOptionalTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .addOptionalTag(BlockTags.DRIPSTONE_REPLACEABLE)
                .addOptionalTag(BlockItemTags.COAL_ORES.block())
                .addOptionalTag(BlockItemTags.COPPER_ORES.block())
                .addOptionalTag(BlockItemTags.IRON_ORES.block())
                .addOptionalTag(BlockItemTags.GOLD_ORES.block())
                .addOptionalTag(BlockItemTags.LAPIS_ORES.block())
                .addOptionalTag(BlockItemTags.EMERALD_ORES.block())
                .addOptionalTag(BlockItemTags.DIAMOND_ORES.block())
                .addOptionalTag(BlockItemTags.REDSTONE_ORES.block())
                .addOptionalTag(MDBlockTags.MALACHITE_ORES)
                .addOptionalTag(BlockTags.TERRACOTTA)
                .addOptionalTag(BlockTags.DIRT)
                .addOptionalTag(BlockTags.SAND)
                .addOptionalTag(BlockTags.BASE_STONE_NETHER)
                .addOptionalTag(BlockTags.NETHER_CARVER_REPLACEABLES)
                .addOptionalTag(BlockTags.MOSS_REPLACEABLE)
                .addOptionalTag(BlockTags.MOSS_BLOCKS)
                .addOptionalTag(Tags.Blocks.ORES)
                .addOptionalTag(Tags.Blocks.STONES)
                .addOptionalTag(Tags.Blocks.GRAVELS)
                .addOptionalTag(Tags.Blocks.SANDS)
                .addOptionalTag(Tags.Blocks.NETHERRACKS)
                .addOptionalTag(Tags.Blocks.OBSIDIANS)
                .addOptionalTag(Tags.Blocks.END_STONES)
                .addOptionalTag(Tags.Blocks.COBBLESTONES)
//                .addOptionalTag(RUBlockTags.PEAT_ALL)
//                .addOptionalTag(RUBlockTags.SILT_ALL)
//                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(key(Blocks.SANDSTONE))
                .addOptional(key(Blocks.RED_SANDSTONE))
                .addOptional(key(Blocks.DIRT))
                .addOptional(key(Blocks.GRAVEL))
                .addOptional(key(Blocks.COARSE_DIRT))
                .addOptional(key(Blocks.MUD))
                .addOptional(key(Blocks.PODZOL))
                .addOptional(key(Blocks.GRASS_BLOCK))
                .addOptional(key(Blocks.MYCELIUM))
                .addOptional(key(Blocks.CLAY))
                .addOptional(key(Blocks.SNOW_BLOCK))
                .addOptional(key(Blocks.PACKED_ICE))
                .addOptional(key(Blocks.BLUE_ICE))
                .addOptional(key(Blocks.BASALT))
                .addOptional(key(Blocks.BLACKSTONE))
                .addOptional(key(Blocks.GILDED_BLACKSTONE))
                .addOptional(key(Blocks.MAGMA_BLOCK))
                .addOptional(key(Blocks.CRIMSON_NYLIUM))
                .addOptional(key(Blocks.WARPED_NYLIUM))
                .addOptional(key(Blocks.BONE_BLOCK))
                .addOptional(key(Blocks.SULFUR))
                .addOptional(key(Blocks.POTENT_SULFUR))
                .addOptional(key(Blocks.CINNABAR))
//                .addOptional(key(RUBlocks.MOSSY_STONE.get()))
//                .addOptional(key(RUBlocks.STONE_GRASS_BLOCK.get()))
//                .addOptional(key(RUBlocks.ARGILLITE_GRASS_BLOCK.get()))
//                .addOptional(key(RUBlocks.CHALK_GRASS_BLOCK.get()))
//                .addOptional(key(RUBlocks.DEEPSLATE_GRASS_BLOCK.get()))
//                .addOptional(key(RUBlocks.PRISMOSS.get()))
//                .addOptional(key(RUBlocks.DEEPSLATE_PRISMOSS.get()))
//                .addOptional(key(RUBlocks.BRIMSPROUT_NYLIUM.get()))
//                .addOptional(key(RUBlocks.MYCOTOXIC_NYLIUM.get()))
//                .addOptional(key(RUBlocks.DEEPSLATE_VIRIDESCENT_NYLIUM.get()))
//                .addOptional(key(RUBlocks.VIRIDESCENT_NYLIUM.get()))
//                .addOptional(key(RUBlocks.GLISTERING_NYLIUM.get()))
//                .addOptional(key(RUBlocks.COBALT_NYLIUM.get()))
//                .addOptional(key(RUBlocks.ALPHA_GRASS_BLOCK.get()))
//                .addOptional(key(RUBlocks.OVERGROWN_BONE_BLOCK.get()))
                .addOptional(key(BOPBlocks.GLOWING_MOSS_BLOCK))
                .addOptional(key(BOPBlocks.ORPIMENT))
                .addOptional(key(BOPBlocks.MOSSY_BLACK_SAND))
                .addOptional(key(BOPBlocks.WHITE_SANDSTONE))
                .addOptional(key(BOPBlocks.ORANGE_SANDSTONE))
                .addOptional(key(BOPBlocks.BLACK_SANDSTONE))
//                .addOptional(key(NSBlocks.CHERT.getBase().get()))
//                .addOptional(key(NSBlocks.TRAVERTINE.getBase().get()))
//                .addOptional(key(NSBlocks.PINK_SANDSTONE.get()))
//                .addOptionalTag(NSTags.Blocks.KAOLIN)
//                .addOptionalTag(NSTags.Blocks.CHALK)
        ;
        tag(MDBlockTags.STONY_CLIFFS_REPLACEABLE)
//                .addOptionalTag(RUBlockTags.SILT_ALL)
//                .addOptionalTag(RUBlockTags.PEAT_ALL)
//                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(key(Blocks.DIRT))
                .addOptional(key(Blocks.COARSE_DIRT))
                .addOptional(key(Blocks.GRASS_BLOCK))
                .addOptional(key(Blocks.GRAVEL))
                .addOptional(key(Blocks.SAND))
                .addOptional(key(Blocks.MUD))
                .addOptional(key(Blocks.PODZOL))
                .addOptional(key(Blocks.MYCELIUM))
                .addOptional(key(Blocks.CLAY))
                .addOptional(key(BOPBlocks.MOSSY_BLACK_SAND))
                .addOptional(key(BOPBlocks.BLACK_SAND))
                .addOptional(key(BOPBlocks.ORANGE_SAND))
                .addOptional(key(BOPBlocks.WHITE_SAND))
//                .addOptional(key(RUBlocks.ASHEN_DIRT.get()))
//                .addOptional(key(RUBlocks.ASHEN_GRASS.get()))
        ;
        tag(MDBlockTags.PACKED_SNOW_REPLACEABLE)
                .addOptional(key(Blocks.SNOW_BLOCK))
                .addOptional(key(Blocks.PACKED_ICE))
                .addOptional(key(Blocks.BLUE_ICE))
                .addOptional(key(Blocks.POWDER_SNOW))
                .addOptional(key(Blocks.GRAVEL))
                .addOptional(key(Blocks.MOSS_BLOCK))
//                .addOptionalTag(RUBlockTags.SILT_ALL)
//                .addOptionalTag(RUBlockTags.PEAT_ALL)
//                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(key(Blocks.DIRT))
                .addOptional(key(Blocks.COARSE_DIRT))
                .addOptional(key(Blocks.GRASS_BLOCK))
                .addOptional(key(Blocks.GRAVEL))
                .addOptional(key(Blocks.SAND))
                .addOptional(key(Blocks.MUD))
                .addOptional(key(Blocks.PODZOL))
                .addOptional(key(Blocks.MYCELIUM))
                .addOptional(key(Blocks.STONE))
//                .addOptional(key(NSBlocks.RED_MOSS_BLOCK.get()))
        ;
        tag(BlockTags.GEODE_INVALID_BLOCKS)
                .addOptional(key(MDBlocks.PACKED_SNOW.block().get()));
        tag(MDBlockTags.EXPOSED_PRISMARINE_GEODE_CANNOT_REPLACE)
                .addOptional(key(Blocks.WATER))
                .addOptional(key(Blocks.BUBBLE_COLUMN))
                .addOptional(key(Blocks.SEA_PICKLE))
                .addOptional(key(Blocks.SEAGRASS))
                .addOptional(key(Blocks.TALL_SEAGRASS))
                .addOptional(key(Blocks.KELP))
                .addOptional(key(Blocks.KELP_PLANT))
                .addOptionalTag(BlockTags.CORAL_BLOCKS)
                .addOptionalTag(BlockTags.CORALS)
                .addOptionalTag(BlockTags.WALL_CORALS)
                .addOptionalTag(BlockTags.CORAL_PLANTS)
                .addOptionalTag(BlockTags.FEATURES_CANNOT_REPLACE)
                .addOptionalTag(BlockTags.AIR)
                .addOptionalTag(BlockTags.GEODE_INVALID_BLOCKS);
        tag(BlockTags.MOSS_REPLACEABLE)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_AZALEA)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_BIG_DRIPLEAF)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_DRY_VEGETATION)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_SMALL_DRIPLEAF)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.SUPPORTS_STEM_FRUIT)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
//        tag(RUBlockTags.CATTAIL_CAN_SURVIVE_ON)
//                .addOptionalTag(MDBlockTags.MOSSY_STONES);
//        tag(RUBlockTags.SUPPORTS_GRASS_SPROUTS)
//                .addOptionalTag(MDBlockTags.MOSSY_STONES);
    }
}

package masons_dream.datagen;

import biomesoplenty.api.block.BOPBlocks;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.naturespirit.registration.NSTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.rebel459.drops_backport.registry.DBBlocks;
import net.regions_unexplored.registry.RUBlocks;
import net.regions_unexplored.registry.tag.RUBlockTags;
import org.jspecify.annotations.NonNull;
import masons_dream.Constants;
import masons_dream.blocks.*;
import masons_dream.blocks.gem.MDBuddingGemBlock;
import masons_dream.blocks.gem.MDGemClusterBlock;
import masons_dream.registry.MDBlockTags;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;
import masons_dream.services.NeoForgeRegistryHelper;

import java.util.concurrent.CompletableFuture;

public class MDBlockTagProvider extends BlockTagsProvider {
    public MDBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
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

                    if (block instanceof MDBuddingGemBlock) tag(Tags.Blocks.BUDDING_BLOCKS).addOptional(block);
                    if (block instanceof MDGemClusterBlock) {
                        if (blockName.contains("cluster")) tag(Tags.Blocks.CLUSTERS).addOptional(block);
                        else tag(Tags.Blocks.BUDS).addOptional(block);
                    }
                    if (isStone(blockName)) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        switch (block) {
                            case MDButtonBlock modButtonBlock ->
                                    tag(BlockTags.STONE_BUTTONS).addOptional(modButtonBlock);
                            case MDPressurePlateBlock modPressurePlateBlock ->
                                    tag(BlockTags.STONE_PRESSURE_PLATES).addOptional(modPressurePlateBlock);
                            case MDBlock _ when blockName.contains("cobbled") -> {
                                tag(Tags.Blocks.COBBLESTONES).addOptional(block);
                                if (blockName.contains("granite"))
                                    tag(MDBlockTags.COBBLESTONES_GRANITE).addOptional(block);
                                else if (blockName.contains("diorite"))
                                    tag(MDBlockTags.COBBLESTONES_DIORITE).addOptional(block);
                                else if (blockName.contains("andesite"))
                                    tag(MDBlockTags.COBBLESTONES_ANDESITE).addOptional(block);
                                else if (blockName.contains("tuff"))
                                    tag(MDBlockTags.COBBLESTONES_TUFF).addOptional(block);
                                else if (blockName.contains("dripstone"))
                                    tag(MDBlockTags.COBBLESTONES_DRIPSTONE).addOptional(block);
                                else if (blockName.contains("calcite"))
                                    tag(MDBlockTags.COBBLESTONES_CALCITE).addOptional(block);
                                else if (blockName.contains("chalk"))
                                    tag(MDBlockTags.COBBLESTONES_CHALK).addOptional(block);
                                else if (blockName.contains("argillite"))
                                    tag(MDBlockTags.COBBLESTONES_ARGILLITE).addOptional(block);
                                else if (blockName.contains("travertine"))
                                    tag(MDBlockTags.COBBLESTONES_TRAVERTINE).addOptional(block);
                                else if (blockName.contains("chert"))
                                    tag(MDBlockTags.COBBLESTONES_CHERT).addOptional(block);
                            }
                            default -> {
                            }
                        }
                        if (blockName.contains("obsidian")) {
                            tag(BlockTags.NEEDS_DIAMOND_TOOL).addOptional(block);
                            tag(BlockTags.DRAGON_IMMUNE).addOptional(block);
                        } else if (blockName.contains("diamond")
                                || blockName.contains("emerald")
                                || blockName.contains("gold")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                        } else if (blockName.contains("malachite")
                                || blockName.contains("lapis")
                                || blockName.contains("copper")
                                || blockName.contains("iron")) {
                            if (!blockName.contains("_ore")) {
                                tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            }
                        } else if (blockName.contains("end")
                                || blockName.contains("purpur")) {
                            tag(BlockTags.DRAGON_IMMUNE).addOptional(block);
                        } else if (blockName.contains("netherrack") && (block instanceof MDBlock || block instanceof MDStairBlock || block instanceof MDSlabBlock)) {
                            tag(BlockTags.INFINIBURN_OVERWORLD).addOptional(block);
                            tag(BlockTags.INFINIBURN_NETHER).addOptional(block);
                            tag(BlockTags.INFINIBURN_END).addOptional(block);
                        } else if (blockName.contains("soul_sandstone")) {
                            if (block instanceof MDBlock || block instanceof MDStairBlock || block instanceof MDSlabBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(block);
                                tag(BlockTags.SOUL_SPEED_BLOCKS).addOptional(block);
                            } else if (block instanceof MDWallBlock) {
                                tag(BlockTags.SOUL_FIRE_BASE_BLOCKS).addOptional(block);
                            }

                        } else if ((blockName.contains("amethyst")
                                || blockName.contains("citrine")
                                || blockName.contains("rose_quartz"))
                                && !blockName.contains("adorned")) {
                            tag(BlockTags.CRYSTAL_SOUND_BLOCKS).addOptional(block);
                            if (!(block instanceof MDButtonBlock || block instanceof MDPressurePlateBlock)) {
                                tag(BlockTags.VIBRATION_RESONATORS).addOptional(block);
                            }
                        }
                    } else if (blockName.contains("snow")) {
                        tag(BlockTags.MINEABLE_WITH_SHOVEL).addOptional(block);
                        if (blockName.contains("packed_snow")) {
                            tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        }
                    } else if (blockName.contains("bone")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                    }

                    if (blockName.contains("wool")
                    || blockName.contains("concrete")
                    || blockName.contains("terracotta")
                    || blockName.contains("glass")
                    || blockName.contains("lamp")) {
                        if (blockName.contains("wool")) {
                            tag(BlockTags.DAMPENS_VIBRATIONS).addOptional(block);
                            tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).addOptional(block);
                        }
                        if (blockName.contains("lamp")) {
                            tag(MDBlockTags.LAMPS).addOptional(block);
                        }
                        if (blockName.contains("white")) tag(Tags.Blocks.DYED_WHITE).addOptional(block);
                        else if (blockName.contains("light_gray")) tag(Tags.Blocks.DYED_LIGHT_GRAY).addOptional(block);
                        else if (blockName.contains("gray")) tag(Tags.Blocks.DYED_GRAY).addOptional(block);
                        else if (blockName.contains("black")) tag(Tags.Blocks.DYED_BLACK).addOptional(block);
                        else if (blockName.contains("brown")) tag(Tags.Blocks.DYED_BROWN).addOptional(block);
                        else if (blockName.contains("red")) tag(Tags.Blocks.DYED_RED).addOptional(block);
                        else if (blockName.contains("orange")) tag(Tags.Blocks.DYED_ORANGE).addOptional(block);
                        else if (blockName.contains("yellow")) tag(Tags.Blocks.DYED_YELLOW).addOptional(block);
                        else if (blockName.contains("lime")) tag(Tags.Blocks.DYED_LIME).addOptional(block);
                        else if (blockName.contains("green")) tag(Tags.Blocks.DYED_GREEN).addOptional(block);
                        else if (blockName.contains("cyan")) tag(Tags.Blocks.DYED_CYAN).addOptional(block);
                        else if (blockName.contains("light_blue")) tag(Tags.Blocks.DYED_LIGHT_BLUE).addOptional(block);
                        else if (blockName.contains("blue")) tag(Tags.Blocks.DYED_BLUE).addOptional(block);
                        else if (blockName.contains("purple")) tag(Tags.Blocks.DYED_PURPLE).addOptional(block);
                        else if (blockName.contains("magenta")) tag(Tags.Blocks.DYED_MAGENTA).addOptional(block);
                        else if (blockName.contains("pink")) tag(Tags.Blocks.DYED_PINK).addOptional(block);
                    }

                    if (block instanceof MDSlabBlock) {
                        tag(BlockTags.SLABS).addOptional(block);
                        if (blockName.contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_SLABS).addOptional(block);
                            if (blockName.contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_SLABS).addOptional(block);
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_SLABS).addOptional(block);
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_SLABS).addOptional(block);
                        }
                    } else if (block instanceof MDStairBlock) {
                        tag(BlockTags.STAIRS).addOptional(block);
                        if (blockName.contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_STAIRS).addOptional(block);
                            if (blockName.contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_STAIRS).addOptional(block);
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_STAIRS).addOptional(block);
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_STAIRS).addOptional(block);
                        }
                    } else if (block instanceof MDWallBlock) {
                        tag(BlockTags.WALLS).addOptional(block);
                        if (blockName.contains("sandstone")) {
                            tag(MDBlockTags.SANDSTONE_WALLS).addOptional(block);
                            if (blockName.contains("red_sandstone")) tag(MDBlockTags.RED_SANDSTONE_WALLS).addOptional(block);
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_WALLS).addOptional(block);
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(MDBlockTags.UNCOLORED_SANDSTONE_WALLS).addOptional(block);
                        }
                    } else if (block instanceof MDFenceBlock) {
                        tag(BlockTags.FENCES).addOptional(block);
                    } else if (block instanceof MDFenceGateBlock) {
                        tag(BlockTags.FENCE_GATES).addOptional(block);
                    } else if (block instanceof MDDoorBlock) {
                        tag(BlockTags.DOORS).addOptional(block);
                    } else if (block instanceof MDTrapdoorBlock) {
                        tag(BlockTags.TRAPDOORS).addOptional(block);
                    } else if (block instanceof MDButtonBlock) {
                        tag(BlockTags.BUTTONS).addOptional(block);
                    } else if (block instanceof MDPressurePlateBlock) {
                        tag(BlockTags.PRESSURE_PLATES).addOptional(block);
                    } else if (blockName.contains("ore")) {
                        tag(BlockTags.MINEABLE_WITH_PICKAXE).addOptional(block);
                        tag(Tags.Blocks.ORES).addOptional(block);
                        if (blockName.contains("deepslate")) {
                            tag(Tags.Blocks.ORES_IN_GROUND_DEEPSLATE).addOptional(block);
                        } else if (blockName.contains("tuff")){
                            tag(MDBlockTags.ORES_IN_GROUND_TUFF).addOptional(block);
                        } else if (blockName.contains("granite")){
                            tag(MDBlockTags.ORES_IN_GROUND_GRANITE).addOptional(block);
                        } else if (blockName.contains("diorite")){
                            tag(MDBlockTags.ORES_IN_GROUND_DIORITE).addOptional(block);
                        } else if (blockName.contains("andesite")){
                            tag(MDBlockTags.ORES_IN_GROUND_ANDESITE).addOptional(block);
                        } else if (blockName.contains("dripstone")){
                            tag(MDBlockTags.ORES_IN_GROUND_DRIPSTONE).addOptional(block);
                        } else if (blockName.contains("calcite")){
                            tag(MDBlockTags.ORES_IN_GROUND_CALCITE).addOptional(block);
                        } else if (blockName.contains("basalt")){
                            tag(MDBlockTags.ORES_IN_GROUND_BASALT).addOptional(block);
                        } else if (blockName.contains("chalk")){
                            tag(MDBlockTags.ORES_IN_GROUND_CHALK).addOptional(block);
                        } else if (blockName.contains("argillite")){
                            tag(MDBlockTags.ORES_IN_GROUND_ARGILLITE).addOptional(block);
                        } else if (blockName.contains("travertine")){
                            tag(MDBlockTags.ORES_IN_GROUND_TRAVERTINE).addOptional(block);
                        } else if (blockName.contains("chert")){
                            tag(MDBlockTags.ORES_IN_GROUND_CHERT).addOptional(block);
                        } else {
                            tag(Tags.Blocks.ORES_IN_GROUND_STONE).addOptional(block);
                        }
                        if (blockName.contains("coal")) {
                            tag(BlockTags.COAL_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_COAL).addOptional(block);
                        } else if (blockName.contains("iron")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            tag(BlockTags.IRON_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_IRON).addOptional(block);
                        } else if (blockName.contains("copper")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            tag(BlockTags.COPPER_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                            tag(Tags.Blocks.ORES_COPPER).addOptional(block);
                        } else if (blockName.contains("gold")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.GOLD_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_GOLD).addOptional(block);
                            tag(BlockTags.GUARDED_BY_PIGLINS).addOptional(block);
                        } else if (blockName.contains("redstone")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.REDSTONE_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                            tag(Tags.Blocks.ORES_REDSTONE).addOptional(block);
                        } else if (blockName.contains("emerald")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.EMERALD_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_EMERALD).addOptional(block);
                        } else if (blockName.contains("lapis")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.LAPIS_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                            tag(Tags.Blocks.ORES_LAPIS).addOptional(block);
                        } else if (blockName.contains("diamond")) {
                            tag(BlockTags.NEEDS_IRON_TOOL).addOptional(block);
                            tag(BlockTags.DIAMOND_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_SINGULAR).addOptional(block);
                            tag(Tags.Blocks.ORES_DIAMOND).addOptional(block);
                        } else if (blockName.contains("malachite")) {
                            tag(BlockTags.NEEDS_STONE_TOOL).addOptional(block);
                            tag(MDBlockTags.C_MALACHITE_ORES).addOptional(block);
                            tag(MDBlockTags.MALACHITE_ORES).addOptional(block);
                            tag(Tags.Blocks.ORE_RATES_DENSE).addOptional(block);
                        }
                    } else if (block instanceof MDBlock){
                        if (blockName.contains("sandstone")) {
                            tag(Tags.Blocks.SANDSTONE_BLOCKS).addOptional(block);
                            if (blockName.contains("red_sandstone")) tag(Tags.Blocks.SANDSTONE_RED_BLOCKS).addOptional(block);
                            else if (blockName.contains("soul_sandstone")) tag(MDBlockTags.SOUL_SANDSTONE_BLOCKS).addOptional(block);
                            else if (blockName.contains("white_sandstone"));
                            else if (blockName.contains("orange_sandstone"));
                            else if (blockName.contains("black_sandstone"));
                            else if (blockName.contains("pink_sandstone"));
                            else tag(Tags.Blocks.SANDSTONE_UNCOLORED_BLOCKS).addOptional(block);
                        }
                        if (blockName.contains("mossy_")) {
                            tag(MDBlockTags.MOSSY).addOptional(block);
                        }
                    }
                }
        );

        // Adds blocks to tags manually
        tag(BlockTags.FOXES_SPAWNABLE_ON)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.GOATS_SPAWNABLE_ON)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.RABBITS_SPAWNABLE_ON)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.WOLVES_SPAWNABLE_ON)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.GEODE_INVALID_BLOCKS)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.AZALEA_ROOT_REPLACEABLE)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.ICE_SPIKE_REPLACEABLE)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(BlockTags.AZALEA_GROWS_ON)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(MDBlockTags.SANDSTONE_WALLS)
                .addOptional(Blocks.SANDSTONE_WALL)
                .addOptional(Blocks.RED_SANDSTONE_WALL)
                .addOptional(BOPBlocks.WHITE_SANDSTONE_WALL)
                .addOptional(BOPBlocks.ORANGE_SANDSTONE_WALL)
                .addOptional(BOPBlocks.BLACK_SANDSTONE_WALL)
                .addOptional(NSBlocks.PINK_SANDSTONE_WALL.get());
        tag(MDBlockTags.UNCOLORED_SANDSTONE_WALLS)
                .addOptional(Blocks.SANDSTONE_WALL);
        tag(MDBlockTags.RED_SANDSTONE_WALLS)
                .addOptional(Blocks.RED_SANDSTONE_WALL);
        tag(BlockTags.DRAGON_IMMUNE)
                .addOptional(Blocks.END_STONE_BRICKS)
                .addOptional(Blocks.END_STONE_BRICK_SLAB)
                .addOptional(Blocks.END_STONE_BRICK_STAIRS)
                .addOptional(Blocks.END_STONE_BRICK_WALL)
                .addOptional(Blocks.PURPUR_BLOCK)
                .addOptional(Blocks.PURPUR_PILLAR)
                .addOptional(Blocks.PURPUR_SLAB)
                .addOptional(Blocks.PURPUR_STAIRS);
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
                .addOptional(Blocks.REDSTONE_LAMP);
        tag(MDBlockTags.MOSSY)
                .addOptional(Blocks.MOSSY_COBBLESTONE)
                .addOptional(Blocks.MOSSY_STONE_BRICKS)
                .addOptional(RUBlocks.MOSSY_STONE.get())
                .addOptional(NSBlocks.TRAVERTINE.getMossyCobbled().get())
                .addOptional(NSBlocks.TRAVERTINE.getMossyBricks().get());
        tag(BlockTags.STONE_ORE_REPLACEABLES)
                .addOptional(MDBlocks.MOSSY_STONE.block().get());
        tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
                .addOptional(MDBlocks.MOSSY_DEEPSLATE.block().get());
        tag(MDBlockTags.TUFF_ORE_REPLACEABLE)
                .addOptional(Blocks.TUFF)
                .addOptional(MDBlocks.MOSSY_TUFF.block().get());
        tag(MDBlockTags.GRANITE_ORE_REPLACEABLE)
                .addOptional(Blocks.GRANITE)
                .addOptional(MDBlocks.MOSSY_GRANITE.block().get());
        tag(MDBlockTags.DIORITE_ORE_REPLACEABLE)
                .addOptional(Blocks.DIORITE)
                .addOptional(MDBlocks.MOSSY_DIORITE.block().get());
        tag(MDBlockTags.ANDESITE_ORE_REPLACEABLE)
                .addOptional(Blocks.ANDESITE)
                .addOptional(MDBlocks.MOSSY_ANDESITE.block().get());
        tag(MDBlockTags.DRIPSTONE_ORE_REPLACEABLE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptional(MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get());
        tag(MDBlockTags.CALCITE_ORE_REPLACEABLE)
                .addOptional(Blocks.CALCITE)
                .addOptional(MDBlocks.MOSSY_CALCITE.block().get());
        tag(MDBlockTags.BASALT_ORE_REPLACEABLE)
                .addOptional(Blocks.SMOOTH_BASALT);
        tag(MDBlockTags.CHALK_ORE_REPLACEABLE)
                .addOptional(RUBlocks.CHALK.get())
                .addOptional(MDCompatRUBlocks.MOSSY_CHALK.block().get());
        tag(MDBlockTags.ARGILLITE_ORE_REPLACEABLE)
                .addOptional(RUBlocks.ARGILLITE.get())
                .addOptional(MDCompatRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(MDBlockTags.TRAVERTINE_ORE_REPLACEABLE)
                .addOptional(NSBlocks.TRAVERTINE.getBase().get())
                .addOptional(MDCompatNSBlocks.MOSSY_TRAVERTINE.block().get());
        tag(MDBlockTags.CHERT_ORE_REPLACEABLE)
                .addOptional(NSBlocks.CHERT.getBase().get())
                .addOptional(NSBlocks.KAOLIN.get())
                .addOptional(NSBlocks.YELLOW_KAOLIN.get())
                .addOptional(MDCompatNSBlocks.MOSSY_CHERT.block().get());
        tag(MDBlockTags.NS_MIRROR_CHERT_ORE_REPLACEABLE)
                .addOptionalTag(MDBlockTags.CHERT_ORE_REPLACEABLE);
        tag(MDBlockTags.ORES_IN_GROUND_CHERT)
                .addOptional(NSBlocks.CHERT_COAL_ORE.get())
                .addOptional(NSBlocks.CHERT_COPPER_ORE.get())
                .addOptional(NSBlocks.CHERT_IRON_ORE.get())
                .addOptional(NSBlocks.CHERT_GOLD_ORE.get())
                .addOptional(NSBlocks.CHERT_REDSTONE_ORE.get())
                .addOptional(NSBlocks.CHERT_LAPIS_ORE.get())
                .addOptional(NSBlocks.CHERT_EMERALD_ORE.get())
                .addOptional(NSBlocks.CHERT_DIAMOND_ORE.get());
        tag(MDBlockTags.MOSSY_STONES)
                .addOptional(MDBlocks.MOSSY_STONE.block().get())
                .addOptional(MDBlocks.MOSSY_DEEPSLATE.block().get())
                .addOptional(MDBlocks.MOSSY_TUFF.block().get())
                .addOptional(MDBlocks.MOSSY_GRANITE.block().get())
                .addOptional(MDBlocks.MOSSY_DIORITE.block().get())
                .addOptional(MDBlocks.MOSSY_ANDESITE.block().get())
                .addOptional(MDBlocks.MOSSY_CALCITE.block().get())
                .addOptional(MDBlocks.MOSSY_DRIPSTONE_BLOCK.block().get())
                .addOptional(MDCompatRUBlocks.MOSSY_CHALK.block().get())
                .addOptional(MDCompatRUBlocks.MOSSY_ARGILLITE.block().get());
        tag(BlockTags.DRIPSTONE_REPLACEABLE)
                .addOptional(Blocks.CALCITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.LUSH_GROUND_REPLACEABLE)
                .addOptional(Blocks.CALCITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_DRIPSTONE)
                .addOptionalTag(MDBlockTags.ORES_IN_GROUND_CALCITE)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(BlockTags.BATS_SPAWNABLE_ON)
                .addOptional(Blocks.CALCITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptionalTag(MDBlockTags.MOSSY_STONES)
                .addOptional(Blocks.AMETHYST_BLOCK)
                .addOptional(MDBlocks.CITRINE_BLOCK.block().get())
                .addOptional(MDBlocks.RAW_EMERALD.block().get())
                .addOptional(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.block().get())
                .addOptionalTag(MDBlockTags.MOSSY_STONES)
                .addOptionalTag(Tags.Blocks.ORES)
                .addOptionalTag(Tags.Blocks.BUDDING_BLOCKS)
                .addOptionalTag(Tags.Blocks.BUDS)
                .addOptionalTag(Tags.Blocks.CLUSTERS);
        tag(MDBlockTags.STONE_VARIANTS_REPLACEABLE)
                .addOptional(Blocks.STONE)
                .addOptional(Blocks.DEEPSLATE);
        tag(MDBlockTags.STONES_OVERWORLD)
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .addOptionalTag(MDBlockTags.MOSSY_STONES)
                .addOptionalTag(Tags.Blocks.STONES)
                .addOptional(Blocks.TUFF)
                .addOptional(Blocks.GRANITE)
                .addOptional(Blocks.DIORITE)
                .addOptional(Blocks.ANDESITE)
                .addOptional(Blocks.DRIPSTONE_BLOCK)
                .addOptional(Blocks.CALCITE)
                .addOptional(Blocks.SMOOTH_BASALT)
                .addOptional(RUBlocks.ARGILLITE.get())
                .addOptional(RUBlocks.CHALK.get())
                .addOptional(NSBlocks.CHERT.getBase().get())
                .addOptional(NSBlocks.TRAVERTINE.getBase().get())
                .addOptionalTag(NSTags.Blocks.KAOLIN)
                .addOptionalTag(NSTags.Blocks.CHALK);
        tag(MDBlockTags.NATURAL_UNDERGROUND_BLOCKS)
                .addOptionalTag(MDBlockTags.STONES_OVERWORLD)
                .addOptionalTag(BlockTags.BASE_STONE_OVERWORLD)
                .addOptionalTag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .addOptionalTag(BlockTags.DRIPSTONE_REPLACEABLE)
                .addOptionalTag(BlockTags.COAL_ORES)
                .addOptionalTag(BlockTags.COPPER_ORES)
                .addOptionalTag(BlockTags.IRON_ORES)
                .addOptionalTag(BlockTags.GOLD_ORES)
                .addOptionalTag(BlockTags.LAPIS_ORES)
                .addOptionalTag(BlockTags.EMERALD_ORES)
                .addOptionalTag(BlockTags.DIAMOND_ORES)
                .addOptionalTag(BlockTags.REDSTONE_ORES)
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
                .addOptionalTag(RUBlockTags.PEAT_ALL)
                .addOptionalTag(RUBlockTags.SILT_ALL)
                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(Blocks.SANDSTONE)
                .addOptional(Blocks.RED_SANDSTONE)
                .addOptional(Blocks.DIRT)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.COARSE_DIRT)
                .addOptional(Blocks.MUD)
                .addOptional(Blocks.PODZOL)
                .addOptional(Blocks.GRASS_BLOCK)
                .addOptional(Blocks.MYCELIUM)
                .addOptional(Blocks.CLAY)
                .addOptional(Blocks.SNOW_BLOCK)
                .addOptional(Blocks.PACKED_ICE)
                .addOptional(Blocks.BLUE_ICE)
                .addOptional(Blocks.BASALT)
                .addOptional(Blocks.BLACKSTONE)
                .addOptional(Blocks.GILDED_BLACKSTONE)
                .addOptional(Blocks.MAGMA_BLOCK)
                .addOptional(Blocks.CRIMSON_NYLIUM)
                .addOptional(Blocks.WARPED_NYLIUM)
                .addOptional(Blocks.BONE_BLOCK)
                .addOptional(DBBlocks.SULFUR.getBase().asBlock())
                .addOptional(DBBlocks.POTENT_SULFUR.asBlock())
                .addOptional(DBBlocks.CINNABAR.getBase().asBlock())
                .addOptional(RUBlocks.MOSSY_STONE.get())
                .addOptional(RUBlocks.STONE_GRASS_BLOCK.get())
                .addOptional(RUBlocks.ARGILLITE_GRASS_BLOCK.get())
                .addOptional(RUBlocks.CHALK_GRASS_BLOCK.get())
                .addOptional(RUBlocks.DEEPSLATE_GRASS_BLOCK.get())
                .addOptional(RUBlocks.PRISMOSS.get())
                .addOptional(RUBlocks.DEEPSLATE_PRISMOSS.get())
                .addOptional(RUBlocks.BRIMSPROUT_NYLIUM.get())
                .addOptional(RUBlocks.MYCOTOXIC_NYLIUM.get())
                .addOptional(RUBlocks.DEEPSLATE_VIRIDESCENT_NYLIUM.get())
                .addOptional(RUBlocks.VIRIDESCENT_NYLIUM.get())
                .addOptional(RUBlocks.GLISTERING_NYLIUM.get())
                .addOptional(RUBlocks.COBALT_NYLIUM.get())
                .addOptional(RUBlocks.ALPHA_GRASS_BLOCK.get())
                .addOptional(RUBlocks.OVERGROWN_BONE_BLOCK.get())
                .addOptional(BOPBlocks.GLOWING_MOSS_BLOCK)
                .addOptional(BOPBlocks.BRIMSTONE)
                .addOptional(BOPBlocks.MOSSY_BLACK_SAND)
                .addOptional(BOPBlocks.WHITE_SANDSTONE)
                .addOptional(BOPBlocks.ORANGE_SANDSTONE)
                .addOptional(BOPBlocks.BLACK_SANDSTONE)
                .addOptional(NSBlocks.CHERT.getBase().get())
                .addOptional(NSBlocks.TRAVERTINE.getBase().get())
                .addOptional(NSBlocks.PINK_SANDSTONE.get())
                .addOptionalTag(NSTags.Blocks.KAOLIN)
                .addOptionalTag(NSTags.Blocks.CHALK);
        tag(MDBlockTags.STONY_CLIFFS_REPLACEABLE)
                .addOptionalTag(RUBlockTags.SILT_ALL)
                .addOptionalTag(RUBlockTags.PEAT_ALL)
                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(Blocks.DIRT)
                .addOptional(Blocks.COARSE_DIRT)
                .addOptional(Blocks.GRASS_BLOCK)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.SAND)
                .addOptional(Blocks.MUD)
                .addOptional(Blocks.PODZOL)
                .addOptional(Blocks.MYCELIUM)
                .addOptional(Blocks.CLAY)
                .addOptional(BOPBlocks.MOSSY_BLACK_SAND)
                .addOptional(BOPBlocks.BLACK_SAND)
                .addOptional(BOPBlocks.ORANGE_SAND)
                .addOptional(BOPBlocks.WHITE_SAND)
                .addOptional(RUBlocks.ASHEN_DIRT.get())
                .addOptional(RUBlocks.ASHEN_GRASS.get());
        tag(MDBlockTags.PACKED_SNOW_REPLACEABLE)
                .addOptional(Blocks.SNOW_BLOCK)
                .addOptional(Blocks.PACKED_ICE)
                .addOptional(Blocks.BLUE_ICE)
                .addOptional(Blocks.POWDER_SNOW)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.MOSS_BLOCK)
                .addOptionalTag(RUBlockTags.SILT_ALL)
                .addOptionalTag(RUBlockTags.PEAT_ALL)
                .addOptionalTag(RUBlockTags.DIRT_AND_PODZOL)
                .addOptional(Blocks.DIRT)
                .addOptional(Blocks.COARSE_DIRT)
                .addOptional(Blocks.GRASS_BLOCK)
                .addOptional(Blocks.GRAVEL)
                .addOptional(Blocks.SAND)
                .addOptional(Blocks.MUD)
                .addOptional(Blocks.PODZOL)
                .addOptional(Blocks.MYCELIUM)
                .addOptional(Blocks.STONE)
                .addOptional(NSBlocks.RED_MOSS_BLOCK.get());
        tag(BlockTags.GEODE_INVALID_BLOCKS)
                .addOptional(MDBlocks.PACKED_SNOW.block().get());
        tag(MDBlockTags.EXPOSED_PRISMARINE_GEODE_CANNOT_REPLACE)
                .addOptional(Blocks.WATER)
                .addOptional(Blocks.BUBBLE_COLUMN)
                .addOptional(Blocks.SEA_PICKLE)
                .addOptional(Blocks.SEAGRASS)
                .addOptional(Blocks.TALL_SEAGRASS)
                .addOptional(Blocks.KELP)
                .addOptional(Blocks.KELP_PLANT)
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
        tag(RUBlockTags.CATTAIL_CAN_SURVIVE_ON)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
        tag(RUBlockTags.SUPPORTS_GRASS_SPROUTS)
                .addOptionalTag(MDBlockTags.MOSSY_STONES);
    }
}

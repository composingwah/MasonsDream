package masons_dream.worldgen;

import com.google.common.collect.ImmutableList;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.regions_unexplored.registry.RUBlocks;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlockTags;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;

import java.util.List;

public class MasonsDreamOreGenUtils { // Basically a class of helper methods used in mixins and the custom NoiseVeinFeature


    public static ImmutableList<OreConfiguration.TargetBlockState> getNewTargets(List<OreConfiguration.TargetBlockState> targets) {
        // Used in OreConfigurationMixin, gets new Targets for Vanilla Ore generation and appends them before the default targets,
        // so that the new targets are checked first, and only if they do not apply the vanilla targets are checked.
        List<OreConfiguration.TargetBlockState> newTargets = null;
        List<OreConfiguration.TargetBlockState> ruTargets = null;
        List<OreConfiguration.TargetBlockState> nsTargets = null;

        for (var target : targets) {
            newTargets = getNewTargetsByBlock(target.state.getBlock());
            if (newTargets != null) {
                break;
            }
        }

        if (MDConfigAccess.generateRUOreVariants() && MDConfigAccess.ruCompat()) {
            for (var target : targets) {
                ruTargets = getRUTargetsByBlock(target.state.getBlock());
                if (ruTargets != null) {
                    break;
                }
            }
        }

        if (MDConfigAccess.generateNSOreVariants() && MDConfigAccess.naturesSpiritCompat()) {
            for (var target : targets) {
                nsTargets = getNSTargetsByBlock(target.state.getBlock());
                if (nsTargets != null) {
                    break;
                }
            }
        }

        var list = ImmutableList.<OreConfiguration.TargetBlockState>builder();
        if (newTargets != null) list.addAll(newTargets);
        if (ruTargets != null) list.addAll(ruTargets);
        if (nsTargets != null) list.addAll(nsTargets);
        return list.addAll(targets).build();
    }

    public static final RuleTest TUFF_ORE_GENERATE = new TagMatchTest(MDBlockTags.TUFF_ORE_REPLACEABLE);
    public static final RuleTest GRANITE_ORE_GENERATE = new TagMatchTest(MDBlockTags.GRANITE_ORE_REPLACEABLE);
    public static final RuleTest DIORITE_ORE_GENERATE = new TagMatchTest(MDBlockTags.DIORITE_ORE_REPLACEABLE);
    public static final RuleTest ANDESITE_ORE_GENERATE = new TagMatchTest(MDBlockTags.ANDESITE_ORE_REPLACEABLE);
    public static final RuleTest DRIPSTONE_ORE_GENERATE = new TagMatchTest(MDBlockTags.DRIPSTONE_ORE_REPLACEABLE);
    public static final RuleTest CALCITE_ORE_GENERATE = new TagMatchTest(MDBlockTags.CALCITE_ORE_REPLACEABLE);
    public static final RuleTest BASALT_ORE_GENERATE = new TagMatchTest(MDBlockTags.BASALT_ORE_REPLACEABLE);

    private static List<OreConfiguration.TargetBlockState> getNewTargetsByBlock(Block block) {
        // Expands Ore Configuration rules for each supported ore separately
        if (block == Blocks.COAL_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == MDBlocks.MALACHITE_ORE.block().get()) {
            return List.of(
                    OreConfiguration.target(TUFF_ORE_GENERATE, MDBlocks.TUFF_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(GRANITE_ORE_GENERATE, MDBlocks.GRANITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(DIORITE_ORE_GENERATE, MDBlocks.DIORITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(ANDESITE_ORE_GENERATE, MDBlocks.ANDESITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(DRIPSTONE_ORE_GENERATE, MDBlocks.DRIPSTONE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(CALCITE_ORE_GENERATE, MDBlocks.CALCITE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(BASALT_ORE_GENERATE, MDBlocks.BASALT_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    private static List<OreConfiguration.TargetBlockState> getRUTargetsByBlock(Block block) {
        // Extra list for when Chalk and Argillite from Regions Unexplored also should generate Ore inside them
        // Currently always returns null

        if (!MDConfigAccess.ruCompat()) return null;

        final RuleTest CHALK_ORE_GENERATE = new TagMatchTest(MDBlockTags.CHALK_ORE_REPLACEABLE);
        final RuleTest ARGILLITE_ORE_GENERATE = new TagMatchTest(MDBlockTags.ARGILLITE_ORE_REPLACEABLE);

        if (block == Blocks.COAL_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_COAL_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_IRON_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_GOLD_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_COPPER_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_REDSTONE_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_LAPIS_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_DIAMOND_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_EMERALD_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == MDBlocks.MALACHITE_ORE.block().get()) {
            return List.of(
                    OreConfiguration.target(CHALK_ORE_GENERATE, MDCompatRUBlocks.CHALK_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(ARGILLITE_ORE_GENERATE, MDCompatRUBlocks.ARGILLITE_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    private static List<OreConfiguration.TargetBlockState> getNSTargetsByBlock(Block block) {
        // Extra list for when Travertine (and Chert) from Natures Spirit also should generate Ore inside them
        // Currently always returns null

        if (!MDConfigAccess.naturesSpiritCompat()) return null;

        final RuleTest TRAVERTINE_ORE_GENERATE = new TagMatchTest(MDBlockTags.TRAVERTINE_ORE_REPLACEABLE);
        final RuleTest CHERT_ORE_GENERATE = new TagMatchTest(MDBlockTags.CHERT_ORE_REPLACEABLE);

        if (block == Blocks.COAL_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_COAL_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.IRON_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_IRON_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.GOLD_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_GOLD_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.COPPER_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_COPPER_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.REDSTONE_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.LAPIS_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_LAPIS_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.DIAMOND_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.defaultBlockState())
            );
        }
        if (block == Blocks.EMERALD_ORE) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_EMERALD_ORE.defaultBlockState())
            );
        }
        if (block == MDBlocks.MALACHITE_ORE.block().get()) {
            return List.of(
                    OreConfiguration.target(TRAVERTINE_ORE_GENERATE, MDCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.defaultBlockState()),
                    OreConfiguration.target(CHERT_ORE_GENERATE, MDCompatNSBlocks.CHERT_MALACHITE_ORE.defaultBlockState())
            );
        }
        return null;
    }

    public static BlockState withCustomOresFiltered(BlockState ore) {
        // Used in MDSmallNoiseVeinFeature to replace custom Ores with their vanilla counterparts, if More Ore Variants are disabled
        if (MDConfigAccess.generateMoreOreVariants()) {
            if (MDConfigAccess.generateNSOreVariants() && MDConfigAccess.generateRUOreVariants()) return ore;
            if (MDConfigAccess.ruCompat() && !MDConfigAccess.generateRUOreVariants()) {
                if (ore.is(MDBlockTags.ORES_IN_GROUND_CHALK)) return RUBlocks.CHALK.get().defaultBlockState();
                if (ore.is(MDBlockTags.ORES_IN_GROUND_ARGILLITE)) return RUBlocks.ARGILLITE.get().defaultBlockState();
            }
            if (MDConfigAccess.naturesSpiritCompat() && !MDConfigAccess.generateNSOreVariants()) {
                if (ore.is(MDBlockTags.ORES_IN_GROUND_TRAVERTINE)) return NSBlocks.TRAVERTINE.getBase().get().defaultBlockState();
                if (ore.is(MDBlockTags.ORES_IN_GROUND_CHERT)) return NSBlocks.CHERT.getBase().get().defaultBlockState();
            }
            return ore;
        }
        if (ore.is(MDBlockTags.ORES_IN_GROUND_DRIPSTONE)) return Blocks.DRIPSTONE_BLOCK.defaultBlockState();
        if (ore.is(MDBlockTags.ORES_IN_GROUND_CALCITE)) return Blocks.CALCITE.defaultBlockState();
        if (ore.is(MDBlockTags.ORES_IN_GROUND_BASALT)) return Blocks.SMOOTH_BASALT.defaultBlockState();
        if (ore.is(MDBlockTags.ORES_IN_GROUND_ANDESITE) || ore.is(MDBlockTags.ORES_IN_GROUND_DIORITE) || ore.is(MDBlockTags.ORES_IN_GROUND_GRANITE)) {
            if (ore.is(BlockItemTags.COAL_ORES.block())) return Blocks.COAL_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.IRON_ORES.block())) return Blocks.IRON_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.COPPER_ORES.block())) return Blocks.COPPER_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.GOLD_ORES.block())) return Blocks.GOLD_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.REDSTONE_ORES.block())) return Blocks.REDSTONE_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.EMERALD_ORES.block())) return Blocks.EMERALD_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.LAPIS_ORES.block())) return Blocks.LAPIS_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.DIAMOND_ORES.block())) return Blocks.DIAMOND_ORE.defaultBlockState();
            if (ore.is(MDBlockTags.MALACHITE_ORES)) return MDBlocks.MALACHITE_ORE.defaultBlockState();
        }
        if (ore.is(MDBlockTags.ORES_IN_GROUND_TUFF)) {
            if (ore.is(BlockItemTags.COAL_ORES.block())) return Blocks.DEEPSLATE_COAL_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.IRON_ORES.block())) return Blocks.DEEPSLATE_IRON_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.COPPER_ORES.block())) return Blocks.DEEPSLATE_COPPER_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.GOLD_ORES.block())) return Blocks.DEEPSLATE_GOLD_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.REDSTONE_ORES.block())) return Blocks.DEEPSLATE_REDSTONE_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.EMERALD_ORES.block())) return Blocks.DEEPSLATE_EMERALD_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.LAPIS_ORES.block())) return Blocks.DEEPSLATE_LAPIS_ORE.defaultBlockState();
            if (ore.is(BlockItemTags.DIAMOND_ORES.block())) return Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState();
            if (ore.is(MDBlockTags.MALACHITE_ORES)) return MDBlocks.DEEPSLATE_MALACHITE_ORE.defaultBlockState();
        }
        if (MDConfigAccess.ruCompat()) {
            if (ore.is(MDBlockTags.ORES_IN_GROUND_CHALK)) return RUBlocks.CHALK.get().defaultBlockState();
            if (ore.is(MDBlockTags.ORES_IN_GROUND_ARGILLITE)) return RUBlocks.ARGILLITE.get().defaultBlockState();
        }
        if (MDConfigAccess.naturesSpiritCompat()) {
            if (ore.is(MDBlockTags.ORES_IN_GROUND_TRAVERTINE)) return NSBlocks.TRAVERTINE.getBase().get().defaultBlockState();
            if (ore.is(MDBlockTags.ORES_IN_GROUND_CHERT)) return NSBlocks.CHERT.getBase().get().defaultBlockState();
        }
        return ore;
    }
}

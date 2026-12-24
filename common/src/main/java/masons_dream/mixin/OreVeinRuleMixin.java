package masons_dream.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import masons_dream.services.Services;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.material.rule.OreVeinRule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlocks;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(OreVeinRule.class)
public class OreVeinRuleMixin {

    @ModifyVariable(
            method = "<init>",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private static BlockState modifyVeinBlock(
            BlockState oreBlock,
            @Local(argsOnly = true, ordinal = 2) BlockState fillerBlock) {
        if (Services.PLATFORM.isDevelopmentEnvironment()) return oreBlock;
        if (!Services.PLATFORM.isInitialized()) return oreBlock;
        if (!MDConfigAccess.generateMoreOreVariants()) return oreBlock; // if vanilla Ore generation should be touched

        if (oreBlock.is(Blocks.COPPER_ORE) && fillerBlock.is(Blocks.GRANITE)) return MDBlocks.GRANITE_COPPER_ORE.defaultBlockState();
        if (oreBlock.is(Blocks.DEEPSLATE_IRON_ORE) && fillerBlock.is(Blocks.GRANITE)) return MDBlocks.TUFF_IRON_ORE.defaultBlockState();
        return oreBlock;
    }
}
package masons_dream.mixin;


import masons_dream.config.MDConfigAccess;
import masons_dream.services.Services;
import masons_dream.worldgen.MasonsDreamOreGenUtils;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.ScatteredOreFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.List;

@Mixin(ScatteredOreFeature.class)
public class ScatteredOreFeatureMixin {

    @SuppressWarnings("ConstantValue")
    @ModifyVariable(
            method = "<init>(Ljava/util/List;IF)V",
            at = @At("HEAD"), argsOnly = true
    )
    private static List<BlockReplacement> modifyTargets(List<BlockReplacement> targetBlockStates) {
        if (Services.PLATFORM.isDatagenEnvironment()) return targetBlockStates;
        if (Services.PLATFORM.isInitialized()) { // Prevents errors if mod is not yet initialized
            if (MDConfigAccess.generateMoreOreVariants()) { // if vanilla Ore generation should be touched
                var newTargets = MasonsDreamOreGenUtils.getNewTargets(targetBlockStates);
                if (newTargets != null) return newTargets;
            }
        }
        return targetBlockStates;
    }
}
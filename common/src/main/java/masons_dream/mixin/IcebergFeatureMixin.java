package masons_dream.mixin;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.IcebergFeature;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlocks;

@Mixin(IcebergFeature.class)
public abstract class IcebergFeatureMixin extends Feature<BlockStateConfiguration> {

    @Unique
    private BlockState masonsDream$snowCoverState; // null = no cover

    protected IcebergFeatureMixin(Codec<BlockStateConfiguration> codec) {
        super(codec);
    }

    @SuppressWarnings("RedundantCast")
    @Inject(method = "place", at = @At("HEAD"))
    private void masonsDream$rollCover(FeaturePlaceContext<BlockStateConfiguration> context, CallbackInfoReturnable<Boolean> cir) {
        double roll = context.random().nextDouble();
        if (roll < 0.10) {
            masonsDream$snowCoverState = Blocks.SNOW_BLOCK.defaultBlockState();
        } else if (roll < 0.40) {
            masonsDream$snowCoverState = MDBlocks.PACKED_SNOW.defaultBlockState();
        } else {
            masonsDream$snowCoverState = ((BlockStateConfiguration) context.config()).state;
        }
    }

    @Inject(method = "setIcebergBlock", at = @At("HEAD"), cancellable = true)
    private void masonsDream$setIcebergBlock(BlockPos pos, LevelAccessor level, RandomSource random,
                                           int hDiff, int height, boolean isEllipse,
                                           boolean snowOnTop, BlockState mainBlockState,
                                           CallbackInfo ci) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir() || state.is(Blocks.SNOW_BLOCK) || state.is(Blocks.ICE) || state.is(Blocks.WATER) || state.is(MDBlocks.PACKED_SNOW.block().get())) {
            boolean randomness = !isEllipse || random.nextDouble() > 0.05;
            int divisor = isEllipse ? 3 : 2;
            boolean inCoverZone = !state.is(Blocks.WATER)
                    && (double) hDiff <= (double) random.nextInt(Math.max(1, height / divisor)) + (double) height * 0.6
                    && randomness;
            if (MDConfigAccess.packedSnowGeneration()) {
                this.setBlock(level, pos, inCoverZone ? masonsDream$snowCoverState : mainBlockState);
            } else if (snowOnTop && inCoverZone) {
                this.setBlock(level, pos, Blocks.SNOW_BLOCK.defaultBlockState());
            } else {
                this.setBlock(level, pos, mainBlockState);
            }
        }
        ci.cancel();
    }

    @Inject(method = "isIcebergState", at = @At("RETURN"), cancellable = true)
    private static void masonsDream$isIcebergState(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() && state.is(MDBlocks.PACKED_SNOW.block().get())) cir.setReturnValue(true);
    }
}

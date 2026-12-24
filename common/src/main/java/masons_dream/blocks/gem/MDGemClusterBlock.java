package masons_dream.blocks.gem;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

public class MDGemClusterBlock extends AmethystClusterBlock {

    public MDGemClusterBlock(float height, float width, BlockBehaviour.Properties properties) {
        super(height,
                width,
                properties
                        .forceSolidOn()
                        .noOcclusion()
                        .pushReaction(PushReaction.POPPED)
        );
        this.registerDefaultState(this.defaultBlockState().setValue(WATERLOGGED, false).setValue(FACING, Direction.UP));
    }
}

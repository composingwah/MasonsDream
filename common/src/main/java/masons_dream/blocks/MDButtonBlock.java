package masons_dream.blocks;

import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;

public class MDButtonBlock extends ButtonBlock {
    public MDButtonBlock(BlockSetType type, int ticksToStayPressed, Properties properties) {
        super(type,
                ticksToStayPressed,
                properties
                        .pushReaction(PushReaction.POPPED)
                        .noCollision()
        );
    }
}

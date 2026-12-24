package masons_dream.blocks;

import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.material.PushReaction;

@SuppressWarnings("unused")
public class MDLadderBlock extends LadderBlock {
    public MDLadderBlock(Properties properties) {
        super(properties
                .pushReaction(PushReaction.POPPED)
                .noOcclusion()
        );
    }
}

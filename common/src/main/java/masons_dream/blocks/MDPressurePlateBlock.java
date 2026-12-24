package masons_dream.blocks;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;

public class MDPressurePlateBlock extends PressurePlateBlock {
    private int pressedTime = 20;

    public MDPressurePlateBlock(Properties properties) {
        super(BlockSetType.STONE,
                properties
                        .instrument(Blocks.AIR.defaultBlockState().instrument())
                        .jumpFactor(Blocks.AIR.getJumpFactor())
                        .speedFactor(Blocks.AIR.getSpeedFactor())
                        .friction(Blocks.AIR.getFriction())
                        .noCollision()
                        .pushReaction(PushReaction.POPPED));
    }
    public MDPressurePlateBlock(BlockSetType type, Properties properties, int time) {
        super(type,
                properties
                        .instrument(Blocks.AIR.defaultBlockState().instrument())
                        .jumpFactor(Blocks.AIR.getJumpFactor())
                        .speedFactor(Blocks.AIR.getSpeedFactor())
                        .friction(Blocks.AIR.getFriction())
                        .noCollision()
                        .pushReaction(PushReaction.POPPED));
        pressedTime = time;
    }

    protected int getPressedTime() {
        return pressedTime;
    }
}

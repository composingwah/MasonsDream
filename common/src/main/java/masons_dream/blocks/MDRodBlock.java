package masons_dream.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EndRodBlock;
import net.minecraft.world.level.block.state.BlockState;

public class MDRodBlock extends EndRodBlock {

    public MDRodBlock(Properties properties) {
        super(properties);
    }

    @SuppressWarnings("NullableProblems")
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
    }
}
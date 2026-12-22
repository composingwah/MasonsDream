package masons_dream.blocks.gem;

import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Supplier;

public class MDBuddingGemBlock extends MDGemBlock {

    private static final Direction[] DIRECTIONS = Direction.values();

    private final Supplier<AmethystClusterBlock> smallBud;
    private final Supplier<AmethystClusterBlock> mediumBud;
    private final Supplier<AmethystClusterBlock> largeBud;
    private final Supplier<AmethystClusterBlock> cluster;

    private int growthSpeed() {
        if (cluster.equals(MDBlocks.CITRINE_CLUSTER.block())) return MDConfigAccess.citrineGrowth();
        else if (cluster.equals(MDBlocks.EMERALD_CLUSTER.block())) return MDConfigAccess.emeraldGrowth();
        else if (cluster.equals(MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.block())) return MDConfigAccess.prismarineCrystalGrowth();
        else return 5;
    }

    public MDBuddingGemBlock(Properties properties,
                             Supplier<AmethystClusterBlock> smallBud,
                             Supplier<AmethystClusterBlock> mediumBud,
                             Supplier<AmethystClusterBlock> largeBud,
                             Supplier<AmethystClusterBlock> cluster) {
        super(properties
                .randomTicks()
                .pushReaction(PushReaction.DESTROY)
        );
        this.smallBud = smallBud;
        this.mediumBud = mediumBud;
        this.largeBud = largeBud;
        this.cluster = cluster;
    }

    @SuppressWarnings({"NullableProblems"})
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int growthSpeed = this.growthSpeed();
        if (growthSpeed < 0) return;
        if (growthSpeed == 0 || random.nextInt(growthSpeed) == 0) {
            Direction growDirection = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            BlockPos growPos = pos.relative(growDirection);
            BlockState relativeState = level.getBlockState(growPos);
            Block nextStage = null;
            if (smallBud != null && mediumBud != null && largeBud != null && cluster != null) {
                AmethystClusterBlock small = smallBud.get();
                AmethystClusterBlock medium = mediumBud.get();
                AmethystClusterBlock large = largeBud.get();
                AmethystClusterBlock full = cluster.get();
                if (canClusterGrowAtState(relativeState)) {
                    nextStage = small;
                } else if (relativeState.is(small) && relativeState.getValue(MDGemClusterBlock.FACING) == growDirection) {
                    nextStage = medium;
                } else if (relativeState.is(medium) && relativeState.getValue(MDGemClusterBlock.FACING) == growDirection) {
                    nextStage = large;
                } else if (relativeState.is(large) && relativeState.getValue(MDGemClusterBlock.FACING) == growDirection) {
                    nextStage = full;
                }
            }

            if (nextStage != null) {
                BlockState targetState = nextStage.defaultBlockState()
                        .setValue(MDGemClusterBlock.FACING, growDirection)
                        .setValue(MDGemClusterBlock.WATERLOGGED, relativeState.getFluidState().is(Fluids.WATER));
                level.setBlockAndUpdate(growPos, targetState);
            }
        }
    }

    public static boolean canClusterGrowAtState(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().isFull();
    }
}

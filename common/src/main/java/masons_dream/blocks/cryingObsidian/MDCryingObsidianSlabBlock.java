package masons_dream.blocks.cryingObsidian;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.material.MapColor;
import masons_dream.blocks.MDSlabBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MDCryingObsidianSlabBlock extends MDSlabBlock {

    public MDCryingObsidianSlabBlock(Properties properties) {
        super(properties
                .mapColor(MapColor.COLOR_BLACK)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(50.0F, 1200.F)
                .lightLevel((_) -> 10)
        );
    }
    public MDCryingObsidianSlabBlock(Properties properties, int lightLevel) {
        super(properties
                .mapColor(MapColor.COLOR_BLACK)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(50.0F, 1200.F)
                .lightLevel((_) -> lightLevel)
        );
    }

    @SuppressWarnings({"NullableProblems"})
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction dir = Direction.getRandom(random);
            if (dir != Direction.UP) {
                BlockPos relativePos = pos.relative(dir);
                BlockState blockState = level.getBlockState(relativePos);
                if (!blockState.isFaceSturdy(level, relativePos, dir.getOpposite())) {
                    double xOffset = dir.getStepX() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepX() * 0.5625;
                    double yOffset;
                    double zOffset = dir.getStepZ() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepZ() * 0.5625;

                    if (state.getValue(SlabBlock.TYPE) == SlabType.BOTTOM) {
                        yOffset = dir == Direction.DOWN ? -0.1 : random.nextDouble();
                        if (yOffset > 0.5F) return;
                    } else if (state.getValue(SlabBlock.TYPE) == SlabType.TOP) {
                        yOffset = dir == Direction.DOWN ? 0.4 : random.nextDouble();
                        if (yOffset < 0.5F) return;
                    } else {
                        yOffset = dir.getStepY() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepY() * 0.6;
                    }

                    VoxelShape neighborShape = blockState.getShape(level, relativePos);
                    if (insideVoxelShape(neighborShape, xOffset + dir.getStepX(), yOffset + dir.getStepY(), zOffset + dir.getStepZ())) return;

                    level.addParticle(ParticleTypes.DRIPPING_OBSIDIAN_TEAR, (double) pos.getX() + xOffset, (double) pos.getY() + yOffset, (double) pos.getZ() + zOffset, 0.0F, 0.0F, 0.0F);
                }
            }
        }
    }

    private boolean insideVoxelShape(VoxelShape shape, double xPos, double yPos, double zPos) {
        for (AABB aabb : shape.toAabbs()) {
            if (aabb.inflate(0.001).contains(xPos, yPos, zPos)) return true;
        }
        return false;
    }
}

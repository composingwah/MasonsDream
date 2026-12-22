package masons_dream.blocks.cryingObsidian;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WallSide;
import net.minecraft.world.level.material.MapColor;
import masons_dream.blocks.MDWallBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MDCryingObsidianWallBlock extends MDWallBlock {

    public MDCryingObsidianWallBlock(Properties properties) {
        super(properties
                .mapColor(MapColor.COLOR_BLACK)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(50.0F, 1200.F)
                .lightLevel((_) -> 10)
        );
    }
    public MDCryingObsidianWallBlock(Properties properties, int lightLevel) {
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
                    double xOffset = dir.getStepX() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepX() * 0.6;
                    double yOffset = dir.getStepY() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepY() * 0.6;
                    double zOffset = dir.getStepZ() == 0 ? random.nextDouble() : (double) 0.5F + (double) dir.getStepZ() * 0.6;

                    VoxelShape shape = state.getShape(level, pos);

                    if (dir == Direction.DOWN) {
                        if (!insideVoxelShape(shape, xOffset, yOffset + 0.1, zOffset)) return;
                    } else if (dir == Direction.NORTH) {
                        if (insideVoxelShape(shape, xOffset, yOffset, zOffset + 0.1)) return;
                        else if (insideVoxelShape(shape, xOffset, yOffset, zOffset + 0.35)) zOffset = 0.1875;
                        else if (insideVoxelShape(shape, xOffset, yOffset, zOffset + 0.4125)) zOffset = 0.25;
                        else return;
                    } else if (dir == Direction.EAST) {
                        if (insideVoxelShape(shape, xOffset - 0.1, yOffset, zOffset)) return;
                        else if (insideVoxelShape(shape, xOffset - 0.35, yOffset, zOffset)) xOffset = 0.8125;
                        else if (insideVoxelShape(shape, xOffset - 0.4125, yOffset, zOffset)) xOffset = 0.75;
                        else return;
                    } else if (dir == Direction.SOUTH) {
                        if (insideVoxelShape(shape, xOffset, yOffset, zOffset - 0.1)) return;
                        else if (insideVoxelShape(shape, xOffset, yOffset, zOffset - 0.35)) zOffset = 0.8125;
                        else if (insideVoxelShape(shape, xOffset, yOffset, zOffset - 0.4125)) zOffset = 0.75;
                        else return;
                    } else if (dir == Direction.WEST) {
                        if (insideVoxelShape(shape, xOffset + 0.1, yOffset, zOffset)) return;
                        else if (insideVoxelShape(shape, xOffset + 0.35, yOffset, zOffset)) xOffset = 0.1875;
                        else if (insideVoxelShape(shape, xOffset + 0.4125, yOffset, zOffset)) xOffset = 0.25;
                        else return;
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

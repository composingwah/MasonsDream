package masons_dream.blocks.magma;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import masons_dream.blocks.MDFenceGateBlock;
import masons_dream.various.MDWoodTypes;

public class MDMagmaFenceGateBlock extends MDFenceGateBlock {
    public MDMagmaFenceGateBlock(Properties properties) {
        super(MDWoodTypes.NETHERRACK,
                properties
                        .mapColor(MapColor.NETHER)
                        .instrument(NoteBlockInstrument.BASEDRUM)
                        .requiresCorrectToolForDrops()
                        .lightLevel((_) -> 3)
                        .strength(0.5F)
                        .isValidSpawn((_, _, _, entityType) -> entityType.fireImmune())
                        .postProcess(MDMagmaBlock::postProcessAbove)
                        .emissiveRendering(MDMagmaBlock::always)
        );
    }

    @SuppressWarnings("unused")
    private static BlockPos postProcessAbove(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return pos.above();
    }

    @SuppressWarnings({"NullableProblems", "deprecation"})
    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        if (!entity.isSteppingCarefully() && entity instanceof LivingEntity) {
            entity.hurt(level.damageSources().hotFloor(), 1.0F);
        }

        super.stepOn(level, pos, onState, entity);
    }
}

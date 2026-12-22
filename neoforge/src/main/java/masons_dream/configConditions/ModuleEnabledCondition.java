package masons_dream.configConditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import masons_dream.config.MDConfigAccess;
import net.neoforged.neoforge.common.conditions.ICondition;

@SuppressWarnings("NullableProblems")
public record ModuleEnabledCondition(String module) implements ICondition {
    public static final MapCodec<ModuleEnabledCondition> CODEC =
            RecordCodecBuilder.mapCodec(
                    builder -> builder.group(
                            Codec.STRING.fieldOf("module").forGetter(ModuleEnabledCondition::module)
                    ).apply(builder, ModuleEnabledCondition::new)
            );

    @Override
    public boolean test(IContext context) {
        return MDConfigAccess.moduleEnabled(module);
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}

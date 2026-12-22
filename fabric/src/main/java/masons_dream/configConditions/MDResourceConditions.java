package masons_dream.configConditions;

import masons_dream.Constants;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.minecraft.resources.Identifier;

public class MDResourceConditions {

    public static final ResourceConditionType<ModuleEnabledCondition> MODULE_ENABLED_CONDITION =
            ResourceConditionType.create(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "module_enabled"), ModuleEnabledCondition.CODEC);
}

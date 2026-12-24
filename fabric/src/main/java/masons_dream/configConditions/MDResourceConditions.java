package masons_dream.configConditions;

import masons_dream.Constants;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;

public class MDResourceConditions {

    public static final ResourceConditionType<ModuleEnabledCondition> MODULE_ENABLED_CONDITION =
            ResourceConditionType.create(Constants.id("module_enabled"), ModuleEnabledCondition.CODEC);
}

package masons_dream.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import masons_dream.Constants;

public class MDArmorTrimMaterials {
    public static final ResourceKey<TrimMaterial> MALACHITE = ResourceKey.create(
            Registries.TRIM_MATERIAL, Constants.id("malachite")
    );
    public static final ResourceKey<TrimMaterial> CITRINE = ResourceKey.create(
            Registries.TRIM_MATERIAL, Constants.id("citrine")
    );

    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        context.register(MALACHITE, new TrimMaterial(
                Constants.id("trim/malachite"),
                Component.translatable("trim_material.masons_dream.malachite")
                        .withColor(0x196F3D)
        ));
        context.register(CITRINE, new TrimMaterial(
                Constants.id("trim/citrine"),
                Component.translatable("trim_material.masons_dream.citrine")
                        .withColor(0xF6DE72)
        ));
    }
}

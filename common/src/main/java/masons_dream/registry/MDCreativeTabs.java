package masons_dream.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import masons_dream.Constants;
import masons_dream.services.Services;
import masons_dream.services.util.RegistryHandle;

import java.util.Objects;

public final class MDCreativeTabs {
    private MDCreativeTabs() {
        throw new UnsupportedOperationException("This class is a registry class");
    }


    public static final RegistryHandle<CreativeModeTab> MASONS_DREAM_TAB =
            Services.REGISTRY.registerCreativeTab("masons_dream_tab", () -> new ItemStack(MDBlocks.PRIDE_BRICK_WALL.item().get()),
                    output -> BuiltInRegistries.ITEM.stream()
                            .filter(entry -> Objects.equals(BuiltInRegistries.ITEM.getKey(entry).getNamespace(), Constants.MOD_ID))
                            .forEachOrdered(output::accept));

    public static void load() {
    }
}

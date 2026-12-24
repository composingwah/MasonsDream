package masons_dream;

import masons_dream.configConditions.MDResourceConditions;
import masons_dream.registry.MDCreativeTabContents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import masons_dream.data.MDCobbledVariantDrops;
import masons_dream.lootModifiers.CobbledVariantsModifier;
import masons_dream.worldgen.MDFabricBiomeModifiers;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;

@SuppressWarnings("unused")
public class MasonsDreamFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        CommonClass.init();
        MDFabricBiomeModifiers.load();
        MDFabricNetworkHandler.register();
        ResourceConditions.register(MDResourceConditions.MODULE_ENABLED_CONDITION);

        ServerLifecycleEvents.SERVER_STARTING.register(server -> MDCobbledVariantDrops.init());
        CobbledVariantsModifier.apply();

        CreativeModeTabEvents.MODIFY_OUTPUT_ALL.register(
                (_, output) -> {
                    output.getDisplayStacks().removeIf(MDCreativeTabContents::itemDisabled);
                    output.getSearchTabStacks().removeIf(MDCreativeTabContents::itemDisabled);
                }
        );
    }
}

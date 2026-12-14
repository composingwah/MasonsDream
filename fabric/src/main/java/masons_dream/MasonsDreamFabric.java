package masons_dream;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import masons_dream.data.MDCobbledVariantDrops;
import masons_dream.lootModifiers.CobbledVariantsModifier;
import masons_dream.worldgen.MDFabricBiomeModifiers;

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

        ServerLifecycleEvents.SERVER_STARTING.register(server -> MDCobbledVariantDrops.init());
        CobbledVariantsModifier.apply();
    }
}

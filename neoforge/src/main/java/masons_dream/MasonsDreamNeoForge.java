package masons_dream;


import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import masons_dream.configConditions.ConfigConditionRegistrar;
import masons_dream.data.MDCobbledVariantDrops;
import masons_dream.lootModifiers.MDCobbledVariantsModifier;
import masons_dream.services.NeoForgeRegistryHelper;

@Mod(Constants.MOD_ID)
public class MasonsDreamNeoForge {

    public MasonsDreamNeoForge(IEventBus eventBus) {

        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        CommonClass.init();
        eventBus.addListener(MasonsDreamDatagen::onGatherClientData);
        eventBus.addListener(MasonsDreamDatagen::onGatherServerData);
        NeoForgeRegistryHelper.register(eventBus);
        NeoForgeRegistryHelper.LOOT_MODIFIERS.register("cobbled_variants", () -> MDCobbledVariantsModifier.CODEC);
        ConfigConditionRegistrar.CONDITION_CODECS.register(eventBus);

        eventBus.addListener((AddPackFindersEvent event) -> {
            if (event.getPackType() == PackType.SERVER_DATA && CommonClass.bopLoaded()) {
                event.addPackFinders(
                        Identifier.fromNamespaceAndPath(Constants.MOD_ID, "resourcepacks/bop_fixes"),
                        PackType.SERVER_DATA,
                        Component.literal("Mason's Dream BOP fixes"),
                        PackSource.DEFAULT,
                        true,
                        Pack.Position.TOP
                );
            }
        });
        eventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(MDCobbledVariantDrops::init));
    }
}
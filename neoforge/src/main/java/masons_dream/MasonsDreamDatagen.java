package masons_dream;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import masons_dream.datagen.*;
import masons_dream.datagen.worldgen.MDBiomeTagProvider;
import masons_dream.datagen.worldgen.MDFeatureProvider;
import masons_dream.datagen.worldgen.MDNeoForgeBiomeModifiers;
import masons_dream.registry.MDArmorTrimMaterials;
import masons_dream.registry.MDVillagerTrades;

import java.util.List;
import java.util.Set;

public class MasonsDreamDatagen {
    public static void onGatherClientData(GatherDataEvent.Client event) {

        event.createProvider(MDEnUSLanguageProvider::new);
        event.createProvider(MDDeDELanguageProvider::new);
        event.createProvider(MDBlockTagProvider::new);
        event.createProvider(MDItemTagProvider::new);
        event.createProvider(MDBiomeTagProvider::new);
        event.createProvider(MDModelProvider::new);
        event.createProvider(MDLootModifierProvider::new);
        event.createProvider(MDVillagerTradeTagsProvider::new);
    }

    @SuppressWarnings("unused")
    public static void onGatherServerData(GatherDataEvent.Server event) {
    }

    public static void onGatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.FEATURE, MDFeatureProvider::bootstrapFeatures);
        event.add(Registries.PLACED_FEATURE, MDFeatureProvider::bootstrapPlacedFeatures);
        event.add(Registries.TRIM_MATERIAL, MDArmorTrimMaterials::bootstrap);
        event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, MDNeoForgeBiomeModifiers::bootstrapBiomeModifiers);
        event.add(Registries.VILLAGER_TRADE, MDVillagerTrades::bootstrap);
        event.add(Registries.LOOT_TABLE, new LootTableProvider(Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(MDBlockLootSubProvider::new, LootContextParamSets.BLOCK))
        ));
        event.add(MDRecipeProvider.create());
    }
}

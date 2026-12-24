package masons_dream.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import masons_dream.Constants;
import masons_dream.lootModifiers.MDCobbledVariantsModifier;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class MDLootModifierProvider extends GlobalLootModifierProvider {
    public MDLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, Constants.MOD_ID);
    }

    @Override
    protected void start() {
        add("cobbled_variants", new MDCobbledVariantsModifier(
                Optional.empty(),
                IGlobalLootModifier.DEFAULT_PRIORITY
        ));
    }
}

package masons_dream.lootModifiers;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import masons_dream.data.MDCobbledVariantDrops;

import java.util.List;

public class CobbledVariantsModifier {
    private CobbledVariantsModifier() {
    }

    public static void apply() {
        LootTableEvents.MODIFY_DROPS.register(((_, context, drops) -> {
            if (!context.hasParameter(LootContextParams.BLOCK_STATE)) return;

            BlockState state = context.getOptional(LootContextParams.BLOCK_STATE);
            ItemInstance tool = context.getOptional(LootContextParams.TOOL);

            if (state == null) return;

            List<ItemStack> newDrops = MDCobbledVariantDrops.apply(drops, state, tool,
                    () -> context.getLevel().registryAccess()
                            .lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH));
            if (newDrops == null) return;

            drops.clear();
            drops.addAll(newDrops);
        }));
    }
}

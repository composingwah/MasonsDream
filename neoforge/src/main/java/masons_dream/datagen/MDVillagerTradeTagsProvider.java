package masons_dream.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.VillagerTradesTagsProvider;
import net.minecraft.tags.VillagerTradeTags;
import masons_dream.registry.MDVillagerTrades;

import java.util.concurrent.CompletableFuture;

public class MDVillagerTradeTagsProvider extends VillagerTradesTagsProvider {
    public MDVillagerTradeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @SuppressWarnings({"unchecked", "NullableProblems"})
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        this.tag(VillagerTradeTags.WANDERING_TRADER_UNCOMMON)
                .add(
                        MDVillagerTrades.WANDERING_TRADER_EMERALD_AMETHYST_CLUSTER,
                        MDVillagerTrades.WANDERING_TRADER_EMERALD_CITRINE_CLUSTER,
                        MDVillagerTrades.WANDERING_TRADER_EMERALD_EMERALD_CLUSTER,
                        MDVillagerTrades.WANDERING_TRADER_EMERALD_PRISMARINE_CRYSTAL_CLUSTER,
                        MDVillagerTrades.WANDERING_TRADER_EMERALD_BASIC_BIOME_STAFF
                );
        this.tag(VillagerTradeTags.CLERIC_LEVEL_2)
                .add(
                        MDVillagerTrades.CLERIC_2_MALACHITE_EMERALD
                );
        this.tag(VillagerTradeTags.CLERIC_LEVEL_4)
                .add(
                        MDVillagerTrades.CLERIC_4_EMERALD_AMETHYST,
                        MDVillagerTrades.CLERIC_4_EMERALD_CITRINE
                );
        this.tag(VillagerTradeTags.CLERIC_LEVEL_5)
                .add(
                        MDVillagerTrades.CLERIC_5_EMERALD_BIOME_CATALYST
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_1)
                .add(
                        MDVillagerTrades.MASON_1_EMERALD_CLUSTER_EMERALD
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_3)
                .add(
                        MDVillagerTrades.MASON_3_EMERALD_POLISHED_CALCITE,
                        MDVillagerTrades.MASON_3_EMERALD_POLISHED_BASALT,
                        MDVillagerTrades.MASON_3_EMERALD_HARDENED_MUD,
                        MDVillagerTrades.MASON_3_EMERALD_POLISHED_TUFF
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_4)
                .add(
                        MDVillagerTrades.MASON_4_EMERALD_PRIDE_BRICKS
                );
        this.tag(VillagerTradeTags.MASON_LEVEL_5)
                .add(
                        MDVillagerTrades.MASON_5_EMERALD_COAL_ADORNED_BRICKS,
                        MDVillagerTrades.MASON_5_EMERALD_LAPIS_ADORNED_BRICKS,
                        MDVillagerTrades.MASON_5_EMERALD_MALACHITE_ADORNED_BRICKS,
                        MDVillagerTrades.MASON_5_EMERALD_REDSTONE_ADORNED_BRICKS
                );
    }
}

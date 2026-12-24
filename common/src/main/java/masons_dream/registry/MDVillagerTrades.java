package masons_dream.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import masons_dream.Constants;

import java.util.List;
import java.util.Optional;

public class MDVillagerTrades {

    private static ResourceKey<VillagerTrade> resourceKey(String path) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Constants.id(path));
    }
    private static ResourceKey<VillagerTrade> wanderingTrader(String name) {
        return resourceKey("wandering_trader/" + name);
    }
    private static ResourceKey<VillagerTrade> cleric(String name, int level) {
        return resourceKey("cleric/" + level + "/" + name);
    }
    private static ResourceKey<VillagerTrade> mason(String name, int level) {
        return resourceKey("mason/" + level + "/" + name);
    }

    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_AMETHYST_CLUSTER = wanderingTrader("emerald_amethyst_cluster");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_CITRINE_CLUSTER = wanderingTrader("emerald_citrine_cluster");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_EMERALD_CLUSTER = wanderingTrader("emerald_emerald_cluster");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_PRISMARINE_CRYSTAL_CLUSTER = wanderingTrader("emerald_prismarine_crystal_cluster");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_BASIC_BIOME_STAFF = wanderingTrader("emerald_basic_biome_staff");

    public static final ResourceKey<VillagerTrade> CLERIC_2_MALACHITE_EMERALD = cleric("malachite_malachite", 2);
    public static final ResourceKey<VillagerTrade> CLERIC_4_EMERALD_AMETHYST = cleric("emerald_amethyst", 4);
    public static final ResourceKey<VillagerTrade> CLERIC_4_EMERALD_CITRINE = cleric("emerald_citrine", 4);
    public static final ResourceKey<VillagerTrade> CLERIC_5_EMERALD_BIOME_CATALYST = cleric("emerald_biome_catalyst", 5);

    public static final ResourceKey<VillagerTrade> MASON_1_EMERALD_CLUSTER_EMERALD = mason("emerald_cluster_emerald", 1);
    public static final ResourceKey<VillagerTrade> MASON_3_EMERALD_POLISHED_CALCITE = mason("emerald_polished_calcite", 3);
    public static final ResourceKey<VillagerTrade> MASON_3_EMERALD_POLISHED_BASALT = mason("emerald_polished_basalt", 3);
    public static final ResourceKey<VillagerTrade> MASON_3_EMERALD_HARDENED_MUD = mason("emerald_hardened_mud", 3);
    public static final ResourceKey<VillagerTrade> MASON_3_EMERALD_POLISHED_TUFF = mason("emerald_polished_tuff", 3);
    public static final ResourceKey<VillagerTrade> MASON_4_EMERALD_PRIDE_BRICKS = mason("emerald_pride_bricks", 4);
    public static final ResourceKey<VillagerTrade> MASON_5_EMERALD_LAPIS_ADORNED_BRICKS = mason("emerald_lapis_adorned_bricks", 5);
    public static final ResourceKey<VillagerTrade> MASON_5_EMERALD_MALACHITE_ADORNED_BRICKS = mason("emerald_malachite_adorned_bricks", 5);
    public static final ResourceKey<VillagerTrade> MASON_5_EMERALD_REDSTONE_ADORNED_BRICKS = mason("emerald_redstone_adorned_bricks", 5);
    public static final ResourceKey<VillagerTrade> MASON_5_EMERALD_COAL_ADORNED_BRICKS = mason("emerald_coal_adorned_bricks", 5);


    public static void bootstrap(BootstrapContext<VillagerTrade> context) {

        context.register(WANDERING_TRADER_EMERALD_AMETHYST_CLUSTER, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 3), new ItemStackTemplate(Items.AMETHYST_CLUSTER), 5, 1, 0.05F
        ).build());
        context.register(WANDERING_TRADER_EMERALD_CITRINE_CLUSTER, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 4), new ItemStackTemplate(MDBlocks.CITRINE_CLUSTER.item().get()), 5, 1, 0.05F
        ).build());
        context.register(WANDERING_TRADER_EMERALD_EMERALD_CLUSTER, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 7), new ItemStackTemplate(MDBlocks.EMERALD_CLUSTER.item().get()), 3, 1, 0.05F
        ).build());
        context.register(WANDERING_TRADER_EMERALD_PRISMARINE_CRYSTAL_CLUSTER, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 3), new ItemStackTemplate(MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.item().get()), 5, 1, 0.05F
        ).build());
        context.register(WANDERING_TRADER_EMERALD_BASIC_BIOME_STAFF, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 5), new ItemStackTemplate(MDItems.BASIC_BIOME_STAFF.get()), 1, 1, 0.05F
        ).build());

        context.register(CLERIC_2_MALACHITE_EMERALD, VillagerTrade.builder(
                new TradeCost(MDItems.MALACHITE.get(), 10), new ItemStackTemplate(Items.EMERALD), 10, 2, 0.05F
        ).build());
        context.register(CLERIC_4_EMERALD_AMETHYST, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(Items.AMETHYST_SHARD, 8), 10, 3, 0.05F
        ).build());
        context.register(CLERIC_4_EMERALD_CITRINE, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDItems.CITRINE_SHARD.get(), 8), 10, 3, 0.05F
        ).build());
        context.register(CLERIC_5_EMERALD_BIOME_CATALYST, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 5), new ItemStackTemplate(MDItems.BIOME_CATALYST.get()), 10, 8, 0.2F
        ).build());

        context.register(MASON_1_EMERALD_CLUSTER_EMERALD, VillagerTrade.builder(
                new TradeCost(MDBlocks.EMERALD_CLUSTER.item().get(), 1), new ItemStackTemplate(Items.EMERALD, 6), 16, 5, 0.1F
        ).build());
        context.register(MASON_3_EMERALD_HARDENED_MUD, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDBlocks.FIRED_MUD_BLOCK.item().get(), 16), 16, 10, 0.05F
        ).build());
        context.register(MASON_3_EMERALD_POLISHED_BASALT, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(Items.POLISHED_BASALT, 4), 16, 10, 0.05F
        ).build());
        context.register(MASON_3_EMERALD_POLISHED_CALCITE, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDBlocks.POLISHED_CALCITE.item().get(), 4), 16, 10, 0.05F
        ).build());
        context.register(MASON_3_EMERALD_POLISHED_TUFF, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(Items.POLISHED_TUFF, 4), 16, 10, 0.05F
        ).build());
        context.register(MASON_4_EMERALD_PRIDE_BRICKS, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDBlocks.PRIDE_BRICKS.item().get(), 16), 16, 10, 0.05F
        ).build());
        context.register(MASON_5_EMERALD_COAL_ADORNED_BRICKS, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDBlocks.COAL_ADORNED_BRICKS.item().get(), 16), 16, 5, 0.05F
        ).build());
        context.register(MASON_5_EMERALD_LAPIS_ADORNED_BRICKS, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDBlocks.LAPIS_ADORNED_BRICKS.item().get(), 8), 12, 10, 0.05F
        ).build());
        context.register(MASON_5_EMERALD_MALACHITE_ADORNED_BRICKS, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDBlocks.MALACHITE_ADORNED_BRICKS.item().get(), 12), 16, 7, 0.05F
        ).build());
        context.register(MASON_5_EMERALD_REDSTONE_ADORNED_BRICKS, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(MDBlocks.REDSTONE_ADORNED_BRICKS.item().get(), 10), 16, 8, 0.05F
        ).build());
    }
}

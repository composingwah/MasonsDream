package masons_dream.datagen;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.common.conditions.RegisteredCondition;
import org.jspecify.annotations.NonNull;
import masons_dream.blocks.MDHorizontalPaneBlock;
import masons_dream.blocks.MDDoorBlock;
import masons_dream.blocks.MDSlabBlock;
import masons_dream.blocks.gem.MDBuddingGemBlock;
import masons_dream.blocks.gem.MDGemClusterBlock;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.MDItems;
import masons_dream.services.NeoForgeRegistryHelper;

import java.util.Set;

public class MDBlockLootSubProvider extends BlockLootSubProvider {
    public MDBlockLootSubProvider(Context output) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected @NonNull Iterable<Block> getKnownBlocks() { // gets every new block from MasonsDream
        return NeoForgeRegistryHelper.BLOCKS.getEntries()
                .stream()
                .map(entry -> (Block) entry.value())
                .toList();
    }

    private LootTable.Builder onlyIfRegistered(Block block, LootTable.Builder builder) { // Checks if the block even exists
        return builder.withCondition(new RegisteredCondition<>(
                ResourceKey.create(Registries.BLOCK, BuiltInRegistries.BLOCK.getKey(block))
        ));
    }

    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, int min, int max) {
        HolderGetter<Enchantment> enchantments = output.lookup(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block,
                this.applyExplosionDecay(block, LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(ContextIntProviders.between(min, max)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

    protected void generate() { // generates reasonable BlockLootTables for every block
        getKnownBlocks().forEach(
                block -> {
                    if (block.getDescriptionId().contains(".glowstone")) { // glowstone-blocks should drop glowstone dust
                        if (block instanceof SlabBlock) {
                            this.add(block, onlyIfRegistered(block, createMultipleOreDrops(block, Items.GLOWSTONE_DUST, 1, 2)));
                        } else {
                            this.add(block, onlyIfRegistered(block, createMultipleOreDrops(block, Items.GLOWSTONE_DUST, 1, 4)));
                        }
                    } else if (block instanceof SlabBlock || block instanceof MDSlabBlock) {
                        this.add(block, onlyIfRegistered(block, createSlabItemTable(block)));
                    } else if (block instanceof DoorBlock || block instanceof MDDoorBlock) {
                        this.add(block, onlyIfRegistered(block, createDoorTable(block)));
                    } else if (block instanceof DropExperienceBlock || block instanceof RedStoneOreBlock) { // Adds the Ore drops
                        if (block.getDescriptionId().contains("coal_ore")) {
                            this.add(block, onlyIfRegistered(block, createOreDrop(block, Items.COAL)));
                        } else if (block.getDescriptionId().contains("iron_ore")) {
                            this.add(block, onlyIfRegistered(block, createOreDrop(block, Items.RAW_IRON)));
                        } else if (block.getDescriptionId().contains("copper_ore")) {
                            this.add(block, onlyIfRegistered(block, createCopperOreDrops(block)));
                        } else if (block.getDescriptionId().contains("gold_ore")) {
                            this.add(block, onlyIfRegistered(block, createOreDrop(block, Items.RAW_GOLD)));
                        } else if (block.getDescriptionId().contains("redstone_ore")) {
                            this.add(block, onlyIfRegistered(block, createRedstoneOreDrops(block)));
                        } else if (block.getDescriptionId().contains("emerald_ore")) {
                            this.add(block, onlyIfRegistered(block, createOreDrop(block, Items.EMERALD)));
                        } else if (block.getDescriptionId().contains("lapis_ore")) {
                            this.add(block, onlyIfRegistered(block, createLapisOreDrops(block)));
                        } else if (block.getDescriptionId().contains("diamond_ore")) {
                            this.add(block, onlyIfRegistered(block, createOreDrop(block, Items.DIAMOND)));
                        } else if (block.getDescriptionId().contains("malachite_ore")) {
                            this.add(block, onlyIfRegistered(block, createMultipleOreDrops(block, MDItems.MALACHITE.get(), 1, 4)));
                        }
                    } else if (block instanceof MDHorizontalPaneBlock && block.getDescriptionId().contains("glass")) {
                        this.add(block, onlyIfRegistered(block, createSilkTouchOnlyTable(block)));
                    } else if (block instanceof MDGemClusterBlock) {
                        if (block.defaultBlockState().is(MDBlocks.EMERALD_CLUSTER.block().get())) {
                            this.add(block, onlyIfRegistered(block, createMultipleOreDrops(block, Items.EMERALD, 1, 2)));
                        } else if (block.defaultBlockState().is(MDBlocks.CITRINE_CLUSTER.block().get())) {
                            this.add(block, onlyIfRegistered(block, createMultipleOreDrops(block, MDItems.CITRINE_SHARD.get(), 4, 4)));
                        } else if (block.defaultBlockState().is(MDBlocks.PRISMARINE_CRYSTAL_CLUSTER.block().get())) {
                            this.add(block, onlyIfRegistered(block, createMultipleOreDrops(block, Items.PRISMARINE_CRYSTALS, 4, 4)));
                        } else {
                            this.add(block, onlyIfRegistered(block, createSilkTouchOnlyTable(block)));
                        }
                    } else if (block instanceof MDBuddingGemBlock) {
                        if (block.getDescriptionId().contains("citrine")) {
                            this.add(block, onlyIfRegistered(
                                            block,
                                            LootTable.lootTable().withPool(
                                                    LootPool.lootPool()
                                                            .setRolls(ContextIntProviders.exactly(1))
                                                            .add(LootItem.lootTableItem(MDBlocks.CITRINE_BLOCK.item().get()))
                                                            .when(ExplosionCondition.survivesExplosion())
                                            )
                                    )
                            );
                        } else if (block.getDescriptionId().contains("emerald")) {
                            this.add(block, onlyIfRegistered(
                                            block,
                                            LootTable.lootTable().withPool(
                                                    LootPool.lootPool()
                                                            .setRolls(ContextIntProviders.exactly(1))
                                                            .add(LootItem.lootTableItem(MDBlocks.RAW_EMERALD.item().get()))
                                                            .when(ExplosionCondition.survivesExplosion())
                                            )
                                    )
                            );
                        } else if (block.getDescriptionId().contains("prismarine")) {
                            this.add(block, onlyIfRegistered(
                                            block,
                                            LootTable.lootTable().withPool(
                                                    LootPool.lootPool()
                                                            .setRolls(ContextIntProviders.exactly(1))
                                                            .add(LootItem.lootTableItem(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get()))
                                                            .when(ExplosionCondition.survivesExplosion())
                                            )
                                    )
                            );
                        } else {
                            this.add(block, onlyIfRegistered(block, noDrop()));
                        }
                    } else {
                        this.add(block, onlyIfRegistered(
                                        block,
                                        LootTable.lootTable().withPool(
                                                LootPool.lootPool()
                                                        .setRolls(ContextIntProviders.exactly(1))
                                                        .add(LootItem.lootTableItem(block))
                                                        .when(ExplosionCondition.survivesExplosion())
                                        )
                                )
                        );
                        // most blocks drop themselves
                    }
                }
        );
    }
}

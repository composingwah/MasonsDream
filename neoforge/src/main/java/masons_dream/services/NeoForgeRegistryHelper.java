package masons_dream.services;

import com.mojang.serialization.MapCodec;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDCreativeTabContents;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.*;
import masons_dream.Constants;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

@SuppressWarnings("NullableProblems")
public class NeoForgeRegistryHelper implements IRegistryHelper {

    record TabEntry(ResourceKey<CreativeModeTab> tab, TabInsertion mode, Supplier<ItemStack> anchor, List<Supplier<ItemStack>> entries) {}

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Constants.MOD_ID);
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Constants.MOD_ID);
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Constants.MOD_ID);
    private static final List<TabEntry> PENDING =
            new ArrayList<>();
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Constants.MOD_ID);
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(BuiltInRegistries.FEATURE, Constants.MOD_ID);
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Constants.MOD_ID);

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
        CREATIVE_MODE_TABS.register(eventBus);
        eventBus.addListener(NeoForgeRegistryHelper::onBuildTabContents);
        eventBus.addListener(NeoForgeRegistryHelper::removeTabContents);
        DATA_COMPONENTS.register(eventBus);
        FEATURES.register(eventBus);
        LOOT_MODIFIERS.register(eventBus);
    }

    @Override
    public <T extends Block> RegistryHandle<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> block) {
        Identifier id = Constants.id(name);
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(name, block);
        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public T get() {
                return deferredBlock.get();
            }

        };
    }

    @Override
    public <T extends BlockItem> RegistryHandle<T> registerBlockItem(String name, RegistryHandle<? extends Block> block, BiFunction<Block, Item.Properties, T> item) {
        return registerItem(name, properties -> item.apply(block.get(), properties));
    }

    @Override
    public <T extends Item> RegistryHandle<T> registerItem(String name, Function<Item.Properties, T> item) {
        Identifier id = Constants.id(name);
        DeferredItem<T> deferredItem = ITEMS.registerItem(name, item);
        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public T get() {
                return deferredItem.get();
            }
        };
    }

    @Override
    public void addBlockAlias(Identifier oldId, Identifier newId) {
        BLOCKS.addAlias(oldId, newId);
    }

    @Override
    public void addItemAlias(Identifier oldId, Identifier newId) {
        ITEMS.addAlias(oldId, newId);
    }

    @Override
    public RegistryHandle<CreativeModeTab> registerCreativeTab(String name, Supplier<ItemStack> icon, Consumer<CreativeTabOutput> entries) {
        Identifier id = Constants.id(name);
        DeferredHolder<CreativeModeTab, CreativeModeTab> deferredTab = CREATIVE_MODE_TABS.register(name,
                () -> CreativeModeTab.builder()
                        .title(Component.translatable("itemGroup." + Constants.MOD_ID + name))
                        .icon(icon)
                        .displayItems((_, output) -> entries.accept(output::accept))
                        .build());
        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public CreativeModeTab get() {
                return deferredTab.get();
            }
        };
    }

    @Override
    public void addToCreativeTab(ResourceKey<CreativeModeTab> tab, TabInsertion mode, Supplier<ItemStack> anchor, List<Supplier<ItemStack>> entries) {
        PENDING.add(new TabEntry(tab, mode, anchor, entries));
    }

    private static void onBuildTabContents(BuildCreativeModeTabContentsEvent event) {
        if (!MDConfigAccess.modifyCreativeModeTabs()) return;
        var vis = CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
        for (TabEntry e : PENDING) {
            if (!event.getTabKey().equals(e.tab())) continue;
            for (Supplier<ItemStack> entry : e.entries()) {
                ItemStack stack = entry.get();
                ItemStack anchor = e.anchor().get();
                if (event.getParentEntries().contains(stack)) continue;
                switch (e.mode()) {
                    case APPEND -> event.accept(stack, vis);
                    case PREPEND -> event.insertFirst(stack, vis);
                    case AFTER -> {
                        if (event.getParentEntries().contains(anchor)) event.insertAfter(anchor, stack, vis);
                        else event.accept(stack, vis);
                    }
                    case BEFORE -> {
                        if (event.getParentEntries().contains(anchor)) event.insertBefore(anchor, stack, vis);
                        else event.accept(stack, vis);
                    }
                }
            }
        }
    }

    private static void removeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (!MDCreativeTabContents.removeItemsFromTabs()) return;
        event.removeIf(MDCreativeTabContents::itemDisabled,
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }

    @Override
    public <T extends Holder<?>> RegistryHandle<DataComponentType<T>> registerDataComponentType(String name,
                                                                                                UnaryOperator<DataComponentType.Builder<T>> builder) {
        DeferredHolder<DataComponentType<?>, DataComponentType<T>> deferredDataComponentType= DATA_COMPONENTS.register(name, ()
                -> builder.apply(DataComponentType.builder()).build());
        Identifier id = Constants.id(name);
        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public DataComponentType<T> get() {
                return deferredDataComponentType.get();
            }
        };
    }

    @Override
    public RegistryHandle<DataComponentType<Integer>> registerIntegerDataComponentType(String name, UnaryOperator<DataComponentType.Builder<Integer>> builder) {
        DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> deferredDataComponentType= DATA_COMPONENTS.register(name, ()
                -> builder.apply(DataComponentType.builder()).build());
        Identifier id = Constants.id(name);
        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public DataComponentType<Integer> get() {
                return deferredDataComponentType.get();
            }
        };
    }

    @Override
    public <T extends Feature<?>> RegistryHandle<T> registerFeature(String name, Supplier<T> feature) {
        Identifier id = Constants.id(name);
        DeferredHolder<Feature<?>, T> holder = FEATURES.register(name, feature);
        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public T get() {
                return holder.get();
            }
        };
    }

}
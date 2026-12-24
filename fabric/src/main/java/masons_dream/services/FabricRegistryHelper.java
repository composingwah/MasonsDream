package masons_dream.services;

import com.mojang.serialization.MapCodec;
import masons_dream.config.MDConfigAccess;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;
import masons_dream.Constants;
import masons_dream.services.types.IRegistryHelper;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.*;

public class FabricRegistryHelper implements IRegistryHelper {
    @Override
    public <T extends Block> RegistryHandle<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> block) {
        ResourceKey<Block> key = IRegistryHelper.blockKey(name);
        Identifier id = key.identifier();
        T registered = Registry.register(BuiltInRegistries.BLOCK, id, block.apply(BlockBehaviour.Properties.of().setId(key)));

        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public T get() {
                return registered;
            }
        };
    }

    @Override
    public <T extends BlockItem> RegistryHandle<T> registerBlockItem(String name, RegistryHandle<? extends Block> block, BiFunction<Block, Item.Properties, T> item) {
        return registerItem(name, properties -> item.apply(block.get(), properties));
    }

    @Override
    public <T extends Item> RegistryHandle<T> registerItem(String name, Function<Item.Properties, T> item) {
        ResourceKey<Item> key = IRegistryHelper.itemKey(name);
        Identifier id = key.identifier();
        T registered = Registry.register(BuiltInRegistries.ITEM, id,
                item.apply(new Item.Properties().setId(key)));

        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public T get() {
                return registered;
            }
        };
    }

    @Override
    public void addBlockAlias(Identifier oldId, Identifier newId) {
        if (BuiltInRegistries.BLOCK.containsKey(oldId)) return;
        BuiltInRegistries.BLOCK.addAlias(oldId, newId);
    }

    @Override
    public void addItemAlias(Identifier oldId, Identifier newId) {
        if (BuiltInRegistries.ITEM.containsKey(oldId)) return;
        BuiltInRegistries.ITEM.addAlias(oldId, newId);
    }

    @Override
    public RegistryHandle<CreativeModeTab> registerCreativeTab(String name, Supplier<ItemStack> icon, Consumer<CreativeTabOutput> entries) {
        Identifier id = Constants.id(name);
        CreativeModeTab registered = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id, FabricCreativeModeTab.builder()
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
                return registered;
            }
        };
    }

    @Override
    public void addToCreativeTab(ResourceKey<CreativeModeTab> tab, TabInsertion mode, Supplier<ItemStack> anchor, List<Supplier<ItemStack>> entries) {
        CreativeModeTabEvents.modifyOutputEvent(tab).register(
                output -> {
                    if (!MDConfigAccess.modifyCreativeModeTabs()) return;
                    List<ItemStack> toAdd = entries.stream().map(Supplier::get).toList();
                    switch (mode) {
                        case APPEND -> toAdd.forEach(output::accept);
                        case PREPEND -> toAdd.forEach(output::prepend);
                        case BEFORE -> output.insertBefore(anchor.get().getItem(), toAdd);
                        case AFTER -> output.insertAfter(anchor.get().getItem(), toAdd.reversed());
                    }
                }
        );
    }

    @Override
    public <T extends Holder<?>> RegistryHandle<DataComponentType<T>> registerDataComponentType(
            String name, UnaryOperator<DataComponentType.Builder<T>> builder) {
        Identifier id = Constants.id(name);
        DataComponentType<T> registered = Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id,
                builder.apply(DataComponentType.builder()).build());

        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public DataComponentType<T> get() {
                return registered;
            }
        };
    }

    @Override
    public RegistryHandle<DataComponentType<Integer>> registerIntegerDataComponentType(
            String name, UnaryOperator<DataComponentType.Builder<Integer>> builder) {
        Identifier id = Constants.id(name);
        DataComponentType<Integer> registered = Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id,
                builder.apply(DataComponentType.builder()).build());

        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public DataComponentType<Integer> get() {
                return registered;
            }
        };
    }

    @Override
    public <T extends Feature> RegistryHandle<MapCodec<T>> registerFeatureType(String name, Supplier<MapCodec<T>> codec) {
        Identifier id = Constants.id(name);
        MapCodec<T> registered = Registry.register(BuiltInRegistries.FEATURE_TYPE, id, codec.get());

        return new RegistryHandle<>() {
            @Override
            public Identifier id() {
                return id;
            }

            @Override
            public MapCodec<T> get() {
                return registered;
            }
        };
    }
}
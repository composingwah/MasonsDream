package masons_dream.services.types;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;
import masons_dream.Constants;
import masons_dream.services.util.BlockWithItemRegistryHandle;
import masons_dream.services.util.RegistryHandle;

import java.util.List;
import java.util.function.*;


public interface IRegistryHelper {
    default <T extends Block> BlockWithItemRegistryHandle<T> registerBlockWithItem(String name, Function<BlockBehaviour.Properties, T> block) {
        return registerBlockWithItem(name, block, (BlockItem::new));
    }

    default <T extends Block> BlockWithItemRegistryHandle<T> registerBlockWithItem(String name, Function<BlockBehaviour.Properties, T> block, BiFunction<Block, Item.Properties, BlockItem> item) {
        RegistryHandle<T> blockHandle = registerBlock(name,block);
        RegistryHandle<BlockItem> itemHandle = registerBlockItem(name,blockHandle, item);
        return new BlockWithItemRegistryHandle<>(blockHandle, itemHandle);
    }

    <T extends Block> RegistryHandle<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> block);

    <T extends BlockItem> RegistryHandle<T> registerBlockItem(String name, RegistryHandle<? extends Block> block, BiFunction<Block, Item.Properties, T> item);

    <T extends Item> RegistryHandle<T> registerItem(String name, Function<Item.Properties, T> item);

    void addBlockAlias(Identifier oldId, Identifier newId);

    void addItemAlias(Identifier oldId, Identifier newId);

    RegistryHandle<CreativeModeTab> registerCreativeTab(String name, Supplier<ItemStack> icon, Consumer<CreativeTabOutput> entries);

    enum TabInsertion {
        APPEND,
        PREPEND,
        BEFORE,
        AFTER
    }

    void addToCreativeTab(ResourceKey<CreativeModeTab> tab, TabInsertion mode, Supplier<ItemStack> anchor, List<Supplier<ItemStack>> entries);

    default void addHandlesToCreativeTab(ResourceKey<CreativeModeTab> tab, TabInsertion mode,
                                  Supplier<ItemStack> anchor,
                                  List<? extends RegistryHandle<? extends ItemLike>> entries) {
        addToCreativeTab(tab, mode, anchor,
                entries.stream().map(h -> (Supplier<ItemStack>) () -> new ItemStack(h.get())).toList());
    }

    <T extends Holder<?>> RegistryHandle<DataComponentType<T>> registerDataComponentType(String name, UnaryOperator<DataComponentType.Builder<T>> builder);

    RegistryHandle<DataComponentType<Integer>> registerIntegerDataComponentType(String name, UnaryOperator<DataComponentType.Builder<Integer>> builder);

    static ResourceKey<Block> blockKey(String name) {
        return ResourceKey.create(Registries.BLOCK, Constants.id(name));
    }
    static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(Registries.ITEM, Constants.id(name));
    }

    <T extends Feature> RegistryHandle<MapCodec<T>> registerFeatureType(String name, Supplier<MapCodec<T>> feature);

    @FunctionalInterface
    interface CreativeTabOutput {
        void accept(ItemLike itemLike);
    }
}

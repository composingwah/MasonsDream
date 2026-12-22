package masons_dream.datagen;

import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.item.BOPItems;
import com.google.common.collect.ImmutableMap;
import masons_dream.configConditions.ModuleEnabledCondition;
import masons_dream.registry.compat.DropsBackport.*;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.BlockFamily.Variant;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.NeoForgeConditions;
import net.rebel459.drops_backport.registry.DBBlocks;
import net.regions_unexplored.registry.RUBlocks;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import masons_dream.Constants;
import masons_dream.config.MDConfigAccess;
import masons_dream.registry.MDBlockFamilies;
import masons_dream.registry.MDBlocks;
import masons_dream.registry.MDItemTags;
import masons_dream.registry.MDItems;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlockFamilies;
import masons_dream.registry.compat.BiomesOPlenty.MDCompatBOPBlocks;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlockFamilies;
import masons_dream.registry.compat.NaturesSpirit.MDCompatNSBlocks;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlockFamilies;
import masons_dream.registry.compat.RegionsUnexplored.MDCompatRUBlocks;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@SuppressWarnings({"RedundantCast", "SameParameterValue", "NullableProblems"})
public class MDRecipeProvider extends RecipeProvider {
    @FunctionalInterface
    interface ModFamilyRecipeProvider {
        RecipeBuilder create(MDRecipeProvider var1, ItemLike var2, ItemLike var3);
    }

    protected MDRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    protected RecipeOutput outputIfRegistered(ItemLike result) {
        return this.outputIfNotHidden(result).withConditions(
                NeoForgeConditions.itemRegistered(BuiltInRegistries.ITEM.getKey(result.asItem()))
        );
    }
    protected RecipeOutput outputIfRegistered(ItemLike result, ItemLike resource) {
        return this.outputIfBothNotHidden(result, resource).withConditions(
                NeoForgeConditions.itemRegistered(BuiltInRegistries.ITEM.getKey(result.asItem())),
                NeoForgeConditions.itemRegistered(BuiltInRegistries.ITEM.getKey(resource.asItem()))
        );
    }
    protected RecipeOutput outputIfNotHidden(ItemLike result) {
        return this.outputIfBothNotHidden(result, Items.AIR);
    }
    protected RecipeOutput outputIfBothNotHidden(ItemLike result, ItemLike resource) {
        Set<ICondition> conditions = new HashSet<>();
        if (MDItemTagProvider.isColoredBlock(result) || MDItemTagProvider.isColoredBlock(resource)) {
            conditions.add(new ModuleEnabledCondition("colored_blocks_enabled"));
        }
        if (MDItemTagProvider.isGemOrResourcesBlock(result) || MDItemTagProvider.isGemOrResourcesBlock(resource)) {
            conditions.add(new ModuleEnabledCondition("gem_and_resource_blocks_enabled"));
        }
        if (MDItemTagProvider.isSnowOrIceBlock(result) || MDItemTagProvider.isSnowOrIceBlock(resource)) {
            conditions.add(new ModuleEnabledCondition("snow_and_ice_blocks_enabled"));
        }
        if (MDItemTagProvider.isMossyBlock(result) || MDItemTagProvider.isMossyBlock(resource)) {
            conditions.add(new ModuleEnabledCondition("mossy_blocks_enabled"));
        }
        if (MDItemTagProvider.isFenceOrFenceGate(result) || MDItemTagProvider.isFenceOrFenceGate(resource)) {
            conditions.add(new ModuleEnabledCondition("fences_enabled"));
        }
        if (MDItemTagProvider.isButtonOrPressurePlate(result) || MDItemTagProvider.isButtonOrPressurePlate(resource)) {
            conditions.add(new ModuleEnabledCondition("buttons_and_pressure_plates_enabled"));
        }
        return this.output.withConditions(conditions.toArray(ICondition[]::new));
    }

    protected static String getItemName(ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem()).getPath();
    }

    protected static ResourceKey<Recipe<?>> getItemResource(ItemLike itemLike, String suffix) {
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(
                Constants.MOD_ID, getItemName(itemLike) + suffix)
        );
    }
    protected static ResourceKey<Recipe<?>> getItemResource(ItemLike itemLike) {
        return getItemResource(itemLike, "");
    }

    private static final Map<Variant, ModFamilyRecipeProvider> SHAPE_BUILDERS = ImmutableMap.<Variant, ModFamilyRecipeProvider>builder()
            .put(Variant.BUTTON, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.buttonBuilder(result, Ingredient.of(base)))
            .put(Variant.CHISELED, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.CUT, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.cutBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.DOOR, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.doorBuilder(result, Ingredient.of(base)))
            .put(Variant.CUSTOM_FENCE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceBuilder(result, Ingredient.of(base)))
            .put(Variant.FENCE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceBuilder(result, Ingredient.of(base)))
            .put(Variant.CUSTOM_FENCE_GATE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceGateBuilder(result, Ingredient.of(base)))
            .put(Variant.FENCE_GATE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.fenceGateBuilder(result, Ingredient.of(base)))
            .put(Variant.SIGN, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.signBuilder(result, Ingredient.of(base)))
            .put(Variant.SLAB, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.slabBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.STAIRS, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.stairBuilder(result, Ingredient.of(base)))
            .put(Variant.PRESSURE_PLATE, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.pressurePlateBuilder(RecipeCategory.REDSTONE, result, Ingredient.of(base)))
            .put(Variant.POLISHED, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.polishedBuilder(RecipeCategory.BUILDING_BLOCKS, result, Ingredient.of(base)))
            .put(Variant.TRAPDOOR, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.trapdoorBuilder(result, Ingredient.of(base)))
            .put(Variant.WALL, (ModFamilyRecipeProvider) (context, result, base) ->
                    context.wallBuilder(RecipeCategory.DECORATIONS, result, Ingredient.of(base)))
            .build();

    @Override
    protected void generateRecipes(final BlockFamily family, final @NonNull FeatureFlagSet flagSet) { // Generates reasonable recipes for each block in all blockFamilies
        family.getVariants().forEach((variant, result) -> {
                    if (result.requiredFeatures().isSubsetOf(flagSet)) {
                        ModFamilyRecipeProvider recipeFunction = (ModFamilyRecipeProvider) SHAPE_BUILDERS.get(variant);
                        ItemLike base = this.getBaseBlockForCrafting(family, variant);
                        if (variant != Variant.FENCE && variant != Variant.FENCE_GATE && variant != Variant.CUSTOM_FENCE && variant != Variant.CUSTOM_FENCE_GATE) {
                            // Fence and Fence Gate Recipes are generated manually
                            if (recipeFunction != null) {
                                RecipeBuilder builder = recipeFunction.create(this, result, base);
                                family.getRecipeGroupPrefix().ifPresent(prefix -> builder.group(prefix + (variant == Variant.CUT ? "" : "_" + variant.getRecipeGroup())));
                                builder.unlockedBy((String) family.getRecipeUnlockedBy().orElseGet(() -> getHasName(base)), this.has(base));
                                builder.save(this.outputIfRegistered(result));
                            }
                        }

                        if (variant == Variant.CRACKED) {
                            this.smeltingResultFromBase(result, base);
                        }
                        if (variant == Variant.BRICKS) {
                            this.polished(RecipeCategory.BUILDING_BLOCKS, result, base);
                        }
                        if (family.shouldGenerateStonecutterRecipe()) {
                            // Generates Stonecutter Recipes for reasonable variants
                            if (variant == Variant.SLAB
                                    || variant == Variant.STAIRS
                                    || variant == Variant.WALL
                                    || variant == Variant.CUT
                                    || variant == Variant.BRICKS
                                    || variant == Variant.POLISHED
                                    || variant == Variant.COBBLED
                                    || variant == Variant.MOSAIC
                                    || variant == Variant.TILES
                                    || variant == Variant.CHISELED) {
                                int count = variant == Variant.SLAB ? 2 : 1;
                                if (variant == Variant.CHISELED) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, this.getBaseBlockForCrafting(family, Variant.SLAB));
                                } else {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, count);
                                }
                                // Generates stonecutter recipes also from other, less processed materials
                                if (family == MDBlockFamilies.STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.STONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COBBLESTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.STONE_BRICKS, count);
                                } else if (family == MDBlockFamilies.MOSSY_STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_STONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MOSSY_COBBLESTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MOSSY_STONE_BRICKS, count);
                                } else if (family == MDBlockFamilies.MOSSY_POLISHED_DEEPSLATE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_DEEPSLATE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_DEEPSLATE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_COBBLED_DEEPSLATE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DEEPSLATE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.BLACKSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BLACKSTONE_BRICKS, count);
                                } else if (family == MDBlockFamilies.POLISHED_GILDED_BLACKSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                } else if (family == MDBlockFamilies.GILDED_BLACKSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), count);
                                } else if (family == MDBlockFamilies.GILDED_BLACKSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GILDED_BLACKSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.GILDED_BLACKSTONE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.TUFF_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF_BRICKS, count);
                                } else if (family == MDBlockFamilies.COBBLED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_TUFF, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.TUFF_BRICKS, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.TUFF_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_POLISHED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_TUFF.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_TUFF_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_TUFF_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_TUFF_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_COBBLED_TUFF) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_TUFF.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_TUFF_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_TUFF_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.GRANITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                } else if (family == MDBlockFamilies.GRANITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.GRANITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.COBBLED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_GRANITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.GRANITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.GRANITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_POLISHED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_GRANITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_GRANITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_GRANITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_GRANITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_COBBLED_GRANITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_GRANITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_GRANITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_GRANITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.DIORITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                } else if (family == MDBlockFamilies.DIORITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.DIORITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.COBBLED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_DIORITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.DIORITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.DIORITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_POLISHED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DIORITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_DIORITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_DIORITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DIORITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_COBBLED_DIORITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DIORITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DIORITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DIORITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.ANDESITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                } else if (family == MDBlockFamilies.ANDESITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.ANDESITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.COBBLED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_ANDESITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.ANDESITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.ANDESITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_POLISHED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_ANDESITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_ANDESITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_ANDESITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_ANDESITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_COBBLED_ANDESITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_ANDESITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_ANDESITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_ANDESITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                } else if (family == MDBlockFamilies.CALCITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_CALCITE.item().get(), count);
                                } else if (family == MDBlockFamilies.CALCITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CALCITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.COBBLED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CALCITE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CALCITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CALCITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_POLISHED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_CALCITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_CALCITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_CALCITE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_CALCITE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_COBBLED_CALCITE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_CALCITE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_CALCITE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_CALCITE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                } else if (family == MDBlockFamilies.DRIPSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                } else if (family == MDBlockFamilies.DRIPSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.DRIPSTONE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.COBBLED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.DRIPSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.DRIPSTONE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.DRIPSTONE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_POLISHED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_DRIPSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_DRIPSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MOSSY_COBBLED_DRIPSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MOSSY_DRIPSTONE_TILES.item().get(), count);
                                } else if (family == MDBlockFamilies.END_STONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.END_STONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.END_STONE_BRICKS, count);
                                } else if (family == MDBlockFamilies.POLISHED_NETHERRACK) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                } else if (family == MDBlockFamilies.NETHERRACK_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_NETHERRACK.item().get(), count);
                                } else if (family == MDBlockFamilies.NETHERRACK_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.NETHERRACK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_NETHERRACK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.NETHERRACK_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_MAGMA) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                } else if (family == MDBlockFamilies.MAGMA_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_MAGMA_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.MAGMA_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MAGMA_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_MAGMA_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MAGMA_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.MUD_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_MUD, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.MUD_BRICKS, count);
                                } else if (family == MDBlockFamilies.BASALT) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                } else if (family == MDBlockFamilies.POLISHED_BASALT) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                } else if (family == MDBlockFamilies.BASALT_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BASALT, count);
                                } else if (family == MDBlockFamilies.BASALT_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.POLISHED_BASALT, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.BASALT_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.CUT_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                } else if (family == MDBlockFamilies.SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_SANDSTONE, count);
                                } else if (family == MDBlockFamilies.SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.CUT_RED_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                } else if (family == MDBlockFamilies.RED_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_RED_SANDSTONE, count);
                                } else if (family == MDBlockFamilies.RED_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CUT_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.SMOOTH_RED_SANDSTONE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.RED_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.CUT_SOUL_SANDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.SOUL_SANDSTONE.item().get(), count);
                                } else if (family == MDBlockFamilies.SOUL_SANDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CUT_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), count);
                                } else if (family == MDBlockFamilies.SOUL_SANDSTONE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CUT_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.SOUL_SANDSTONE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_PRISMARINE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PRISMARINE, count);
                                } else if (family == MDBlockFamilies.PRISMARINE_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PRISMARINE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_PRISMARINE.block().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_OBSIDIAN) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                } else if (family == MDBlockFamilies.OBSIDIAN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_OBSIDIAN.item().get(), count);
                                } else if (family == MDBlockFamilies.OBSIDIAN_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_OBSIDIAN.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.OBSIDIAN_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_CRYING_OBSIDIAN) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                } else if (family == MDBlockFamilies.CRYING_OBSIDIAN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), count);
                                } else if (family == MDBlockFamilies.CRYING_OBSIDIAN_TILES) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.CRYING_OBSIDIAN, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CRYING_OBSIDIAN_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.QUARTZ_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.QUARTZ_BLOCK, count);
                                } else if (family == MDBlockFamilies.LAPIS_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.LAPIS_BLOCK, count);
                                } else if (family == MDBlockFamilies.POLISHED_COAL) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COAL_BLOCK, count);
                                } else if (family == MDBlockFamilies.POLISHED_COAL_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.COAL_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_COAL_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_REDSTONE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.REDSTONE_BLOCK, count);
                                } else if (family == MDBlockFamilies.POLISHED_REDSTONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.REDSTONE_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_REDSTONE_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.MALACHITE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.MALACHITE_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_AMETHYST) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.AMETHYST_BLOCK, count);
                                } else if (family == MDBlockFamilies.POLISHED_AMETHYST_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.AMETHYST_BLOCK, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_AMETHYST_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_CITRINE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CITRINE_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_CITRINE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CITRINE_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_CITRINE_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_EMERALD) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.RAW_EMERALD.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_EMERALD_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.RAW_EMERALD.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_EMERALD.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_PRISMARINE_CRYSTAL) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.POLISHED_PRISMARINE_CRYSTAL_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.HARDENED_RESIN_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.HARDENED_RESIN_BLOCK.item().get(), count);
                                } else if (family == MDBlockFamilies.BONE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.BONE_MOSAIC.item().get(), count);
                                } else if (family == MDBlockFamilies.BONE_MOSAIC) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.BONE_BRICKS.item().get(), count);
                                } else if (family == MDBlockFamilies.CUT_PACKED_ICE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_ICE, count);
                                } else if (family == MDBlockFamilies.PACKED_ICE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.PACKED_ICE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CUT_PACKED_ICE.item().get(), count);
                                } else if (family == MDBlockFamilies.CUT_BLUE_ICE) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLUE_ICE, count);
                                } else if (family == MDBlockFamilies.BLUE_ICE_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, Blocks.BLUE_ICE, count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CUT_BLUE_ICE.item().get(), count);
                                } else if (family == MDBlockFamilies.CUT_PACKED_SNOW) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.PACKED_SNOW.item().get(), count);
                                } else if (family == MDBlockFamilies.PACKED_SNOW_BRICKS) {
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.PACKED_SNOW.item().get(), count);
                                    this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDBlocks.CUT_PACKED_SNOW.item().get(), count);
                                }
                                if (MDConfigAccess.bopCompat()) { //BOP Compat
                                    if (family == MDCompatBOPBlockFamilies.CUT_WHITE_SANDSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                    } else if (family == MDCompatBOPBlockFamilies.WHITE_SANDSTONE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_WHITE_SANDSTONE, count);
                                    } else if (family == MDCompatBOPBlockFamilies.WHITE_SANDSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_WHITE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatBOPBlocks.WHITE_SANDSTONE_BRICKS.item().get(), count);
                                    } else if (family == MDCompatBOPBlockFamilies.CUT_ORANGE_SANDSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                    } else if (family == MDCompatBOPBlockFamilies.ORANGE_SANDSTONE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_ORANGE_SANDSTONE, count);
                                    } else if (family == MDCompatBOPBlockFamilies.ORANGE_SANDSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_ORANGE_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatBOPBlocks.ORANGE_SANDSTONE_BRICKS.item().get(), count);
                                    } else if (family == MDCompatBOPBlockFamilies.CUT_BLACK_SANDSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                    } else if (family == MDCompatBOPBlockFamilies.BLACK_SANDSTONE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_BLACK_SANDSTONE, count);
                                    } else if (family == MDCompatBOPBlockFamilies.BLACK_SANDSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.CUT_BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.SMOOTH_BLACK_SANDSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatBOPBlocks.BLACK_SANDSTONE_BRICKS.item().get(), count);
                                    } else if (family == MDCompatBOPBlockFamilies.BRIMSTONE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), count);
                                    } else if (family == MDCompatBOPBlockFamilies.BRIMSTONE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BRIMSTONE, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.BRIMSTONE_BRICKS, count);
                                    } else if (family == MDCompatBOPBlockFamilies.POLISHED_ROSE_QUARTZ) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ROSE_QUARTZ_BLOCK, count);
                                    } else if (family == MDCompatBOPBlockFamilies.POLISHED_ROSE_QUARTZ_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, BOPBlocks.ROSE_QUARTZ_BLOCK, count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), count);
                                    }
                                }
                                if (MDConfigAccess.ruCompat()) {
                                    if (family == MDCompatRUBlockFamilies.POLISHED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                    } else if (family == MDCompatRUBlockFamilies.CHALK_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                    } else if (family == MDCompatRUBlockFamilies.CHALK_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK_BRICKS.get());
                                    } else if (family == MDCompatRUBlockFamilies.COBBLED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.POLISHED_CHALK.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.CHALK_BRICKS.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.CHALK_TILES.item().get());
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_POLISHED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_CHALK_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_CHALK_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_COBBLED_CHALK) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.POLISHED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                    } else if (family == MDCompatRUBlockFamilies.ARGILLITE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.POLISHED_ARGILLITE.item().get());
                                    } else if (family == MDCompatRUBlockFamilies.ARGILLITE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.POLISHED_ARGILLITE.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.ARGILLITE_BRICKS.item().get());
                                    } else if (family == MDCompatRUBlockFamilies.COBBLED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.ARGILLITE.get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.POLISHED_ARGILLITE.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.ARGILLITE_BRICKS.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.ARGILLITE_TILES.item().get());
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_POLISHED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_ARGILLITE_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_ARGILLITE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.MOSSY_COBBLED_ARGILLITE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.POLISHED_COBALT_OBSIDIAN) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.COBALT_OBSIDIAN_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.item().get(), count);
                                    } else if (family == MDCompatRUBlockFamilies.COBALT_OBSIDIAN_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, RUBlocks.COBALT_OBSIDIAN.get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.POLISHED_COBALT_OBSIDIAN.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatRUBlocks.COBALT_OBSIDIAN_BRICKS.item().get(), count);
                                    }
                                }
                                if (MDConfigAccess.dbpCompat()) {
                                    if (family == MDCompatDBBlockFamilies.SULFUR_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.SULFUR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.POLISHED_SULFUR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.SULFUR_BRICKS.getBase().asItem(), count);
                                    } else if (family == MDCompatDBBlockFamilies.CINNABAR_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.CINNABAR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.POLISHED_CINNABAR.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, DBBlocks.CINNABAR_BRICKS.getBase().asItem(), count);
                                    }
                                }
                                if (MDConfigAccess.naturesSpiritCompat()) {
                                    if (family == MDCompatNSBlockFamilies.MOSSY_POLISHED_TRAVERTINE) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), count);
                                    } else if (family == MDCompatNSBlockFamilies.MOSSY_TRAVERTINE_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.TRAVERTINE.getMossyBricks().asItem(), count);
                                    } else if (family == MDCompatNSBlockFamilies.COBBLED_CHERT) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getBase().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getChiseled().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getPolished().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getBricks().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getCrackedBricks().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getTiles().asItem(), count);
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, NSBlocks.CHERT.getCrackedTiles().asItem(), count);
                                    } else if (family == MDCompatNSBlockFamilies.MOSSY_COBBLED_CHERT) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_CHERT_TILES.item().get());
                                    } else if (family == MDCompatNSBlockFamilies.MOSSY_POLISHED_CHERT) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_CHERT.item().get());
                                    } else if (family == MDCompatNSBlockFamilies.MOSSY_CHERT_BRICKS) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
                                    } else if (family == MDCompatNSBlockFamilies.MOSSY_CHERT_TILES) {
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
                                        this.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, MDCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get());
                                    }
                                }
                            }
                        }
                    }
                }
        );
    }

    protected void mossy(ItemLike result, ItemLike base) { // Crafting recipe for mossy blocks like mossy cobblestone
        this.shapeless(RecipeCategory.BUILDING_BLOCKS, result)
                .requires(Blocks.STONE).requires(Ingredient.of(Blocks.MOSS_BLOCK, Blocks.VINE))
                .group("making_mossy")
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base), getItemResource(result, "_from_moss"));
    }

    protected void adornedBricks(ItemLike result, ItemLike material) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result)
                .define('b', Tags.Items.BRICKS_NORMAL).define('m', material)
                .pattern("bm").pattern("mb").group("adorned_bricks")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result));
    }

    @SuppressWarnings("UnnecessaryToStringCall")
    protected void adornedBricks(ItemLike result, TagKey<Item> material) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result)
                .define('b', Tags.Items.BRICKS_NORMAL).define('m', material)
                .pattern("bm").pattern("mb").group("adorned_bricks")
                .unlockedBy("has" + material.toString(), this.has(material))
                .save(this.outputIfRegistered(result), getItemResource(result));
    }

    protected void fence(ItemLike result, ItemLike material, ItemLike stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("msm").pattern("msm").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result));
    }

    protected void fence(ItemLike result, ItemLike material, TagKey<Item> stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("msm").pattern("msm").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result));
    }

    protected void fenceGate(ItemLike result, ItemLike material, ItemLike stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("sms").pattern("sms").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result));
    }

    protected void fenceGate(ItemLike result, ItemLike material, TagKey<Item> stick, int count) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result, count)
                .define('s', stick).define('m', material)
                .pattern("sms").pattern("sms").group("fences")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result));
    }

    protected void smelting(ItemLike result, ItemLike material, RecipeCategory category, CookingBookCategory cookingCategory, float experience, int cookingTime) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(material), category, cookingCategory, result, experience, cookingTime)
                .group("misc")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result, "_from_smelting"));
    }

    protected void smelting(ItemLike result, ItemLike material, RecipeCategory category, CookingBookCategory cookingCategory, float experience, int cookingTime, ItemLike unlockedBy) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(material), category, cookingCategory, result, experience, cookingTime)
                .group("misc")
                .unlockedBy(getHasName(unlockedBy), this.has(unlockedBy))
                .save(this.outputIfRegistered(result, material), getItemResource(result, "_from_smelting"));
    }

    @SuppressWarnings("unused")
    protected void blasting(ItemLike result, ItemLike material, RecipeCategory category, CookingBookCategory cookingCategory, float experience, int cookingTime) {
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(material), category, cookingCategory, result, experience, cookingTime)
                .group("misc")
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result, "_from_blasting"));
    }

    protected void horizontalPane(ItemLike result, ItemLike pane, ItemLike unlockedBy) {
        this.shaped(RecipeCategory.DECORATIONS, result, 3)
                .define('p', pane)
                .pattern("ppp").group("horizontal_panes")
                .unlockedBy(getHasName(unlockedBy), this.has(unlockedBy))
                .save(this.outputIfRegistered(result, pane), getItemResource(result));
        this.shaped(RecipeCategory.DECORATIONS, pane, 3)
                .define('p', result)
                .pattern("p").pattern("p").pattern("p").group("horizontal_panes_reverse")
                .unlockedBy(getHasName(unlockedBy), this.has(unlockedBy))
                .save(this.outputIfRegistered(result, pane), getItemResource(pane, "_from_horizontal_pane"));
    }

    protected void coloredLamps(ItemLike result, TagKey<Item> itemTag, ItemLike dye) {
        this.shapeless(RecipeCategory.DECORATIONS, result)
                .requires(dye)
                .requires(itemTag)
                .group("lamp_dyeing")
                .unlockedBy(getHasName(Blocks.REDSTONE_LAMP), this.has(MDItemTags.LAMPS))
                .save(this.outputIfRegistered(result), getItemResource(result, "_from_dyeing"));
    }

    protected void coloredWool(ItemLike result, TagKey<Item> itemTag, ItemLike dye) {
        this.shapeless(RecipeCategory.DECORATIONS, result)
                .requires(dye)
                .requires(itemTag)
                .group("wool_dyeing")
                .unlockedBy(getHasName(Blocks.WHITE_WOOL), this.has(ItemTags.WOOL))
                .save(this.outputIfRegistered(result), getItemResource(result, "_from_dyeing"));
    }

    protected void prideColor(ItemLike result, ItemLike uncolored) { // Custom crafting Recipe for blocks like pride bricks
        this.shaped(RecipeCategory.DECORATIONS, result)
                .define('p', Items.PINK_DYE)
                .define('r', Items.RED_DYE)
                .define('o', Items.ORANGE_DYE)
                .define('y', Items.YELLOW_DYE)
                .define('g', Items.GREEN_DYE)
                .define('c', Items.CYAN_DYE)
                .define('b', Items.BLUE_DYE)
                .define('v', Items.PURPLE_DYE)
                .define('a', uncolored)
                .pattern("roy")
                .pattern("pag")
                .pattern("vbc")
                .unlockedBy(getHasName(Blocks.BRICKS), this.has(Blocks.BRICKS))
                .save(this.outputIfRegistered(result, uncolored), getItemResource(result, "_from_coloring"));
    }

    protected void pillar(ItemLike pillar, ItemLike base) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, pillar)
                .define('b', base)
                .pattern("b")
                .pattern("b")
                .group("pillars")
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(pillar, base), getItemResource(pillar));
    }

    protected void smeltingResultFromBase(ItemLike result, ItemLike base) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(base), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, result, 0.1F, 200)
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base), getItemResource(result, "_from_smelting_" + getItemName(base)));
    }

    protected void polished(RecipeCategory category, ItemLike result, ItemLike base) {
        this.polishedBuilder(category, result, Ingredient.of(base))
                .unlockedBy(getHasName(base), this.has(base))
                .save(this.outputIfRegistered(result, base), getItemResource(result, "_from_polishing_" + getItemName(base)));
    }

    protected void oreSmelting(List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String group) {
        this.oreCooking(SmeltingRecipe::new, smeltables, craftingCategory, cookingCategory, result, experience, cookingTime, group, "_from_smelting");
    }

    protected void oreBlasting(List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String group) {
        this.oreCooking(BlastingRecipe::new, smeltables, craftingCategory, cookingCategory, result, experience, cookingTime, group, "_from_blasting");
    }

    protected <T extends AbstractCookingRecipe> void oreCooking(AbstractCookingRecipe.Factory<T> factory, List<ItemLike> smeltables, RecipeCategory craftingCategory, CookingBookCategory cookingCategory, ItemLike result, float experience, int cookingTime, String group, String fromDesc) {
        for(ItemLike item : smeltables) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(item), craftingCategory, cookingCategory, result, experience, cookingTime, factory).group(group)
                    .unlockedBy(getHasName(item), this.has(item))
                    .save(this.outputIfRegistered(result, item), getItemResource(result, fromDesc + "_" + getItemName(item)));
        }
    }

    protected void oneToOneConversionRecipe(ItemLike product, ItemLike resource, @Nullable String group) {
        this.oneToOneConversionRecipe(product, resource, group, 1);
    }

    protected void oneToOneConversionRecipe(ItemLike product, ItemLike resource, @Nullable String group, int productCount) {
        this.shapeless(RecipeCategory.MISC, product, productCount).requires(resource).group(group)
                .unlockedBy(getHasName(resource), this.has(resource))
                .save(this.outputIfRegistered(product, resource), getItemResource(product, "_from_one_to_one"));
    }
    
    protected void resourceDecrafting(ItemLike product, TagKey<Item> fullBlocks, TagKey<Item> slabs, ItemLike base, int fullCount, int slabCount) {
        this.shapeless(RecipeCategory.MISC, product, fullCount)
                .requires(fullBlocks)
                .unlockedBy(getHasName(base), this.has(fullBlocks))
                .save(this.outputIfRegistered(product, base).withConditions(
                        new ModuleEnabledCondition("resource_block_recycling")
                ), getItemResource(product, "_from_decrafting_blocks"));
        this.shapeless(RecipeCategory.MISC, product, slabCount)
                .requires(slabs)
                .unlockedBy(getHasName(base), this.has(slabs))
                .save(this.outputIfRegistered(product, base).withConditions(
                        new ModuleEnabledCondition("resource_block_recycling")
                ), getItemResource(product, "_from_decrafting_slabs"));
    }

    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike material, int count) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(material), category, result, count)
                .unlockedBy(getHasName(material), this.has(material))
                .save(this.outputIfRegistered(result, material), getItemResource(result, "_from_stonecutting_" + getItemName(material)));
    }

    protected void stonecutterResultFromBase(RecipeCategory category, ItemLike result, ItemLike material) {
        stonecutterResultFromBase(category, result, material, 1);
    }

    protected void coloredGlowingRod(Item rod, Item dye) {
        shaped(RecipeCategory.DECORATIONS, rod, 4)
                .define('r', Items.BLAZE_ROD).define('c', Items.POPPED_CHORUS_FRUIT).define('d', dye)
                .pattern("drd")
                .pattern("dcd")
                .unlockedBy(getHasName(Items.CHORUS_FRUIT), this.has(Items.POPPED_CHORUS_FRUIT))
                .save(outputIfRegistered(rod), getItemResource(rod));
        shapeless(RecipeCategory.DECORATIONS, rod)
                .requires(MDItemTags.GLOWING_RODS)
                .requires(dye)
                .unlockedBy(getHasName(Items.END_ROD), this.has(MDItemTags.GLOWING_RODS))
                .save(outputIfRegistered(rod), getItemResource(rod, "_from_dyeing"));
    }

    protected void buildRecipes() {

        generateForEnabledBlockFamilies(FeatureFlagSet.of(FeatureFlags.VANILLA)); // Auto-generate crafting recipes for blocks in blockFamilies

        // Manually generate custom crafting recipes:

        //Stone Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.STONE_TILES.item().get(), Blocks.COBBLESTONE);
        fence(MDBlocks.STONE_TILE_FENCE.item().get(), MDBlocks.STONE_TILES.item().get(), Tags.Items.COBBLESTONES_NORMAL, 6);
        fenceGate(MDBlocks.STONE_TILE_FENCE_GATE.item().get(), MDBlocks.STONE_TILES.item().get(), Tags.Items.COBBLESTONES_NORMAL, 2);

        //Mossy Stone Set
        mossy(MDBlocks.MOSSY_STONE.item().get(), Blocks.STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE, MDBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_SLAB, MDBlocks.MOSSY_STONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_STAIRS, MDBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_COBBLESTONE_WALL, MDBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICKS, MDBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_SLAB, MDBlocks.MOSSY_STONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_STAIRS, MDBlocks.MOSSY_STONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.MOSSY_STONE_BRICK_WALL, MDBlocks.MOSSY_STONE.item().get());
        mossy(MDBlocks.MOSSY_SMOOTH_STONE.item().get(), Blocks.SMOOTH_STONE);
        mossy(MDBlocks.MOSSY_STONE_TILES.item().get(), MDBlocks.STONE_TILES.item().get());
        fence(MDBlocks.MOSSY_STONE_TILE_FENCE.item().get(), MDBlocks.MOSSY_STONE_TILES.item().get(), Tags.Items.COBBLESTONES_MOSSY, 6);
        fenceGate(MDBlocks.MOSSY_STONE_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_STONE_TILES.item().get(), Tags.Items.COBBLESTONES_MOSSY, 2);

        //Deepslate Set
        fence(MDBlocks.DEEPSLATE_TILE_FENCE.item().get(), Blocks.DEEPSLATE_TILES, Tags.Items.COBBLESTONES_DEEPSLATE, 6);
        fenceGate(MDBlocks.DEEPSLATE_TILE_FENCE_GATE.item().get(), Blocks.DEEPSLATE_TILES, Tags.Items.COBBLESTONES_DEEPSLATE, 2);

        //Mossy Deepslate Set

        mossy(MDBlocks.MOSSY_DEEPSLATE.item().get(), Blocks.DEEPSLATE);
        mossy(MDBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), Blocks.COBBLED_DEEPSLATE);
        mossy(MDBlocks.MOSSY_POLISHED_DEEPSLATE.item().get(), Blocks.POLISHED_DEEPSLATE);
        mossy(MDBlocks.MOSSY_DEEPSLATE_BRICKS.item().get(), Blocks.DEEPSLATE_BRICKS);
        mossy(MDBlocks.MOSSY_DEEPSLATE_TILES.item().get(), Blocks.DEEPSLATE_TILES);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), MDBlocks.MOSSY_DEEPSLATE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), MDBlocks.MOSSY_POLISHED_DEEPSLATE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), MDBlocks.MOSSY_DEEPSLATE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), MDBlocks.MOSSY_DEEPSLATE_TILES.item().get());
        smelting(MDBlocks.MOSSY_DEEPSLATE.item().get(), MDBlocks.MOSSY_COBBLED_DEEPSLATE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDBlocks.MOSSY_DEEPSLATE_TILE_FENCE.item().get(), MDBlocks.MOSSY_DEEPSLATE_TILES.item().get(), MDBlocks.MOSSY_DEEPSLATE.item().get(), 6);
        fence(MDBlocks.MOSSY_DEEPSLATE_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_DEEPSLATE_TILES.item().get(), MDBlocks.MOSSY_DEEPSLATE.item().get(), 2);

        //Blackstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.BLACKSTONE_TILES.item().get(), Blocks.POLISHED_BLACKSTONE_BRICKS);
        fence(MDBlocks.BLACKSTONE_TILE_FENCE.item().get(), MDBlocks.BLACKSTONE_TILES.item().get(), Blocks.BLACKSTONE, 6);
        fenceGate(MDBlocks.BLACKSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.BLACKSTONE_TILES.item().get(), Blocks.BLACKSTONE, 2);

        //Gilded Blackstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_GILDED_BLACKSTONE.item().get(), Blocks.GILDED_BLACKSTONE);
        fence(MDBlocks.GILDED_BLACKSTONE_TILE_FENCE.item().get(), MDBlocks.GILDED_BLACKSTONE_TILES.item().get(), Blocks.GILDED_BLACKSTONE, 6);
        fenceGate(MDBlocks.GILDED_BLACKSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.GILDED_BLACKSTONE_TILES.item().get(), Blocks.GILDED_BLACKSTONE, 2);

        //Tuff Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_TUFF.item().get(), Blocks.TUFF);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_TUFF.item().get(), Blocks.POLISHED_TUFF);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_TUFF.item().get(), Blocks.TUFF_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_TUFF.item().get(), MDBlocks.TUFF_TILES.item().get());
        smelting(Blocks.TUFF, MDBlocks.COBBLED_TUFF.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.TUFF_TILES.item().get(), Blocks.TUFF_BRICKS);
        fence(MDBlocks.TUFF_TILE_FENCE.item().get(), MDBlocks.TUFF_TILES.item().get(), Blocks.TUFF, 6);
        fenceGate(MDBlocks.TUFF_TILE_FENCE_GATE.item().get(), MDBlocks.TUFF_TILES.item().get(), Blocks.TUFF, 2);

        //Mossy Tuff Set

        mossy(MDBlocks.MOSSY_TUFF.item().get(), Blocks.TUFF);
        mossy(MDBlocks.MOSSY_COBBLED_TUFF.item().get(), MDBlocks.COBBLED_TUFF.item().get());
        mossy(MDBlocks.MOSSY_POLISHED_TUFF.item().get(), Blocks.POLISHED_TUFF);
        mossy(MDBlocks.MOSSY_TUFF_BRICKS.item().get(), Blocks.TUFF_BRICKS);
        mossy(MDBlocks.MOSSY_TUFF_TILES.item().get(), MDBlocks.TUFF_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_TUFF.item().get(), MDBlocks.MOSSY_TUFF.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_TUFF.item().get(), MDBlocks.MOSSY_POLISHED_TUFF.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_TUFF.item().get(), MDBlocks.MOSSY_TUFF_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_TUFF.item().get(), MDBlocks.MOSSY_TUFF_TILES.item().get());
        smelting(MDBlocks.MOSSY_TUFF.item().get(), MDBlocks.MOSSY_COBBLED_TUFF.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDBlocks.MOSSY_TUFF_TILE_FENCE.item().get(), MDBlocks.MOSSY_TUFF_TILES.item().get(), MDBlocks.MOSSY_TUFF.item().get(), 6);
        fence(MDBlocks.MOSSY_TUFF_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_TUFF_TILES.item().get(), MDBlocks.MOSSY_TUFF.item().get(), 2);

        //Granite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_GRANITE.item().get(), Blocks.GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_GRANITE.item().get(), Blocks.POLISHED_GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_GRANITE.item().get(), MDBlocks.GRANITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_GRANITE.item().get(), MDBlocks.GRANITE_TILES.item().get());
        smelting(Blocks.GRANITE, MDBlocks.COBBLED_GRANITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_GRANITE_WALL.item().get(), Blocks.GRANITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.GRANITE_BRICKS.item().get(), Blocks.GRANITE);
        fence(MDBlocks.GRANITE_TILE_FENCE.item().get(), MDBlocks.GRANITE_TILES.item().get(), Blocks.GRANITE, 6);
        fenceGate(MDBlocks.GRANITE_TILE_FENCE_GATE.item().get(), MDBlocks.GRANITE_TILES.item().get(), Blocks.GRANITE, 2);

        //Mossy Granite Set

        mossy(MDBlocks.MOSSY_GRANITE.item().get(), Blocks.GRANITE);
        mossy(MDBlocks.MOSSY_COBBLED_GRANITE.item().get(), MDBlocks.COBBLED_GRANITE.item().get());
        mossy(MDBlocks.MOSSY_POLISHED_GRANITE.item().get(), Blocks.POLISHED_GRANITE);
        mossy(MDBlocks.MOSSY_GRANITE_BRICKS.item().get(), MDBlocks.GRANITE_BRICKS.item().get());
        mossy(MDBlocks.MOSSY_GRANITE_TILES.item().get(), MDBlocks.GRANITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_GRANITE.item().get(), MDBlocks.MOSSY_GRANITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_GRANITE.item().get(), MDBlocks.MOSSY_POLISHED_GRANITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_GRANITE.item().get(), MDBlocks.MOSSY_GRANITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_GRANITE.item().get(), MDBlocks.MOSSY_GRANITE_TILES.item().get());
        smelting(MDBlocks.MOSSY_GRANITE.item().get(), MDBlocks.MOSSY_COBBLED_GRANITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDBlocks.MOSSY_GRANITE_TILE_FENCE.item().get(), MDBlocks.MOSSY_GRANITE_TILES.item().get(), MDBlocks.MOSSY_GRANITE.item().get(), 6);
        fence(MDBlocks.MOSSY_GRANITE_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_GRANITE_TILES.item().get(), MDBlocks.MOSSY_GRANITE.item().get(), 2);

        //Diorite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DIORITE.item().get(), Blocks.DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DIORITE.item().get(), Blocks.POLISHED_DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DIORITE.item().get(), MDBlocks.DIORITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DIORITE.item().get(), MDBlocks.DIORITE_TILES.item().get());
        smelting(Blocks.DIORITE, MDBlocks.COBBLED_DIORITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_DIORITE_WALL.item().get(), Blocks.DIORITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.DIORITE_BRICKS.item().get(), Blocks.DIORITE);
        fence(MDBlocks.DIORITE_TILE_FENCE.item().get(), MDBlocks.DIORITE_TILES.item().get(), Blocks.DIORITE, 6);
        fenceGate(MDBlocks.DIORITE_TILE_FENCE_GATE.item().get(), MDBlocks.DIORITE_TILES.item().get(), Blocks.DIORITE, 2);

        //Mossy Diorite Set

        mossy(MDBlocks.MOSSY_DIORITE.item().get(), Blocks.DIORITE);
        mossy(MDBlocks.MOSSY_COBBLED_DIORITE.item().get(), MDBlocks.COBBLED_DIORITE.item().get());
        mossy(MDBlocks.MOSSY_POLISHED_DIORITE.item().get(), Blocks.POLISHED_DIORITE);
        mossy(MDBlocks.MOSSY_DIORITE_BRICKS.item().get(), MDBlocks.DIORITE_BRICKS.item().get());
        mossy(MDBlocks.MOSSY_DIORITE_TILES.item().get(), MDBlocks.DIORITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DIORITE.item().get(), MDBlocks.MOSSY_DIORITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DIORITE.item().get(), MDBlocks.MOSSY_POLISHED_DIORITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DIORITE.item().get(), MDBlocks.MOSSY_DIORITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DIORITE.item().get(), MDBlocks.MOSSY_DIORITE_TILES.item().get());
        smelting(MDBlocks.MOSSY_DIORITE.item().get(), MDBlocks.MOSSY_COBBLED_DIORITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDBlocks.MOSSY_DIORITE_TILE_FENCE.item().get(), MDBlocks.MOSSY_DIORITE_TILES.item().get(), MDBlocks.MOSSY_DIORITE.item().get(), 6);
        fence(MDBlocks.MOSSY_DIORITE_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_DIORITE_TILES.item().get(), MDBlocks.MOSSY_DIORITE.item().get(), 2);

        //Andesite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_ANDESITE.item().get(), Blocks.ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_ANDESITE.item().get(), Blocks.POLISHED_ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_ANDESITE.item().get(), MDBlocks.ANDESITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_ANDESITE.item().get(), MDBlocks.ANDESITE_TILES.item().get());
        smelting(Blocks.ANDESITE, MDBlocks.COBBLED_ANDESITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_ANDESITE_WALL.item().get(), Blocks.ANDESITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.ANDESITE_BRICKS.item().get(), Blocks.ANDESITE);
        fence(MDBlocks.ANDESITE_TILE_FENCE.item().get(), MDBlocks.ANDESITE_TILES.item().get(), Blocks.ANDESITE, 6);
        fenceGate(MDBlocks.ANDESITE_TILE_FENCE_GATE.item().get(), MDBlocks.ANDESITE_TILES.item().get(), Blocks.ANDESITE, 2);

        //Mossy Andesite Set

        mossy(MDBlocks.MOSSY_ANDESITE.item().get(), Blocks.ANDESITE);
        mossy(MDBlocks.MOSSY_COBBLED_ANDESITE.item().get(), MDBlocks.COBBLED_ANDESITE.item().get());
        mossy(MDBlocks.MOSSY_POLISHED_ANDESITE.item().get(), Blocks.POLISHED_ANDESITE);
        mossy(MDBlocks.MOSSY_ANDESITE_BRICKS.item().get(), MDBlocks.ANDESITE_BRICKS.item().get());
        mossy(MDBlocks.MOSSY_ANDESITE_TILES.item().get(), MDBlocks.ANDESITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_ANDESITE.item().get(), MDBlocks.MOSSY_ANDESITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_ANDESITE.item().get(), MDBlocks.MOSSY_POLISHED_ANDESITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_ANDESITE.item().get(), MDBlocks.MOSSY_ANDESITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_ANDESITE.item().get(), MDBlocks.MOSSY_ANDESITE_TILES.item().get());
        smelting(MDBlocks.MOSSY_ANDESITE.item().get(), MDBlocks.MOSSY_COBBLED_ANDESITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDBlocks.MOSSY_ANDESITE_TILE_FENCE.item().get(), MDBlocks.MOSSY_ANDESITE_TILES.item().get(), MDBlocks.MOSSY_ANDESITE.item().get(), 6);
        fence(MDBlocks.MOSSY_ANDESITE_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_ANDESITE_TILES.item().get(), MDBlocks.MOSSY_ANDESITE.item().get(), 2);

        //Calcite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_CALCITE.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_CALCITE.item().get(), MDBlocks.POLISHED_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_CALCITE.item().get(), MDBlocks.CALCITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_CALCITE.item().get(), MDBlocks.CALCITE_TILES.item().get());
        smelting(Blocks.CALCITE, MDBlocks.COBBLED_CALCITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_CALCITE.item().get(), Blocks.CALCITE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_CALCITE.item().get(), Blocks.CALCITE);
        fence(MDBlocks.CALCITE_TILE_FENCE.item().get(), MDBlocks.CALCITE_TILES.item().get(), Blocks.CALCITE, 6);
        fenceGate(MDBlocks.CALCITE_TILE_FENCE_GATE.item().get(), MDBlocks.CALCITE_TILES.item().get(), Blocks.CALCITE, 2);

        //Mossy Calcite Set

        mossy(MDBlocks.MOSSY_CALCITE.item().get(), Blocks.CALCITE);
        mossy(MDBlocks.MOSSY_COBBLED_CALCITE.item().get(), MDBlocks.COBBLED_CALCITE.item().get());
        mossy(MDBlocks.MOSSY_POLISHED_CALCITE.item().get(), MDBlocks.POLISHED_CALCITE.item().get());
        mossy(MDBlocks.MOSSY_CALCITE_BRICKS.item().get(), MDBlocks.CALCITE_BRICKS.item().get());
        mossy(MDBlocks.MOSSY_CALCITE_TILES.item().get(), MDBlocks.CALCITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_CALCITE.item().get(), MDBlocks.MOSSY_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_CALCITE.item().get(), MDBlocks.MOSSY_POLISHED_CALCITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_CALCITE.item().get(), MDBlocks.MOSSY_CALCITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_CALCITE.item().get(), MDBlocks.MOSSY_CALCITE_TILES.item().get());
        smelting(MDBlocks.MOSSY_CALCITE.item().get(), MDBlocks.MOSSY_COBBLED_CALCITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDBlocks.MOSSY_CALCITE_TILE_FENCE.item().get(), MDBlocks.MOSSY_CALCITE_TILES.item().get(), MDBlocks.MOSSY_CALCITE.item().get(), 6);
        fence(MDBlocks.MOSSY_CALCITE_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_CALCITE_TILES.item().get(), MDBlocks.MOSSY_CALCITE.item().get(), 2);

        //Dripstone Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DRIPSTONE.item().get(), MDBlocks.POLISHED_DRIPSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DRIPSTONE.item().get(), MDBlocks.DRIPSTONE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.COBBLED_DRIPSTONE.item().get(), MDBlocks.DRIPSTONE_TILES.item().get());
        smelting(Blocks.DRIPSTONE_BLOCK, MDBlocks.COBBLED_DRIPSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_DRIPSTONE.item().get(), Blocks.DRIPSTONE_BLOCK);
        fence(MDBlocks.DRIPSTONE_TILE_FENCE.item().get(), MDBlocks.DRIPSTONE_TILES.item().get(), Blocks.DRIPSTONE_BLOCK, 6);
        fenceGate(MDBlocks.DRIPSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.DRIPSTONE_TILES.item().get(), Blocks.DRIPSTONE_BLOCK, 2);

        //Mossy Dripstone Set

        mossy(MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), Blocks.DRIPSTONE_BLOCK);
        mossy(MDBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), MDBlocks.COBBLED_DRIPSTONE.item().get());
        mossy(MDBlocks.MOSSY_POLISHED_DRIPSTONE.item().get(), MDBlocks.POLISHED_DRIPSTONE.item().get());
        mossy(MDBlocks.MOSSY_DRIPSTONE_BRICKS.item().get(), MDBlocks.DRIPSTONE_BRICKS.item().get());
        mossy(MDBlocks.MOSSY_DRIPSTONE_TILES.item().get(), MDBlocks.DRIPSTONE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), MDBlocks.MOSSY_POLISHED_DRIPSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), MDBlocks.MOSSY_DRIPSTONE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), MDBlocks.MOSSY_DRIPSTONE_TILES.item().get());
        smelting(MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), MDBlocks.MOSSY_COBBLED_DRIPSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDBlocks.MOSSY_DRIPSTONE_TILE_FENCE.item().get(), MDBlocks.MOSSY_DRIPSTONE_TILES.item().get(), MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), 6);
        fence(MDBlocks.MOSSY_DRIPSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.MOSSY_DRIPSTONE_TILES.item().get(), MDBlocks.MOSSY_DRIPSTONE_BLOCK.item().get(), 2);

        //Endstone Set
        smelting(MDBlocks.SMOOTH_END_STONE.item().get(), Blocks.END_STONE, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE_BRICKS);
        fence(MDBlocks.END_STONE_TILE_FENCE.item().get(), MDBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE, 6);
        fenceGate(MDBlocks.END_STONE_TILE_FENCE_GATE.item().get(), MDBlocks.END_STONE_TILES.item().get(), Blocks.END_STONE, 2);

        //Netherrack Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_NETHERRACK.item().get(), Blocks.NETHERRACK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_NETHERRACK.item().get(), Blocks.NETHERRACK);
        fence(MDBlocks.NETHERRACK_TILE_FENCE.item().get(), MDBlocks.NETHERRACK_TILES.item().get(), Blocks.NETHERRACK, 6);
        fenceGate(MDBlocks.NETHERRACK_TILE_FENCE_GATE.item().get(), MDBlocks.NETHERRACK_TILES.item().get(), Blocks.NETHERRACK, 2);

        //Magma Set
        fence(MDBlocks.MAGMA_TILE_FENCE.item().get(), MDBlocks.MAGMA_TILES.item().get(), Blocks.MAGMA_BLOCK, 6);
        fenceGate(MDBlocks.MAGMA_TILE_FENCE_GATE.item().get(), MDBlocks.MAGMA_TILES.item().get(), Blocks.MAGMA_BLOCK, 2);

        //Packed Mud Set
        smelting(MDBlocks.FIRED_MUD_BLOCK.item().get(), Blocks.PACKED_MUD, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MUD_TILES.item().get(), Blocks.MUD_BRICKS);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MUD_TILES.item().get(), Blocks.MUD_BRICKS);
        fence(MDBlocks.MUD_TILE_FENCE.item().get(), MDBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD, 6);
        fenceGate(MDBlocks.MUD_TILE_FENCE_GATE.item().get(), MDBlocks.MUD_TILES.item().get(), Blocks.PACKED_MUD, 2);

        //Basalt Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.BASALT, Blocks.SMOOTH_BASALT);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_BASALT, Blocks.SMOOTH_BASALT);
        fence(MDBlocks.BASALT_TILE_FENCE.item().get(), MDBlocks.BASALT_TILES.item().get(), Blocks.BASALT, 4);
        fenceGate(MDBlocks.BASALT_TILE_FENCE_GATE.item().get(), MDBlocks.BASALT_TILES.item().get(), Blocks.BASALT, 2);

        //Sandstone Set
        fence(MDBlocks.SANDSTONE_TILE_FENCE.item().get(), MDBlocks.SANDSTONE_TILES.item().get(), Blocks.SANDSTONE, 6);
        fenceGate(MDBlocks.SANDSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.SANDSTONE_TILES.item().get(), Blocks.SANDSTONE, 2);

        //Red Sandstone Set
        fence(MDBlocks.RED_SANDSTONE_TILE_FENCE.item().get(), MDBlocks.RED_SANDSTONE_TILES.item().get(), Blocks.RED_SANDSTONE, 6);
        fenceGate(MDBlocks.RED_SANDSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.RED_SANDSTONE_TILES.item().get(), Blocks.RED_SANDSTONE, 2);

        //Soul Sandstone Set
        shaped(RecipeCategory.BUILDING_BLOCKS, MDBlocks.SOUL_SANDSTONE.item().get(), 1)
                .define('s', Ingredient.of(Blocks.SOUL_SAND, Blocks.SOUL_SOIL))
                .pattern("ss").pattern("ss")
                .group("soul_sand").unlockedBy(getHasName(Blocks.SOUL_SAND), this.has(Blocks.SOUL_SAND))
                .save(outputIfRegistered(MDBlocks.SOUL_SANDSTONE.item().get()), getItemResource(MDBlocks.SOUL_SANDSTONE.item().get()));
        smelting(MDBlocks.SMOOTH_SOUL_SANDSTONE.item().get(), MDBlocks.SOUL_SANDSTONE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS,
                0.5F, 200);
        fence(MDBlocks.SOUL_SANDSTONE_TILE_FENCE.item().get(), MDBlocks.SOUL_SANDSTONE_TILES.item().get(), MDBlocks.SOUL_SANDSTONE.item().get(), 6);
        fenceGate(MDBlocks.SOUL_SANDSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.SOUL_SANDSTONE_TILES.item().get(), MDBlocks.SOUL_SANDSTONE.item().get(), 2);

        //Prismarine
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_PRISMARINE.item().get(), Blocks.PRISMARINE);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.PRISMARINE_TILES.item().get(), MDBlocks.POLISHED_PRISMARINE.item().get());
        fence(MDBlocks.PRISMARINE_TILE_FENCE.item().get(), MDBlocks.PRISMARINE_TILES.item().get(), Items.PRISMARINE_SHARD, 6);
        fenceGate(MDBlocks.PRISMARINE_TILE_FENCE_GATE.item().get(), MDBlocks.PRISMARINE_TILES.item().get(), Items.PRISMARINE_SHARD, 2);

        //Obsidian
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_OBSIDIAN.item().get(), Blocks.OBSIDIAN);
        fence(MDBlocks.OBSIDIAN_TILE_FENCE.item().get(), MDBlocks.OBSIDIAN_TILES.item().get(), Blocks.OBSIDIAN, 6);
        fenceGate(MDBlocks.OBSIDIAN_TILE_FENCE_GATE.item().get(), MDBlocks.OBSIDIAN_TILES.item().get(), Blocks.OBSIDIAN, 2);

        //Crying Obsidian
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_CRYING_OBSIDIAN.item().get(), Blocks.CRYING_OBSIDIAN);
        fence(MDBlocks.CRYING_OBSIDIAN_TILE_FENCE.item().get(), MDBlocks.CRYING_OBSIDIAN_TILES.item().get(), Blocks.CRYING_OBSIDIAN, 6);
        fenceGate(MDBlocks.CRYING_OBSIDIAN_TILE_FENCE_GATE.item().get(), MDBlocks.CRYING_OBSIDIAN_TILES.item().get(), Blocks.CRYING_OBSIDIAN, 2);

        //Bricks Set
        fence(MDBlocks.BRICK_FENCE.item().get(), Blocks.BRICKS, Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.BRICK_FENCE_GATE.item().get(), Blocks.BRICKS, Tags.Items.BRICKS_NORMAL, 2);

        //Pride Bricks Set
        prideColor(MDBlocks.PRIDE_BRICKS.item().get(), Blocks.BRICKS);
        prideColor(MDBlocks.PRIDE_BRICK_SLAB.item().get(), Blocks.BRICK_SLAB);
        prideColor(MDBlocks.PRIDE_BRICK_STAIRS.item().get(), Blocks.BRICK_STAIRS);
        prideColor(MDBlocks.PRIDE_BRICK_WALL.item().get(), Blocks.BRICK_WALL);
        prideColor(MDBlocks.PRIDE_BRICK_FENCE.item().get(), MDBlocks.BRICK_FENCE.item().get());
        prideColor(MDBlocks.PRIDE_BRICK_FENCE_GATE.item().get(), MDBlocks.BRICK_FENCE_GATE.item().get());
        fence(MDBlocks.PRIDE_BRICK_FENCE.item().get(), MDBlocks.PRIDE_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.PRIDE_BRICK_FENCE_GATE.item().get(), MDBlocks.PRIDE_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Resin Set

        smelting(MDBlocks.HARDENED_RESIN_BLOCK.item().get(), Blocks.RESIN_BLOCK, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);

        fence(MDBlocks.HARDENED_RESIN_FENCE.item().get(), MDBlocks.HARDENED_RESIN_BLOCK.item().get(), Items.RESIN_CLUMP, 6);
        fence(MDBlocks.HARDENED_RESIN_FENCE_GATE.item().get(), MDBlocks.HARDENED_RESIN_BLOCK.item().get(), Items.RESIN_CLUMP, 2);

        fence(MDBlocks.RESIN_BRICK_FENCE.item().get(), Blocks.RESIN_BRICKS, Tags.Items.BRICKS_RESIN, 6);
        fenceGate(MDBlocks.RESIN_BRICK_FENCE_GATE.item().get(), Blocks.RESIN_BRICKS, Tags.Items.BRICKS_RESIN, 2);

        //Nether Bricks Set
        fenceGate(MDBlocks.NETHER_BRICK_FENCE_GATE.item().get(), Blocks.NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 2);

        //Red Nether Bricks Set
        fence(MDBlocks.RED_NETHER_BRICK_FENCE.item().get(), Blocks.RED_NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 6);
        fenceGate(MDBlocks.RED_NETHER_BRICK_FENCE_GATE.item().get(), Blocks.RED_NETHER_BRICKS, Tags.Items.BRICKS_NETHER, 2);

        //Purpur Set
        fence(MDBlocks.PURPUR_FENCE.item().get(), Blocks.PURPUR_BLOCK, Items.POPPED_CHORUS_FRUIT, 6);
        fenceGate(MDBlocks.PURPUR_FENCE_GATE.item().get(), Blocks.PURPUR_BLOCK, Items.POPPED_CHORUS_FRUIT, 2);

        //Quartz Set
        fence(MDBlocks.QUARTZ_FENCE.item().get(), Blocks.QUARTZ_BLOCK, Tags.Items.GEMS_QUARTZ, 6);
        fenceGate(MDBlocks.QUARTZ_FENCE_GATE.item().get(), Blocks.QUARTZ_BLOCK, Tags.Items.GEMS_QUARTZ, 2);
        
        resourceDecrafting(Items.QUARTZ, MDItemTags.QUARTZ_BLOCKS, MDItemTags.QUARTZ_SLABS, MDBlocks.QUARTZ_WALL.item().get(), 4, 2);

        adornedBricks(MDBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_QUARTZ);
        fence(MDBlocks.QUARTZ_ADORNED_BRICK_FENCE.item().get(), MDBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.QUARTZ_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Lapis Set
        fence(MDBlocks.LAPIS_FENCE.item().get(), Blocks.LAPIS_BLOCK, Tags.Items.GEMS_LAPIS, 6);
        fenceGate(MDBlocks.LAPIS_FENCE_GATE.item().get(), Blocks.LAPIS_BLOCK, Tags.Items.GEMS_LAPIS, 2);
        
        resourceDecrafting(Items.LAPIS_LAZULI, MDItemTags.LAPIS_BLOCKS, MDItemTags.LAPIS_SLABS, MDBlocks.CHISELED_LAPIS_BLOCK.item().get(), 8, 4);

        adornedBricks(MDBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_LAPIS);
        fence(MDBlocks.LAPIS_ADORNED_BRICK_FENCE.item().get(), MDBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.LAPIS_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.LAPIS_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Redstone Set
        polished(RecipeCategory.REDSTONE, MDBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Blocks.REDSTONE_BLOCK);
        stonecutterResultFromBase(RecipeCategory.REDSTONE, MDBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Blocks.REDSTONE_BLOCK);
        fence(MDBlocks.POLISHED_REDSTONE_FENCE.item().get(), MDBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Tags.Items.DUSTS_REDSTONE, 6);
        fenceGate(MDBlocks.POLISHED_REDSTONE_FENCE_GATE.item().get(), MDBlocks.POLISHED_REDSTONE_BLOCK.item().get(), Tags.Items.DUSTS_REDSTONE, 2);
        
        resourceDecrafting(Items.REDSTONE, MDItemTags.REDSTONE_BLOCKS, MDItemTags.REDSTONE_SLABS, MDBlocks.POLISHED_REDSTONE_BLOCK.item().get(), 8, 4);

        adornedBricks(MDBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.DUSTS_REDSTONE);
        fence(MDBlocks.REDSTONE_ADORNED_BRICK_FENCE.item().get(), MDBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.REDSTONE_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.REDSTONE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Coal Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_COAL_BLOCK.item().get(), Blocks.COAL_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_COAL_BLOCK.item().get(), Blocks.COAL_BLOCK);
        fence(MDBlocks.POLISHED_COAL_FENCE.item().get(), MDBlocks.POLISHED_COAL_BLOCK.item().get(), Items.COAL, 6);
        fenceGate(MDBlocks.POLISHED_COAL_FENCE_GATE.item().get(), MDBlocks.POLISHED_COAL_BLOCK.item().get(), Items.COAL, 2);
        
        resourceDecrafting(Items.COAL, MDItemTags.COAL_BLOCKS, MDItemTags.COAL_SLABS, MDBlocks.POLISHED_COAL_BLOCK.item().get(), 8, 4);

        adornedBricks(MDBlocks.COAL_ADORNED_BRICKS.item().get(), ItemTags.COALS);
        fence(MDBlocks.COAL_ADORNED_BRICK_FENCE.item().get(), MDBlocks.COAL_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.COAL_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.COAL_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Amethyst Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Blocks.AMETHYST_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Blocks.AMETHYST_BLOCK);
        fence(MDBlocks.POLISHED_AMETHYST_FENCE.item().get(), MDBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Tags.Items.GEMS_AMETHYST, 6);
        fenceGate(MDBlocks.POLISHED_AMETHYST_FENCE_GATE.item().get(), MDBlocks.POLISHED_AMETHYST_BLOCK.item().get(), Tags.Items.GEMS_AMETHYST, 2);

        resourceDecrafting(Items.AMETHYST_SHARD, MDItemTags.AMETHYST_BLOCKS, MDItemTags.AMETHYST_SLABS, MDBlocks.POLISHED_AMETHYST_BLOCK.item().get(), 4, 2);

        adornedBricks(MDBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_AMETHYST);
        fence(MDBlocks.AMETHYST_ADORNED_BRICK_FENCE.item().get(), MDBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.AMETHYST_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.AMETHYST_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Citrine Set
        shaped(RecipeCategory.BUILDING_BLOCKS, MDBlocks.CITRINE_BLOCK.item().get(), 1)
                .define('c', Ingredient.of(MDItems.CITRINE_SHARD.get()))
                .pattern("cc").pattern("cc")
                .group("citrine").unlockedBy(getHasName(MDItems.CITRINE_SHARD.get()), this.has(MDItems.CITRINE_SHARD.get()))
                .save(outputIfRegistered(MDBlocks.CITRINE_BLOCK.item().get(), MDItems.CITRINE_SHARD.get()), getItemResource(MDBlocks.CITRINE_BLOCK.item().get()));
        smelting(MDItems.CITRINE_SHARD.get(), Items.AMETHYST_SHARD, RecipeCategory.MISC, CookingBookCategory.MISC, 0.05F, 200);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_CITRINE_BLOCK.item().get(), MDBlocks.CITRINE_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_CITRINE_BLOCK.item().get(), MDBlocks.CITRINE_BLOCK.item().get());
        fence(MDBlocks.POLISHED_CITRINE_FENCE.item().get(), MDBlocks.POLISHED_CITRINE_BLOCK.item().get(), MDItemTags.C_CITRINE, 6);
        fenceGate(MDBlocks.POLISHED_CITRINE_FENCE_GATE.item().get(), MDBlocks.POLISHED_CITRINE_BLOCK.item().get(), MDItemTags.C_CITRINE, 2);
        
        resourceDecrafting(MDItems.CITRINE_SHARD.get(), MDItemTags.CITRINE_BLOCKS, MDItemTags.CITRINE_SLABS, MDBlocks.POLISHED_CITRINE_BLOCK.item().get(), 4, 2);

        adornedBricks(MDBlocks.CITRINE_ADORNED_BRICKS.item().get(), MDItemTags.C_CITRINE);
        fence(MDBlocks.CITRINE_ADORNED_BRICK_FENCE.item().get(), MDBlocks.CITRINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.CITRINE_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.CITRINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Emerald Set
        shaped(RecipeCategory.BUILDING_BLOCKS, MDBlocks.RAW_EMERALD.item().get(), 1)
                .define('e', Tags.Items.GEMS_EMERALD)
                .pattern("ee").pattern("ee")
                .group("emerald").unlockedBy(getHasName(Items.EMERALD), this.has(Tags.Items.GEMS_EMERALD))
                .save(outputIfRegistered(MDBlocks.RAW_EMERALD.item().get()), getItemResource(MDBlocks.RAW_EMERALD.item().get()));
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_EMERALD.item().get(), MDBlocks.RAW_EMERALD.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_EMERALD.item().get(), MDBlocks.RAW_EMERALD.item().get());
        fence(MDBlocks.POLISHED_EMERALD_FENCE.item().get(), MDBlocks.POLISHED_EMERALD.item().get(), Tags.Items.GEMS_EMERALD, 6);
        fenceGate(MDBlocks.POLISHED_EMERALD_FENCE_GATE.item().get(), MDBlocks.POLISHED_EMERALD.item().get(), Tags.Items.GEMS_EMERALD, 2);
        
        resourceDecrafting(Items.EMERALD, MDItemTags.EMERALD_BLOCKS, MDItemTags.EMERALD_SLABS, MDBlocks.POLISHED_EMERALD.item().get(), 4, 2);

        adornedBricks(MDBlocks.EMERALD_ADORNED_BRICKS.item().get(), Tags.Items.GEMS_EMERALD);
        fence(MDBlocks.EMERALD_ADORNED_BRICK_FENCE.item().get(), MDBlocks.EMERALD_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.EMERALD_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.EMERALD_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Prismarine Crystal Set
        shaped(RecipeCategory.BUILDING_BLOCKS, MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get(), 1)
                .define('c', Ingredient.of(Items.PRISMARINE_CRYSTALS))
                .pattern("cc").pattern("cc")
                .group("prismarine crystal").unlockedBy(getHasName(Items.PRISMARINE_CRYSTALS), this.has(Items.PRISMARINE_CRYSTALS))
                .save(outputIfRegistered(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get()), getItemResource(MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get()));
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), MDBlocks.PRISMARINE_CRYSTAL_BLOCK.item().get());
        fence(MDBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE.item().get(), MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), Items.PRISMARINE_CRYSTALS, 6);
        fenceGate(MDBlocks.POLISHED_PRISMARINE_CRYSTAL_FENCE_GATE.item().get(), MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), Items.PRISMARINE_CRYSTALS, 2);

        resourceDecrafting(Items.PRISMARINE_CRYSTALS, MDItemTags.PRISMARINE_CRYSTAL_BLOCKS, MDItemTags.PRISMARINE_CRYSTAL_SLABS, MDBlocks.POLISHED_PRISMARINE_CRYSTAL_BLOCK.item().get(), 4, 2);

        adornedBricks(MDBlocks.PRISMARINE_ADORNED_BRICKS.item().get(), Items.PRISMARINE_CRYSTALS);
        fence(MDBlocks.PRISMARINE_ADORNED_BRICK_FENCE.item().get(), MDBlocks.PRISMARINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.PRISMARINE_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.PRISMARINE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Glowstone Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.POLISHED_GLOWSTONE.item().get(), Blocks.GLOWSTONE);
        fence(MDBlocks.GLOWSTONE_TILE_FENCE.item().get(), MDBlocks.GLOWSTONE_TILES.item().get(), Tags.Items.DUSTS_GLOWSTONE, 6);
        fenceGate(MDBlocks.GLOWSTONE_TILE_FENCE_GATE.item().get(), MDBlocks.GLOWSTONE_TILES.item().get(), Tags.Items.DUSTS_GLOWSTONE, 2);

        //Bone Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.BONE_BRICKS.item().get(), Items.BONE);
        fence(MDBlocks.BONE_FENCE.item().get(), MDBlocks.BONE_BRICKS.item().get(), Items.BONE, 6);
        fenceGate(MDBlocks.BONE_FENCE_GATE.item().get(), MDBlocks.BONE_BRICKS.item().get(), Items.BONE, 2);
        shapeless(RecipeCategory.MISC, Items.BONE, 4)
                .requires(Ingredient.of(MDBlocks.BONE_BRICKS.item().get(), MDBlocks.BONE_MOSAIC.item().get()))
                .group("bone_bricks")
                .unlockedBy(getHasName(Items.BONE), this.has(Items.BONE))
                .save(outputIfRegistered(MDBlocks.BONE_BRICKS.item().get()), getItemResource(Items.BONE, "_from_bone_bricks"));

        //Ice and Snow Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.CUT_PACKED_ICE.item().get(), Blocks.PACKED_ICE);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.CUT_BLUE_ICE.item().get(), Blocks.BLUE_ICE);
        twoByTwoPacker(RecipeCategory.BUILDING_BLOCKS, MDBlocks.PACKED_SNOW.item().get(), Blocks.SNOW_BLOCK);
        polished(RecipeCategory.BUILDING_BLOCKS, MDBlocks.CUT_PACKED_SNOW.item().get(), MDBlocks.PACKED_SNOW.item().get());

        //Ore Smelting
        List<ItemLike> coalOres = List.of(MDBlocks.TUFF_COAL_ORE.item().get(), MDBlocks.GRANITE_COAL_ORE.item().get(), MDBlocks.DIORITE_COAL_ORE.item().get(),
                MDBlocks.ANDESITE_COAL_ORE.item().get(), MDBlocks.DRIPSTONE_COAL_ORE.item().get(), MDBlocks.CALCITE_COAL_ORE.item().get(),
                MDBlocks.BASALT_COAL_ORE.item().get(), MDCompatRUBlocks.CHALK_COAL_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_COAL_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_COAL_ORE.item().get());
        oreSmelting(coalOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COAL, 0.1F, 200, "coal_ores_smelting");
        oreBlasting(coalOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COAL, 0.1F, 100, "coal_ores_blasting");
        List<ItemLike> ironOres = List.of(MDBlocks.TUFF_IRON_ORE.item().get(), MDBlocks.GRANITE_IRON_ORE.item().get(), MDBlocks.DIORITE_IRON_ORE.item().get(),
                MDBlocks.ANDESITE_IRON_ORE.item().get(), MDBlocks.DRIPSTONE_IRON_ORE.item().get(), MDBlocks.CALCITE_IRON_ORE.item().get(),
                MDBlocks.BASALT_IRON_ORE.item().get(), MDCompatRUBlocks.CHALK_IRON_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_IRON_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_IRON_ORE.item().get());
        oreSmelting(ironOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.7F, 200, "iron_ores_smelting");
        oreBlasting(ironOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.IRON_INGOT, 0.7F, 100, "iron_ores_blasting");
        List<ItemLike> copperOres = List.of(MDBlocks.TUFF_COPPER_ORE.item().get(), MDBlocks.GRANITE_COPPER_ORE.item().get(), MDBlocks.DIORITE_COPPER_ORE.item().get(),
                MDBlocks.ANDESITE_COPPER_ORE.item().get(), MDBlocks.DRIPSTONE_COPPER_ORE.item().get(), MDBlocks.CALCITE_COPPER_ORE.item().get(),
                MDBlocks.BASALT_COPPER_ORE.item().get(), MDCompatRUBlocks.CHALK_COPPER_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_COPPER_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_COPPER_ORE.item().get());
        oreSmelting(copperOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.7F, 200, "copper_ores_smelting");
        oreBlasting(copperOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.COPPER_INGOT, 0.7F, 100, "copper_ores_blasting");
        List<ItemLike> goldOres = List.of(MDBlocks.TUFF_GOLD_ORE.item().get(), MDBlocks.GRANITE_GOLD_ORE.item().get(), MDBlocks.DIORITE_GOLD_ORE.item().get(),
                MDBlocks.ANDESITE_GOLD_ORE.item().get(), MDBlocks.DRIPSTONE_GOLD_ORE.item().get(), MDBlocks.CALCITE_GOLD_ORE.item().get(),
                MDBlocks.BASALT_GOLD_ORE.item().get(), MDCompatRUBlocks.CHALK_GOLD_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_GOLD_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_GOLD_ORE.item().get());
        oreSmelting(goldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 1F, 200, "gold_ores_smelting");
        oreBlasting(goldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.GOLD_INGOT, 1F, 100, "gold_ores_blasting");
        List<ItemLike> redstoneOres = List.of(MDBlocks.TUFF_REDSTONE_ORE.item().get(), MDBlocks.GRANITE_REDSTONE_ORE.item().get(), MDBlocks.DIORITE_REDSTONE_ORE.item().get(),
                MDBlocks.ANDESITE_REDSTONE_ORE.item().get(), MDBlocks.DRIPSTONE_REDSTONE_ORE.item().get(), MDBlocks.CALCITE_REDSTONE_ORE.item().get(),
                MDBlocks.BASALT_REDSTONE_ORE.item().get(), MDCompatRUBlocks.CHALK_REDSTONE_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_REDSTONE_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_REDSTONE_ORE.item().get());
        oreSmelting(redstoneOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.7F, 200, "redstone_ores_smelting");
        oreBlasting(redstoneOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.REDSTONE, 0.7F, 100, "redstone_ores_blasting");
        List<ItemLike> emeraldOres = List.of(MDBlocks.TUFF_EMERALD_ORE.item().get(), MDBlocks.GRANITE_EMERALD_ORE.item().get(), MDBlocks.DIORITE_EMERALD_ORE.item().get(),
                MDBlocks.ANDESITE_EMERALD_ORE.item().get(), MDBlocks.DRIPSTONE_EMERALD_ORE.item().get(), MDBlocks.CALCITE_EMERALD_ORE.item().get(),
                MDBlocks.BASALT_EMERALD_ORE.item().get(), MDCompatRUBlocks.CHALK_EMERALD_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_EMERALD_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_EMERALD_ORE.item().get());
        oreSmelting(emeraldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 1F, 200, "emerald_ores_smelting");
        oreBlasting(emeraldOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.EMERALD, 1F, 100, "emerald_ores_blasting");
        List<ItemLike> lapisOres = List.of(MDBlocks.TUFF_LAPIS_ORE.item().get(), MDBlocks.GRANITE_LAPIS_ORE.item().get(), MDBlocks.DIORITE_LAPIS_ORE.item().get(),
                MDBlocks.ANDESITE_LAPIS_ORE.item().get(), MDBlocks.DRIPSTONE_LAPIS_ORE.item().get(), MDBlocks.CALCITE_LAPIS_ORE.item().get(),
                MDBlocks.BASALT_LAPIS_ORE.item().get(), MDCompatRUBlocks.CHALK_LAPIS_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_LAPIS_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_LAPIS_ORE.item().get());
        oreSmelting(lapisOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0F, 200, "lapis_ores_smelting");
        oreBlasting(lapisOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.LAPIS_LAZULI, 0F, 100, "lapis_ores_blasting");
        List<ItemLike> diamondOres = List.of(MDBlocks.TUFF_DIAMOND_ORE.item().get(), MDBlocks.GRANITE_DIAMOND_ORE.item().get(), MDBlocks.DIORITE_DIAMOND_ORE.item().get(),
                MDBlocks.ANDESITE_DIAMOND_ORE.item().get(), MDBlocks.DRIPSTONE_DIAMOND_ORE.item().get(), MDBlocks.CALCITE_DIAMOND_ORE.item().get(),
                MDBlocks.BASALT_DIAMOND_ORE.item().get(), MDCompatRUBlocks.CHALK_DIAMOND_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_DIAMOND_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_DIAMOND_ORE.item().get());
        oreSmelting(diamondOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 1F, 200, "diamond_ores_smelting");
        oreBlasting(diamondOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, Items.DIAMOND, 1F, 100, "diamond_ores_blasting");
        List<ItemLike> malachiteOres = List.of(MDBlocks.MALACHITE_ORE.item().get(), MDBlocks.DEEPSLATE_MALACHITE_ORE.item().get(),
                MDBlocks.TUFF_MALACHITE_ORE.item().get(), MDBlocks.GRANITE_MALACHITE_ORE.item().get(), MDBlocks.DIORITE_MALACHITE_ORE.item().get(),
                MDBlocks.ANDESITE_MALACHITE_ORE.item().get(), MDBlocks.DRIPSTONE_MALACHITE_ORE.item().get(), MDBlocks.CALCITE_MALACHITE_ORE.item().get(),
                MDBlocks.BASALT_MALACHITE_ORE.item().get(), MDCompatRUBlocks.CHALK_MALACHITE_ORE.item().get(), MDCompatRUBlocks.ARGILLITE_MALACHITE_ORE.item().get(),
                MDCompatNSBlocks.TRAVERTINE_MALACHITE_ORE.item().get(), MDCompatNSBlocks.CHERT_MALACHITE_ORE.item().get());
        oreSmelting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, MDItems.MALACHITE.get(), 0.1F, 200, "malachite_ores_smelting");
        oreBlasting(malachiteOres, RecipeCategory.MISC, CookingBookCategory.BLOCKS, MDItems.MALACHITE.get(), 0.1F, 100, "malachite_ores_blasting");

        //Malachite Set
        oreSmelting(List.of(MDItems.MALACHITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_NUGGET,
                0.2F, 100, "malachite");
        oreBlasting(List.of(MDItems.MALACHITE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.COPPER_NUGGET,
                0.2F, 50, "malachite");

        oneToOneConversionRecipe(Items.GREEN_DYE, MDItems.MALACHITE.get(), "malachite");

        shapeless(RecipeCategory.BUILDING_BLOCKS, MDBlocks.MALACHITE_BLOCK.item().get())
                .requires(MDItems.MALACHITE.get(), 9)
                .group("malachite")
                .unlockedBy(getHasName(MDItems.MALACHITE.get()), has(MDItems.MALACHITE.get()))
                .save(outputIfRegistered(MDItems.MALACHITE.get(), MDBlocks.MALACHITE_BLOCK.item().get()), getItemResource(MDItems.MALACHITE.get(), "_from_malachite_block"));
        oneToOneConversionRecipe(MDItems.MALACHITE.get(), MDBlocks.MALACHITE_BLOCK.item().get(), "malachite", 9);

        fence(MDBlocks.MALACHITE_FENCE.item().get(), MDBlocks.MALACHITE_BLOCK.item().get(), MDItemTags.C_MALACHITE, 6);
        fenceGate(MDBlocks.MALACHITE_FENCE_GATE.item().get(), MDBlocks.MALACHITE_BLOCK.item().get(), MDItemTags.C_MALACHITE, 2);
        
        resourceDecrafting(MDItems.MALACHITE.get(), MDItemTags.MALACHITE_BLOCKS, MDItemTags.MALACHITE_SLABS, MDBlocks.CHISELED_MALACHITE_BLOCK.item().get(), 8, 4);

        adornedBricks(MDBlocks.MALACHITE_ADORNED_BRICKS.item().get(), MDItemTags.C_MALACHITE);
        fence(MDBlocks.MALACHITE_ADORNED_BRICK_FENCE.item().get(), MDBlocks.MALACHITE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDBlocks.MALACHITE_ADORNED_BRICK_FENCE_GATE.item().get(), MDBlocks.MALACHITE_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //Wool Stairs & Slabs

        coloredWool(MDReplacedBlocks.WHITE_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.WHITE_DYE);
        coloredWool(MDReplacedBlocks.LIGHT_GRAY_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.LIGHT_GRAY_DYE);
        coloredWool(MDReplacedBlocks.GRAY_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.GRAY_DYE);
        coloredWool(MDReplacedBlocks.BLACK_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.BLACK_DYE);
        coloredWool(MDReplacedBlocks.BROWN_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.BROWN_DYE);
        coloredWool(MDReplacedBlocks.RED_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.RED_DYE);
        coloredWool(MDReplacedBlocks.ORANGE_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.ORANGE_DYE);
        coloredWool(MDReplacedBlocks.YELLOW_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.YELLOW_DYE);
        coloredWool(MDReplacedBlocks.LIME_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.LIME_DYE);
        coloredWool(MDReplacedBlocks.GREEN_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.GREEN_DYE);
        coloredWool(MDReplacedBlocks.CYAN_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.CYAN_DYE);
        coloredWool(MDReplacedBlocks.LIGHT_BLUE_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.LIGHT_BLUE_DYE);
        coloredWool(MDReplacedBlocks.BLUE_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.BLUE_DYE);
        coloredWool(MDReplacedBlocks.PURPLE_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.PURPLE_DYE);
        coloredWool(MDReplacedBlocks.MAGENTA_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.MAGENTA_DYE);
        coloredWool(MDReplacedBlocks.PINK_WOOL_STAIRS.item().get(), MDItemTags.WOOL_STAIRS, Items.PINK_DYE);

        coloredWool(MDReplacedBlocks.WHITE_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.WHITE_DYE);
        coloredWool(MDReplacedBlocks.LIGHT_GRAY_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.LIGHT_GRAY_DYE);
        coloredWool(MDReplacedBlocks.GRAY_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.GRAY_DYE);
        coloredWool(MDReplacedBlocks.BLACK_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.BLACK_DYE);
        coloredWool(MDReplacedBlocks.BROWN_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.BROWN_DYE);
        coloredWool(MDReplacedBlocks.RED_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.RED_DYE);
        coloredWool(MDReplacedBlocks.ORANGE_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.ORANGE_DYE);
        coloredWool(MDReplacedBlocks.YELLOW_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.YELLOW_DYE);
        coloredWool(MDReplacedBlocks.LIME_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.LIME_DYE);
        coloredWool(MDReplacedBlocks.GREEN_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.GREEN_DYE);
        coloredWool(MDReplacedBlocks.CYAN_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.CYAN_DYE);
        coloredWool(MDReplacedBlocks.LIGHT_BLUE_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.LIGHT_BLUE_DYE);
        coloredWool(MDReplacedBlocks.BLUE_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.BLUE_DYE);
        coloredWool(MDReplacedBlocks.PURPLE_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.PURPLE_DYE);
        coloredWool(MDReplacedBlocks.MAGENTA_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.MAGENTA_DYE);
        coloredWool(MDReplacedBlocks.PINK_WOOL_SLAB.item().get(), MDItemTags.WOOL_SLABS, Items.PINK_DYE);

        //Horizontal Panes

        horizontalPane(MDBlocks.HORIZONTAL_GLASS_PANE.item().get(), Blocks.GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.WHITE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.WHITE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.LIGHT_GRAY_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIGHT_GRAY_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.GRAY_HORIZONTAL_GLASS_PANE.item().get(), Blocks.GRAY_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.BLACK_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BLACK_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.BROWN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BROWN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.RED_HORIZONTAL_GLASS_PANE.item().get(), Blocks.RED_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.ORANGE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.ORANGE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.YELLOW_HORIZONTAL_GLASS_PANE.item().get(), Blocks.YELLOW_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.LIME_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIME_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.GREEN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.GREEN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.CYAN_HORIZONTAL_GLASS_PANE.item().get(), Blocks.CYAN_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.LIGHT_BLUE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.LIGHT_BLUE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.BLUE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.BLUE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.PURPLE_HORIZONTAL_GLASS_PANE.item().get(), Blocks.PURPLE_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.MAGENTA_HORIZONTAL_GLASS_PANE.item().get(), Blocks.MAGENTA_STAINED_GLASS_PANE, Blocks.GLASS);
        horizontalPane(MDBlocks.PINK_HORIZONTAL_GLASS_PANE.item().get(), Blocks.PINK_STAINED_GLASS_PANE, Blocks.GLASS);

        //Colored Lamps

        coloredLamps(MDBlocks.WHITE_LAMP.item().get(), MDItemTags.LAMPS, Items.WHITE_DYE);
        coloredLamps(MDBlocks.LIGHT_GRAY_LAMP.item().get(), MDItemTags.LAMPS, Items.LIGHT_GRAY_DYE);
        coloredLamps(MDBlocks.GRAY_LAMP.item().get(), MDItemTags.LAMPS, Items.GRAY_DYE);
        coloredLamps(MDBlocks.BLACK_LAMP.item().get(), MDItemTags.LAMPS, Items.BLACK_DYE);
        coloredLamps(MDBlocks.BROWN_LAMP.item().get(), MDItemTags.LAMPS, Items.BROWN_DYE);
        coloredLamps(MDBlocks.RED_LAMP.item().get(), MDItemTags.LAMPS, Items.RED_DYE);
        coloredLamps(MDBlocks.ORANGE_LAMP.item().get(), MDItemTags.LAMPS, Items.ORANGE_DYE);
        coloredLamps(MDBlocks.YELLOW_LAMP.item().get(), MDItemTags.LAMPS, Items.YELLOW_DYE);
        coloredLamps(MDBlocks.LIME_LAMP.item().get(), MDItemTags.LAMPS, Items.LIME_DYE);
        coloredLamps(MDBlocks.GREEN_LAMP.item().get(), MDItemTags.LAMPS, Items.GREEN_DYE);
        coloredLamps(MDBlocks.CYAN_LAMP.item().get(), MDItemTags.LAMPS, Items.CYAN_DYE);
        coloredLamps(MDBlocks.LIGHT_BLUE_LAMP.item().get(), MDItemTags.LAMPS, Items.LIGHT_BLUE_DYE);
        coloredLamps(MDBlocks.BLUE_LAMP.item().get(), MDItemTags.LAMPS, Items.BLUE_DYE);
        coloredLamps(MDBlocks.PURPLE_LAMP.item().get(), MDItemTags.LAMPS, Items.PURPLE_DYE);
        coloredLamps(MDBlocks.MAGENTA_LAMP.item().get(), MDItemTags.LAMPS, Items.MAGENTA_DYE);
        coloredLamps(MDBlocks.PINK_LAMP.item().get(), MDItemTags.LAMPS, Items.PINK_DYE);

        coloredLamps(MDBlocks.WHITE_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.WHITE_DYE);
        coloredLamps(MDBlocks.LIGHT_GRAY_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.LIGHT_GRAY_DYE);
        coloredLamps(MDBlocks.GRAY_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.GRAY_DYE);
        coloredLamps(MDBlocks.BLACK_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.BLACK_DYE);
        coloredLamps(MDBlocks.BROWN_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.BROWN_DYE);
        coloredLamps(MDBlocks.RED_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.RED_DYE);
        coloredLamps(MDBlocks.ORANGE_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.ORANGE_DYE);
        coloredLamps(MDBlocks.YELLOW_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.YELLOW_DYE);
        coloredLamps(MDBlocks.LIME_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.LIME_DYE);
        coloredLamps(MDBlocks.GREEN_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.GREEN_DYE);
        coloredLamps(MDBlocks.CYAN_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.CYAN_DYE);
        coloredLamps(MDBlocks.LIGHT_BLUE_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.LIGHT_BLUE_DYE);
        coloredLamps(MDBlocks.BLUE_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.BLUE_DYE);
        coloredLamps(MDBlocks.PURPLE_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.PURPLE_DYE);
        coloredLamps(MDBlocks.MAGENTA_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.MAGENTA_DYE);
        coloredLamps(MDBlocks.PINK_LAMP_STAIRS.item().get(), MDItemTags.LAMP_STAIRS, Items.PINK_DYE);

        coloredLamps(MDBlocks.WHITE_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.WHITE_DYE);
        coloredLamps(MDBlocks.LIGHT_GRAY_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.LIGHT_GRAY_DYE);
        coloredLamps(MDBlocks.GRAY_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.GRAY_DYE);
        coloredLamps(MDBlocks.BLACK_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.BLACK_DYE);
        coloredLamps(MDBlocks.BROWN_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.BROWN_DYE);
        coloredLamps(MDBlocks.RED_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.RED_DYE);
        coloredLamps(MDBlocks.ORANGE_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.ORANGE_DYE);
        coloredLamps(MDBlocks.YELLOW_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.YELLOW_DYE);
        coloredLamps(MDBlocks.LIME_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.LIME_DYE);
        coloredLamps(MDBlocks.GREEN_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.GREEN_DYE);
        coloredLamps(MDBlocks.CYAN_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.CYAN_DYE);
        coloredLamps(MDBlocks.LIGHT_BLUE_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.LIGHT_BLUE_DYE);
        coloredLamps(MDBlocks.BLUE_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.BLUE_DYE);
        coloredLamps(MDBlocks.PURPLE_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.PURPLE_DYE);
        coloredLamps(MDBlocks.MAGENTA_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.MAGENTA_DYE);
        coloredLamps(MDBlocks.PINK_LAMP_SLAB.item().get(), MDItemTags.LAMP_SLABS, Items.PINK_DYE);

        coloredGlowingRod(MDBlocks.WHITE_GLOWING_ROD.item().get(), Items.WHITE_DYE);
        coloredGlowingRod(MDBlocks.LIGHT_GRAY_GLOWING_ROD.item().get(), Items.LIGHT_GRAY_DYE);
        coloredGlowingRod(MDBlocks.GRAY_GLOWING_ROD.item().get(), Items.GRAY_DYE);
        coloredGlowingRod(MDBlocks.BLACK_GLOWING_ROD.item().get(), Items.BLACK_DYE);
        coloredGlowingRod(MDBlocks.BROWN_GLOWING_ROD.item().get(), Items.BROWN_DYE);
        coloredGlowingRod(MDBlocks.RED_GLOWING_ROD.item().get(), Items.RED_DYE);
        coloredGlowingRod(MDBlocks.ORANGE_GLOWING_ROD.item().get(), Items.ORANGE_DYE);
        coloredGlowingRod(MDBlocks.YELLOW_GLOWING_ROD.item().get(), Items.YELLOW_DYE);
        coloredGlowingRod(MDBlocks.LIME_GLOWING_ROD.item().get(), Items.LIME_DYE);
        coloredGlowingRod(MDBlocks.GREEN_GLOWING_ROD.item().get(), Items.GREEN_DYE);
        coloredGlowingRod(MDBlocks.CYAN_GLOWING_ROD.item().get(), Items.CYAN_DYE);
        coloredGlowingRod(MDBlocks.LIGHT_BLUE_GLOWING_ROD.item().get(), Items.LIGHT_BLUE_DYE);
        coloredGlowingRod(MDBlocks.BLUE_GLOWING_ROD.item().get(), Items.BLUE_DYE);
        coloredGlowingRod(MDBlocks.PURPLE_GLOWING_ROD.item().get(), Items.PURPLE_DYE);
        coloredGlowingRod(MDBlocks.MAGENTA_GLOWING_ROD.item().get(), Items.MAGENTA_DYE);
        coloredGlowingRod(MDBlocks.PINK_GLOWING_ROD.item().get(), Items.PINK_DYE);

        //Biome Staff
        shaped(RecipeCategory.TOOLS, MDItems.BIOME_CRYSTAL.get())
                .define('e', Items.ENDER_PEARL).define('o', Tags.Items.OBSIDIANS_NORMAL).define('l', ItemTags.LEAVES)
                .pattern("lol")
                .pattern("oeo")
                .pattern("lol")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(MDItems.BIOME_CRYSTAL.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.BIOME_CRYSTAL.get()));
        shaped(RecipeCategory.TOOLS, MDItems.BASIC_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_IRON).define('a', Tags.Items.GEMS_LAPIS)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(MDItems.BASIC_BIOME_STAFF_BASE.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.BASIC_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, MDItems.BASIC_BIOME_STAFF.get())
                .define('b', MDItems.BASIC_BIOME_STAFF_BASE.get()).define('c', MDItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(MDItems.ADVANCED_BIOME_STAFF.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.BASIC_BIOME_STAFF.get()));
        shaped(RecipeCategory.TOOLS, MDItems.ADVANCED_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_GOLD).define('a', Tags.Items.GEMS_EMERALD)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(MDItems.ADVANCED_BIOME_STAFF_BASE.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.ADVANCED_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, MDItems.ADVANCED_BIOME_STAFF.get())
                .define('b', MDItems.ADVANCED_BIOME_STAFF_BASE.get()).define('c', MDItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(MDItems.ADVANCED_BIOME_STAFF.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.ADVANCED_BIOME_STAFF.get()));
        shaped(RecipeCategory.TOOLS, MDItems.GREATER_BIOME_STAFF_BASE.get())
                .define('n', Tags.Items.INGOTS_NETHERITE).define('a', Tags.Items.GEMS_AMETHYST)
                .pattern(" an")
                .pattern(" na")
                .pattern("n  ")
                .unlockedBy(getHasName(Items.ENDER_PEARL), this.has(Items.ENDER_PEARL))
                .save(outputIfRegistered(MDItems.GREATER_BIOME_STAFF_BASE.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.GREATER_BIOME_STAFF_BASE.get()));
        shaped(RecipeCategory.TOOLS, MDItems.GREATER_BIOME_STAFF.get())
                .define('b', MDItems.GREATER_BIOME_STAFF_BASE.get()).define('c', MDItems.BIOME_CRYSTAL.get())
                .pattern(" c")
                .pattern("b ")
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), this.has(Tags.Items.INGOTS_NETHERITE))
                .save(outputIfRegistered(MDItems.GREATER_BIOME_STAFF.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.GREATER_BIOME_STAFF.get()));
        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(Blocks.CRYING_OBSIDIAN.asItem()),
                Ingredient.of(MDItems.GREATER_BIOME_STAFF.get()),
                Ingredient.of(Items.AMETHYST_SHARD),
                RecipeCategory.TOOLS,
                MDItems.LEGENDARY_BIOME_STAFF.get())
                .unlocks(getHasName(MDItems.GREATER_BIOME_STAFF.get()), this.has(MDItems.GREATER_BIOME_STAFF.get()))
                .save(outputIfRegistered(MDItems.LEGENDARY_BIOME_STAFF.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled")),
                        getItemResource(MDItems.LEGENDARY_BIOME_STAFF.get(), "_from_smithing"));
        shapeless(RecipeCategory.MISC, MDItems.POWDERED_BIOME_CATALYST.get())
                .requires(Items.CLAY_BALL)
                .requires(MDItems.MALACHITE.get(), 4)
                .requires(Items.CHORUS_FRUIT, 4)
                .unlockedBy(getHasName(Items.CHORUS_FRUIT), this.has(Items.CHORUS_FRUIT))
                .save(outputIfRegistered(MDItems.POWDERED_BIOME_CATALYST.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled"), new ModuleEnabledCondition("biome_catalyst_required")),
                        getItemResource(MDItems.POWDERED_BIOME_CATALYST.get()));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(MDItems.POWDERED_BIOME_CATALYST.get()), RecipeCategory.MISC, CookingBookCategory.MISC, MDItems.BIOME_CATALYST.get(), 1.0F, 200)
                .group("misc")
                .unlockedBy(getHasName(Items.CHORUS_FRUIT), this.has(Items.CHORUS_FRUIT))
                .save(this.outputIfRegistered(MDItems.BIOME_CATALYST.get(), MDItems.POWDERED_BIOME_CATALYST.get()).withConditions(new ModuleEnabledCondition("biome_staff_enabled"), new ModuleEnabledCondition("biome_catalyst_required")),
                        getItemResource(MDItems.BIOME_CATALYST.get()));

        //BOPCompat

        //White Sandstone Set
        fence(MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE.item().get(), MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.item().get(), BOPBlocks.WHITE_SANDSTONE, 6);
        fenceGate(MDCompatBOPBlocks.WHITE_SANDSTONE_TILE_FENCE_GATE.item().get(), MDCompatBOPBlocks.WHITE_SANDSTONE_TILES.item().get(), BOPBlocks.WHITE_SANDSTONE, 2);

        //Orange Sandstone Set
        fence(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE.item().get(), MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.item().get(), BOPBlocks.ORANGE_SANDSTONE, 6);
        fenceGate(MDCompatBOPBlocks.ORANGE_SANDSTONE_TILE_FENCE_GATE.item().get(), MDCompatBOPBlocks.ORANGE_SANDSTONE_TILES.item().get(), BOPBlocks.ORANGE_SANDSTONE, 2);

        //Black Sandstone Set
        fence(MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE.item().get(), MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.item().get(), BOPBlocks.BLACK_SANDSTONE, 6);
        fenceGate(MDCompatBOPBlocks.BLACK_SANDSTONE_TILE_FENCE_GATE.item().get(), MDCompatBOPBlocks.BLACK_SANDSTONE_TILES.item().get(), BOPBlocks.BLACK_SANDSTONE, 2);

        //Brimstone Set
        smelting(MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), BOPBlocks.BRIMSTONE, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200, BOPBlocks.BRIMSTONE);
        polished(RecipeCategory.BUILDING_BLOCKS, MDCompatBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE_BRICKS);
        fence(MDCompatBOPBlocks.BRIMSTONE_TILE_FENCE.item().get(), MDCompatBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE, 6);
        fenceGate(MDCompatBOPBlocks.BRIMSTONE_TILE_FENCE_GATE.item().get(), MDCompatBOPBlocks.BRIMSTONE_TILES.item().get(), BOPBlocks.BRIMSTONE, 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE, MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICKS, MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICK_STAIRS, MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.BRIMSTONE_BRICK_SLAB, MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, BOPBlocks.CHISELED_BRIMSTONE_BRICKS, MDCompatBOPBlocks.SMOOTH_BRIMSTONE.item().get());

        //Rose Quartz Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPBlocks.ROSE_QUARTZ_BLOCK);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPBlocks.ROSE_QUARTZ_BLOCK);
        fence(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE.item().get(), MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPItems.ROSE_QUARTZ_CHUNK, 6);
        fenceGate(MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_FENCE_GATE.item().get(), MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), BOPItems.ROSE_QUARTZ_CHUNK, 2);
        
        resourceDecrafting(BOPItems.ROSE_QUARTZ_CHUNK, MDItemTags.ROSE_QUARTZ_BLOCKS, MDItemTags.ROSE_QUARTZ_SLABS, MDCompatBOPBlocks.POLISHED_ROSE_QUARTZ_BLOCK.item().get(), 4, 2);

        adornedBricks(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), BOPItems.ROSE_QUARTZ_CHUNK);
        fence(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE.item().get(), MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 6);
        fenceGate(MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICK_FENCE_GATE.item().get(), MDCompatBOPBlocks.ROSE_QUARTZ_ADORNED_BRICKS.item().get(), Tags.Items.BRICKS_NORMAL, 2);

        //RU Compat

        //Chalk Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.POLISHED_CHALK.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_CHALK.item().get(), MDCompatRUBlocks.CHALK_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_CHALK.item().get(), RUBlocks.CHALK_PILLAR.get());
        smelting(RUBlocks.CHALK.get(), MDCompatRUBlocks.COBBLED_CHALK.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDCompatRUBlocks.CHALK_TILE_FENCE.item().get(), MDCompatRUBlocks.CHALK_TILES.item().get(), RUBlocks.CHALK.get(), 6);
        fenceGate(MDCompatRUBlocks.CHALK_TILE_FENCE_GATE.item().get(), MDCompatRUBlocks.CHALK_TILES.item().get(), RUBlocks.CHALK.get(), 2);

        //Mossy Chalk Set

        mossy(MDCompatRUBlocks.MOSSY_CHALK.item().get(), RUBlocks.CHALK.get());
        mossy(MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), MDCompatRUBlocks.COBBLED_CHALK.item().get());
        mossy(MDCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get(), RUBlocks.POLISHED_CHALK.get());
        mossy(MDCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get(), RUBlocks.CHALK_BRICKS.get());
        mossy(MDCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), MDCompatRUBlocks.CHALK_TILES.item().get());
        pillar(MDCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), MDCompatRUBlocks.MOSSY_CHALK.item().get());
        mossy(MDCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), RUBlocks.CHALK_PILLAR.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), MDCompatRUBlocks.MOSSY_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), MDCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), MDCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), MDCompatRUBlocks.MOSSY_CHALK_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), MDCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), MDCompatRUBlocks.MOSSY_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), MDCompatRUBlocks.MOSSY_POLISHED_CHALK.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_CHALK_PILLAR.item().get(), MDCompatRUBlocks.MOSSY_CHALK_BRICKS.item().get());
        smelting(MDCompatRUBlocks.MOSSY_CHALK.item().get(), MDCompatRUBlocks.MOSSY_COBBLED_CHALK.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDCompatRUBlocks.MOSSY_CHALK_TILE_FENCE.item().get(), MDCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), MDCompatRUBlocks.MOSSY_CHALK.item().get(), 6);
        fence(MDCompatRUBlocks.MOSSY_CHALK_TILE_FENCE_GATE.item().get(), MDCompatRUBlocks.MOSSY_CHALK_TILES.item().get(), MDCompatRUBlocks.MOSSY_CHALK.item().get(), 2);

        //Argillite Set
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_ARGILLITE.item().get(), RUBlocks.ARGILLITE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.POLISHED_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.ARGILLITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.ARGILLITE_TILES.item().get());
        smelting(RUBlocks.ARGILLITE.get(), MDCompatRUBlocks.COBBLED_ARGILLITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDCompatRUBlocks.ARGILLITE_TILE_FENCE.item().get(), MDCompatRUBlocks.ARGILLITE_TILES.item().get(), RUBlocks.ARGILLITE.get(), 6);
        fenceGate(MDCompatRUBlocks.ARGILLITE_TILE_FENCE_GATE.item().get(), MDCompatRUBlocks.ARGILLITE_TILES.item().get(), RUBlocks.ARGILLITE.get(), 2);

        //Mossy Argillite Set

        mossy(MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), RUBlocks.ARGILLITE.get());
        mossy(MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.COBBLED_ARGILLITE.item().get());
        mossy(MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get(), MDCompatRUBlocks.POLISHED_ARGILLITE.item().get());
        mossy(MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get(), MDCompatRUBlocks.ARGILLITE_BRICKS.item().get());
        mossy(MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), MDCompatRUBlocks.ARGILLITE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.MOSSY_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.MOSSY_POLISHED_ARGILLITE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.MOSSY_ARGILLITE_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get());
        smelting(MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), MDCompatRUBlocks.MOSSY_COBBLED_ARGILLITE.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE.item().get(), MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), 6);
        fence(MDCompatRUBlocks.MOSSY_ARGILLITE_TILE_FENCE_GATE.item().get(), MDCompatRUBlocks.MOSSY_ARGILLITE_TILES.item().get(), MDCompatRUBlocks.MOSSY_ARGILLITE.item().get(), 2);

        //Cobalt Obsidian Set
        fence(MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE.item().get(), MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.item().get(), RUBlocks.COBALT_OBSIDIAN.get(), 6);
        fenceGate(MDCompatRUBlocks.COBALT_OBSIDIAN_TILE_FENCE_GATE.item().get(), MDCompatRUBlocks.COBALT_OBSIDIAN_TILES.item().get(), RUBlocks.COBALT_OBSIDIAN.get(), 2);

        //Drops Backport Compat

        //Sulfur Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDCompatDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR_BRICKS.getBase().asItem());
        fence(MDCompatDBBlocks.SULFUR_TILE_FENCE.item().get(), MDCompatDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR.getBase().asItem(), 6);
        fenceGate(MDCompatDBBlocks.SULFUR_TILE_FENCE_GATE.item().get(), MDCompatDBBlocks.SULFUR_TILES.item().get(), DBBlocks.SULFUR.getBase().asItem(), 2);

        //Cinnabar Set
        polished(RecipeCategory.BUILDING_BLOCKS, MDCompatDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR_BRICKS.getBase().asItem());
        fence(MDCompatDBBlocks.CINNABAR_TILE_FENCE.item().get(), MDCompatDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR.getBase().asItem(), 6);
        fenceGate(MDCompatDBBlocks.CINNABAR_TILE_FENCE_GATE.item().get(), MDCompatDBBlocks.CINNABAR_TILES.item().get(), DBBlocks.CINNABAR.getBase().asItem(), 2);

        //Travertine
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getBase().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbled().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getBase().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getBase().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getBase().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getChiseled().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getPolished().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getCrackedBricks().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getCobbledWall().asItem(), NSBlocks.TRAVERTINE.getCrackedTiles().asItem());
        fence(MDCompatNSBlocks.TRAVERTINE_TILE_FENCE.item().get(), NSBlocks.TRAVERTINE.getTiles().asItem(), NSBlocks.TRAVERTINE.getBase().asItem(), 6);
        fenceGate(MDCompatNSBlocks.TRAVERTINE_TILE_FENCE_GATE.item().get(), NSBlocks.TRAVERTINE.getTiles().asItem(), NSBlocks.TRAVERTINE.getBase().asItem(), 2);

        //Mossy Travertine
        mossy(MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), NSBlocks.TRAVERTINE.getBase().asItem());
        mossy(NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), NSBlocks.TRAVERTINE.getCobbled().asItem());
        mossy(MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get(), NSBlocks.TRAVERTINE.getPolished().asItem());
        mossy(NSBlocks.TRAVERTINE.getMossyBricks().asItem(), NSBlocks.TRAVERTINE.getBricks().asItem());
        mossy(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), NSBlocks.TRAVERTINE.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), NSBlocks.TRAVERTINE.getMossyBricks());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), NSBlocks.TRAVERTINE.getMossyBricks());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledStairs().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), NSBlocks.TRAVERTINE.getMossyBricks(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledSlab().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), 2);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), MDCompatNSBlocks.MOSSY_POLISHED_TRAVERTINE.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), NSBlocks.TRAVERTINE.getMossyBricks());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, NSBlocks.TRAVERTINE.getMossyCobbledWall().asItem(), MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get());
        smelting(MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), NSBlocks.TRAVERTINE.getMossyCobbled().asItem(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE.item().get(), MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), 6);
        fenceGate(MDCompatNSBlocks.MOSSY_TRAVERTINE_TILE_FENCE_GATE.item().get(), MDCompatNSBlocks.MOSSY_TRAVERTINE_TILES.item().get(), MDCompatNSBlocks.MOSSY_TRAVERTINE.item().get(), 2);
        
        //Chert
        smelting(NSBlocks.CHERT.getBase().asItem(), MDCompatNSBlocks.COBBLED_CHERT.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDCompatNSBlocks.CHERT_TILE_FENCE.item().get(), NSBlocks.CHERT.getTiles().asItem(), NSBlocks.CHERT.getBase().asItem(), 6);
        fenceGate(MDCompatNSBlocks.CHERT_TILE_FENCE_GATE.item().get(), NSBlocks.CHERT.getTiles().asItem(), NSBlocks.CHERT.getBase().asItem(), 2);

        //Mossy Chert
        mossy(MDCompatNSBlocks.MOSSY_CHERT.item().get(), NSBlocks.CHERT.getBase().asItem());
        mossy(MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), MDCompatNSBlocks.COBBLED_CHERT.item().get());
        mossy(MDCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get(), NSBlocks.CHERT.getPolished().asItem());
        mossy(MDCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get(), NSBlocks.CHERT.getBricks().asItem());
        mossy(MDCompatNSBlocks.MOSSY_CHERT_TILES.item().get(), NSBlocks.CHERT.getTiles().asItem());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), MDCompatNSBlocks.MOSSY_CHERT.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), MDCompatNSBlocks.MOSSY_POLISHED_CHERT.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), MDCompatNSBlocks.MOSSY_CHERT_BRICKS.item().get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), MDCompatNSBlocks.MOSSY_CHERT_TILES.item().get());
        smelting(MDCompatNSBlocks.MOSSY_CHERT.item().get(), MDCompatNSBlocks.MOSSY_COBBLED_CHERT.item().get(), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, 0.5F, 200);
        fence(MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE.item().get(), MDCompatNSBlocks.MOSSY_CHERT_TILES.item().get(), MDCompatNSBlocks.MOSSY_CHERT.item().get(), 6);
        fenceGate(MDCompatNSBlocks.MOSSY_CHERT_TILE_FENCE_GATE.item().get(), MDCompatNSBlocks.MOSSY_CHERT_TILES.item().get(), MDCompatNSBlocks.MOSSY_CHERT.item().get(), 2);

        //Pink Sandstone
        fence(MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE.item().get(), MDCompatNSBlocks.PINK_SANDSTONE_TILES.item().get(), NSBlocks.PINK_SANDSTONE.asItem(), 6);
        fenceGate(MDCompatNSBlocks.PINK_SANDSTONE_TILE_FENCE_GATE.item().get(), MDCompatNSBlocks.PINK_SANDSTONE_TILES.item().get(), NSBlocks.PINK_SANDSTONE.asItem(), 2);

    }

    @SuppressWarnings("DataFlowIssue")
    @Override
    protected void generateForEnabledBlockFamilies(FeatureFlagSet enabledFeatures) {
        MDBlockFamilies.getAllFamilies()
                .filter(
                        BlockFamily::shouldGenerateCraftingRecipe
                ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        if (MDConfigAccess.dbpCompat()) {
            MDCompatDBBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        } else {
            MDReplacedBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
        if (MDConfigAccess.bopCompat()) {
            MDCompatBOPBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
        if (MDConfigAccess.naturesSpiritCompat()) {
            MDCompatNSBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
        if (MDConfigAccess.ruCompat()) {
            MDCompatRUBlockFamilies.getAllFamilies()
                    .filter(
                            BlockFamily::shouldGenerateCraftingRecipe
                    ).forEach((p_359455_) -> this.generateRecipes(p_359455_, enabledFeatures));
        }
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider provider, @NonNull RecipeOutput recipeOutput) {
            return new MDRecipeProvider(provider, recipeOutput);
        }

        @Override
        public @NonNull String getName() {
            return Constants.MOD_ID + " Recipes";
        }
    }
}

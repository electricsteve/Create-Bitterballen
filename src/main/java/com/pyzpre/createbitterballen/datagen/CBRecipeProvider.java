package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class CBRecipeProvider extends RecipeProvider {
    public CBRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        cooking(CBItems.RAW_HERRING, CBItems.COOKED_HERRING, recipeOutput);
        cooking(CBBlocks.SUNFLOWERSTEM, CBItems.ROASTED_SUNFLOWER_SEEDS, recipeOutput);
        cooking(CBItems.SWEET_DOUGH, CBItems.SPECULAAS, recipeOutput);
        cooking(CBItems.UNBAKED_STROOPWAFEL, CBItems.STROOPWAFEL, recipeOutput);
    }

    private static void cooking(ItemLike ingredient, ItemLike result, RecipeOutput recipeOutput) {
        SimpleCookingRecipeBuilder
            .smelting(Ingredient.of(ingredient), RecipeCategory.FOOD, result, 0.2f, 200)
            .unlockedBy(getHasName(ingredient), has(ingredient))
            .save(recipeOutput, BuiltInRegistries.ITEM.getKey(result.asItem()).withPrefix("smelting/"));
        SimpleCookingRecipeBuilder
            .smoking(Ingredient.of(ingredient), RecipeCategory.FOOD, result, 0.2f, 100)
            .unlockedBy(getHasName(ingredient), has(ingredient))
            .save(recipeOutput, BuiltInRegistries.ITEM.getKey(result.asItem()).withPrefix("smoking/"));
        SimpleCookingRecipeBuilder
            .campfireCooking(Ingredient.of(ingredient), RecipeCategory.FOOD, result, 0, 600)
            .unlockedBy(getHasName(ingredient), has(ingredient))
            .save(recipeOutput, BuiltInRegistries.ITEM.getKey(result.asItem()).withPrefix("campfire_cooking/"));
    }
}

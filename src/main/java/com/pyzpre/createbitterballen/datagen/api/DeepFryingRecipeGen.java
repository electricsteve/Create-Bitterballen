package com.pyzpre.createbitterballen.datagen.api;

import com.pyzpre.createbitterballen.block.mechanicalfryer.DeepFryingRecipe;
import com.pyzpre.createbitterballen.block.mechanicalfryer.DeepFryingRecipeSerializer;
import com.pyzpre.createbitterballen.index.CBRecipes;
import com.simibubi.create.api.data.recipe.StandardProcessingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

import java.util.concurrent.CompletableFuture;

public abstract class DeepFryingRecipeGen extends StandardProcessingRecipeGen<DeepFryingRecipe> {
    public DeepFryingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, String defaultNamespace) {
        super(output, registries, defaultNamespace);
    }

    @Override
    protected CBRecipes.CBRecipe<DeepFryingRecipeSerializer, DeepFryingRecipe> getRecipeType() {
        return CBRecipes.DEEP_FRYING;
    }
}

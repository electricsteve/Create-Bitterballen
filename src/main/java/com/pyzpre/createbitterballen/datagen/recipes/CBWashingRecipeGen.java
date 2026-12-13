package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.WashingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class CBWashingRecipeGen extends WashingRecipeGen {
    public CBWashingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings("unused")
    GeneratedRecipe NULL,

    PAPER = create("paper", b -> b
        .require(CBItems.DIRTY_PAPER)
        .output(Items.PAPER));
}

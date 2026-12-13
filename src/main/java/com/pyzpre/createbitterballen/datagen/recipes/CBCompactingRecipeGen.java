package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.simibubi.create.api.data.recipe.CompactingRecipeGen;
import com.simibubi.create.foundation.data.recipe.Mods;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class CBCompactingRecipeGen extends CompactingRecipeGen {
    public CBCompactingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings({"SpellCheckingInspection", "unused", "RedundantSuppression"}) // Intellij on some shit
    GeneratedRecipe NULL,

    STAMPPOT = create("stamppot", b -> b
        .require(Items.BAKED_POTATO).require(Items.BAKED_POTATO).require(Items.BAKED_POTATO)
        .require(Items.BAKED_POTATO).require(Items.BAKED_POTATO).require(Items.BAKED_POTATO)
        .require(Items.CARROT).require(Items.CARROT).require(Items.CARROT)
        .output(CBFluids.STAMPPOT.get(), 250)
        .whenModMissing(Mods.FD.getId())),

    STAMPPOT_FD = create(Mods.FD.recipeId("stamppot"), b -> b
        .require(Items.BAKED_POTATO).require(Items.BAKED_POTATO).require(Items.BAKED_POTATO)
        .require(Items.BAKED_POTATO).require(Items.BAKED_POTATO).require(Items.BAKED_POTATO)
        .require(Items.CARROT).require(Items.CARROT).require(Mods.FD, "onion")
        .output(CBFluids.STAMPPOT.get(), 250)
        .whenModLoaded(Mods.FD.getId())),

    UNRIPE_CHEESE = create("unripe_cheese", b -> b
        .require(CBFluids.CURDLED_MILK.get(), 500)
        .output(CBBlocks.UNRIPE_CHEESE));
}

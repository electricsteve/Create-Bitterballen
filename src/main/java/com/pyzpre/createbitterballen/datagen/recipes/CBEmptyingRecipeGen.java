package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.EmptyingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class CBEmptyingRecipeGen extends EmptyingRecipeGen {
    public CBEmptyingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings("unused")
    GeneratedRecipe NULL,

    FRYING_OIL = create("frying_oil", b -> b
        .require(CBItems.FRYING_OIL_BOTTLE)
        .output(Items.GLASS_BOTTLE)
        .output(CBFluids.FRYING_OIL.get(), 250)),

    KETCHUP = create("ketchup", b -> b
        .require(CBItems.KETCHUP_BOTTLE)
        .output(Items.GLASS_BOTTLE)
        .output(CBFluids.KETCHUP.get(), 250)),

    MAYONNAISE = create("mayonnaise", b -> b
        .require(CBItems.MAYONNAISE_BOTTLE)
        .output(Items.GLASS_BOTTLE)
        .output(CBFluids.MAYONNAISE.get(), 250)),

    STAMPPOT = create("stamppot", b -> b
        .require(CBItems.STAMPPOT_BOWL)
        .output(Items.BOWL)
        .output(CBFluids.STAMPPOT.get(), 250));
}

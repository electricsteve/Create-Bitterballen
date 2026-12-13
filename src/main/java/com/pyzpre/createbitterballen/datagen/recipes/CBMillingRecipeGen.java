package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.MillingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class CBMillingRecipeGen extends MillingRecipeGen {
    public CBMillingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings("unused")
    GeneratedRecipe NULL,

    NETHER_WART = create("crushed_nether_wart", b -> b
        .duration(50)
        .require(Items.NETHER_WART)
        .output(CBItems.CRUSHED_NETHER_WART)),

    SUNFLOWER_SEEDS = create("crushed_sunflower_seeds", b -> b
        .duration(50)
        .require(CBBlocks.SUNFLOWERSTEM)
        .output(CBItems.CRUSHED_SUNFLOWER_SEEDS));
}

package com.pyzpre.createbitterballen.datagen.recipes;

import static com.pyzpre.createbitterballen.CreateBitterballen.path;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.MillingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class CBMillingRecipeGen extends MillingRecipeGen {
    public CBMillingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
        simple(Items.NETHER_WART, CBItems.CRUSHED_NETHER_WART);
        simple(CBBlocks.SUNFLOWERSTEM, CBItems.CRUSHED_SUNFLOWER_SEEDS);
    }

    private void simple(ItemLike input, ItemLike output) {
        create(path(output), b -> b.duration(50).require(input).output(output));
    }
}

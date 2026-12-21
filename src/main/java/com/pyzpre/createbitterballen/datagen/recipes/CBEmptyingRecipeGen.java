package com.pyzpre.createbitterballen.datagen.recipes;

import static com.pyzpre.createbitterballen.CreateBitterballen.fluidPath;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.EmptyingRecipeGen;
import com.tterrag.registrate.util.entry.FluidEntry;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class CBEmptyingRecipeGen extends EmptyingRecipeGen {
    public CBEmptyingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);

        simple(CBItems.FRYING_OIL_BOTTLE, Items.GLASS_BOTTLE, CBFluids.FRYING_OIL);
        simple(CBItems.KETCHUP_BOTTLE, Items.GLASS_BOTTLE, CBFluids.KETCHUP);
        simple(CBItems.MAYONNAISE_BOTTLE, Items.GLASS_BOTTLE, CBFluids.MAYONNAISE);
        simple(CBItems.STAMPPOT_BOWL, Items.BOWL, CBFluids.STAMPPOT);
    }

    private void simple(ItemLike input, ItemLike outputItem, FluidEntry<?> outputFluid) {
        create(fluidPath(outputFluid.get()), b ->
            b.require(input).output(outputItem).output(outputFluid.get(), 250));
    }
}

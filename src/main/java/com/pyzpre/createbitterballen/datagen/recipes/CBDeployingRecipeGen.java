package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.DeployingRecipeGen;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CBDeployingRecipeGen extends DeployingRecipeGen {
    public CBDeployingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings("unused")
    GeneratedRecipe NULL,

    COATED_OLIEBOLLEN = create("coated_oliebollen", b -> b
        .require(CBItems.OLIEBOLLEN)
        .require(Items.SUGAR)
        .output(CBItems.COATED_OLIEBOLLEN)),

    FRIKANDEL_SANDWICH = create("frikandel_sandwich", b -> b
        .require(Items.BREAD)
        .require(CBItems.FRIKANDEL)
        .output(CBItems.FRIKANDEL_SANDWICH)),

    KROKET_SANDWICH = create("kroket_sandwich", b -> b
        .require(Items.BREAD)
        .require(CBItems.KROKET)
        .output(CBItems.KROKET_SANDWICH)),

    CHEESE = oxidizationChain(
        List.of(() -> CBBlocks.UNRIPE_CHEESE, () -> CBBlocks.YOUNG_CHEESE, () -> CBBlocks.AGED_CHEESE),
        List.of(() -> CBBlocks.WAXED_UNRIPE_CHEESE, () -> CBBlocks.WAXED_YOUNG_CHEESE, () -> CBBlocks.WAXED_AGED_CHEESE)
    ),

    // TODO: make something better for wrapped items so we don't have to do this in multiple generators
    WRAPPED,
        WRAPPED_CHURROS = wrapped(CBItems.CHURROS, CBItems.WRAPPED_CHURROS),
        WRAPPED_COATED_CHURROS = wrapped(CBItems.COATED_CHURROS, CBItems.WRAPPED_COATED_CHURROS),
        WRAPPED_COATED_STROOPWAFEL = wrapped(CBItems.CHOCOLATE_GLAZED_STROOPWAFEL, CBItems.WRAPPED_COATED_STROOPWAFEL),
        WRAPPED_FRIES = wrapped(CBItems.FRIES, CBItems.WRAPPED_FRIES),
        WRAPPED_STROOPWAFEL = wrapped(CBItems.STROOPWAFEL, CBItems.WRAPPED_STROOPWAFEL);

    private GeneratedRecipe wrapped(ItemLike item, ItemLike wrappedItem) {
        return create(RegisteredObjectsHelper.getKeyOrThrow(wrappedItem.asItem()).getPath(), b -> b
            .require(item)
            .require(Items.PAPER)
            .output(wrappedItem));
    }
}

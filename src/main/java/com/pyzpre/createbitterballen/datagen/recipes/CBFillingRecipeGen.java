package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.AllFluids;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.data.recipe.FillingRecipeGen;
import com.tterrag.registrate.util.entry.FluidEntry;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class CBFillingRecipeGen extends FillingRecipeGen {
    public CBFillingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings("unused")
    GeneratedRecipe NULL,

    SWEET_DOUGH = create("sweet_dough", b -> b
        .require(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag)
        .require(Tags.Fluids.HONEY, 125)
        .output(CBItems.SWEET_DOUGH)),

    COATED,
        COATED_STROOPWAFEL = generic(CBItems.STROOPWAFEL, AllFluids.CHOCOLATE, CBItems.CHOCOLATE_GLAZED_STROOPWAFEL),
        COATED_CHURROS = generic(CBItems.CHURROS, AllFluids.CHOCOLATE, CBItems.COATED_CHURROS),

    TOPPED,
        FRIKANDEL_KETCHUP = generic(CBItems.FRIKANDEL_SANDWICH, CBFluids.KETCHUP, CBItems.KETCHUP_TOPPED_FRIKANDEL_SANDWICH),
        FRIKANDEL_MAYONNAISE = generic(CBItems.FRIKANDEL_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_TOPPED_FRIKANDEL_SANDWICH),
        FRIKANDEL_KETCHUP_MAYONNAISE = swap(CBItems.KETCHUP_TOPPED_FRIKANDEL_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_KETCHUP_TOPPED_FRIKANDEL_SANDWICH, 0),
        FRIKANDEL_MAYONNAISE_KETCHUP = generic(CBItems.MAYONNAISE_TOPPED_FRIKANDEL_SANDWICH, CBFluids.KETCHUP, CBItems.MAYONNAISE_KETCHUP_TOPPED_FRIKANDEL_SANDWICH),
        KROKET_KETCHUP = generic(CBItems.KROKET_SANDWICH, CBFluids.KETCHUP, CBItems.KETCHUP_TOPPED_KROKET_SANDWICH),
        KROKET_MAYONNAISE = generic(CBItems.KROKET_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_TOPPED_KROKET_SANDWICH),
        KROKET_KETCHUP_MAYONNAISE = swap(CBItems.KETCHUP_TOPPED_KROKET_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_KETCHUP_TOPPED_KROKET_SANDWICH, 0),
        KROKET_MAYONNAISE_KETCHUP = generic(CBItems.MAYONNAISE_TOPPED_KROKET_SANDWICH, CBFluids.KETCHUP, CBItems.MAYONNAISE_KETCHUP_TOPPED_KROKET_SANDWICH),

    WRAPPED,
        WRAPPED_COATED_CHURROS = generic(CBItems.WRAPPED_CHURROS, AllFluids.CHOCOLATE, CBItems.WRAPPED_COATED_CHURROS),
        WRAPPED_COATED_STROOPWAFEL = generic(CBItems.WRAPPED_STROOPWAFEL, AllFluids.CHOCOLATE, CBItems.WRAPPED_COATED_STROOPWAFEL),
        WRAPPED_KETCHUP_FRIES = generic(CBItems.WRAPPED_FRIES, CBFluids.KETCHUP, CBItems.WRAPPED_KETCHUP_TOPPED_FRIES),
        WRAPPED_KETCHUP_MAYONNAISE_FRIES = swap(CBItems.WRAPPED_KETCHUP_TOPPED_FRIES, CBFluids.MAYONNAISE, CBItems.WRAPPED_MAYONNAISE_KETCHUP_TOPPED_FRIES, 1),
        WRAPPED_MAYONNAISE_FRIES = generic(CBItems.WRAPPED_FRIES, CBFluids.MAYONNAISE, CBItems.WRAPPED_MAYONNAISE_TOPPED_FRIES),
        WRAPPED_MAYONNAISE_KETCHUP_FRIES = generic(CBItems.WRAPPED_MAYONNAISE_TOPPED_FRIES, CBFluids.KETCHUP, CBItems.WRAPPED_MAYONNAISE_KETCHUP_TOPPED_FRIES),

    FLUIDS,
        FRYING_OIL = generic(Items.GLASS_BOTTLE, CBFluids.FRYING_OIL, CBItems.FRYING_OIL_BOTTLE),
        KETCHUP = generic(Items.GLASS_BOTTLE, CBFluids.KETCHUP, CBItems.KETCHUP_BOTTLE),
        MAYONNAISE = generic(Items.GLASS_BOTTLE, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_BOTTLE),
        STAMPPOT = generic(Items.BOWL, CBFluids.STAMPPOT, CBItems.STAMPPOT_BOWL);

    private GeneratedRecipe generic(ItemLike input, FluidEntry<?> fluid, ItemLike output) {
        return create(RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath(), b -> b
            .require(input)
            .require(fluid.get(), 250)
            .output(output));
    }

    private GeneratedRecipe swap(ItemLike input, @SuppressWarnings("SameParameterValue") FluidEntry<?> fluid, ItemLike output, int start) {
        String path = RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath();
        String[] parts = path.split("_");
        if (parts.length < 2) throw new IllegalArgumentException("Parts in swap are less than 2 and can't swap.");
        String temp = parts[start];
        parts[start] = parts[start + 1];
        parts[start + 1] = temp;
        path = String.join("_", parts);
        return create(path, b -> b
            .require(input)
            .require(fluid.get(), 250)
            .output(output));
    }
}

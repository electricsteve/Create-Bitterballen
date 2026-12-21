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
        create("sweet_dough", b -> b
            .require(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag)
            .require(Tags.Fluids.HONEY, 125)
            .output(CBItems.SWEET_DOUGH));

        generic(CBItems.STROOPWAFEL, AllFluids.CHOCOLATE, CBItems.COATED_STROOPWAFEL);
        generic(CBItems.CHURROS, AllFluids.CHOCOLATE, CBItems.COATED_CHURROS);

        // Sandwiches
        generic(CBItems.FRIKANDEL_SANDWICH, CBFluids.KETCHUP, CBItems.KETCHUP_TOPPED_FRIKANDEL_SANDWICH);
        generic(CBItems.FRIKANDEL_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_TOPPED_FRIKANDEL_SANDWICH);
        swap(CBItems.KETCHUP_TOPPED_FRIKANDEL_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_KETCHUP_TOPPED_FRIKANDEL_SANDWICH, 0);
        generic(CBItems.MAYONNAISE_TOPPED_FRIKANDEL_SANDWICH, CBFluids.KETCHUP, CBItems.MAYONNAISE_KETCHUP_TOPPED_FRIKANDEL_SANDWICH);
        generic(CBItems.KROKET_SANDWICH, CBFluids.KETCHUP, CBItems.KETCHUP_TOPPED_KROKET_SANDWICH);
        generic(CBItems.KROKET_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_TOPPED_KROKET_SANDWICH);
        swap(CBItems.KETCHUP_TOPPED_KROKET_SANDWICH, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_KETCHUP_TOPPED_KROKET_SANDWICH, 0);
        generic(CBItems.MAYONNAISE_TOPPED_KROKET_SANDWICH, CBFluids.KETCHUP, CBItems.MAYONNAISE_KETCHUP_TOPPED_KROKET_SANDWICH);

        // Wrapped
        generic(CBItems.WRAPPED_CHURROS, AllFluids.CHOCOLATE, CBItems.WRAPPED_COATED_CHURROS);
        generic(CBItems.WRAPPED_STROOPWAFEL, AllFluids.CHOCOLATE, CBItems.WRAPPED_COATED_STROOPWAFEL);
        generic(CBItems.WRAPPED_FRIES, CBFluids.KETCHUP, CBItems.WRAPPED_KETCHUP_TOPPED_FRIES);
        swap(CBItems.WRAPPED_KETCHUP_TOPPED_FRIES, CBFluids.MAYONNAISE, CBItems.WRAPPED_MAYONNAISE_KETCHUP_TOPPED_FRIES, 1);
        generic(CBItems.WRAPPED_FRIES, CBFluids.MAYONNAISE, CBItems.WRAPPED_MAYONNAISE_TOPPED_FRIES);
        generic(CBItems.WRAPPED_MAYONNAISE_TOPPED_FRIES, CBFluids.KETCHUP, CBItems.WRAPPED_MAYONNAISE_KETCHUP_TOPPED_FRIES);

        // Fluid bottles/bowls
        generic(Items.GLASS_BOTTLE, CBFluids.FRYING_OIL, CBItems.FRYING_OIL_BOTTLE);
        generic(Items.GLASS_BOTTLE, CBFluids.KETCHUP, CBItems.KETCHUP_BOTTLE);
        generic(Items.GLASS_BOTTLE, CBFluids.MAYONNAISE, CBItems.MAYONNAISE_BOTTLE);
        generic(Items.BOWL, CBFluids.STAMPPOT, CBItems.STAMPPOT_BOWL);
    }

    private void generic(ItemLike input, FluidEntry<?> fluid, ItemLike output) {
        create(RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath(), b -> b
            .require(input)
            .require(fluid.get(), 250)
            .output(output));
    }

    private void swap(ItemLike input, @SuppressWarnings("SameParameterValue") FluidEntry<?> fluid, ItemLike output, int start) {
        String path = RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath();
        String[] parts = path.split("_");
        if (parts.length < 2) throw new IllegalArgumentException("Parts in swap are less than 2 and can't swap.");
        String temp = parts[start];
        parts[start] = parts[start + 1];
        parts[start + 1] = temp;
        path = String.join("_", parts);
        create(path, b -> b
            .require(input)
            .require(fluid.get(), 250)
            .output(output));
    }
}

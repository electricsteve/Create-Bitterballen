package com.pyzpre.createbitterballen.datagen.api;

import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;

import net.minecraft.core.Holder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import org.jetbrains.annotations.Nullable;

public class ProcessingRecipeIngredient {
    @Nullable
    private final Ingredient item;
    @Nullable
    private final SizedFluidIngredient fluid;

    private ProcessingRecipeIngredient(@Nullable Ingredient item, @Nullable SizedFluidIngredient fluid) {
        this.item = item;
        this.fluid = fluid;
    }

    public void apply(ProcessingRecipeBuilder<?, ?, ?> builder) {
        if (item != null) builder.require(item);
        else if (fluid != null) builder.require(fluid);
        else throw new IllegalStateException("Both item and fluid are null");
    }

    public static ProcessingRecipeIngredient item(ItemLike item) {
        return new ProcessingRecipeIngredient(Ingredient.of(item), null);
    }

    public static ProcessingRecipeIngredient itemTag(TagKey<Item> item) {
        return new ProcessingRecipeIngredient(Ingredient.of(item), null);
    }

    public static ProcessingRecipeIngredient fluid(Fluid fluid, int amount) {
        return new ProcessingRecipeIngredient(null, SizedFluidIngredient.of(fluid, amount));
    }

    public static ProcessingRecipeIngredient fluid(Holder<Fluid> fluid, int amount) {
        return new ProcessingRecipeIngredient(null, SizedFluidIngredient.of(fluid.value(), amount));
    }

    public static ProcessingRecipeIngredient fluidTag(TagKey<Fluid> fluid, int amount) {
        return new ProcessingRecipeIngredient(null, SizedFluidIngredient.of(fluid, amount));
    }
}

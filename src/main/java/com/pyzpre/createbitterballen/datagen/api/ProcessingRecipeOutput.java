package com.pyzpre.createbitterballen.datagen.api;

import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.foundation.fluid.FluidHelper;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

import org.jetbrains.annotations.Nullable;

public class ProcessingRecipeOutput {
    @Nullable
    private final ItemStack item;
    private float chance = 1.0f;
    @Nullable
    private final FluidStack fluid;

    public ProcessingRecipeOutput(@Nullable FluidStack fluid) {
        this.item = null;
        this.fluid = fluid;
    }

    public ProcessingRecipeOutput(@Nullable ItemStack item, float chance) {
        this.item = item;
        this.chance = chance;
        this.fluid = null;
    }

    public void apply(ProcessingRecipeBuilder<?, ?, ?> builder) {
        if (item != null) builder.output(chance, item);
        else if (fluid != null) builder.output(fluid);
        else throw new IllegalStateException("Both item and fluid are null");
    }

    public boolean isFluid() {
        return fluid != null;
    }

    public Fluid getFluid() {
        if (fluid == null) return null;
        return fluid.getFluid();
    }

    public Item getItem() {
        if (item == null) return null;
        return item.getItem();
    }

    public static ProcessingRecipeOutput item(ItemLike item) {
        return item(item, 1);
    }

    public static ProcessingRecipeOutput item(ItemLike item, int amount) {
        return item(item, amount, 1.0f);
    }

    public static ProcessingRecipeOutput item(ItemLike item, int amount, float chance) {
        return new ProcessingRecipeOutput(new ItemStack(item, amount), chance);
    }

    public static ProcessingRecipeOutput fluid(Fluid fluid, int amount) {
        fluid = FluidHelper.convertToStill(fluid);
        return new ProcessingRecipeOutput(new FluidStack(fluid, amount));
    }

    public static ProcessingRecipeOutput fluid(Holder<Fluid> fluidHolder, int amount) {
        Fluid fluid = FluidHelper.convertToStill(fluidHolder.value());
        return new ProcessingRecipeOutput(new FluidStack(fluid, amount));
    }
}

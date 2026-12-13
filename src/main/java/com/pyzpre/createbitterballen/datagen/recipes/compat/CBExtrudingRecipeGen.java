package com.pyzpre.createbitterballen.datagen.recipes.compat;

import com.oierbravo.create_mechanical_extruder.ModConstants;
import com.oierbravo.create_mechanical_extruder.components.extruder.recipe.ExtrudingRecipeBuilder;
import com.oierbravo.mechanicals.foundation.data.AbstractMechanicalRecipeGenerator;
import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class CBExtrudingRecipeGen extends AbstractMechanicalRecipeGenerator<ExtrudingRecipeBuilder> {
    public CBExtrudingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID, "extruding", ExtrudingRecipeBuilder::new, "Create: Bitterballen's Extruding");
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        this.create("oil_extruding").withSingleItemOutput(new ProcessingOutput(new ItemStack(CBBlocks.CRYSTALLISED_OIL), 1.0F))
            .withBlockIngredients(RegisteredObjectsHelper.getBlock(CreateBitterballen.asResource("frying_oil")), Blocks.LAVA) // because registrate is just fucked up or smt
            .whenModLoaded(ModConstants.MODID)
            .save(recipeOutput);
    }
}

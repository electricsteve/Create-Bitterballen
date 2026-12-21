package com.pyzpre.createbitterballen.datagen.recipes;

import static com.pyzpre.createbitterballen.CreateBitterballen.fluidPath;
import static com.pyzpre.createbitterballen.CreateBitterballen.path;
import static com.pyzpre.createbitterballen.index.CBBlocks.SUNFLOWERSTEM;
import static com.pyzpre.createbitterballen.index.CBFluids.CURDLED_MILK;
import static com.pyzpre.createbitterballen.index.CBFluids.FRYING_OIL;
import static com.pyzpre.createbitterballen.index.CBFluids.KETCHUP;
import static com.pyzpre.createbitterballen.index.CBFluids.MAYONNAISE;
import static com.pyzpre.createbitterballen.index.CBItems.CRUSHED_NETHER_WART;
import static com.pyzpre.createbitterballen.index.CBItems.KRUIDNOTEN;
import static com.pyzpre.createbitterballen.index.CBItems.SWEET_DOUGH;
import static com.pyzpre.createbitterballen.index.CBTags.Items.CHEESE;
import static com.pyzpre.createbitterballen.index.CBTags.Items.KETCHUP_INGREDIENT;
import static com.pyzpre.createbitterballen.index.CBTags.Items.RAW_MEAT_DELIGHT;
import static com.simibubi.create.AllTags.AllItemTags.FOODS_DOUGH_WHEAT;
import static com.simibubi.create.AllTags.AllItemTags.WHEAT_FLOURS;
import static net.minecraft.world.item.Items.SUNFLOWER;
import static net.neoforged.neoforge.common.Tags.Fluids.MILK;
import static net.neoforged.neoforge.common.Tags.Fluids.WATER;
import static net.neoforged.neoforge.common.Tags.Items.CROPS_POTATO;
import static net.neoforged.neoforge.common.Tags.Items.EGGS;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.datagen.api.ProcessingRecipeIngredient;
import com.pyzpre.createbitterballen.datagen.api.ProcessingRecipeOutput;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.processing.recipe.HeatCondition;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class CBMixingRecipeGen extends MixingRecipeGen {
    public CBMixingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);

        // Cheese wedges
        CBItems.CHEESE_MAP.forEach((block, item) ->
            create((path(block).startsWith("waxed") ? "waxed_" : "") + path(item), b -> b
                .require(block)
                .output(item, 4)));

        // Fluids
        create(true, fluidOutput(CURDLED_MILK, 250), itemInput(CBItems.CRUSHED_NETHER_WART), fluidInput(MILK, 250));
        create(true, fluidOutput(FRYING_OIL, 250), itemInput(CBItems.CRUSHED_SUNFLOWER_SEEDS), fluidInput(WATER, 250));
        create(true, fluidOutput(KETCHUP, 250), itemInput(Items.SUGAR), itemInput(CBItems.CRUSHED_NETHER_WART),
            itemInput(KETCHUP_INGREDIENT.tag), itemInput(KETCHUP_INGREDIENT.tag), fluidInput(WATER, 250));
        create(false, fluidOutput(MAYONNAISE, 250), itemInput(EGGS), itemInput(EGGS), itemInput(EGGS),
            fluidInput(MILK, 250));

        // Raw foods
        create(false, itemOutput(CBItems.RAW_BITTERBALLEN), itemInput(RAW_MEAT_DELIGHT.tag),
            itemInput(WHEAT_FLOURS.tag), fluidInput(MILK, 125));
        create(false, itemOutput(CBItems.RAW_CHEESE_SOUFFLE), itemInput(CHEESE.tag), itemInput(WHEAT_FLOURS.tag));
        create(false, itemOutput(CBItems.RAW_CHURROS), itemInput(FOODS_DOUGH_WHEAT.tag), itemInput(Items.SUGAR));
        create(false, itemOutput(CBItems.RAW_EGGBALL), itemInput(EGGS), itemInput(WHEAT_FLOURS.tag));
        create(false, itemOutput(CBItems.RAW_FRIES), itemInput(CROPS_POTATO));
        create(false, itemOutput(CBItems.RAW_FRIKANDEL), itemInput(RAW_MEAT_DELIGHT.tag),
            itemInput(WHEAT_FLOURS.tag), itemInput(EGGS));
        create(false, itemOutput(CBItems.RAW_KROKET), itemInput(RAW_MEAT_DELIGHT.tag),
            itemInput(WHEAT_FLOURS.tag), itemInput(WHEAT_FLOURS.tag), fluidInput(MILK, 250));

        // Foods
        create(true, itemOutput(KRUIDNOTEN, 2), itemInput(SWEET_DOUGH), itemInput(CRUSHED_NETHER_WART));

        // Misc
        create(false, itemOutput(SUNFLOWERSTEM.asItem()), itemOutput(SUNFLOWERSTEM, 1, 0.1f), itemInput(SUNFLOWER));
    }

    private void create(boolean heated, ProcessingRecipeOutput output, ProcessingRecipeIngredient... ingredients) {
        create(output.isFluid() ? fluidPath(output.getFluid()) : path(output.getItem()), b -> {
            if (heated) b.requiresHeat(HeatCondition.HEATED);
            for (ProcessingRecipeIngredient ingredient : ingredients) ingredient.apply(b);
            output.apply(b);
            return b;
        });
    }

    private void create(boolean heated, ProcessingRecipeOutput output, ProcessingRecipeOutput output2, ProcessingRecipeIngredient... ingredients) {
        create(output.isFluid() ? fluidPath(output.getFluid()) : path(output.getItem()), b -> {
            if (heated) b.requiresHeat(HeatCondition.HEATED);
            for (ProcessingRecipeIngredient ingredient : ingredients) ingredient.apply(b);
            output.apply(b);
            output2.apply(b);
            return b;
        });
    }

    private ProcessingRecipeIngredient itemInput(ItemLike item) {
        return ProcessingRecipeIngredient.item(item);
    }

    private ProcessingRecipeIngredient itemInput(TagKey<Item> item) {
        return ProcessingRecipeIngredient.itemTag(item);
    }

    private ProcessingRecipeIngredient fluidInput(TagKey<Fluid> fluid, int amount) {
        return ProcessingRecipeIngredient.fluidTag(fluid, amount);
    }

    private ProcessingRecipeOutput itemOutput(ItemLike item) {
        return ProcessingRecipeOutput.item(item);
    }

    private ProcessingRecipeOutput itemOutput(ItemLike item, int amount) {
        return ProcessingRecipeOutput.item(item, amount);
    }

    private ProcessingRecipeOutput itemOutput(ItemLike item, int amount, float chance) {
        return ProcessingRecipeOutput.item(item, amount, chance);
    }

    private ProcessingRecipeOutput fluidOutput(Holder<Fluid> fluid, int amount) {
        return ProcessingRecipeOutput.fluid(fluid, amount);
    }
}

package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;
import com.pyzpre.createbitterballen.index.CBTags;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.processing.recipe.HeatCondition;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class CBMixingRecipeGen extends MixingRecipeGen {
    public CBMixingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings("unused")
    GeneratedRecipe NULL,

    CHEESE,
        AGED = cheese(CBBlocks.AGED_CHEESE, CBItems.AGED_CHEESE_WEDGE, false),
        YOUNG = cheese(CBBlocks.YOUNG_CHEESE, CBItems.YOUNG_CHEESE_WEDGE, false),
        UNRIPE = cheese(CBBlocks.UNRIPE_CHEESE, CBItems.UNRIPE_CHEESE_WEDGE, false),
        WAXED_AGED = cheese(CBBlocks.WAXED_AGED_CHEESE, CBItems.AGED_CHEESE_WEDGE, true),
        WAXED_YOUNG = cheese(CBBlocks.WAXED_YOUNG_CHEESE, CBItems.YOUNG_CHEESE_WEDGE, true),
        WAXED_UNRIPE = cheese(CBBlocks.WAXED_UNRIPE_CHEESE, CBItems.UNRIPE_CHEESE_WEDGE, true),

    FLUIDS,
        CURDLED_MILK = create("curdled_milk", b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(CBItems.CRUSHED_NETHER_WART)
            .require(Tags.Fluids.MILK, 250)
            .output(CBFluids.CURDLED_MILK.get(), 250)),
        FRYING_OIL = create("frying_oil", b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(CBItems.CRUSHED_SUNFLOWER_SEEDS)
            .require(Tags.Fluids.WATER, 250)
            .output(CBFluids.FRYING_OIL.get(), 250)),
        KETCHUP = create("ketchup", b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(Items.SUGAR)
            .require(CBItems.CRUSHED_NETHER_WART)
            .require(CBTags.Items.KETCHUP_INGREDIENT.tag)
            .require(CBTags.Items.KETCHUP_INGREDIENT.tag)
            .require(Tags.Fluids.WATER, 250)
            .output(CBFluids.KETCHUP.get(), 250)),
        MAYONNAISE = create("mayonnaise", b -> b
            .require(Tags.Items.EGGS)
            .require(Tags.Items.EGGS)
            .require(Tags.Items.EGGS)
            .require(Tags.Fluids.MILK, 250)
            .output(CBFluids.MAYONNAISE.get(), 250)),

    SNACKS,
        BITTERBALLEN = create("raw_bitterballen", b -> b
            .require(CBTags.Items.RAW_MEAT_DELIGHT.tag)
            .require(AllTags.AllItemTags.WHEAT_FLOURS.tag)
            .require(Tags.Fluids.MILK, 125)
            .output(CBItems.RAW_BITTERBALLEN)),
        CHEESE_SOUFFLE = create("raw_cheese_souffle", b -> b
            .require(CBTags.Items.CHEESE.tag)
            .require(AllTags.AllItemTags.WHEAT_FLOURS.tag)
            .output(CBItems.RAW_CHEESE_SOUFFLE)),
        CHURROS = create("raw_churros", b -> b
            .require(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag)
            .require(Items.SUGAR)
            .output(CBItems.RAW_CHURROS)),
        EGGBALL = create("raw_eggball", b -> b
            .require(Tags.Items.EGGS)
            .require(AllTags.AllItemTags.WHEAT_FLOURS.tag)
            .output(CBItems.RAW_EGGBALL)),
        FRIES = create("raw_fries", b -> b
            .require(Tags.Items.CROPS_POTATO)
            .output(CBItems.RAW_FRIES)),
        FRIKANDEL = create("raw_frikandel", b -> b
            .require(CBTags.Items.RAW_MEAT_DELIGHT.tag)
            .require(AllTags.AllItemTags.WHEAT_FLOURS.tag)
            .require(Tags.Items.EGGS)
            .output(CBItems.RAW_FRIKANDEL)),
        KROKET = create("raw_kroket", b -> b
            .require(CBTags.Items.RAW_MEAT_DELIGHT.tag)
            .require(AllTags.AllItemTags.WHEAT_FLOURS.tag)
            .require(AllTags.AllItemTags.WHEAT_FLOURS.tag)
            .require(Tags.Fluids.MILK, 250)
            .output(CBItems.RAW_KROKET)),

    MISC,
        KRUIDNOTEN = create("kruidnoten", b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(CBItems.SWEET_DOUGH)
            .require(CBItems.CRUSHED_NETHER_WART)
            .output(CBItems.KRUIDNOTEN, 2)),
        SUNFLOWER_SEEDS = create("sunflower_seeds", b -> b
            .require(Items.SUNFLOWER)
            .output(CBBlocks.SUNFLOWERSTEM)
            .output(0.1f, CBBlocks.SUNFLOWERSTEM));

    private GeneratedRecipe cheese(ItemLike input, ItemLike output, boolean waxed) {
        return create((waxed ? "waxed_" : "") + RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath(), b -> b
            .require(input)
            .output(output, 4));
    }
}

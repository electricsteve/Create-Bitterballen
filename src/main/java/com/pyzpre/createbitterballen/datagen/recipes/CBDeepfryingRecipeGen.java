package com.pyzpre.createbitterballen.datagen.recipes;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.datagen.api.DeepFryingRecipeGen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;
import com.pyzpre.createbitterballen.index.CBTags;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.fluids.potion.PotionFluidHandler;
import com.simibubi.create.content.processing.recipe.HeatCondition;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;

import java.util.concurrent.CompletableFuture;

public class CBDeepfryingRecipeGen extends DeepFryingRecipeGen {
    public CBDeepfryingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @SuppressWarnings("unused")
    GeneratedRecipe NULL,

    SNACKS,
        BITTERBALLEN = create(CBItems.RAW_BITTERBALLEN, CBItems.BITTERBALLEN),
        CHEESE_SOUFFLE = create(CBItems.RAW_CHEESE_SOUFFLE, CBItems.CHEESE_SOUFFLE),
        CHURROS = create(CBItems.RAW_CHURROS, CBItems.CHURROS),
        EGGBALL = create(CBItems.RAW_EGGBALL, CBItems.EGGBALL),
        ENDERBALL = create(Items.ENDER_PEARL, CBItems.ENDERBALL),
        FRIES = create(CBItems.RAW_FRIES, CBItems.FRIES),
        FRIKANDEL = create(CBItems.RAW_FRIKANDEL, CBItems.FRIKANDEL),
        KROKET = create(CBItems.RAW_KROKET, CBItems.KROKET),
        OLIEBOLLEN = create(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag, CBItems.OLIEBOLLEN),

    FROGLIGHTS,
        OCHRE = froglight(Potions.FIRE_RESISTANCE, Items.OCHRE_FROGLIGHT),
        PEARLESCENT = froglight(Potions.INVISIBILITY, Items.PEARLESCENT_FROGLIGHT),
        VERDANT = froglight(Potions.LEAPING, Items.VERDANT_FROGLIGHT),

    MISC,
        CRYSTALLISED_OIL = create("crystallised_oil", b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(Items.MAGMA_BLOCK)
            .require(CBFluids.FRYING_OIL.get(), 1000)
            .output(CBBlocks.CRYSTALLISED_OIL)),
        ICE = create("ice", b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(CBTags.Items.ICE.tag)
            .require(CBFluids.FRYING_OIL.get(), 125)
            .output(Fluids.WATER, 500));

    private GeneratedRecipe create(ItemLike raw, ItemLike fried) {
        return create(RegisteredObjectsHelper.getKeyOrThrow(fried.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(raw)
            .require(CBFluids.FRYING_OIL.get(), 125)
            .output(fried));
    }

    @SuppressWarnings("SameParameterValue")
    private GeneratedRecipe create(TagKey<Item> raw, ItemLike fried) {
        return create(RegisteredObjectsHelper.getKeyOrThrow(fried.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(raw)
            .require(CBFluids.FRYING_OIL.get(), 125)
            .output(fried));
    }

    private GeneratedRecipe froglight(Holder<Potion> potion, ItemLike froglight) {
        return create(RegisteredObjectsHelper.getKeyOrThrow(froglight.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(Items.MAGMA_BLOCK)
            .require(PotionFluidHandler.potionIngredient(potion, 250))
            .output(froglight));
    }
}

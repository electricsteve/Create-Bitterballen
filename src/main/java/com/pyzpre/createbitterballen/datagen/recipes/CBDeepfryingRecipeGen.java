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


        heated(CBItems.RAW_BITTERBALLEN, CBItems.BITTERBALLEN);
        heated(CBItems.RAW_CHEESE_SOUFFLE, CBItems.CHEESE_SOUFFLE);
        heated(CBItems.RAW_CHURROS, CBItems.CHURROS);
        heated(CBItems.RAW_EGGBALL, CBItems.EGGBALL);

        heated(Items.ENDER_PEARL, CBItems.ENDERBALL);
        heated(CBItems.RAW_FRIES, CBItems.FRIES);
        heated(CBItems.RAW_FRIKANDEL, CBItems.FRIKANDEL);
        heated(CBItems.RAW_KROKET, CBItems.KROKET);
        heated(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag, CBItems.OLIEBOLLEN);

        froglight(Potions.FIRE_RESISTANCE, Items.OCHRE_FROGLIGHT);
        froglight(Potions.INVISIBILITY, Items.PEARLESCENT_FROGLIGHT);
        froglight(Potions.LEAPING, Items.VERDANT_FROGLIGHT);

        heated(Items.MAGMA_BLOCK, CBBlocks.CRYSTALLISED_OIL, 1000);
        create("ice", b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(CBTags.Items.ICE.tag)
            .require(CBFluids.FRYING_OIL.get(), 125)
            .output(Fluids.WATER, 500));
    }

    private void heated(ItemLike raw, ItemLike fried, int amount) {
        create(RegisteredObjectsHelper.getKeyOrThrow(fried.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(raw)
            .require(CBFluids.FRYING_OIL.get(), amount)
            .output(fried));
    }

    private void heated(ItemLike raw, ItemLike fried) {
        heated(raw, fried, 125);
    }

    @SuppressWarnings("SameParameterValue")
    private void heated(TagKey<Item> raw, ItemLike fried) {
        create(RegisteredObjectsHelper.getKeyOrThrow(fried.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(raw)
            .require(CBFluids.FRYING_OIL.get(), 125)
            .output(fried));
    }

    private void froglight(Holder<Potion> potion, ItemLike froglight) {
        create(RegisteredObjectsHelper.getKeyOrThrow(froglight.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(Items.MAGMA_BLOCK)
            .require(PotionFluidHandler.potionIngredient(potion, 250))
            .output(froglight));
    }
}

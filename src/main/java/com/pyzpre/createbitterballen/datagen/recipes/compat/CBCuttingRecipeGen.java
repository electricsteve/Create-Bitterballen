package com.pyzpre.createbitterballen.datagen.recipes.compat;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.foundation.data.recipe.Mods;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import java.util.concurrent.CompletableFuture;

import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

public class CBCuttingRecipeGen extends BaseRecipeProvider {
    public CBCuttingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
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

    CRUSHED_NETHER_WART = create("crushed_nether_wart",
        c(Items.NETHER_WART, CommonTags.Items.TOOLS_KNIFE, CBItems.CRUSHED_NETHER_WART, 1)),

    RAW_FRIES = create("raw_fries",
        c(Items.POTATO, CommonTags.Items.TOOLS_KNIFE, CBItems.RAW_FRIES, 1));

    protected GeneratedRecipe create(String name, CuttingBoardRecipeBuilder builder) {
        GeneratedRecipe generatedRecipe =
            c -> builder
                .build(c.withConditions(new ModLoadedCondition(Mods.FD.getId())), asResource("cutting/" + name));
        all.add(generatedRecipe);
        return generatedRecipe;
    }

    protected GeneratedRecipe cheese(ItemLike input, ItemLike output, boolean waxed) {
        return create((waxed ? "waxed_" : "") + RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath(),
            c(input, CommonTags.Items.TOOLS_KNIFE, output, 4));
    }

    protected CuttingBoardRecipeBuilder c(ItemLike input, TagKey<Item> tool, ItemLike output, int outputAmount) {
        return c(Ingredient.of(input), Ingredient.of(tool), output, outputAmount);
    }

    protected CuttingBoardRecipeBuilder c(Ingredient ingredient, Ingredient tool, ItemLike mainResult, int count) {
        return new CuttingBoardRecipeBuilder(ingredient, tool, mainResult, count, 1.0F);
    }
}

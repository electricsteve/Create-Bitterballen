package com.pyzpre.createbitterballen.datagen.recipes.compat;

import static com.pyzpre.createbitterballen.CreateBitterballen.path;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.foundation.data.recipe.Mods;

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

        CBItems.CHEESE_MAP.forEach((block, item) ->
            create((path(block).startsWith("waxed") ? "waxed_" : "") + path(item),
                c(block, CommonTags.Items.TOOLS_KNIFE, item, 4)));
        create("crushed_nether_wart", knife(Items.NETHER_WART, CBItems.CRUSHED_NETHER_WART));
        create("raw_fries", knife(Items.POTATO, CBItems.RAW_FRIES));
    }

    private CuttingBoardRecipeBuilder knife(ItemLike input, ItemLike output) {
        return c(input, CommonTags.Items.TOOLS_KNIFE, output, 1);
    }

    protected GeneratedRecipe create(String name, CuttingBoardRecipeBuilder builder) {
        GeneratedRecipe generatedRecipe =
            c -> builder
                .build(c.withConditions(new ModLoadedCondition(Mods.FD.getId())), asResource("cutting/" + name));
        all.add(generatedRecipe);
        return generatedRecipe;
    }

    protected CuttingBoardRecipeBuilder c(ItemLike input, TagKey<Item> tool, ItemLike output, int outputAmount) {
        return c(Ingredient.of(input), Ingredient.of(tool), output, outputAmount);
    }

    protected CuttingBoardRecipeBuilder c(Ingredient ingredient, Ingredient tool, ItemLike mainResult, int count) {
        return new CuttingBoardRecipeBuilder(ingredient, tool, mainResult, count, 1.0F);
    }
}

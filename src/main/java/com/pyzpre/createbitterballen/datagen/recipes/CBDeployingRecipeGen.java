package com.pyzpre.createbitterballen.datagen.recipes;

import static com.pyzpre.createbitterballen.CreateBitterballen.path;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.data.recipe.DeployingRecipeGen;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CBDeployingRecipeGen extends DeployingRecipeGen {
    public CBDeployingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);

        simple(CBItems.OLIEBOLLEN, Items.SUGAR, CBItems.COATED_OLIEBOLLEN);
        simple(Items.BREAD, CBItems.FRIKANDEL, CBItems.FRIKANDEL_SANDWICH);
        simple(Items.BREAD, CBItems.KROKET, CBItems.KROKET_SANDWICH);
        oxidizationChain(
            List.of(() -> CBBlocks.UNRIPE_CHEESE, () -> CBBlocks.YOUNG_CHEESE, () -> CBBlocks.AGED_CHEESE),
            List.of(() -> CBBlocks.WAXED_UNRIPE_CHEESE, () -> CBBlocks.WAXED_YOUNG_CHEESE, () -> CBBlocks.WAXED_AGED_CHEESE)
        );
        CBItems.WRAPPED_MAP.forEach((item, wrappedItem) ->
            create(RegisteredObjectsHelper.getKeyOrThrow(wrappedItem.asItem()).getPath(), b -> b
                .require(item)
                .require(Items.PAPER)
                .output(wrappedItem)));
    }

    private void simple(ItemLike input, ItemLike deployed, ItemLike output) {
        create(path(output), b -> b.require(input).require(deployed).output(output));
    }
}

package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.BlockRegistry;
import com.pyzpre.createbitterballen.index.CBTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import appeng.api.ids.AETags;

public class CBBlockTagsProvider extends BlockTagsProvider {
    public CBBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CreateBitterballen.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        // ae2
        this.tag(AETags.GROWTH_ACCELERATABLE)
            .add(BlockRegistry.SUNFLOWERSTEM.value());
        // mod
        this.tag(CBTags.Blocks.CHEESE.tag)
            .add(BlockRegistry.UNRIPE_CHEESE.value())
            .add(BlockRegistry.WAXED_UNRIPE_CHEESE.value())
            .add(BlockRegistry.YOUNG_CHEESE.value())
            .add(BlockRegistry.WAXED_YOUNG_CHEESE.value())
            .add(BlockRegistry.AGED_CHEESE.value())
            .add(BlockRegistry.WAXED_AGED_CHEESE.value());
    }
}

package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CBBiomeTagsProvider extends BiomeTagsProvider {
    public CBBiomeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, provider, CreateBitterballen.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(CBTags.Biomes.HERRING_OCEAN.tag)
            .add(Biomes.OCEAN)
            .add(Biomes.COLD_OCEAN)
            .add(Biomes.FROZEN_OCEAN)
            .add(Biomes.DEEP_OCEAN);
    }
}

package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.index.CBBlocks;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Oxidizable;
import net.neoforged.neoforge.registries.datamaps.builtin.Waxable;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class CBDataMapProvider extends DataMapProvider {
    public CBDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.@NotNull Provider provider) {
        this.builder(NeoForgeDataMaps.OXIDIZABLES)
            .add(CBBlocks.UNRIPE_CHEESE.getKey(), new Oxidizable(CBBlocks.YOUNG_CHEESE.value()), false)
            .add(CBBlocks.YOUNG_CHEESE.getKey(), new Oxidizable(CBBlocks.AGED_CHEESE.value()), false);
        this.builder(NeoForgeDataMaps.WAXABLES)
            .add(CBBlocks.UNRIPE_CHEESE.getKey(), new Waxable(CBBlocks.WAXED_UNRIPE_CHEESE.value()), false)
            .add(CBBlocks.YOUNG_CHEESE.getKey(), new Waxable(CBBlocks.WAXED_YOUNG_CHEESE.value()), false)
            .add(CBBlocks.AGED_CHEESE.getKey(), new Waxable(CBBlocks.WAXED_AGED_CHEESE.value()), false);
    }
}

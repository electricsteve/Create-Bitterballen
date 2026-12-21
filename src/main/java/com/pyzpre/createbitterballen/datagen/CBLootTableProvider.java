package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.block.CheeseBlock;
import com.pyzpre.createbitterballen.index.CBItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class CBLootTableProvider extends LootTableProvider {
    public CBLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Set.of(), List.of(
            new SubProviderEntry(
                Cheese::new, LootContextParamSets.EMPTY
            )
        ), registries);
    }

    public static class Cheese implements LootTableSubProvider {
        public Cheese(HolderLookup.Provider lookupProvider) {
        }

        @Override
        public void generate(@NotNull BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
            CBItems.CHEESE_MAP.forEach((block, item) ->
                output.accept(
                    CheeseBlock.getLootKey(block.get()), LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(4))
                            .add(LootItem.lootTableItem(item.get()))
                        )
                ));
        }
    }
}

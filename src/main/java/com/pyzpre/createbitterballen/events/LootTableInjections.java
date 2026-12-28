package com.pyzpre.createbitterballen.events;

import com.pyzpre.createbitterballen.index.CBItems;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.LootTableLoadEvent;

public class LootTableInjections {
    public static void register() {
        NeoForge.EVENT_BUS.addListener(LootTableInjections::onLootTableLoad);
    }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (event.getKey().equals(BuiltInLootTables.FISHING_FISH)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                .name("bitterballen_injected_fish")
                .add(LootItem.lootTableItem(CBItems.RAW_HERRING.get()))
                .setRolls(ConstantValue.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(0.10f)); // 10% chance

            event.getTable().addPool(poolBuilder.build());
        }
    }
}

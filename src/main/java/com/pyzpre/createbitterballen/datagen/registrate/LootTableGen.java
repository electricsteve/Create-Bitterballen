package com.pyzpre.createbitterballen.datagen.registrate;

import com.pyzpre.createbitterballen.block.CBSunflowerBlock;
import com.pyzpre.createbitterballen.entity.HerringEntity;
import com.pyzpre.createbitterballen.index.CBItems;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import com.tterrag.registrate.providers.loot.RegistrateEntityLootTables;

import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public class LootTableGen {
    public static void sunflower(RegistrateBlockLootTables lootTables, CBSunflowerBlock block) {
        lootTables.add(block,
            LootTable.lootTable().withPool(lootTables.applyExplosionCondition(block,
                LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(block))
                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block).setProperties(
                        StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER)
                    )))
            )
        );
    }

    public static void herring(RegistrateEntityLootTables tables, EntityType<HerringEntity> entity) {
        tables.add(entity, LootTable.lootTable()
            .withPool(
                LootPool.lootPool()
                    .add(LootItem.lootTableItem(CBItems.RAW_HERRING).apply(SmeltItemFunction.smelted().when(tables.shouldSmeltLoot())))
            )
            .withPool(
                LootPool.lootPool()
                    .add(LootItem.lootTableItem(Items.BONE_MEAL))
                    .when(LootItemRandomChanceCondition.randomChance(0.05F))
            ));
    }
}

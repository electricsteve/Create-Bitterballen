package com.pyzpre.createbitterballen.index;

import static com.pyzpre.createbitterballen.CreateBitterballen.REGISTRATE;

import com.pyzpre.createbitterballen.datagen.registrate.LootTableGen;
import com.pyzpre.createbitterballen.entity.HerringEntity;
import com.tterrag.registrate.util.entry.EntityEntry;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

public class CBEntities {
    public static final EntityEntry<HerringEntity> HERRING = REGISTRATE
        .entity("herring", HerringEntity::new, MobCategory.WATER_AMBIENT)
        .properties(b -> b.sized(0.65f, 0.4f))
        .loot(LootTableGen::herring)
        .register();

    public static void register(IEventBus eventBus) {
        eventBus.addListener(CBEntities::onRegisterAttributes);
    }

    public static void onRegisterAttributes(EntityAttributeCreationEvent event) {
        event.put(HERRING.get(), HerringEntity.createAttributes().build());
    }

}

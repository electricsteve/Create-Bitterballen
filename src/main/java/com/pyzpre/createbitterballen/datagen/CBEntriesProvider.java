package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBEffects;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.api.equipment.potatoCannon.PotatoCannonProjectileType;
import com.simibubi.create.api.registry.CreateRegistries;
import com.simibubi.create.content.equipment.potatoCannon.AllPotatoProjectileEntityHitActions;
import com.simibubi.create.content.equipment.potatoCannon.AllPotatoProjectileRenderModes;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class CBEntriesProvider extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
        .add(CreateRegistries.POTATO_PROJECTILE_TYPE, CBEntriesProvider::potatoProjectileType);

    public CBEntriesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(CreateBitterballen.MOD_ID));
    }

    private static void potatoProjectileType(BootstrapContext<PotatoCannonProjectileType> ctx) {
        register(ctx, "bitterballen", new PotatoCannonProjectileType.Builder()
            .addItems(CBItems.BITTERBALLEN)
            .damage(4)
            .reloadTicks(12)
            .velocity(1.25f)
            .knockback(0.4f)
            .soundPitch(1.5f)
            .splitInto(3)
            .renderMode(new AllPotatoProjectileRenderModes.TowardMotion(140, 1))
            .preEntityHit(new AllPotatoProjectileEntityHitActions.SetOnFire(60))
            .build());
        register(ctx, "coated_oliebollen", new PotatoCannonProjectileType.Builder()
            .addItems(CBItems.COATED_OLIEBOLLEN)
            .damage(4)
            .reloadTicks(10)
            .velocity(1.25f)
            .knockback(0.4f)
            .soundPitch(1.5f)
            .splitInto(3)
            .renderMode(new AllPotatoProjectileRenderModes.TowardMotion(140, 1))
            .onEntityHit(new AllPotatoProjectileEntityHitActions.PotionEffect(CBEffects.OILED_UP, 1, 200, false))
            .build());
        register(ctx, "frikandel", new PotatoCannonProjectileType.Builder()
            .addItems(CBItems.FRIKANDEL)
            .damage(4)
            .reloadTicks(10)
            .velocity(1.45f)
            .knockback(0.3f)
            .soundPitch(1.5f)
            .renderMode(new AllPotatoProjectileRenderModes.TowardMotion(140, 1))
            .build());
        register(ctx, "kroket", new PotatoCannonProjectileType.Builder()
            .addItems(CBItems.KROKET)
            .damage(5)
            .reloadTicks(15)
            .velocity(1.45f)
            .knockback(0.4f)
            .soundPitch(1.5f)
            .renderMode(new AllPotatoProjectileRenderModes.TowardMotion(140, 1))
            .preEntityHit(new AllPotatoProjectileEntityHitActions.SetOnFire(60))
            .build());
        register(ctx, "kruidnoten", new PotatoCannonProjectileType.Builder()
            .addItems(CBItems.KRUIDNOTEN)
            .damage(2)
            .reloadTicks(5)
            .velocity(1.25f)
            .knockback(0.2f)
            .soundPitch(1.5f)
            .splitInto(2)
            .renderMode(new AllPotatoProjectileRenderModes.TowardMotion(140, 1))
            .build());
        register(ctx, "oliebollen", new PotatoCannonProjectileType.Builder()
            .addItems(CBItems.OLIEBOLLEN)
            .damage(4)
            .reloadTicks(10)
            .velocity(1.25f)
            .knockback(0.4f)
            .soundPitch(1.5f)
            .splitInto(3)
            .renderMode(new AllPotatoProjectileRenderModes.TowardMotion(140, 1))
            .onEntityHit(new AllPotatoProjectileEntityHitActions.PotionEffect(CBEffects.OILED_UP, 1, 200, false))
            .build());
    }

    private static void register(BootstrapContext<PotatoCannonProjectileType> ctx, String name, PotatoCannonProjectileType type) {
        ctx.register(ResourceKey.create(CreateRegistries.POTATO_PROJECTILE_TYPE, CreateBitterballen.asResource(name)), type);
    }
}

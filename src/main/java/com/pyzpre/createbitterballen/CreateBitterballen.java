package com.pyzpre.createbitterballen;

import static net.neoforged.neoforge.common.NeoForge.EVENT_BUS;

import com.pyzpre.createbitterballen.block.mechanicalfryer.MechanicalFryerEntity;
import com.pyzpre.createbitterballen.datagen.CBBiomeTagsProvider;
import com.pyzpre.createbitterballen.datagen.CBBlockTagsProvider;
import com.pyzpre.createbitterballen.datagen.CBDataMapProvider;
import com.pyzpre.createbitterballen.datagen.CBEntriesProvider;
import com.pyzpre.createbitterballen.datagen.CBItemTagsProvider;
import com.pyzpre.createbitterballen.datagen.CBLootTableProvider;
import com.pyzpre.createbitterballen.datagen.CBRecipeProvider;
import com.pyzpre.createbitterballen.datagen.registrate.LangGen;
import com.pyzpre.createbitterballen.events.EntityEffectHandler;
import com.pyzpre.createbitterballen.events.LootTableInjections;
import com.pyzpre.createbitterballen.events.SunflowerInteractionHandler;
import com.pyzpre.createbitterballen.index.CBAdvancementTriggers;
import com.pyzpre.createbitterballen.index.CBAdvancements;
import com.pyzpre.createbitterballen.index.CBBlockEntities;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBEffects;
import com.pyzpre.createbitterballen.index.CBEntities;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;
import com.pyzpre.createbitterballen.index.CBPartials;
import com.pyzpre.createbitterballen.index.CBRecipes;
import com.pyzpre.createbitterballen.index.CBSounds;
import com.pyzpre.createbitterballen.ponder.CBPonderPlugin;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.entry.ItemEntry;

import net.createmod.catnip.lang.FontHelper;
import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

@Mod(CreateBitterballen.MOD_ID)
public class CreateBitterballen {

    public static final String MOD_ID = "create_bic_bit";
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(CreateBitterballen.MOD_ID)
        .defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
        .setTooltipModifierFactory(item ->
            new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                .andThen(TooltipModifier.mapNull(KineticStats.create(item)))
        );

    public static final Random RANDOM = new Random();

    public CreateBitterballen(IEventBus eventBus) {
        REGISTRATE.registerEventListeners(eventBus);
        CBFluids.register();
        CBEntities.register(eventBus);
        CBSounds.prepare();
        CBPartials.init();
        CBBlocks.register();
        CBBlockEntities.register();
        EVENT_BUS.register(new EntityEffectHandler());
        CBItems.register();
        LootTableInjections.register();
        CBEffects.register(eventBus);
        CreateBitterballenTabs.register(eventBus);
        CBRecipes.register(eventBus);
        eventBus.addListener(this::setup);
        eventBus.addListener(this::setupClient);
        eventBus.addListener(this::dataGen);
        eventBus.addListener(CBSounds::register);
        eventBus.addListener(this::onRegister);
        EVENT_BUS.register(SunflowerInteractionHandler.class);
        LangGen.addLang(REGISTRATE);
    }

    @EventBusSubscriber(modid = CreateBitterballen.MOD_ID)
    public static class ModCapabilityRegistrar {
        @SubscribeEvent
        public static void registerCapabilities(RegisterCapabilitiesEvent event) {
            MechanicalFryerEntity.registerCapabilities(event);
        }
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(CBFluids::registerFluidInteractions);
    }

    public void onRegister(final RegisterEvent event) {
        if (event.getRegistry() == BuiltInRegistries.TRIGGER_TYPES) {
            CBAdvancements.register();
            CBAdvancementTriggers.register();
        }
    }

    private void setupClient(final FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(CBFluids.FRYING_OIL.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(CBFluids.FRYING_OIL.getSource(), RenderType.translucent());
        PonderIndex.addPlugin(new CBPonderPlugin());
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    private void dataGen(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        generator.addProvider(event.includeClient(), CBSounds.provider(generator));
        generator.addProvider(event.includeServer(), new CBAdvancements(output, lookupProvider));
        generator.addProvider(event.includeServer(), new CBLootTableProvider(output, lookupProvider));
        generator.addProvider(event.includeServer(), new CBDataMapProvider(output, lookupProvider));
        generator.addProvider(event.includeServer(), new CBEntriesProvider(output, lookupProvider));
        TagsProvider<Block> blockTagsProvider = generator.addProvider(event.includeServer(), new CBBlockTagsProvider(output, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), new CBItemTagsProvider(output, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
        generator.addProvider(event.includeServer(), new CBBiomeTagsProvider(output, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), new CBRecipeProvider(output, lookupProvider));
        CBRecipeProvider.registerAllProcessing(generator, output, lookupProvider);
    }

    public static String path(ItemLike itemLike) {
        if (itemLike instanceof ItemEntry<?> itemEntry)
            return RegisteredObjectsHelper.getKeyOrThrow(itemEntry.asItem()).getPath();
        else if (itemLike instanceof BlockEntry<?> blockEntry)
            return RegisteredObjectsHelper.getKeyOrThrow(blockEntry.asItem()).getPath();
        else return RegisteredObjectsHelper.getKeyOrThrow(itemLike).getPath();
    }

    public static String fluidPath(Fluid fluid) {
        String path = RegisteredObjectsHelper.getKeyOrThrow(fluid).getPath();
        return path.startsWith("flowing_") ? path.substring(8) : path;
    }
}

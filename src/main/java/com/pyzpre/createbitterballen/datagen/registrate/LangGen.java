package com.pyzpre.createbitterballen.datagen.registrate;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.AdvancementRegistry;
import com.pyzpre.createbitterballen.index.EffectRegistry;
import com.pyzpre.createbitterballen.index.EntityRegistry;
import com.pyzpre.createbitterballen.index.SoundsRegistry;
import com.pyzpre.createbitterballen.ponder.CBPonderPlugin;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.providers.ProviderType;

import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.resources.ResourceLocation;

import java.util.function.BiConsumer;

public class LangGen {
    private static final ResourceLocation WRAPPED_TOOLTIP = CreateBitterballen.asResource("wrapped/tooltip");
    private static final ResourceLocation CHEESE_TOOLTIP = CreateBitterballen.asResource("cheese/tooltip");

    public static void addLang(CreateRegistrate registrate) {
        registrate.addRawLang("itemGroup.create_bic_bit", "Create: Bitterballen");
        registrate.addRawLang("create_bic_bit.recipe.frying", "Frying");

        registrate.addLang("effect", EffectRegistry.OILED_UP.getId(), "Oiled Up");
        registrate.addLang("effect", EffectRegistry.UNANCHORED.getId(), "Unanchored");

        registrate.addLang("entity", EntityRegistry.HERRING.getId(), "Herring");

        registrate.addLang("item", WRAPPED_TOOLTIP, "part1", "Wrapped ");
        registrate.addLang("item", WRAPPED_TOOLTIP, "part2", "items are consumed faster ");
        registrate.addLang("item", WRAPPED_TOOLTIP, "part3", "than normal items.");

        registrate.addLang("item", CHEESE_TOOLTIP, "part1", "Shear to collect ");
        registrate.addLang("item", CHEESE_TOOLTIP, "part2", "wedges, ");
        registrate.addLang("item", CHEESE_TOOLTIP, "part3", "place down to age.");
        registrate.addDataGenerator(ProviderType.LANG, provider -> {
            BiConsumer<String, String> langConsumer = provider::add;
            providePonderLang(langConsumer);
            SoundsRegistry.provideLang(langConsumer);
            AdvancementRegistry.provideLang(langConsumer);
        });
    }

    private static void providePonderLang(BiConsumer<String, String> consumer) {
        // Register this since FMLClientSetupEvent does not run during datagen
        PonderIndex.addPlugin(new CBPonderPlugin());

        PonderIndex.getLangAccess().provideLang(CreateBitterballen.MOD_ID, consumer);
    }
}

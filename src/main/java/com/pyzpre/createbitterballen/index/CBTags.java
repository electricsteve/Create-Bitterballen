package com.pyzpre.createbitterballen.index;

import static com.pyzpre.createbitterballen.index.CBTags.NameSpace.BWG;
import static com.pyzpre.createbitterballen.index.CBTags.NameSpace.COMMON;
import static com.pyzpre.createbitterballen.index.CBTags.NameSpace.MOD;

import com.pyzpre.createbitterballen.CreateBitterballen;

import net.createmod.catnip.lang.Lang;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

import org.jetbrains.annotations.Nullable;

public class CBTags {
    @SuppressWarnings("SpellCheckingInspection")
    public enum NameSpace {
        MOD(CreateBitterballen.MOD_ID),
        COMMON("c"),
        BWG("biomeswevegone");

        public final String id;

        NameSpace(String id) {
            this.id = id;
        }

        public ResourceLocation id(String path) {
            return ResourceLocation.fromNamespaceAndPath(this.id, path);
        }

        public ResourceLocation id(Enum<?> entry, @Nullable String pathOverride) {
            return this.id(pathOverride != null ? pathOverride : Lang.asId(entry.name()));
        }
    }

    public enum Blocks {
        CHEESE;
        public final TagKey<Block> tag;

        Blocks() {
            this(MOD);
        }

        Blocks(CBTags.NameSpace namespace) {
            this(namespace, null);
        }

        Blocks(CBTags.NameSpace namespace, @Nullable String pathOverride) {
            this.tag = TagKey.create(Registries.BLOCK, namespace.id(this, pathOverride));
        }
    }

    public enum Items {
        CHEESE_WHEEL,
        KETCHUP_INGREDIENT,
        RAW_MEAT_DELIGHT,
        SNACKS,
        SNACKS_DEEPFRIED,
        TULIP,
        WRAPPED_SNACKS,

        FOODS_SAFE_RAW_FISH(COMMON, "foods/safe_raw_fish"),
        CHEESE(COMMON),
        ICE(COMMON),
        PAPER(COMMON),
        RAW_FISHES(COMMON),
        RAW_MEAT(COMMON),

        BWG_FLOWERS_TULIPS(BWG, "flowers/tulips");

        public final TagKey<Item> tag;

        Items() {
            this(MOD);
        }

        Items(CBTags.NameSpace namespace) {
            this(namespace, null);
        }

        Items(CBTags.NameSpace namespace, @Nullable String pathOverride) {
            this.tag = TagKey.create(Registries.ITEM, namespace.id(this, pathOverride));
        }
    }

    public enum Biomes {
        HERRING_OCEAN;

        public final TagKey<Biome> tag;

        Biomes() {
            this(MOD);
        }

        Biomes(CBTags.NameSpace namespace) {
            this(namespace, null);
        }

        Biomes(CBTags.NameSpace namespace, @Nullable String pathOverride) {
            this.tag = TagKey.create(Registries.BIOME, namespace.id(this, pathOverride));
        }
    }
}

package com.pyzpre.createbitterballen.index;

import static com.pyzpre.createbitterballen.index.CBTags.NameSpace.*;

import com.pyzpre.createbitterballen.CreateBitterballen;

import net.createmod.catnip.lang.Lang;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import org.jetbrains.annotations.Nullable;

public class CBTags {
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

        @SuppressWarnings("deprecation")
        public boolean matches(Block block) {
            return block.builtInRegistryHolder().is(tag);
        }

        public boolean matches(ItemStack stack) {
            return stack != null && stack.getItem() instanceof BlockItem blockItem && matches(blockItem.getBlock());
        }

        public boolean matches(BlockState state) {
            return state.is(tag);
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

        @SuppressWarnings("deprecation")
        public boolean matches(Item item) {
            return item.builtInRegistryHolder().is(tag);
        }

        public boolean matches(ItemStack stack) {
            return stack.is(tag);
        }
    }
}

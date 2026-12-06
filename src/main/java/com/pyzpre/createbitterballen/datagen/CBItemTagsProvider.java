package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.BlockRegistry;
import com.pyzpre.createbitterballen.index.FluidRegistry;
import com.pyzpre.createbitterballen.index.ItemRegistry;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CBItemTagsProvider extends ItemTagsProvider {
    public static final TagKey<Item> C_FOODS_SAFE_RAW_FISH = cTag("foods/safe_raw_fish");
    public static final TagKey<Item> C_CHEESE = cTag("cheese");
    public static final TagKey<Item> C_ICE = cTag("ice");
    public static final TagKey<Item> C_PAPER = cTag("paper");
    public static final TagKey<Item> C_RAW_FISHES = cTag("raw_fishes");
    public static final TagKey<Item> C_RAW_MEAT = cTag("raw_meat");

    public CBItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, CreateBitterballen.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        // c
        this.tag(Tags.Items.BUCKETS_ENTITY_WATER)
            .add(ItemRegistry.HERRING_BUCKET.value());
        this.tag(Tags.Items.FOODS_COOKED_FISH)
            .add(ItemRegistry.COOKED_HERRING.value());
        this.tag(Tags.Items.FOODS_RAW_FISH)
            .add(ItemRegistry.RAW_HERRING.value());
        this.tag(C_FOODS_SAFE_RAW_FISH)
            .add(ItemRegistry.RAW_HERRING.value());
        this.tag(Tags.Items.BUCKETS)
            .add(FluidRegistry.KETCHUP.getBucket().orElseThrow())
            .add(FluidRegistry.MAYONNAISE.getBucket().orElseThrow())
            .add(FluidRegistry.FRYING_OIL.getBucket().orElseThrow());
        this.tag(C_CHEESE)
            .add(ItemRegistry.YOUNG_CHEESE_WEDGE.value())
            .add(ItemRegistry.AGED_CHEESE_WEDGE.value());
        this.tag(Tags.Items.DRINKS)
            .add(ItemRegistry.KETCHUP_BOTTLE.value())
            .add(ItemRegistry.MAYONNAISE_BOTTLE.value())
            .add(ItemRegistry.FRYING_OIL_BOTTLE.value());
        this.tag(C_ICE)
            .add(Items.ICE)
            .add(Items.PACKED_ICE)
            .add(Items.BLUE_ICE);
        this.tag(C_PAPER)
            .add(ItemRegistry.DIRTY_PAPER.value());
        this.tag(C_RAW_FISHES)
            .addTag(Tags.Items.FOODS_RAW_FISH);
        this.tag(C_RAW_MEAT)
            .addTag(Tags.Items.FOODS_RAW_MEAT);
        this.tag(Tags.Items.SEEDS)
            .add(BlockRegistry.SUNFLOWERSTEM.asItem());
    }

    private static TagKey<Item> cTag(String name) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
    }
}

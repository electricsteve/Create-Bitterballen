package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBTags;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;

import net.mehvahdjukaar.supplementaries.reg.ModTags;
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

import vectorwing.farmersdelight.FarmersDelight;

public class CBItemTagsProvider extends ItemTagsProvider {

    public CBItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, CreateBitterballen.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        // c
        this.tag(Tags.Items.BUCKETS_ENTITY_WATER)
            .add(CBItems.HERRING_BUCKET.value());
        this.tag(Tags.Items.FOODS_COOKED_FISH)
            .add(CBItems.COOKED_HERRING.value());
        this.tag(Tags.Items.FOODS_RAW_FISH)
            .add(CBItems.RAW_HERRING.value());
        this.tag(CBTags.Items.FOODS_SAFE_RAW_FISH.tag)
            .add(CBItems.RAW_HERRING.value());
        this.tag(Tags.Items.BUCKETS)
            .add(CBFluids.KETCHUP.getBucket().orElseThrow())
            .add(CBFluids.MAYONNAISE.getBucket().orElseThrow())
            .add(CBFluids.FRYING_OIL.getBucket().orElseThrow());
        this.tag(CBTags.Items.CHEESE.tag)
            .add(CBItems.YOUNG_CHEESE_WEDGE.value())
            .add(CBItems.AGED_CHEESE_WEDGE.value());
        this.tag(Tags.Items.DRINKS)
            .add(CBItems.KETCHUP_BOTTLE.value())
            .add(CBItems.MAYONNAISE_BOTTLE.value())
            .add(CBItems.FRYING_OIL_BOTTLE.value());
        this.tag(CBTags.Items.ICE.tag)
            .add(Items.ICE)
            .add(Items.PACKED_ICE)
            .add(Items.BLUE_ICE);
        this.tag(CBTags.Items.PAPER.tag)
            .add(CBItems.DIRTY_PAPER.value());
        this.tag(CBTags.Items.RAW_FISHES.tag)
            .addTag(Tags.Items.FOODS_RAW_FISH);
        this.tag(CBTags.Items.RAW_MEAT.tag)
            .addTag(Tags.Items.FOODS_RAW_MEAT);
        this.tag(Tags.Items.SEEDS)
            .add(CBBlocks.SUNFLOWERSTEM.asItem());
        // mod
        this.copy(CBTags.Blocks.CHEESE.tag, CBTags.Items.CHEESE_WHEEL.tag);
        this.tag(CBTags.Items.KETCHUP_INGREDIENT.tag)
            .add(Items.BEETROOT)
            .addOptional(fd("tomato"));
        this.tag(CBTags.Items.RAW_MEAT_DELIGHT.tag)
            .addTag(Tags.Items.FOODS_RAW_MEAT)
            .addOptional(fd("minced_beef"))
            .addOptional(fd("chicken_cuts"))
            .addOptional(fd("bacon"))
            .addOptional(fd("mutton_chops"))
            .addOptional(fd("ham"));
        this.tag(CBTags.Items.SNACKS.tag)
            .add(CBItems.BITTERBALLEN.value())
            .add(CBItems.FRIKANDEL.value())
            .add(CBItems.KROKET.value())
            .add(CBItems.FRIES.value())
            .add(CBItems.OLIEBOLLEN.value())
            .add(CBItems.ENDERBALL.value())
            .add(CBItems.CHURROS.value())
            .add(CBItems.CHEESE_SOUFFLE.value())
            .add(CBItems.EGGBALL.value());
        // TODO: move this to deepfried (just add an optional tag here)
        this.tag(CBTags.Items.SNACKS_DEEPFRIED.tag)
            .addOptional(df("corn_dog"))
            .addOptional(df("chicken_nuggets"))
            .addOptional(df("yuca_fries"))
            .addOptional(df("springroll"))
            .addOptional(df("tempura"))
            .addOptional(df("calamari"))
            .addOptional(df("apfelkuchle"))
            .addOptional(df("berliner"))
            .addOptional(df("deepfried_chocolate_bar"))
            .addOptional(df("fried_chicken"))
            .addOptional(df("panzerotto"))
            .addOptional(df("onion_rings"))
            .addOptional(df("blooming_onion"));
        this.tag(CBTags.Items.TULIP.tag)
            .add(Items.RED_TULIP)
            .add(Items.WHITE_TULIP)
            .add(Items.PINK_TULIP)
            .add(Items.ORANGE_TULIP)
            .addOptionalTag(CBTags.Items.BWG_FLOWERS_TULIPS.tag);
        this.tag(CBTags.Items.WRAPPED_SNACKS.tag)
            .add(CBItems.WRAPPED_FRIES.value())
            .add(CBItems.WRAPPED_CHURROS.value())
            .add(CBItems.WRAPPED_COATED_CHURROS.value())
            .add(CBItems.WRAPPED_STROOPWAFEL.value())
            .add(CBItems.WRAPPED_COATED_STROOPWAFEL.value());
        // mc
        this.tag(ItemTags.CHICKEN_FOOD)
            .add(CBBlocks.SUNFLOWERSTEM.asItem());
        this.tag(ItemTags.FISHES)
            .add(CBItems.RAW_HERRING.value())
            .add(CBItems.COOKED_HERRING.value());
        // supplementaries
        this.tag(ModTags.COOKIES)
            .add(CBItems.STROOPWAFEL.value())
            .add(CBItems.CHOCOLATE_GLAZED_STROOPWAFEL.value())
            .add(CBItems.SPECULAAS.value());
    }

    private static TagKey<Item> cTag(String name) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
    }

    private static ResourceLocation fd(String name) {
        return ResourceLocation.fromNamespaceAndPath(FarmersDelight.MODID, name);
    }

    private static ResourceLocation df(String name) {
        return ResourceLocation.fromNamespaceAndPath("create_deepfried", name);
    }
}

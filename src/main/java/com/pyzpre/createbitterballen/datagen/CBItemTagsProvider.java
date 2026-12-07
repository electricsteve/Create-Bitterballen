package com.pyzpre.createbitterballen.datagen;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.index.BlockRegistry;
import com.pyzpre.createbitterballen.index.CBTags;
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

import vectorwing.farmersdelight.FarmersDelight;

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
            .add(ItemRegistry.BITTERBALLEN.value())
            .add(ItemRegistry.FRIKANDEL.value())
            .add(ItemRegistry.KROKET.value())
            .add(ItemRegistry.FRIES.value())
            .add(ItemRegistry.OLIEBOLLEN.value())
            .add(ItemRegistry.ENDERBALL.value())
            .add(ItemRegistry.CHURROS.value())
            .add(ItemRegistry.CHEESE_SOUFFLE.value())
            .add(ItemRegistry.EGGBALL.value());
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
            .add(ItemRegistry.WRAPPED_FRIES.value())
            .add(ItemRegistry.WRAPPED_CHURROS.value())
            .add(ItemRegistry.WRAPPED_COATED_CHURROS.value())
            .add(ItemRegistry.WRAPPED_STROOPWAFEL.value())
            .add(ItemRegistry.WRAPPED_COATED_STROOPWAFEL.value());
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

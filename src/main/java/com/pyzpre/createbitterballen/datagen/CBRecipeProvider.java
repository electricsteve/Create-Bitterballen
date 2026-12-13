package com.pyzpre.createbitterballen.datagen;

import com.google.common.base.Supplier;
import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createbitterballen.datagen.recipes.CBCompactingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBDeepfryingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBDeployingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBEmptyingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBFillingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBMillingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBMixingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBPressingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.CBWashingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.compat.CBCuttingRecipeGen;
import com.pyzpre.createbitterballen.datagen.recipes.compat.CBExtrudingRecipeGen;
import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBItems;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.api.data.recipe.ProcessingRecipeGen;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.tterrag.registrate.util.entry.ItemProviderEntry;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.common.conditions.NotCondition;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.UnaryOperator;

public class CBRecipeProvider extends BaseRecipeProvider {

    // Start of recipes

    @SuppressWarnings("unused")
    GeneratedRecipe
        EMPTY,

    BASKET = create(CBItems.BASKET)
        .unlockedByTag(() -> CommonMetal.IRON.plates)
        .category(RecipeCategory.MISC)
        .viaShaped(b -> b
            .pattern("A A")
            .pattern("III")
            .define('A', AllItems.ANDESITE_ALLOY)
            .define('I', CommonMetal.IRON.plates)),

    FRIKANDEL = create(CBItems.FRIKANDEL_SANDWICH)
        .unlockedBy(() -> CBItems.FRIKANDEL)
        .viaShaped(b -> b
            .pattern("F")
            .pattern("B")
            .define('F', CBItems.FRIKANDEL)
            .define('B', Items.BREAD)),

    KROKET = create(CBItems.KROKET_SANDWICH)
        .unlockedBy(() -> CBItems.KROKET)
        .viaShaped(b -> b
            .pattern("F")
            .pattern("B")
            .define('F', CBItems.KROKET)
            .define('B', Items.BREAD)),

    FRYER = create(CBBlocks.MECHANICAL_FRYER)
        .unlockedBy(() -> CBItems.BASKET)
        .category(RecipeCategory.MISC)
        .viaShaped(b -> b
            .pattern("B")
            .pattern("A")
            .pattern("I")
            .define('B', AllBlocks.SHAFT)
            .define('A', AllBlocks.COPPER_CASING)
            .define('I', CBItems.BASKET)),

    WRAPPED,
        WRAPPED_CHURROS = wrapped(CBItems.WRAPPED_CHURROS, CBItems.CHURROS),
        WRAPPED_COATED_CHURROS = wrapped(CBItems.WRAPPED_COATED_CHURROS, CBItems.COATED_CHURROS),
        WRAPPED_COATED_STROOPWAFEL = wrapped(CBItems.WRAPPED_COATED_STROOPWAFEL, CBItems.CHOCOLATE_GLAZED_STROOPWAFEL),
        WRAPPED_FRIES = wrapped(CBItems.WRAPPED_FRIES, CBItems.FRIES),
        WRAPPED_STROOPWAFEL = wrapped(CBItems.WRAPPED_STROOPWAFEL, CBItems.STROOPWAFEL),

    COOKING,
        HERRING = create(CBItems.COOKED_HERRING)
            .viaCooking(() -> CBItems.RAW_HERRING)
            .inSmoker(),
        SUNFLOWER_SEEDS = create(CBItems.ROASTED_SUNFLOWER_SEEDS)
            .viaCooking(() -> CBBlocks.SUNFLOWERSTEM)
            .inSmoker(),
        SPECULAAS = create(CBItems.SPECULAAS)
            .viaCooking(() -> CBItems.SWEET_DOUGH)
            .inSmoker(),
        STROOPWAFEL = create(CBItems.STROOPWAFEL)
            .viaCooking(() -> CBItems.UNBAKED_STROOPWAFEL)
            .inSmoker();

    // End of recipes
    // Start of utilities

    private GeneratedRecipe wrapped(ItemProviderEntry<? extends ItemLike, ? extends ItemLike> wrapped, ItemLike unwrapped) {
        return create(wrapped)
            .unlockedBy(() -> unwrapped)
            .viaShaped(b -> b
                .pattern("F")
                .pattern("B")
                .define('F', unwrapped)
                .define('B', Items.PAPER));
    }

    // End of utilities
    // Start of builders

    public CBRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);
    }

    @Override
    public @NotNull String getName() {
        return "Create: Bitterballen's Normal Recipes";
    }

    static final List<RecipeProvider> GENERATORS = new ArrayList<>();

    public static void registerAllProcessing(DataGenerator gen, PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        GENERATORS.add(new CBCompactingRecipeGen(output, registries));
        GENERATORS.add(new CBDeployingRecipeGen(output, registries));
        GENERATORS.add(new CBEmptyingRecipeGen(output, registries));
        GENERATORS.add(new CBFillingRecipeGen(output, registries));
        GENERATORS.add(new CBMillingRecipeGen(output, registries));
        GENERATORS.add(new CBPressingRecipeGen(output, registries));
        GENERATORS.add(new CBWashingRecipeGen(output, registries));
        GENERATORS.add(new CBMixingRecipeGen(output, registries));
        GENERATORS.add(new CBDeepfryingRecipeGen(output, registries));
        GENERATORS.add(new CBExtrudingRecipeGen(output, registries));
        GENERATORS.add(new CBCuttingRecipeGen(output, registries));

        gen.addProvider(true, new DataProvider() {

            @Override
            public @NotNull String getName() {
                return "Create: Bitterballen's Processing Recipes";
            }

            @Override
            public @NotNull CompletableFuture<?> run(@NotNull CachedOutput dc) {
                return CompletableFuture.allOf(GENERATORS.stream()
                    .map(gen -> gen.run(dc))
                    .toArray(CompletableFuture[]::new));
            }
        });
    }

    GeneratedRecipeBuilder create(Supplier<ItemLike> result) {
        return new GeneratedRecipeBuilder(result);
    }

    GeneratedRecipeBuilder create(ItemProviderEntry<? extends ItemLike, ? extends ItemLike> result) {
        return create(result::get);
    }

    class GeneratedRecipeBuilder {
        private String suffix = "";
        private final Supplier<? extends ItemLike> result;
        private final List<ICondition> recipeConditions = new ArrayList<>();
        private Supplier<ItemPredicate> unlockedBy;
        private int amount = 1;
        private RecipeCategory category = RecipeCategory.FOOD;

        public GeneratedRecipeBuilder(Supplier<? extends ItemLike> result) {
            this.result = result;
        }

        GeneratedRecipeBuilder returns(int amount) {
            this.amount = amount;
            return this;
        }

        GeneratedRecipeBuilder unlockedBy(Supplier<? extends ItemLike> item) {
            this.unlockedBy = () -> ItemPredicate.Builder.item()
                .of(item.get())
                .build();
            return this;
        }

        GeneratedRecipeBuilder unlockedByTag(Supplier<TagKey<Item>> tag) {
            this.unlockedBy = () -> ItemPredicate.Builder.item()
                .of(tag.get())
                .build();
            return this;
        }

        GeneratedRecipeBuilder category(RecipeCategory category) {
            this.category = category;
            return this;
        }

        GeneratedRecipeBuilder whenModLoaded(String modid) {
            return withCondition(new ModLoadedCondition(modid));
        }

        GeneratedRecipeBuilder whenModMissing(String modid) {
            return withCondition(new NotCondition(new ModLoadedCondition(modid)));
        }

        GeneratedRecipeBuilder withCondition(ICondition condition) {
            recipeConditions.add(condition);
            return this;
        }

        GeneratedRecipeBuilder withSuffix(String suffix) {
            this.suffix = suffix;
            return this;
        }

        // FIXME 5.1 refactor - recipe categories as markers instead of sections?
        BaseRecipeProvider.GeneratedRecipe viaShaped(UnaryOperator<ShapedRecipeBuilder> builder) {
            return register(consumer -> {
                ShapedRecipeBuilder b =
                    builder.apply(ShapedRecipeBuilder.shaped(category, result.get(), amount));
                if (unlockedBy != null)
                    b.unlockedBy("has_item", inventoryTrigger(unlockedBy.get()));
                b.save(consumer, createCraftingLocation());
            });
        }

        BaseRecipeProvider.GeneratedRecipe viaShapeless(UnaryOperator<ShapelessRecipeBuilder> builder) {
            return register(recipeOutput -> {
                ShapelessRecipeBuilder b =
                    builder.apply(ShapelessRecipeBuilder.shapeless(category, result.get(), amount));
                if (unlockedBy != null)
                    b.unlockedBy("has_item", inventoryTrigger(unlockedBy.get()));

                RecipeOutput conditionalOutput = recipeOutput.withConditions(recipeConditions.toArray(new ICondition[0]));

                b.save(conditionalOutput, createCraftingLocation());
            });
        }

        private ResourceLocation createSimpleLocation(String recipeType) {
            return CreateBitterballen.asResource(recipeType + "/" + getRegistryName().getPath() + suffix);
        }

        private ResourceLocation createCraftingLocation() {
            return CreateBitterballen.asResource("crafting/" + getRegistryName().getPath() + suffix);
        }

        private ResourceLocation getRegistryName() {
            return RegisteredObjectsHelper.getKeyOrThrow(result.get().asItem());
        }

        GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder viaCooking(Supplier<? extends ItemLike> item) {
            return unlockedBy(item).viaCookingIngredient(() -> Ingredient.of(item.get()));
        }

        GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder viaCookingTag(Supplier<TagKey<Item>> tag) {
            return unlockedByTag(tag).viaCookingIngredient(() -> Ingredient.of(tag.get()));
        }

        GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder viaCookingIngredient(Supplier<Ingredient> ingredient) {
            return new GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder(ingredient);
        }

        class GeneratedCookingRecipeBuilder {

            private final Supplier<Ingredient> ingredient;
            private float exp;
            private int cookingTime;

            GeneratedCookingRecipeBuilder(Supplier<Ingredient> ingredient) {
                this.ingredient = ingredient;
                cookingTime = 200;
                exp = 0.2f;
            }

            GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder forDuration(int duration) {
                cookingTime = duration;
                return this;
            }

            GeneratedRecipeBuilder.GeneratedCookingRecipeBuilder rewardXP(float xp) {
                exp = xp;
                return this;
            }

            BaseRecipeProvider.GeneratedRecipe inFurnace() {
                return inFurnace(b -> b);
            }

            BaseRecipeProvider.GeneratedRecipe inFurnace(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                return create(RecipeSerializer.SMELTING_RECIPE, builder, SmeltingRecipe::new, 1, 1);
            }

            BaseRecipeProvider.GeneratedRecipe inSmoker() {
                return inSmoker(b -> b);
            }

            BaseRecipeProvider.GeneratedRecipe inSmoker(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                create(RecipeSerializer.SMELTING_RECIPE, builder, SmeltingRecipe::new, 1, 1);
                create(RecipeSerializer.CAMPFIRE_COOKING_RECIPE, builder, CampfireCookingRecipe::new, 3, 0);
                return create(RecipeSerializer.SMOKING_RECIPE, builder, SmokingRecipe::new, .5f, 1);
            }

            BaseRecipeProvider.GeneratedRecipe inBlastFurnace() {
                return inBlastFurnace(b -> b);
            }

            BaseRecipeProvider.GeneratedRecipe inBlastFurnace(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                create(RecipeSerializer.SMELTING_RECIPE, builder, SmeltingRecipe::new, 1, 1);
                return create(RecipeSerializer.BLASTING_RECIPE, builder, BlastingRecipe::new, .5f, 1);
            }

            private <T extends AbstractCookingRecipe> BaseRecipeProvider.GeneratedRecipe create(RecipeSerializer<T> serializer,
                                                                                                UnaryOperator<SimpleCookingRecipeBuilder> builder, AbstractCookingRecipe.Factory<T> factory, float cookingTimeModifier, int expModifier) {
                return register(recipeOutput -> {
                    SimpleCookingRecipeBuilder b = builder.apply(SimpleCookingRecipeBuilder.generic(ingredient.get(),
                        category, result.get(), exp * expModifier,
                        (int) (cookingTime * cookingTimeModifier), serializer, factory));
                    if (unlockedBy != null)
                        b.unlockedBy("has_item", inventoryTrigger(unlockedBy.get()));

                    RecipeOutput conditionalOutput = recipeOutput.withConditions(recipeConditions.toArray(new ICondition[0]));

                    b.save(conditionalOutput, createSimpleLocation(RegisteredObjectsHelper.getKeyOrThrow(serializer).getPath()));
                });
            }
        }
    }
}

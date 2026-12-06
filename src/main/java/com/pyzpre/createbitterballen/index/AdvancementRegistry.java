package com.pyzpre.createbitterballen.index;

import com.google.common.collect.Sets;
import com.pyzpre.createbitterballen.CreateBitterballen;
import com.simibubi.create.foundation.advancement.SimpleCreateTrigger;
import com.tterrag.registrate.util.entry.ItemProviderEntry;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.advancements.critereon.ConsumeItemTrigger;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.ItemUsedOnLocationTrigger;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.TradeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;

import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class AdvancementRegistry implements DataProvider {
    // TODO: tags class
    private static final TagKey<Item> SNACKS = TagKey.create(Registries.ITEM, CreateBitterballen.asResource("snacks"));
    private static final TagKey<Item> SNACKS_DEEPFRIED = TagKey.create(Registries.ITEM, CreateBitterballen.asResource("snacks_deepfried"));
    private static final TagKey<Item> TULIP = TagKey.create(Registries.ITEM, CreateBitterballen.asResource("tulip"));
    private static final TagKey<Item> WRAPPED_SNACKS = TagKey.create(Registries.ITEM, CreateBitterballen.asResource("wrapped_snacks"));
    private static final TagKey<Block> CHEESE_TAG = TagKey.create(Registries.BLOCK, CreateBitterballen.asResource("cheese"));

    public static final List<CBAdvancement> ENTRIES = new ArrayList<>();

    @SuppressWarnings("unused")
    public static final CBAdvancement START = null,
        ROOT = create("root", b -> b.icon(ItemRegistry.BITTERBALLEN)
            .title("Welcome to Bitterballen!")
            .description("Bitterballin'")
            .awardedForFree()
            .special(CBAdvancement.TaskType.SILENT)),
        LAWN_DEFENDER = create("lawn_defender", b -> b.icon(Items.SUNFLOWER)
            .title("Lawn Defender")
            .description("See Me Power an Entire Infantry!")
            .after(ROOT)
            .or()
            .whenDefault()
            .whenIconCollected()),
        FISH = create("fish", b -> b.icon(ItemRegistry.RAW_HERRING)
            .title("You Sir, are a Fish")
            .description("Catch a Herring")
            .after(ROOT)
            .whenIconCollected()),
        SWEET_DOUGH = create("sweet_dough", b -> b.icon(ItemRegistry.SWEET_DOUGH)
            .title("Beeyond Sweet")
            .description("Spout some Honey into dough")
            .after(ROOT)
            .whenIconCollected()),
        LOCAL_SNACKBAR = create("local_snackbar", b -> b.icon(FluidRegistry.FRYING_OIL.getBucket().orElseThrow())
            .title("The Perfect Rat Trap")
            .description("Deepfry a Snack")
            .after(LAWN_DEFENDER)
            .or()
            .whenItemCollected(SNACKS)
            .whenItemCollected(SNACKS_DEEPFRIED)),
        SINTERKLAAS_KAPOENTJE = create("sinterklaas_kapoentje", b -> b.icon(ItemRegistry.SPECULAAS)
            .title("Sinterklaas Kapoentje")
            .description("Bake Your First Speculaas Cookie")
            .after(SWEET_DOUGH)
            .whenIconCollected()),
        STAMPPOT = create("stamppot", b -> b.icon(ItemRegistry.STAMPPOT_BOWL)
            .title("But This isn't Stamppot?")
            .description("Prepare Stamppot by Pressing Carrots and Potatoes in a Basin")
            .after(FISH)
            .whenIconCollected()),
        DOUGHLIGHTFUL = create("doughlightful", b -> b.icon(ItemRegistry.OLIEBOLLEN)
            .title("Doughlightful Treat")
            .description("Enjoy your First Oliebollen")
            .after(SINTERKLAAS_KAPOENTJE)
            .whenIconCollected()),
        FRIES = create("fries", b -> b.icon(ItemRegistry.FRIES)
            .title("Not So 'French' After All")
            .description("Deepfry Fries")
            .after(LOCAL_SNACKBAR)
            .whenIconCollected()),
        FRY_ABOUT_IT = create("fry_about_it", b -> b.icon(Items.ICE)
            .title("Fry About It")
            .description("Deepfried Ice?")
            .special(CBAdvancement.TaskType.SECRET_CHALLENGE)
            .after(STAMPPOT)),
        SPANISH_INQUISITION = create("spanish_inquisition", b -> b.icon(ItemRegistry.CHURROS)
            .title("Nobody Expects the Spanish Inquisition")
            .description("Deepfry Churros")
            .after(FRIES)
            .whenIconCollected()),
        STEP3 = create("step_3", b -> b.icon(Items.ELYTRA)
            .title("Step 3: Fly")
            .description("Cover Yourself in Oil")
            .special(CBAdvancement.TaskType.SECRET_CHALLENGE)
            .after(FRY_ABOUT_IT)),
        TASTE_OF_TRADITION = create("tasteof_tradition", b -> b.icon(ItemRegistry.STROOPWAFEL)
            .title("Taste of Tradition")
            .description("Bake your First Stroopwafel")
            .after(DOUGHLIGHTFUL)
            .whenIconCollected()),
        COMFORT_FOOD = create("comfort_food", b -> b.icon(ItemRegistry.MAYONNAISE_BOTTLE)
            .title("It's Comfort Food, Alright?")
            .description("Drink Mayonnaise")
            .special(CBAdvancement.TaskType.SECRET_CHALLENGE)
            .after(SPANISH_INQUISITION)
            .whenIconConsumed()),
        ENDERBALL = create("enderball", b -> b.icon(ItemRegistry.ENDERBALL)
            .title("No Pondering this Orb")
            .description("Consume an Enderball to Unanchor Yourself")
            .special(CBAdvancement.TaskType.SECRET_CHALLENGE)
            .after(SPANISH_INQUISITION)
            .whenIconConsumed()),
        LITERALLY_1636 = create("literally_1636", b -> b.icon(Items.RED_TULIP)
            .title("Literally 1636")
            .description("Trade an Emerald for a Tulip with a Wandering Trader")
            .special(CBAdvancement.TaskType.SECRET_CHALLENGE)
            .after(SPANISH_INQUISITION)
            .whenItemTraded(TULIP)),
        WRAPPED_UP = create("wrapped_up", b -> b.icon(Items.PAPER)
            .title("Wrapped Up")
            .description("Some Snacks can be Wrapped in Paper to be Consumed Quicker")
            .after(SPANISH_INQUISITION)
            .whenItemCollected(WRAPPED_SNACKS)),
        DUTCH_MENTALITY = create("dutch_mentality", b -> b.icon(ItemRegistry.CRUSHED_NETHER_WART)
            .title("Dutch Mentality")
            .description("Crush Nether Wart to Obtain Spices")
            .after(WRAPPED_UP)
            .whenIconCollected()),
        CHEESE = create("cheese", b -> b.icon(ItemRegistry.YOUNG_CHEESE_WEDGE)
            .title("Feeling Gouda")
            .description("Place Down Cheese to Age it")
            .after(DUTCH_MENTALITY)
            .whenBlockPlaced(CHEESE_TAG)),
        NETHER_NIBBLES = create("nether_nibbles", b -> b.icon(ItemRegistry.KRUIDNOTEN)
            .title("Nether Nibbles!")
            .description("Bake Your First Kruidnoten")
            .after(DUTCH_MENTALITY)
            .whenIconCollected());

    private static CBAdvancement create(String id, UnaryOperator<CBAdvancement.Builder> b) {
        return new CBAdvancement(id, b);
    }

    // Datagen

    private final PackOutput output;
    private final CompletableFuture<HolderLookup.Provider> registries;

    public AdvancementRegistry(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        this.output = output;
        this.registries = registries;
    }

    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput cache) {
        return this.registries.thenCompose(provider -> {
            PackOutput.PathProvider pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "advancement");
            List<CompletableFuture<?>> futures = new ArrayList<>();

            Set<ResourceLocation> set = Sets.newHashSet();
            Consumer<AdvancementHolder> consumer = (advancement) -> {
                ResourceLocation id = advancement.id();
                if (!set.add(id))
                    throw new IllegalStateException("Duplicate advancement " + id);
                Path path = pathProvider.json(id);
                LOGGER.info("Saving advancement {}", id);
                futures.add(DataProvider.saveStable(cache, provider, Advancement.CODEC, advancement.value(), path));
            };

            for (CBAdvancement advancement : ENTRIES)
                advancement.save(consumer, provider);

            return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
        });
    }

    @Override
    public @NotNull String getName() {
        return "Create: Bitterballen's Advancements";
    }

    public static void provideLang(BiConsumer<String, String> consumer) {
        for (CBAdvancement advancement : ENTRIES) advancement.provideLang(consumer);
    }

    public static void register() {
    }

    public static class CBAdvancement {

        static final ResourceLocation BACKGROUND = CreateBitterballen.asResource("textures/screens/tulipbanner.png");
        static final String LANG = "advancement." + CreateBitterballen.MOD_ID + ".";
        static final String SECRET_SUFFIX = "\n§7(Hidden Advancement)";

        private final Advancement.Builder mcBuilder = new Advancement.Builder();
        private SimpleCreateTrigger builtinTrigger;
        private CBAdvancement parent;
        private final Builder createBuilder = new Builder();

        AdvancementHolder datagenResult;

        private final String id;
        private String title;
        private String description;

        public CBAdvancement(String id, UnaryOperator<Builder> b) {
            this.id = id;

            b.apply(createBuilder);

            if (!createBuilder.externalTrigger) {
                builtinTrigger = AdvancementTriggers.addSimple(id + "_builtin");
                mcBuilder.addCriterion("0", builtinTrigger.createCriterion(builtinTrigger.instance()));
            }

            if (createBuilder.type == TaskType.SECRET)
                description += SECRET_SUFFIX;

            AdvancementRegistry.ENTRIES.add(this);
        }

        private String titleKey() {
            return LANG + id;
        }

        private String descriptionKey() {
            return titleKey() + ".desc";
        }

        public boolean isAlreadyAwardedTo(Player player) {
            if (!(player instanceof ServerPlayer sp)) return true;
            MinecraftServer server = sp.getServer();
            if (server == null) return true;
            AdvancementHolder advancement = server.getAdvancements().get(CreateBitterballen.asResource(id));
            if (advancement == null) return true;
            return sp.getAdvancements()
                .getOrStartProgress(advancement)
                .isDone();
        }

        public void awardTo(Player player) {
            if (!(player instanceof ServerPlayer sp))
                return;
            if (builtinTrigger == null)
                throw new UnsupportedOperationException(
                    "Advancement " + id + " uses external Triggers, it cannot be awarded directly");
            builtinTrigger.trigger(sp);
        }

        void save(Consumer<AdvancementHolder> t, HolderLookup.Provider registries) {
            if (parent != null)
                mcBuilder.parent(parent.datagenResult);

            mcBuilder.display(createBuilder.icon, Component.translatable(titleKey()), Component.translatable(descriptionKey()),
                id.equals("root") ? BACKGROUND : null, createBuilder.type.advancementType, createBuilder.type.toast,
                createBuilder.type.announce, createBuilder.type.hide);

            datagenResult = mcBuilder.save(t, CreateBitterballen.asResource(id)
                .toString());
        }

        void provideLang(BiConsumer<String, String> consumer) {
            consumer.accept(titleKey(), title);
            consumer.accept(descriptionKey(), description);
        }

        enum TaskType {

            SILENT(AdvancementType.TASK, false, false, false),
            NORMAL(AdvancementType.TASK, true, true, false),
            NOT_NOISY(AdvancementType.TASK, true, false, false),
            EXPERT(AdvancementType.GOAL, true, true, false),
            SECRET(AdvancementType.GOAL, true, true, true),
            SECRET_CHALLENGE(AdvancementType.CHALLENGE, true, true, true),
            ;

            private final AdvancementType advancementType;
            private final boolean toast;
            private final boolean announce;
            private final boolean hide;

            TaskType(AdvancementType advancementType, boolean toast, boolean announce, boolean hide) {
                this.advancementType = advancementType;
                this.toast = toast;
                this.announce = announce;
                this.hide = hide;
            }
        }

        @SuppressWarnings("SameParameterValue")
        public class Builder {
            private TaskType type = TaskType.NORMAL;
            private boolean externalTrigger;
            private int keyIndex;
            private ItemStack icon;

            Builder special(TaskType type) {
                this.type = type;
                return this;
            }

            Builder after(CBAdvancement other) {
                CBAdvancement.this.parent = other;
                return this;
            }

            Builder icon(ItemProviderEntry<?, ?> item) {
                return icon(item.asStack());
            }

            Builder icon(ItemLike item) {
                return icon(new ItemStack(item));
            }

            Builder icon(ItemStack stack) {
                icon = stack;
                return this;
            }

            Builder title(String title) {
                CBAdvancement.this.title = title;
                return this;
            }

            Builder description(String description) {
                CBAdvancement.this.description = description;
                return this;
            }

            Builder or() {
                mcBuilder.requirements(AdvancementRequirements.Strategy.OR);
                return this;
            }

            Builder whenBlockPlaced(Block block) {
                return externalTrigger(ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(block));
            }

            Builder whenBlockPlaced(TagKey<Block> blockTag) {
                return externalTrigger(ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(
                    LocationCheck.checkLocation(LocationPredicate.Builder.location()
                        .setBlock(BlockPredicate.Builder.block().of(blockTag)))
                ));
            }

            Builder whenIconConsumed() {
                return externalTrigger(ConsumeItemTrigger.TriggerInstance.usedItem(icon.getItem()));
            }

            Builder whenIconCollected() {
                return externalTrigger(InventoryChangeTrigger.TriggerInstance.hasItems(icon.getItem()));
            }

            Builder whenItemCollected(ItemProviderEntry<?, ?> item) {
                return whenItemCollected(item.asStack()
                    .getItem());
            }

            Builder whenItemCollected(ItemLike itemProvider) {
                return externalTrigger(InventoryChangeTrigger.TriggerInstance.hasItems(itemProvider));
            }

            Builder whenItemCollected(TagKey<Item> tag) {
                return externalTrigger(InventoryChangeTrigger.TriggerInstance
                    .hasItems(ItemPredicate.Builder.item().of(tag).build()));
            }

            Builder whenItemTraded(TagKey<Item> tag) {
                return externalTrigger(CriteriaTriggers.TRADE.createCriterion(
                    new TradeTrigger.TriggerInstance(Optional.empty(), Optional.empty(),
                        Optional.of(ItemPredicate.Builder.item().of(tag).build()))));
            }

            Builder awardedForFree() {
                return externalTrigger(InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{}));
            }

            Builder whenDefault() {
                builtinTrigger = AdvancementTriggers.addSimple(id + "_builtin");
                return externalTrigger(builtinTrigger.createCriterion(builtinTrigger.instance()));
            }

            Builder externalTrigger(Criterion<?> trigger) {
                mcBuilder.addCriterion(String.valueOf(keyIndex), trigger);
                externalTrigger = true;
                keyIndex++;
                return this;
            }

        }

    }
}

package com.pyzpre.createbitterballen;


import static com.pyzpre.createbitterballen.index.CBItems.STROOPWAFEL;

import com.pyzpre.createbitterballen.index.CBBlocks;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreateBitterballenTabs {

    private static final DeferredRegister<CreativeModeTab> TAB_REGISTER = DeferredRegister
        .create(Registries.CREATIVE_MODE_TAB, "create_bic_bit");
    @SuppressWarnings("unused")
    public static final Holder<CreativeModeTab> BASE = TAB_REGISTER.register("base", CreateBitterballenTabs::base);

    public static void register(IEventBus modBus) {
        TAB_REGISTER.register(modBus);
    }

    private static CreativeModeTab base(ResourceLocation id) {
        return CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.create_bic_bit"))
            .icon(STROOPWAFEL::asStack)
            .displayItems(CreateBitterballenTabs::buildBaseContents)
            .build();
    }

    private static void buildBaseContents(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        output.accept(CBItems.RAW_BITTERBALLEN);
        output.accept(CBItems.BITTERBALLEN);
        output.accept(CBItems.RAW_FRIKANDEL);
        output.accept(CBItems.FRIKANDEL);
        output.accept(CBItems.RAW_KROKET);
        output.accept(CBItems.KROKET);
        output.accept(CBItems.RAW_CHEESE_SOUFFLE);
        output.accept(CBItems.CHEESE_SOUFFLE);
        output.accept(CBItems.RAW_EGGBALL);
        output.accept(CBItems.EGGBALL);
        output.accept(CBItems.KROKET_SANDWICH);
        output.accept(CBItems.FRIKANDEL_SANDWICH);
        output.accept(CBItems.KETCHUP_TOPPED_KROKET_SANDWICH);
        output.accept(CBItems.KETCHUP_TOPPED_FRIKANDEL_SANDWICH);
        output.accept(CBItems.MAYONNAISE_TOPPED_KROKET_SANDWICH);
        output.accept(CBItems.MAYONNAISE_TOPPED_FRIKANDEL_SANDWICH);
        output.accept(CBItems.MAYONNAISE_KETCHUP_TOPPED_KROKET_SANDWICH);
        output.accept(CBItems.MAYONNAISE_KETCHUP_TOPPED_FRIKANDEL_SANDWICH);
        output.accept(CBItems.RAW_FRIES);
        output.accept(CBItems.FRIES);
        output.accept(CBItems.RAW_CHURROS);
        output.accept(CBItems.CHURROS);
        output.accept(CBItems.COATED_CHURROS);
        output.accept(CBItems.WRAPPED_FRIES);
        output.accept(CBItems.WRAPPED_KETCHUP_TOPPED_FRIES);
        output.accept(CBItems.WRAPPED_MAYONNAISE_TOPPED_FRIES);
        output.accept(CBItems.WRAPPED_MAYONNAISE_KETCHUP_TOPPED_FRIES);
        output.accept(CBItems.WRAPPED_CHURROS);
        output.accept(CBItems.WRAPPED_COATED_CHURROS);
        output.accept(CBItems.OLIEBOLLEN);
        output.accept(CBItems.COATED_OLIEBOLLEN);
        output.accept(CBItems.UNBAKED_STROOPWAFEL);
        output.accept(CBItems.STROOPWAFEL);
        output.accept(CBItems.CHOCOLATE_GLAZED_STROOPWAFEL);
        output.accept(CBItems.WRAPPED_STROOPWAFEL);
        output.accept(CBItems.WRAPPED_COATED_STROOPWAFEL);
        output.accept(CBItems.KRUIDNOTEN);
        output.accept(CBItems.SPECULAAS);
        output.accept(CBItems.ENDERBALL);
        output.accept(CBItems.RAW_HERRING);
        output.accept(CBItems.COOKED_HERRING);
        output.accept(CBItems.STAMPPOT_BOWL);
        output.accept(CBItems.UNRIPE_CHEESE_WEDGE);
        output.accept(CBItems.YOUNG_CHEESE_WEDGE);
        output.accept(CBItems.AGED_CHEESE_WEDGE);
        output.accept(CBBlocks.UNRIPE_CHEESE);
        output.accept(CBBlocks.WAXED_UNRIPE_CHEESE);
        output.accept(CBBlocks.YOUNG_CHEESE);
        output.accept(CBBlocks.WAXED_YOUNG_CHEESE);
        output.accept(CBBlocks.AGED_CHEESE);
        output.accept(CBBlocks.WAXED_AGED_CHEESE);
        output.accept(CBItems.FRYING_OIL_BOTTLE);
        output.accept(CBItems.KETCHUP_BOTTLE);
        output.accept(CBItems.MAYONNAISE_BOTTLE);
        output.accept(CBFluids.FRYING_OIL.getBucket().orElseThrow());
        output.accept(CBFluids.KETCHUP.getBucket().orElseThrow());
        output.accept(CBFluids.MAYONNAISE.getBucket().orElseThrow());
        output.accept(CBFluids.CURDLED_MILK.getBucket().orElseThrow());
        output.accept(CBItems.SWEET_DOUGH);
        output.accept(CBItems.CRUSHED_NETHER_WART);
        output.accept(CBItems.CRUSHED_SUNFLOWER_SEEDS);
        output.accept(CBBlocks.SUNFLOWERSTEM);
        output.accept(CBItems.ROASTED_SUNFLOWER_SEEDS);
        output.accept(CBItems.HERRING_BUCKET);
        output.accept(CBItems.HERRING_SPAWN_EGG);
        output.accept(CBBlocks.MECHANICAL_FRYER);
        output.accept(CBItems.BASKET);
        output.accept(CBItems.DIRTY_PAPER);
        output.accept(CBBlocks.CRYSTALLISED_OIL);
    }
}
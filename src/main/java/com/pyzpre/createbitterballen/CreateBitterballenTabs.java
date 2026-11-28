package com.pyzpre.createbitterballen;


import static com.pyzpre.createbitterballen.index.ItemRegistry.STROOPWAFEL;

import com.pyzpre.createbitterballen.index.BlockRegistry;
import com.pyzpre.createbitterballen.index.FluidRegistry;
import com.pyzpre.createbitterballen.index.ItemRegistry;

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
            .title(Component.translatable("item_group.create_bic_bit.tabs"))
            .icon(STROOPWAFEL::asStack)
            .displayItems(CreateBitterballenTabs::buildBaseContents)
            .build();
    }

    private static void buildBaseContents(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        output.accept(ItemRegistry.RAW_BITTERBALLEN);
        output.accept(ItemRegistry.BITTERBALLEN);
        output.accept(ItemRegistry.RAW_FRIKANDEL);
        output.accept(ItemRegistry.FRIKANDEL);
        output.accept(ItemRegistry.RAW_KROKET);
        output.accept(ItemRegistry.KROKET);
        output.accept(ItemRegistry.RAW_CHEESE_SOUFFLE);
        output.accept(ItemRegistry.CHEESE_SOUFFLE);
        output.accept(ItemRegistry.RAW_EGGBALL);
        output.accept(ItemRegistry.EGGBALL);
        output.accept(ItemRegistry.KROKET_SANDWICH);
        output.accept(ItemRegistry.FRIKANDEL_SANDWICH);
        output.accept(ItemRegistry.KETCHUP_TOPPED_KROKET_SANDWICH);
        output.accept(ItemRegistry.KETCHUP_TOPPED_FRIKANDEL_SANDWICH);
        output.accept(ItemRegistry.MAYONNAISE_TOPPED_KROKET_SANDWICH);
        output.accept(ItemRegistry.MAYONNAISE_TOPPED_FRIKANDEL_SANDWICH);
        output.accept(ItemRegistry.MAYONNAISE_KETCHUP_TOPPED_KROKET_SANDWICH);
        output.accept(ItemRegistry.MAYONNAISE_KETCHUP_TOPPED_FRIKANDEL_SANDWICH);
        output.accept(ItemRegistry.RAW_FRIES);
        output.accept(ItemRegistry.FRIES);
        output.accept(ItemRegistry.RAW_CHURROS);
        output.accept(ItemRegistry.CHURROS);
        output.accept(ItemRegistry.COATED_CHURROS);
        output.accept(ItemRegistry.WRAPPED_FRIES);
        output.accept(ItemRegistry.WRAPPED_KETCHUP_TOPPED_FRIES);
        output.accept(ItemRegistry.WRAPPED_MAYONNAISE_TOPPED_FRIES);
        output.accept(ItemRegistry.WRAPPED_MAYONNAISE_KETCHUP_TOPPED_FRIES);
        output.accept(ItemRegistry.WRAPPED_CHURROS);
        output.accept(ItemRegistry.WRAPPED_COATED_CHURROS);
        output.accept(ItemRegistry.OLIEBOLLEN);
        output.accept(ItemRegistry.COATED_OLIEBOLLEN);
        output.accept(ItemRegistry.UNBAKED_STROOPWAFEL);
        output.accept(ItemRegistry.STROOPWAFEL);
        output.accept(ItemRegistry.CHOCOLATE_GLAZED_STROOPWAFEL);
        output.accept(ItemRegistry.WRAPPED_STROOPWAFEL);
        output.accept(ItemRegistry.WRAPPED_COATED_STROOPWAFEL);
        output.accept(ItemRegistry.KRUIDNOTEN);
        output.accept(ItemRegistry.SPECULAAS);
        output.accept(ItemRegistry.ENDERBALL);
        output.accept(ItemRegistry.RAW_HERRING);
        output.accept(ItemRegistry.COOKED_HERRING);
        output.accept(ItemRegistry.STAMPPOT_BOWL);
        output.accept(ItemRegistry.UNRIPE_CHEESE_WEDGE);
        output.accept(ItemRegistry.YOUNG_CHEESE_WEDGE);
        output.accept(ItemRegistry.AGED_CHEESE_WEDGE);
        output.accept(BlockRegistry.UNRIPE_CHEESE);
        output.accept(BlockRegistry.WAXED_UNRIPE_CHEESE);
        output.accept(BlockRegistry.YOUNG_CHEESE);
        output.accept(BlockRegistry.WAXED_YOUNG_CHEESE);
        output.accept(BlockRegistry.AGED_CHEESE);
        output.accept(BlockRegistry.WAXED_AGED_CHEESE);
        output.accept(ItemRegistry.FRYING_OIL_BOTTLE);
        output.accept(ItemRegistry.KETCHUP_BOTTLE);
        output.accept(ItemRegistry.MAYONNAISE_BOTTLE);
        output.accept(FluidRegistry.FRYING_OIL.getBucket().orElseThrow());
        output.accept(FluidRegistry.KETCHUP.getBucket().orElseThrow());
        output.accept(FluidRegistry.MAYONNAISE.getBucket().orElseThrow());
        output.accept(FluidRegistry.CURDLED_MILK.getBucket().orElseThrow());
        output.accept(ItemRegistry.SWEET_DOUGH);
        output.accept(ItemRegistry.CRUSHED_NETHER_WART);
        output.accept(ItemRegistry.CRUSHED_SUNFLOWER_SEEDS);
        output.accept(BlockRegistry.SUNFLOWERSTEM);
        output.accept(ItemRegistry.ROASTED_SUNFLOWER_SEEDS);
        output.accept(ItemRegistry.HERRING_BUCKET);
        output.accept(ItemRegistry.HERRING_SPAWN_EGG);
        output.accept(BlockRegistry.MECHANICAL_FRYER);
        output.accept(ItemRegistry.BASKET);
        output.accept(ItemRegistry.DIRTY_PAPER);
        output.accept(BlockRegistry.CRYSTALLISED_OIL);
    }
}
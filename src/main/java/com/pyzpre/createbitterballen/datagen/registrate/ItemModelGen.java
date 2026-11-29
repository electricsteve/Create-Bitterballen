package com.pyzpre.createbitterballen.datagen.registrate;

import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.nullness.NonNullFunction;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;

public class ItemModelGen {
    public static <I extends BlockItem, P> NonNullFunction<ItemBuilder<I, P>, P> blockItemGenerated(String... prefixesToRemove) {
        return b -> b.model((c, p) -> {
                String itemName = p.name(c);
                for (String prefixToRemove : prefixesToRemove) {
                    if (itemName.startsWith(prefixToRemove)) itemName = itemName.substring(prefixToRemove.length());
                }
                ResourceLocation textureLoc = p.modLoc("item/" + itemName);
                p.generated(c, textureLoc);
            })
            .build();
    }
}

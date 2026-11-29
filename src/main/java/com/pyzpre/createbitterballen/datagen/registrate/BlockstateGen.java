package com.pyzpre.createbitterballen.datagen.registrate;

import static com.pyzpre.createbitterballen.block.CBSunflowerBlock.AGE;
import static net.minecraft.world.level.block.state.properties.BlockStateProperties.DOUBLE_BLOCK_HALF;

import com.pyzpre.createbitterballen.block.CBSunflowerBlock;
import com.pyzpre.createbitterballen.block.CheeseBlock;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;

public class BlockstateGen {
    public static void sunflower(DataGenContext<Block, CBSunflowerBlock> c, RegistrateBlockstateProvider p) {
        ConfiguredModel[] upper = sunflower(p, 2);
        ConfiguredModel[] lower0 = sunflower(p, 0);
        ConfiguredModel[] lower1 = sunflower(p, 3);
        ConfiguredModel[] lower2 = sunflower(p, 1);
        p.getVariantBuilder(c.get())
            .forAllStates(state -> {
                if (state.getValue(DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) return upper;
                else {
                    return switch (state.getValue(AGE)) {
                        case 0 -> lower0;
                        case 1 -> lower1;
                        case 2, 3 -> lower2;
                        default -> throw new IllegalStateException("Unexpected value: " + state.getValue(AGE));
                    };
                }
            });
    }

    public static void cheese(DataGenContext<Block, CheeseBlock> c, RegistrateBlockstateProvider p) {
        ResourceLocation texture = p.blockTexture(c.get());
        if (texture.getPath().contains("waxed_"))
            texture = ResourceLocation.fromNamespaceAndPath(texture.getNamespace(), texture.getPath().replace("waxed_", ""));
        BlockModelBuilder model = p.models().singleTexture(c.getName(), p.modLoc("block/cheese"), texture);
        p.getVariantBuilder(c.get()).partialState().setModels(new ConfiguredModel(model));
    }

    private static ConfiguredModel[] sunflower(RegistrateBlockstateProvider p, int i) {
        return ConfiguredModel.builder().modelFile(p.models()
            .withExistingParent("sunflower_stem_" + i, "block/cross")
            .renderType("cutout")
            .texture("cross", p.modLoc("block/sunflower/sun_flower_" + i))).build();
    }
}

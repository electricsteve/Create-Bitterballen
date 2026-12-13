package com.pyzpre.createbitterballen.block.mechanicalfryer;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;

import javax.annotation.ParametersAreNonnullByDefault;

// TODO: this is some bullshit, rewrite this too
@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class DeepFryingRecipeSerializer extends StandardProcessingRecipe.Serializer<DeepFryingRecipe> {

    public static final DeepFryingRecipeSerializer INSTANCE = new DeepFryingRecipeSerializer(DeepFryingRecipe::new);

    public DeepFryingRecipeSerializer(StandardProcessingRecipe.Factory<DeepFryingRecipe> factory) {
        super(factory);
    }

    @Override
    public MapCodec<DeepFryingRecipe> codec() {
        return DeepFryingRecipe.CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, DeepFryingRecipe> streamCodec() {
        return DeepFryingRecipe.STREAM_CODEC;
    }
}
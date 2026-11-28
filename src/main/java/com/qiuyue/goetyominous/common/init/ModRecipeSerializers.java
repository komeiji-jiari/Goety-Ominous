package com.qiuyue.goetyominous.common.init;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.recipes.PlushieDismantleRecipe;
import com.qiuyue.goetyominous.common.recipes.PlushieUpgradeRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, GoetyOminous.MOD_ID);

    public static final RegistryObject<RecipeSerializer<PlushieUpgradeRecipe>> PLUSHIE_UPGRADE =
            RECIPE_SERIALIZERS.register("plushie_upgrade",
                    () -> new SimpleCraftingRecipeSerializer<>(PlushieUpgradeRecipe::new));

    public static final RegistryObject<RecipeSerializer<PlushieDismantleRecipe>> PLUSHIE_DISMANTLE =
            RECIPE_SERIALIZERS.register("plushie_dismantle",
                    () -> new SimpleCraftingRecipeSerializer<>(PlushieDismantleRecipe::new));

    public static void register(IEventBus modEventBus) {
        RECIPE_SERIALIZERS.register(modEventBus);
    }
}

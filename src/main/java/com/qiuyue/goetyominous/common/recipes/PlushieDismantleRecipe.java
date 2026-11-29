package com.qiuyue.goetyominous.common.recipes;

import com.qiuyue.goetyominous.common.blocks.PlushieBlock;
import com.qiuyue.goetyominous.common.init.ModRecipeSerializers;
import com.qiuyue.goetyominous.common.init.ModTags;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class PlushieDismantleRecipe extends CustomRecipe {
    public PlushieDismantleRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    private static ItemStack findPlushie(CraftingContainer container) {
        ItemStack result = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (!result.isEmpty() || !stack.is(ModTags.PLUSHIE_DISMANTLABLE)) {
                return ItemStack.EMPTY;
            }
            result = stack;
        }
        return result;
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        return !findPlushie(container).isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess access) {
        ItemStack plushie = findPlushie(container);
        if (plushie.isEmpty()) {
            return ItemStack.EMPTY;
        }
        int size = PlushieBlock.getItemSize(plushie);
        return new ItemStack(Items.WHITE_WOOL, 3 + 8 * (size - 1));
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.PLUSHIE_DISMANTLE.get();
    }
}

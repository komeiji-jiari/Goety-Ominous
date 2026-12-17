package com.qiuyue.goetyominous.common.recipes;

import com.qiuyue.goetyominous.common.blocks.PlushieBlock;
import com.qiuyue.goetyominous.common.init.ModRecipeSerializers;
import com.qiuyue.goetyominous.common.items.PlushieBlockItem;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class PlushieUpgradeRecipe extends CustomRecipe {
    public PlushieUpgradeRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        if (container.getContainerSize() != 9) {
            return false;
        }
        ItemStack center = container.getItem(4);
        if (!(center.getItem() instanceof PlushieBlockItem blockItem)) {
            return false;
        }
        if (!(blockItem.getBlock() instanceof PlushieBlock plushie) || !plushie.canUpgrade()
                || PlushieBlock.getItemSize(center) >= 3) {
            return false;
        }
        for (int i = 0; i < 9; i++) {
            if (i == 4) {
                continue;
            }
            if (!plushie.isUpgradeMaterial(container.getItem(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess access) {
        ItemStack center = container.getItem(4);
        ItemStack result = center.copyWithCount(1);
        PlushieBlock.setItemSize(result, PlushieBlock.getItemSize(center) + 1);
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width >= 3 && height >= 3;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.PLUSHIE_UPGRADE.get();
    }
}

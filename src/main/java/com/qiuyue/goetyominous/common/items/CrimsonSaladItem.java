package com.qiuyue.goetyominous.common.items;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowlFoodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CrimsonSaladItem extends BowlFoodItem {
    public CrimsonSaladItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity living) {
        ItemStack result = super.finishUsingItem(stack, level, living);
        if (!level.isClientSide) {
            living.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
        }
        return result;
    }
}

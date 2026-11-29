package com.qiuyue.goetyominous.common.items.armor;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public class FrostHunterArmorMaterial implements ArmorMaterial {

    public static final FrostHunterArmorMaterial INSTANCE = new FrostHunterArmorMaterial();

    @Override
    public String getName() {
        return GoetyOminous.MOD_ID + ":frost_hunter";
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return switch (type) {
            case BOOTS -> 13 * 30;
            case LEGGINGS -> 15 * 30;
            case CHESTPLATE -> 16 * 30;
            case HELMET -> 11 * 30;
        };
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return switch (type) {
            case BOOTS -> 2;
            case LEGGINGS -> 4;
            case CHESTPLATE -> 6;
            case HELMET -> 3;
        };
    }

    @Override
    public int getEnchantmentValue() {
        return 25;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ARMOR_EQUIP_LEATHER;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.of(com.Polarice3.Goety.common.items.ModItems.DARK_FABRIC.get());
    }

    @Override
    public float getToughness() {
        return 2.0F;
    }

    @Override
    public float getKnockbackResistance() {
        return 1.0F;
    }
}

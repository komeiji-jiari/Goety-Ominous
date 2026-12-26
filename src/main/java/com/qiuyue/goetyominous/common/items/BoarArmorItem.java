package com.qiuyue.goetyominous.common.items;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

public class BoarArmorItem extends Item {
    private final int protection;
    private final String material;
    private final double toughness;
    private final double knockbackResistance;

    public BoarArmorItem(int protection, String material, double toughness, double knockbackResistance, Item.Properties properties) {
        super(properties);
        this.protection = protection;
        this.material = material;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
    }

    public int getProtection() {
        return this.protection;
    }

    public double getToughness() {
        return this.toughness;
    }

    public double getKnockbackResistance() {
        return this.knockbackResistance;
    }

    public ResourceLocation getEntityTexture(boolean saddle) {
        return this.getEntityTexture("warboar", saddle);
    }

    public ResourceLocation getZombieEntityTexture(boolean saddle) {
        return this.getEntityTexture("zwarboar", saddle);
    }

    private ResourceLocation getEntityTexture(String prefix, boolean saddle) {
        return new ResourceLocation(GoetyOminous.MOD_ID,
                "textures/entity/warboar/" + prefix + "_" + this.material + "_armor" + (saddle ? "_saddle" : "") + ".png");
    }

    @Override
    public int getEnchantmentValue(ItemStack stack) {
        return 1;
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return super.canApplyAtEnchantingTable(stack, enchantment) && enchantment.category == EnchantmentCategory.ARMOR;
    }
}

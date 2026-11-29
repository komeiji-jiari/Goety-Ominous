package com.qiuyue.goetyominous.common.items.armor;

import com.Polarice3.Goety.api.items.IPersist;
import com.Polarice3.Goety.api.items.armor.ISoulDiscount;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.ModModelLayers;
import com.qiuyue.goetyominous.client.render.model.FrostHunterArmorModel;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;

public class FrostHunterArmorItem extends ArmorItem implements ISoulDiscount, IPersist {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            GoetyOminous.MOD_ID, "textures/models/armor/frost_hunter_armor.png");
    private static final ResourceLocation LEGS_TEXTURE = new ResourceLocation(
            GoetyOminous.MOD_ID, "textures/models/armor/frost_hunter_armor_layer.png");

    public FrostHunterArmorItem(ArmorItem.Type type) {
        super(FrostHunterArmorMaterial.INSTANCE, type, new Item.Properties());
    }

    @Override
    public int getSoulDiscount(EquipmentSlot equipmentSlot, ItemStack itemStack) {
        return this.isNotBroken(itemStack) ? 2 : 0;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        if (this.getSoulDiscount(LivingEntity.getEquipmentSlotForItem(stack), stack) > 0) {
            tooltip.add(this.soulDiscountTooltip(stack));
        }
        if (this.isBroken(stack)) {
            tooltip.add(Component.translatable("info.goety.armor.broken").withStyle(ChatFormatting.DARK_RED));
        }
    }

    @Override
    public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, T entity, Consumer<T> onBroken) {
        if (stack.getDamageValue() + amount >= stack.getMaxDamage()) {
            if (stack.getDamageValue() != stack.getMaxDamage() - 1) {
                stack.setDamageValue(stack.getMaxDamage() - 1);
                onBroken.accept(entity);
            }
            return 0;
        }
        return super.damageItem(stack, amount, entity, onBroken);
    }

    @Override
    public boolean isBroken(ItemStack stack) {
        return IPersist.super.isBroken(stack);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return this.isDamaged(stack);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return this.isBroken(stack) ? 0x800000 : super.getBarColor(stack);
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return this.isBroken(stack) ? 13 : super.getBarWidth(stack);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
        return this.isNotBroken(stack) ? super.getAttributeModifiers(slot, stack) : ImmutableMultimap.of();
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return (slot == EquipmentSlot.LEGS ? LEGS_TEXTURE : TEXTURE).toString();
    }

    @Override
    public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
        return this.getType() == Type.BOOTS;
    }

    public int getFrostResistance() {
        return switch (this.getType()) {
            case HELMET -> 20;
            case CHESTPLATE -> 60;
            case LEGGINGS -> 50;
            case BOOTS -> 20;
        };
    }

    public int getMagicResistance() {
        return switch (this.getType()) {
            case HELMET -> 8;
            case CHESTPLATE -> 24;
            case LEGGINGS -> 20;
            case BOOTS -> 8;
        };
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private HumanoidModel<?> outerModel;
            private HumanoidModel<?> innerModel;

            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot,
                                                          HumanoidModel<?> original) {
                if (slot == EquipmentSlot.LEGS) {
                    if (innerModel == null) {
                        innerModel = new FrostHunterArmorModel<>(Minecraft.getInstance().getEntityModels()
                                .bakeLayer(ModModelLayers.FROST_HUNTER_ARMOR_INNER));
                    }
                    return innerModel;
                }
                if (outerModel == null) {
                    outerModel = new FrostHunterArmorModel<>(Minecraft.getInstance().getEntityModels()
                            .bakeLayer(ModModelLayers.FROST_HUNTER_ARMOR_OUTER));
                }
                return outerModel;
            }
        });
    }
}

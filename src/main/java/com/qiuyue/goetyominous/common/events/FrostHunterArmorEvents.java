package com.qiuyue.goetyominous.common.events;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.items.armor.FrostHunterArmorItem;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public class FrostHunterArmorEvents {

    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;
        DamageSource source = event.getSource();
        if (isFullSet(entity) && source.is(ModDamageSource.ROT)) {
            event.setCanceled(true);
            return;
        }
        int frost = 0;
        int magic = 0;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = entity.getItemBySlot(slot);
            if (stack.getItem() instanceof FrostHunterArmorItem armor) {
                frost += armor.getFrostResistance();
                magic += armor.getMagicResistance();
            }
        }
        if (frost <= 0 && magic <= 0) return;
        if (ModDamageSource.freezeAttacks(source) || source.is(DamageTypeTags.IS_FREEZING)) {
            applyResistance(event, frost);
        } else if (source.is(DamageTypeTags.WITCH_RESISTANT_TO)) {
            applyResistance(event, magic);
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;
        boolean equipped = false;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            if (entity.getItemBySlot(slot).getItem() instanceof FrostHunterArmorItem) {
                equipped = true;
                break;
            }
        }
        if (!equipped) return;
        if (entity.getTicksFrozen() > 0) {
            entity.setTicksFrozen(0);
        }
        if (!isFullSet(entity)) return;
        if (entity.hasEffect(GoetyEffects.FREEZING.get())) {
            entity.removeEffect(GoetyEffects.FREEZING.get());
        }
        if (entity.hasEffect(GoetyEffects.NECROSIS.get())
                && entity.tickCount % 50 == 0
                && entity.getHealth() < entity.getMaxHealth()) {
            entity.heal(1.0F);
        }
        if (entity.tickCount % 20 == 0
                && entity.level().getMaxLocalRawBrightness(entity.blockPosition()) <= 7) {
            for (EquipmentSlot slot : ARMOR_SLOTS) {
                ItemStack stack = entity.getItemBySlot(slot);
                if (stack.isDamaged()) {
                    stack.setDamageValue(stack.getDamageValue() - 1);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onEffectApplicable(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;
        MobEffectInstance instance = event.getEffectInstance();
        if (instance != null
                && instance.getEffect() == GoetyEffects.FREEZING.get()
                && isFullSet(entity)) {
            event.setResult(Event.Result.DENY);
        }
    }

    private static void applyResistance(LivingHurtEvent event, int percent) {
        float reduction = Math.min(100, percent) / 100.0F;
        event.setAmount(event.getAmount() * (1.0F - reduction));
    }

    private static boolean isFullSet(LivingEntity entity) {
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            if (!(entity.getItemBySlot(slot).getItem() instanceof FrostHunterArmorItem)) {
                return false;
            }
        }
        return true;
    }
}

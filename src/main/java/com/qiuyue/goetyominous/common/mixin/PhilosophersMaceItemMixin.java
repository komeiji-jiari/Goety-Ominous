package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.items.equipment.PhilosophersMaceItem;
import com.qiuyue.goetyominous.common.items.MaceItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PhilosophersMaceItem.class)
public abstract class PhilosophersMaceItemMixin {

    @Inject(method = "hurtEnemy", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;)V",
            shift = At.Shift.AFTER), require = 1)
    private void goetyominous$smashEffects(ItemStack stack, LivingEntity target, LivingEntity attacker, CallbackInfoReturnable<Boolean> cir) {
        MaceItem.trySmashEffects(stack, target, attacker);
    }

    @Inject(method = "canApplyAtEnchantingTable", at = @At("RETURN"), cancellable = true, remap = false, require = 1)
    private void goetyominous$maceEnchants(ItemStack stack, Enchantment enchantment, CallbackInfoReturnable<Boolean> cir) {
        if (MaceItem.isMaceEnchantment(enchantment)) {
            cir.setReturnValue(true);
        }
    }
}

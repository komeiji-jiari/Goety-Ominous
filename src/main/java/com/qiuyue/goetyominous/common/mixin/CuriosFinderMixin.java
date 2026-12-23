package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.utils.CuriosFinder;
import com.qiuyue.goetyominous.common.entities.hostile.lavachicken.Regalia;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(value = CuriosFinder.class, remap = false)
abstract class CuriosFinderMixin {

    @Inject(method = {"findCurio(Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Predicate;)Lnet/minecraft/world/item/ItemStack;"},
            at = @At("HEAD"), cancellable = true, remap = false)
    private static void goetyominous$byPredicate(LivingEntity entity, Predicate<ItemStack> test,
                                                 CallbackInfoReturnable<ItemStack> result) {
        if (Regalia.active(entity)) {
            result.setReturnValue(Regalia.find(test));
        }
    }

    @Inject(method = {"findCurio(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/Item;)Lnet/minecraft/world/item/ItemStack;"},
            at = @At("HEAD"), cancellable = true, remap = false)
    private static void goetyominous$byItem(LivingEntity entity, Item item, CallbackInfoReturnable<ItemStack> result) {
        if (Regalia.active(entity)) {
            result.setReturnValue(Regalia.find(item));
        }
    }
}

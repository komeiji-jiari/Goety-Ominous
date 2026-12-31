package com.qiuyue.goetyominous.common.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.qiuyue.goetyominous.common.items.armor.FrostHunterArmorItem;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class FrostHunterBootsFrictionMixin {

    @WrapOperation(method = "travel",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;getFriction(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;)F",
                    remap = false))
    private float goetyominous$frostHunterFriction(BlockState state, LevelReader level, BlockPos pos, Entity entity, Operation<Float> original) {
        if (entity instanceof LivingEntity living
                && living.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof FrostHunterArmorItem
                && state.is(BlockTags.ICE)) {
            return 0.6F;
        }
        return original.call(state, level, pos, entity);
    }
}

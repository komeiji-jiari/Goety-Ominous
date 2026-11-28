package com.qiuyue.goetyominous.common.mixin;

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
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LivingEntity.class)
public class FrostHunterBootsFrictionMixin {

    @Redirect(method = "travel", at = @At(value = "INVOKE", remap = false,
            target = "Lnet/minecraft/world/level/block/state/BlockState;getFriction(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;)F"), require = 1)
    private float goetyominous$frostHunterFriction(BlockState state, LevelReader level, BlockPos pos, Entity entity) {
        if (entity instanceof LivingEntity living
                && living.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof FrostHunterArmorItem
                && state.is(BlockTags.ICE)) {
            return 0.6F;
        }
        return state.getFriction(level, pos, entity);
    }
}

package com.qiuyue.goetyominous.common.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.qiuyue.goetyominous.common.entities.ally.mobs.Warg;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractIcyBroodMother;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityColdMobFrictionMixin {

    @WrapOperation(method = "travel",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;getFriction(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;)F",
                    remap = false))
    private float goetyominous$coldMobFriction(BlockState state, LevelReader level, BlockPos pos, Entity entity, Operation<Float> original) {
        float friction = original.call(state, level, pos, entity);
        boolean cold = (entity instanceof Warg warg && warg.getVariant() == Warg.Variant.COLD)
                || entity instanceof AbstractIcyBroodMother;
        if (cold && state.is(BlockTags.ICE) && friction > 0.6F) {
            return 0.6F;
        }
        return friction;
    }
}

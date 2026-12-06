package com.qiuyue.goetyominous.common.mixin;

import com.qiuyue.goetyominous.common.entities.ally.mobs.Warg;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractIcyBroodMother;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.PowderSnowBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PowderSnowBlock.class)
public abstract class PowderSnowBlockColdMobMixin {

    @Inject(method = "canEntityWalkOnPowderSnow", at = @At("RETURN"), cancellable = true)
    private static void goetyominous$coldMobWalk(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        boolean cold = (entity instanceof Warg warg && warg.getVariant() == Warg.Variant.COLD)
                || entity instanceof AbstractIcyBroodMother;
        if (cold) {
            cir.setReturnValue(true);
        }
    }
}

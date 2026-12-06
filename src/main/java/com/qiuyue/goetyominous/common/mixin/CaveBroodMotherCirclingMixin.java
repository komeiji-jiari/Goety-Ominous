package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractCaveBroodMother;
import net.minecraft.world.entity.Entity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractBroodMother.class)
public abstract class CaveBroodMotherCirclingMixin {

    @WrapOperation(method = "tick", at = @At(value = "INVOKE",
            target = "Lcom/Polarice3/Goety/common/entities/neutral/AbstractBroodMother;circleTarget(Lnet/minecraft/world/entity/Entity;I)V",
            remap = false), require = 1)
    private void goetyominous$skipCircling(AbstractBroodMother instance, Entity target, int circleFrame, Operation<Void> original) {
        if (!(instance instanceof AbstractCaveBroodMother)) {
            original.call(instance, target, circleFrame);
        }
    }

    @Redirect(method = "tick", at = @At(value = "FIELD",
            target = "Lcom/Polarice3/Goety/common/entities/neutral/AbstractBroodMother;isCircling:Z",
            opcode = Opcodes.PUTFIELD, remap = false), require = 1)
    private void goetyominous$suppressCircling(AbstractBroodMother instance, boolean value) {
        instance.isCircling = !(instance instanceof AbstractCaveBroodMother) && value;
    }
}

package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.entities.util.VoidRift;
import com.qiuyue.goetyominous.common.entities.hostile.lavachicken.LavaChickenEntity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = VoidRift.class, remap = false)
abstract class VoidRiftMixin {

    @ModifyArg(method = {"tick()V", "m_8119_()V"}, index = 5, remap = false,
            at = @At(value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/utils/ServerParticleUtil;createParticleBall(Lnet/minecraft/core/particles/ParticleOptions;DDDLnet/minecraft/server/level/ServerLevel;I)V",
                    remap = false))
    private int goetyominous$collapseParticles(int size) {
        LivingEntity owner = ((VoidRift) (Object) this).getOwner();
        return owner instanceof LavaChickenEntity boss ? Math.min(size, boss.life() == 7 ? 2 : 4) : size;
    }
}

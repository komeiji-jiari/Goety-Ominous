package com.qiuyue.goetyominous.common.mixin.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.utils.ModDamageSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "com.teamabnormals.endergetic.common.entity.puffbug.PuffBug")
public abstract class PuffBugStingDamageMixin {

    @Redirect(method = "onSting", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/damagesource/DamageSources;mobProjectile(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/LivingEntity;)Lnet/minecraft/world/damagesource/DamageSource;"))
    private DamageSource goetyominous$stingSource(DamageSources sources, Entity direct, LivingEntity causing) {
        if ((Object) this instanceof IServant servant) {
            LivingEntity owner = servant.getTrueOwner();
            return owner != null ? ModDamageSource.summonAttack((LivingEntity) (Object) this, owner) : sources.mobAttack((LivingEntity) (Object) this);
        }
        return sources.mobProjectile(direct, causing);
    }
}

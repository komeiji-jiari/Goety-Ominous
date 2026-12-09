package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.entities.projectiles.SpiderWeb;
import com.qiuyue.goetyominous.common.entities.projectile.WebNetEntity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpiderWeb.class)
public class SpiderWebTangleMixin {

    @Inject(method = "tangleTarget", at = @At("HEAD"), cancellable = true, remap = false, require = 1)
    private void goetyominous$skipWebNetTarget(CallbackInfo ci) {
        SpiderWeb web = (SpiderWeb) (Object) this;
        LivingEntity target = web.getTarget();
        if (target != null && WebNetEntity.isCaughtByWebNet(target)) {
            ci.cancel();
        }
    }
}

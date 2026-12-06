package com.qiuyue.goetyominous.common.mixin;

import com.qiuyue.goetyominous.common.events.RingOfOriginEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerLevel.class)
public abstract class ServerLevelRingOfOriginMixin {

    @Inject(method = "addFreshEntity", at = @At("HEAD"), cancellable = true)
    private void goetyominous$downgradeSummonedVariant(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (RingOfOriginEvents.isAdding()) {
            return;
        }
        ServerLevel level = (ServerLevel) (Object) this;
        Entity replacement = RingOfOriginEvents.downgrade(level, entity);
        if (replacement != null) {
            RingOfOriginEvents.setAdding(true);
            try {
                cir.setReturnValue(level.addFreshEntity(replacement));
            } finally {
                RingOfOriginEvents.setAdding(false);
            }
        }
    }
}

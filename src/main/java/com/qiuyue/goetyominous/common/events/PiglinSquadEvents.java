package com.qiuyue.goetyominous.common.events;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.qiuyue.goetyominous.common.entities.ally.neutral.PiglinSquadHelper;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class PiglinSquadEvents {
    private PiglinSquadEvents() {
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide()) {
            return;
        }
        if (!(entity instanceof Summoned summoned)) {
            return;
        }
        if (!PiglinSquadHelper.isExternalEligible(summoned)) {
            return;
        }
        PiglinSquadHelper.ensureExternalGoals(summoned);
        PiglinSquadHelper.tickFollower(summoned);
    }
}

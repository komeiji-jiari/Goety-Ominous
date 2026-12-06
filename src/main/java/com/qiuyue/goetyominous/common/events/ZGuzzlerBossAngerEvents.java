package com.qiuyue.goetyominous.common.events;

import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.hostile.ZGuzzlerBoss;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ZGuzzlerBossAngerEvents {

    private static final double ANGER_RADIUS = 32.0D;

    private ZGuzzlerBossAngerEvents() {
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.getEntity().level().isClientSide) {
            return;
        }
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) {
            return;
        }
        if (attacker == event.getEntity() || !EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(attacker)) {
            return;
        }
        if (MobUtil.areAllies(attacker, event.getEntity())) {
            return;
        }
        if (event.getEntity() instanceof ZGuzzlerBoss boss) {
            for (ZombifiedPiglin piglin : boss.level().getEntitiesOfClass(ZombifiedPiglin.class, boss.getBoundingBox().inflate(ANGER_RADIUS))) {
                if (piglin.getTarget() == null && !MobUtil.areAllies(piglin, attacker)) {
                    angerPiglin(piglin, attacker);
                }
            }
        } else if (event.getEntity() instanceof ZombifiedPiglin piglin) {
            for (ZGuzzlerBoss boss : piglin.level().getEntitiesOfClass(ZGuzzlerBoss.class, piglin.getBoundingBox().inflate(ANGER_RADIUS))) {
                if (boss.getTarget() == null && !MobUtil.areAllies(boss, attacker)) {
                    boss.setPersistentAngerTarget(attacker.getUUID());
                    boss.startPersistentAngerTimer();
                    boss.setTarget(attacker);
                    boss.wakeUp();
                }
            }
        }
    }

    private static void angerPiglin(ZombifiedPiglin piglin, LivingEntity attacker) {
        piglin.setPersistentAngerTarget(attacker.getUUID());
        piglin.startPersistentAngerTimer();
        piglin.setTarget(attacker);
    }
}

package com.qiuyue.goetyominous.common.events.ee;

import com.qiuyue.goetyominous.common.entities.ally.ee.EndergeticServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.EndergeticServantUtil;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class EeServantEvents {

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        Entity attacker = event.getSource().getDirectEntity();
        if (!(attacker instanceof EndergeticServant)) {
            attacker = event.getSource().getEntity();
        }
        if (attacker instanceof EndergeticServant servant && event.getEntity() != attacker) {
            if (EndergeticServantUtil.isFriendly(servant, event.getEntity())) {
                event.setCanceled(true);
            }
        }
    }
}

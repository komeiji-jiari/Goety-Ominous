package com.qiuyue.goetyominous.common.events.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.EndergeticServantUtil;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class EeServantEvents {

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        Entity attacker = event.getSource().getDirectEntity();
        if (!EndergeticServantUtil.isEndergeticServant(attacker)) {
            attacker = event.getSource().getEntity();
        }
        if (attacker instanceof IServant servant && EndergeticServantUtil.isEndergeticServant(attacker) && event.getEntity() != attacker) {
            if (EndergeticServantUtil.isFriendly(servant, event.getEntity())) {
                event.setCanceled(true);
            }
        }
    }
}

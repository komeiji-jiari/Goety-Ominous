package com.qiuyue.goetyominous.common.events.lm;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.lm.AmbusherServant;
import com.qiuyue.goetyominous.compat.mod.LegendaryMonstersCompat;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public class LmThornsEvents {

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        if (!LegendaryMonstersCompat.isLegendaryMonstersLoaded()) {
            return;
        }
        Entity entity = event.getEntity();
        Entity sourceEntity = event.getSource().getEntity();
        if (sourceEntity == null) {
            return;
        }
        if (entity instanceof AmbusherServant ambusher && !ServantAllyUtil.areAllied(ambusher, sourceEntity) && Math.random() < 0.5) {
            sourceEntity.hurt(ambusher.damageSources().cactus(), 4.0F);
        }
    }
}

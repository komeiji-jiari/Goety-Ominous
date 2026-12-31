package com.qiuyue.goetyominous.common.events;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CreeperServant;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public class CreeperServantEvents {

    @SubscribeEvent
    public static void onExplosionDetonate(ExplosionEvent.Detonate event) {
        if (!(event.getExplosion().getDirectSourceEntity() instanceof CreeperServant creeper)) {
            return;
        }
        event.getAffectedEntities().removeIf(entity -> ServantAllyUtil.areAllied(creeper, entity)
                || entity instanceof ItemEntity || entity instanceof ExperienceOrb);
    }
}

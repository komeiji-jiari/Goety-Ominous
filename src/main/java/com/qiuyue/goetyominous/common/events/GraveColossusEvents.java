package com.qiuyue.goetyominous.common.events;

import com.Polarice3.Goety.api.entities.IOwned;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GraveColossus;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public class GraveColossusEvents {

    @SubscribeEvent
    public static void dropEvents(LivingDropsEvent event) {
        if (event.getEntity().level().isClientSide || event.getEntity() instanceof Player) {
            return;
        }
        Entity sourceEntity = event.getSource().getEntity();
        GraveColossus colossus = resolveCollector(sourceEntity);
        if (colossus == null) {
            colossus = resolveCollector(event.getEntity().getLastHurtByMob());
        }
        if (colossus == null || colossus.getTrueOwner() == null) {
            return;
        }
        colossus.addDrops(event.getDrops());
        event.getDrops().clear();
    }

    private static GraveColossus resolveCollector(Entity entity) {
        Entity current = entity;
        for (int i = 0; i < 4 && current != null; ++i) {
            if (current instanceof GraveColossus colossus) {
                return colossus;
            }
            if (current instanceof IOwned owned) {
                current = owned.getTrueOwner();
            } else {
                break;
            }
        }
        return null;
    }
}

package com.qiuyue.goetyominous.common.events;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GraveColossus;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public class GraveColossusEvents {

    @SubscribeEvent
    public static void dropEvents(LivingDropsEvent event) {
        if (event.getEntity() instanceof Player player && !player.level().isClientSide && player instanceof ServerPlayer serverPlayer) {
            for (LivingEntity livingEntity : serverPlayer.level().getEntitiesOfClass(LivingEntity.class, serverPlayer.getBoundingBox().inflate(64.0D))) {
                if (livingEntity instanceof GraveColossus graveColossus && graveColossus.getTrueOwner() == serverPlayer) {
                    graveColossus.addDrops(event.getDrops());
                    event.getDrops().clear();
                    break;
                }
            }
        }
    }
}

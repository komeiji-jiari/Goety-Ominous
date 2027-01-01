package com.qiuyue.goetyominous.common.events.lm;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.lm.BomberServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.LmServantDamageMultiplier;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.DuneSentinelBomb;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public class LmServantDamageEvents {

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        if (event.getEntity().level().isClientSide) {
            return;
        }
        Entity attacker = event.getSource().getEntity();
        if (!(attacker instanceof LmServantDamageMultiplier)) {
            return;
        }
        if (ServantAllyUtil.areAllied(attacker, event.getEntity())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.getEntity().level().isClientSide) {
            return;
        }
        if (!(event.getSource().getEntity() instanceof LmServantDamageMultiplier servant)) {
            return;
        }
        double multiplier = servant.damageMultiplier();
        if (multiplier == 1.0D) {
            return;
        }
        event.setAmount((float) (event.getAmount() * multiplier));
    }

    @SubscribeEvent
    public static void onExplosionDetonate(ExplosionEvent.Detonate event) {
        Entity source = event.getExplosion().getDirectSourceEntity();
        if (source instanceof BomberServant bomber) {
            event.getAffectedEntities().removeIf(entity -> ServantAllyUtil.areAllied(bomber, entity));
        } else if (source instanceof DuneSentinelBomb bomb) {
            Entity owner = bomb.getOwner();
            if (owner != null) {
                event.getAffectedEntities().removeIf(entity -> ServantAllyUtil.areAllied(owner, entity));
            }
        }
    }
}

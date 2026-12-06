package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.common.entities.projectiles.HeavyArrow;
import com.qiuyue.goetyominous.common.entities.hostile.illagers.ImperialChasseur;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.Level;

public class ChasseurHeavyArrow extends HeavyArrow {

    private static final double MAX_DISTANCE_SQR = 72.0D * 72.0D;

    public ChasseurHeavyArrow(Level level, LivingEntity shooter) {
        super(level, shooter);
        this.setNoGravity(true);
    }

    @Override
    protected boolean canHitEntity(Entity target) {
        if (!super.canHitEntity(target)) {
            return false;
        }
        Entity owner = this.getOwner();
        if (owner == null) {
            return true;
        }
        if (target == owner) {
            return false;
        }
        return !(owner instanceof ImperialChasseur && target instanceof Raider);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            return;
        }
        Entity owner = this.getOwner();
        if (owner == null || !owner.isAlive() || this.distanceToSqr(owner) > MAX_DISTANCE_SQR) {
            this.discard();
        }
    }
}

package com.qiuyue.goetyominous.common.entities.ai;

import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.player.Player;

import javax.annotation.Nullable;

public class DarkLlamaOwnerTargetGoal extends TargetGoal {
    private final DarkLlamaServant llama;
    @Nullable
    private LivingEntity ownerTarget;

    public DarkLlamaOwnerTargetGoal(DarkLlamaServant llama) {
        super(llama, false, false);
        this.llama = llama;
    }

    @Override
    public boolean canUse() {
        LivingEntity owner = this.llama.getTrueOwner();
        if (!(owner instanceof Mob ownerMob) || owner instanceof Player) {
            return false;
        }
        if (this.llama.inCaravan()) {
            return false;
        }
        LivingEntity target = ownerMob.getTarget();
        if (target == null) {
            target = owner.getLastHurtByMob();
        }
        if (target == null || !target.isAlive() || target == owner || target == this.llama) {
            return false;
        }
        if (target instanceof Player player && !EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(player)) {
            return false;
        }
        if (MobUtil.areAllies(this.llama, target)) {
            return false;
        }
        this.ownerTarget = target;
        return true;
    }

    @Override
    public void start() {
        this.llama.setTarget(this.ownerTarget);
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity owner = this.llama.getTrueOwner();
        if (!(owner instanceof Mob ownerMob)) {
            return false;
        }
        if (this.ownerTarget == null || !this.ownerTarget.isAlive() || !owner.isAlive()
                || this.llama.inCaravan()) {
            return false;
        }
        return ownerMob.getTarget() == this.ownerTarget || owner.getLastHurtByMob() == this.ownerTarget;
    }

    @Override
    public void stop() {
        this.ownerTarget = null;
    }
}

package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.teamabnormals.blueprint.core.endimator.entity.EndimatedGoal;
import com.teamabnormals.endergetic.common.entity.booflo.Booflo;
import com.teamabnormals.endergetic.common.entity.booflo.BoofloBaby;
import com.teamabnormals.endergetic.core.other.EEPlayableEndimations;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class EndergeticBoofloGiveBirthGoal extends EndimatedGoal<Booflo> {

    private int birthTicks;
    private float originalYaw;

    public EndergeticBoofloGiveBirthGoal(Booflo mother) {
        super(mother, EEPlayableEndimations.BOOFLO_BIRTH);
    }

    @Override
    public boolean canUse() {
        Booflo booflo = this.entity;
        return !booflo.hasCaughtFruit() && !booflo.isBoofed() && booflo.isNoEndimationPlaying() && booflo.isPregnant() && (booflo.onGround() || booflo.isPassenger());
    }

    @Override
    public boolean canContinueToUse() {
        return this.entity.isPregnant() && this.isEndimationPlaying();
    }

    @Override
    public void start() {
        this.originalYaw = this.entity.getYRot();
        this.entity.setLockedYaw(this.originalYaw);
        this.playEndimation();
    }

    @Override
    public void stop() {
        this.entity.hopDelay = this.entity.getDefaultGroundHopDelay();
        this.birthTicks = 0;
    }

    @Override
    public void tick() {
        Booflo booflo = this.entity;
        booflo.setYRot(this.originalYaw);
        if (++this.birthTicks % 20 == 0 && booflo.babiesToBirth > 0) {
            Level level = booflo.level();
            BoofloBabyServant baby = EeEntityRegistry.BOOFLO_BABY_SERVANT.get().create(level);
            if (baby != null) {
                if (booflo instanceof IServant servant) {
                    EndergeticServantUtil.copyServant(servant, baby);
                }
                booflo.playSound(SoundEvents.ITEM_PICKUP, 0.3F, 0.6F);
                baby.setBirthTimer(60);
                baby.setBirthPosition(BoofloBaby.BirthPosition.get(3 - booflo.babiesToBirth));
                baby.setGrowingAge(-24000);
                Vec3 ridingOffset = baby.getBirthPositionOffset().yRot(-booflo.getYRot() * ((float) Math.PI / 180) - 1.5707964F);
                baby.setPos(booflo.getX() + ridingOffset.x, booflo.getY() + 0.9, booflo.getZ() + ridingOffset.z);
                baby.startRiding(booflo, true);
                baby.wasBred = booflo.tickCount > 200;
                level.addFreshEntity(baby);
            }
            --booflo.babiesToBirth;
        }
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }
}

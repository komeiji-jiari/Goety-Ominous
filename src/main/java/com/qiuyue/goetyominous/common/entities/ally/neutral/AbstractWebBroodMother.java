package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.projectiles.WebShot;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.projectile.WebNetEntity;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public abstract class AbstractWebBroodMother extends AbstractBroodMother implements WebNetEntity.WebNetUser {

    public static final int WEB_GRAB_ATTACK = 7;
    public static final int WEB_SPIT_ATTACK = 8;
    public static final int PHASE_NONE = 0;
    public static final int PHASE_SPIT = 1;
    public static final int PHASE_PULL_START = 2;
    public static final int PHASE_PULL_LOOP = 3;
    public static final int PHASE_PULL_END = 4;
    public static final int PHASE_CHARGE = 5;

    private static final EntityDataAccessor<Integer> WEB_PHASE =
            SynchedEntityData.defineId(AbstractWebBroodMother.class, EntityDataSerializers.INT);

    public final AnimationState webSpitAnimationState = new AnimationState();
    public final AnimationState webPullStartAnimationState = new AnimationState();
    public final AnimationState webPullLoopAnimationState = new AnimationState();
    public final AnimationState webPullEndAnimationState = new AnimationState();

    private int webGrabCooldown;
    private int spitCooldown;
    private WebNetEntity webNet;
    private LivingEntity webNetVictim;
    private boolean webNetResolved;

    public AbstractWebBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractBroodMother.setCustomAttributes();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(WEB_PHASE, 0);
    }

    public int getWebPhase() {
        return this.entityData.get(WEB_PHASE);
    }

    public void setWebPhase(int phase) {
        this.entityData.set(WEB_PHASE, phase);
    }

    public void stopWebAnimations() {
        this.webSpitAnimationState.stop();
        this.webPullStartAnimationState.stop();
        this.webPullLoopAnimationState.stop();
        this.webPullEndAnimationState.stop();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (WEB_PHASE.equals(key) && this.level().isClientSide) {
            this.stopWebAnimations();
            switch (this.getWebPhase()) {
                case PHASE_SPIT -> {
                    this.stopAllAnimation();
                    this.webSpitAnimationState.start(this.tickCount);
                }
                case PHASE_PULL_START -> {
                    this.stopAllAnimation();
                    this.webPullStartAnimationState.start(this.tickCount);
                }
                case PHASE_PULL_LOOP -> {
                    this.stopAllAnimation();
                    this.webPullLoopAnimationState.start(this.tickCount);
                }
                case PHASE_PULL_END -> {
                    this.stopAllAnimation();
                    this.webPullEndAnimationState.start(this.tickCount);
                }
                default -> {
                }
            }
        }
        super.onSyncedDataUpdated(key);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.webGrabCooldown > 0) {
                --this.webGrabCooldown;
            }
            if (this.spitCooldown > 0) {
                --this.spitCooldown;
            }
        }
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new WebGrabGoal());
        this.goalSelector.addGoal(1, new WebSpitGoal());
    }

    @Override
    public void performRangedAttack(LivingEntity target, float velocity) {
        super.performRangedAttack(target, velocity);
        super.performRangedAttack(target, velocity);
    }

    public Vec3 getHeadOrigin() {
        Vec3 look = this.getViewVector(1.0F).normalize();
        return new Vec3(this.getX() + look.x * 1.6D, this.getY() + 1.75D + look.y * 1.6D,
                this.getZ() + look.z * 1.6D);
    }

    public void spitWebVolley() {
        LivingEntity target = this.getTarget();
        if (target == null) {
            return;
        }
        Vec3 origin = this.getHeadOrigin();
        Vec3 movement = target.getDeltaMovement();
        double dx = target.getX() + movement.x - origin.x;
        double dy = target.getEyeY() - 1.1D - origin.y;
        double dz = target.getZ() + movement.z - origin.z;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        for (int i = 0; i < 10; ++i) {
            WebShot webShot = new WebShot(this, this.level());
            webShot.setPos(origin.x, origin.y, origin.z);
            webShot.shoot(dx, dy + horizontal * 0.2D, dz, 0.75F, 15.0F);
            this.level().addFreshEntity(webShot);
        }
        this.playSound(ModSounds.SPIDER_SPIT.get(), 1.0F, 0.8F + this.getRandom().nextFloat() * 0.4F);
    }

    @Override
    public void onWebNetResolved(WebNetEntity net, @Nullable LivingEntity victim) {
        if (this.level().isClientSide) {
            return;
        }
        if (net == this.webNet) {
            this.webNetVictim = victim;
            this.webNetResolved = true;
        }
    }

    protected boolean webGrabFollowupSuccess = true;

    protected boolean beginWebGrabFollowup(LivingEntity victim) {
        return false;
    }

    protected boolean tickWebGrabFollowup() {
        return false;
    }

    protected void onWebGrabCleanup() {
    }

    public class WebGrabGoal extends AbstractBroodMother.BroodMotherGoal {

        private static final double MIN_RANGE = 8.0D;
        private static final double MAX_RANGE = 32.0D;
        private static final int FIRE_TICK = 13;
        private static final int CAST_TICKS = 33;
        private static final int PULL_START_TICKS = 10;
        private static final int PULL_END_TICKS = 4;
        private static final int CHARGE_HEAD_START = 4;

        private int phase;
        private int endTicks;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractWebBroodMother.this.getTarget();
            double distance = target == null ? 0.0D : AbstractWebBroodMother.this.distanceTo(target);
            return target != null && target.isAlive()
                    && AbstractWebBroodMother.this.getAttackType() == 0
                    && AbstractWebBroodMother.this.webGrabCooldown <= 0
                    && AbstractWebBroodMother.this.webNet == null
                    && !AbstractWebBroodMother.this.isStaying()
                    && distance > MIN_RANGE && distance <= MAX_RANGE
                    && AbstractWebBroodMother.this.hasLineOfSight(target)
                    && AbstractWebBroodMother.this.getRandom().nextInt(16) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return this.phase != 0 && AbstractWebBroodMother.this.isAlive()
                    && !(AbstractWebBroodMother.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.phase = 1;
            this.endTicks = 0;
            AbstractWebBroodMother.this.getNavigation().stop();
            AbstractWebBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            AbstractWebBroodMother.this.setAttackType(WEB_GRAB_ATTACK);
            AbstractWebBroodMother.this.setAttackTicks(0);
            AbstractWebBroodMother.this.setWebPhase(PHASE_SPIT);
            AbstractWebBroodMother.this.webNet = null;
            AbstractWebBroodMother.this.webNetVictim = null;
            AbstractWebBroodMother.this.webNetResolved = false;
            LivingEntity target = AbstractWebBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractWebBroodMother.this, target);
            }
        }

        @Override
        public void tick() {
            LivingEntity target = AbstractWebBroodMother.this.getTarget();
            if (this.phase == 2) {
                this.tickCircle(target);
                return;
            }
            AbstractWebBroodMother.this.getNavigation().stop();
            AbstractWebBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            if (target != null) {
                AbstractWebBroodMother.this.getLookControl().setLookAt(target, 180.0F, 180.0F);
            }
            switch (this.phase) {
                case 1 -> this.tickCast(target);
                case 3 -> this.tickPullStart();
                case 4 -> this.tickPullLoop();
                case 5 -> this.tickEnd();
                case 6 -> this.tickCharge();
                case 7 -> {
                    if (AbstractWebBroodMother.this.tickWebGrabFollowup()) {
                        this.finish(AbstractWebBroodMother.this.webGrabFollowupSuccess);
                    }
                }
                default -> {
                }
            }
        }

        @Override
        public void stop() {
            if (this.phase != 0) {
                AbstractWebBroodMother.this.webGrabCooldown = 100;
                this.cleanup();
            }
        }

        private void tickCast(@Nullable LivingEntity target) {
            if (AbstractWebBroodMother.this.getAttackTicks() == FIRE_TICK
                    && AbstractWebBroodMother.this.webNet == null) {
                this.fireNet(target);
            }
            if (AbstractWebBroodMother.this.getAttackTicks() >= CAST_TICKS) {
                if (AbstractWebBroodMother.this.webNet != null
                        && !AbstractWebBroodMother.this.webNet.isRemoved()
                        && AbstractWebBroodMother.this.webNet.isCaught()) {
                    this.beginPullStart();
                } else {
                    this.phase = 2;
                    AbstractWebBroodMother.this.setWebPhase(PHASE_NONE);
                    AbstractWebBroodMother.this.setAttackType(0);
                    AbstractWebBroodMother.this.setAttackTicks(0);
                }
            }
        }

        private void tickCircle(@Nullable LivingEntity target) {
            if (AbstractWebBroodMother.this.webNet != null
                    && !AbstractWebBroodMother.this.webNet.isRemoved()
                    && AbstractWebBroodMother.this.webNet.isCaught()) {
                this.beginPullStart();
                return;
            }
            if (AbstractWebBroodMother.this.webNetResolved
                    || AbstractWebBroodMother.this.webNet == null
                    || AbstractWebBroodMother.this.webNet.isRemoved()) {
                this.finish(false);
                return;
            }
            if (target == null) {
                this.finish(false);
                return;
            }
            double t = (double) AbstractWebBroodMother.this.circleTick * 0.5D * 0.8D / 10.0D;
            Vec3 movePos = target.position().add(10.0D * Math.cos(t), 0.0D, 10.0D * Math.sin(t));
            AbstractWebBroodMother.this.getNavigation().moveTo(movePos.x, movePos.y, movePos.z, 1.0D);
            MobUtil.instaLook(AbstractWebBroodMother.this, target);
        }

        private void tickPullStart() {
            if (this.checkResolvedOrMiss()) {
                return;
            }
            if (AbstractWebBroodMother.this.getAttackTicks() >= PULL_START_TICKS) {
                this.phase = 4;
                AbstractWebBroodMother.this.setWebPhase(PHASE_PULL_LOOP);
            }
        }

        private void tickPullLoop() {
            this.checkResolvedOrMiss();
        }

        private void tickEnd() {
            ++this.endTicks;
            if (this.endTicks >= PULL_END_TICKS) {
                LivingEntity victim = AbstractWebBroodMother.this.webNetVictim;
                if (victim != null && victim.isAlive()) {
                    if (AbstractWebBroodMother.this.beginWebGrabFollowup(victim)) {
                        this.phase = 7;
                    } else {
                        this.startCharge(victim);
                    }
                } else {
                    this.finish(true);
                }
            }
        }

        private void tickCharge() {
            int ticks = AbstractWebBroodMother.this.getAttackTicks();
            if (ticks > 25 && AbstractWebBroodMother.this.onGround() || ticks > 30) {
                AbstractWebBroodMother.this.setChargeCooldown(100);
                this.finish(true);
            }
        }

        private boolean checkResolvedOrMiss() {
            if (AbstractWebBroodMother.this.webNetResolved) {
                LivingEntity victim = AbstractWebBroodMother.this.webNetVictim;
                if (victim != null && victim.isAlive()) {
                    this.enterEnd();
                } else {
                    this.finish(false);
                }
                return true;
            }
            if (AbstractWebBroodMother.this.webNet == null || AbstractWebBroodMother.this.webNet.isRemoved()) {
                this.finish(false);
                return true;
            }
            return false;
        }

        private void fireNet(@Nullable LivingEntity target) {
            if (target == null) {
                return;
            }
            Vec3 origin = AbstractWebBroodMother.this.getHeadOrigin();
            WebNetEntity net = new WebNetEntity(ModEntityTypes.WEB_NET.get(), AbstractWebBroodMother.this.level());
            net.setPos(origin);
            net.setOwner(AbstractWebBroodMother.this);
            net.setYRot(AbstractWebBroodMother.this.getYRot());
            net.updateAttachPoint(AbstractWebBroodMother.this);
            double dx = target.getX() - origin.x;
            double dy = target.getY() + 1.0D - origin.y;
            double dz = target.getZ() - origin.z;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance > 1.0E-4D) {
                double power = 10.0D * 0.2D;
                net.setAcceleration(dx / distance * power, dy / distance * power, dz / distance * power);
            }
            AbstractWebBroodMother.this.level().addFreshEntity(net);
            AbstractWebBroodMother.this.webNet = net;
            AbstractWebBroodMother.this.playSound(ModSounds.SPIDER_SPIT.get(), 1.0F,
                    0.8F + AbstractWebBroodMother.this.getRandom().nextFloat() * 0.4F);
        }

        private void beginPullStart() {
            this.phase = 3;
            AbstractWebBroodMother.this.setAttackType(WEB_GRAB_ATTACK);
            AbstractWebBroodMother.this.setAttackTicks(0);
            AbstractWebBroodMother.this.setWebPhase(PHASE_PULL_START);
            if (AbstractWebBroodMother.this.webNet != null) {
                AbstractWebBroodMother.this.webNet.startPull();
            }
        }

        private void enterEnd() {
            this.phase = 5;
            this.endTicks = 0;
            AbstractWebBroodMother.this.setWebPhase(PHASE_PULL_END);
        }

        private void startCharge(LivingEntity victim) {
            this.phase = 6;
            AbstractWebBroodMother.this.setWebPhase(PHASE_CHARGE);
            AbstractWebBroodMother.this.setAnimationState(AbstractBroodMother.CHARGE);
            AbstractWebBroodMother.this.setAttackType(AbstractBroodMother.CHARGE_ATTACK);
            AbstractWebBroodMother.this.setAttackTicks(CHARGE_HEAD_START);
            MobUtil.instaLook(AbstractWebBroodMother.this, victim);
            AbstractWebBroodMother.this.getLookControl().setLookAt(victim, 180.0F, 180.0F);
        }

        private void finish(boolean success) {
            AbstractWebBroodMother.this.webGrabCooldown = success ? 200 : 100;
            this.cleanup();
        }

        private void cleanup() {
            this.phase = 0;
            AbstractWebBroodMother.this.setWebPhase(PHASE_NONE);
            AbstractWebBroodMother.this.setAttackType(0);
            AbstractWebBroodMother.this.setAttackTicks(0);
            AbstractWebBroodMother.this.setAnimationState(0);
            AbstractWebBroodMother.this.stopAllAnimation();
            AbstractWebBroodMother.this.stopWebAnimations();
            if (AbstractWebBroodMother.this.webNet != null && !AbstractWebBroodMother.this.webNet.isRemoved()) {
                AbstractWebBroodMother.this.webNet.discard();
            }
            AbstractWebBroodMother.this.webNet = null;
            AbstractWebBroodMother.this.webNetVictim = null;
            AbstractWebBroodMother.this.webNetResolved = false;
            AbstractWebBroodMother.this.onWebGrabCleanup();
        }
    }

    public class WebSpitGoal extends AbstractBroodMother.BroodMotherGoal {

        private static final int FIRE_TICK = 13;
        private static final int END_TICK = 33;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractWebBroodMother.this.getTarget();
            return target != null && target.isAlive()
                    && AbstractWebBroodMother.this.getAttackType() == 0
                    && AbstractWebBroodMother.this.spitCooldown <= 0
                    && !AbstractWebBroodMother.this.isStaying()
                    && AbstractWebBroodMother.this.distanceTo(target) <= 16.0F
                    && AbstractWebBroodMother.this.hasLineOfSight(target)
                    && AbstractWebBroodMother.this.getRandom().nextInt(16) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return AbstractWebBroodMother.this.isAlive()
                    && AbstractWebBroodMother.this.getAttackType() == WEB_SPIT_ATTACK
                    && AbstractWebBroodMother.this.getAttackTicks() <= END_TICK
                    && !(AbstractWebBroodMother.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            AbstractWebBroodMother.this.getNavigation().stop();
            AbstractWebBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            AbstractWebBroodMother.this.setAttackType(WEB_SPIT_ATTACK);
            AbstractWebBroodMother.this.setAttackTicks(0);
            AbstractWebBroodMother.this.setWebPhase(PHASE_SPIT);
            LivingEntity target = AbstractWebBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractWebBroodMother.this, target);
            }
        }

        @Override
        public void tick() {
            AbstractWebBroodMother.this.getNavigation().stop();
            AbstractWebBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            LivingEntity target = AbstractWebBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractWebBroodMother.this, target);
                AbstractWebBroodMother.this.getLookControl().setLookAt(target, 180.0F, 180.0F);
            }
            if (AbstractWebBroodMother.this.getAttackTicks() == FIRE_TICK) {
                AbstractWebBroodMother.this.spitWebVolley();
            }
        }

        @Override
        public void stop() {
            AbstractWebBroodMother.this.setWebPhase(PHASE_NONE);
            AbstractWebBroodMother.this.setAttackType(0);
            AbstractWebBroodMother.this.setAttackTicks(0);
            AbstractWebBroodMother.this.setAnimationState(0);
            AbstractWebBroodMother.this.stopAllAnimation();
            AbstractWebBroodMother.this.stopWebAnimations();
            AbstractWebBroodMother.this.spitCooldown = 200;
        }
    }
}

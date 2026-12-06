package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ai.ModMeleeAttackGoal;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public abstract class AbstractCaveBroodMother extends AbstractBroodMother {

    private int eatCooldown;
    private int dashCooldown;

    public AbstractCaveBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractBroodMother.setCustomAttributes()
                .add(Attributes.MAX_HEALTH, (double) Math.round(AttributesConfig.BroodMotherHealth.get() * 3.0D / 4.0D))
                .add(Attributes.MOVEMENT_SPEED, 0.36D);
    }

    @Override
    public double getPassengersRidingOffset() {
        return 1.50D;
    }

    protected boolean isGroundedOrInFluid() {
        return this.onGround() || this.isInWater() || this.isInLava() || this.isInFluidType();
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), (double) Math.round(AttributesConfig.BroodMotherHealth.get() * 12.0D / 16.0D));
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.BroodMotherArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.BroodMotherDamage.get());
        if (this.getHealth() > this.getMaxHealth()) {
            this.setHealth(this.getMaxHealth());
        }
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(goal -> goal.getClass() == AbstractBroodMother.WebGoal.class
                || goal.getClass() == AbstractBroodMother.SummonSpiders.class
                || goal.getClass() == AbstractBroodMother.CallGoal.class
                || goal.getClass() == AbstractBroodMother.EatGoal.class
                || goal.getClass() == AbstractBroodMother.ChargeGoal.class
                || goal.getClass() == AbstractBroodMother.BackOffGoal.class);
        this.goalSelector.addGoal(0, new CaveCallEatComboGoal());
        this.goalSelector.addGoal(1, new CaveNormalChargeGoal());
        this.goalSelector.addGoal(1, new CaveBackOffGoal());
    }

    @Override
    public void attackGoal() {
        this.goalSelector.addGoal(4, new ModMeleeAttackGoal(this, 1.0D, true) {
            @Override
            public boolean canUse() {
                if (super.canUse()) {
                    PathfinderMob pathfinderMob = this.mob;
                    if (pathfinderMob instanceof AbstractBroodMother broodMother) {
                        return !broodMother.isCircling;
                    }
                }
                return false;
            }

            @Override
            public boolean canContinueToUse() {
                if (super.canContinueToUse()) {
                    PathfinderMob pathfinderMob = this.mob;
                    if (pathfinderMob instanceof AbstractBroodMother broodMother) {
                        return !broodMother.isCircling;
                    }
                }
                return false;
            }

            @Override
            protected void checkAndPerformAttack(LivingEntity livingEntity, double distToEnemySqr) {
                double d0 = this.getAttackReachSqr(livingEntity);
                this.mob.getLookControl().setLookAt(livingEntity, 100.0F, 100.0F);
                if (distToEnemySqr <= d0 && this.isTimeToAttack()) {
                    int i = 0;
                    float angle = 1.6F;
                    double radius = 1.6D;
                    double extraX = this.mob.getX() + 0.64D * Math.sin((double) (-this.mob.getYRot()) * Math.PI / 180.0D) + (double) angle * Math.sin((double) (-this.mob.yHeadRot) * Math.PI / 180.0D) * Math.cos((double) (-this.mob.getXRot()) * Math.PI / 180.0D);
                    double extraZ = this.mob.getZ() + 0.64D * Math.cos((double) (-this.mob.getYRot()) * Math.PI / 180.0D) + (double) angle * Math.cos((double) (-this.mob.yHeadRot) * Math.PI / 180.0D) * Math.cos((double) (-this.mob.getXRot()) * Math.PI / 180.0D);
                    for (LivingEntity target : this.mob.level().getEntitiesOfClass(LivingEntity.class, new AABB(extraX - radius, this.mob.getY(), extraZ - radius, extraX + radius, this.mob.getY() + radius, extraZ + radius))) {
                        if (EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) && !MobUtil.areAllies(this.mob, target) && (this.mob.doHurtTarget(target) || target.isBlocking())) {
                            ++i;
                        }
                    }
                    if (i > 0) {
                        this.mob.swing(InteractionHand.MAIN_HAND);
                        this.mob.playSound(ModSounds.SWING.get(), 2.0F, 0.5F);
                    }
                    this.resetAttackCooldown();
                }
            }

            @Override
            protected double getAttackReachSqr(LivingEntity target) {
                return (double) this.mob.getBbWidth() * 1.25D * (double) this.mob.getBbWidth() * 1.25D + (double) target.getBbWidth();
            }
        });
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.eatCooldown > 0) {
                --this.eatCooldown;
            }
            if (this.dashCooldown > 0) {
                --this.dashCooldown;
            }
        }
    }

    @Override
    public void attackAI() {
        super.attackAI();
        if (!this.level().isClientSide
                && this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK
                && this.getAttackTicks() == 8) {
            float multiplier = 1.5F;
            Vec3 movement = this.getDeltaMovement();
            this.setDeltaMovement(movement.x * multiplier, movement.y * multiplier, movement.z * multiplier);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (target instanceof LivingEntity living) {
            this.clearVenomInvulnerability(living);
        }
        boolean flag = super.doHurtTarget(target);
        if (flag && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(GoetyEffects.ACID_VENOM.get(), this.venomDuration(), this.venomAmplifier()), this);
        }
        return flag;
    }

    protected int venomDuration() {
        return 1200;
    }

    protected int venomAmplifier() {
        return 1;
    }

    protected int eatVenomDuration() {
        return this.level().getDifficulty() == Difficulty.HARD ? 600 : 300;
    }

    protected int eatVenomAmplifier() {
        return 1;
    }

    protected void aimGrabCharge(LivingEntity target) {
        MobUtil.instaLook(this, target);
    }

    @Override
    public void areaAttack() {
        if (this.getAttackTicks() == 10) {
            this.clearVenomInvulnerabilityAround();
        }
        for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(16.0D),
                living -> !MobUtil.areAllies(living, this) && living.isAlive())) {
            double xPower = this.getX() - living.getX();
            double yPower = this.getY() - living.getY();
            double zPower = this.getZ() - living.getZ();
            double distance = Math.sqrt(xPower * xPower + yPower * yPower + zPower * zPower);
            if (this.distanceToSqr(living) >= 5.76D) {
                continue;
            }
            if (!living.hurt(this.getServantAttack(), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE))) {
                continue;
            }
            this.playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 1.0F, 1.0F);
            living.hurtMarked = true;
            if (!living.hasEffect(GoetyEffects.TANGLED.get())) {
                MobUtil.push(living, -xPower / distance * 2.0D, -yPower / distance * 2.0D + 0.5D, -zPower / distance * 2.0D);
            }
        }
    }

    private void clearVenomInvulnerabilityAround() {
        for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(16.0D),
                living -> !MobUtil.areAllies(living, this) && living.isAlive())) {
            this.clearVenomInvulnerability(living);
        }
    }

    private void clearVenomInvulnerability(LivingEntity target) {
        DamageSource last = target.getLastDamageSource();
        if (last != null && last.is(ModDamageSource.VENOM)) {
            target.invulnerableTime = 0;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("EatCool", this.eatCooldown);
        tag.putInt("DashCool", this.dashCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.eatCooldown = tag.getInt("EatCool");
        this.dashCooldown = tag.getInt("DashCool");
    }

    public boolean isGrabbing() {
        return this.getAttackType() == AbstractBroodMother.EAT_ATTACK;
    }

    public boolean isGrabbingPassenger(Entity entity) {
        return this.isGrabbing() && entity == this.getFirstPassenger();
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return this.isGrabbing() ? null : super.getControllingPassenger();
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if (this.isGrabbing() && passenger == this.getFirstPassenger()) {
            Vec3 front = MobUtil.getFrontPos(this, 1.75D);
            moveFunction.accept(passenger, front.x, this.getY(), front.z);
        } else {
            super.positionRider(passenger, moveFunction);
        }
    }

    public class CaveNormalChargeGoal extends AbstractBroodMother.BroodMotherGoal {

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractCaveBroodMother.this.getTarget();
            if (target == null || AbstractCaveBroodMother.this.getChargeCooldown() > 0
                    || AbstractCaveBroodMother.this.isStaying()
                    || !AbstractCaveBroodMother.this.isGroundedOrInFluid()
                    || !AbstractCaveBroodMother.this.hasLineOfSight(target)) {
                return false;
            }
            double distance = AbstractCaveBroodMother.this.distanceTo(target);
            return distance >= 4.0D && distance <= 20.0D;
        }

        @Override
        public boolean canContinueToUse() {
            return (AbstractCaveBroodMother.this.getAttackTicks() <= 25
                    || !AbstractCaveBroodMother.this.onGround() && AbstractCaveBroodMother.this.getAttackTicks() <= 30)
                    && AbstractCaveBroodMother.this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK;
        }

        @Override
        public void start() {
            AbstractCaveBroodMother.this.setAnimationState(AbstractBroodMother.CHARGE);
            AbstractCaveBroodMother.this.setAttackType(AbstractBroodMother.CHARGE_ATTACK);
            LivingEntity target = AbstractCaveBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractCaveBroodMother.this, target);
            }
        }

        @Override
        public void tick() {
            AbstractCaveBroodMother.this.getNavigation().stop();
            AbstractCaveBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
        }

        @Override
        public void stop() {
            AbstractCaveBroodMother.this.setAnimationState(0);
            AbstractCaveBroodMother.this.setAttackTicks(0);
            AbstractCaveBroodMother.this.setAttackType(0);
            AbstractCaveBroodMother.this.setChargeCooldown(100);
        }
    }

    public class CaveBackOffGoal extends Goal {

        private int ticks;
        private boolean animationStarted;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractCaveBroodMother.this.getTarget();
            return target != null
                    && AbstractCaveBroodMother.this.getAttackType() == 0
                    && AbstractCaveBroodMother.this.getBackOffCooldown() <= 0
                    && !AbstractCaveBroodMother.this.isStaying()
                    && AbstractCaveBroodMother.this.isGroundedOrInFluid()
                    && AbstractCaveBroodMother.this.distanceTo(target) <= 10.0D
                    && AbstractCaveBroodMother.this.getRandom().nextInt(16) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return this.ticks <= 30 && AbstractCaveBroodMother.this.getAttackType() == 0;
        }

        @Override
        public void start() {
            this.ticks = 0;
            this.animationStarted = AbstractCaveBroodMother.this.meleeTicks == 0;
            if (this.animationStarted) {
                AbstractCaveBroodMother.this.setAnimationState(AbstractBroodMother.BACK_OFF);
            }
        }

        @Override
        public void tick() {
            ++this.ticks;
            if (this.ticks == 8) {
                Vec3 look = AbstractCaveBroodMother.this.getViewVector(1.0F);
                double x = -look.x * 2.0D;
                double y = -look.y * 0.6D;
                double z = -look.z * 2.0D;
                LivingEntity target = AbstractCaveBroodMother.this.getTarget();
                if (target != null) {
                    double deltaX = AbstractCaveBroodMother.this.getX() - target.getX();
                    double deltaY = AbstractCaveBroodMother.this.getY() - (target.getY() + 1.5D);
                    double deltaZ = AbstractCaveBroodMother.this.getZ() - target.getZ();
                    double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
                    if (distance > 1.0E-4D) {
                        x = deltaX / distance * 2.0D;
                        y = -(deltaY / distance * 0.6D);
                        z = deltaZ / distance * 2.0D;
                    }
                }
                AbstractCaveBroodMother.this.playSound(SoundEvents.PLAYER_ATTACK_STRONG, 2.0F, 0.75F);
                AbstractCaveBroodMother.this.setDeltaMovement(x, y > 0.0D ? y + 0.2D : 0.2D, z);
                AbstractCaveBroodMother.this.hasImpulse = true;
            }
            if (this.ticks >= 10) {
                if (this.ticks == 10) {
                    AbstractCaveBroodMother.this.clearVenomInvulnerabilityAround();
                }
                AbstractCaveBroodMother.this.areaAttack();
            }
        }

        @Override
        public void stop() {
            if (this.animationStarted
                    && AbstractCaveBroodMother.this.getCurrentAnimation() == AbstractCaveBroodMother.this.getAnimationState(AbstractBroodMother.BACK_OFF)) {
                AbstractCaveBroodMother.this.setAnimationState(0);
            }
            AbstractCaveBroodMother.this.setBackOffCooldown(100);
            this.ticks = 0;
            this.animationStarted = false;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    public class CaveCallEatComboGoal extends AbstractBroodMother.BroodMotherGoal {

        private int phaseTicks;
        private int eatTicks;
        private boolean active;
        private LivingEntity grabbed;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractCaveBroodMother.this.getTarget();
            return target != null && target.isAlive()
                    && AbstractCaveBroodMother.this.getAttackType() == 0
                    && AbstractCaveBroodMother.this.eatCooldown <= 0
                    && AbstractCaveBroodMother.this.dashCooldown <= 0
                    && !AbstractCaveBroodMother.this.isStaying()
                    && AbstractCaveBroodMother.this.isGroundedOrInFluid()
                    && AbstractCaveBroodMother.this.hasLineOfSight(target)
                    && AbstractCaveBroodMother.this.distanceTo(target) >= 4.0F
                    && AbstractCaveBroodMother.this.distanceTo(target) <= 20.0F;
        }

        @Override
        public boolean canContinueToUse() {
            return this.active && AbstractCaveBroodMother.this.isAlive();
        }

        @Override
        public void start() {
            this.active = true;
            this.phaseTicks = 0;
            this.eatTicks = 0;
            this.grabbed = null;
            AbstractCaveBroodMother.this.getNavigation().stop();
            AbstractCaveBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            AbstractCaveBroodMother.this.setAnimationState(AbstractBroodMother.CALL);
            AbstractCaveBroodMother.this.setAttackType(AbstractBroodMother.CALL_ATTACK);
            AbstractCaveBroodMother.this.setAttackTicks(0);
            AbstractCaveBroodMother.this.playSound(ModSounds.SPIDER_CALL.get(), AbstractCaveBroodMother.this.getSoundVolume(), AbstractCaveBroodMother.this.getVoicePitch());
            LivingEntity target = AbstractCaveBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractCaveBroodMother.this, target);
            }
        }

        public void tick() {
            AbstractCaveBroodMother.this.getNavigation().stop();
            AbstractCaveBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            int attackType = AbstractCaveBroodMother.this.getAttackType();
            if (attackType == AbstractBroodMother.CALL_ATTACK) {
                LivingEntity target = AbstractCaveBroodMother.this.getTarget();
                if (target != null) {
                    AbstractCaveBroodMother.this.getLookControl().setLookAt(target, 100.0F, 100.0F);
                }
                ++this.phaseTicks;
                if (this.phaseTicks >= 20 && AbstractCaveBroodMother.this.isGroundedOrInFluid()) {
                    this.phaseTicks = 0;
                    if (target != null) {
                        MobUtil.instaLook(AbstractCaveBroodMother.this, target);
                    }
                    AbstractCaveBroodMother.this.setAnimationState(AbstractBroodMother.CHARGE);
                    AbstractCaveBroodMother.this.setAttackType(AbstractBroodMother.CHARGE_ATTACK);
                    AbstractCaveBroodMother.this.setAttackTicks(0);
                }
            } else if (attackType == AbstractBroodMother.CHARGE_ATTACK) {
                LivingEntity target = AbstractCaveBroodMother.this.getTarget();
                if (target != null && AbstractCaveBroodMother.this.getAttackTicks() < 8) {
                    AbstractCaveBroodMother.this.aimGrabCharge(target);
                }
                if (!AbstractCaveBroodMother.this.level().isClientSide) {
                    LivingEntity front = this.findFrontTarget();
                    if (front != null && front.startRiding(AbstractCaveBroodMother.this, true)) {
                        this.grabbed = front;
                        this.eatTicks = 0;
                        AbstractCaveBroodMother.this.setAnimationState(AbstractBroodMother.EAT);
                        AbstractCaveBroodMother.this.setAttackType(AbstractBroodMother.EAT_ATTACK);
                        AbstractCaveBroodMother.this.setAttackTicks(0);
                        AbstractCaveBroodMother.this.playSound(ModSounds.SPIDER_BITE.get(), AbstractCaveBroodMother.this.getSoundVolume(), AbstractCaveBroodMother.this.getVoicePitch());
                    }
                }
                if (AbstractCaveBroodMother.this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK && AbstractCaveBroodMother.this.getAttackTicks() > 30) {
                    this.fail();
                }
            } else if (attackType == AbstractBroodMother.EAT_ATTACK) {
                ++this.eatTicks;
                LivingEntity held = this.grabbed != null ? this.grabbed : this.getHeldTarget();
                if (held != null) {
                    MobUtil.instaLook(AbstractCaveBroodMother.this, held);
                    if (held instanceof Mob mob) {
                        MobUtil.instaLook(mob, AbstractCaveBroodMother.this);
                    }
                }
                if (this.eatTicks % 10 == 0 && !AbstractCaveBroodMother.this.level().isClientSide) {
                    if (held != null && held.isAlive()) {
                        this.eatDamage(held);
                    }
                }
                if (this.eatTicks >= 40) {
                    this.finish();
                }
            }
        }

        @Override
        public void stop() {
            if (this.active) {
                this.releaseGrabbed();
                if (AbstractCaveBroodMother.this.getAttackType() == AbstractBroodMother.EAT_ATTACK) {
                    AbstractCaveBroodMother.this.eatCooldown = 600;
                } else {
                    AbstractCaveBroodMother.this.dashCooldown = 100;
                }
                AbstractCaveBroodMother.this.setAnimationState(0);
                AbstractCaveBroodMother.this.setAttackTicks(0);
                AbstractCaveBroodMother.this.setAttackType(0);
                this.active = false;
            }
        }

        private LivingEntity getHeldTarget() {
            Entity passenger = AbstractCaveBroodMother.this.getFirstPassenger();
            return passenger instanceof LivingEntity living ? living : null;
        }

        private LivingEntity findFrontTarget() {
            double x = AbstractCaveBroodMother.this.getX() + 0.64D * Math.sin(-AbstractCaveBroodMother.this.getYRot() * Math.PI / 180.0D)
                    + 1.6D * Math.sin(-AbstractCaveBroodMother.this.yHeadRot * Math.PI / 180.0D) * Math.cos(-AbstractCaveBroodMother.this.getXRot() * Math.PI / 180.0D);
            double z = AbstractCaveBroodMother.this.getZ() + 0.64D * Math.cos(-AbstractCaveBroodMother.this.getYRot() * Math.PI / 180.0D)
                    + 1.6D * Math.cos(-AbstractCaveBroodMother.this.yHeadRot * Math.PI / 180.0D) * Math.cos(-AbstractCaveBroodMother.this.getXRot() * Math.PI / 180.0D);
            AABB area = new AABB(x - 1.6D, AbstractCaveBroodMother.this.getY(), z - 1.6D, x + 1.6D, AbstractCaveBroodMother.this.getY() + 1.6D, z + 1.6D);
            List<LivingEntity> entities = AbstractCaveBroodMother.this.level().getEntitiesOfClass(LivingEntity.class, area,
                    entity -> entity != AbstractCaveBroodMother.this && entity.isAlive()
                            && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity)
                            && !MobUtil.areAllies(AbstractCaveBroodMother.this, entity)
                            && entity != AbstractCaveBroodMother.this.getVehicle());
            LivingEntity target = AbstractCaveBroodMother.this.getTarget();
            if (target != null && entities.contains(target)) {
                return target;
            }
            return entities.isEmpty() ? null : entities.get(0);
        }

        private void eatDamage(LivingEntity held) {
            AbstractCaveBroodMother.this.clearVenomInvulnerability(held);
            float before = held.getHealth();
            if (held.hurt(AbstractCaveBroodMother.this.getServantAttack(), (float) AbstractCaveBroodMother.this.getAttributeValue(Attributes.ATTACK_DAMAGE))) {
                held.invulnerableTime = 15;
                float damage = before - held.getHealth();
                AbstractCaveBroodMother.this.heal(damage);
                held.addEffect(new MobEffectInstance(GoetyEffects.ACID_VENOM.get(), AbstractCaveBroodMother.this.eatVenomDuration(), AbstractCaveBroodMother.this.eatVenomAmplifier()), AbstractCaveBroodMother.this);
                AbstractCaveBroodMother.this.playSound(ModSounds.SPIDER_BITE.get(), AbstractCaveBroodMother.this.getSoundVolume(),
                        (AbstractCaveBroodMother.this.getRandom().nextFloat() - AbstractCaveBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                AbstractCaveBroodMother.this.playSound(SoundEvents.PLAYER_BURP, AbstractCaveBroodMother.this.getSoundVolume(),
                        (AbstractCaveBroodMother.this.getRandom().nextFloat() - AbstractCaveBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
            }
        }

        private void releaseGrabbed() {
            Entity held = this.grabbed != null ? this.grabbed : AbstractCaveBroodMother.this.getFirstPassenger();
            if (held != null) {
                held.stopRiding();
            }
            this.grabbed = null;
        }

        private void fail() {
            this.releaseGrabbed();
            AbstractCaveBroodMother.this.setAnimationState(0);
            AbstractCaveBroodMother.this.setAttackTicks(0);
            AbstractCaveBroodMother.this.setAttackType(0);
            AbstractCaveBroodMother.this.dashCooldown = 100;
            this.active = false;
        }

        private void finish() {
            this.releaseGrabbed();
            AbstractCaveBroodMother.this.setAnimationState(0);
            AbstractCaveBroodMother.this.setAttackTicks(0);
            AbstractCaveBroodMother.this.setAttackType(0);
            AbstractCaveBroodMother.this.eatCooldown = 600;
            this.active = false;
        }
    }
}

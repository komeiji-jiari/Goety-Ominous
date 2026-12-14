package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.common.entities.ally.spider.SpiderServant;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.projectiles.Lavaball;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.config.SpellConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.qiuyue.goetyominous.common.entities.projectile.CrimsonEggBomb;
import com.qiuyue.goetyominous.common.entities.projectile.SmallMagmaBomb;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public abstract class AbstractBroodMotherFire extends AbstractBroodMother {

    private static final EntityDataAccessor<Integer> BREATH_PHASE =
            SynchedEntityData.defineId(AbstractBroodMotherFire.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> LAVABALL_PHASE =
            SynchedEntityData.defineId(AbstractBroodMotherFire.class, EntityDataSerializers.INT);
    public static final int BREATH_ATTACK = 7;
    private static final int BREATH_PARTICLES_PER_TICK = 20;
    private static final float BREATH_FAN_HALF_ANGLE = 30.0F;
    private static final float BREATH_FAN_VERTICAL_HALF_ANGLE = 10.0F;
    private int breathCooldown;
    private int lavaballCooldown;
    public final AnimationState breathStartAnimationState = new AnimationState();
    public final AnimationState breathLoopAnimationState = new AnimationState();
    public final AnimationState breathEndAnimationState = new AnimationState();
    public final AnimationState lavaballAnimationState = new AnimationState();

    public AbstractBroodMotherFire(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractBroodMother.setCustomAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.BroodMotherHealth.get() * 1.5D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.BroodMotherDamage.get() * 1.25D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.BroodMotherHealth.get() * 1.5D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.BroodMotherArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.BroodMotherDamage.get() * 1.25D);
        if (this.getHealth() > this.getMaxHealth()) {
            this.setHealth(this.getMaxHealth());
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(BREATH_PHASE, 0);
        this.entityData.define(LAVABALL_PHASE, 0);
    }

    @Override
    public boolean ignoreExplosion() {
        return true;
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (BREATH_PHASE.equals(key) && this.level().isClientSide) {
            switch (this.getBreathPhase()) {
                case 1 -> {
                    this.stopAllAnimation();
                    this.breathLoopAnimationState.stop();
                    this.breathEndAnimationState.stop();
                    this.breathStartAnimationState.start(this.tickCount);
                }
                case 2 -> {
                    this.breathStartAnimationState.stop();
                    this.breathEndAnimationState.stop();
                    this.breathLoopAnimationState.start(this.tickCount);
                }
                case 3 -> {
                    this.breathStartAnimationState.stop();
                    this.breathLoopAnimationState.stop();
                    this.breathEndAnimationState.start(this.tickCount);
                }
                default -> {
                    this.breathStartAnimationState.stop();
                    this.breathLoopAnimationState.stop();
                    this.breathEndAnimationState.stop();
                }
            }
        }
        if (LAVABALL_PHASE.equals(key) && this.level().isClientSide) {
            if (this.getLavaballPhase() == 1) {
                this.stopAllAnimation();
                this.lavaballAnimationState.start(this.tickCount);
            } else {
                this.lavaballAnimationState.stop();
            }
        }
        super.onSyncedDataUpdated(key);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BreathCool", this.breathCooldown);
        tag.putInt("LavaballCool", this.lavaballCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.breathCooldown = tag.getInt("BreathCool");
        this.lavaballCooldown = tag.getInt("LavaballCool");
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(goal -> goal.getClass() == AbstractBroodMother.WebGoal.class
                || goal.getClass() == AbstractBroodMother.SummonSpiders.class
                || goal.getClass() == AbstractBroodMother.ChargeGoal.class);
        this.goalSelector.addGoal(0, new FireBreathGoal());
        this.goalSelector.addGoal(1, new FireVolleyGoal());
        this.goalSelector.addGoal(1, new FireChargeGoal());
        this.goalSelector.addGoal(1, new LavaballGoal());
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.breathCooldown > 0) {
                --this.breathCooldown;
            }
            if (this.lavaballCooldown > 0) {
                --this.lavaballCooldown;
            }
        }
        LivingEntity target = this.getTarget();
        if (this.isAlive() && !this.isStaying() && target != null && this.getAttackType() == 0 && this.distanceTo(target) >= 4.0F) {
            this.isCircling = true;
            this.circleTargetFire(target);
            MobUtil.instaLook(this, target);
        } else {
            this.isCircling = false;
        }
    }

    private void circleTargetFire(Entity target) {
        double t = (double) this.circleTick * 0.5D * 0.8D / 10.0D;
        Vec3 movePos = target.position().add(10.0D * Math.cos(t), 0.0D, 10.0D * Math.sin(t));
        this.getNavigation().moveTo(movePos.x, movePos.y, movePos.z, 1.0D);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean flag = super.doHurtTarget(target);
        if (flag && target instanceof LivingEntity living) {
            living.setSecondsOnFire(10);
        }
        return flag;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide && this.isAlive() && this.getBreathPhase() == 2) {
            Vec3 look = this.getViewVector(1.0F).normalize();
            Vec3 origin = this.getFireHeadOrigin();
            for (int i = 0; i < BREATH_PARTICLES_PER_TICK; ++i) {
                double fanRadians = Math.toRadians((this.random.nextFloat() * 2.0F - 1.0F) * BREATH_FAN_HALF_ANGLE);
                double cos = Math.cos(fanRadians);
                double sin = Math.sin(fanRadians);
                double dx = look.x * cos + look.z * sin;
                double dy = look.y;
                double dz = look.z * cos - look.x * sin;
                double spread = 5.0D + this.random.nextDouble() * 2.5D;
                double speed = 0.6D + this.random.nextDouble() * 0.6D;
                dx += this.random.nextGaussian() * 0.0075D * spread;
                dy += this.random.nextGaussian() * 0.0075D * spread;
                dz += this.random.nextGaussian() * 0.0075D * spread;
                this.level().addParticle(ModParticleTypes.SMALL_DRAGON_FLAME.get(), origin.x, origin.y, origin.z,
                        dx * speed, dy * speed, dz * speed);
            }
        }
    }

    private Vec3 getFireHeadOrigin() {
        Vec3 look = this.getViewVector(1.0F).normalize();
        return new Vec3(this.getX() + look.x * 1.6D, this.getY() + 1.75D + look.y * 1.6D, this.getZ() + look.z * 1.6D);
    }

    public int getBreathPhase() {
        return this.entityData.get(BREATH_PHASE);
    }

    public void setBreathPhase(int phase) {
        this.entityData.set(BREATH_PHASE, phase);
    }

    public int getLavaballPhase() {
        return this.entityData.get(LAVABALL_PHASE);
    }

    public void setLavaballPhase(int phase) {
        this.entityData.set(LAVABALL_PHASE, phase);
    }

    private int countOwnedSpiderServants() {
        return this.level().getEntitiesOfClass(SpiderServant.class,
                this.getBoundingBox().inflate(32.0D, 16.0D, 32.0D),
                servant -> servant.isAlive() && servant.getTrueOwner() == this).size();
    }

    protected int fireVolleySpiderCap() {
        return 8;
    }

    protected int fireVolleyBombCount() {
        return 8;
    }

    protected int fireVolleyEggCount() {
        return MobUtil.healthIsHalved(this)
                ? 2 + this.getRandom().nextInt(2)
                : 1 + this.getRandom().nextInt(2);
    }

    protected int fireVolleyCooldown() {
        return 100;
    }

    protected float lavaballExplosionPower() {
        return 1.5F;
    }

    @Override
    public void attackAI() {
        if (!this.isAlive() || this.level().isClientSide) {
            return;
        }
        if (this.getAttackType() == AbstractBroodMother.WEB_ATTACK) {
            if (this.getAttackTicks() == 7 && this.getTarget() != null) {
                this.fireVolley(this.getTarget());
            }
            return;
        }
        super.attackAI();
    }

    private void fireVolley(LivingEntity target) {
        for (int i = 0; i < this.fireVolleyBombCount(); ++i) {
            SmallMagmaBomb bomb = new SmallMagmaBomb(ModEntityTypes.SMALL_MAGMA_BOMB.get(), this.level());
            bomb.setOwner(this);
            bomb.setPos(this.getX(), this.getY() + 1.0D, this.getZ());
            Vec3 motion = target.getDeltaMovement();
            double dx = target.getX() + motion.x - bomb.getX();
            double dy = target.getEyeY() - 1.1D - bomb.getY();
            double dz = target.getZ() + motion.z - bomb.getZ();
            double horizontal = Math.sqrt(dx * dx + dz * dz);
            bomb.setXRot(bomb.getXRot() + 20.0F);
            bomb.shoot(dx, dy + horizontal * 0.2D, dz, 1.5F, 30.0F);
            this.level().addFreshEntity(bomb);
        }
        if (this.countOwnedSpiderServants() < this.fireVolleySpiderCap()) {
            int eggCount = this.fireVolleyEggCount();
            for (int i = 0; i < eggCount; ++i) {
                CrimsonEggBomb egg = new CrimsonEggBomb(ModEntityTypes.CRIMSON_EGG_BOMB.get(), this.level());
                egg.setOwner(this);
                egg.setPos(this.getX(), this.getY() + 1.0D, this.getZ());
                Vec3 motion = target.getDeltaMovement();
                double dx = target.getX() + motion.x - egg.getX();
                double dy = target.getY() + target.getBbHeight() * 0.5D - egg.getY();
                double dz = target.getZ() + motion.z - egg.getZ();
                egg.shoot(dx, dy, dz, 0.75F, 15.0F);
                this.level().addFreshEntity(egg);
            }
        }
        this.playSound(ModSounds.SPIDER_SPIT.get(), 1.0F,
                0.4F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
    }

    private void breatheFan() {
        if (this.level().isClientSide) {
            return;
        }
        Vec3 eye = this.getEyePosition();
        Vec3 look = this.getViewVector(1.0F).normalize();
        AABB area = this.getBoundingBox().expandTowards(look.scale(20.0D)).inflate(20.0D);
        float damage = SpellConfig.FireBreathDamage.get().floatValue();
        for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, area,
                entity -> entity != this && entity.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity)
                        && !MobUtil.areAllies(entity, this))) {
            Vec3 to = living.getEyePosition().subtract(eye);
            double distanceSqr = to.lengthSqr();
            if (distanceSqr > 400.0D || distanceSqr < 1.0E-4D) {
                continue;
            }
            if (!this.hasLineOfSight(living)) {
                continue;
            }
            double distance = Math.sqrt(distanceSqr);
            float yawTo = (float) (Math.atan2(-to.x, to.z) * (180.0D / Math.PI));
            float pitchTo = (float) (-Math.asin(Mth.clamp(to.y / distance, -1.0D, 1.0D)) * (180.0D / Math.PI));
            if (Math.abs(Mth.wrapDegrees(yawTo - this.getYRot())) > BREATH_FAN_HALF_ANGLE) {
                continue;
            }
            if (Math.abs(Mth.wrapDegrees(pitchTo - this.getXRot())) > BREATH_FAN_VERTICAL_HALF_ANGLE) {
                continue;
            }
            if (living.hurt(ModDamageSource.fireBreath(this, this), damage)) {
                living.setSecondsOnFire(5);
            }
        }
    }

    private void fireLavaball(LivingEntity target) {
        Vec3 origin = this.getFireHeadOrigin();
        Vec3 targetPos = target.position()
                .add(0.0D, target.getBbHeight() * 0.5D, 0.0D)
                .add(target.getDeltaMovement());
        Vec3 dir = targetPos.subtract(origin);
        if (dir.lengthSqr() < 1.0E-4D) {
            dir = this.getViewVector(1.0F);
        }
        dir = dir.normalize();
        Lavaball lavaball = new Lavaball(this.level(), origin.x, origin.y, origin.z, dir.x, dir.y, dir.z);
        lavaball.setOwner(this);
        lavaball.setDamage((float) this.getAttributeValue(Attributes.ATTACK_DAMAGE));
        lavaball.setExplosionPower(this.lavaballExplosionPower());
        lavaball.setFiery(1);
        lavaball.setExtraDamage(0.0F);
        this.level().addFreshEntity(lavaball);
        this.playSound(SoundEvents.GHAST_SHOOT, 2.0F, 1.0F);
    }

    public class FireVolleyGoal extends AbstractBroodMother.BroodMotherGoal {

        private boolean extraVolley;
        private int restartTicks;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            return AbstractBroodMotherFire.this.getRandom().nextInt(16) == 0
                    && target != null
                    && AbstractBroodMotherFire.this.hasLineOfSight(target)
                    && AbstractBroodMotherFire.this.getWebCooldown() < 1;
        }

        @Override
        public boolean canContinueToUse() {
            if (this.restartTicks > 0) {
                return true;
            }
            return AbstractBroodMotherFire.this.getAttackTicks() <= 20
                    && AbstractBroodMotherFire.this.getAttackType() == AbstractBroodMother.WEB_ATTACK;
        }

        @Override
        public void start() {
            this.extraVolley = this.shouldChainVolley();
            this.restartTicks = 0;
            AbstractBroodMotherFire.this.setAnimationState(AbstractBroodMother.SHOOT);
            AbstractBroodMotherFire.this.playSound(ModSounds.SPIDER_CALL.get(),
                    AbstractBroodMotherFire.this.getSoundVolume(), AbstractBroodMotherFire.this.getVoicePitch());
            AbstractBroodMotherFire.this.setAttackType(AbstractBroodMother.WEB_ATTACK);
        }

        @Override
        public void tick() {
            AbstractBroodMotherFire.this.getNavigation().stop();
            AbstractBroodMotherFire.this.getMoveControl().strafe(0.0F, 0.0F);
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            if (target != null) {
                AbstractBroodMotherFire.this.getLookControl().setLookAt(target, 100.0F, 100.0F);
            }
            if (this.restartTicks > 0) {
                --this.restartTicks;
                if (this.restartTicks == 0) {
                    AbstractBroodMotherFire.this.setAnimationState(AbstractBroodMother.SHOOT);
                    AbstractBroodMotherFire.this.setAttackType(AbstractBroodMother.WEB_ATTACK);
                    AbstractBroodMotherFire.this.setAttackTicks(0);
                }
                return;
            }
            if (this.extraVolley && AbstractBroodMotherFire.this.getAttackTicks() >= 20) {
                this.extraVolley = false;
                AbstractBroodMotherFire.this.setAnimationState(0);
                AbstractBroodMotherFire.this.setAttackType(0);
                AbstractBroodMotherFire.this.setAttackTicks(0);
                this.restartTicks = 2;
            }
        }

        @Override
        public void stop() {
            this.extraVolley = false;
            this.restartTicks = 0;
            AbstractBroodMotherFire.this.setAnimationState(0);
            AbstractBroodMotherFire.this.setAttackTicks(0);
            AbstractBroodMotherFire.this.setAttackType(0);
            AbstractBroodMotherFire.this.setWebCooldown(AbstractBroodMotherFire.this.fireVolleyCooldown());
        }

        private boolean shouldChainVolley() {
            float ratio = AbstractBroodMotherFire.this.getHealth() / AbstractBroodMotherFire.this.getMaxHealth();
            if (ratio < 0.25F) {
                return true;
            }
            if (ratio < 0.5F) {
                return AbstractBroodMotherFire.this.getRandom().nextFloat() < 0.75F;
            }
            if (ratio < 0.75F) {
                return AbstractBroodMotherFire.this.getRandom().nextFloat() < 0.5F;
            }
            return false;
        }
    }

    public class FireChargeGoal extends AbstractBroodMother.BroodMotherGoal {

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            return target != null
                    && AbstractBroodMotherFire.this.getChargeCooldown() <= 0
                    && !AbstractBroodMotherFire.this.isStaying()
                    && AbstractBroodMotherFire.this.hasLineOfSight(target)
                    && AbstractBroodMotherFire.this.distanceTo(target) < 4.0F;
        }

        @Override
        public boolean canContinueToUse() {
            return (AbstractBroodMotherFire.this.getAttackTicks() <= 25
                    || !AbstractBroodMotherFire.this.onGround() && AbstractBroodMotherFire.this.getAttackTicks() <= 30)
                    && AbstractBroodMotherFire.this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK;
        }

        @Override
        public void start() {
            AbstractBroodMotherFire.this.setAnimationState(AbstractBroodMother.CHARGE);
            AbstractBroodMotherFire.this.setAttackType(AbstractBroodMother.CHARGE_ATTACK);
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractBroodMotherFire.this, target);
            }
        }

        @Override
        public void tick() {
            AbstractBroodMotherFire.this.getNavigation().stop();
            AbstractBroodMotherFire.this.getMoveControl().strafe(0.0F, 0.0F);
        }

        @Override
        public void stop() {
            AbstractBroodMotherFire.this.setAnimationState(0);
            AbstractBroodMotherFire.this.setAttackTicks(0);
            AbstractBroodMotherFire.this.setAttackType(0);
            AbstractBroodMotherFire.this.setChargeCooldown(100);
        }
    }

    public class FireBreathGoal extends AbstractBroodMother.BroodMotherGoal {

        private final int startTicks = 15;
        private final int loopTicks = 120;
        private final int endTicks = 30;
        private int ticks;
        private int phase;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            return target != null && target.isAlive()
                    && AbstractBroodMotherFire.this.getAttackType() == 0
                    && AbstractBroodMotherFire.this.breathCooldown <= 0
                    && !AbstractBroodMotherFire.this.isStaying()
                    && AbstractBroodMotherFire.this.hasLineOfSight(target)
                    && AbstractBroodMotherFire.this.distanceTo(target) <= 20.0F
                    && !(AbstractBroodMotherFire.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean canContinueToUse() {
            return this.phase != 0
                    && AbstractBroodMotherFire.this.isAlive()
                    && !(AbstractBroodMotherFire.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.ticks = 0;
            this.phase = 1;
            AbstractBroodMotherFire.this.getNavigation().stop();
            AbstractBroodMotherFire.this.getMoveControl().strafe(0.0F, 0.0F);
            AbstractBroodMotherFire.this.setAttackType(BREATH_ATTACK);
            AbstractBroodMotherFire.this.setAttackTicks(0);
            AbstractBroodMotherFire.this.setBreathPhase(1);
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractBroodMotherFire.this, target);
            }
        }

        @Override
        public void tick() {
            AbstractBroodMotherFire.this.getNavigation().stop();
            AbstractBroodMotherFire.this.getMoveControl().strafe(0.0F, 0.0F);
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            if (target != null && this.phase != 3) {
                MobUtil.instaLook(AbstractBroodMotherFire.this, target);
                AbstractBroodMotherFire.this.getLookControl().setLookAt(target, 180.0F, 180.0F);
            }
            ++this.ticks;
            if (this.phase == 1) {
                if (this.ticks >= this.startTicks) {
                    this.ticks = 0;
                    this.phase = 2;
                    AbstractBroodMotherFire.this.setBreathPhase(2);
                    AbstractBroodMotherFire.this.playSound(ModSounds.FIRE_BREATH_START.get(), 1.0F,
                            0.8F + AbstractBroodMotherFire.this.getRandom().nextFloat() * 0.4F);
                }
            } else if (this.phase == 2) {
                if (this.ticks % 20 == 0) {
                    AbstractBroodMotherFire.this.playSound(ModSounds.FIRE_BREATH.get(), 1.0F,
                            0.8F + AbstractBroodMotherFire.this.getRandom().nextFloat() * 0.4F);
                }
                AbstractBroodMotherFire.this.breatheFan();
                if (this.ticks >= this.loopTicks) {
                    this.ticks = 0;
                    this.phase = 3;
                    AbstractBroodMotherFire.this.setBreathPhase(3);
                }
            } else if (this.phase == 3) {
                if (this.ticks >= this.endTicks) {
                    this.phase = 0;
                }
            }
        }

        @Override
        public void stop() {
            this.phase = 0;
            this.ticks = 0;
            AbstractBroodMotherFire.this.setAnimationState(0);
            AbstractBroodMotherFire.this.setAttackTicks(0);
            AbstractBroodMotherFire.this.setAttackType(0);
            AbstractBroodMotherFire.this.setBreathPhase(0);
            AbstractBroodMotherFire.this.breathCooldown = MathHelper.secondsToTicks(10);
        }
    }

    public class LavaballGoal extends AbstractBroodMother.BroodMotherGoal {

        private static final int FIRE_TICK = 13;
        private static final int END_TICK = 33;
        private int ticks;
        private boolean fired;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            return target != null && target.isAlive()
                    && AbstractBroodMotherFire.this.getAttackType() == 0
                    && AbstractBroodMotherFire.this.lavaballCooldown <= 0
                    && AbstractBroodMotherFire.this.meleeTicks <= 0
                    && !AbstractBroodMotherFire.this.isStaying()
                    && !(AbstractBroodMotherFire.this.getControllingPassenger() instanceof Player)
                    && AbstractBroodMotherFire.this.distanceTo(target) >= 4.0F
                    && AbstractBroodMotherFire.this.hasLineOfSight(target);
        }

        @Override
        public boolean canContinueToUse() {
            return this.ticks <= END_TICK
                    && AbstractBroodMotherFire.this.isAlive()
                    && !(AbstractBroodMotherFire.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.ticks = 0;
            this.fired = false;
            AbstractBroodMotherFire.this.setLavaballPhase(1);
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractBroodMotherFire.this, target);
            }
        }

        @Override
        public void tick() {
            ++this.ticks;
            LivingEntity target = AbstractBroodMotherFire.this.getTarget();
            if (!this.fired && this.ticks >= FIRE_TICK) {
                this.fired = true;
                if (target != null && target.isAlive() && AbstractBroodMotherFire.this.hasLineOfSight(target)) {
                    AbstractBroodMotherFire.this.fireLavaball(target);
                }
            }
        }

        @Override
        public void stop() {
            AbstractBroodMotherFire.this.setLavaballPhase(0);
            AbstractBroodMotherFire.this.lavaballCooldown = MathHelper.secondsToTicks(3);
            this.ticks = 0;
            this.fired = false;
        }
    }
}

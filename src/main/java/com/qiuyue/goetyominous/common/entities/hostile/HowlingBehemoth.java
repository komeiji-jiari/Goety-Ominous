package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.api.entities.IMonstrosity;
import com.Polarice3.Goety.api.entities.IPoise;
import com.Polarice3.Goety.client.particles.ShockwaveParticleOption;
import com.Polarice3.Goety.client.particles.SphereExplodeParticleOption;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ai.path.LargeMobNavigation;
import com.Polarice3.Goety.common.entities.ai.path.MonstrosityBodyRotControl;
import com.Polarice3.Goety.common.entities.projectiles.RazorWind;
import com.Polarice3.Goety.common.entities.util.CameraShake;
import com.Polarice3.Goety.common.entities.util.MagicLightningTrap;
import com.Polarice3.Goety.common.entities.util.UpdraftBlast;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.Polarice3.Goety.utils.SpellExplosion;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.ForgeEventFactory;

import java.util.EnumSet;

public class HowlingBehemoth extends Monster implements IMonstrosity, IPoise {
    private static final EntityDataAccessor<Integer> ANIM_STATE = SynchedEntityData.defineId(
            HowlingBehemoth.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> PHASE2 = SynchedEntityData.defineId(
            HowlingBehemoth.class, EntityDataSerializers.BOOLEAN);
    public static final String IDLE = "idle";
    public static final String ACTIVATE = "activate";
    public static final String SUMMON = "summon";
    public static final String UPHEAVAL = "upheaval";
    public static final String SMASH = "smash";
    public static final String ATTACK_COMBO = "attack_combo";
    public static final String ATTACK_COMBO_END = "attack_combo_end";
    public static final String ATTACK_SWIPE = "attack_swipe";
    public static final String CHARGE = "charge";
    public static final String CHARGE_LOOP = "charge_loop";
    public static final String CHARGE_PUNCH = "charge_punch";
    public static final String CHARGE_END = "charge_end";
    public static final String SHOCKWAVE = "shockwave";
    public static final String STAGGERED = "staggered";
    public static final String DEATH = "death";
    public static final int UPHEAVAL_COOLDOWN = 240;
    public static final int SMASH_COOLDOWN = 160;
    public static final int CHARGE_COOLDOWN = 120;
    public static final int SHOCKWAVE_COOLDOWN = 340;
    public final AnimationState activateAnimationState = new AnimationState();
    public final AnimationState summonAnimationState = new AnimationState();
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState upheavalAnimationState = new AnimationState();
    public final AnimationState smashAnimationState = new AnimationState();
    public final AnimationState attackComboAnimationState = new AnimationState();
    public final AnimationState attackComboEndAnimationState = new AnimationState();
    public final AnimationState attackSwipeAnimationState = new AnimationState();
    public final AnimationState chargeAnimationState = new AnimationState();
    public final AnimationState chargeLoopAnimationState = new AnimationState();
    public final AnimationState chargePunchAnimationState = new AnimationState();
    public final AnimationState chargeEndAnimationState = new AnimationState();
    public final AnimationState shockwaveAnimationState = new AnimationState();
    public final AnimationState staggeredAnimationState = new AnimationState();
    public final AnimationState deathAnimationState = new AnimationState();
    public int attackTick;
    public int upheavalCool;
    public int smashCool;
    public int chargeCool;
    public int shockwaveCool;
    private boolean chubu;
    private boolean summoned;
    private boolean forceShockwave;
    private int punchThunderStep = -1;
    public int poise = 0;
    public int poiseCool = 0;
    public boolean clientStop;
    public float deathRotation;
    public int deathTime = 0;

    public HowlingBehemoth(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.UNPASSABLE_RAIL, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.LEAVES, 0.0F);
        this.moveControl = new MobUtil.noSpinControl(this);
        this.xpReward = 100;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    protected int decreaseAirSupply(int currentAir) {
        return currentAir;
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDeadOrDying();
    }

    @Override
    public boolean isPushable() {
        return !this.isDeadOrDying();
    }

    @Override
    public int getAmbientSoundInterval() {
        return 120;
    }

    @Override
    protected boolean isAffectedByFluids() {
        return false;
    }

    @Override
    public int getMaxPoise() {
        return 1200;
    }

    @Override
    public int getPoiseRecover() {
        return 10;
    }

    @Override
    public int getPoise() {
        return this.poise;
    }

    @Override
    public void setPoise(int poise) {
        this.poise = poise;
    }

    @Override
    public int getPoiseCoolLength() {
        return MathHelper.secondsToTicks(5);
    }

    @Override
    public int getPoiseCool() {
        return this.poiseCool;
    }

    @Override
    public void setPoiseCool(int cool) {
        this.poiseCool = cool;
    }

    @Override
    protected float getDamageAfterMagicAbsorb(DamageSource damageSource, float damage) {
        damage = super.getDamageAfterMagicAbsorb(damageSource, damage);
        if (damageSource.getEntity() == this) {
            damage = 0.0F;
        }
        if (damageSource.is(ModTags.DamageTypes.SOUL)) {
            damage *= 0.65F;
        }
        if (damageSource.is(DamageTypeTags.IS_FIRE) || damageSource.is(ModTags.DamageTypes.FIRE_ATTACKS)) {
            damage *= 1.5F;
        }
        return damage;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance instance) {
        if (instance.getEffect() == GoetyEffects.SOUL_BURN.get()) {
            return false;
        }
        return super.canBeAffected(instance);
    }

    @Override
    public void handleDamageEvent(DamageSource source) {
        this.invulnerableTime = 20;
        this.hurtTime = this.hurtDuration = 10;
        SoundEvent soundevent = this.getHurtSound(source);
        if (soundevent != null) {
            this.playSound(soundevent, this.getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
        }
        this.hurt(this.damageSources().generic(), 0.0F);
        this.lastDamageSource = source;
        this.lastDamageStamp = this.level().getGameTime();
    }

    public boolean clientStopMoving() {
        if (this.level().isClientSide) {
            return this.clientStop;
        }
        return !this.isCurrentAnimation(IDLE);
    }

    public boolean isCharging() {
        return this.isCurrentAnimation(CHARGE) || this.isCurrentAnimation(CHARGE_LOOP) || this.isCurrentAnimation(CHARGE_PUNCH) || this.isCurrentAnimation(CHARGE_END);
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (!this.isAlive()) {
            return;
        }
        if (this.clientStopMoving() && !this.isCharging()) {
            travelVector = new Vec3(0.0D, travelVector.y, 0.0D);
        }
        super.travel(travelVector);
    }

    public void chargeStun(Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            livingEntity.addEffect(new MobEffectInstance(GoetyEffects.STUNNED.get(), 14, 0, false, false), this);
        }
    }

    private double canHurtRange(DamageSource source) {
        if (source.getEntity() != null) {
            return this.distanceTo(source.getEntity());
        }
        if (source.getSourcePosition() != null) {
            return source.getSourcePosition().distanceTo(this.position());
        }
        return -1.0D;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.canHurtRange(source) > 20.0D && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false;
        }
        boolean flag = super.hurt(source, amount);
        if (flag && !this.shouldStagger()) {
            this.addPoise(source, amount, 25.0F);
        }
        return flag;
    }

    @Override
    protected void actuallyHurt(DamageSource source, float amount) {
        MobUtil.bossHurt(this, source, amount, 25.0F);
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (!this.level().isClientSide && this.deathTime >= 200 && !this.isRemoved()) {
            this.spawnAnim();
            this.remove(Entity.RemovalReason.KILLED);
        }
        this.setYRot(this.deathRotation);
        this.setYBodyRot(this.deathRotation);
    }

    @Override
    public void die(DamageSource source) {
        this.deathRotation = this.getYRot();
        super.die(source);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 600.0D)
                .add(Attributes.ARMOR, 12.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 6.0D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 2.0D)
                .add(Attributes.ATTACK_DAMAGE, 20.0D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new AttackGoal(this, IDLE, STAGGERED, IDLE, 78, 0, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return entity.shouldStagger() && entity.getCurrentAnimation() == currentAttackType;
            }

            @Override
            public void start() {
                super.start();
                entity.playSound(ModSounds.GRAVE_MONSTROSITY_STAGGER_START.get());
            }

            @Override
            public void stop() {
                entity.poise = 0;
                entity.poiseCool = 0;
                super.stop();
            }
        });
        this.goalSelector.addGoal(0, new AttackGoal(this, IDLE, SUMMON, IDLE, 86, 10, 0.0F, 40.0F) {
            @Override
            public boolean canUse() {
                return !entity.summoned && super.canUse();
            }

            @Override
            public void start() {
                super.start();
                entity.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_START.get());
            }

            @Override
            public void stop() {
                super.stop();
                entity.summoned = true;
            }
        });
        this.goalSelector.addGoal(0, new ShockwaveGoal(this));
        this.goalSelector.addGoal(1, new AttackGoal(this, IDLE, SMASH, IDLE, 60, 15, 0.0F, 9.0F) {
            @Override
            public boolean canUse() {
                LivingEntity target = entity.getTarget();
                if (target != null && target.getY() > entity.getY() + 3.0D) {
                    return false;
                }
                return super.canUse() && entity.smashCool <= 0;
            }

            @Override
            public void stop() {
                super.stop();
                entity.smashCool = SMASH_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(1, new AttackGoal(this, IDLE, UPHEAVAL, IDLE, 86, 10, 4.0F, 20.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && entity.upheavalCool <= 0;
            }

            @Override
            public void start() {
                super.start();
                entity.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_START.get());
            }

            @Override
            public void stop() {
                super.stop();
                entity.upheavalCool = UPHEAVAL_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(2, new AttackGoal(this, IDLE, ATTACK_COMBO, ATTACK_COMBO_END, 40, 40, 0.0F, 6.0F) {
            @Override
            public boolean canUse() {
                LivingEntity target = entity.getTarget();
                if (target != null && target.getY() > entity.getY() + 3.0D) {
                    return false;
                }
                return super.canUse();
            }

            @Override
            public void start() {
                super.start();
                entity.playSound(ModSounds.GRAVE_MONSTROSITY_ATTACK_COMBO.get());
            }
        });
        this.goalSelector.addGoal(0, new AttackGoal(this, ATTACK_COMBO_END, ATTACK_COMBO_END, ATTACK_SWIPE, 22, 22, 0.0F, 0.0F) {
            public boolean swipe = false;

            @Override
            public boolean canUse() {
                return entity.getCurrentAnimation() == currentAttackType;
            }

            @Override
            public boolean canContinueToUse() {
                int maxTick = this.attackMaxTick;
                LivingEntity target = entity.getTarget();
                if (target != null && target.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) && entity.distanceTo(target) <= 10.0F) {
                    maxTick = 10;
                    this.swipe = true;
                } else {
                    this.swipe = false;
                }
                return entity.getCurrentAnimation() == attackType && entity.attackTick <= maxTick;
            }

            @Override
            public void stop() {
                LivingEntity target = entity.getTarget();
                if (entity.forceShockwave) {
                    entity.setAnimationState(IDLE);
                    entity.getNavigation().stop();
                    entity.attackTick = 0;
                } else if (!this.swipe) {
                    entity.setAnimationState(IDLE);
                    if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
                        entity.setTarget(null);
                    }
                    entity.getNavigation().stop();
                    if (entity.getTarget() == null) {
                        entity.setAggressive(false);
                    }
                    entity.attackTick = 0;
                } else {
                    super.stop();
                }
            }
        });
        this.goalSelector.addGoal(0, new AttackGoal(this, ATTACK_SWIPE, ATTACK_SWIPE, IDLE, 50, 17, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return entity.getCurrentAnimation() == currentAttackType;
            }
        });
        this.chargeGoals();
        this.goalSelector.addGoal(8, new ChaseGoal(this));
        this.goalSelector.addGoal(9, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public void chargeGoals() {
        this.goalSelector.addGoal(3, new AttackGoal(this, IDLE, CHARGE, CHARGE_LOOP, 24, 10, 4.5F, 40.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && entity.chargeCool <= 0;
            }

            @Override
            public void start() {
                super.start();
                entity.chubu = false;
                entity.playSound(ModSounds.GRAVE_MONSTROSITY_CHARGE_START.get());
            }
        });
        this.goalSelector.addGoal(0, new AttackGoal(this, CHARGE_LOOP, CHARGE_LOOP, CHARGE_PUNCH, 14, 0, 0.0F, 0.0F) {
            public boolean punch = false;

            @Override
            public boolean canUse() {
                return entity.getCurrentAnimation() == currentAttackType;
            }

            @Override
            public boolean canContinueToUse() {
                LivingEntity target = entity.getTarget();
                if (target == null || target.isDeadOrDying() || !EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) || target.distanceTo(entity) > 6.0F) {
                    AABB aabb = new AABB(entity.position(), entity.position()).inflate(6.0);
                    target = entity.level().getNearestEntity(LivingEntity.class,
                            TargetingConditions.forCombat().range(6.0).selector(living -> living != entity && living.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(living) && !MobUtil.areAllies(entity, living)),
                            entity, entity.getX(), entity.getY(), entity.getZ(), aabb);
                    entity.setTarget(target);
                }
                this.punch = target != null && target.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) && entity.distanceTo(target) <= 6.0F;
                if (entity.chubu) {
                    return false;
                }
                return super.canContinueToUse();
            }

            @Override
            public void stop() {
                LivingEntity target = entity.getTarget();
                if (entity.forceShockwave) {
                    entity.setAnimationState(IDLE);
                    entity.getNavigation().stop();
                    entity.attackTick = 0;
                } else if (!this.punch) {
                    entity.setAnimationState(CHARGE_END);
                    if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
                        entity.setTarget(null);
                    }
                    entity.getNavigation().stop();
                    if (entity.getTarget() == null) {
                        entity.setAggressive(false);
                    }
                } else {
                    super.stop();
                }
            }

            @Override
            public void tick() {
                if (entity.onGround()) {
                    Vec3 delta = entity.getDeltaMovement();
                    float f = entity.getYRot() * ((float) Math.PI / 180F);
                    Vec3 v = new Vec3(-Mth.sin(f), delta.y, Mth.cos(f)).scale(1.0D).add(delta.scale(0.5D));
                    entity.setDeltaMovement(v.x, delta.y, v.z);
                }
            }
        });
        this.goalSelector.addGoal(0, new AttackGoal(this, CHARGE_PUNCH, CHARGE_PUNCH, IDLE, 87, 29, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return entity.getCurrentAnimation() == currentAttackType;
            }

            @Override
            public void start() {
                super.start();
                entity.playSound(ModSounds.GRAVE_MONSTROSITY_CHARGE_END.get());
            }

            @Override
            public void stop() {
                super.stop();
                entity.chargeCool = CHARGE_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(0, new AttackGoal(this, CHARGE_END, CHARGE_END, IDLE, 4, 0, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return entity.getCurrentAnimation() == currentAttackType;
            }

            @Override
            public void stop() {
                super.stop();
                entity.chargeCool = CHARGE_COOLDOWN;
            }
        });
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANIM_STATE, 0);
        this.entityData.define(PHASE2, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("Phase2", this.isPhase2());
        compound.putInt("UpheavalCool", this.upheavalCool);
        compound.putInt("SmashCool", this.smashCool);
        compound.putInt("ChargeCool", this.chargeCool);
        compound.putInt("ShockwaveCool", this.shockwaveCool);
        this.savePoiseData(compound);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.getBoolean("Phase2")) {
            this.entityData.set(PHASE2, true);
        }
        if (compound.contains("UpheavalCool")) {
            this.upheavalCool = compound.getInt("UpheavalCool");
        }
        if (compound.contains("SmashCool")) {
            this.smashCool = compound.getInt("SmashCool");
        }
        if (compound.contains("ChargeCool")) {
            this.chargeCool = compound.getInt("ChargeCool");
        }
        if (compound.contains("ShockwaveCool")) {
            this.shockwaveCool = compound.getInt("ShockwaveCool");
        }
        this.readPoiseData(compound);
    }

    public boolean isPhase2() {
        return this.entityData.get(PHASE2);
    }

    private void enterPhase2() {
        this.entityData.set(PHASE2, true);
        this.forceShockwave = true;
        this.setAnimationState(IDLE);
        this.attackTick = 0;
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && this.isAlive() && !this.isPhase2() && this.getHealth() <= this.getMaxHealth() / 2.0F) {
            this.enterPhase2();
        }
        super.tick();
        if (this.isDeadOrDying()) {
            if (!this.isCurrentAnimation(DEATH)) {
                this.setAnimationState(DEATH);
            }
            this.setYRot(this.deathRotation);
            this.setYBodyRot(this.deathRotation);
            return;
        }
        if (this.level().isClientSide) {
            this.idleAnimationState.animateWhen(this.isCurrentAnimation(IDLE) && !this.walkAnimation.isMoving(), this.tickCount);
            return;
        }
        if (this.isAlive()) {
            if (this.getTarget() == null && !this.isAttacking()) {
                this.summoned = false;
            }
            if (!this.isAttacking()) {
                if (!this.isCurrentAnimation(IDLE)) {
                    this.setAnimationState(IDLE);
                }
            }
            if (this.isAttacking()) {
                ++this.attackTick;
            } else {
                this.attackTick = 0;
            }
            this.level().broadcastEntityEvent(this, (byte) (this.isAttacking() ? 6 : 7));
            if (this.upheavalCool > 0) {
                --this.upheavalCool;
            }
            if (this.smashCool > 0) {
                --this.smashCool;
            }
            if (this.chargeCool > 0) {
                --this.chargeCool;
            }
            if (this.shockwaveCool > 0) {
                --this.shockwaveCool;
            }
            if (!this.isCurrentAnimation(STAGGERED)) {
                this.poiseTick();
            }
            if (MobsConfig.MonstrosityLeafBreak.get() && ForgeEventFactory.getMobGriefingEvent(this.level(), this)) {
                AABB aabb = this.getBoundingBox().inflate(0.2D);
                for (BlockPos pos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
                    BlockState state = this.level().getBlockState(pos);
                    if (state.getBlock() instanceof LeavesBlock || state.is(ModTags.Blocks.MONSTROSITY_BREAKS)) {
                        this.level().destroyBlock(pos, true, this);
                    }
                }
            }
            if (this.punchThunderStep >= 0) {
                if (this.punchThunderStep < 10) {
                    ++this.punchThunderStep;
                    this.spawnPunchThunderTrap(this.punchThunderStep, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.75F);
                } else {
                    this.punchThunderStep = -1;
                }
            }
            this.attackAI();
        }
    }

    public void attackAI() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        float comboDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        float swipeDamage = comboDamage * 1.5F;
        float chargeDamage = comboDamage * 2.0F;
        float chargeEndDamage = comboDamage * 3.0F;
        float trapDamage = comboDamage * 0.75F;
        float smashDamage = comboDamage;
        float hpMultiply = 0.05F;
        DamageSource damageSource = this.damageSources().mobAttack(this);
        if (this.isCurrentAnimation(STAGGERED)) {
            this.getNavigation().stop();
            this.getMoveControl().strafe(0.0F, 0.0F);
            if (this.attackTick == 52) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_STAGGER_END.get());
            }
        }
        if (this.isCurrentAnimation(SUMMON)) {
            if (this.attackTick == 27) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON.get());
                CameraShake.cameraShake(this.level(), this.position(), 25.0F, 0.3F, 0, 20);
            }
            if (this.attackTick == 55) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_END.get());
            }
        }
        if (this.isCurrentAnimation(SMASH)) {
            if (this.attackTick == 24 && !this.isPhase2()) {
                Vec3 center = this.position().add(MobUtil.calculateViewVector(0.0F, this.getYRot()).scale(2.5D));
                for (int i = 0; i < 8; i++) {
                    double angle = Math.PI * 2.0D / 8 * i;
                    this.spawnUpdraft(center.x + Math.cos(angle) * 5.0D, this.getY(), center.z + Math.sin(angle) * 5.0D, trapDamage, 1.0F);
                }
            }
            if (this.attackTick == 44) {
                Vec3 center = this.position().add(MobUtil.calculateViewVector(0.0F, this.getYRot()).scale(2.5D));
                this.playSound(ModSounds.REDSTONE_MONSTROSITY_SMASH.get(), 2.5F, 0.5F);
                CameraShake.cameraShake(this.level(), center, 25.0F, 0.3F, 0, 20);
                if (this.isPhase2()) {
                    this.playSound(ModSounds.THUNDER_STRIKE_FAST.get(), 2.0F, 0.8F);
                    this.doShockBurst(serverLevel, center, 5.0F, smashDamage);
                    for (int i = 0; i < 8; i++) {
                        double angle = Math.PI * 2.0D / 8 * i;
                        double x = center.x + Math.cos(angle) * 5.0D;
                        double z = center.z + Math.sin(angle) * 5.0D;
                        this.spawnTrap(x, this.getY(), z, trapDamage, 1.5F, 40);
                    }
                }
            }
        }
        if (this.isCurrentAnimation(UPHEAVAL)) {
            if (this.attackTick == 27) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON.get());
                CameraShake.cameraShake(this.level(), this.position(), 25.0F, 0.3F, 0, 20);
            }
            if (this.attackTick == 27 || this.attackTick == 33 || this.attackTick == 39) {
                int wave = this.attackTick == 27 ? 0 : (this.attackTick == 33 ? 1 : 2);
                double dist = 5.0D + wave * 4.0D;
                Vec3 forward = MobUtil.calculateViewVector(0.0F, this.getYRot());
                Vec3 side = MobUtil.calculateViewVector(0.0F, this.getYRot() + 90.0F);
                for (int i = -1; i <= 1; i++) {
                    Vec3 pos = this.position().add(forward.scale(dist)).add(side.scale(i * 3.0D));
                    if (this.isPhase2()) {
                        this.spawnTrap(pos.x, this.getY(), pos.z, trapDamage, 1.5F, 40);
                    } else {
                        this.spawnUpdraft(pos.x, this.getY(), pos.z, trapDamage, 1.0F);
                    }
                }
                if (this.isPhase2()) {
                    CameraShake.cameraShake(this.level(), this.position(), 20.0F, 0.3F, 0, 15);
                    this.playSound(ModSounds.THUNDER_STRIKE_FAST.get(), 2.0F, 0.8F);
                }
            }
            if (this.attackTick == 55) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_END.get());
            }
        }
        if (this.isCurrentAnimation(ATTACK_COMBO)) {
            if (this.attackTick == 14 || this.attackTick == 35) {
                MobUtil.mcd2Dash(this, 50.0F);
            }
            if (this.attackTick == 18 || this.attackTick == 37) {
                MobUtil.meleeConeAttack(this, 7.2F, 90.0F, 3.0F, comboDamage, hpMultiply, 100, damageSource, 1000.0F, 20.0F, this::onMeleeHit);
            }
            if (this.attackTick == 29) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_ATTACK_COMBO_END.get());
            }
        }
        if (this.isCurrentAnimation(ATTACK_SWIPE)) {
            if (this.attackTick == 2) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_ATTACK_SWIPE.get());
            }
            if (this.attackTick == 22) {
                MobUtil.mcd2Dash(this, 50.0F);
            }
            if (this.attackTick == 23) {
                MobUtil.meleeConeAttack(this, 9.6F, 60.0F, 3.0F, swipeDamage, hpMultiply, 100, damageSource, 1600.0F, 30.0F, this::onMeleeHit);
                if (this.isPhase2()) {
                    this.doSwipeThunder(trapDamage);
                }
            }
        }
        if (this.isCurrentAnimation(CHARGE_LOOP)) {
            if (this.horizontalCollision) {
                this.chubu = true;
            }
            for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(1.5), target -> target != this && target.isAlive() && target.isAttackable() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target))) {
                if (MobUtil.areAllies(this, target)) {
                    continue;
                }
                boolean blocked = target.isDamageSourceBlocked(damageSource);
                if (target.hurt(damageSource, chargeDamage + target.getMaxHealth() * hpMultiply)) {
                    MobUtil.mcd2Knockback(this, target, 4000.0F, 20.0F);
                    if (target.isAlive()) {
                        this.chargeStun(target);
                    }
                }
                if (blocked) {
                    MobUtil.disableShield(target, 100);
                }
            }
        }
        if (this.isCurrentAnimation(CHARGE_PUNCH)) {
            if (this.attackTick == 45) {
                MobUtil.mcd2Dash(this, 250.0F);
            }
            if (this.attackTick == 48) {
                MobUtil.meleeConeAttack(this, 7.2F, 90.0F, 5.4F, chargeEndDamage, hpMultiply, 100, damageSource, 2000.0F, 35.0F, this::onMeleeHit);
                if (this.isPhase2()) {
                    this.doPunchThunder(trapDamage);
                } else {
                    this.doPunchWind(chargeEndDamage);
                }
            }
        }
        if (this.isCurrentAnimation(SHOCKWAVE)) {
            if (this.attackTick == 1) {
                this.playSound(ModSounds.THUNDER_STRIKE_EPIC.get(), 2.0F, 1.0F);
            }
            if (this.attackTick == 65 || this.attackTick == 71 || this.attackTick == 76) {
                int ring = this.attackTick == 65 ? 0 : (this.attackTick == 71 ? 1 : 2);
                float radius = 4.0F + ring * 4.0F;
                int count = 8 + ring * 4;
                for (int i = 0; i < count; i++) {
                    double angle = Math.PI * 2.0D / count * i;
                    double x = this.getX() + Math.cos(angle) * radius;
                    double z = this.getZ() + Math.sin(angle) * radius;
                    this.spawnTrap(x, this.getY(), z, trapDamage, 1.5F, 40);
                }
                CameraShake.cameraShake(this.level(), this.position(), radius + 10.0F, 0.3F, 0, 15);
                this.playSound(ModSounds.THUNDER_STRIKE_FAST.get(), 2.0F, 0.8F);
            }
        }
    }

    private void doShockBurst(ServerLevel serverLevel, Vec3 center, float radius, float damage) {
        ColorUtil color = new ColorUtil(16709015);
        serverLevel.sendParticles(new ShockwaveParticleOption(color.red(), color.green(), color.blue()),
                center.x, center.y + 0.5D, center.z, 0, 0.0D, 0.0D, 0.0D, 0.0D);
        serverLevel.sendParticles(new SphereExplodeParticleOption(color.red(), color.green(), color.blue(), radius, 1),
                center.x, center.y + 0.5D, center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        new SpellExplosion(serverLevel, this, ModDamageSource.directShock(this), center.x, center.y, center.z, radius, damage) {
            @Override
            public void explodeHurt(Entity target, DamageSource damageSource, double x, double y, double z, double seen, float actualDamage) {
                super.explodeHurt(target, damageSource, x, y, z, seen, actualDamage);
                if (target instanceof LivingEntity living) {
                    applySpasms(living);
                }
            }
        };
        serverLevel.playSound(null, center.x, center.y, center.z, ModSounds.REDSTONE_EXPLODE.get(), this.getSoundSource(), 2.0F, 1.0F);
    }

    private void doSwipeThunder(float trapDamage) {
        for (int ring = 0; ring < 2; ring++) {
            double dist = ring == 0 ? 6.0D : 10.0D;
            for (int i = -2; i <= 2; i++) {
                Vec3 dir = MobUtil.calculateViewVector(0.0F, this.getYRot() + i * 20.0F);
                Vec3 pos = this.position().add(dir.scale(dist));
                this.spawnTrap(pos.x, this.getY(), pos.z, trapDamage, 1.5F, 40);
            }
        }
    }

    private void doPunchWind(float chargeEndDamage) {
        RazorWind razorWind = new RazorWind(this.level(), this);
        razorWind.setPos(this.getEyePosition());
        razorWind.slash(this.getLookAngle(), 2.0D);
        razorWind.setRadius(1.3F);
        razorWind.setMaxRadius(razorWind.getMaxRadius() + 1.0F);
        razorWind.setDamage(chargeEndDamage * 0.5F);
        razorWind.setMaxLifeSpan(40);
        this.level().addFreshEntity(razorWind);
        this.playSound(ModSounds.WIND.get(), 2.0F, 1.5F);
    }

    private void doPunchThunder(float trapDamage) {
        this.punchThunderStep = 0;
        this.spawnPunchThunderTrap(0, trapDamage);
    }

    private void spawnPunchThunderTrap(int step, float trapDamage) {
        LivingEntity target = this.getTarget();
        Vec3 dir;
        if (target != null) {
            double dx = target.getX() - this.getX();
            double dz = target.getZ() - this.getZ();
            double len = Math.sqrt(dx * dx + dz * dz);
            dir = len > 1.0E-3 ? new Vec3(dx / len, 0.0D, dz / len) : MobUtil.calculateViewVector(0.0F, this.getYRot());
        } else {
            dir = MobUtil.calculateViewVector(0.0F, this.getYRot());
        }
        Vec3 pos = this.position().add(dir.scale(4.0D + step * 2.0D));
        this.spawnTrap(pos.x, this.getY(), pos.z, trapDamage, 1.5F, 40);
    }

    private void spawnTrap(double x, double y, double z, float damage, float radius, int duration) {
        MagicLightningTrap trap = new MagicLightningTrap(this.level(), x, y, z);
        trap.setOwner(this);
        trap.setDamage(damage);
        trap.setRadius(radius);
        trap.setDuration(duration);
        this.level().addFreshEntity(trap);
    }

    private void spawnUpdraft(double x, double y, double z, float damage, float areaOfEffect) {
        UpdraftBlast blast = new UpdraftBlast(this.level(), x, y, z);
        blast.setOwner(this);
        blast.setDamage(damage);
        blast.setAreaOfEffect(areaOfEffect);
        this.level().addFreshEntity(blast);
    }

    public void onMeleeHit(LivingEntity entity) {
        entity.invulnerableTime = 10;
    }

    public void applySpasms(LivingEntity entity) {
        if (this.random.nextFloat() < 0.25F) {
            entity.addEffect(new MobEffectInstance(GoetyEffects.SPASMS.get(), 100));
        }
    }

    public void setAnimationState(String animation) {
        this.entityData.set(ANIM_STATE, this.getAnimationState(animation));
    }

    public void setAnimationState(int id) {
        this.entityData.set(ANIM_STATE, id);
    }

    public int getAnimationState(String animation) {
        if (IDLE.equals(animation)) {
            return 0;
        }
        if (ACTIVATE.equals(animation)) {
            return 1;
        }
        if (SUMMON.equals(animation)) {
            return 10;
        }
        if (UPHEAVAL.equals(animation)) {
            return 2;
        }
        if (SMASH.equals(animation)) {
            return 14;
        }
        if (ATTACK_COMBO.equals(animation)) {
            return 3;
        }
        if (ATTACK_COMBO_END.equals(animation)) {
            return 4;
        }
        if (ATTACK_SWIPE.equals(animation)) {
            return 5;
        }
        if (CHARGE.equals(animation)) {
            return 6;
        }
        if (CHARGE_LOOP.equals(animation)) {
            return 7;
        }
        if (CHARGE_PUNCH.equals(animation)) {
            return 8;
        }
        if (CHARGE_END.equals(animation)) {
            return 9;
        }
        if (SHOCKWAVE.equals(animation)) {
            return 11;
        }
        if (STAGGERED.equals(animation)) {
            return 12;
        }
        if (DEATH.equals(animation)) {
            return 13;
        }
        return 0;
    }

    public int getCurrentAnimation() {
        return this.entityData.get(ANIM_STATE);
    }

    public boolean isCurrentAnimation(String animation) {
        return this.getCurrentAnimation() == this.getAnimationState(animation);
    }

    public boolean isAttacking() {
        return !this.isCurrentAnimation(IDLE) && !this.isDeadOrDying();
    }

    public boolean canAnimateMove() {
        return this.isCurrentAnimation(IDLE);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        super.onSyncedDataUpdated(accessor);
        if (ANIM_STATE.equals(accessor) && this.level().isClientSide) {
            switch (this.entityData.get(ANIM_STATE)) {
                case 0 -> {
                    if (!this.walkAnimation.isMoving()) {
                        this.idleAnimationState.startIfStopped(this.tickCount);
                    }
                    this.stopMostAnimation(this.idleAnimationState);
                }
                case 1 -> {
                    this.activateAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.activateAnimationState);
                }
                case 2 -> {
                    this.upheavalAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.upheavalAnimationState);
                }
                case 3 -> {
                    this.attackComboAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.attackComboAnimationState);
                }
                case 4 -> {
                    this.attackComboEndAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.attackComboEndAnimationState);
                }
                case 5 -> {
                    this.attackSwipeAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.attackSwipeAnimationState);
                }
                case 6 -> {
                    this.chargeAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargeAnimationState);
                }
                case 7 -> {
                    this.chargeLoopAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargeLoopAnimationState);
                }
                case 8 -> {
                    this.chargePunchAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargePunchAnimationState);
                }
                case 9 -> {
                    this.chargeEndAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargeEndAnimationState);
                }
                case 10 -> {
                    this.summonAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.summonAnimationState);
                }
                case 11 -> {
                    this.shockwaveAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.shockwaveAnimationState);
                }
                case 12 -> {
                    this.staggeredAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.staggeredAnimationState);
                }
                case 13 -> {
                    this.deathAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.deathAnimationState);
                }
                case 14 -> {
                    this.smashAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.smashAnimationState);
                }
            }
        }
    }

    private void stopMostAnimation(AnimationState active) {
        AnimationState[] states = new AnimationState[]{
                this.activateAnimationState, this.summonAnimationState, this.idleAnimationState, this.upheavalAnimationState,
                this.attackComboAnimationState, this.attackComboEndAnimationState, this.attackSwipeAnimationState,
                this.chargeAnimationState, this.chargeLoopAnimationState, this.chargePunchAnimationState,
                this.chargeEndAnimationState, this.shockwaveAnimationState,
                this.staggeredAnimationState, this.deathAnimationState, this.smashAnimationState
        };
        for (AnimationState state : states) {
            if (state != active) {
                state.stop();
            }
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 6) {
            this.clientStop = true;
        } else if (id == 7) {
            this.clientStop = false;
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public void playSound(SoundEvent sound) {
        if (!this.isSilent()) {
            this.playSound(sound, this.getSoundVolume(), this.getVoicePitch());
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.GRAVE_MONSTROSITY_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.GRAVE_MONSTROSITY_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.GRAVE_MONSTROSITY_DEATH.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(ModSounds.GRAVE_MONSTROSITY_STEP.get(), 2.0F, 1.0F);
        CameraShake.cameraShake(this.level(), this.position(), 20.0F, 0.03F, 0, 20);
    }

    @Override
    protected float getSoundVolume() {
        return 3.0F;
    }

    @Override
    protected float nextStep() {
        return this.moveDist + 1.0F;
    }

    @Override
    protected BodyRotationControl createBodyControl() {
        return new MonstrosityBodyRotControl(this);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new LargeMobNavigation(this, level);
    }

    public static class ShockwaveGoal extends AttackGoal {
        public ShockwaveGoal(HowlingBehemoth entity) {
            super(entity, IDLE, SHOCKWAVE, IDLE, 77, 40, 0.0F, 40.0F);
        }

        @Override
        public boolean canUse() {
            if (entity.getCurrentAnimation() == attackType) {
                return true;
            }
            if (!entity.isPhase2()) {
                return false;
            }
            if (entity.forceShockwave) {
                return true;
            }
            return super.canUse() && entity.shockwaveCool <= 0;
        }

        @Override
        public void start() {
            super.start();
            entity.forceShockwave = false;
        }

        @Override
        public void stop() {
            super.stop();
            entity.shockwaveCool = SHOCKWAVE_COOLDOWN;
        }
    }

    public static class ChaseGoal extends Goal {
        public final HowlingBehemoth monstrosity;
        public Path path;
        public double pathedTargetX;
        public double pathedTargetY;
        public double pathedTargetZ;
        public int ticksUntilNextPathRecalculation;
        public int ticksUntilNextAttack;
        public long lastCanUseCheck;
        public int failedPathFindingPenalty = 0;
        public boolean canPenalize = false;

        public ChaseGoal(HowlingBehemoth monstrosity) {
            this.monstrosity = monstrosity;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            long i = this.monstrosity.level().getGameTime();
            if (i - this.lastCanUseCheck < 20L) {
                return false;
            }
            this.lastCanUseCheck = i;
            LivingEntity livingentity = this.monstrosity.getTarget();
            if (livingentity == null) {
                return false;
            }
            if (!livingentity.isAlive()) {
                return false;
            }
            if (this.canPenalize) {
                if (--this.ticksUntilNextPathRecalculation <= 0) {
                    this.path = this.monstrosity.getNavigation().createPath(livingentity, 0);
                    this.ticksUntilNextPathRecalculation = 4 + this.monstrosity.getRandom().nextInt(7);
                    return this.path != null;
                }
                return true;
            }
            this.path = this.monstrosity.getNavigation().createPath(livingentity, 0);
            if (this.path != null) {
                return true;
            }
            return this.getAttackReachSqr(livingentity) >= this.monstrosity.distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ());
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity livingentity = this.monstrosity.getTarget();
            if (livingentity == null) {
                return false;
            }
            if (!livingentity.isAlive()) {
                return false;
            }
            if (!this.monstrosity.isWithinRestriction(livingentity.blockPosition())) {
                return false;
            }
            return EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(livingentity);
        }

        @Override
        public void start() {
            this.monstrosity.getNavigation().moveTo(this.path, 1.0D);
            this.monstrosity.setAggressive(true);
            this.ticksUntilNextPathRecalculation = 0;
            this.ticksUntilNextAttack = 0;
        }

        @Override
        public void stop() {
            LivingEntity livingentity = this.monstrosity.getTarget();
            if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(livingentity)) {
                this.monstrosity.setTarget(null);
            }
            this.monstrosity.setAggressive(false);
            this.monstrosity.getNavigation().stop();
        }

        @Override
        public void tick() {
            LivingEntity livingentity = this.monstrosity.getTarget();
            if (livingentity != null) {
                this.monstrosity.getLookControl().setLookAt(livingentity, 30.0F, 30.0F);
                double d0 = this.monstrosity.getPerceivedTargetDistanceSquareForMeleeAttack(livingentity);
                this.ticksUntilNextPathRecalculation = Math.max(this.ticksUntilNextPathRecalculation - 1, 0);
                if (this.monstrosity.getSensing().hasLineOfSight(livingentity) && this.ticksUntilNextPathRecalculation <= 0 && (this.pathedTargetX == 0.0D && this.pathedTargetY == 0.0D && this.pathedTargetZ == 0.0D || livingentity.distanceToSqr(this.pathedTargetX, this.pathedTargetY, this.pathedTargetZ) >= 1.0D || this.monstrosity.getRandom().nextFloat() < 0.05F)) {
                    this.pathedTargetX = livingentity.getX();
                    this.pathedTargetY = livingentity.getY();
                    this.pathedTargetZ = livingentity.getZ();
                    this.ticksUntilNextPathRecalculation = 4 + this.monstrosity.getRandom().nextInt(7);
                    if (this.canPenalize) {
                        Node finalPathPoint;
                        this.ticksUntilNextPathRecalculation += this.failedPathFindingPenalty;
                        this.failedPathFindingPenalty = this.monstrosity.getNavigation().getPath() != null ? ((finalPathPoint = this.monstrosity.getNavigation().getPath().getEndNode()) != null && livingentity.distanceToSqr(finalPathPoint.x, finalPathPoint.y, finalPathPoint.z) < 1.0D ? 0 : (this.failedPathFindingPenalty += 10)) : (this.failedPathFindingPenalty += 10);
                    }
                    if (d0 > 1024.0D) {
                        this.ticksUntilNextPathRecalculation += 10;
                    } else if (d0 > 256.0D) {
                        this.ticksUntilNextPathRecalculation += 5;
                    }
                    if (!this.monstrosity.getNavigation().moveTo(livingentity, 1.0D)) {
                        this.ticksUntilNextPathRecalculation += 15;
                    }
                    this.ticksUntilNextPathRecalculation = this.adjustedTickDelay(this.ticksUntilNextPathRecalculation);
                }
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        protected double getAttackReachSqr(LivingEntity target) {
            return this.monstrosity.getBbWidth() * 2.0F * this.monstrosity.getBbWidth() * 2.0F + target.getBbWidth();
        }
    }

    public static class AttackGoal extends Goal {
        protected final HowlingBehemoth entity;
        protected final int currentAttackType;
        protected final int attackType;
        protected final int attackEndType;
        protected final int attackMaxTick;
        protected final int attackSeeTick;
        protected final float attackOuterRange;
        protected final float attackRange;

        public AttackGoal(HowlingBehemoth entity, int currentAttackType, int attackType, int attackEndType, int attackMaxTick, int attackSeeTick, float attackOuterRange, float attackRange) {
            this.entity = entity;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
            this.currentAttackType = currentAttackType;
            this.attackType = attackType;
            this.attackEndType = attackEndType;
            this.attackMaxTick = attackMaxTick;
            this.attackSeeTick = attackSeeTick;
            this.attackOuterRange = attackOuterRange;
            this.attackRange = attackRange;
        }

        public AttackGoal(HowlingBehemoth entity, String currentAttackType, String attackType, String attackEndType, int attackMaxTick, int attackSeeTick, float attackOuterRange, float attackRange) {
            this(entity, entity.getAnimationState(currentAttackType), entity.getAnimationState(attackType), entity.getAnimationState(attackEndType), attackMaxTick, attackSeeTick, attackOuterRange, attackRange);
        }

        @Override
        public boolean canUse() {
            LivingEntity target = this.entity.getTarget();
            return target != null && target.isAlive() && (this.attackRange <= 0.0F || this.entity.distanceTo(target) < this.attackRange) && (this.attackOuterRange <= 0.0F || this.entity.distanceTo(target) >= this.attackOuterRange) && this.entity.getCurrentAnimation() == this.currentAttackType;
        }

        @Override
        public boolean canContinueToUse() {
            return this.entity.getCurrentAnimation() == this.attackType && this.entity.attackTick <= this.attackMaxTick;
        }

        @Override
        public void start() {
            this.entity.setAnimationState(this.attackType);
            this.entity.getNavigation().stop();
        }

        @Override
        public void stop() {
            this.entity.setAnimationState(this.entity.forceShockwave ? this.entity.getAnimationState(IDLE) : this.attackEndType);
            LivingEntity target = this.entity.getTarget();
            if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
                this.entity.setTarget(null);
            }
            this.entity.getNavigation().stop();
            if (this.entity.getTarget() == null) {
                this.entity.setAggressive(false);
            }
            this.entity.attackTick = 0;
        }

        @Override
        public void tick() {
            LivingEntity target = this.entity.getTarget();
            if (this.entity.attackTick < this.attackSeeTick && target != null) {
                MobUtil.instaLook(this.entity, target);
            } else {
                this.entity.setYRot(this.entity.yRotO);
            }
            this.entity.getNavigation().stop();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }
}

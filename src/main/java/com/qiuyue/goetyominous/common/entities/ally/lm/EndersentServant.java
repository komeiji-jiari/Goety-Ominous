package com.qiuyue.goetyominous.common.entities.ally.lm;

import com.Polarice3.Goety.common.entities.projectiles.FlyingItem;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IAttackGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IMoveGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IStateGoal;
import com.qiuyue.goetyominous.compat.lm.LmScreenShake;
import com.qiuyue.goetyominous.config.lm.LmConfig;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.miauczel.legendary_monsters.effect.ModEffects;
import net.miauczel.legendary_monsters.item.ModItems;
import net.miauczel.legendary_monsters.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Predicate;

public class EndersentServant extends IAnimatedMiniBossServant {
    private static final int AWAKE_TICKS = 20;
    private int teleportCooldown = 0;
    private int smashCooldown = 0;
    public int bigsmashCooldown = 0;
    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState awakeAnimationState = new AnimationState();
    public AnimationState sleepAnimationState = new AnimationState();
    public AnimationState attackarm1AnimationState = new AnimationState();
    public AnimationState attackarm2AnimationState = new AnimationState();
    public AnimationState attackarmsAnimationState = new AnimationState();
    public AnimationState attackTeleportAnimationState = new AnimationState();
    public AnimationState deathAnimationState = new AnimationState();
    float targetX;
    float targetZ;
    float targetY;
    public int endersentDeathTime;

    public EndersentServant(EntityType<? extends IAnimatedMiniBossServant> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.xpReward = 40;
        this.setNoAi(false);
        this.setPersistenceRequired();
    }

    @Override
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof EndersentServant;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return LmConfig.ChorusentServantLimit.get();
    }

    @Override
    public double damageMultiplier() {
        return LmConfig.ChorusentServantDamageMultiplier.get();
    }

    @Override
    public double getFollowSpeed() {
        return 3.0D;
    }

    @Override
    public double getCommandSpeed() {
        return 3.0D;
    }

    @Override
    public boolean addEffect(MobEffectInstance pEffectInstance, @Nullable Entity pEntity) {
        if (this.isSleep()) {
            return false;
        }
        return super.addEffect(pEffectInstance, pEntity);
    }

    @Override
    public ItemEntity spawnAtLocation(ItemStack stack) {
        ItemEntity itementity = this.spawnAtLocation(stack, 0.0F);
        if (itementity != null) {
            itementity.setGlowingTag(true);
            itementity.setExtendedLifetime();
        }
        return itementity;
    }

    public void resetSmashCooldown() {
        if (this.smashCooldown <= 0) {
            this.smashCooldown = 60;
        }
    }

    public void resetSmashAnchorCooldown() {
        if (this.bigsmashCooldown <= 0) {
            this.bigsmashCooldown = 60;
        }
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && this.isStandby() && this.getAttackState() == 0) {
            this.setSleep(true);
        }
        this.updateWithAttack();
        if (this.smashCooldown > 0) {
            --this.smashCooldown;
        }
        if (this.teleportCooldown > 0) {
            --this.teleportCooldown;
        }
        if (this.bigsmashCooldown > 0) {
            --this.bigsmashCooldown;
        }
        super.tick();
        if (!this.level().isClientSide) {
            if (this.getAttackState() == 1 && !this.isStandby()) {
                this.setAttackState(2);
            } else if (this.getAttackState() == 2 && this.attackTicks >= AWAKE_TICKS) {
                this.setSleep(false);
            }
        }
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        return !this.isSleep() && super.canBeSeenAsEnemy();
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(2, new IMoveGoal(this, false, 3.0D));
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 3, 0, 45, 15, 5.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && EndersentServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && EndersentServant.this.bigsmashCooldown <= 0
                        && EndersentServant.this.getTarget() != null
                        && EndersentServant.this.getAttackState() != 3;
            }

            @Override
            public void stop() {
                super.stop();
                EndersentServant.this.resetSmashAnchorCooldown();
            }
        });
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 4, 0, 45, 15, 5.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && EndersentServant.this.getRandom().nextFloat() * 50.0F < 16.0F
                        && EndersentServant.this.smashCooldown <= 0
                        && EndersentServant.this.getTarget() != null
                        && EndersentServant.this.getAttackState() != 4;
            }

            @Override
            public void stop() {
                super.stop();
                EndersentServant.this.resetSmashCooldown();
            }
        });
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 6, 0, 45, 64, 5.0F));
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 5, 0, 45, 30, 12.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && EndersentServant.this.getRandom().nextFloat() * 20.0F < 9.0F
                        && EndersentServant.this.teleportCooldown <= 0;
            }

            @Override
            public void stop() {
                super.stop();
                EndersentServant.this.teleportCooldown = 160;
            }
        });
        this.goalSelector.addGoal(1, new IStateGoal(this, 1, 1, 0, 0, 0) {
            @Override
            public boolean canContinueToUse() {
                return this.entity.getAttackState() == 1 || this.entity.getAttackState() == 2;
            }

            @Override
            public void stop() {
                if (this.entity.getAttackState() == 1) {
                    super.stop();
                }
            }

            @Override
            public void tick() {
                this.entity.setDeltaMovement(0.0D, this.entity.getDeltaMovement().y, 0.0D);
            }
        });
        this.goalSelector.addGoal(0, new IAttackGoal(this, 1, 2, 0, AWAKE_TICKS, 0, 15.0F));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide) {
            for (int i = 0; i < 2; ++i) {
                this.level().addParticle(ParticleTypes.PORTAL, this.getRandomX(0.5D), this.getRandomY() - 0.25D, this.getRandomZ(0.5D), (this.random.nextDouble() - 0.5D) * 2.0D, -this.random.nextDouble(), (this.random.nextDouble() - 0.5D) * 2.0D);
            }
        }
        if (this.horizontalCollision && this.isInWall()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.1D, 0.0D, 0.1D));
        }
        LivingEntity target = this.getTarget();
        if (target != null) {
            double targetX = target.getX() - this.getX();
            double targetY = target.getEyeY() - this.getEyeY();
            double targetZ = target.getZ() - this.getZ();
            double horizontalDistance = Math.sqrt(targetX * targetX + targetZ * targetZ);
            float yaw = (float) (Math.atan2(targetZ, targetX) * 57.29577951308232) - 90.0F;
            float pitch = (float) (-(Math.atan2(targetY, horizontalDistance) * 57.29577951308232));
            this.yHeadRot = this.yBodyRot = yaw;
            this.yBodyRot = pitch;
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, LmConfig.ChorusentServantHealth.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.FOLLOW_RANGE, 30.0)
                .add(Attributes.ARMOR, LmConfig.ChorusentServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.1F)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5)
                .add(Attributes.ATTACK_DAMAGE, LmConfig.ChorusentServantDamage.get());
    }

    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), LmConfig.ChorusentServantHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), LmConfig.ChorusentServantArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), LmConfig.ChorusentServantDamage.get());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("is_Sleep", this.isSleep());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setSleep(compound.getBoolean("is_Sleep"));
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.ENDERSENT_AMBIENT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return ModSounds.ENDERSENT_HURT1.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ENDERSENT_DEATH.get();
    }

    @Override
    public void die(DamageSource source) {
        if (!this.level().isClientSide && this.getTrueOwner() != null) {
            ItemStack itemStack = new ItemStack(ModItems.CHORUS_CRYSTAL.get());
            FlyingItem flyingItem = new FlyingItem(
                    com.Polarice3.Goety.common.entities.ModEntityType.FLYING_ITEM.get(),
                    this.level(),
                    this.getX(),
                    this.getY(),
                    this.getZ());
            flyingItem.setOwner(this.getTrueOwner());
            flyingItem.setItem(itemStack);
            this.level().addFreshEntity(flyingItem);
        }
        super.die(source);
        this.setAttackState(7);
    }

    @Override
    public void tryKill(Player player) {
        if (this.killChance <= 0) {
            this.warnKill(player);
        } else {
            super.tryKill(player);
        }
    }

    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getDirectEntity() instanceof Projectile projectile) {
            Entity owner = projectile.getOwner();
            if (owner == null || !MobUtil.areAllies(this, owner)) {
                this.teleportRandomly();
                return false;
            }
        }
        if (source.is(DamageTypes.IN_FIRE)) {
            return false;
        }
        if (this.isSleep() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (!this.level().isClientSide && source.getEntity() instanceof LivingEntity attacker) {
                this.setLastHurtByMob(attacker);
                if (this.getAttackState() == 1) {
                    this.setAttackState(2);
                }
            }
            return false;
        }
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        if (source.is(DamageTypes.TRIDENT)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    public boolean isSleep() {
        return this.getAttackState() == 1 || this.getAttackState() == 2;
    }

    public void setSleep(boolean sleep) {
        this.setAttackState(sleep ? 1 : 0);
    }

    private boolean isStandby() {
        return this.isStaying() && !this.isCommanded() && this.getTarget() == null;
    }

    public AnimationState getAnimationState(String input) {
        if (input == "sleep") {
            return this.sleepAnimationState;
        }
        if (input == "awake") {
            return this.awakeAnimationState;
        }
        if (input == "idle") {
            return this.idleAnimationState;
        }
        if (input == "attackarmright") {
            return this.attackarm1AnimationState;
        }
        if (input == "attackarmleft") {
            return this.attackarm2AnimationState;
        }
        if (input == "attackarms") {
            return this.attackarmsAnimationState;
        }
        if (input == "attackteleport") {
            return this.attackTeleportAnimationState;
        }
        if (input == "death") {
            return this.deathAnimationState;
        }
        return new AnimationState();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> pKey) {
        if (ATTACK_STATE.equals(pKey) && this.level().isClientSide) {
            switch (this.getAttackState()) {
                case 0 -> this.stopAllAnimationStates();
                case 1 -> {
                    this.stopAllAnimationStates();
                    this.sleepAnimationState.startIfStopped(this.tickCount);
                }
                case 2 -> {
                    this.stopAllAnimationStates();
                    this.awakeAnimationState.startIfStopped(this.tickCount);
                }
                case 3 -> {
                    this.stopAllAnimationStates();
                    this.attackarm1AnimationState.startIfStopped(this.tickCount);
                }
                case 4 -> {
                    this.stopAllAnimationStates();
                    this.attackarm2AnimationState.startIfStopped(this.tickCount);
                }
                case 5 -> {
                    this.stopAllAnimationStates();
                    this.attackTeleportAnimationState.startIfStopped(this.tickCount);
                }
                case 6 -> {
                    this.stopAllAnimationStates();
                    this.attackarmsAnimationState.startIfStopped(this.tickCount);
                }
                case 7 -> {
                    this.stopAllAnimationStates();
                    this.deathAnimationState.startIfStopped(this.tickCount);
                }
            }
        }
        super.onSyncedDataUpdated(pKey);
    }

    public void stopAllAnimationStates() {
        this.sleepAnimationState.stop();
        this.awakeAnimationState.stop();
        this.attackarmsAnimationState.stop();
        this.attackTeleportAnimationState.stop();
        this.attackarm1AnimationState.stop();
        this.attackarm2AnimationState.stop();
        this.deathAnimationState.stop();
    }

    private void teleportToTarget(LivingEntity target) {
        double targetPosX = this.targetX;
        double targetPosY = this.targetY;
        double targetPosZ = this.targetZ;
        this.teleportTo(targetPosX, targetPosY, targetPosZ);
    }

    private void teleportRandomly() {
        Vec3 entityPos = this.position();
        Level level = this.level();
        for (int i = 0; i < 10; ++i) {
            double x = entityPos.x + (this.getRandom().nextDouble() - 0.5D) * 14.0D;
            double z = entityPos.z + (this.getRandom().nextDouble() - 0.5D) * 14.0D;
            double y = entityPos.y;
            int ix = Mth.floor(x);
            int iz = Mth.floor(z);
            int iy = Mth.floor(y);
            if (!level.isEmptyBlock(new BlockPos(ix, iy, iz)) || level.getBlockState(new BlockPos(ix, iy - 1, iz)).isAir()) {
                continue;
            }
            this.teleportTo(x, y, z);
            return;
        }
    }

    private void updateWithAttack() {
        if (this.getAttackState() == 7) {
            if (this.attackTicks == 17) {
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.1F, 0, 20);
            }
        }
        if (this.getAttackState() == 5) {
            if (this.attackTicks == 7) {
                LivingEntity target = this.getTarget();
                if (target != null) {
                    double targetPosX = target.getX();
                    double targetPosY = target.getY();
                    double targetPosZ = target.getZ();
                    this.targetX = (float) targetPosX;
                    this.targetZ = (float) targetPosZ;
                    this.targetY = (float) targetPosY;
                }
            }
            if (this.attackTicks == 1) {
                this.playSound(ModSounds.ENDERSENT_TP_HIT.get(), 2.0F, 1.0F);
            }
            if (this.attackTicks == 20) {
                this.setInvulnerable(true);
                LivingEntity target = this.getTarget();
                if (target != null) {
                    this.teleportToTarget(target);
                }
            }
            if (this.attackTicks == 26) {
                this.setInvulnerable(false);
                this.AreaAttack(5.0F, 4.0F, 140.0F, 12.0F, 40, false, 0.5F, true, 0.25F, true);
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.1F, 0, 20);
            }
        }
        if (this.getAttackState() == 6) {
            if (this.attackTicks == 26) {
                this.playSound(ModSounds.ENDERSENT_ATTACK.get(), 1.0F, 1.0F);
                this.setInvulnerable(false);
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.1F, 0, 20);
                this.AreaAttack(7.0F, 4.0F, 120.0F, 15.0F, 40, false, 0.5F, true, 0.25F, true);
            }
            if (this.attackTicks == 29) {
                this.teleportRandomly();
            }
        }
        if (this.getAttackState() == 4) {
            if (this.attackTicks == 26) {
                this.playSound(ModSounds.ENDERSENT_ATTACK.get(), 1.0F, 1.0F);
                this.setInvulnerable(false);
                this.AreaAttack(7.0F, 4.0F, 120.0F, 12.0F, 40, false, 0.5F, true, 0.25F, true);
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.1F, 0, 20);
            }
            if (this.attackTicks == 29) {
                this.teleportRandomly();
            }
        }
        if (this.getAttackState() == 3) {
            if (this.attackTicks == 26) {
                this.playSound(ModSounds.ENDERSENT_ATTACK.get(), 1.0F, 1.0F);
                this.setInvulnerable(false);
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.1F, 0, 20);
                this.AreaAttack(7.0F, 4.0F, 120.0F, 12.0F, 40, false, 0.5F, true, 0.25F, true);
            }
            if (this.attackTicks == 29) {
                this.teleportRandomly();
            }
        }
    }

    private void AreaAttack(float range, float height, float arc, float damage, int shieldbreakticks, boolean stun, float knockback, boolean BNknockback, float Lstrenght, boolean launch) {
        List<LivingEntity> entitiesHit = this.getEntityLivingBaseNearby(range, height, range, range);
        for (LivingEntity entityHit : entitiesHit) {
            float entityHitAngle = (float) ((Math.atan2(entityHit.getZ() - this.getZ(), entityHit.getX() - this.getX()) * 57.29577951308232 - 90.0) % 360.0);
            float entityAttackingAngle = this.yBodyRot % 360.0F;
            if (entityHitAngle < 0.0F) {
                entityHitAngle += 360.0F;
            }
            if (entityAttackingAngle < 0.0F) {
                entityAttackingAngle += 360.0F;
            }
            float entityRelativeAngle = entityHitAngle - entityAttackingAngle;
            float entityHitDistance = (float) Math.sqrt((entityHit.getZ() - this.getZ()) * (entityHit.getZ() - this.getZ()) + (entityHit.getX() - this.getX()) * (entityHit.getX() - this.getX()));
            boolean inArc = entityHitDistance <= range && entityRelativeAngle <= arc / 2.0F && entityRelativeAngle >= -arc / 2.0F
                    || entityRelativeAngle >= 360.0F - arc / 2.0F
                    || entityRelativeAngle <= -360.0F + arc / 2.0F;
            if (!inArc || this.isAlliedTo(entityHit) || ServantAllyUtil.areAllied(this, entityHit) || entityHit instanceof EndersentServant || entityHit instanceof ChoruslingServant || entityHit == this) {
                continue;
            }
            if (!stun && !entityHit.isBlocking() && Math.random() > 0.5) {
                entityHit.addEffect(new MobEffectInstance(ModEffects.CHORUSINFECTION.get(), 40, 2), this);
            }
            entityHit.hurt(this.damageSources().mobAttack(this), damage);
            if (launch) {
                entityHit.setDeltaMovement(new Vec3(0.0D, Lstrenght, 0.0D));
            }
            if (entityHit instanceof Player && entityHit.isBlocking() && shieldbreakticks > 0) {
                disableShield(entityHit, shieldbreakticks);
            }
        }
    }

    @Override
    protected void tickDeath() {
        ++this.endersentDeathTime;
        if (this.level() instanceof ServerLevel && this.endersentDeathTime > 1 && !this.isSilent()) {
            this.setNoAi(true);
        }
        if (this.endersentDeathTime == 20) {
            LmScreenShake.shake(this.level(), this.position(), 40.0F, 0.1F, 0, 20);
        }
        if (this.endersentDeathTime == 60 && this.level() instanceof ServerLevel) {
            this.remove(Entity.RemovalReason.KILLED);
            this.gameEvent(GameEvent.ENTITY_DIE);
        }
    }
}

package com.qiuyue.goetyominous.common.entities.ally.mm;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.Polarice3.Goety.utils.SEHelper;
import com.alexander.mutantmore.config.mutant_shulker.MutantShulkerRewardsCommonConfig;
import com.qiuyue.goetyominous.compat.mm.MmScreenShake;
import com.alexander.mutantmore.init.EffectInit;
import com.alexander.mutantmore.init.ItemInit;
import com.alexander.mutantmore.init.MMDamageTypes;
import com.alexander.mutantmore.init.SoundEventInit;
import com.alexander.mutantmore.init.TagInit;
import com.alexander.mutantmore.util.MiscUtils;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import javax.annotation.Nullable;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class MutantShulkerServantTrap extends Summoned {
    protected static final EntityDataAccessor<Boolean> SPAWNED_BY_MUTANT_SHULKER = SynchedEntityData.defineId(MutantShulkerServantTrap.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Byte> COLOR_ID = SynchedEntityData.defineId(MutantShulkerServantTrap.class, EntityDataSerializers.BYTE);
    public final AnimationState idleAnimation = new AnimationState();
    public final AnimationState activateAnimation = new AnimationState();
    public final AnimationState vanishAnimation = new AnimationState();
    public int activateAnimationTick;
    public int activateAnimationLength = 20;
    public int activateActionPoint = 16;
    public int vanishAnimationTick;
    public int vanishAnimationLength = 30;
    public int lifeTime;
    public int snapCooldownTick;
    public int snapCooldownLength = 40;
    public int bonusDamage = 0;
    public float damageMultiplier = 1.0F;
    public boolean voidTouchedHit = false;
    public int bulletTurnTimeReduction = 0;
    public float bulletTrackSpeed = 0.15F;


    private final Predicate<Entity> SNAPPABLE = target -> this.canSnap(target)
            && target instanceof LivingEntity && target.isAlive()
            && !target.isInvulnerable() && !target.isSpectator()
            && (!(target instanceof Player) || !((Player) target).isCreative());

    private final Predicate<Entity> HURTABLE = target -> this.canTrapHurt(target)
            && target instanceof LivingEntity && target.isAlive()
            && !target.isInvulnerable() && !target.isSpectator()
            && (!(target instanceof Player) || !((Player) target).isCreative());

    public MutantShulkerServantTrap(EntityType<? extends MutantShulkerServantTrap> type, Level level) {
        super(type, level);
        this.xpReward = 1;
    }

    public static AttributeSupplier.Builder createConfiguredAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MutantShulkerRewardsCommonConfig.trap_max_health.get())
                .add(Attributes.ARMOR, MutantShulkerRewardsCommonConfig.trap_armour.get())
                .add(Attributes.ARMOR_TOUGHNESS, MutantShulkerRewardsCommonConfig.trap_armour_toughness.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, MutantShulkerRewardsCommonConfig.trap_knockback_resistance.get())
                .add(Attributes.ATTACK_DAMAGE, MutantShulkerRewardsCommonConfig.trap_player_damage.get());
    }

    @Override
    protected void registerGoals() {
        this.targetSelectGoal();
    }

    @Override
    public void followGoal() {

    }

    @Override
    public void ownedTick() {
        if (!this.level().isClientSide && this.hasLifespan()) {
            this.setLifespan(this.getLifespan() - 1);
            if (this.getLifespan() <= 1) {
                this.lifeSpanDamage();
            }
        }
    }

    @Override
    public void servantTick() {

    }

    private boolean canSnap(Entity target) {
        return this.isHostileTarget(target) && MiscUtils.canHarmBasedOnTeamAndTag(
                TagInit.EntityTypes.MUTANT_SHULKER_TRAP_WONT_SNAP, this, target, this, null);
    }

    private boolean canTrapHurt(Entity target) {
        return this.isHostileTarget(target) && MiscUtils.canHarmBasedOnTeamAndTag(
                TagInit.EntityTypes.MUTANT_SHULKER_TRAP_CANT_HURT, this, target, this, null);
    }

    private boolean isHostileTarget(Entity target) {
        if (target == this.getTrueOwner()) {
            return false;
        }
        if (this.isAlliedTo(target)) {
            return false;
        }
        if (target instanceof LivingEntity living) {
            LivingEntity owner = this.getTrueOwner();
            if (owner != null && target instanceof IOwned owned && owned.getTrueOwner() == owner) {
                return false;
            }
            if (owner instanceof Player player && SEHelper.isAlly(player, living)) {
                return false;
            }
        }
        return !(target instanceof LivingEntity) || !MobUtil.areAllies(this, target);
    }

    @Nullable
    private LivingEntity getBulletTarget() {
        LivingEntity target = this.getTarget();
        if (this.isValidBulletTarget(target) && this.isHostileMob(target)) {
            return target;
        }
        LivingEntity nearest = this.findNearestBulletTarget();
        if (nearest != null) {
            this.setTarget(nearest);
            return nearest;
        }
        return this.isValidBulletTarget(target) ? target : null;
    }

    private boolean isValidBulletTarget(@Nullable LivingEntity target) {
        if (target == null || target == this || !target.isAlive() || target.isRemoved() || target.level() != this.level()) {
            return false;
        }
        if (target instanceof Player) {
            return false;
        }
        if (this.distanceToSqr(target) > 32.0D * 32.0D) {
            return false;
        }
        return this.isHostileTarget(target);
    }

    private boolean isHostileMob(LivingEntity entity) {
        return entity instanceof Enemy || entity instanceof IOwned owned && owned.isHostile();
    }

    @Nullable
    private LivingEntity findNearestBulletTarget() {
        LivingEntity best = null;
        int bestScore = Integer.MAX_VALUE;
        double bestDistance = Double.MAX_VALUE;
        for (LivingEntity candidate : this.level().getEntitiesOfClass(LivingEntity.class,
                this.getBoundingBox().inflate(32.0D), this::isValidBulletTarget)) {
            int score = (this.hasLineOfSight(candidate) ? 0 : 2) + (this.isHostileMob(candidate) ? 0 : 1);
            double distance = this.distanceToSqr(candidate);
            if (score < bestScore || score == bestScore && distance < bestDistance) {
                bestScore = score;
                bestDistance = distance;
                best = candidate;
            }
        }
        return best;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.updateAnimations();
        }
    }

    @Override
    public void baseTick() {
        super.baseTick();
        this.tickDownAnimTimers();
        if (!this.level().isClientSide && !this.onGround() && this.isSpawnedByMutantShulker()
                && this.tickCount % 5 == 0) {
            MmScreenShake.shake(this.level(), 3, 0.005f, this.blockPosition(), 3);
        }
        if (!this.level().isClientSide && this.tickCount >= 20 && this.activateAnimationTick <= 0
                && this.snapCooldownTick <= 0 && this.tickCount % 2 == 0
                && !this.level().getEntities(this, this.getBoundingBox(), this.SNAPPABLE).isEmpty()) {
            this.snapCooldownTick = this.snapCooldownLength;
            this.playSound(SoundEventInit.MUTANT_SHULKER_TRAP_TRAP.get());
            this.activateAnimationTick = this.activateAnimationLength;
            this.level().broadcastEntityEvent(this, (byte) 4);
        }
        if (this.activateAnimationTick == this.activateActionPoint) {
            MmScreenShake.shake(this.level(), 6, 0.075f, this.blockPosition(), 5);
            float damage = (this.isSpawnedByMutantShulker()
                    ? MutantShulkerRewardsCommonConfig.trap_mutant_shulker_damage.get().floatValue()
                    : MutantShulkerRewardsCommonConfig.trap_player_damage.get().floatValue()) * this.damageMultiplier + this.bonusDamage;
            List<Entity> hurtables = this.level().getEntities(this, this.getBoundingBox(), this.HURTABLE);
            for (Entity entity : hurtables) {
                entity.hurt(MMDamageTypes.mutantShulkerTrapAttack(this.damageSources(), this), damage);
                if (!(entity instanceof LivingEntity)) continue;
                if (this.voidTouchedHit) {
                    ((LivingEntity) entity).addEffect(new MobEffectInstance(com.Polarice3.Goety.common.effects.GoetyEffects.VOID_TOUCHED.get(), 100, 0));
                }
                ((LivingEntity) entity).addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,
                        MutantShulkerRewardsCommonConfig.trap_slowness_length.get(),
                        MutantShulkerRewardsCommonConfig.trap_slowness_level.get()));
                ((LivingEntity) entity).addEffect(new MobEffectInstance(EffectInit.JUMPING_FATIGUE.get(),
                        MutantShulkerRewardsCommonConfig.trap_slowness_length.get(), 0));
            }
        }
        if (this.isSpawnedByMutantShulker()) {
            ++this.lifeTime;
        }
        if (this.snapCooldownTick > 0) {
            --this.snapCooldownTick;
        }
        if (!this.level().isClientSide && this.vanishAnimationTick <= 0
                && MutantShulkerRewardsCommonConfig.trap_turns_to_bullet.get()
                && this.lifeTime == Math.max(1, MutantShulkerRewardsCommonConfig.trap_turn_to_bullet_time.get() - this.bulletTurnTimeReduction)) {
            this.playSound(SoundEventInit.MUTANT_SHULKER_TRAP_VANISH.get());
            this.vanishAnimationTick = this.vanishAnimationLength;
            this.level().broadcastEntityEvent(this, (byte) 11);
        }
        if (!this.level().isClientSide && this.vanishAnimationTick == 1) {
            LivingEntity bulletTarget = this.getBulletTarget();
            double bulletX = this.getX();
            double bulletY = this.getY() + 0.25D;
            double bulletZ = this.getZ();
            this.discard();
            if (MutantShulkerRewardsCommonConfig.trap_turns_to_bullet.get() && bulletTarget != null) {
                LivingEntity owner = this.getTrueOwner();
                MutantShulkerServantTrapBullet bullet = new MutantShulkerServantTrapBullet(this.level(),
                        owner != null ? owner : this, bulletTarget, null, bulletX, bulletY, bulletZ,
                        this.bulletTrackSpeed);
                bullet.damage = MutantShulkerRewardsCommonConfig.trap_shulker_bullet_damage.get().floatValue() * this.damageMultiplier + this.bonusDamage;
                this.level().addFreshEntity(bullet);
            }
        }
        if (!this.level().isClientSide && this.activateAnimationTick == 1
                && (this.isSpawnedByMutantShulker() && !MutantShulkerRewardsCommonConfig.trap_mutant_shulker_multiuse.get()
                || !this.isSpawnedByMutantShulker() && !MutantShulkerRewardsCommonConfig.trap_player_multiuse.get())) {
            this.discard();
        }
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (!this.level().isClientSide && this.getOwner() == player && !this.isSpawnedByMutantShulker()
                && player.getItemInHand(hand).isEmpty() && player.isCrouching()) {
            ItemStack trapStack = new ItemStack(ItemInit.MUTANT_SHULKER_TRAP.get());
            DyeColor color = this.getColor();
            if (color != null) {
                CompoundTag entityTag = new CompoundTag();
                entityTag.putByte("Color", (byte) color.getId());
                trapStack.getOrCreateTag().put("EntityTag", entityTag);
            }
            this.spawnAtLocation(trapStack);
            this.discard();
            return InteractionResult.SUCCESS;
        }
        if (this.getOwner() == player && !this.isSpawnedByMutantShulker()
                && itemstack.getItem() instanceof DyeItem && ((DyeItem) itemstack.getItem()).getDyeColor() != this.getColor()) {
            this.setColor(((DyeItem) itemstack.getItem()).getDyeColor());
            if (!player.getAbilities().instabuild) {
                itemstack.shrink(1);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        if (this.getOwner() == player && !this.isSpawnedByMutantShulker()
                && itemstack.getItem() == Items.WATER_BUCKET && this.getColor() != null) {
            this.setColor(null);
            if (!player.isCreative()) {
                player.setItemInHand(hand, Items.BUCKET.getDefaultInstance());
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(ModDamageSource.DISMISSED)) {
            return super.hurt(source, amount);
        }
        if (!this.onGround() || this.activateAnimationTick > 0 || this.vanishAnimationTick > 0) {
            return false;
        }
        if (!source.is(DamageTypeTags.WITCH_RESISTANT_TO) && source.getDirectEntity() instanceof LivingEntity) {
            LivingEntity attacker = (LivingEntity) source.getDirectEntity();
            if (!source.is(DamageTypeTags.IS_EXPLOSION)) {
                attacker.hurt(this.damageSources().thorns(this),
                        MutantShulkerRewardsCommonConfig.trap_thorns_damage.get().floatValue());
            }
        }
        return super.hurt(source, amount);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SPAWNED_BY_MUTANT_SHULKER, false);
        this.entityData.define(COLOR_ID, (byte) 16);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("SpawnedByMutantShulker", this.isSpawnedByMutantShulker());
        tag.putByte("Color", this.entityData.get(COLOR_ID));
        tag.putInt("LifeTime", this.lifeTime);
        tag.putFloat("BulletTrackSpeed", this.bulletTrackSpeed);
        tag.putFloat("DamageMultiplier", this.damageMultiplier);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Color", 99)) {
            this.entityData.set(COLOR_ID, tag.getByte("Color"));
        }
        this.setSpawnedByMutantShulker(tag.getBoolean("SpawnedByMutantShulker"));
        if (tag.contains("LifeTime", 3)) {
            this.lifeTime = tag.getInt("LifeTime");
        }
        if (tag.contains("BulletTrackSpeed")) {
            this.bulletTrackSpeed = tag.getFloat("BulletTrackSpeed");
        }
        if (tag.contains("DamageMultiplier")) {
            this.damageMultiplier = tag.getFloat("DamageMultiplier");
        }
        if (this.isSpawnedByMutantShulker() && !this.hasLifespan()) {
            this.setLimitedLife(MobUtil.getSummonLifespan(this.level()));
        }
    }

    public void setColor(@Nullable DyeColor color) {
        if (color == null) {
            this.entityData.set(COLOR_ID, (byte) 16);
        } else {
            this.entityData.set(COLOR_ID, (byte) color.getId());
        }
    }

    @Nullable
    public DyeColor getColor() {
        byte b = this.entityData.get(COLOR_ID);
        return b != 16 && b <= 15 ? DyeColor.byId(b) : null;
    }

    @Nullable
    public UUID getOwnerUUID() {
        return this.getOwnerId();
    }

    public void setOwnerUUID(@Nullable UUID uuid) {
        this.setOwnerId(uuid);
    }

    public boolean isSpawnedByMutantShulker() {
        return this.entityData.get(SPAWNED_BY_MUTANT_SHULKER);
    }

    public void setSpawnedByMutantShulker(boolean spawnedByMutantShulker) {
        this.entityData.set(SPAWNED_BY_MUTANT_SHULKER, spawnedByMutantShulker);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance p_34192_) {
        return false;
    }

    @Override
    public boolean causeFallDamage(float p_148711_, float p_148712_, DamageSource p_148713_) {
        return false;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 4) {
            this.activateAnimationTick = this.activateAnimationLength;
        } else if (event == 11) {
            this.vanishAnimationTick = this.vanishAnimationLength;
        } else {
            super.handleEntityEvent(event);
        }
    }

    @Override
    public void push(double x, double y, double z) {
    }

    @Override
    public void push(Entity entity) {
    }

    @Override
    protected void pushEntities() {
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isSpawnedByMutantShulker() ? SoundEventInit.MUTANT_SHULKER_TRAP_IDLE.get() : null;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 200;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource p_33034_) {
        return SoundEventInit.MUTANT_SHULKER_TRAP_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEventInit.MUTANT_SHULKER_TRAP_DEATH.get();
    }

    @Override
    protected float getSoundVolume() {
        return 0.5f;
    }

    private void updateAnimations() {
        this.idleAnimation.animateWhen(this.onGround() || !this.isSpawnedByMutantShulker(), this.tickCount);
        this.activateAnimation.animateWhen(this.activateAnimationTick > 0, this.tickCount);
        this.vanishAnimation.animateWhen(this.vanishAnimationTick > 0, this.tickCount);
    }

    public void tickDownAnimTimers() {
        if (this.activateAnimationTick > 0) {
            --this.activateAnimationTick;
        }
        if (this.vanishAnimationTick > 0) {
            --this.vanishAnimationTick;
        }
    }
}

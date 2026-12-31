package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.client.particles.*;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.init.ModMobType;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PowerableMob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.EnumSet;

public class CreeperServant extends Summoned implements PowerableMob {

    private static final EntityDataAccessor<Integer> DATA_SWELL_DIR = SynchedEntityData.defineId(CreeperServant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_IS_POWERED = SynchedEntityData.defineId(CreeperServant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_IS_IGNITED = SynchedEntityData.defineId(CreeperServant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_PLAY_SPAWN = SynchedEntityData.defineId(CreeperServant.class, EntityDataSerializers.BOOLEAN);
    private int oldSwell;
    private int swell;
    private int maxSwell = 30;
    private int explosionRadius = 3;
    private float explosionBonus;
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState idleSpecialAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState walkAggroAnimationState = new AnimationState();
    public final AnimationState spawnAnimationState = new AnimationState();
    private int idleSpecialCooldown = 200 + this.random.nextInt(201);
    public boolean deflating;
    private int idleSpecialStartTick;

    public CreeperServant(EntityType<? extends CreeperServant> type, Level level) {
        super(type, level);
        this.xpReward = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.CreeperServantHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.CreeperServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.CreeperServantHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.CreeperServantArmor.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SWELL_DIR, -1);
        this.entityData.define(DATA_IS_POWERED, false);
        this.entityData.define(DATA_IS_IGNITED, false);
        this.entityData.define(DATA_PLAY_SPAWN, false);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new CreeperSwellGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(3, new Summoned.WanderGoal<>(this, 0.8D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, Ocelot.class, 6.0F, 1.0D, 1.2D));
        this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, Cat.class, 6.0F, 1.0D, 1.2D));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
        super.registerGoals();
    }

    @Override
    public MobType getMobType() {
        return ModMobType.NATURAL;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return MobsConfig.CreeperServantLimit.get();
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag dataTag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, spawnData, dataTag);
        this.setConfigurableAttributes();
        this.setHealth(this.getMaxHealth());
        this.entityData.set(DATA_PLAY_SPAWN, true);
        return result;
    }

    @Override
    public int getMaxFallDistance() {
        return this.getTarget() == null ? 3 : 3 + (int) (this.getHealth() - 1.0F);
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        boolean flag = super.causeFallDamage(fallDistance, multiplier, source);
        this.swell += (int) (fallDistance * 1.5F);
        if (this.swell > this.maxSwell - 5) {
            this.swell = this.maxSwell - 5;
        }
        return flag;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        if (this.isPowered()) {
            compound.putBoolean("powered", true);
        }
        compound.putShort("Fuse", (short) this.maxSwell);
        compound.putByte("ExplosionRadius", (byte) this.explosionRadius);
        if (this.explosionBonus != 0.0F) {
            compound.putFloat("ExplosionBonus", this.explosionBonus);
        }
        compound.putBoolean("ignited", this.isIgnited());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.entityData.set(DATA_IS_POWERED, compound.getBoolean("powered"));
        if (compound.contains("Fuse", 99)) {
            this.maxSwell = compound.getShort("Fuse");
        }
        if (compound.contains("ExplosionRadius", 99)) {
            this.explosionRadius = compound.getByte("ExplosionRadius");
        }
        if (compound.contains("ExplosionBonus", 99)) {
            this.explosionBonus = compound.getFloat("ExplosionBonus");
        }
        if (compound.getBoolean("ignited")) {
            this.ignite();
        }
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && this.tickCount >= 5 && this.entityData.get(DATA_PLAY_SPAWN)) {
            this.entityData.set(DATA_PLAY_SPAWN, false);
        }
        if (this.isAlive()) {
            this.oldSwell = this.swell;
            if (this.isIgnited()) {
                this.setSwellDir(1);
            }
            int i = this.getSwellDir();
            if (i > 0 && this.swell == 0) {
                this.playSound(SoundEvents.CREEPER_PRIMED, 1.0F, 0.5F);
                this.gameEvent(GameEvent.PRIME_FUSE);
            }
            this.swell += i;
            if (this.swell < 0) {
                this.swell = 0;
            }
            if (this.swell >= this.maxSwell) {
                this.swell = this.maxSwell;
                this.explodeCreeper();
            }
        }
        super.tick();
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if (this.level().isClientSide) {
            this.setupAnimationStates();
        }
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (this.level().isClientSide && DATA_PLAY_SPAWN.equals(accessor) && this.entityData.get(DATA_PLAY_SPAWN)) {
            this.spawnAnimationState.startIfStopped(this.tickCount);
        }
        super.onSyncedDataUpdated(accessor);
    }

    private void setupAnimationStates() {
        if (this.tickCount == 1) {
            if (this.entityData.get(DATA_PLAY_SPAWN)) {
                this.spawnAnimationState.startIfStopped(this.tickCount);
            }
        } else if (this.tickCount >= 21) {
            this.spawnAnimationState.stop();
        }
        boolean walking = this.walkAnimationState.isStarted() || this.walkAggroAnimationState.isStarted();
        boolean moving = this.walkAnimation.speed() > (walking ? 0.03F : 0.1F);
        boolean swelling = this.getSwellDir() > 0;
        this.idleAnimationState.animateWhen(!moving && !swelling && this.tickCount > 20, this.tickCount);
        if (moving && this.getTarget() != null) {
            this.walkAggroAnimationState.startIfStopped(this.tickCount);
            this.walkAnimationState.stop();
        } else if (moving) {
            this.walkAnimationState.startIfStopped(this.tickCount);
            this.walkAggroAnimationState.stop();
        } else {
            this.walkAnimationState.stop();
            this.walkAggroAnimationState.stop();
        }
        this.deflating = !swelling && this.swell > 0;
        if (moving || this.getTarget() != null || swelling) {
            this.idleSpecialAnimationState.stop();
        } else {
            if (this.idleSpecialAnimationState.isStarted() && this.tickCount - this.idleSpecialStartTick >= 72) {
                this.idleSpecialAnimationState.stop();
            }
            if (this.idleSpecialCooldown > 0) {
                --this.idleSpecialCooldown;
            } else if (this.tickCount > 20) {
                this.idleSpecialAnimationState.start(this.tickCount);
                this.idleSpecialStartTick = this.tickCount;
                this.idleSpecialCooldown = 200 + this.random.nextInt(201);
            }
        }
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (!(target instanceof Goat)) {
            super.setTarget(target);
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.CREEPER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.CREEPER_DEATH;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        return true;
    }

    @Override
    public boolean isPowered() {
        return this.entityData.get(DATA_IS_POWERED);
    }

    public void setPowered(boolean powered) {
        this.entityData.set(DATA_IS_POWERED, powered);
    }

    public float getExplosionBonus() {
        return this.explosionBonus;
    }

    public void setExplosionBonus(float bonus) {
        this.explosionBonus = bonus;
    }

    public float getSwelling(float partialTick) {
        return Mth.lerp(partialTick, this.oldSwell, this.swell) / (float) (this.maxSwell - 2);
    }

    public float getSwellFraction(float partialTick) {
        return Mth.lerp(partialTick, this.oldSwell, this.swell) / (float) this.maxSwell;
    }

    public int getSwellDir() {
        return this.entityData.get(DATA_SWELL_DIR);
    }

    public void setSwellDir(int state) {
        this.entityData.set(DATA_SWELL_DIR, state);
    }

    @Override
    public void thunderHit(ServerLevel level, LightningBolt lightning) {
        super.thunderHit(level, lightning);
        this.entityData.set(DATA_IS_POWERED, true);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.is(ItemTags.CREEPER_IGNITERS)) {
            if (this.getOwnerId() == null || !player.getUUID().equals(this.getOwnerId())) {
                return InteractionResult.PASS;
            }
            SoundEvent soundevent = itemstack.is(Items.FIRE_CHARGE) ? SoundEvents.FIRECHARGE_USE : SoundEvents.FLINTANDSTEEL_USE;
            this.level().playSound(player, this.getX(), this.getY(), this.getZ(), soundevent, this.getSoundSource(), 1.0F, this.random.nextFloat() * 0.4F + 0.8F);
            if (!this.level().isClientSide) {
                this.ignite();
                if (!itemstack.isDamageableItem()) {
                    itemstack.shrink(1);
                } else {
                    itemstack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));
                }
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        if ((itemstack.is(Items.MOSS_BLOCK) || isLeaf(itemstack))
                && player == this.getTrueOwner() && this.getHealth() < this.getMaxHealth()) {
            if (!this.level().isClientSide) {
                this.heal(5.0F);
                if (!player.getAbilities().instabuild) {
                    itemstack.shrink(1);
                }
                this.playSound(SoundEvents.BONE_MEAL_USE, 1.0F, 1.0F);
                if (this.level() instanceof ServerLevel serverLevel) {
                    for (int i = 0; i < 7; ++i) {
                        double d0 = this.random.nextGaussian() * 0.02D;
                        double d1 = this.random.nextGaussian() * 0.02D;
                        double d2 = this.random.nextGaussian() * 0.02D;
                        serverLevel.sendParticles(ModParticleTypes.HEAL_EFFECT.get(), this.getRandomX(1.0D),
                                this.getRandomY() + 0.5D, this.getRandomZ(1.0D), 0, d0, d1, d2, 0.5D);
                    }
                }
                player.swing(hand);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    private static boolean isLeaf(ItemStack stack) {
        if (stack.getTags().anyMatch(tag -> tag.location().getPath().contains("leaves"))) {
            return true;
        }
        if (stack.getItem() instanceof BlockItem blockItem) {
            if (blockItem.getBlock() instanceof LeavesBlock) {
                return true;
            }
            return blockItem.getBlock().defaultBlockState().getTags()
                    .anyMatch(tag -> tag.location().getPath().contains("leaves"));
        }
        return false;
    }

    public boolean isIgnited() {
        return this.entityData.get(DATA_IS_IGNITED);
    }

    public void ignite() {
        this.entityData.set(DATA_IS_IGNITED, true);
    }

    private void explodeCreeper() {
        if (!this.level().isClientSide) {
            float f = this.isPowered() ? 2.0F : 1.0F;
            float radius = ((float) this.explosionRadius + this.explosionBonus) * f;
            this.dead = true;
            Explosion explosion = new Explosion(this.level(), this, this.getX(), this.getY(), this.getZ(),
                    radius, false, Explosion.BlockInteraction.KEEP);
            if (!ForgeEventFactory.onExplosionStart(this.level(), explosion)) {
                explosion.explode();
                explosion.finalizeExplosion(false);
            }
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.GENERIC_EXPLODE,
                    SoundSource.NEUTRAL, 4.0F, (1.0F + (this.level().random.nextFloat() - this.level().random.nextFloat()) * 0.2F) * 0.7F);
            if (this.level() instanceof ServerLevel serverLevel) {
                double x = this.getX();
                double y = this.getY();
                double z = this.getZ();
                ColorUtil color = new ColorUtil(0xFF0000);
                serverLevel.sendParticles(new CircleExplodeParticleOption(color.red(), color.green(), color.blue(), radius * 2.0F, 1),
                        x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new CircleExplodeParticleOption(color.red(), color.green(), color.blue(), radius, 1),
                        x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new VerticalCircleExplodeParticleOption(color.red(), color.green(), color.blue(), radius * 2.0F, 1),
                        x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new SphereExplodeParticleOption(color.red(), color.green(), color.blue(), radius * 2.0F, 1),
                        x, y + 0.5D, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new ShockwaveParticleOption(1.0F, 0.55F, 0.2F, 1.8F, 3.6F, 1, true),
                        x, y + 0.05D, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new CircleExplodeParticleOption(1.0F, 0.55F, 0.2F, 4.0F, 1),
                        x, y + 0.05D, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new CircleExplodeParticleOption(1.0F, 0.75F, 0.35F, 5.5F, 2),
                        x, y + 0.05D, z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(ParticleTypes.SMOKE, x, y + 0.5D, z, 100, 1.6D, 1.0D, 1.6D, 0.08D);
                serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, x, y + 0.5D, z, 50, 1.4D, 0.8D, 1.4D, 0.04D);
                DustCloudParticleOption darkCloud = new DustCloudParticleOption(
                        new Vector3f(Vec3.fromRGB24(8021604).toVector3f()), 1.2F);
                DustCloudParticleOption warmCloud = new DustCloudParticleOption(
                        new Vector3f(Vec3.fromRGB24(15508116).toVector3f()), 1.2F);
                for (int i = 0; i < 2; i++) {
                    ServerParticleUtil.circularParticles(serverLevel, darkCloud, x, y + 0.25D, z,
                            0.0D, 0.14D, 0.0D, radius / 2.0F);
                }
                ServerParticleUtil.circularParticles(serverLevel, warmCloud, x, y + 0.25D, z,
                        0.0D, 0.14D, 0.0D, radius / 2.0F);
                ServerParticleUtil.circularParticles(serverLevel, darkCloud, x, y + 1.0D, z,
                        0.0D, 0.12D, 0.0D, radius / 4.0F);
                ServerParticleUtil.circularParticles(serverLevel, warmCloud, x, y + 1.0D, z,
                        0.0D, 0.12D, 0.0D, radius / 4.0F);
                serverLevel.sendParticles(com.qiuyue.goetyominous.common.init.ModParticleTypes.BOUNCING_SPARK.get(),
                        x, y + 0.5D, z, 100, 1.2D, 0.7D, 1.2D, 0.55D);
                serverLevel.sendParticles(com.qiuyue.goetyominous.common.init.ModParticleTypes.BOUNCING_SPARK.get(),
                        x, y + 0.3D, z, 80, 1.8D, 0.4D, 1.8D, 0.95D);
            }
            this.discard();
            this.spawnLingeringCloud();
        }
    }

    private void spawnLingeringCloud() {
        Collection<MobEffectInstance> collection = this.getActiveEffects();
        if (!collection.isEmpty()) {
            AreaEffectCloud areaeffectcloud = new AreaEffectCloud(this.level(), this.getX(), this.getY(), this.getZ());
            areaeffectcloud.setRadius(2.5F);
            areaeffectcloud.setRadiusOnUse(-0.5F);
            areaeffectcloud.setWaitTime(10);
            areaeffectcloud.setDuration(areaeffectcloud.getDuration() / 2);
            areaeffectcloud.setRadiusPerTick(-areaeffectcloud.getRadius() / (float) areaeffectcloud.getDuration());
            for (MobEffectInstance effectinstance : collection) {
                areaeffectcloud.addEffect(new MobEffectInstance(effectinstance));
            }
            this.level().addFreshEntity(areaeffectcloud);
        }
    }

    public static class CreeperSwellGoal extends Goal {
        private final CreeperServant creeper;
        @Nullable
        private LivingEntity target;

        public CreeperSwellGoal(CreeperServant creeper) {
            this.creeper = creeper;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity livingentity = this.creeper.getTarget();
            return this.creeper.getSwellDir() > 0 || livingentity != null && this.creeper.distanceToSqr(livingentity) < 9.0D;
        }

        @Override
        public void start() {
            this.creeper.getNavigation().stop();
            this.target = this.creeper.getTarget();
        }

        @Override
        public void stop() {
            this.target = null;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            if (this.target == null) {
                this.creeper.setSwellDir(-1);
            } else if (this.creeper.distanceToSqr(this.target) > 49.0D) {
                this.creeper.setSwellDir(-1);
            } else if (!this.creeper.getSensing().hasLineOfSight(this.target)) {
                this.creeper.setSwellDir(-1);
            } else {
                this.creeper.setSwellDir(1);
            }
        }
    }
}

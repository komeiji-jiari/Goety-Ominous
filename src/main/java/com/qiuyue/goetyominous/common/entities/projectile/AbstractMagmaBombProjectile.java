package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.client.particles.CircleExplodeParticleOption;
import com.Polarice3.Goety.client.particles.DustCloudParticleOption;
import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.common.entities.projectiles.SpellThrowableProjectile;
import com.Polarice3.Goety.config.SpellConfig;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.Polarice3.Goety.utils.SpellExplosion;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public abstract class AbstractMagmaBombProjectile extends SpellThrowableProjectile {

    public float explosionPower = 3.0F;

    protected AbstractMagmaBombProjectile(EntityType<? extends SpellThrowableProjectile> type, Level level) {
        super(type, level);
    }

    public void setExplosionPower(float explosionPower) {
        this.explosionPower = explosionPower;
    }

    public float getExplosionPower() {
        return this.explosionPower;
    }

    protected int igniteSeconds() {
        return 0;
    }

    protected void spawnMinions(ServerLevel serverLevel, Vec3 center, LivingEntity owner) {
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("ExplosionPower", this.getExplosionPower());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ExplosionPower", 99)) {
            this.setExplosionPower(tag.getFloat("ExplosionPower"));
        }
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 movement = this.getDeltaMovement();
        double x = this.getX() + movement.x;
        double y = this.getY() + movement.y;
        double z = this.getZ() + movement.z;
        this.level().addParticle(ParticleTypes.LARGE_SMOKE,
                x + this.level().random.nextDouble() / 2.0D, y + 0.5D,
                z + this.level().random.nextDouble() / 2.0D, 0.0D, 0.0D, 0.0D);
        this.level().addParticle(ModParticleTypes.BIG_FIRE.get(),
                x + this.level().random.nextDouble() / 2.0D, y + 0.5D,
                z + this.level().random.nextDouble() / 2.0D, 0.0D, 0.0D, 0.0D);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        this.explode(result);
    }

    public void explode(HitResult result) {
        if (this.level().isClientSide) {
            return;
        }
        Vec3 center = Vec3.atCenterOf(this.blockPosition());
        if (result instanceof BlockHitResult blockHitResult) {
            BlockPos blockPos = blockHitResult.getBlockPos().relative(blockHitResult.getDirection());
            if (BlockFinder.canBeReplaced(this.level(), blockPos)) {
                center = Vec3.atCenterOf(blockPos);
            }
        } else if (result instanceof EntityHitResult entityHitResult) {
            Entity entity = entityHitResult.getEntity();
            center = Vec3.atCenterOf(entity.blockPosition());
        }

        LivingEntity owner = this.getOwner();
        Entity source = owner != null ? owner : this;
        DamageSource damageSource = this.damageSources().explosion(this, owner);
        MobUtil.explosionDamage(this.level(), source, damageSource,
                center.x, center.y, center.z, this.explosionPower, 0.0F);

        int ignite = this.igniteSeconds();
        if (ignite > 0) {
            float radius = this.explosionPower;
            if (SpellConfig.SpellExplosionDouble.get()) {
                radius *= 2.0F;
            }
            double radiusSqr = (double) radius * (double) radius;
            for (Entity entity : SpellExplosion.explosionRangeEntities(this.level(), source, center.x, center.y, center.z, this.explosionPower)) {
                if (entity instanceof LivingEntity living && living.isAlive() && living != owner
                        && !MobUtil.areAllies(source, living) && living.distanceToSqr(center) <= radiusSqr) {
                    living.setSecondsOnFire(ignite);
                }
            }
        }

        ServerLevel serverLevel = (ServerLevel) this.level();
        ServerParticleUtil.addParticlesAroundSelf(serverLevel, ModParticleTypes.BIG_FIRE.get(), this);
        ColorUtil colorUtil = new ColorUtil(14523414);
        serverLevel.sendParticles(new CircleExplodeParticleOption(
                        colorUtil.red, colorUtil.green, colorUtil.blue, this.explosionPower + 1.0F, 1),
                center.x, BlockFinder.moveDownToGround(this), center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        ServerParticleUtil.circularParticles(serverLevel, ModParticleTypes.BIG_FIRE_GROUND.get(),
                center.x, this.getY() + 0.25D, center.z, 0.0D, 0.0D, 0.0D, this.explosionPower);
        DustCloudParticleOption darkCloud =
                new DustCloudParticleOption(new Vector3f(Vec3.fromRGB24(8021604).toVector3f()), 1.0F);
        DustCloudParticleOption lightCloud =
                new DustCloudParticleOption(new Vector3f(Vec3.fromRGB24(15508116).toVector3f()), 1.0F);
        for (int i = 0; i < 2; ++i) {
            ServerParticleUtil.circularParticles(serverLevel, darkCloud,
                    center.x, this.getY() + 0.25D, center.z, 0.0D, 0.14D, 0.0D, this.explosionPower / 2.0F);
        }
        ServerParticleUtil.circularParticles(serverLevel, lightCloud,
                center.x, this.getY() + 0.25D, center.z, 0.0D, 0.14D, 0.0D, this.explosionPower / 2.0F);

        this.playSound(SoundEvents.GENERIC_EXPLODE, 4.0F, 1.0F);

        this.spawnMinions(serverLevel, center, owner);
        this.discard();
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        LivingEntity owner = this.getOwner();
        if (owner != null) {
            if (entity == owner) {
                return false;
            }
            if (owner instanceof Mob mob && mob.getTarget() == entity) {
                return super.canHitEntity(entity);
            }
            if (MobUtil.areAllies(owner, entity)) {
                return false;
            }
            if (entity instanceof IOwned ownedEntity && owner instanceof IOwned ownedOwner) {
                return !MobUtil.ownerStack(ownedEntity, ownedOwner);
            }
        }
        return super.canHitEntity(entity);
    }
}

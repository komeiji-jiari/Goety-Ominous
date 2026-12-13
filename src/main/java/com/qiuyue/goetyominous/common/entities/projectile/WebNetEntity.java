package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MobUtil;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;

public class WebNetEntity extends Projectile {

    private static final EntityDataAccessor<Float> ATTACH_POINT_X =
            SynchedEntityData.defineId(WebNetEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> ATTACH_POINT_Y =
            SynchedEntityData.defineId(WebNetEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> ATTACH_POINT_Z =
            SynchedEntityData.defineId(WebNetEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> CAUGHT =
            SynchedEntityData.defineId(WebNetEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> PULL_STARTED =
            SynchedEntityData.defineId(WebNetEntity.class, EntityDataSerializers.BOOLEAN);

    private static final double ATTACH_FRONT = 1.0D;
    private static final double ATTACH_UP = 1.0D;
    private static final double CATCH_INFLATE = 1.0D;
    private static final double CATCH_DAMAGE_FACTOR = 1.0D / 3.0D;
    private static final double ARRIVE_DIST_SQR = 12.25D;
    private static final int MISS_RETURN_TICKS = 40;
    private static final int HARD_LIFETIME = 300;
    private static final int PULL_TIMEOUT = 100;

    public double accelerationX;
    public double accelerationY;
    public double accelerationZ;
    private boolean shouldReturn;
    private LivingEntity pullingEntity;
    private int pullPower;
    private int pullStartTick;

    public WebNetEntity(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        this.noPhysics = true;
        this.noCulling = true;
        this.setNoGravity(true);
        this.setInvulnerable(true);
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(ATTACH_POINT_X, 0.0F);
        this.entityData.define(ATTACH_POINT_Y, 0.0F);
        this.entityData.define(ATTACH_POINT_Z, 0.0F);
        this.entityData.define(CAUGHT, false);
        this.entityData.define(PULL_STARTED, false);
    }

    @Override
    public void tick() {
        this.noPhysics = true;
        this.setNoGravity(true);
        this.setInvulnerable(true);
        LivingEntity shooter = this.getShooter();
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    new ItemParticleOption(ParticleTypes.ITEM, Items.COBWEB.getDefaultInstance()),
                    this.getX(), this.getY(), this.getZ(), 2, 0.1D, 0.1D, 0.1D, 0.02D);
        }
        if (!this.shouldReturn && !this.isCaught()) {
            this.tryCatch(shooter);
        }
        if (!this.level().isClientSide && shooter != null && shooter.isAlive()) {
            this.updateAttachPoint(shooter);
        }
        if (this.isCaught()) {
            LivingEntity victim = this.pullingEntity;
            if (victim != null && victim.isAlive()) {
                this.setPos(victim.getBoundingBox().getCenter());
                this.setDeltaMovement(Vec3.ZERO);
                if (this.isPulling()) {
                    this.pull(victim);
                    if (!this.level().isClientSide && shooter != null) {
                        if (this.tickCount - this.pullStartTick > PULL_TIMEOUT) {
                            this.resolve(null);
                            return;
                        }
                        if (this.distanceToSqr(shooter) < ARRIVE_DIST_SQR) {
                            this.zeroMotion(victim);
                            this.resolve(victim);
                            return;
                        }
                    }
                } else if (!this.level().isClientSide) {
                    this.hold(victim);
                }
            } else if (!this.level().isClientSide) {
                this.setCaught(false);
                this.resolve(null);
                return;
            }
        } else {
            if (this.tickCount > MISS_RETURN_TICKS) {
                this.shouldReturn = true;
            }
            if (this.shouldReturn && shooter != null) {
                this.flyHome(shooter);
                if (this.isRemoved()) {
                    return;
                }
            } else if (!this.shouldReturn) {
                this.setDeltaMovement(this.accelerationX, this.accelerationY, this.accelerationZ);
                this.move(MoverType.SELF, this.getDeltaMovement());
            }
        }
        if (!this.level().isClientSide) {
            if (this.tickCount >= HARD_LIFETIME) {
                this.resolve(null);
                return;
            }
            if (shooter == null || !shooter.isAlive()) {
                this.resolve(null);
                return;
            }
        }
        super.tick();
    }

    private void tryCatch(@Nullable LivingEntity shooter) {
        AABB box = this.getBoundingBox().inflate(CATCH_INFLATE);
        List<LivingEntity> candidates = this.level().getEntitiesOfClass(LivingEntity.class, box, Entity::isAlive);
        for (LivingEntity living : candidates) {
            if (living == shooter || living.isInvulnerable() || living.isSpectator()) {
                continue;
            }
            if (living instanceof IOwned owned && owned.getTrueOwner() == shooter) {
                continue;
            }
            if (shooter != null && (MobUtil.areAllies(shooter, living)
                    || shooter instanceof Mob mob && !mob.canAttack(living))) {
                continue;
            }
            this.pullingEntity = living;
            if (!this.level().isClientSide) {
                this.setCaught(true);
                float catchDamage = (float) (AttributesConfig.BroodMotherDamage.get() * CATCH_DAMAGE_FACTOR);
                if (shooter != null) {
                    catchDamage = (float) (shooter.getAttributeValue(Attributes.ATTACK_DAMAGE) / 3.0D);
                }
                living.hurt(this.damageSources().thrown(living, shooter != null ? shooter : this), catchDamage);
                this.playSound(ModSounds.SPIDER_WEB.get(), 1.0F, 0.8F + this.random.nextFloat() * 0.4F);
            }
            break;
        }
    }

    private void hold(LivingEntity victim) {
        victim.setDeltaMovement(Vec3.ZERO);
        victim.hurtMarked = true;
    }

    private void pull(LivingEntity victim) {
        if (!this.level().isClientSide && this.tickCount % 10 == 0) {
            this.playSound(ModSounds.SPIDER_SPIT.get(), 1.0F, 0.8F + this.random.nextFloat() * 0.4F);
        }
        this.pullPower += 2;
        Vec3 attach = this.getAttachPoint();
        double dx = attach.x - victim.getX();
        double dy = attach.y - victim.getY();
        double dz = attach.z - victim.getZ();
        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (dist < 1.0E-4D) {
            return;
        }
        float power = (float) this.pullPower / 80.0F;
        Vec3 motion = victim.getDeltaMovement().add(
                dx / dist * power * 0.2D, dy / dist * power * 0.2D, dz / dist * power * 0.2D);
        victim.hurtMarked = true;
        victim.setDeltaMovement(motion);
        victim.lerpMotion(motion.x, motion.y, motion.z);
    }

    private void zeroMotion(LivingEntity victim) {
        victim.setDeltaMovement(Vec3.ZERO);
        victim.hurtMarked = true;
        if (victim instanceof ServerPlayer serverPlayer) {
            serverPlayer.connection.send(new ClientboundSetEntityMotionPacket(victim.getId(), Vec3.ZERO));
        }
    }

    private void flyHome(LivingEntity shooter) {
        Vec3 attach = this.getAttachPoint();
        double dx = this.getX() - attach.x;
        double dy = this.getY() - attach.y;
        double dz = this.getZ() - attach.z;
        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (dist > 1.0E-4D) {
            this.setAcceleration(-(dx / dist) * 10.0D * 0.2D, -(dy / dist) * 10.0D * 0.2D,
                    -(dz / dist) * 10.0D * 0.2D);
        }
        this.setDeltaMovement(this.accelerationX, this.accelerationY, this.accelerationZ);
        this.move(MoverType.SELF, this.getDeltaMovement());
        if (this.distanceToSqr(shooter) < ARRIVE_DIST_SQR) {
            this.resolve(null);
        }
    }

    private void resolve(@Nullable LivingEntity victim) {
        if (this.level().isClientSide) {
            return;
        }
        if (this.getOwner() instanceof WebNetUser user) {
            user.onWebNetResolved(this, victim);
        }
        this.setCaught(false);
        this.discard();
    }

    public void startPull() {
        if (this.level().isClientSide || this.entityData.get(PULL_STARTED) || !this.isCaught()) {
            return;
        }
        this.entityData.set(PULL_STARTED, true);
        this.pullStartTick = this.tickCount;
        this.pullPower = 0;
    }

    public boolean isPulling() {
        return this.entityData.get(PULL_STARTED);
    }

    @Nullable
    public LivingEntity getShooter() {
        return this.getOwner() instanceof LivingEntity living ? living : null;
    }

    public void updateAttachPoint(LivingEntity shooter) {
        double yaw = Math.toRadians(-shooter.getYRot());
        double headYaw = Math.toRadians(-shooter.yHeadRot);
        double pitch = Math.toRadians(-shooter.getXRot());
        double x = shooter.getX() + 0.8D * Math.sin(yaw)
                + ATTACH_FRONT * Math.sin(headYaw) * Math.cos(pitch);
        double z = shooter.getZ() + 0.8D * Math.cos(yaw)
                + ATTACH_FRONT * Math.cos(headYaw) * Math.cos(pitch);
        this.setAttachPoint(x, shooter.getY() + ATTACH_UP, z);
    }

    public void setAttachPoint(double x, double y, double z) {
        this.entityData.set(ATTACH_POINT_X, (float) x);
        this.entityData.set(ATTACH_POINT_Y, (float) y);
        this.entityData.set(ATTACH_POINT_Z, (float) z);
    }

    public Vec3 getAttachPoint() {
        return new Vec3(this.entityData.get(ATTACH_POINT_X), this.entityData.get(ATTACH_POINT_Y),
                this.entityData.get(ATTACH_POINT_Z));
    }

    public void setAcceleration(double x, double y, double z) {
        this.accelerationX = x;
        this.accelerationY = y;
        this.accelerationZ = z;
    }

    public boolean isCaught() {
        return this.entityData.get(CAUGHT);
    }

    public void setCaught(boolean caught) {
        this.entityData.set(CAUGHT, caught);
    }

    public boolean isReturning() {
        return this.shouldReturn;
    }

    @Nullable
    public LivingEntity getPullingEntity() {
        return this.pullingEntity;
    }

    public static boolean isCaughtByWebNet(LivingEntity entity) {
        return !entity.level().getEntitiesOfClass(WebNetEntity.class, entity.getBoundingBox().inflate(1.5D),
                net -> net.isCaught() && !net.isRemoved()
                        && (net.getPullingEntity() == entity || net.distanceToSqr(entity) < 4.0D)).isEmpty();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.FELL_OUT_OF_WORLD) || source.is(DamageTypes.GENERIC_KILL)) {
            if (!this.level().isClientSide) {
                this.discard();
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        return false;
    }

    @Override
    public void push(Entity entity) {
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distSqr) {
        return distSqr < 1024.0D;
    }

    public interface WebNetUser {
        void onWebNetResolved(WebNetEntity net, @Nullable LivingEntity victim);
    }
}

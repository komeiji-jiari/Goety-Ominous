package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.common.entities.projectiles.SpellHurtingProjectile;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.network.ModNetwork;
import com.qiuyue.goetyominous.common.network.SSoulBoltImpactPacket;
import com.qiuyue.goetyominous.common.network.SSoulBoltTrailPacket;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PacketDistributor;

import java.util.Optional;

public class SharpSoulBolt extends SpellHurtingProjectile {

    private static final float DRAG = 0.98F;
    private static final double MAX_RANGE = 256.0D;
    private static final double MIN_SPEED_SQR = 0.125D;
    private static final double MAGNET_RANGE = 128.0D;
    private static final double MAGNET_ANGLE = Math.toRadians(5.0D);
    private static final double MAGNET_TURN = Math.toRadians(2.5D);
    private Vec3 spawnPos;
    private boolean explosive;
    private float explosionDamage;
    private int explosionRadius;
    private boolean magnet;
    private boolean magnetInitialized;
    private Vec3 magnetBase;
    private Entity magnetTarget;

    public SharpSoulBolt(EntityType<? extends AbstractHurtingProjectile> type, Level level) {
        super(type, level);
    }

    public SharpSoulBolt(Level level, LivingEntity owner) {
        this(ModEntityTypes.SHARP_SOUL_BOLT.get(), level);
        this.setOwner(owner);
    }

    public void setExplosion(float damage, int radius) {
        this.explosive = radius > 0;
        this.explosionDamage = damage;
        this.explosionRadius = radius;
    }

    public void setMagnet(boolean magnet) {
        this.magnet = magnet;
    }

    @Override
    protected float getInertia() {
        return DRAG;
    }

    @Override
    public float getGravity() {
        return 0.0F;
    }

    @Override
    public void tick() {
        boolean client = this.level().isClientSide;
        if (!client) {
            if (this.spawnPos == null) {
                this.spawnPos = this.position();
            }
            if (this.magnet) {
                this.applyMagnetSteering();
            }
            Vec3 next = this.position().add(this.getDeltaMovement());
            if (next.distanceToSqr(this.spawnPos) > MAX_RANGE * MAX_RANGE) {
                this.discard();
                return;
            }
        }
        Vec3 from = client ? null : this.position();
        super.tick();
        if (!client && !this.isRemoved()) {
            Vec3 to = this.position();
            if (from.distanceToSqr(to) > 1.0E-9D) {
                Vec3 visualFrom = from;
                Vec3 visualTo = to;
                if (this.tickCount < 5) {
                    Vec3 right = to.subtract(from).cross(new Vec3(0.0D, 1.0D, 0.0D));
                    right = right.lengthSqr() < 1.0E-6D ? new Vec3(1.0D, 0.0D, 0.0D) : right.normalize();
                    Vec3 offset = new Vec3(0.0D, -0.25D, 0.0D).add(right.scale(0.25D));
                    float f0 = this.tickCount / 5.0F;
                    float f1 = (this.tickCount + 1) / 5.0F;
                    visualFrom = from.add(offset.scale(1.0D - f0));
                    visualTo = to.add(offset.scale(1.0D - f1));
                }
                this.sendTrail(visualFrom, visualTo);
            }
            if (this.getDeltaMovement().lengthSqr() < MIN_SPEED_SQR) {
                this.discard();
            }
        }
    }

    private void applyMagnetSteering() {
        if (!this.magnetInitialized) {
            this.magnetInitialized = true;
            Vec3 motion = this.getDeltaMovement();
            if (motion.lengthSqr() < 1.0E-6D) {
                return;
            }
            this.magnetBase = motion.normalize();
            this.magnetTarget = this.findMagnetTarget(this.magnetBase);
        }
        if (this.magnetTarget == null || this.magnetTarget.isRemoved()
                || !this.magnetTarget.isAlive() || !this.canHitEntity(this.magnetTarget)) {
            this.magnetTarget = null;
            return;
        }
        Vec3 motion = this.getDeltaMovement();
        double speed = motion.length();
        if (speed < 1.0E-6D) {
            return;
        }
        Vec3 current = motion.scale(1.0D / speed);
        Vec3 aim = this.getMagnetAim(this.magnetTarget).subtract(this.position());
        if (aim.lengthSqr() < 1.0E-6D) {
            return;
        }
        Vec3 desired = aim.normalize();
        if (magnetAngle(this.magnetBase, desired) > MAGNET_ANGLE) {
            desired = magnetRotate(this.magnetBase, desired, MAGNET_ANGLE);
        }
        Vec3 steered = magnetRotate(current, desired, MAGNET_TURN);
        if (magnetAngle(this.magnetBase, steered) > MAGNET_ANGLE) {
            steered = magnetRotate(this.magnetBase, steered, MAGNET_ANGLE);
        }
        this.setDeltaMovement(steered.scale(speed));
    }

    private Entity findMagnetTarget(Vec3 direction) {
        double width = Math.tan(MAGNET_ANGLE) * MAGNET_RANGE + 2.0D;
        AABB area = this.getBoundingBox()
                .expandTowards(direction.scale(MAGNET_RANGE))
                .inflate(width);
        Entity best = null;
        double bestAngle = MAGNET_ANGLE + 1.0E-4D;
        for (Entity entity : this.level().getEntities(this, area, this::canHitEntity)) {
            if (!(entity instanceof LivingEntity) || !entity.isAlive()) {
                continue;
            }
            Vec3 center = entity.getBoundingBox().getCenter();
            Vec3 to = center.subtract(this.position());
            double distance = to.length();
            if (distance < 0.5D || distance > MAGNET_RANGE) {
                continue;
            }
            double dot = direction.dot(to.scale(1.0D / distance));
            if (dot <= 0.0D) {
                continue;
            }
            double angle = Math.acos(Mth.clamp(dot, -1.0D, 1.0D));
            if (angle >= bestAngle) {
                continue;
            }
            if (!this.hasMagnetSight(center)) {
                continue;
            }
            bestAngle = angle;
            best = entity;
        }
        return best;
    }

    private boolean hasMagnetSight(Vec3 point) {
        BlockHitResult hit = this.level().clip(new ClipContext(this.position(), point,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        return hit.getType() == HitResult.Type.MISS;
    }

    private Vec3 getMagnetAim(Entity target) {
        Vec3 center = target.getBoundingBox().getCenter();
        double speed = Math.max(this.getDeltaMovement().length(), 1.0E-6D);
        double lead = Mth.clamp(this.position().distanceTo(center) / speed, 0.0D, 10.0D);
        return center.add(target.getDeltaMovement().scale(lead));
    }

    private static double magnetAngle(Vec3 a, Vec3 b) {
        return Math.acos(Mth.clamp(a.dot(b), -1.0D, 1.0D));
    }

    private static Vec3 magnetRotate(Vec3 from, Vec3 to, double maxAngle) {
        double dot = Mth.clamp(from.dot(to), -1.0D, 1.0D);
        if (Math.acos(dot) <= maxAngle) {
            return to;
        }
        Vec3 perpendicular = to.subtract(from.scale(dot));
        if (perpendicular.lengthSqr() < 1.0E-8D) {
            return from;
        }
        return from.scale(Math.cos(maxAngle))
                .add(perpendicular.normalize().scale(Math.sin(maxAngle)))
                .normalize();
    }

    private void sendTrail(Vec3 from, Vec3 to) {
        SSoulBoltTrailPacket packet = new SSoulBoltTrailPacket(this.getId(), from, to);
        if (this.getOwner() instanceof ServerPlayer owner) {
            ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> owner), packet);
        }
        ModNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> this), packet);
    }

    @Override
    public void hitDetection() {
        if (this.level().isClientSide) {
            return;
        }
        Vec3 delta = this.getDeltaMovement();
        double length = delta.length();
        if (length < 1.0E-6D) {
            return;
        }
        int steps = Mth.clamp((int) Math.ceil(length * 4.0D), 1, 64);
        Vec3 step = delta.scale(1.0D / steps);
        Vec3 from = this.position();
        for (int i = 0; i < steps; i++) {
            Vec3 to = from.add(step);
            BlockHitResult blockHit = this.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            Vec3 end = blockHit.getType() == HitResult.Type.MISS ? to : blockHit.getLocation();
            EntityHitResult entityHit = this.findEntityHit(from, end);
            if (entityHit != null) {
                this.onHit(entityHit);
                return;
            }
            if (blockHit.getType() != HitResult.Type.MISS) {
                this.onHit(blockHit);
                return;
            }
            from = to;
        }
    }

    private EntityHitResult findEntityHit(Vec3 from, Vec3 to) {
        EntityHitResult nearest = null;
        double nearestDist = Double.MAX_VALUE;
        AABB search = new AABB(from, to).inflate(1.0D);
        for (Entity target : this.level().getEntities(this, search, this::canHitEntity)) {
            AABB box = target.getBoundingBox().inflate(0.25D)
                    .expandTowards(target.getDeltaMovement().scale(3.0D));
            Optional<Vec3> hit = box.clip(from, to);
            if (hit.isEmpty()) {
                continue;
            }
            double dist = from.distanceToSqr(hit.get());
            if (dist < nearestDist) {
                nearestDist = dist;
                nearest = new EntityHitResult(target, hit.get());
            }
        }
        return nearest;
    }

    @Override
    public void travel() {
        if (!this.isRemoved()) {
            super.travel();
        }
    }

    @Override
    public void trailParticle() {
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.level().isClientSide) {
            return;
        }
        if (this.explosive) {
            this.soulExplode(result.getLocation());
            return;
        }
        Entity target = result.getEntity();
        Entity owner = this.getOwner();
        float damage = this.getExtraDamage();
        boolean hurt;
        if (owner instanceof LivingEntity living) {
            hurt = target.hurt(target.damageSources().indirectMagic(this, living), damage);
        } else {
            hurt = target.hurt(target.damageSources().magic(), damage);
        }
        if (hurt && target instanceof LivingEntity livingTarget) {
            double x = owner != null ? owner.getX() : this.getX();
            double z = owner != null ? owner.getZ() : this.getZ();
            livingTarget.knockback(1.0D, x - target.getX(), z - target.getZ());
        }
    }

    private void soulExplode(Vec3 hit) {
        Entity owner = this.getOwner();
        Entity source = owner != null ? owner : this;
        MobUtil.explosionDamage(this.level(), source,
                ModDamageSource.indirectSoul(this, owner),
                hit.x, hit.y, hit.z, this.explosionRadius, this.explosionDamage);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide && this.explosive && result instanceof BlockHitResult blockHit) {
            this.soulExplode(blockHit.getLocation());
        }
        int impactRadius = this.explosive ? this.explosionRadius : 0;
        Vec3 hit = result.getLocation();
        this.level().playSound(null, hit.x, hit.y, hit.z,
                (impactRadius > 0 ? ModSounds.SOUL_EXPLODE : ModSounds.BOLT_IMPACT).get(),
                SoundSource.PLAYERS, 1.0F, 1.0F);
        if (!this.level().isClientSide) {
            if (this.position().distanceToSqr(hit) > 1.0E-9D) {
                this.sendTrail(this.position(), hit);
            }
            Vec3 normal;
            if (result instanceof BlockHitResult blockHit) {
                normal = new Vec3(blockHit.getDirection().getStepX(), blockHit.getDirection().getStepY(),
                        blockHit.getDirection().getStepZ());
            } else {
                Vec3 motion = this.getDeltaMovement();
                normal = motion.lengthSqr() < 1.0E-6D ? new Vec3(0.0D, 1.0D, 0.0D) : motion.normalize().scale(-1.0D);
            }
            SSoulBoltImpactPacket packet = new SSoulBoltImpactPacket(hit, this.getDeltaMovement(), normal,
                    this.getExtraDamage(), impactRadius, this.getUUID().getMostSignificantBits());
            if (this.getOwner() instanceof ServerPlayer serverPlayer) {
                ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> serverPlayer), packet);
            }
            ModNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> this), packet);
            this.discard();
        }
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        return false;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}

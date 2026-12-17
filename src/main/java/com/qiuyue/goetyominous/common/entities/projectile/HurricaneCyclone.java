package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.common.entities.projectiles.AbstractCyclone;
import com.Polarice3.Goety.common.entities.projectiles.Cyclone;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

public class HurricaneCyclone extends Cyclone {
    private static final double SPEED = 0.14D;
    private static final EntityDataAccessor<Boolean> DATA_HELD = SynchedEntityData.defineId(HurricaneCyclone.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> DATA_HEADING_X = SynchedEntityData.defineId(HurricaneCyclone.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DATA_HEADING_Y = SynchedEntityData.defineId(HurricaneCyclone.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DATA_HEADING_Z = SynchedEntityData.defineId(HurricaneCyclone.class, EntityDataSerializers.FLOAT);

    public HurricaneCyclone(EntityType<? extends AbstractCyclone> type, Level level) {
        super(type, level);
    }

    public HurricaneCyclone(Level level, LivingEntity shooter) {
        this(ModEntityTypes.HURRICANE_CYCLONE.get(), level);
        this.moveTo(shooter.getX(), shooter.getY(), shooter.getZ(), this.getYRot(), this.getXRot());
        this.reapplyPosition();
        this.setOwner((Entity) shooter);
        this.setOwner(shooter);
        this.setRot(shooter.getYRot(), shooter.getXRot());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_HELD, true);
        this.entityData.define(DATA_HEADING_X, 0.0F);
        this.entityData.define(DATA_HEADING_Y, 0.0F);
        this.entityData.define(DATA_HEADING_Z, 0.0F);
    }

    private boolean isHeld() {
        return this.entityData.get(DATA_HELD);
    }

    private Vec3 heading() {
        return new Vec3(this.entityData.get(DATA_HEADING_X), this.entityData.get(DATA_HEADING_Y), this.entityData.get(DATA_HEADING_Z));
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    public void hold(Vec3 anchor) {
        this.entityData.set(DATA_HELD, true);
        this.setDeltaMovement(Vec3.ZERO);
        this.setPos(anchor.x, anchor.y, anchor.z);
    }

    public void launch(Vec3 direction) {
        this.entityData.set(DATA_HELD, false);
        this.aim(direction);
    }

    private void aim(Vec3 direction) {
        if (direction.lengthSqr() > 1.0E-6D) {
            Vec3 normalized = direction.normalize();
            this.entityData.set(DATA_HEADING_X, (float) normalized.x);
            this.entityData.set(DATA_HEADING_Y, (float) normalized.y);
            this.entityData.set(DATA_HEADING_Z, (float) normalized.z);
        }
    }

    @Override
    public void fakeRemove(double x, double y, double z) {
        this.aim(new Vec3(x, y, z));
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide) {
            LivingEntity owner = this.getTrueOwner();
            if (owner == null || !owner.isAlive()) {
                this.discard();
                return;
            }
        }
        if (this.isHeld()) {
            this.setDeltaMovement(Vec3.ZERO);
        } else {
            Vec3 delta = this.heading().scale(SPEED);
            this.setDeltaMovement(delta);
            if (delta.lengthSqr() > 1.0E-6D) {
                ProjectileUtil.rotateTowardsMovement(this, 0.2F);
            }
        }
        super.tick();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        Vec3 heading = this.heading();
        tag.putBoolean("Held", this.isHeld());
        tag.putDouble("HeadingX", heading.x);
        tag.putDouble("HeadingY", heading.y);
        tag.putDouble("HeadingZ", heading.z);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(DATA_HELD, tag.getBoolean("Held"));
        this.entityData.set(DATA_HEADING_X, (float) tag.getDouble("HeadingX"));
        this.entityData.set(DATA_HEADING_Y, (float) tag.getDouble("HeadingY"));
        this.entityData.set(DATA_HEADING_Z, (float) tag.getDouble("HeadingZ"));
    }
}

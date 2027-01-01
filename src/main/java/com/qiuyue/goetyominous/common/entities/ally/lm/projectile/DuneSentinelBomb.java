package com.qiuyue.goetyominous.common.entities.ally.lm.projectile;

import com.qiuyue.goetyominous.common.entities.ally.lm.DuneSentinelServant;
import com.qiuyue.goetyominous.compat.lm.LmScreenShake;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import com.Polarice3.Goety.common.entities.projectiles.SpellThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

public class DuneSentinelBomb extends SpellThrowableProjectile {

    public DuneSentinelBomb(EntityType<? extends DuneSentinelBomb> type, Level world) {
        super(type, world);
    }

    public DuneSentinelBomb(EntityType<? extends DuneSentinelBomb> type, Level world, LivingEntity thrower) {
        super(type, thrower, world);
        this.setOwner(thrower);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (this.level().isClientSide) {
            return;
        }
        Entity entity = result.getEntity();
        Entity ownerEntity = this.getOwner();
        if (ownerEntity instanceof LivingEntity owner) {
            if (entity == owner || entity instanceof DuneSentinelServant || ServantAllyUtil.areAllied(owner, entity)) {
                return;
            }
            boolean flag = entity.hurt(this.damageSources().thrown(this, owner), 8.0F);
            if (!flag) {
                return;
            }
        }
        if (entity instanceof DuneSentinelServant) {
            return;
        }
        entity.hurt(this.damageSources().thrown(this, null), 8.0F);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (this.getOwner() instanceof Player) {
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), 3.0F, false, Level.ExplosionInteraction.NONE);
        } else {
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), 2.0F, false, Level.ExplosionInteraction.NONE);
        }
        LmScreenShake.shake(this.level(), this.position(), 40.0F, 0.3F, 0, 20);
        this.discard();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            Vec3 vec3 = this.getDeltaMovement();
            this.level().addParticle(ParticleTypes.FLAME, this.getX() - vec3.x, this.getY() - vec3.y, this.getZ() - vec3.z, 0.0, 0.0, 0.0);
            BlockState sandState = Blocks.SAND.defaultBlockState();
            this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, sandState), this.getX() - vec3.x, this.getY() - vec3.y, this.getZ() - vec3.z, 0.0, 0.0, 0.0);
            this.level().addParticle(ParticleTypes.SMOKE, this.getX() - vec3.x, this.getY() - vec3.y, this.getZ() - vec3.z, 0.0, 0.0, 0.0);
        }
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}

package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.hostile.BoneLord;
import com.Polarice3.Goety.common.entities.hostile.SkullLord;
import com.Polarice3.Goety.common.entities.projectiles.ExplosiveProjectile;
import com.Polarice3.Goety.config.SpellConfig;
import com.Polarice3.Goety.utils.CuriosFinder;
import com.Polarice3.Goety.utils.ExplosionUtil;
import com.Polarice3.Goety.utils.LootingExplosion;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.WandUtil;
import com.qiuyue.goetyominous.client.render.GraveColossusSkullTextures;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;

public class GraveColossusSkull extends ExplosiveProjectile {
    private static final EntityDataAccessor<Integer> DATA_TYPE_ID = SynchedEntityData.defineId(GraveColossusSkull.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> Y_ROT_VISUAL = SynchedEntityData.defineId(GraveColossusSkull.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> X_ROT_VISUAL = SynchedEntityData.defineId(GraveColossusSkull.class, EntityDataSerializers.FLOAT);
    public boolean isPowered;
    private boolean exploding = false;

    public GraveColossusSkull(EntityType<? extends ExplosiveProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public GraveColossusSkull(LivingEntity shooter, double xPower, double yPower, double zPower, Level level) {
        super(ModEntityTypes.GRAVE_COLOSSUS_SKULL.get(), shooter, xPower, yPower, zPower, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_TYPE_ID, 9);
        this.entityData.define(Y_ROT_VISUAL, 0.0F);
        this.entityData.define(X_ROT_VISUAL, 0.0F);
    }

    @Override
    public void defaultExplosionAndDamage() {
        this.entityData.define(DATA_EXPLOSION, 1.0F);
        this.entityData.define(DATA_DAMAGE, SpellConfig.HauntedSkullDamage.get().floatValue() * WandUtil.damageMultiply());
    }

    public ResourceLocation getResourceLocation() {
        return GraveColossusSkullTextures.TEXTURES.getOrDefault(this.getAnimation(), GraveColossusSkullTextures.TEXTURES.get(9));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putFloat("VisualYRot", this.getYRotVisual());
        compound.putFloat("VisualXRot", this.getXRotVisual());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("VisualYRot")) {
            this.setYRotVisual(compound.getFloat("VisualYRot"));
            this.setXRotVisual(compound.getFloat("VisualXRot"));
            this.setYRot(compound.getFloat("VisualYRot"));
            this.setXRot(compound.getFloat("VisualXRot"));
        }
    }

    public float getYRotVisual() {
        return this.entityData.get(Y_ROT_VISUAL);
    }

    public void setYRotVisual(float yRot) {
        this.entityData.set(Y_ROT_VISUAL, yRot);
    }

    public float getXRotVisual() {
        return this.entityData.get(X_ROT_VISUAL);
    }

    public void setXRotVisual(float xRot) {
        this.entityData.set(X_ROT_VISUAL, xRot);
    }

    @Override
    public void setYRot(float yRot) {
        super.setYRot(yRot);
        this.setYRotVisual(yRot);
    }

    @Override
    public void setXRot(float xRot) {
        super.setXRot(xRot);
        this.setXRotVisual(xRot);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            Vec3 vector3d = this.getDeltaMovement();
            double d0 = this.getX() + vector3d.x;
            double d1 = this.getY() + vector3d.y;
            double d2 = this.getZ() + vector3d.z;
            if (this.getAnimation() < 16) {
                this.setAnimation(this.getAnimation() + 1);
            } else {
                this.setAnimation(9);
            }
            for (int j = 0; j < 2; ++j) {
                this.level().addParticle(ModParticleTypes.SMALL_NECRO_FIRE.get(), d0 + this.random.nextGaussian() * 0.3D, d1 + this.random.nextGaussian() * 0.3D, d2 + this.random.nextGaussian() * 0.3D, 0.0D, 0.0D, 0.0D);
            }
        } else if (this.isUpgraded()) {
            this.level().broadcastEntityEvent(this, (byte) 4);
        } else {
            this.level().broadcastEntityEvent(this, (byte) 5);
        }
    }

    public int getAnimation() {
        return this.entityData.get(DATA_TYPE_ID);
    }

    public void setAnimation(int animation) {
        this.entityData.set(DATA_TYPE_ID, animation);
    }

    public boolean isPowered() {
        return this.isPowered;
    }

    public void setDamage(double damage) {
        this.entityData.set(DATA_DAMAGE, (float) damage);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide) {
            Entity target = result.getEntity();
            Entity owner = this.getOwner();
            float enchantment = this.getExtraDamage();
            int flaming = this.getFiery();
            if (owner instanceof LivingEntity livingentity) {
                boolean flag = target.hurt(this.damageSources().indirectMagic(this, livingentity), this.getDamage() + enchantment);
                if (livingentity instanceof SkullLord && target instanceof BoneLord) {
                    flag = false;
                }
                if (flag) {
                    if (target.isAlive()) {
                        this.doEnchantDamageEffects(livingentity, target);
                        if (flaming != 0) {
                            target.setSecondsOnFire(5 * flaming);
                        }
                    } else {
                        livingentity.heal(1.0F);
                    }
                    if (target instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(GoetyEffects.SOUL_BURN.get(), MathHelper.secondsToTicks(5)));
                    }
                }
            } else {
                target.hurt(this.damageSources().magic(), this.getDamage());
            }
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        this.explode();
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        if (this.getOwner() != null) {
            if (entity == this.getOwner()) {
                return false;
            }
            Entity owner = this.getOwner();
            if (owner instanceof Mob mob && mob.getTarget() == entity) {
                return super.canHitEntity(entity);
            }
            if (MobUtil.areAllies(owner, entity)) {
                return false;
            }
            if (entity instanceof IOwned owned0 && owner instanceof IOwned owned1) {
                return !MobUtil.ownerStack(owned0, owned1);
            }
        }
        if (this.isUpgraded() && entity instanceof AbstractHurtingProjectile) {
            return false;
        }
        return super.canHitEntity(entity);
    }

    public void explode() {
        if (this.exploding || this.isRemoved()) {
            return;
        }
        this.exploding = true;
        if (!this.level().isClientSide) {
            Entity owner = this.getOwner();
            boolean flaming = this.getFiery() > 0;
            boolean damaging = owner instanceof Player || owner instanceof IOwned iOwned && iOwned.getMasterOwner() instanceof Player
                    ? SpellConfig.HauntedSkullGriefing.get()
                    : ForgeEventFactory.getMobGriefingEvent(this.level(), this);
            if (!damaging) {
                flaming = false;
            }
            Explosion.BlockInteraction explodeMode = Explosion.BlockInteraction.KEEP;
            if (this.isDangerous()) {
                explodeMode = damaging ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.KEEP;
            }
            LootingExplosion.Mode lootMode = CuriosFinder.hasWanting(owner) ? LootingExplosion.Mode.LOOT : LootingExplosion.Mode.REGULAR;
            ExplosionUtil.lootExplode(this.level(), this, this.getX(), this.getY(), this.getZ(), this.getExplosionPower(), flaming, explodeMode, lootMode);
            this.discard();
        }
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean isOnFire() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.exploding || this.isRemoved()) {
            return false;
        }
        if (this.isUpgraded()) {
            return false;
        }
        this.explode();
        this.markHurt();
        return !this.isInvulnerableTo(source);
    }

    @Override
    protected ParticleOptions getTrailParticle() {
        return ParticleTypes.LARGE_SMOKE;
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 4) {
            this.isPowered = true;
        } else if (id == 5) {
            this.isPowered = false;
        } else {
            super.handleEntityEvent(id);
        }
    }
}

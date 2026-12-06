package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.client.particles.SmashParticleOption;
import com.Polarice3.Goety.client.particles.SoulSummonVFX;
import com.Polarice3.Goety.client.particles.SphereExplodeParticleOption;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.projectiles.NecroticPool;
import com.Polarice3.Goety.common.entities.projectiles.Ripple;
import com.Polarice3.Goety.common.entities.projectiles.SoulBomb;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.SpellExplosion;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class SoulBombProjectile extends SoulBomb {

    private float explosionRadius = 3.0F;
    private int soulBurnTicks = 100;

    public SoulBombProjectile(EntityType<? extends SoulBombProjectile> type, Level level) {
        super(type, level);
    }

    public SoulBombProjectile(LivingEntity owner, Level level) {
        this(ModEntityTypes.SOUL_BOMB_PROJECTILE.get(), level);
        this.setOwner(owner);
        this.setPos(owner.getX(), owner.getEyeY() - 0.1D, owner.getZ());
    }

    public void setExplosionRadius(float explosionRadius) {
        this.explosionRadius = explosionRadius;
    }

    public void setSoulBurnTicks(int soulBurnTicks) {
        this.soulBurnTicks = soulBurnTicks;
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("ExplosionRadius", this.explosionRadius);
        tag.putInt("SoulBurnTicks", this.soulBurnTicks);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ExplosionRadius")) {
            this.explosionRadius = tag.getFloat("ExplosionRadius");
        }
        if (tag.contains("SoulBurnTicks")) {
            this.soulBurnTicks = tag.getInt("SoulBurnTicks");
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        Vec3 hitPos = this.position();
        if (result instanceof EntityHitResult entityHitResult) {
            hitPos = entityHitResult.getEntity().position();
        }
        this.playSound(ModSounds.SOUL_BOMB_EXPLODE.get());
        if (!this.level().isClientSide) {
            LivingEntity owner = this.getOwner() instanceof LivingEntity living ? living : null;
            ColorUtil color = SMASH_COLOR;
            Ripple.RippleStyle style = Ripple.RippleStyle.SOUL;
            if (this.isNecro()) {
                color = new ColorUtil(3595275);
                style = Ripple.RippleStyle.NECRO;
            }
            if (this.level() instanceof ServerLevel serverLevel) {
                SoulSummonVFX.emitter(serverLevel, hitPos, SoulSummonVFX.Emitter.SOUL_BOMB, 0.0F, this.isNecro());
                serverLevel.sendParticles(new SmashParticleOption(color, this.explosionRadius, 0.18F, 2.0F, 10),
                        hitPos.x, hitPos.y, hitPos.z, 0, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new SphereExplodeParticleOption(color, this.explosionRadius, 2),
                        hitPos.x, hitPos.y, hitPos.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
            new SpellExplosion(this.level(), this, this.damageSources().indirectMagic(this, owner),
                    hitPos.x, hitPos.y, hitPos.z, this.explosionRadius, this.getDamage()) {
                @Override
                public void postHurtEffect(Entity target, DamageSource damageSource, float actualDamage) {
                    super.postHurtEffect(target, damageSource, actualDamage);
                    if (target instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(GoetyEffects.SOUL_BURN.get(), SoulBombProjectile.this.soulBurnTicks));
                    }
                }
            };
            Ripple ripple = new Ripple(this.level(), owner, hitPos.x, hitPos.y, hitPos.z, Ripple.Preset.REDSTONE);
            ripple.setStyle(style);
            ripple.setDamageType(Ripple.RippleDamage.SOUL);
            ripple.setDamage(this.getDamage());
            ripple.setFireSeconds(0);
            ripple.addEffect(new MobEffectInstance(GoetyEffects.SOUL_BURN.get(), this.soulBurnTicks));
            this.level().addFreshEntity(ripple);
            if (this.isNecro() && owner != null) {
                NecroticPool pool = new NecroticPool(ModEntityType.NECROTIC_POOL.get(), this.level());
                pool.setWarmupDelayTicks(0);
                pool.setOwner(owner);
                pool.setDamage(this.getDamage() * 0.5F);
                pool.setDuration(100);
                pool.setSoundEvent(ModSounds.SOUL_ORB_EXPLODE.get());
                pool.setWarmupColor(3595275);
                pool.setColor(3595275);
                pool.absMoveTo(hitPos.x, hitPos.y + 0.25D, hitPos.z);
                this.level().addFreshEntity(pool);
            }
            this.discard();
        }
    }
}

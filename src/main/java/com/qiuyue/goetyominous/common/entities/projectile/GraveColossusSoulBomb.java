package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.client.particles.SmashParticleOption;
import com.Polarice3.Goety.client.particles.SoulSummonVFX;
import com.Polarice3.Goety.client.particles.SphereExplodeParticleOption;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.projectiles.SoulBomb;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.SpellExplosion;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class GraveColossusSoulBomb extends SoulBomb {

    public GraveColossusSoulBomb(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    public GraveColossusSoulBomb(LivingEntity owner, Level level) {
        super(ModEntityTypes.GRAVE_COLOSSUS_SOUL_BOMB.get(), level);
        this.setOwner(owner);
        this.setPos(owner.getX(), owner.getEyeY() - 0.1D, owner.getZ());
    }

    @Override
    protected void onHit(HitResult result) {
        Vec3 vec3 = this.position();
        if (result instanceof EntityHitResult entityHitResult) {
            vec3 = entityHitResult.getEntity().position();
        }
        this.playSound((SoundEvent) ModSounds.SOUL_BOMB_EXPLODE.get());
        if (!this.level().isClientSide) {
            LivingEntity owner = null;
            Entity entity = this.getOwner();
            if (entity instanceof LivingEntity livingEntity) {
                owner = livingEntity;
            }
            ColorUtil colorUtil = SMASH_COLOR;
            if (this.isNecro()) {
                colorUtil = new ColorUtil(3595275);
            }
            if (this.level() instanceof ServerLevel serverLevel) {
                SoulSummonVFX.emitter((Level) serverLevel, vec3, SoulSummonVFX.Emitter.SOUL_BOMB, 0.0F, this.isNecro());
                serverLevel.sendParticles(new SmashParticleOption(colorUtil, 3.0F, 0.18F, 2.0F, 10), vec3.x, vec3.y, vec3.z, 0, 0.0D, 0.0D, 0.0D, 0.0D);
                serverLevel.sendParticles(new SphereExplodeParticleOption(colorUtil, 3.0F, 2), vec3.x, vec3.y, vec3.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
            new SpellExplosion(this.level(), this, this.damageSources().indirectMagic(this, owner), vec3.x, vec3.y, vec3.z, 3.0F, this.getDamage()) {
                @Override
                public void postHurtEffect(Entity target, DamageSource damageSource, float actualDamage) {
                    super.postHurtEffect(target, damageSource, actualDamage);
                    if (target instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(GoetyEffects.SOUL_BURN.get(), MathHelper.secondsToTicks(5)));
                    }
                }
            };
            this.discard();
        }
    }
}

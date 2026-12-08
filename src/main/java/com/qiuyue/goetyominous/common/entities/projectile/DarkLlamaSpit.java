package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.LlamaSpit;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class DarkLlamaSpit extends LlamaSpit {
    public DarkLlamaSpit(EntityType<? extends LlamaSpit> type, Level level) {
        super(type, level);
    }

    public DarkLlamaSpit(Level level, LivingEntity owner) {
        this(ModEntityTypes.DARK_LLAMA_SPIT.get(), level);
        this.setOwner(owner);
        this.setPos(
                owner.getX() - (owner.getBbWidth() + 1.0F) * 0.5D
                        * Mth.sin(owner.yBodyRot * ((float) Math.PI / 180)),
                owner.getEyeY() - 0.1D,
                owner.getZ() + (owner.getBbWidth() + 1.0F) * 0.5D
                        * Mth.cos(owner.yBodyRot * ((float) Math.PI / 180)));
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity owner = this.getOwner();
        if (owner instanceof LivingEntity living) {
            float damage = (float) living.getAttributeValue(Attributes.ATTACK_DAMAGE);
            boolean hurt = result.getEntity().hurt(this.damageSources().mobProjectile(this, living), damage);
            if (hurt && living instanceof DarkLlamaServant llama && llama.isUpgraded()
                    && result.getEntity() instanceof LivingEntity target) {
                target.addEffect(new MobEffectInstance(GoetyEffects.WANE.get(),
                        MathHelper.secondsToTicks(5), 0), llama);
            }
        }
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        if (this.getOwner() != null) {
            if (entity == this.getOwner()) {
                return false;
            }
            if (this.getOwner() instanceof Mob mob && mob.getTarget() == entity) {
                return super.canHitEntity(entity);
            }
            if (MobUtil.areAllies(this.getOwner(), entity)) {
                return false;
            }
            if (entity instanceof IOwned owned && this.getOwner() instanceof IOwned self) {
                return !MobUtil.ownerStack(owned, self);
            }
        }
        return super.canHitEntity(entity);
    }
}

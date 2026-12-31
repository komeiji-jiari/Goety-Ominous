package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.Polarice3.Goety.common.entities.ally.golem.StoneMinistrosity;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.config.AttributesConfig;
import com.qiuyue.goetyominous.common.entities.projectile.AbstractWindCharge;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import com.qiuyue.goetyominous.common.init.ModSounds;
import com.qiuyue.goetyominous.utils.WindChargeExplosion;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import org.joml.Vector3f;

public class GaleMinistrosity extends StoneMinistrosity {

    public GaleMinistrosity(EntityType<? extends Owned> type, Level level) {
        super(type, level);
    }

    private static final DustParticleOptions JADE_DUST = new DustParticleOptions(
            new Vector3f(0.125F, 0.714F, 0.678F), 1.0F);

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.StoneMinistrosityHealth.get())
                .add(Attributes.MOVEMENT_SPEED, 0.33D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.StoneMinistrosityDamage.get())
                .add(Attributes.ARMOR, AttributesConfig.StoneMinistrosityArmor.get())
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 1.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75D)
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.StoneMinistrosityFollowRange.get());
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 20 && !this.level().isClientSide() && !this.isRemoved()) {
            if (this.level() instanceof ServerLevel serverLevel) {
                Vec3 center = this.getBoundingBox().getCenter();
                WindChargeExplosion explosion = new WindChargeExplosion(serverLevel, this, null,
                        AbstractWindCharge.EXPLOSION_DAMAGE_CALCULATOR,
                        center.x, center.y, center.z, 3.0F,
                        ModParticleTypes.GUST_EMITTER_SMALL.get(), ModParticleTypes.GUST_EMITTER_LARGE.get(),
                        ModSounds.BREEZE_WIND_CHARGE_BURST.get())
                        .setAllyOwner(this)
                        .setTriggerBlocks(this.isHostile());
                explosion.explode();
                explosion.finalizeExplosion(true);
            }
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            ItemStack stack = player.getItemInHand(hand);
            if (this.getTrueOwner() != null && player == this.getTrueOwner()
                    && stack.is(ModBlocks.JADE_TILES.get().asItem())
                    && this.getHealth() < this.getMaxHealth()) {
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                this.heal(this.getMaxHealth() / 2.0F);
                this.gameEvent(GameEvent.EAT, this);
                this.playSound(this.getEatingSound(stack), 1.0F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
                if (this.level() instanceof ServerLevel serverLevel) {
                    for (int i = 0; i < 7; ++i) {
                        double dx = serverLevel.random.nextGaussian() * 0.02D;
                        double dy = serverLevel.random.nextGaussian() * 0.02D;
                        double dz = serverLevel.random.nextGaussian() * 0.02D;
                        serverLevel.sendParticles(JADE_DUST,
                                this.getRandomX(1.0D), this.getRandomY(), this.getRandomZ(1.0D), 0, dx, dy, dz, 0.5D);
                    }
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}

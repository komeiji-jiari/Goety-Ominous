package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.level.Level;

import java.util.List;

public class OminousBroodMotherFire extends BroodMotherFire {

    public OminousBroodMotherFire(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractBroodMother.setCustomAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.BroodMotherHealth.get() * 2.25D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.BroodMotherDamage.get() * 1.5D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.BroodMotherHealth.get() * 2.25D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.BroodMotherArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.BroodMotherDamage.get() * 1.5D);
        if (this.getHealth() > this.getMaxHealth()) {
            this.setHealth(this.getMaxHealth());
        }
    }

    @Override
    public int xpReward() {
        return 40;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(goal -> goal.getClass() == AbstractBroodMother.EatGoal.class);
        this.goalSelector.addGoal(0, new OminousEatGoal());
    }

    @Override
    protected int fireVolleySpiderCap() {
        return 16;
    }

    @Override
    protected int fireVolleyBombCount() {
        return 12;
    }

    @Override
    protected int fireVolleyEggCount() {
        boolean halved = MobUtil.healthIsHalved(this);
        int count = halved ? 2 + this.getRandom().nextInt(2) : 1 + this.getRandom().nextInt(2);
        if (halved) {
            return count + 1;
        }
        return count + (this.getRandom().nextBoolean() ? 1 : 0);
    }

    @Override
    protected float lavaballExplosionPower() {
        return 2.5F;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean flag = super.doHurtTarget(target);
        if (flag && target instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(GoetyEffects.ACID_VENOM.get(), 900, 1), this);
        }
        return flag;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.getBreathPhase() != 0) {
            amount *= 0.5F;
        }
        return super.hurt(source, amount);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide && this.isAlive()) {
            this.emitOminousParticles();
        }
    }

    private void emitOminousParticles() {
        int amount = this.getRandom().nextInt(1, 3);
        for (int i = 0; i < amount; ++i) {
            double angle = this.getRandom().nextDouble() * Math.PI * 2.0D;
            double radius = 0.4D + this.getRandom().nextDouble() * 0.8D;
            double x = this.getX() + Math.cos(angle) * radius;
            double y = this.getY() + this.getRandom().nextDouble() * this.getBbHeight();
            double z = this.getZ() + Math.sin(angle) * radius;
            double speed = 0.03D + this.getRandom().nextDouble() * 0.03D;
            this.level().addParticle(ModParticleTypes.TRIAL_OMEN.get(), x, y, z,
                    -Math.sin(angle) * speed, 0.02D + this.getRandom().nextDouble() * 0.03D, Math.cos(angle) * speed);
        }
    }

    public class OminousEatGoal extends AbstractBroodMother.BroodMotherGoal {

        public Spider victim = null;

        @Override
        public boolean canUse() {
            return OminousBroodMotherFire.this.isHungry() && !this.getVictims().isEmpty();
        }

        @Override
        public boolean canContinueToUse() {
            return OminousBroodMotherFire.this.getAttackTicks() <= 40
                    && OminousBroodMotherFire.this.getAttackType() == AbstractBroodMother.EAT_ATTACK;
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.victim = null;
            OminousBroodMotherFire.this.setAnimationState(AbstractBroodMother.EAT);
            OminousBroodMotherFire.this.setAttackType(AbstractBroodMother.EAT_ATTACK);
        }

        @Override
        public void tick() {
            OminousBroodMotherFire.this.getNavigation().stop();
            OminousBroodMotherFire.this.getMoveControl().strafe(0.0F, 0.0F);
            if (OminousBroodMotherFire.this.getAttackTicks() >= 10) {
                if (this.victim != null && this.victim.isAlive()) {
                    this.victim.getNavigation().stop();
                    this.victim.getMoveControl().strafe(0.0F, 0.0F);
                    this.victim.setPos(MobUtil.getFrontPos(OminousBroodMotherFire.this, 1.0D));
                    MobUtil.instaLook(OminousBroodMotherFire.this, this.victim);
                    MobUtil.instaLook(this.victim, OminousBroodMotherFire.this);
                    if (OminousBroodMotherFire.this.getAttackTicks() % 4 == 0) {
                        OminousBroodMotherFire.this.playSound(ModSounds.SPIDER_BITE.get(),
                                OminousBroodMotherFire.this.getSoundVolume(),
                                (OminousBroodMotherFire.this.getRandom().nextFloat() - OminousBroodMotherFire.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                    }
                    float initialHealth = this.victim.getHealth();
                    if (this.victim.hurt(OminousBroodMotherFire.this.damageSources().starve(), this.victim.getMaxHealth() * 0.25F)) {
                        this.victim.invulnerableTime = 15;
                        float currentHealth = this.victim.getHealth();
                        OminousBroodMotherFire.this.heal(initialHealth - currentHealth);
                        OminousBroodMotherFire.this.playSound(SoundEvents.PLAYER_BURP,
                                OminousBroodMotherFire.this.getSoundVolume(),
                                (OminousBroodMotherFire.this.getRandom().nextFloat() - OminousBroodMotherFire.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                    }
                } else if (!this.getVictims().isEmpty()) {
                    this.victim = this.getVictims().get(0);
                }
            }
        }

        public List<Spider> getVictims() {
            return OminousBroodMotherFire.this.level().getEntitiesOfClass(Spider.class,
                    OminousBroodMotherFire.this.getBoundingBox().inflate(1.0D),
                    victim -> victim.isAlive() && OminousBroodMotherFire.this.hasLineOfSight(victim)
                            && (!(victim instanceof OwnableEntity ownable) || ownable.getOwner() == OminousBroodMotherFire.this || ownable.getOwner() == null));
        }

        @Override
        public void stop() {
            if (this.victim != null && this.victim.isAlive()) {
                float initialHealth = this.victim.getHealth();
                if (this.victim.hurt(OminousBroodMotherFire.this.damageSources().starve(), this.victim.getMaxHealth())) {
                    this.victim.invulnerableTime = 15;
                    float currentHealth = this.victim.getHealth();
                    OminousBroodMotherFire.this.heal(initialHealth - currentHealth);
                    OminousBroodMotherFire.this.playSound(SoundEvents.PLAYER_BURP,
                            OminousBroodMotherFire.this.getSoundVolume(),
                            (OminousBroodMotherFire.this.getRandom().nextFloat() - OminousBroodMotherFire.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                }
            }
            OminousBroodMotherFire.this.setAnimationState(0);
            OminousBroodMotherFire.this.setAttackTicks(0);
            OminousBroodMotherFire.this.setAttackType(0);
            OminousBroodMotherFire.this.setHungry(false);
        }
    }
}

package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.ally.spider.SpiderServant;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.neutral.SpiderEgg;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class OminousBoneBroodMother extends BoneBroodMother {

    public OminousBoneBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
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
        this.goalSelector.removeAllGoals(goal -> goal.getClass() == AbstractBroodMother.SummonSpiders.class
                || goal.getClass() == AbstractBroodMother.EatGoal.class);
        this.goalSelector.addGoal(0, new OminousEatGoal());
        this.goalSelector.addGoal(1, new OminousSummonSpidersGoal());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide && this.isAlive()) {
            this.emitOminousParticles();
        }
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
    protected int boneSpitAccurateCount() {
        return 7;
    }

    @Override
    protected int boneSpitSpreadCount() {
        return 20;
    }

    @Override
    protected double boneSpitDamage() {
        return AttributesConfig.BroodMotherDamage.get() * 1.5D;
    }

    @Override
    public void attackAI() {
        if (!this.isAlive() || this.level().isClientSide) {
            return;
        }
        if (this.getAttackType() == AbstractBroodMother.LAY_EGG_ATTACK && this.getAttackTicks() == 10 && this.level() instanceof ServerLevel serverLevel) {
            this.layOminousEggs(serverLevel);
        }
        if (this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK) {
            Vec3 vector3d = this.getViewVector(1.0F);
            double distance0 = Math.sqrt(vector3d.x * vector3d.x + vector3d.y * vector3d.y + vector3d.z * vector3d.z);
            double power = 10.0D;
            double x = vector3d.x / distance0 * power * 0.2D;
            double y = vector3d.y / distance0 * power * 0.06D;
            double z = vector3d.z / distance0 * power * 0.2D;
            if (this.getAttackTicks() == 8) {
                this.playSound(SoundEvents.PLAYER_ATTACK_STRONG, 2.0F, 0.75F);
                this.setDeltaMovement(x, y > 0.0D ? y + 0.2D : 0.2D, z);
            }
            if (this.getAttackTicks() >= 10) {
                this.areaAttack();
            }
        }
        if (this.getAttackType() == AbstractBroodMother.BACK_OFF_ATTACK) {
            Vec3 vector3d = this.getViewVector(1.0F);
            double distance0 = Math.sqrt(vector3d.x * vector3d.x + vector3d.y * vector3d.y + vector3d.z * vector3d.z);
            double power = 10.0D;
            double x = -(vector3d.x / distance0 * power * 0.2D);
            double y = -(vector3d.y / distance0 * power * 0.06D);
            double z = -(vector3d.z / distance0 * power * 0.2D);
            if (this.getTarget() != null) {
                double deltaX = this.getX() - this.getTarget().getX();
                double deltaY = this.getY() - (this.getTarget().getY() + 1.5D);
                double deltaZ = this.getZ() - this.getTarget().getZ();
                double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
                x = deltaX / distance * power * 0.2D;
                y = -(deltaY / distance * power * 0.06D);
                z = deltaZ / distance * power * 0.2D;
            }
            if (this.getAttackTicks() == 8) {
                this.playSound(SoundEvents.PLAYER_ATTACK_STRONG, 2.0F, 0.75F);
                this.setDeltaMovement(x, y > 0.0D ? y + 0.2D : 0.2D, z);
            }
            if (this.getAttackTicks() >= 10) {
                this.areaAttack();
            }
        }
    }

    private void layOminousEggs(ServerLevel serverLevel) {
        Vec3 pos = MobUtil.getBackPos(this, 2.0D);
        SpiderEgg spiderEgg = new SpiderEgg(ModEntityType.SPIDER_EGG.get(), serverLevel);
        spiderEgg.setTrueOwner(this);
        spiderEgg.moveTo(pos);
        if (!serverLevel.noCollision(spiderEgg)) {
            spiderEgg.moveTo(this.position());
        }
        spiderEgg.setPersistenceRequired();
        spiderEgg.setLimitedLife(MathHelper.secondsToTicks(1 + this.getRandom().nextInt(3)));
        spiderEgg.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(BlockPos.containing(spiderEgg.position())), MobSpawnType.MOB_SUMMONED, null, null);
        if (serverLevel.addFreshEntity(spiderEgg)) {
            this.playSound(ModSounds.SPIDER_NEST_START.get());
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

    public class OminousSummonSpidersGoal extends AbstractBroodMother.BroodMotherGoal {

        @Override
        public boolean canUse() {
            int count = OminousBoneBroodMother.this.level().getEntitiesOfClass(SpiderServant.class,
                    OminousBoneBroodMother.this.getBoundingBox().inflate(32.0D, 16.0D, 32.0D),
                    servant -> servant.isAlive() && servant.getTrueOwner() == OminousBoneBroodMother.this).size();
            LivingEntity target = OminousBoneBroodMother.this.getTarget();
            return count < 16 && OminousBoneBroodMother.this.getSummonCooldown() <= 0 && target != null
                    && (target.distanceTo(OminousBoneBroodMother.this) > 10.0D || OminousBoneBroodMother.this.getMultiLay() > 0);
        }

        @Override
        public boolean canContinueToUse() {
            return OminousBoneBroodMother.this.getAttackTicks() <= 20
                    && OminousBoneBroodMother.this.getAttackType() == AbstractBroodMother.LAY_EGG_ATTACK;
        }

        @Override
        public void start() {
            OminousBoneBroodMother.this.setAnimationState(AbstractBroodMother.LAY_EGGS);
            OminousBoneBroodMother.this.setAttackType(AbstractBroodMother.LAY_EGG_ATTACK);
            if (OminousBoneBroodMother.this.getMultiLay() <= 0) {
                int i = 0;
                int max = MobUtil.healthIsHalved(OminousBoneBroodMother.this) ? 5 : 3;
                for (int j = 0; j < max; ++j) {
                    if (!OminousBoneBroodMother.this.getRandom().nextBoolean() && (max != 5 || i >= 3)) {
                        continue;
                    }
                    ++i;
                }
                OminousBoneBroodMother.this.setMultiLay(i);
            }
        }

        @Override
        public void tick() {
            OminousBoneBroodMother.this.getNavigation().stop();
            OminousBoneBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            LivingEntity target = OminousBoneBroodMother.this.getTarget();
            if (target != null) {
                OminousBoneBroodMother.this.getLookControl().setLookAt(target, 100.0F, 100.0F);
            }
        }

        @Override
        public void stop() {
            OminousBoneBroodMother.this.setAnimationState(0);
            OminousBoneBroodMother.this.setAttackTicks(0);
            OminousBoneBroodMother.this.setAttackType(0);
            if (OminousBoneBroodMother.this.getMultiLay() > 1) {
                OminousBoneBroodMother.this.setSummonCooldown(MathHelper.secondsToTicks(1));
                OminousBoneBroodMother.this.setMultiLay(OminousBoneBroodMother.this.getMultiLay() - 1);
            } else {
                OminousBoneBroodMother.this.setSummonCooldown(MathHelper.secondsToTicks(7));
                OminousBoneBroodMother.this.setMultiLay(0);
            }
        }
    }

    public class OminousEatGoal extends AbstractBroodMother.BroodMotherGoal {

        public Spider victim = null;

        @Override
        public boolean canUse() {
            return OminousBoneBroodMother.this.isHungry() && !this.getVictims().isEmpty();
        }

        @Override
        public boolean canContinueToUse() {
            return OminousBoneBroodMother.this.getAttackTicks() <= 40
                    && OminousBoneBroodMother.this.getAttackType() == AbstractBroodMother.EAT_ATTACK;
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.victim = null;
            OminousBoneBroodMother.this.setAnimationState(AbstractBroodMother.EAT);
            OminousBoneBroodMother.this.setAttackType(AbstractBroodMother.EAT_ATTACK);
        }

        @Override
        public void tick() {
            OminousBoneBroodMother.this.getNavigation().stop();
            OminousBoneBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            if (OminousBoneBroodMother.this.getAttackTicks() >= 10) {
                if (this.victim != null && this.victim.isAlive()) {
                    this.victim.getNavigation().stop();
                    this.victim.getMoveControl().strafe(0.0F, 0.0F);
                    this.victim.setPos(MobUtil.getFrontPos(OminousBoneBroodMother.this, 1.0D));
                    MobUtil.instaLook(OminousBoneBroodMother.this, this.victim);
                    MobUtil.instaLook(this.victim, OminousBoneBroodMother.this);
                    if (OminousBoneBroodMother.this.getAttackTicks() % 4 == 0) {
                        OminousBoneBroodMother.this.playSound(ModSounds.SPIDER_BITE.get(), OminousBoneBroodMother.this.getSoundVolume(),
                                (OminousBoneBroodMother.this.getRandom().nextFloat() - OminousBoneBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                    }
                    float initialHealth = this.victim.getHealth();
                    if (this.victim.hurt(OminousBoneBroodMother.this.damageSources().starve(), this.victim.getMaxHealth() * 0.25F)) {
                        this.victim.invulnerableTime = 15;
                        float currentHealth = this.victim.getHealth();
                        OminousBoneBroodMother.this.heal(initialHealth - currentHealth);
                        OminousBoneBroodMother.this.playSound(SoundEvents.PLAYER_BURP, OminousBoneBroodMother.this.getSoundVolume(),
                                (OminousBoneBroodMother.this.getRandom().nextFloat() - OminousBoneBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                    }
                } else if (!this.getVictims().isEmpty()) {
                    this.victim = this.getVictims().get(0);
                }
            }
        }

        public List<Spider> getVictims() {
            return OminousBoneBroodMother.this.level().getEntitiesOfClass(Spider.class, OminousBoneBroodMother.this.getBoundingBox().inflate(1.0D),
                    victim -> victim.isAlive() && OminousBoneBroodMother.this.hasLineOfSight(victim)
                            && (!(victim instanceof OwnableEntity ownable) || ownable.getOwner() == OminousBoneBroodMother.this || ownable.getOwner() == null));
        }

        @Override
        public void stop() {
            if (this.victim != null && this.victim.isAlive()) {
                float initialHealth = this.victim.getHealth();
                if (this.victim.hurt(OminousBoneBroodMother.this.damageSources().starve(), this.victim.getMaxHealth())) {
                    this.victim.invulnerableTime = 15;
                    float currentHealth = this.victim.getHealth();
                    OminousBoneBroodMother.this.heal(initialHealth - currentHealth);
                    OminousBoneBroodMother.this.playSound(SoundEvents.PLAYER_BURP, OminousBoneBroodMother.this.getSoundVolume(),
                            (OminousBoneBroodMother.this.getRandom().nextFloat() - OminousBoneBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                }
            }
            OminousBoneBroodMother.this.setAnimationState(0);
            OminousBoneBroodMother.this.setAttackTicks(0);
            OminousBoneBroodMother.this.setAttackType(0);
            OminousBoneBroodMother.this.setHungry(false);
        }
    }
}

package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.blueprint.core.util.MathUtil;
import com.teamabnormals.blueprint.core.util.NetworkUtil;
import com.teamabnormals.endergetic.api.entity.util.EntityItemStackHelper;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloGiveBirthGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloGroundHopGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloHuntFruitGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloHuntPuffBugGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloNearestAttackableTargetGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloSwimGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloTemptGoal;
import com.teamabnormals.endergetic.core.other.EEPlayableEndimations;
import com.teamabnormals.endergetic.core.registry.EEItems;
import com.teamabnormals.endergetic.core.registry.EEParticleTypes;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class BoofloServant extends BoofloSummoned {

    private float pendingFeedHeal;
    private int pendingFeedHearts;
    private boolean wasEating;
    private int lastEatAnimTick;

    public BoofloServant(EntityType<? extends BoofloServant> type, Level world) {
        super(type, world);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        List<WrappedGoal> goals = new ArrayList<>(this.goalSelector.getAvailableGoals());
        for (WrappedGoal wrapped : goals) {
            if (wrapped.getGoal() instanceof BoofloGiveBirthGoal) {
                this.goalSelector.removeGoal(wrapped.getGoal());
            }
        }
        this.goalSelector.addGoal(0, new EndergeticBoofloGiveBirthGoal(this));
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloGroundHopGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloTemptGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloHuntPuffBugGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloHuntFruitGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloSwimGoal.class, true);
        EndergeticServantUtil.gateGoal(this.targetSelector, this, BoofloNearestAttackableTargetGoal.class, true);
        this.goalSelector.addGoal(8, new EndergeticBoofloLookAtOwnerGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            boolean eating = this.isEndimationPlaying(EEPlayableEndimations.BOOFLO_EAT);
            int eatTick = this.getAnimationTick();
            if (this.wasEating && (!eating || eatTick < this.lastEatAnimTick)) {
                this.finishFeeding();
            }
            this.wasEating = eating;
            this.lastEatAnimTick = eating ? eatTick : 0;
        }
    }

    @Override
    public void heal(float amount) {
        if (!this.level().isClientSide && amount > 0.0F && this.isEndimationPlaying(EEPlayableEndimations.BOOFLO_EAT)) {
            this.pendingFeedHeal += amount;
            return;
        }
        super.heal(amount);
    }

    private void finishFeeding() {
        if (this.pendingFeedHeal > 0.0F) {
            float heal = this.pendingFeedHeal;
            this.pendingFeedHeal = 0.0F;
            super.heal(heal);
        }
        if (this.pendingFeedHearts > 0) {
            int count = this.pendingFeedHearts;
            this.pendingFeedHearts = 0;
            if (this.level() instanceof ServerLevel serverLevel) {
                for (int i = 0; i < count; ++i) {
                    double d0 = this.random.nextGaussian() * 0.02;
                    double d1 = this.random.nextGaussian() * 0.02 + 0.1;
                    double d2 = this.random.nextGaussian() * 0.02;
                    serverLevel.sendParticles(ParticleTypes.HEART,
                            this.getRandomX(1.0F), this.getY() + this.getBbHeight() + 0.3F + this.random.nextDouble() * 0.5F,
                            this.getRandomZ(1.0F), 0, d0, d1, d2, 0.5);
                }
            }
        }
    }

    @Override
    public void boof(float internalStrength, float offensiveStrength, boolean slam) {
        float verticalStrength = 1.0F;
        if (this.isControlledByLocalInstance() && !(this.getControllingPassenger() instanceof Player && this.isEndimationPlaying(EEPlayableEndimations.BOOFLO_INFLATE) && this.getBoostPower() > 0)) {
            this.push(-Mth.sin((float) (this.getYRot() * Math.PI / 180.0)) * (4.0F * internalStrength * (this.random.nextFloat() + 0.1F)) * 0.1F, 1.3F * verticalStrength, Mth.cos((float) (this.getYRot() * Math.PI / 180.0)) * (4.0F * internalStrength * (this.random.nextFloat() + 0.1F)) * 0.1F);
        }
        if (slam && this.level().isClientSide) {
            for (int i = 0; i < 12; ++i) {
                double offsetX = MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.25F, this.random);
                double offsetZ = MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.25F, this.random);
                double x = this.getX() + 0.5 + offsetX;
                double y = this.getY() + 0.5 + (this.random.nextFloat() * 0.05F);
                double z = this.getZ() + 0.5 + offsetZ;
                this.level().addParticle(EEParticleTypes.POISE_BUBBLE.get(), x, y, z, MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.3F, this.random) + 0.025, this.random.nextFloat() * 0.15F + 0.1F, MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.3F, this.random) + 0.025);
            }
        }
        LivingEntity rider = this.getControllingPassenger();
        LivingEntity owner = this.getTrueOwner();
        for (Entity entity2 : this.level().getEntitiesOfClass(Entity.class, this.getBoundingBox().inflate(3.5F * Math.max(offensiveStrength / 2.0F, 1.0F)), entity -> entity != this && entity != rider && (entity instanceof ItemEntity || entity instanceof LivingEntity) && !(entity instanceof Player player && player.isCreative() && player.getAbilities().flying) && !EndergeticServantUtil.isFriendly(this, entity))) {
            float resistance = this.isResistantToBoof(entity2) ? 0.15F : 1.0F;
            float amount = 0.2F * offensiveStrength * resistance;
            if (offensiveStrength > 2.0F && resistance > 0.15F) {
                DamageSource source = owner != null ? ModDamageSource.summonAttack(this, owner) : this.damageSources().mobAttack(this);
                entity2.hurt(source, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE));
                entity2.hurtMarked = false;
            }
            Vec3 result = entity2.position().subtract(this.position());
            entity2.push(result.x * amount, (this.random.nextFloat() * 0.75 + 0.25) * (offensiveStrength * 0.75F), result.z * amount);
        }
    }

    @Override
    public LivingEntity growDown() {
        if (this.isAlive()) {
            BoofloAdolescentServant adolescent = EeEntityRegistry.BOOFLO_ADOLESCENT_SERVANT.get().create(this.level());
            if (adolescent != null) {
                adolescent.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                if (this.hasCustomName()) {
                    adolescent.setCustomName(this.getCustomName());
                    adolescent.setCustomNameVisible(this.isCustomNameVisible());
                }
                if (this.isLeashed()) {
                    adolescent.setLeashedTo(this.getLeashHolder(), true);
                    this.dropLeash(true, false);
                }
                if (this.getVehicle() != null) {
                    adolescent.startRiding(this.getVehicle());
                }
                adolescent.wasBred = this.wasBred;
                adolescent.setHealth(adolescent.getMaxHealth());
                EndergeticServantUtil.copyServant(this, adolescent);
                this.level().addFreshEntity(adolescent);
                this.discard();
                return adolescent;
            }
        }
        return this;
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(EeItems.BOOFLO_SERVANT_SPAWN_EGG.get());
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.getItem() == EEItems.BOLLOOM_FRUIT.get() && !this.isPassenger() && !this.hasCaughtFruit() && this.onGround()) {
            EntityItemStackHelper.consumeItemFromStack(player, itemstack);
            if (!this.level().isClientSide) {
                this.setCaughtFruit(true);
                this.setHungry(false);
                this.pendingFeedHearts = 7;
                if (!this.isTamed()) {
                    NetworkUtil.setPlayingAnimation(this, EEPlayableEndimations.BOOFLO_EAT);
                }
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        if (EndergeticServantUtil.isBoofloSpawnEgg(itemstack)) {
            if (!this.level().isClientSide) {
                BoofloBabyServant baby = EeEntityRegistry.BOOFLO_BABY_SERVANT.get().create(this.level());
                if (baby != null) {
                    baby.setGrowingAge(-24000);
                    baby.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
                    EndergeticServantUtil.copyServant(this, baby);
                    this.level().addFreshEntity(baby);
                    if (itemstack.hasCustomHoverName()) {
                        baby.setCustomName(itemstack.getHoverName());
                    }
                }
                EntityItemStackHelper.consumeItemFromStack(player, itemstack);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }
}

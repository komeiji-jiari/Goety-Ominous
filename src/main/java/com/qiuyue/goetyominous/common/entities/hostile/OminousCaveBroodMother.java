package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.client.particles.CircleExplodeParticleOption;
import com.Polarice3.Goety.client.particles.SmashParticleOption;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.util.CameraShake;
import com.Polarice3.Goety.common.entities.util.ModFallingBlock;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractCaveBroodMother;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class OminousCaveBroodMother extends CaveBroodMother {

    private int bigJumpCooldown;

    public OminousCaveBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractCaveBroodMother.createAttributes()
                .add(Attributes.MAX_HEALTH, (double) Math.round(AttributesConfig.BroodMotherHealth.get() * 3.0D / 4.0D) * 1.5D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.BroodMotherDamage.get() * 1.5D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), (double) Math.round(AttributesConfig.BroodMotherHealth.get() * 12.0D / 16.0D) * 1.5D);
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
    protected int venomDuration() {
        return 900;
    }

    @Override
    protected int venomAmplifier() {
        return 2;
    }

    @Override
    protected int eatVenomDuration() {
        return 900;
    }

    @Override
    protected int eatVenomAmplifier() {
        return 2;
    }

    @Override
    protected void aimGrabCharge(LivingEntity target) {
        Vec3 aim = target.getEyePosition().add(target.getDeltaMovement().scale(4.0D));
        MobUtil.instaLook(this, aim);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new OminousCaveBigJumpGoal());
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.bigJumpCooldown > 0) {
                --this.bigJumpCooldown;
            }
        } else if (this.isAlive()) {
            this.emitOminousParticles();
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BigJumpCool", this.bigJumpCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.bigJumpCooldown = tag.getInt("BigJumpCool");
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

    private void jumpSlam(ServerLevel serverLevel) {
        Vec3 center = this.position();
        double radius = 4.16D;
        AABB area = new AABB(center.x - radius, center.y, center.z - radius, center.x + radius, center.y + 1.6D, center.z + radius);
        float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1.25F;
        for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, area, living -> living != this && living.isAlive() && !MobUtil.areAllies(living, this))) {
            double dx = target.getX() - center.x;
            double dz = target.getZ() - center.z;
            if (dx * dx + dz * dz > radius * radius) {
                continue;
            }
            if (target.getY() < center.y || target.getY() > center.y + 1.6D) {
                continue;
            }
            if (!target.hurt(this.getServantAttack(), damage)) {
                continue;
            }
            target.hurtMarked = true;
            if (!target.hasEffect(GoetyEffects.TANGLED.get())) {
                double distance = Math.sqrt(dx * dx + dz * dz);
                if (distance > 1.0E-4D) {
                    MobUtil.push(target, dx / distance * 1.5D, 0.5D, dz / distance * 1.5D);
                }
            }
            target.addEffect(new MobEffectInstance(GoetyEffects.STUNNED.get(), 40, 0), this);
        }
        this.playSound(ModSounds.LEAPLEAF_SMASH.get(), this.getSoundVolume() * 1.5F, this.getVoicePitch());
        this.groundBurst(serverLevel, center, (float) radius);
        this.raiseGroundTremor(serverLevel, center, Mth.ceil(radius));
    }

    private void groundBurst(ServerLevel serverLevel, Vec3 center, float radius) {
        double groundY = BlockFinder.findGroundY(serverLevel, center.x, center.y, center.z);
        BlockState state = serverLevel.getBlockState(BlockPos.containing(center.x, groundY - 0.5D, center.z));
        if (state.isAir()) {
            state = this.getBlockStateOn();
        }
        BlockParticleOption option = new BlockParticleOption(ParticleTypes.BLOCK, state);
        ServerParticleUtil.circularParticles(serverLevel, option, center.x, groundY + 0.25D, center.z, radius);
        for (int i = 0; i < 4; ++i) {
            double angle = Math.PI * 0.5D * (double) i;
            double offsetX = Math.cos(angle) * radius * 0.55D;
            double offsetZ = Math.sin(angle) * radius * 0.55D;
            ServerParticleUtil.circularParticles(serverLevel, option, center.x + offsetX, groundY + 0.25D, center.z + offsetZ, radius * 0.45F);
        }
        ColorUtil color = new ColorUtil(0x7A7A7A);
        serverLevel.sendParticles(new SmashParticleOption(color, radius + 1.2F, 12), center.x, groundY, center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        serverLevel.sendParticles(new CircleExplodeParticleOption(color, radius * 1.3F, 1), center.x, groundY + 0.05D, center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        for (int i = 0; i < 8; ++i) {
            double angle = Math.PI * 0.25D * (double) i;
            double directionX = Math.cos(angle);
            double directionZ = Math.sin(angle);
            for (int ring = 0; ring < 2; ++ring) {
                double distance = ring == 0 ? radius * 0.6D : radius;
                serverLevel.sendParticles(com.Polarice3.Goety.client.particles.ModParticleTypes.BIG_CULT_SPELL.get(),
                        center.x + directionX * distance, groundY + 0.25D, center.z + directionZ * distance,
                        0, color.red(), color.green(), color.blue(), 0.5D);
            }
        }
        CameraShake.cameraShake(serverLevel, center, 28.0F, 0.18F, 0, 24);
    }

    private void raiseGroundTremor(ServerLevel serverLevel, Vec3 center, int maxRadius) {
        int hitY = Mth.floor(center.y - 0.5D);
        int minY = serverLevel.getMinBuildHeight();
        double spread = Math.PI * 2.0D;
        for (int distance = 1; distance <= maxRadius; ++distance) {
            int arcLen = Mth.ceil(distance * spread);
            if (arcLen <= 1) {
                continue;
            }
            for (int i = 0; i < arcLen; ++i) {
                double theta = ((double) i / (double) (arcLen - 1) - 0.5D) * spread;
                double vx = Math.cos(theta);
                double vz = Math.sin(theta);
                double px = center.x + vx * distance;
                double pz = center.z + vz * distance;
                BlockPos pos = new BlockPos(Mth.floor(px), hitY, Mth.floor(pz));
                BlockState state = serverLevel.getBlockState(pos);
                while (state.getRenderShape() != RenderShape.MODEL && pos.getY() > minY) {
                    pos = pos.below();
                    state = serverLevel.getBlockState(pos);
                }
                if (state.getRenderShape() != RenderShape.MODEL || state.isAir() || state.hasBlockEntity()) {
                    continue;
                }
                if (serverLevel.getBlockState(pos.above()).blocksMotion()) {
                    continue;
                }
                serverLevel.addFreshEntity(new ModFallingBlock(serverLevel, Vec3.atCenterOf(pos.above()), state, (float) (0.2D + this.getRandom().nextGaussian() * 0.15D)));
            }
        }
    }

    public class OminousCaveBigJumpGoal extends AbstractBroodMother.BroodMotherGoal {

        private int airTicks;
        private boolean landed;

        @Override
        public boolean canUse() {
            LivingEntity target = OminousCaveBroodMother.this.getTarget();
            if (target == null || OminousCaveBroodMother.this.bigJumpCooldown > 0
                    || OminousCaveBroodMother.this.isStaying()
                    || !OminousCaveBroodMother.this.isGroundedOrInFluid()
                    || !OminousCaveBroodMother.this.hasLineOfSight(target)
                    || !this.hasJumpHeadroom()) {
                return false;
            }
            double distance = OminousCaveBroodMother.this.distanceTo(target);
            return distance >= 6.0D && distance <= 12.0D;
        }

        @Override
        public boolean canContinueToUse() {
            return !this.landed && this.airTicks <= 60;
        }

        @Override
        public void start() {
            LivingEntity target = OminousCaveBroodMother.this.getTarget();
            this.airTicks = 0;
            this.landed = false;
            OminousCaveBroodMother.this.setAnimationState(AbstractBroodMother.JUMP);
            OminousCaveBroodMother.this.setAttackType(7);
            OminousCaveBroodMother.this.jumpTicks = 40;
            OminousCaveBroodMother.this.playSound(SoundEvents.PLAYER_ATTACK_STRONG, 2.0F, 0.75F);
            if (target != null) {
                Vec3 predicted = target.position().add(target.getDeltaMovement().scale(10.0D));
                MobUtil.instaLook(OminousCaveBroodMother.this, predicted);
                Vec3 delta = predicted.subtract(OminousCaveBroodMother.this.position());
                Vec3 flat = new Vec3(delta.x, 0.0D, delta.z);
                if (flat.lengthSqr() < 1.0E-4D) {
                    Vec3 look = OminousCaveBroodMother.this.getLookAngle();
                    flat = new Vec3(look.x, 0.0D, look.z);
                }
                if (flat.lengthSqr() < 1.0E-4D) {
                    flat = new Vec3(0.0D, 0.0D, 1.0D);
                }
                flat = flat.normalize();
                double distance = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
                double speed = Mth.clamp(distance / 10.3D, 0.2D, 1.35D);
                OminousCaveBroodMother.this.setDeltaMovement(flat.x * speed, 0.91D, flat.z * speed);
                OminousCaveBroodMother.this.hasImpulse = true;
            }
        }

        @Override
        public void tick() {
            ++this.airTicks;
            if (!this.landed && this.airTicks > 3 && OminousCaveBroodMother.this.onGround()) {
                this.landed = true;
                if (OminousCaveBroodMother.this.level() instanceof ServerLevel serverLevel) {
                    OminousCaveBroodMother.this.jumpSlam(serverLevel);
                }
            }
        }

        @Override
        public void stop() {
            OminousCaveBroodMother.this.setAnimationState(0);
            OminousCaveBroodMother.this.setAttackTicks(0);
            OminousCaveBroodMother.this.setAttackType(0);
            OminousCaveBroodMother.this.jumpTicks = 0;
            OminousCaveBroodMother.this.bigJumpCooldown = MathHelper.secondsToTicks(20);
        }

        private boolean hasJumpHeadroom() {
            AABB box = OminousCaveBroodMother.this.getBoundingBox();
            AABB check = new AABB(box.minX, box.maxY, box.minZ, box.maxX, box.maxY + 5.0D, box.maxZ);
            return OminousCaveBroodMother.this.level().noCollision(OminousCaveBroodMother.this, check);
        }
    }
}

package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.client.particles.CircleExplodeParticleOption;
import com.Polarice3.Goety.client.particles.SmashParticleOption;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.ally.spider.SpiderServant;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.neutral.SpiderEgg;
import com.Polarice3.Goety.common.entities.projectiles.WebShot;
import com.Polarice3.Goety.common.entities.util.CameraShake;
import com.Polarice3.Goety.common.entities.util.ModFallingBlock;
import com.Polarice3.Goety.common.network.ModServerBossInfo;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.config.MainConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MiscCapHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractWebBroodMother;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;

import javax.annotation.Nullable;
import java.util.List;

public class OminousWebBroodMother extends AbstractWebBroodMother {

    private int normalChargeCooldown;
    private int bigJumpCooldown;
    private int eatCooldown;
    private boolean webGrabEatActive;
    private int webEatPhase;
    private int webEatTicks;
    private LivingEntity webEatVictim;
    private final ModServerBossInfo bossInfo = new ModServerBossInfo(this, BossBarColor.RED, false, false);

    public OminousWebBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
        this.setHostile(true);
        this.setHealth(this.getMaxHealth());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractBroodMother.setCustomAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.BroodMotherHealth.get() * 1.5D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.BroodMotherDamage.get() * 1.5D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.BroodMotherHealth.get() * 1.5D);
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
        this.goalSelector.addGoal(1, new OminousBigJumpGoal());
        this.goalSelector.addGoal(1, new OminousNormalChargeGoal());
        this.goalSelector.addGoal(1, new OminousSummonSpidersGoal());
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.normalChargeCooldown > 0) {
                --this.normalChargeCooldown;
            }
            if (this.bigJumpCooldown > 0) {
                --this.bigJumpCooldown;
            }
            if (this.eatCooldown > 0) {
                --this.eatCooldown;
            }
            this.updateOminousCircling();
        } else if (this.isAlive()) {
            this.emitOminousParticles();
        }
        if (this.tickCount % 5 == 0) {
            this.bossInfo.update();
        }
        this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
        MiscCapHelper.updateMobTarget(this);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("NormalChargeCool", this.normalChargeCooldown);
        tag.putInt("BigJumpCool", this.bigJumpCooldown);
        tag.putInt("EatCool", this.eatCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.normalChargeCooldown = tag.getInt("NormalChargeCool");
        this.bigJumpCooldown = tag.getInt("BigJumpCool");
        this.eatCooldown = tag.getInt("EatCool");
        if (this.hasCustomName()) {
            this.bossInfo.setName(this.getDisplayName());
        }
    }

    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        this.bossInfo.setName(this.getDisplayName());
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        if (MainConfig.SpecialBossBar.get()) {
            this.bossInfo.addPlayer(player);
        }
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }

    @Override
    public boolean isAlliedTo(Entity entity) {
        if (entity == this) {
            return true;
        } else if (super.isAlliedTo(entity)) {
            return true;
        } else if (!(entity instanceof Spider)) {
            return false;
        } else {
            return this.getTeam() == null && entity.getTeam() == null;
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        this.alertSpooders();
        return super.hurt(source, amount);
    }

    protected void alertSpooders() {
        double range = this.getAttributeValue(Attributes.FOLLOW_RANGE);
        AABB area = AABB.unitCubeFromLowerCorner(this.position()).inflate(range, 10.0D, range);
        for (Mob mob : this.level().getEntitiesOfClass(Mob.class, area)) {
            if (mob.getTarget() != null
                    || this.getLastHurtByMob() == null
                    || this.getLastHurtByMob() instanceof Spider
                    || MobUtil.areAllies(this.getLastHurtByMob(), this)
                    || !(mob instanceof Spider)
                    || mob.getType().is(ModTags.EntityTypes.MINI_BOSSES)
                    || mob.getType().is(Tags.EntityTypes.BOSSES)
                    || !EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(this.getLastHurtByMob())) {
                continue;
            }
            mob.setTarget(this.getLastHurtByMob());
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
    public void performRangedAttack(LivingEntity target, float velocity) {
        WebShot webShot = new WebShot(this, this.level());
        webShot.setPos(webShot.getX(), webShot.getY() + 1.0D, webShot.getZ());
        Vec3 vec3 = target.getDeltaMovement();
        double d0 = target.getX() + vec3.x - this.getX();
        double d1 = target.getEyeY() - 1.1D - this.getY();
        double d2 = target.getZ() + vec3.z - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
        webShot.setXRot(webShot.getXRot() + 20.0F);
        webShot.shoot(d0, d1 + d3 * 0.2D, d2, 0.9F, 45.0F);
        this.level().addFreshEntity(webShot);
    }

    @Override
    public void spitWebVolley() {
        LivingEntity target = this.getTarget();
        if (target == null) {
            return;
        }
        Vec3 origin = this.getHeadOrigin();
        Vec3 movement = target.getDeltaMovement();
        double dx = target.getX() + movement.x - origin.x;
        double dy = target.getEyeY() - 1.1D - origin.y;
        double dz = target.getZ() + movement.z - origin.z;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        for (int i = 0; i < 18; ++i) {
            WebShot webShot = new WebShot(this, this.level());
            webShot.setPos(origin.x, origin.y, origin.z);
            webShot.shoot(dx, dy + horizontal * 0.2D, dz, 0.75F, 15.0F);
            this.level().addFreshEntity(webShot);
        }
        this.playSound(ModSounds.SPIDER_SPIT.get(), 1.0F, 0.8F + this.getRandom().nextFloat() * 0.4F);
    }

    @Override
    public void attackAI() {
        if (!this.isAlive() || this.level().isClientSide) {
            return;
        }
        if (this.getAttackType() == AbstractBroodMother.WEB_ATTACK && this.getAttackTicks() == 7 && this.getTarget() != null) {
            for (int i = 0; i < 30; ++i) {
                this.performRangedAttack(this.getTarget(), 1.0F);
            }
            this.playSound(ModSounds.SPIDER_SPIT.get(), 1.0F, 0.4F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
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
                double yPower = y > 0.0D ? y + 0.2D : 0.2D;
                this.setDeltaMovement(x * 1.5D, yPower * 1.5D, z * 1.5D);
            }
            if (this.getAttackTicks() >= 10 && !this.webGrabEatActive) {
                this.chargeAreaAttack();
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
        Vec3 center = MobUtil.getBackPos(this, 2.0D);
        Vec3 look = this.getLookAngle();
        Vec3 side = new Vec3(-look.z, 0.0D, look.x);
        if (side.lengthSqr() < 1.0E-4D) {
            side = new Vec3(1.0D, 0.0D, 0.0D);
        }
        side = side.normalize().scale(0.6D);
        boolean playedSound = false;
        for (int i = 0; i < 2; ++i) {
            Vec3 pos = i == 0 ? center.add(side) : center.subtract(side);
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
                playedSound = true;
            }
        }
        if (playedSound) {
            this.playSound(ModSounds.SPIDER_NEST_START.get());
        }
    }

    private void chargeAreaAttack() {
        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(16.0D), living -> !MobUtil.areAllies(living, this) && living.isAlive())) {
            double xPower = this.getX() - target.getX();
            double yPower = this.getY() - target.getY();
            double zPower = this.getZ() - target.getZ();
            double distance = Math.sqrt(xPower * xPower + yPower * yPower + zPower * zPower);
            if (this.distanceToSqr(target) >= 9.0D) {
                continue;
            }
            if (!target.hurt(this.getServantAttack(), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE))) {
                continue;
            }
            this.playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 1.0F, 1.0F);
            target.hurtMarked = true;
            if (!target.hasEffect(GoetyEffects.TANGLED.get()) && distance > 1.0E-4D) {
                MobUtil.push(target, -xPower / distance * 2.0D, -yPower / distance * 2.0D + 1.0D, -zPower / distance * 2.0D);
            }
        }
    }

    private void jumpSlam(ServerLevel serverLevel) {
        Vec3 center = this.position();
        double radius = 5.2D;
        AABB area = new AABB(center.x - radius, center.y, center.z - radius, center.x + radius, center.y + 2.0D, center.z + radius);
        float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 1.25F;
        for (LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, area, living -> living != this && living.isAlive() && !MobUtil.areAllies(living, this))) {
            double dx = target.getX() - center.x;
            double dz = target.getZ() - center.z;
            if (dx * dx + dz * dz > radius * radius) {
                continue;
            }
            if (target.getY() < center.y || target.getY() > center.y + 2.0D) {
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
        serverLevel.sendParticles(new SmashParticleOption(color, radius + 1.5F, 12), center.x, groundY, center.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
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

    private void updateOminousCircling() {
        LivingEntity target = this.getTarget();
        if (this.getAttackType() != 0 || target == null || this.distanceTo(target) < 4.0F) {
            this.isCircling = false;
            return;
        }
        if (this.countCirclingSpiders(target) >= 4) {
            this.isCircling = true;
            this.circleTargetOminous(target);
            MobUtil.instaLook(this, target);
        } else {
            this.isCircling = false;
        }
    }

    private int countCirclingSpiders(LivingEntity target) {
        return this.level().getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(8.0D), entity -> {
            if (!entity.isAlive()) {
                return false;
            }
            if (entity instanceof SpiderServant servant) {
                return servant.getTrueOwner() == this;
            }
            if (entity instanceof Spider spider) {
                return spider.getTarget() != null && spider.getTarget() == target && this.isHostile();
            }
            return false;
        }).size();
    }

    private void circleTargetOminous(Entity target) {
        double t = (double) this.circleTick * 0.5D * 0.8D / 10.0D;
        Vec3 movePos = target.position().add(10.0D * Math.cos(t), 0.0D, 10.0D * Math.sin(t));
        this.getNavigation().moveTo(movePos.x, movePos.y, movePos.z, 1.0D);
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

    @Override
    protected boolean beginWebGrabFollowup(LivingEntity victim) {
        if (this.getHealth() >= this.getMaxHealth() || this.eatCooldown > 0 || !this.getRandom().nextBoolean()) {
            return false;
        }
        this.webGrabEatActive = true;
        this.webGrabFollowupSuccess = true;
        this.webEatVictim = victim;
        this.webEatPhase = 1;
        this.webEatTicks = 0;
        this.setAttackType(AbstractBroodMother.CHARGE_ATTACK);
        this.setAttackTicks(4);
        this.setAnimationState(AbstractBroodMother.CHARGE);
        this.setWebPhase(PHASE_CHARGE);
        MobUtil.instaLook(this, victim);
        return true;
    }

    @Override
    protected boolean tickWebGrabFollowup() {
        if (this.webEatPhase == 1) {
            LivingEntity front = this.findWebEatFrontTarget();
            if (front != null && front.startRiding(this, true)) {
                this.webEatVictim = front;
                this.webEatPhase = 2;
                this.webEatTicks = 0;
                this.setAnimationState(AbstractBroodMother.EAT);
                this.setAttackType(AbstractBroodMother.EAT_ATTACK);
                this.setAttackTicks(0);
                this.setWebPhase(PHASE_NONE);
                this.playSound(ModSounds.SPIDER_BITE.get(), this.getSoundVolume(), this.getVoicePitch());
                return false;
            }
            if (this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK && this.getAttackTicks() > 30) {
                this.webGrabEatActive = false;
                this.webEatVictim = null;
                this.eatCooldown = 100;
                this.webGrabFollowupSuccess = false;
                return true;
            }
            return false;
        }
        ++this.webEatTicks;
        LivingEntity held = this.webEatVictim;
        if (held != null && held.isAlive()) {
            MobUtil.instaLook(this, held);
            if (held instanceof Mob mob) {
                MobUtil.instaLook(mob, this);
            }
            if (this.webEatTicks % 10 == 0) {
                this.webEatDamage(held);
            }
        }
        if (this.webEatTicks >= 40) {
            this.releaseWebEat();
            this.eatCooldown = 600;
            this.webGrabEatActive = false;
            this.webGrabFollowupSuccess = true;
            return true;
        }
        return false;
    }

    @Override
    protected void onWebGrabCleanup() {
        this.releaseWebEat();
        this.webGrabEatActive = false;
        this.webEatPhase = 0;
        this.webEatTicks = 0;
        this.webGrabFollowupSuccess = true;
    }

    private LivingEntity findWebEatFrontTarget() {
        double x = this.getX() + 0.8D * Math.sin(-this.getYRot() * Math.PI / 180.0D)
                + 2.0D * Math.sin(-this.yHeadRot * Math.PI / 180.0D) * Math.cos(-this.getXRot() * Math.PI / 180.0D);
        double z = this.getZ() + 0.8D * Math.cos(-this.getYRot() * Math.PI / 180.0D)
                + 2.0D * Math.cos(-this.yHeadRot * Math.PI / 180.0D) * Math.cos(-this.getXRot() * Math.PI / 180.0D);
        AABB area = new AABB(x - 2.0D, this.getY(), z - 2.0D, x + 2.0D, this.getY() + 2.0D, z + 2.0D);
        List<LivingEntity> entities = this.level().getEntitiesOfClass(LivingEntity.class, area,
                entity -> entity != this && entity.isAlive()
                        && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity)
                        && !MobUtil.areAllies(this, entity)
                        && entity != this.getVehicle());
        LivingEntity target = this.getTarget();
        if (target != null && entities.contains(target)) {
            return target;
        }
        return entities.isEmpty() ? null : entities.get(0);
    }

    private void webEatDamage(LivingEntity held) {
        this.clearVenomInvulnerability(held);
        float before = held.getHealth();
        if (held.hurt(this.getServantAttack(), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE))) {
            held.invulnerableTime = 15;
            float damage = before - held.getHealth();
            this.heal(damage);
            held.addEffect(new MobEffectInstance(GoetyEffects.ACID_VENOM.get(), 900, 1), this);
            this.playSound(ModSounds.SPIDER_BITE.get(), this.getSoundVolume(),
                    (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
            this.playSound(SoundEvents.PLAYER_BURP, this.getSoundVolume(),
                    (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
        }
    }

    private void clearVenomInvulnerability(LivingEntity target) {
        DamageSource last = target.getLastDamageSource();
        if (last != null && last.is(ModDamageSource.VENOM)) {
            target.invulnerableTime = 0;
        }
    }

    private void releaseWebEat() {
        LivingEntity held = this.webEatVictim;
        if (held != null) {
            held.stopRiding();
        }
        this.webEatVictim = null;
    }

    public boolean isGrabbing() {
        return this.getAttackType() == AbstractBroodMother.EAT_ATTACK;
    }

    public boolean isGrabbingPassenger(Entity entity) {
        return this.isGrabbing() && entity == this.getFirstPassenger();
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return this.isGrabbing() ? null : super.getControllingPassenger();
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if (this.isGrabbing() && passenger == this.getFirstPassenger()) {
            Vec3 front = MobUtil.getFrontPos(this, 2.1875D);
            moveFunction.accept(passenger, front.x, this.getY(), front.z);
        } else {
            super.positionRider(passenger, moveFunction);
        }
    }

    public class OminousBigJumpGoal extends AbstractBroodMother.BroodMotherGoal {

        private int airTicks;
        private boolean landed;

        @Override
        public boolean canUse() {
            LivingEntity target = OminousWebBroodMother.this.getTarget();
            if (target == null || OminousWebBroodMother.this.bigJumpCooldown > 0
                    || OminousWebBroodMother.this.isStaying()
                    || !OminousWebBroodMother.this.hasLineOfSight(target)
                    || !this.hasJumpHeadroom()) {
                return false;
            }
            double distance = OminousWebBroodMother.this.distanceTo(target);
            return distance >= 6.0D && distance <= 12.0D;
        }

        @Override
        public boolean canContinueToUse() {
            return !this.landed && this.airTicks <= 60;
        }

        @Override
        public void start() {
            LivingEntity target = OminousWebBroodMother.this.getTarget();
            this.airTicks = 0;
            this.landed = false;
            OminousWebBroodMother.this.setAnimationState(AbstractBroodMother.JUMP);
            OminousWebBroodMother.this.setAttackType(9);
            OminousWebBroodMother.this.jumpTicks = 40;
            OminousWebBroodMother.this.playSound(SoundEvents.PLAYER_ATTACK_STRONG, 2.0F, 0.75F);
            if (target != null) {
                MobUtil.instaLook(OminousWebBroodMother.this, target);
                Vec3 delta = target.position().subtract(OminousWebBroodMother.this.position());
                Vec3 flat = new Vec3(delta.x, 0.0D, delta.z);
                if (flat.lengthSqr() < 1.0E-4D) {
                    Vec3 look = OminousWebBroodMother.this.getLookAngle();
                    flat = new Vec3(look.x, 0.0D, look.z);
                }
                if (flat.lengthSqr() < 1.0E-4D) {
                    flat = new Vec3(0.0D, 0.0D, 1.0D);
                }
                flat = flat.normalize();
                double distance = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
                double speed = Mth.clamp(distance / 10.3D, 0.2D, 1.35D);
                OminousWebBroodMother.this.setDeltaMovement(flat.x * speed, 0.91D, flat.z * speed);
                OminousWebBroodMother.this.hasImpulse = true;
            }
        }

        @Override
        public void tick() {
            ++this.airTicks;
            if (!this.landed && this.airTicks > 3 && OminousWebBroodMother.this.onGround()) {
                this.landed = true;
                if (OminousWebBroodMother.this.level() instanceof ServerLevel serverLevel) {
                    OminousWebBroodMother.this.jumpSlam(serverLevel);
                }
            }
        }

        @Override
        public void stop() {
            OminousWebBroodMother.this.setAnimationState(0);
            OminousWebBroodMother.this.setAttackTicks(0);
            OminousWebBroodMother.this.setAttackType(0);
            OminousWebBroodMother.this.jumpTicks = 0;
            OminousWebBroodMother.this.bigJumpCooldown = MathHelper.secondsToTicks(15);
        }

        private boolean hasJumpHeadroom() {
            AABB box = OminousWebBroodMother.this.getBoundingBox();
            AABB check = new AABB(box.minX, box.maxY, box.minZ, box.maxX, box.maxY + 5.0D, box.maxZ);
            return OminousWebBroodMother.this.level().noCollision(OminousWebBroodMother.this, check);
        }
    }

    public class OminousNormalChargeGoal extends AbstractBroodMother.BroodMotherGoal {

        @Override
        public boolean canUse() {
            LivingEntity target = OminousWebBroodMother.this.getTarget();
            if (target == null || target.hasEffect(GoetyEffects.TANGLED.get())
                    || OminousWebBroodMother.this.normalChargeCooldown > 0
                    || OminousWebBroodMother.this.isStaying()
                    || !OminousWebBroodMother.this.hasLineOfSight(target)) {
                return false;
            }
            double distance = OminousWebBroodMother.this.distanceTo(target);
            return distance >= 4.0D && distance <= 20.0D;
        }

        @Override
        public boolean canContinueToUse() {
            return (OminousWebBroodMother.this.getAttackTicks() <= 25
                    || !OminousWebBroodMother.this.onGround() && OminousWebBroodMother.this.getAttackTicks() <= 30)
                    && OminousWebBroodMother.this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK;
        }

        @Override
        public void start() {
            OminousWebBroodMother.this.setAnimationState(AbstractBroodMother.CHARGE);
            OminousWebBroodMother.this.setAttackType(AbstractBroodMother.CHARGE_ATTACK);
            LivingEntity target = OminousWebBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(OminousWebBroodMother.this, target);
            }
        }

        @Override
        public void tick() {
            OminousWebBroodMother.this.getNavigation().stop();
            OminousWebBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
        }

        @Override
        public void stop() {
            OminousWebBroodMother.this.setAnimationState(0);
            OminousWebBroodMother.this.setAttackTicks(0);
            OminousWebBroodMother.this.setAttackType(0);
            OminousWebBroodMother.this.normalChargeCooldown = MathHelper.secondsToTicks(15);
        }
    }

    public class OminousSummonSpidersGoal extends AbstractBroodMother.BroodMotherGoal {

        @Override
        public boolean canUse() {
            int count = OminousWebBroodMother.this.level().getEntitiesOfClass(SpiderServant.class,
                    OminousWebBroodMother.this.getBoundingBox().inflate(32.0D, 16.0D, 32.0D),
                    servant -> servant.isAlive() && servant.getTrueOwner() == OminousWebBroodMother.this).size();
            LivingEntity target = OminousWebBroodMother.this.getTarget();
            return count < 16 && OminousWebBroodMother.this.getSummonCooldown() <= 0 && target != null
                    && (target.distanceTo(OminousWebBroodMother.this) > 10.0D || OminousWebBroodMother.this.getMultiLay() > 0);
        }

        @Override
        public boolean canContinueToUse() {
            return OminousWebBroodMother.this.getAttackTicks() <= 20
                    && OminousWebBroodMother.this.getAttackType() == AbstractBroodMother.LAY_EGG_ATTACK;
        }

        @Override
        public void start() {
            OminousWebBroodMother.this.setAnimationState(AbstractBroodMother.LAY_EGGS);
            OminousWebBroodMother.this.setAttackType(AbstractBroodMother.LAY_EGG_ATTACK);
            if (OminousWebBroodMother.this.getMultiLay() <= 0) {
                int i = 0;
                int max = MobUtil.healthIsHalved(OminousWebBroodMother.this) ? 5 : 3;
                for (int j = 0; j < max; ++j) {
                    if (!OminousWebBroodMother.this.getRandom().nextBoolean() && (max != 5 || i >= 3)) {
                        continue;
                    }
                    ++i;
                }
                OminousWebBroodMother.this.setMultiLay(i);
            }
        }

        @Override
        public void tick() {
            OminousWebBroodMother.this.getNavigation().stop();
            OminousWebBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            LivingEntity target = OminousWebBroodMother.this.getTarget();
            if (target != null) {
                OminousWebBroodMother.this.getLookControl().setLookAt(target, 100.0F, 100.0F);
            }
        }

        @Override
        public void stop() {
            OminousWebBroodMother.this.setAnimationState(0);
            OminousWebBroodMother.this.setAttackTicks(0);
            OminousWebBroodMother.this.setAttackType(0);
            if (OminousWebBroodMother.this.getMultiLay() > 1) {
                OminousWebBroodMother.this.setSummonCooldown(MathHelper.secondsToTicks(1));
                OminousWebBroodMother.this.setMultiLay(OminousWebBroodMother.this.getMultiLay() - 1);
            } else {
                OminousWebBroodMother.this.setSummonCooldown(MathHelper.secondsToTicks(7));
                OminousWebBroodMother.this.setMultiLay(0);
            }
        }
    }

    public class OminousEatGoal extends AbstractBroodMother.BroodMotherGoal {

        public Spider victim = null;

        @Override
        public boolean canUse() {
            return OminousWebBroodMother.this.isHungry() && !this.getVictims().isEmpty();
        }

        @Override
        public boolean canContinueToUse() {
            return OminousWebBroodMother.this.getAttackTicks() <= 40
                    && OminousWebBroodMother.this.getAttackType() == AbstractBroodMother.EAT_ATTACK;
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.victim = null;
            OminousWebBroodMother.this.setAnimationState(AbstractBroodMother.EAT);
            OminousWebBroodMother.this.setAttackType(AbstractBroodMother.EAT_ATTACK);
        }

        @Override
        public void tick() {
            OminousWebBroodMother.this.getNavigation().stop();
            OminousWebBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            if (OminousWebBroodMother.this.getAttackTicks() >= 10) {
                if (this.victim != null && this.victim.isAlive()) {
                    this.victim.getNavigation().stop();
                    this.victim.getMoveControl().strafe(0.0F, 0.0F);
                    this.victim.setPos(MobUtil.getFrontPos(OminousWebBroodMother.this, 1.0D));
                    MobUtil.instaLook(OminousWebBroodMother.this, this.victim);
                    MobUtil.instaLook(this.victim, OminousWebBroodMother.this);
                    if (OminousWebBroodMother.this.getAttackTicks() % 4 == 0) {
                        OminousWebBroodMother.this.playSound(ModSounds.SPIDER_BITE.get(), OminousWebBroodMother.this.getSoundVolume(),
                                (OminousWebBroodMother.this.getRandom().nextFloat() - OminousWebBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                    }
                    float initialHealth = this.victim.getHealth();
                    if (this.victim.hurt(OminousWebBroodMother.this.damageSources().starve(), this.victim.getMaxHealth() * 0.25F)) {
                        this.victim.invulnerableTime = 15;
                        float currentHealth = this.victim.getHealth();
                        OminousWebBroodMother.this.heal(initialHealth - currentHealth);
                        OminousWebBroodMother.this.playSound(SoundEvents.PLAYER_BURP, OminousWebBroodMother.this.getSoundVolume(),
                                (OminousWebBroodMother.this.getRandom().nextFloat() - OminousWebBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                    }
                } else if (!this.getVictims().isEmpty()) {
                    this.victim = this.getVictims().get(0);
                }
            }
        }

        public List<Spider> getVictims() {
            return OminousWebBroodMother.this.level().getEntitiesOfClass(Spider.class, OminousWebBroodMother.this.getBoundingBox().inflate(1.0D),
                    victim -> victim.isAlive() && OminousWebBroodMother.this.hasLineOfSight(victim)
                            && (!(victim instanceof OwnableEntity ownable) || ownable.getOwner() == OminousWebBroodMother.this || ownable.getOwner() == null));
        }

        @Override
        public void stop() {
            if (this.victim != null && this.victim.isAlive()) {
                float initialHealth = this.victim.getHealth();
                if (this.victim.hurt(OminousWebBroodMother.this.damageSources().starve(), this.victim.getMaxHealth())) {
                    this.victim.invulnerableTime = 15;
                    float currentHealth = this.victim.getHealth();
                    OminousWebBroodMother.this.heal(initialHealth - currentHealth);
                    OminousWebBroodMother.this.playSound(SoundEvents.PLAYER_BURP, OminousWebBroodMother.this.getSoundVolume(),
                            (OminousWebBroodMother.this.getRandom().nextFloat() - OminousWebBroodMother.this.getRandom().nextFloat()) * 0.2F + 1.0F);
                }
            }
            OminousWebBroodMother.this.setAnimationState(0);
            OminousWebBroodMother.this.setAttackTicks(0);
            OminousWebBroodMother.this.setAttackType(0);
            OminousWebBroodMother.this.setHungry(false);
        }
    }
}

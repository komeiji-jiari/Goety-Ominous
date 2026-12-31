package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.common.entities.projectiles.NetherMeteor;
import com.Polarice3.Goety.common.network.ModServerBossInfo;
import com.Polarice3.Goety.utils.ExplosionUtil;
import com.Polarice3.Goety.utils.LootingExplosion;
import com.Polarice3.Goety.utils.MiscCapHelper;
import com.Polarice3.Goety.utils.MobUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.entity.EntityInLevelCallback;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class LavaChickenEntity extends Monster {
    private static final float DAMAGE_CAP = 20.0F;
    private static final float NETHER_DAMAGE_MULTIPLIER = 0.5F;
    private static final double DOMAIN_RADIUS = 32.0D;
    private static final float REGEN_PER_SECOND = 1.5F;
    private static final int TARGET_TIMEOUT_TICKS = 3600;
    private static final int FINAL_XP = 12000;
    private static final EntityDataAccessor<Integer> LIFE =
            SynchedEntityData.defineId(LavaChickenEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> BATTLING =
            SynchedEntityData.defineId(LavaChickenEntity.class, EntityDataSerializers.BOOLEAN);
    private static final BossEvent.BossBarColor[] COLORS = new BossEvent.BossBarColor[]{
            BossEvent.BossBarColor.WHITE, BossEvent.BossBarColor.GREEN, BossEvent.BossBarColor.BLUE,
            BossEvent.BossBarColor.RED, BossEvent.BossBarColor.YELLOW, BossEvent.BossBarColor.PURPLE,
            BossEvent.BossBarColor.PINK};
    private static final Set<String> CONTROL = Set.of("stun", "stunned", "freeze", "frozen", "freezing",
            "immobilized", "immobilize", "slowness", "entangled", "entangle", "rooted", "paralyzed", "paralysis",
            "trembling", "tangled", "trapped", "ensnared", "snared", "staggered", "chilled", "ice_bound", "bound",
            "fear", "terrified", "silence", "silenced", "stagger", "anchored");

    final ModServerBossInfo bossInfo;
    final Fight fight = new Fight(this);

    public float flap;
    public float flapSpeed;
    public float oFlap;
    public float oFlapSpeed;
    public float flapping = 1.0F;
    private float nextFlap = 1.0F;

    private int tier;
    private int tail = -1;
    private boolean entered;
    private boolean finished;
    private LivingEntity stallTarget;
    private int stallTicks;
    private UUID preferred;
    private DamageSource lethal;
    private UUID killer;
    private int restoreWait;
    private int shownTitle = -1;
    private int idleTicks;
    private int deathStep;

    public LavaChickenEntity(EntityType<? extends LavaChickenEntity> type, Level level) {
        super(type, level);
        this.bossInfo = new ModServerBossInfo(this, BossEvent.BossBarColor.RED, true, true);
        this.xpReward = 0;
        this.setPersistenceRequired();
        this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.LAVA, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setHealth(this.getMaxHealth());
        this.updateBar();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 300.0D)
                .add(Attributes.ARMOR, 12.0D)
                .add(Attributes.ARMOR_TOUGHNESS, 6.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(LIFE, 1);
        this.entityData.define(BATTLING, false);
    }

    public boolean battling() {
        return this.entityData.get(BATTLING);
    }

    public int life() {
        return this.entityData.get(LIFE);
    }

    public int tier() {
        return this.tier;
    }

    public int tailTick() {
        return this.tail;
    }

    public boolean inTail() {
        return this.tail >= 0;
    }

    ServerLevel server() {
        return (ServerLevel) this.level();
    }

    private void updateBar() {
        int phase = this.life();
        int title = this.inTail() && phase == 7 ? 8 : phase;
        if (this.shownTitle != title) {
            this.shownTitle = title;
            this.bossInfo.setName(Component.translatable("boss.lava_chicken.title." + title));
            this.bossInfo.setColor(COLORS[phase - 1]);
        }
        this.bossInfo.setProgress(this.inTail() ? 0.0F
                : Mth.clamp(this.getHealth() / this.getMaxHealth(), 0.0F, 1.0F));
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossInfo.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }

    static Component yell(Component text) {
        return Component.literal("lava chicken ").append(text).withStyle(ChatFormatting.YELLOW);
    }

    static Component chat(Component text) {
        return Component.translatable("chat.type.text", Component.literal("lava chicken"), text);
    }

    void say(Component message) {
        for (ServerPlayer player : this.bossInfo.getPlayers()) {
            player.sendSystemMessage(message);
        }
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return Footwork.navigation(this, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this) {
            @Override
            public boolean canUse() {
                return !LavaChickenEntity.this.inTail() && super.canUse();
            }
        });
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0) {
            @Override
            public boolean canUse() {
                LivingEntity target = LavaChickenEntity.this.getTarget();
                return !LavaChickenEntity.this.inTail()
                        && (target == null || LavaChickenEntity.this.distanceToSqr(target) > 1024.0D)
                        && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                LivingEntity target = LavaChickenEntity.this.getTarget();
                return !LavaChickenEntity.this.inTail()
                        && (target == null || LavaChickenEntity.this.distanceToSqr(target) > 1024.0D)
                        && super.canContinueToUse();
            }
        });
    }

    @Override
    public void setTarget(@Nullable LivingEntity entity) {
        if (entity != null && (entity == this || this.own(entity) || Army.isEcho(entity))) {
            return;
        }
        super.setTarget(entity);
        LivingEntity chosen = this.getTarget();
        if (chosen != null) {
            this.preferred = chosen.getUUID();
            this.restoreWait = 0;
        } else if (entity == null) {
            this.preferred = null;
        }
    }

    boolean own(Entity e) {
        if (e == this) {
            return true;
        }
        if (Army.effectOf(e, this)) {
            return true;
        }
        if (e instanceof IOwned owned) {
            if (this.getUUID().equals(owned.getOwnerId())) {
                return true;
            }
        }
        return Army.belongs(e, this);
    }

    @Override
    public boolean isAlliedTo(Entity entity) {
        return entity != null && (this.own(entity) || super.isAlliedTo(entity));
    }

    boolean hostile(LivingEntity victim) {
        if (victim == null || !victim.isAlive() || victim.level() != this.level()
                || victim.isSpectator()
                || victim instanceof Player p && p.isCreative()
                || !(victim instanceof Mob) && !(victim instanceof Player)
                || this.own(victim)) {
            return false;
        }
        return true;
    }

    LivingEntity scriptOpponent() {
        if (this.killer != null) {
            Entity actor = this.server().getEntity(this.killer);
            if (actor instanceof LivingEntity living && living.isAlive() && living.level() == this.level()) {
                return living;
            }
        }
        Player nearest = null;
        double best = Double.MAX_VALUE;
        for (Player player : this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(40.0D),
                player -> player != null && !player.isSpectator())) {
            double dist = this.distanceToSqr(player);
            if (dist < best) {
                best = dist;
                nearest = player;
            }
        }
        return nearest;
    }

    private LivingEntity chooseTarget() {
        LivingEntity current = this.getTarget();
        if (current != null && this.hostile(current) && this.distanceToSqr(current) < 9216.0D) {
            return current;
        }
        if (current != null) {
            this.setTarget(null);
        }
        if (this.preferred != null) {
            Entity restored = this.server().getEntity(this.preferred);
            if (restored instanceof LivingEntity living && living.isAlive() && !this.own(living)) {
                this.setTarget(living);
                if (this.hostile(living)) {
                    return living;
                }
                this.setTarget(null);
            }
            if (++this.restoreWait < 100) {
                return null;
            }
            this.preferred = null;
        }
        LivingEntity nearest = null;
        double best = 1600.0D;
        for (LivingEntity candidate : this.level().getEntitiesOfClass(LivingEntity.class,
                this.getBoundingBox().inflate(40.0D), this::hostile)) {
            double dist = this.distanceToSqr(candidate);
            if (dist <= best) {
                best = dist;
                nearest = candidate;
            }
        }
        if (nearest != null) {
            this.setTarget(nearest);
        }
        return this.getTarget();
    }

    private LivingEntity checkTargetTimeout(LivingEntity target) {
        if (target == null) {
            this.stallTarget = null;
            this.stallTicks = 0;
            return null;
        }
        if (target instanceof Player) {
            this.stallTarget = null;
            this.stallTicks = 0;
            return target;
        }
        if (target != this.stallTarget) {
            this.stallTarget = target;
            this.stallTicks = 0;
            return target;
        }
        if (++this.stallTicks >= TARGET_TIMEOUT_TICKS) {
            target.discard();
            this.setTarget(null);
            this.stallTarget = null;
            this.stallTicks = 0;
            return null;
        }
        return target;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.finished) {
            return;
        }
        LivingEntity target = this.checkTargetTimeout(this.chooseTarget());
        this.entityData.set(BATTLING, target != null || this.inTail() && this.entered);
        if (!this.inTail() && this.life() == 7 && target instanceof Player) {
            if (++this.idleTicks >= 6000) {
                this.idleTicks = 0;
                this.say(chat(Component.translatable("message.goetyominous.lava_chicken.timeout")));
                this.die(this.damageSources().generic());
                return;
            }
        } else {
            this.idleTicks = 0;
        }
        if (!this.inTail() && !this.hasEffect(MobEffects.MOVEMENT_SPEED)) {
            this.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, -1, 1, false, false, false));
        }
        if (target != null && !this.entered) {
            this.entered = true;
            this.say(yell(Component.translatable("message.goetyominous.lava_chicken.join")));
        }
        if (this.getY() < (double) (this.level().getMinBuildHeight() - 15)) {
            this.kill();
            return;
        }
        if (!this.inTail()) {
            int unlocked = this.life() == 7 ? 3 : Repertoire.tier(this.getHealth());
            if (unlocked > this.tier) {
                this.fight.unlock(this.tier, unlocked);
                this.tier = unlocked;
            }
            this.fight.normal(target);
        } else {
            this.setDeltaMovement(Vec3.ZERO);
            this.fallDistance = 0.0F;
            LivingEntity opponent = target != null ? target : this.scriptOpponent();
            if (opponent != null) {
                this.fight.finale(opponent, this.tail);
            } else {
                this.fight.noOpponent();
            }
            if (++this.tail >= Repertoire.DURATION[this.life()]) {
                if (this.fight.army.tailGuardsAlive()) {
                    this.tail = 0;
                    this.fight.restartTail();
                } else {
                    this.finishTail();
                }
            }
        }
        if (!this.finished) {
            this.updateBar();
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.GENERIC_KILL)) {
            this.kill();
            return true;
        }
        if (this.finished || this.inTail()
                || source.is(DamageTypeTags.IS_FIRE) || source.is(DamageTypeTags.IS_FALL)
                || source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.FREEZE)
                || source.getDirectEntity() instanceof NetherMeteor || source.getEntity() instanceof NetherMeteor
                || source.getEntity() != null && this.own(source.getEntity())) {
            return false;
        }
        if (!this.level().isClientSide && source.getEntity() instanceof Player) {
            this.idleTicks = 0;
        }
        if (!(this.level().isClientSide || !(source.getEntity() instanceof LivingEntity aggressor)
                || aggressor instanceof Player p && (p.isCreative() || p.isSpectator())
                || this.getTarget() != null && this.getTarget().isAlive())) {
            if (aggressor instanceof IOwned servant && servant.getTrueOwner() instanceof Player master) {
                this.setTarget(master);
            } else {
                this.setTarget(aggressor);
            }
        }
        boolean result = super.hurt(source, amount);
        if (!this.level().isClientSide && !this.finished) {
            this.updateBar();
        }
        return result;
    }

    private void beginTail(DamageSource source) {
        if (this.finished || this.inTail() || this.level().isClientSide) {
            return;
        }
        this.tier = 3;
        this.tail = 0;
        this.idleTicks = 0;
        this.lethal = source;
        this.killer = source.getEntity() == null ? null : source.getEntity().getUUID();
        this.getNavigation().stop();
        this.setNoGravity(true);
        this.setDeltaMovement(Vec3.ZERO);
        this.fight.beginTail();
        this.removeAllEffects();
        MiscCapHelper.setShields(this, 0);
        MiscCapHelper.setShieldTime(this, 0);
        this.updateBar();
        if (this.life() >= 2) {
            this.say(chat(Component.translatable("message.goetyominous.lava_chicken.farewell." + this.life())));
        }
    }

    @Override
    public void heal(float amount) {
        if (!this.inTail() && !this.finished) {
            super.heal(amount);
        }
    }

    @Override
    public void die(DamageSource source) {
        if (this.level().isClientSide || this.finished) {
            super.die(source);
            return;
        }
        if (this.getHealth() <= 0.0F) {
            this.setHealth(1.0F);
        }
        this.beginTail(source);
    }

    @Override
    protected void tickDeath() {
        ++this.deathStep;
        if (this.level().isClientSide) {
            return;
        }
        if (!this.finished) {
            if (this.deathStep >= 20 && !this.isRemoved()) {
                this.remove(RemovalReason.KILLED);
            }
            return;
        }
        this.setNoGravity(true);
        if (this.deathStep < 180) {
            if (this.deathStep > 20) {
                this.move(MoverType.SELF, new Vec3(0.0D, 0.1D, 0.0D));
            }
            ExplosionUtil.lootExplode(this.level(), this, this.getRandomX(1.0D), this.getRandomY(), this.getRandomZ(1.0D),
                    0.0F, false, Explosion.BlockInteraction.KEEP, LootingExplosion.Mode.LOOT);
        } else if (this.deathStep != 200) {
            this.move(MoverType.SELF, Vec3.ZERO);
        }
        if (this.deathStep >= 200) {
            this.move(MoverType.SELF, new Vec3(0.0D, -4.0D, 0.0D));
            if (this.onGround() || this.getY() <= (double) this.level().getMinBuildHeight()) {
                ServerLevel serverLevel = this.server();
                for (int k = 0; k < 200; ++k) {
                    float f2 = this.random.nextFloat() * 4.0F;
                    float f1 = this.random.nextFloat() * ((float) Math.PI * 2F);
                    double d1 = (double) (Mth.cos(f1) * f2);
                    double d2 = 0.01D + this.random.nextDouble() * 0.5D;
                    double d3 = (double) (Mth.sin(f1) * f2);
                    serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX() + d1 * 0.1D, this.getY() + 0.3D, this.getZ() + d3 * 0.1D, 0, d1, d2, d3, 0.5D);
                    serverLevel.sendParticles(ParticleTypes.FLAME, this.getX() + d1 * 0.1D, this.getY() + 0.3D, this.getZ() + d3 * 0.1D, 0, d1, d2, d3, 0.5D);
                }
                serverLevel.sendParticles(ParticleTypes.EXPLOSION_EMITTER, this.getX(), this.getY(), this.getZ(), 0, 1.0D, 0.0D, 0.0D, 0.5D);
                this.playSound(SoundEvents.GENERIC_EXPLODE, 4.0F, (1.0F + (this.level().random.nextFloat() - this.level().random.nextFloat()) * 0.2F) * 0.7F);
                ExperienceOrb.award(serverLevel, this.position(), FINAL_XP);
                for (ServerPlayer player : serverLevel.getServer().getPlayerList().getPlayers()) {
                    player.playNotifySound(SoundEvents.CHICKEN_DEATH, SoundSource.HOSTILE, 10.0F, 0.5F);
                }
                this.die(this.lethal);
                this.remove(RemovalReason.KILLED);
            }
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3 && this.level().isClientSide) {
            this.setHealth(0.0F);
            this.die(this.damageSources().generic());
            return;
        }
        super.handleEntityEvent(id);
    }

    private void finishTail() {
        this.fight.reset();
        this.setNoGravity(false);
        this.setInvisible(false);
        this.setDeltaMovement(Vec3.ZERO);
        this.fallDistance = 0.0F;
        this.removeAllEffects();
        MiscCapHelper.setShields(this, 0);
        MiscCapHelper.setShieldTime(this, 0);
        this.say(yell(Component.translatable("message.goetyominous.lava_chicken.leave")));
        if (this.life() == 7) {
            this.finished = true;
            this.entityData.set(BATTLING, false);
            List<UUID> viewers = this.bossInfo.getPlayers().stream().map(Entity::getUUID).toList();
            LavaChickenEvents.later(this.server().getServer(), viewers);
            this.bossInfo.setVisible(false);
            if (this.lethal == null && this.killer != null) {
                Entity actor = this.server().getEntity(this.killer);
                if (actor instanceof Player p) {
                    this.lethal = this.damageSources().playerAttack(p);
                } else if (actor instanceof LivingEntity m) {
                    this.lethal = this.damageSources().mobAttack(m);
                }
            }
            this.setHealth(0.0F);
            if (this.lethal == null) {
                this.lethal = this.damageSources().generic();
            }
            return;
        }
        this.entityData.set(LIFE, this.life() + 1);
        this.tail = -1;
        this.tier = this.life() == 7 ? 3 : 0;
        this.lethal = null;
        this.killer = null;
        this.invulnerableTime = 0;
        this.setHealth(this.getMaxHealth());
        this.updateBar();
        this.say(yell(Component.translatable("message.goetyominous.lava_chicken.join")));
        this.playSound(SoundEvents.CHICKEN_AMBIENT, 1.5F, this.life() == 7 ? 0.85F : 1.15F);
        if (this.life() == 7) {
            this.say(chat(Component.translatable("message.goetyominous.lava_chicken.one_more")));
        }
    }

    @Override
    public void kill() {
        if (!this.level().isClientSide) {
            this.finished = true;
            this.fight.reset();
            this.bossInfo.setVisible(false);
        }
        this.discard();
    }

    @Override
    public boolean isNoAi() {
        return false;
    }

    @Override
    public void setLevelCallback(EntityInLevelCallback callback) {
        super.setLevelCallback(callback instanceof DiscardGuard ? callback : new DiscardGuard(callback));
    }

    @Override
    public void remove(Entity.RemovalReason reason) {
        if (reason == Entity.RemovalReason.DISCARDED && this.discardImmune()) {
            return;
        }
        if (!this.level().isClientSide && this.fight != null) {
            this.fight.release();
            if (reason.shouldDestroy() && !this.finished) {
                this.fight.army.clear();
            }
            this.bossInfo.removeAllPlayers();
        }
        super.remove(reason);
    }

    private boolean discardImmune() {
        return !this.finished && !this.level().isClientSide;
    }

    private void clearRemoval() {
        this.unsetRemoved();
    }

    private final class DiscardGuard implements EntityInLevelCallback {
        private final EntityInLevelCallback delegate;

        private DiscardGuard(EntityInLevelCallback delegate) {
            this.delegate = delegate;
        }

        @Override
        public void onMove() {
            this.delegate.onMove();
        }

        @Override
        public void onRemove(Entity.RemovalReason reason) {
            if (reason == Entity.RemovalReason.DISCARDED && LavaChickenEntity.this.discardImmune()) {
                LavaChickenEntity.this.clearRemoval();
                return;
            }
            this.delegate.onRemove(reason);
        }
    }

    @Override
    public void checkDespawn() {
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        ResourceLocation id = ForgeRegistries.MOB_EFFECTS.getKey(effect.getEffect());
        return effect.getEffect() != MobEffects.LEVITATION
                && effect.getEffect() != MobEffects.MOVEMENT_SLOWDOWN
                && (id == null || !CONTROL.contains(id.getPath())) && super.canBeAffected(effect);
    }

    @Override
    public boolean canFreeze() {
        return false;
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    protected boolean shouldDropLoot() {
        return false;
    }

    @Override
    public boolean shouldDropExperience() {
        return false;
    }

    @Override
    protected void dropAllDeathLoot(DamageSource source) {
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.CHICKEN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.CHICKEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.CHICKEN_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState block) {
        this.playSound(SoundEvents.CHICKEN_STEP, 0.15F, 1.0F);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Life", this.life());
        tag.putInt("Tier", this.tier);
        tag.putInt("Tail", this.tail);
        tag.putBoolean("InGroup", this.entered);
        tag.putBoolean("Finished", this.finished);
        tag.putInt("Idle", this.idleTicks);
        tag.putInt("DeathStep", this.deathStep);
        if (this.preferred != null) {
            tag.putUUID("Opponent", this.preferred);
        }
        if (this.killer != null) {
            tag.putUUID("Killer", this.killer);
        }
        tag.put("Fight", this.fight.save());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(LIFE, Mth.clamp(tag.getInt("Life"), 1, 7));
        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.3D);
        this.tier = this.life() == 7 ? 3
                : Mth.clamp(Math.max(Repertoire.tier(this.getHealth()), tag.getInt("Tier")), 0, 3);
        this.tail = tag.contains("Tail")
                ? Mth.clamp(tag.getInt("Tail"), -1, Repertoire.DURATION[this.life()] - 1) : -1;
        this.entered = tag.getBoolean("InGroup");
        this.finished = tag.getBoolean("Finished");
        this.idleTicks = tag.getInt("Idle");
        this.deathStep = tag.getInt("DeathStep");
        this.preferred = tag.hasUUID("Opponent") ? tag.getUUID("Opponent") : null;
        this.killer = tag.hasUUID("Killer") ? tag.getUUID("Killer") : null;
        this.fight.load(tag.getCompound("Fight"));
        if (this.finished) {
            this.bossInfo.setVisible(false);
        }
        this.setNoGravity(this.inTail());
        this.setInvisible(false);
        this.updateBar();
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.92F;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.oFlap = this.flap;
        this.oFlapSpeed = this.flapSpeed;
        this.flapSpeed += (this.onGround() ? -1.0F : 4.0F) * 0.3F;
        this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);
        if (!this.onGround() && this.flapping < 1.0F) {
            this.flapping = 1.0F;
        }
        this.flapping *= 0.9F;
        this.flap += this.flapping * 2.0F;
    }

    @Override
    protected boolean isFlapping() {
        return this.flyDist > this.nextFlap;
    }

    @Override
    protected void onFlap() {
        this.nextFlap = this.flyDist + this.flapSpeed / 2.0F;
    }

    @Override
    public void tick() {
        super.tick();
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (this.finished) {
            return;
        }
        this.passiveRegen();
        this.applyDomainEffects(serverLevel);
        if (this.tickCount % 5 == 0) {
            this.bossInfo.update();
        }
        this.bossInfo.setProgress(this.getPhaseProgress());
    }

    public float getPhaseProgress() {
        return this.inTail() ? 0.0F : Mth.clamp(this.getHealth() / this.getMaxHealth(), 0.0F, 1.0F);
    }

    public void handlePhaseDamage(LivingDamageEvent event) {
        if (this.level().isClientSide) {
            return;
        }
        DamageSource source = event.getSource();
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return;
        }
        float amount = Math.min(event.getAmount(), DAMAGE_CAP);
        if (this.level().dimension() == Level.NETHER) {
            amount *= NETHER_DAMAGE_MULTIPLIER;
        }
        if (this.hasNearbyPlayer() && !(source.getEntity() instanceof Player)) {
            amount *= 0.5F;
        }
        event.setAmount(amount);
    }

    private boolean hasNearbyPlayer() {
        return !this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(DOMAIN_RADIUS),
                player -> !player.isCreative() && !player.isSpectator()).isEmpty();
    }

    private void passiveRegen() {
        if (this.inTail() || this.finished) {
            return;
        }
        float ceiling = this.getMaxHealth();
        if (this.getHealth() >= ceiling) {
            return;
        }
        int interval = this.life() >= 2 ? 10 : 20;
        if (this.tickCount % interval == 0) {
            this.heal(Math.min(REGEN_PER_SECOND, ceiling - this.getHealth()));
        }
    }

    private void applyDomainEffects(ServerLevel serverLevel) {
        AABB area = this.getBoundingBox().inflate(DOMAIN_RADIUS);
        for (LivingEntity entity : serverLevel.getEntitiesOfClass(LivingEntity.class, area, LivingEntity::isAlive)) {
            if (entity == this) {
                continue;
            }
            if (entity instanceof ServerPlayer player) {
                if (player.isCreative() || player.isSpectator()) {
                    continue;
                }
                if (player.getAbilities().flying) {
                    player.getAbilities().flying = false;
                    player.onUpdateAbilities();
                }
            }
            if (entity.isInWater() && !MobUtil.areAllies(this, entity)) {
                this.applyWaterDamage(entity);
            }
        }
    }

    private void applyWaterDamage(LivingEntity entity) {
        DamageSource source = this.damageSources().indirectMagic(this, this);
        if (entity.isInvulnerableTo(source)) {
            return;
        }
        float health = entity.getHealth();
        if (health > 1.0F) {
            entity.setHealth(health - 1.0F);
        } else {
            entity.invulnerableTime = 0;
            entity.hurt(source, Float.MAX_VALUE);
        }
    }

    @Override
    public void knockback(double strength, double x, double z) {
    }
}

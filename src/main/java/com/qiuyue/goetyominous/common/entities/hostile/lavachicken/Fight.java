package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.ally.Doppelganger;
import com.Polarice3.Goety.common.entities.projectiles.CorruptedBeam;
import com.Polarice3.Goety.common.entities.projectiles.FireTornado;
import com.Polarice3.Goety.common.entities.projectiles.Hellfire;
import com.Polarice3.Goety.common.entities.projectiles.IceBouquet;
import com.Polarice3.Goety.common.entities.projectiles.MagicBolt;
import com.Polarice3.Goety.common.entities.projectiles.MagicFire;
import com.Polarice3.Goety.common.entities.projectiles.NecroBolt;
import com.Polarice3.Goety.common.entities.projectiles.PoisonBolt;
import com.Polarice3.Goety.common.entities.projectiles.SoulBolt;
import com.Polarice3.Goety.common.entities.projectiles.SpellHurtingProjectile;
import com.Polarice3.Goety.common.entities.projectiles.VoidShock;
import com.Polarice3.Goety.common.entities.projectiles.WitherBolt;
import com.Polarice3.Goety.config.SpellConfig;
import com.Polarice3.Goety.utils.CuriosFinder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.IntConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;

final class Fight {
    static final double TAU = Math.PI * 2;
    final LavaChickenEntity b;
    final Army army;
    final School school;
    final Tails tails;
    final Terrain terrain;
    final Rotation rotation;
    final FlyBy flight;
    LivingEntity target;
    Vec3 center = Vec3.ZERO;
    Vec3 start = Vec3.ZERO;
    Vec3 lock = Vec3.ZERO;
    Vec3 anchor = Vec3.ZERO;
    Vec3 memory = Vec3.ZERO;
    Vec3 lastVelocity = Vec3.ZERO;
    private final Vec3[] history = new Vec3[21];
    private int historyIndex;
    private int previousTarget = -1;
    final int[] cooldown = new int[125];
    final Set<Integer> observed = new HashSet<Integer>();
    final List<Entity> shots = new ArrayList<Entity>();
    final Set<Entity> remnants = new HashSet<Entity>();
    private final Map<EntityType<?>, List<Entity>> hazards = new IdentityHashMap();
    private final List<SpellHurtingProjectile> homing = new ArrayList<SpellHurtingProjectile>();
    final Doppelganger[] echoes = new Doppelganger[4];
    private final List<Action> queue = new ArrayList<Action>();
    int clock;
    int age;
    int waves;
    int flyingUntil;
    int escapeUntil;
    int protectUntil;
    boolean fixed;

    boolean admitEffect(Entity entity) {
        int max;
        if (entity instanceof FireTornado) {
            max = 2;
        } else {
            if (this.b.life() != 7) {
                return true;
            }
            if (entity instanceof Hellfire) {
                max = 10;
            } else if (entity instanceof IceBouquet) {
                max = 8;
            } else if (entity instanceof MagicFire) {
                max = 6;
            } else if (entity instanceof VoidShock) {
                max = 8;
            } else {
                return !(entity instanceof CorruptedBeam);
            }
        }
        List<Entity> active = this.hazards.computeIfAbsent(entity.getType(), unused -> new ArrayList(max));
        active.removeIf(Entity::isRemoved);
        if (active.size() >= max) {
            return false;
        }
        active.add(entity);
        return true;
    }

    Fight(LavaChickenEntity b) {
        this.b = b;
        this.army = new Army(b);
        this.terrain = new Terrain(this);
        this.school = new School(this);
        this.tails = new Tails(this);
        this.rotation = new Rotation(this);
        this.flight = new FlyBy(this);
    }

    ServerLevel level() {
        return this.b.server();
    }

    static Vec3 polar(double r, double angle) {
        return new Vec3(r * Math.cos(angle), 0.0, r * Math.sin(angle));
    }

    static Vec3 middle(LivingEntity mob) {
        return mob.position().add(0.0, (double)mob.getBbHeight() * 0.53, 0.0);
    }

    static Vec3 horizontal(Vec3 v) {
        Vec3 h = v.multiply(1.0, 0.0, 1.0);
        return h.lengthSqr() < 1.0E-4 ? new Vec3(1.0, 0.0, 0.0) : h.normalize();
    }

    static double distanceXZ(Vec3 a, Vec3 b) {
        return a.subtract(b).horizontalDistance();
    }

    Vec3 toward() {
        return Fight.horizontal(this.target.position().subtract(this.b.position()));
    }

    Vec3 perpendicular() {
        return this.toward().yRot(1.5707964f);
    }

    Vec3 predict(double ticks) {
        return this.target.position().add(this.lastVelocity.scale(ticks));
    }

    Vec3 old() {
        Vec3 pos = this.history[this.historyIndex];
        return pos == null ? this.target.position() : pos;
    }

    void sample(LivingEntity who) {
        this.target = who;
        if (who == null) {
            return;
        }
        if (this.previousTarget != who.getId()) {
            Arrays.fill(this.history, who.position());
            this.previousTarget = who.getId();
            this.lastVelocity = Vec3.ZERO;
        } else {
            Vec3 delta = who.position().subtract(this.history[(this.historyIndex + 20) % 21]).multiply(1.0, 0.0, 1.0);
            this.lastVelocity = delta.lengthSqr() > 2.25 ? Vec3.ZERO : delta;
        }
        this.history[this.historyIndex] = who.position();
        this.historyIndex = (this.historyIndex + 1) % 21;
        if (!this.school.channeling((LivingEntity)this.b)) {
            this.b.getLookControl().setLookAt((Entity)who, 70.0f, 70.0f);
            this.b.lookAt((Entity)who, 70.0f, 70.0f);
        }
    }

    void unlock(int from, int to) {
        if (this.b.life() == 1 && from < 2 && to >= 2) {
            this.cooldown[11] = this.clock + 6000;
        }
        this.rotation.unlocked();
        this.sound(SoundEvents.AMETHYST_BLOCK_CHIME, this.b.position(), 1.3f, 0.75f + (float)to * 0.24f);
    }

    boolean ready(int id) {
        return Repertoire.unlocked(this.b.life(), this.b.tier(), id) && (this.b.life() == 7 || this.cooldown[id] <= this.clock);
    }

    void consume(int id) {
        this.cooldown[id] = this.b.life() == 7 ? 0 : this.clock + Focus.cooldown(this.b.life(), id, (LivingEntity)this.b);
        this.observed.add(id);
    }

    void later(int ticks, Runnable action) {
        this.over(ticks, 1, k -> action.run());
    }

    void over(int delay, int duration, IntConsumer action) {
        if (duration <= 0) {
            return;
        }
        if (delay <= 0) {
            action.accept(0);
            if (duration == 1) {
                return;
            }
        }
        this.queue.add(new Action(this.clock + Math.max(0, delay), duration, action));
    }

    void stopActions() {
        this.queue.clear();
        this.school.endChannels();
    }

    private void step() {
        ++this.clock;
        this.army.tick();
        if (this.clock % 20 == 0) {
            this.remnants.removeIf(Entity::isRemoved);
        }
        this.terrain.tick();
        this.shots.removeIf(p -> {
            if (p.isRemoved()) {
                return true;
            }
            if (p.tickCount > 100) {
                p.discard();
                return true;
            }
            return false;
        });
        this.homing.removeIf(Entity::isRemoved);
        if (this.target != null && this.target.isCurrentlyGlowing()) {
            for (SpellHurtingProjectile p2 : this.homing) {
                Vec3 v = p2.getDeltaMovement();
                Vec3 dir = Fight.middle(this.target).subtract(p2.position()).normalize();
                if (!(v.lengthSqr() > 0.01) || !(v.normalize().dot(dir) > 0.5)) continue;
                Vec3 corrected = v.normalize().lerp(dir, 0.023).normalize();
                p2.setDeltaMovement(corrected.scale(v.length()));
                double power = new Vec3(p2.xPower, p2.yPower, p2.zPower).length();
                p2.xPower = corrected.x * power;
                p2.yPower = corrected.y * power;
                p2.zPower = corrected.z * power;
                p2.hasImpulse = true;
            }
        }
        if (!this.queue.isEmpty()) {
            int pending = this.queue.size();
            for (int i = 0; i < pending && i < this.queue.size(); ++i) {
                Action task2 = this.queue.get(i);
                int local = this.clock - task2.start;
                if (local < 0 || local >= task2.length || this.target == null) continue;
                task2.execute.accept(local);
            }
            this.queue.removeIf(task -> this.clock - task.start + 1 >= task.length);
        }
        if (!this.b.inTail() && this.b.life() != 7 && this.clock >= this.flyingUntil && this.b.isNoGravity()) {
            this.b.setNoGravity(false);
            this.b.fallDistance = 0.0f;
        }
        if (this.clock >= this.escapeUntil && this.b.isInvisible()) {
            this.b.setInvisible(false);
        }
    }

    void normal(LivingEntity who) {
        this.sample(who);
        this.step();
        if (who == null) {
            if (this.age > 0) {
                this.rotation.stop();
                this.rotation.reset();
                this.release();
                this.b.setNoGravity(false);
                this.b.setInvisible(false);
                this.age = 0;
            }
            return;
        }
        this.rotation.tick();
        if (this.b.life() == 7) {
            this.flight.tick(who);
        }
        ++this.age;
    }

    void beginTail() {
        this.rotation.stop();
        this.release();
        this.fixed = false;
        this.waves = 0;
        Arrays.fill(this.cooldown, 0);
        this.target = this.b.getTarget();
        if (this.target == null) {
            this.target = this.b.scriptOpponent();
        }
        this.center = this.target != null ? this.target.position() : this.b.position();
        this.start = this.memory = this.b.position();
        this.lock = this.anchor = this.center;
        this.observed.clear();
        this.b.setInvisible(false);
        this.protectUntil = 0;
        this.escapeUntil = 0;
        this.flyingUntil = 0;
        this.army.beginTail();
        this.sound(SoundEvents.END_PORTAL_FRAME_FILL, this.b.position(), 1.25f, 0.78f);
    }

    void restartTail() {
        this.waves = 0;
        this.fixed = false;
        this.stopActions();
        this.clearShots(true);
        this.army.resetWave();
    }

    void finale(LivingEntity who, int tick) {
        this.sample(who);
        this.step();
        this.tails.tick(tick);
    }

    void noOpponent() {
        if (this.target != null) {
            this.target = null;
            this.release();
            if (this.b.inTail()) {
                this.b.setInvisible(false);
                this.b.setDeltaMovement(Vec3.ZERO);
            }
        }
    }

    void clearShots() {
        this.clearShots(false);
    }

    void clearShots(boolean keepGuards) {
        List<Entity> kept = new ArrayList<Entity>();
        for (Entity e : this.remnants) {
            if (e.isRemoved() || Army.belongs(e, this.b)) continue;
            if (keepGuards && Army.isGuard(e)) {
                kept.add(e);
                continue;
            }
            e.discard();
        }
        this.remnants.clear();
        this.remnants.addAll(kept);
        this.hazards.clear();
        for (Entity p : this.shots) {
            if (p.isRemoved()) continue;
            p.discard();
        }
        this.shots.clear();
        this.homing.clear();
    }

    void clearEchoes() {
        for (int i = 0; i < 4; ++i) {
            if (this.echoes[i] != null) {
                this.echoes[i].discard();
            }
            this.echoes[i] = null;
        }
    }

    void release() {
        this.flight.reset();
        this.stopActions();
        this.clearShots();
        this.clearEchoes();
        this.terrain.clear();
    }

    void reset() {
        this.release();
        this.army.clear();
        this.rotation.reset();
        this.protectUntil = 0;
        this.escapeUntil = 0;
        this.flyingUntil = 0;
        this.age = 0;
        this.clock = 0;
        this.previousTarget = -1;
        Arrays.fill(this.cooldown, 0);
        this.observed.clear();
        this.fixed = false;
    }

    void sound(SoundEvent s, Vec3 pos, float volume, float pitch) {
        this.level().playSound(null, pos.x, pos.y, pos.z, s, SoundSource.HOSTILE, volume, pitch);
    }

    Vec3 floor(Vec3 near) {
        BlockPos top = BlockPos.containing((Position)near.add(0.0, 2.0, 0.0));
        if (!this.level().hasChunkAt(top)) {
            return near;
        }
        for (int j = 0; j <= 14; ++j) {
            BlockPos here = top.below(j);
            if (!this.level().getBlockState(here).isFaceSturdy((BlockGetter)this.level(), here, Direction.UP) || !this.level().getBlockState(here.above()).getCollisionShape((BlockGetter)this.level(), here.above()).isEmpty()) continue;
            return new Vec3(near.x, (double)(here.getY() + 1), near.z);
        }
        return near;
    }

    boolean safe(Entity e, Vec3 point) {
        BlockPos p = BlockPos.containing((Position)point);
        return this.level().hasChunkAt(p) && this.level().getWorldBorder().isWithinBounds(p) && this.level().getBlockState(p.below()).isFaceSturdy((BlockGetter)this.level(), p.below(), Direction.UP) && this.level().getFluidState(p).isEmpty() && !this.level().getBlockState(p).is(BlockTags.FIRE) && this.level().noCollision(e, e.getBoundingBox().move(point.subtract(e.position())));
    }

    void move(Vec3 to) {
        if (!this.level().hasChunkAt(BlockPos.containing((Position)to)) || !this.level().getWorldBorder().isWithinBounds(BlockPos.containing((Position)to))) {
            return;
        }
        this.b.setDeltaMovement(Vec3.ZERO);
        this.rotation.stop();
        this.b.setPos(to);
        this.b.fallDistance = 0.0f;
        this.b.hasImpulse = true;
    }

    void blink(Vec3 pos) {
        Vec3 to = this.floor(pos);
        if (!this.safe((Entity)this.b, to)) {
            return;
        }
        this.sound(SoundEvents.ENDERMAN_TELEPORT, this.b.position(), 0.8f, 1.3f);
        NativeEffects.portal(this, this.b.position().add(0.0, 0.75, 0.0));
        this.move(to);
        NativeEffects.portal(this, this.b.position().add(0.0, 0.75, 0.0));
    }

    void drive(LivingEntity mob, Vec3 velocity) {
        if (!this.b.hostile(mob)) {
            return;
        }
        mob.setDeltaMovement(velocity);
        mob.hurtMarked = true;
        mob.hasImpulse = true;
    }

    void ignite(Vec3 p) {
        BlockPos at = BlockPos.containing((Position)p.add(0.0, 0.02, 0.0));
        if (!(this.level().hasChunkAt(at) && this.level().getWorldBorder().isWithinBounds(at) && this.level().isEmptyBlock(at) && ForgeEventFactory.getMobGriefingEvent((Level)this.level(), (Entity)this.b))) {
            return;
        }
        BlockState state = BaseFireBlock.getState((BlockGetter)this.level(), (BlockPos)at);
        if (state.canSurvive((LevelReader)this.level(), at)) {
            this.level().setBlock(at, state, 3);
        }
    }

    void glow(LivingEntity e) {
        if (!e.isCurrentlyGlowing()) {
            e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0, false, true), (Entity)this.b);
        }
    }

    List<LivingEntity> people(AABB box) {
        return this.level().getEntitiesOfClass(LivingEntity.class, box, this.b::hostile);
    }

    boolean hit(LivingEntity who, int id, double strength) {
        boolean ok;
        if (!this.b.hostile(who)) {
            return false;
        }
        if (id == 6) {
            this.glow(who);
            return true;
        }
        float value = (float)((double)Focus.damage(id) * strength);
        boolean bl = ok = value <= 0.0f
                || this.damage(who, this.b.damageSources().indirectMagic(this.b, this.b), value);
        if (!ok) {
            return false;
        }
        switch (id) {
            case 13: {
                who.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 95), (Entity)this.b);
                break;
            }
            case 21: 
            case 59: {
                who.addEffect(new MobEffectInstance(MobEffects.POISON, 55), (Entity)this.b);
                break;
            }
            case 29: {
                who.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 16, 5), (Entity)this.b);
                break;
            }
            case 40: 
            case 62: 
            case 63: 
            case 64: 
            case 65: 
            case 67: 
            case 69: {
                who.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 25, 1), (Entity)this.b);
                if (id == 40) break;
                who.setTicksFrozen(Math.min(who.getTicksRequiredToFreeze(), who.getTicksFrozen() + 35));
                break;
            }
            case 71: 
            case 72: 
            case 73: 
            case 74: 
            case 75: 
            case 76: 
            case 77: 
            case 78: 
            case 85: {
                who.setSecondsOnFire(2);
                break;
            }
            case 79: {
                who.addEffect(new MobEffectInstance(MobEffects.WITHER, 60), (Entity)this.b);
                break;
            }
            case 91: {
                this.b.heal(Math.min(5.0f, value * 0.5f));
                break;
            }
            case 53: 
            case 54: 
            case 55: 
            case 60: 
            case 61: {
                this.drive(who, Fight.horizontal(who.position().subtract(this.b.position())).scale(0.65).add(0.0, 0.22, 0.0));
            }
        }
        return true;
    }

    private boolean damage(LivingEntity target, DamageSource source, float amount) {
        if (amount <= 0.0F) {
            return true;
        }
        if (target.hurt(source, amount)) {
            return true;
        }
        if (!target.isAlive() || target.isDeadOrDying()
                || target instanceof Player || target.isInvulnerable()) {
            return false;
        }
        float next = Math.max(0.0F, target.getHealth() - amount);
        target.setHealth(next);
        target.setLastHurtByMob(this.b);
        target.hurtTime = 10;
        if (next <= 0.0F) {
            target.die(source);
        }
        return true;
    }

    void pulse(int id, Vec3 p, double radius, double height, double push) {
        NativeEffects.burst(this, id, p, radius);
        for (LivingEntity e : this.people(new AABB(p, p).inflate(radius, height, radius))) {
            if (Fight.distanceXZ(e.position(), p) > radius + (double)e.getBbWidth() * 0.5 || (id == 42 || id == 56 || id == 59 || id == 45) && this.terrain.dry(e.position()) || (id == 53 || id == 61 || id == 57) && this.terrain.blocked(p.add(0.0, 1.0, 0.0), Fight.middle(e))) continue;
            if (id != 38 && id != 37) {
                this.hit(e, id, 1.0);
            }
            if (push == 0.0) continue;
            this.drive(e, Fight.horizontal(e.position().subtract(p)).scale(push).add(0.0, 0.38, 0.0));
        }
    }

    Vec3 clipped(Vec3 a, Vec3 z) {
        BlockHitResult block = this.level().clip(new ClipContext(a, z, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)this.b));
        return this.terrain.clip(a, block.getLocation());
    }

    void beam(int id, Vec3 a, Vec3 end, double radius, boolean attack) {
        Vec3 z;
        Vec3 vec3 = z = id == 49 || id == 18 || id == 92 ? end : this.clipped(a, end);
        if (!attack) {
            return;
        }
        NativeEffects.discharge(this, id, a, z);
        for (LivingEntity e : this.people(new AABB(a, z).inflate(radius + 1.0))) {
            AABB box;
            if ((id == 53 || id == 57 || id == 60) && this.terrain.blocked(a, Fight.middle(e)) || !(box = e.getBoundingBox().inflate(radius)).contains(a) && !box.clip(a, z).isPresent() || !this.hit(e, id, 1.0) || id != 53 || !Focus.amplified(53)) continue;
            e.addEffect(new MobEffectInstance((MobEffect)GoetyEffects.SAPPED.get(), 100), (Entity)this.b);
        }
    }

    void ray(int id, Vec3 a, Vec3 at, double length, double r, int delay) {
        Vec3 z = a.add(at.subtract(a).normalize().scale(length));
        this.later(delay, () -> {
            this.beam(id, a, z, r, true);
            if (id == 49) {
                this.terrain.breach(a, z);
            }
            if (id == 18) {
                this.sound(SoundEvents.WARDEN_SONIC_BOOM, a, 1.35f, 1.05f);
            }
        });
    }

    void strike(int id, Vec3 pos, double r, int delay) {
        Vec3 ground = this.floor(pos);
        this.later(delay, () -> NativeEffects.strike(this, id, ground, r));
    }

    void wave() {
        ++this.waves;
        Focus.original(this.b, 12);
    }

    double shockRadius() {
        return (Boolean)SpellConfig.SpellExplosionDouble.get() != false ? 8.0 : 4.0;
    }

    void bolt(int id, Vec3 from, Vec3 at, double radians, boolean guide) {
        Vec3 v = at.subtract(from).normalize().yRot((float)radians);
        if (id != 3) {
            this.sendBolt((SpellHurtingProjectile)new MagicBolt((Level)this.level(), from.x, from.y, from.z, v.x, v.y, v.z), v, guide);
            return;
        }
        SoulBolt soul = new SoulBolt(from.x, from.y, from.z, v.x, v.y, v.z, (Level)this.level());
        soul.setNecro(true);
        if (this.b.inTail() && this.b.life() == 7 && this.b.tailTick() >= 780) {
            soul.setNecro(false);
            this.sendBolt((SpellHurtingProjectile)soul, v, false);
            return;
        }
        if (this.b.inTail() && this.b.life() == 1) {
            if (radians < 0.0) {
                this.sendBolt((SpellHurtingProjectile)new PoisonBolt(from.x, from.y, from.z, v.x, v.y, v.z, (Level)this.level()), v, false);
            } else if (radians > 0.0) {
                this.sendBolt((SpellHurtingProjectile)new NecroBolt(from.x, from.y, from.z, v.x, v.y, v.z, (Level)this.level()), v, false);
            } else {
                this.sendBolt((SpellHurtingProjectile)soul, v, false);
            }
            return;
        }
        this.sendBolt((SpellHurtingProjectile)soul, v, guide);
        Vec3 left = v.yRot(0.1f);
        Vec3 right = v.yRot(-0.1f);
        this.sendBolt((SpellHurtingProjectile)new PoisonBolt(from.x, from.y, from.z, left.x, left.y, left.z, (Level)this.level()), left, guide);
        this.sendBolt((SpellHurtingProjectile)new NecroBolt(from.x, from.y, from.z, right.x, right.y, right.z, (Level)this.level()), right, guide);
        if (CuriosFinder.hasNetherSet((LivingEntity)this.b)) {
            this.sendBolt((SpellHurtingProjectile)new WitherBolt(from.x, from.y, from.z, v.x, v.y, v.z, (Level)this.level()), v, false);
        }
    }

    private void sendBolt(SpellHurtingProjectile p, Vec3 v, boolean guide) {
        p.setOwner((Entity)this.b);
        p.setExtraDamage(0.0f);
        p.setDeltaMovement(v.scale(0.68));
        this.level().addFreshEntity((Entity)p);
        this.shots.add((Entity)p);
        if (guide) {
            this.homing.add(p);
        }
    }

    Entity shot(int id, Vec3 from, Vec3 direction, double speed) {
        return NativeProjectiles.launch(this, id, from, direction, speed);
    }

    void aim(int id, Vec3 from, Vec3 at, double speed) {
        this.shot(id, from, at.subtract(from), speed);
    }

    void fire(int id, double speed) {
        this.aim(id, this.b.getEyePosition(), Fight.middle(this.target), speed);
    }

    void radial(int id, Vec3 pos, int n, double speed, double phase) {
        for (int i = 0; i < n; ++i) {
            this.shot(id, pos, Fight.polar(1.0, (double)i * (Math.PI * 2) / (double)n + phase), speed);
        }
    }

    void fan(int id, Vec3 origin, Vec3 goal, int n, double degrees, double speed) {
        for (int i = 0; i < n; ++i) {
            Vec3 v = goal.subtract(origin).yRot((float)Math.toRadians(((double)i - (double)(n - 1) / 2.0) * degrees));
            this.shot(id, origin, v, speed);
        }
    }

    void spinMirrors(Vec3 around, double offset, int tick) {
        if (this.b.life() != 1) {
            return;
        }
        for (int i = 0; i < 4; ++i) {
            Vec3 point = around.add(Fight.polar(offset * Math.sqrt(2.0), 0.7853981633974483 + (double)i * Math.PI / 2.0 + (double)tick * 0.022)).add(0.0, 0.85, 0.0);
            Doppelganger m = this.echoes[i];
            if (m == null || !m.isAlive()) {
                m = (Doppelganger)((EntityType)ModEntityType.DOPPELGANGER.get()).create((Level)this.level());
                if (m == null) continue;
                Army.markEffect((Entity)m, this.b);
                m.setTrueOwner((LivingEntity)this.b);
                m.setOwnerClientId(this.b.getId());
                m.setUndeadClone(true);
                m.setNoAi(true);
                m.setNoGravity(true);
                m.setInvulnerable(true);
                m.setSilent(true);
                m.noPhysics = true;
                m.setHasLifespan(false);
                m.setPersistenceRequired();
                m.setPos(point);
                this.level().addFreshEntity((Entity)m);
                this.echoes[i] = m;
            }
            m.setPos(point);
            m.setDeltaMovement(Vec3.ZERO);
            if (!this.school.channeling((LivingEntity)m)) {
                m.lookAt((Entity)this.target, 180.0f, 180.0f);
            }
            m.setYHeadRot(m.getYRot());
            m.setYBodyRot(m.getYRot());
        }
    }

    void mirrorFan() {
        for (Doppelganger m : this.echoes) {
            if (m == null) continue;
            for (int i = -2; i <= 2; ++i) {
                this.bolt(i % 2 == 0 ? 3 : 4, m.getEyePosition(), Fight.middle(this.target), (double)i * Math.PI / 6.0, false);
            }
        }
        this.sound(SoundEvents.BLAZE_SHOOT, this.target.position(), 0.65f, 1.6f);
    }

    void saveVec(CompoundTag tag, String key, Vec3 v) {
        ListTag list = new ListTag();
        list.add(DoubleTag.valueOf((double)v.x));
        list.add(DoubleTag.valueOf((double)v.y));
        list.add(DoubleTag.valueOf((double)v.z));
        tag.put(key, (Tag)list);
    }

    Vec3 readVec(CompoundTag tag, String key, Vec3 fallback) {
        ListTag list = tag.getList(key, 6);
        return list.size() == 3 ? new Vec3(list.getDouble(0), list.getDouble(1), list.getDouble(2)) : fallback;
    }

    CompoundTag save() {
        CompoundTag out = new CompoundTag();
        out.putInt("Clock", this.clock);
        out.putInt("Age", this.age);
        out.putInt("Waves", this.waves);
        out.putIntArray("Cooldown", this.cooldown);
        out.putBoolean("Fixed", this.fixed);
        this.army.save(out);
        this.saveVec(out, "Center", this.center);
        this.saveVec(out, "Start", this.start);
        this.saveVec(out, "Lock", this.lock);
        this.saveVec(out, "Anchor", this.anchor);
        this.saveVec(out, "Memory", this.memory);
        return out;
    }

    void load(CompoundTag in) {
        this.clock = in.getInt("Clock");
        this.age = in.getInt("Age");
        this.waves = in.getInt("Waves");
        int[] array = in.getIntArray("Cooldown");
        if (this.b.life() != 7) {
            System.arraycopy(array, 0, this.cooldown, 0, Math.min(array.length, this.cooldown.length));
        }
        this.army.load(in);
        this.rotation.resume();
        this.fixed = in.getBoolean("Fixed");
        this.center = this.readVec(in, "Center", this.b.position());
        this.start = this.readVec(in, "Start", this.b.position());
        this.lock = this.readVec(in, "Lock", this.center);
        this.anchor = this.readVec(in, "Anchor", this.center);
        this.memory = this.readVec(in, "Memory", this.start);
    }

    private record Action(int start, int length, IntConsumer execute) {
    }
}


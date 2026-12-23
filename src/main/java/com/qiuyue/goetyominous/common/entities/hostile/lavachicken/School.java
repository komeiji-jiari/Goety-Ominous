package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.api.magic.ISpell;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.projectiles.CorruptedBeam;
import com.Polarice3.Goety.common.entities.projectiles.ScatterMine;
import com.Polarice3.Goety.common.entities.util.UpdraftBlast;
import com.Polarice3.Goety.common.entities.util.VoidRift;
import com.Polarice3.Goety.common.magic.SpellStat;
import com.Polarice3.Goety.utils.MiscCapHelper;
import com.Polarice3.Goety.utils.WandUtil;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

final class School {
    final Fight f;
    final LavaChickenEntity b;
    private final Map<LivingEntity, CorruptedBeam> channels = new IdentityHashMap<LivingEntity, CorruptedBeam>();
    private final Set<Mob> reapers = new HashSet<Mob>();
    private int prism;

    School(Fight f) {
        this.f = f;
        this.b = f.b;
    }

    boolean cast(int id) {
        boolean flying;
        LivingEntity t = this.f.target;
        if (t == null || !t.isAlive()) {
            return false;
        }
        Vec3 p = t.position();
        Vec3 m = Fight.middle(t);
        Vec3 self = this.b.position();
        Vec3 eye = this.b.getEyePosition();
        Vec3 side = this.f.perpendicular();
        Vec3 ahead = this.f.toward();
        double d = this.b.distanceTo((Entity)t);
        boolean bl = flying = this.b.life() == 7 && !this.b.inTail();
        if (Army.type(id) != null && id != 76) {
            return this.f.army.cast(id);
        }
        switch (id) {
            case 29: 
            case 36: 
            case 37: 
            case 38: 
            case 40: 
            case 43: 
            case 44: 
            case 45: 
            case 54: 
            case 55: 
            case 59: 
            case 60: 
            case 66: 
            case 69: 
            case 72: 
            case 73: 
            case 77: 
            case 79: 
            case 85: 
            case 91: 
            case 97: 
            case 101: 
            case 121: {
                if (!this.b.inTail() && this.b.life() != 7 && (id == 38 && d > 7.0 || id == 45 && d > 6.0 || id == 60 && d > 8.0 || (id == 69 || id == 77) && d > 5.0 || id == 91 && d > 8.0 || id == 101 && d > 6.0)) {
                    return false;
                }
                Focus.original(this.b, id);
                return true;
            }
        }
        switch (id) {
            case 1: {
                return false;
            }
            case 2: {
                this.f.ignite(self);
                break;
            }
            case 3: 
            case 4: {
                this.f.bolt(id, eye, m, 0.0, this.b.life() == 1);
                break;
            }
            case 6: {
                if (t.isCurrentlyGlowing()) {
                    return false;
                }
                this.f.fire(6, 1.35);
                break;
            }
            case 9: {
                if (this.b.hasEffect((MobEffect)GoetyEffects.IRON_HIDE.get())) {
                    return false;
                }
                Focus.original(this.b, 9);
                break;
            }
            case 10: {
                if (MiscCapHelper.getShields((LivingEntity)this.b) > 0) {
                    return false;
                }
                Focus.original(this.b, 10);
                break;
            }
            case 11: {
                if (this.b.inTail()) {
                    LivingEntity ally = this.f.army.members.stream().filter(e -> e.isAlive() && e.getHealth() < e.getMaxHealth()).findFirst().orElse(null);
                    if (ally == null) {
                        return false;
                    }
                    ally.heal(10.0f);
                    this.f.level().sendParticles((ParticleOptions)ParticleTypes.HEART, ally.getX(), ally.getY() + 1.0, ally.getZ(), 2, 0.25, 0.2, 0.25, 0.02);
                    break;
                }
                if (this.b.getHealth() >= this.b.getMaxHealth()) {
                    return false;
                }
                Focus.original(this.b, 11);
                break;
            }
            case 12: {
                if (this.b.life() != 7 && !this.b.inTail() && d > this.f.shockRadius()) {
                    return false;
                }
                this.f.wave();
                break;
            }
            case 13: {
                if (t.hasEffect(MobEffects.WEAKNESS)) {
                    return false;
                }
                t.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100), (Entity)this.b);
                break;
            }
            case 14: {
                this.arrows(p, 15);
                break;
            }
            case 15: {
                this.force(t, d > 15.0 || this.f.lastVelocity.length() > 0.33, this.b.inTail() ? 5 : 12);
                break;
            }
            case 17: {
                return this.f.army.order(t);
            }
            case 18: {
                this.sonic(this.b.life() == 1 && !this.b.inTail(), this.b.inTail() ? 10 : 23);
                break;
            }
            case 19: {
                if (this.b.life() != 1) {
                    return false;
                }
                this.corrupt((LivingEntity)this.b, m, 18, 52, 0.018);
                break;
            }
            case 21: {
                this.f.fan(21, eye, m, 3, 13.0, 1.2);
                break;
            }
            case 22: {
                this.spokes(22, p, 5, 2.5, 7);
                break;
            }
            case 23: {
                if (flying) {
                    this.f.flight.accelerate(12);
                    break;
                }
                this.grapple(this.f.floor(p.add(side.scale(6.0))), 12);
                break;
            }
            case 32: {
                if (flying) {
                    this.f.flight.accelerate(12);
                    break;
                }
                this.f.flyingUntil = this.f.clock + 32;
                this.b.setNoGravity(true);
                this.f.over(0, 12, k -> this.f.move(self.add(0.0, (double)(k + 1) * 0.45, 0.0)));
                break;
            }
            case 33: {
                if (flying) {
                    this.f.flight.accelerate(20);
                    break;
                }
                this.f.flyingUntil = this.f.clock + 50;
                this.b.setNoGravity(true);
                this.f.over(0, 47, k -> this.f.move(self.lerp(p.add(side.scale(7.0)).add(0.0, 5.0, 0.0), (double)(k + 1) / 47.0)));
                break;
            }
            case 35: {
                this.whirlwind(75);
                break;
            }
            case 39: {
                this.f.fan(39, eye, m, 3, 17.0, 1.12);
                break;
            }
            case 41: {
                if (this.b.life() != 7 && !this.f.terrain.walls.isEmpty()) {
                    return false;
                }
                this.f.terrain.raise(p);
                break;
            }
            case 42: 
            case 56: {
                if (!this.b.inTail() && id == 42 && !t.onGround()) {
                    return false;
                }
                this.f.later(22, () -> {
                    if (!this.f.terrain.dry(t.position())) {
                        this.f.strike(id, p, 5.0, 1);
                    }
                });
                break;
            }
            case 47: {
                if (this.f.terrain.walls.isEmpty()) {
                    return false;
                }
                this.f.terrain.pulverize(p);
                break;
            }
            case 48: {
                if (this.f.terrain.walls.isEmpty()) {
                    return false;
                }
                this.f.terrain.rotate(14);
                break;
            }
            case 49: {
                if (this.f.terrain.walls.isEmpty() && !this.b.inTail()) {
                    return false;
                }
                this.f.ray(49, eye, m, 30.0, 0.44, 18);
                break;
            }
            case 50: {
                if (t.isCurrentlyGlowing()) break;
                t.addEffect(new MobEffectInstance(MobEffects.GLOWING, 55), (Entity)this.b);
                break;
            }
            case 51: {
                this.mines(p, 4, 3.2, 8);
                break;
            }
            case 52: {
                this.f.radial(52, p.add(0.0, 0.8, 0.0), 10, 0.55, 0.3);
                break;
            }
            case 53: {
                this.f.ray(53, eye, m, 25.0, 0.55, 11);
                break;
            }
            case 57: {
                this.prisma(t);
                break;
            }
            case 61: {
                this.tide(self, 15.0, 28);
                break;
            }
            case 62: 
            case 71: {
                this.breath(id, eye, m, id == 62 ? -1.0471975511965976 : 1.0471975511965976, id == 62 ? 0.036 : -0.036, 58);
                break;
            }
            case 63: {
                this.f.fan(63, eye, m, 3, 11.0, 1.1);
                break;
            }
            case 64: {
                this.f.strike(64, p, 2.5, 9);
                break;
            }
            case 65: 
            case 67: {
                this.hail(id, p, id == 65 ? 3 : 7, 10);
                break;
            }
            case 68: {
                if (this.b.hasEffect((MobEffect)GoetyEffects.CHILL_HIDE.get())) {
                    return false;
                }
                Focus.original(this.b, 68);
                break;
            }
            case 74: {
                if (flying) {
                    this.f.aim(74, eye, p, 0.95);
                    break;
                }
                this.f.flyingUntil = this.f.clock + 64;
                this.b.setNoGravity(true);
                this.f.over(0, 20, k -> this.f.move(self.add(0.0, (double)(k + 1) * 0.35, 0.0)));
                this.f.later(20, () -> this.f.aim(74, this.b.getEyePosition(), p, 0.95));
                break;
            }
            case 75: {
                this.hail(75, this.f.predict(15.0), 7, 18);
                break;
            }
            case 76: {
                Vec3 at = p.add(ahead.scale(3.0));
                this.f.aim(76, at.add(0.0, 9.0, 0.0), at, 0.66);
                break;
            }
            case 78: {
                this.spokes(78, this.f.old(), 5, 3.7, 18);
                break;
            }
            case 92: {
                LivingEntity reaper = this.f.army.find(86);
                if (reaper == null) {
                    return false;
                }
                this.killing(reaper, t);
                break;
            }
            case 94: {
                return this.f.army.charge(1);
            }
            case 95: {
                if (this.b.life() != 7 && !this.b.inTail() && d > 7.0) {
                    return false;
                }
                this.f.over(0, 20, k -> {
                    if (k % 5 == 0 && this.b.distanceTo((Entity)t) <= 7.0f) {
                        this.f.beam(95, this.b.getEyePosition(), Fight.middle(t), 0.24, true);
                    }
                });
                break;
            }
            case 96: {
                this.f.strike(96, p, 2.55, 18);
                break;
            }
            case 98: {
                this.f.radial(98, eye, 12, 0.71, 0.05);
                break;
            }
            case 100: {
                this.stormPulse(p, 32);
                break;
            }
            case 102: {
                if (flying) {
                    this.f.flight.accelerate(8);
                    this.f.over(0, 8, k -> this.f.pulse(102, this.b.position(), 1.4, 2.0, 0.0));
                    break;
                }
                this.dash(p.add(ahead.scale(3.0)), 10, 8);
                break;
            }
            case 103: {
                this.f.strike(103, this.f.predict(12.0), 1.95, 17);
                break;
            }
            case 104: {
                this.spokes(104, p, 4, 4.0, 17);
                break;
            }
            case 106: {
                this.fangRow(self, p, 8);
                break;
            }
            case 107: {
                this.spokes(107, p, 4, 1.7, 8);
                this.f.strike(107, p, 1.0, 10);
                break;
            }
            case 108: {
                for (int i = -1; i <= 1; ++i) {
                    this.f.strike(108, p.add(side.scale((double)(i * 2))), 1.4, 6);
                }
                break;
            }
            case 109: {
                for (int row = 0; row < 2; ++row) {
                    for (int i = -1; i <= 1; ++i) {
                        this.f.strike(109, p.add(side.scale((double)i * 1.9)).add(ahead.scale((double)(row * 2))), 1.0, 4 + row * 3);
                    }
                }
                break;
            }
            case 110: {
                this.f.fan(110, eye, m, 3, 15.0, 1.25);
                break;
            }
            case 111: 
            case 112: {
                return this.f.army.rally(id == 112);
            }
            case 113: {
                Vec3 old = this.f.memory;
                this.f.memory = self;
                if (old == Vec3.ZERO || old.distanceToSqr(self) > 2025.0) {
                    old = p.add(side.scale(-7.0));
                }
                this.f.blink(old);
                break;
            }
            case 114: {
                this.chest();
                break;
            }
            case 115: {
                this.f.memory = self;
                this.b.setInvisible(true);
                this.f.escapeUntil = this.f.clock + 32;
                this.f.later(31, () -> this.f.blink(self));
                break;
            }
            case 116: {
                this.f.memory = self;
                this.f.blink(p.add(side.scale(8.0)));
                break;
            }
            case 117: {
                if (this.b.life() != 7 && d > 4.5 && !this.b.inTail()) {
                    return false;
                }
                this.f.terrain.banish(t, p);
                break;
            }
            case 118: {
                this.f.terrain.tunnel(p.add(ahead.scale(5.0)));
                break;
            }
            case 119: {
                this.rift(p, 27, 8.0);
                break;
            }
            case 120: {
                this.f.over(0, 8, k -> {
                    ISpell spell = Focus.get(120);
                    spell.useSpell(this.f.level(), (LivingEntity)this.b, Focus.staff(120), 10 + k, WandUtil.getStats((LivingEntity)this.b, (ISpell)spell));
                });
                break;
            }
            default: {
                throw new IllegalArgumentException("No cast for focus " + id);
            }
        }
        return true;
    }

    void force(LivingEntity mob, boolean pull, int length) {
        Vec3 point = mob.position();
        this.f.over(0, length, k -> {
            Vec3 travel;
            if (!this.b.hostile(mob)) {
                return;
            }
            Vec3 vec3 = travel = pull ? this.b.position().subtract(mob.position()) : point.subtract(mob.position());
            if (pull && travel.lengthSqr() < 30.0) {
                return;
            }
            this.f.drive(mob, pull ? travel.normalize().scale(0.69).add(0.0, 0.06, 0.0) : travel.scale(0.24));
        });
    }

    void sonic(boolean lockOn, int delay) {
        LivingEntity victim = this.f.target;
        Vec3 origin = this.b.getEyePosition();
        Vec3 point = Fight.middle(victim);
        this.f.sound(SoundEvents.WARDEN_SONIC_CHARGE, origin, 1.6f, 1.12f);
        if (!lockOn) {
            this.f.ray(18, origin, point, 42.0, 0.56, delay);
            return;
        }
        boolean[] escaped = new boolean[]{false};
        this.f.over(0, delay, k -> {
            if (!this.b.hostile(victim) || Fight.distanceXZ(Fight.middle(victim), point) > 4.2) {
                escaped[0] = true;
            }
        });
        this.f.later(delay, () -> {
            this.f.sound(SoundEvents.WARDEN_SONIC_BOOM, origin, 1.4f, 1.0f);
            Vec3 end = escaped[0] ? point : Fight.middle(victim);
            NativeEffects.discharge(this.f, 18, origin, end);
            if (!escaped[0] && this.b.hostile(victim)) {
                this.f.hit(victim, 18, 1.0);
            }
        });
    }

    private void prisma(LivingEntity victim) {
        int token = ++this.prism;
        ISpell spell = Focus.get(57);
        ItemStack staff = Focus.staff(57);
        SpellStat stats = WandUtil.getStats((LivingEntity)this.b, (ISpell)spell);
        int ticks = Math.max(1, Math.min(23, spell.castDuration((LivingEntity)this.b, staff)));
        this.f.over(0, ticks, k -> {
            if (token != this.prism) {
                return;
            }
            Vec3 end = victim.position().add(0.0, (double)victim.getBbHeight() * 0.5, 0.0);
            if (victim != this.b.getTarget() || !victim.isAlive() || this.f.clipped(this.b.getEyePosition(), end).distanceToSqr(end) > 1.0E-4) {
                ++this.prism;
                MiscCapHelper.setClientTarget((LivingEntity)this.b, null);
                return;
            }
            spell.useSpell(this.f.level(), (LivingEntity)this.b, staff, k, stats);
            if (k == ticks - 1) {
                spell.SpellResult(this.f.level(), (LivingEntity)this.b, staff, stats);
                MiscCapHelper.setClientTarget((LivingEntity)this.b, null);
            }
        });
    }

    boolean channeling(LivingEntity caster) {
        return this.channels.containsKey(caster) && !this.channels.get(caster).isRemoved();
    }

    void endChannels() {
        ++this.prism;
        if (this.b.isAddedToWorld()) {
            MiscCapHelper.setClientTarget((LivingEntity)this.b, null);
        }
        for (CorruptedBeam beam : this.channels.values()) {
            beam.discard();
        }
        this.channels.clear();
        for (Mob reaper : this.reapers) {
            reaper.setNoAi(false);
            reaper.setNoGravity(false);
        }
        this.reapers.clear();
    }

    void trackCorruption(LivingEntity source, Vec3 ray) {
        if (this.b.life() != 1 || source == null || !source.isAlive()) {
            return;
        }
        float yaw = (float)Math.toDegrees(Math.atan2(-ray.x, ray.z));
        float pitch = (float)Math.toDegrees(-Math.atan2(ray.y, ray.horizontalDistance()));
        source.setYRot(yaw);
        source.setYHeadRot(yaw);
        source.setYBodyRot(yaw);
        source.setXRot(pitch);
        if (!this.channeling(source)) {
            CorruptedBeam beam = new CorruptedBeam((EntityType)ModEntityType.CORRUPTED_BEAM.get(), (Level)this.f.level(), source);
            beam.setItemBase(false);
            beam.updatePositionAndRotation();
            this.channels.put(source, NativeEffects.spawn(this.f, beam));
        }
    }

    void corrupt(LivingEntity source, Vec3 at, int delay, int duration, double angularSpeed) {
        if (source == null) {
            return;
        }
        Vec3 ray = at.subtract(source.getEyePosition()).normalize();
        this.f.over(delay, duration, k -> this.trackCorruption(source, ray.yRot((float)((double)k * angularSpeed))));
        this.f.later(delay + duration, () -> {
            CorruptedBeam beam = this.channels.remove(source);
            if (beam != null) {
                beam.discard();
            }
        });
    }

    void rift(Vec3 pos, int duration, double radius) {
        VoidRift rift = new VoidRift((Level)this.f.level(), pos.x, pos.y, pos.z);
        rift.setOwner((LivingEntity)this.b);
        rift.setSize((float)radius);
        rift.setDuration(duration);
        rift.setWarmUp(0);
        rift.setStaff(Focus.amplified(119));
        NativeEffects.spawn(this.f, rift);
    }

    void arrows(Vec3 at, int delay) {
        Vec3 lane = this.f.toward();
        for (int j = -3; j <= 3; ++j) {
            Vec3 point = this.f.floor(at.add(lane.scale((double)j * 1.25)));
            this.f.later(delay, () -> this.f.aim(14, point.add(0.0, 8.0, 0.0), point, 1.62));
        }
    }

    void grapple(Vec3 to, int ticks) {
        Vec3 from = this.b.position();
        this.f.flyingUntil = this.f.clock + ticks + 2;
        this.b.setNoGravity(true);
        this.f.over(0, ticks, k -> this.f.move(from.lerp(to, Math.pow(((double)k + 1.0) / (double)ticks, 1.75))));
    }

    void vines(Vec3 at, double r, int n) {
        this.f.army.vines(at, r, n);
    }

    void lift(Vec3 p, int length, boolean automatic) {
        Vec3 at = this.f.floor(p);
        UpdraftBlast gust = new UpdraftBlast((Level)this.f.level(), at.x, at.y, at.z);
        gust.setOwner((LivingEntity)this.b);
        gust.setAreaOfEffect(1.8f);
        gust.setDamage(0.0f);
        NativeEffects.spawn(this.f, gust);
        this.f.over(0, length, k -> {
            for (LivingEntity mob : this.f.people(new AABB(at, at).inflate(1.8, 1.0, 1.8))) {
                if (!mob.onGround() && !automatic || mob.getDeltaMovement().y > 0.2 || mob.getY() > at.y + 0.9) continue;
                Vec3 motion = mob.getDeltaMovement();
                this.f.drive(mob, new Vec3(motion.x, 0.85, motion.z));
                mob.fallDistance = 0.0f;
            }
        });
    }

    void whirlwind(int duration) {
        this.f.protectUntil = this.f.clock + duration;
        this.f.over(0, duration, k -> {
            if (k % 4 != 0) {
                return;
            }
            NativeEffects.burst(this.f, 35, this.b.position(), 2.0);
            for (Projectile shot : this.f.level().getEntitiesOfClass(Projectile.class, this.b.getBoundingBox().inflate(2.25))) {
                Vec3 v;
                if (shot.getOwner() == this.b || shot.getOwner() != null && this.b.own(shot.getOwner()) || !((v = shot.getDeltaMovement()).dot(this.b.position().subtract(shot.position())) > 0.0)) continue;
                shot.setDeltaMovement(v.yRot(1.28f).add(0.0, 0.12, 0.0));
                shot.hasImpulse = true;
            }
        });
    }

    void vortex(Vec3 at, int length, double r, double power) {
        if (this.b.life() == 6 || this.b.life() == 7 && this.b.tailTick() >= 520) {
            this.rift(at, length, r);
            return;
        }
        this.f.over(0, length, k -> {
            if (k % 5 == 0) {
                NativeEffects.burst(this.f, 36, at, r);
            }
            for (LivingEntity mob : this.f.people(new AABB(at, at).inflate(r, 3.0, r))) {
                Vec3 v = at.subtract(mob.position()).multiply(1.0, 0.0, 1.0);
                if (v.lengthSqr() > r * r || v.lengthSqr() < 1.0) continue;
                this.f.drive(mob, mob.getDeltaMovement().scale(0.82).add(v.normalize().scale(power)));
            }
        });
    }

    void mines(Vec3 at, int n, double radius, int arm) {
        for (int i = 0; i < n; ++i) {
            Vec3 p = this.f.floor(at.add(Fight.polar(radius, Math.PI * 2 * (double)i / (double)n)));
            this.f.later(arm, () -> {
                ScatterMine mine = new ScatterMine((Level)this.f.level(), (LivingEntity)this.b, p);
                mine.setIsSpell();
                NativeEffects.spawn(this.f, mine);
            });
        }
    }

    void acid(Vec3 at, int duration) {
        NativeEffects.burst(this.f, 59, at, 2.25);
        this.f.over(5, duration - 5, k -> {
            if (k % 12 == 0) {
                this.f.pulse(59, at, 2.25, 1.6, 0.0);
            }
        });
    }

    void tide(Vec3 at, double radius, int duration) {
        this.f.over(0, duration, k -> {
            double r = (double)(k + 1) * radius / (double)duration;
            if (k % 4 == 0) {
                NativeEffects.burst(this.f, 61, at, r);
            }
            for (LivingEntity e : this.f.people(new AABB(at, at).inflate(r + 1.0, 2.0, r + 1.0))) {
                if (!(Math.abs(Fight.distanceXZ(at, e.position()) - r) < 0.8) || this.f.terrain.blocked(at.add(0.0, 1.0, 0.0), Fight.middle(e))) continue;
                this.f.hit(e, 61, 1.0);
                this.f.drive(e, Fight.horizontal(e.position().subtract(at)).scale(0.66).add(0.0, 0.14, 0.0));
            }
        });
    }

    void breath(int id, Vec3 from, Vec3 at, double offset, double rate, int length) {
        Vec3 direction = Fight.horizontal(at.subtract(from));
        this.f.over(10, length, k -> {
            if (k % 2 == 0) {
                this.f.beam(id, from, from.add(direction.yRot((float)(offset + rate * (double)k)).scale(15.0)), 0.65, true);
            }
        });
    }

    void iceLanes(Vec3 p, Vec3 side) {
        for (int sign : new int[]{-1, 1}) {
            for (int j = 0; j < 3; ++j) {
                this.f.strike(64, p.add(side.scale((double)sign * (8.0 - 2.5 * (double)j))), 1.22, 10 + j * 4);
            }
        }
    }

    void hail(int id, Vec3 p, int count, int lead) {
        for (int i = 0; i < count; ++i) {
            Vec3 a = p.add(Fight.polar(i == 0 ? 0.0 : (double)(2 + i % 4), (double)i * 2.4));
            this.f.strike(id, a, id == 75 ? 2.2 : 1.4, lead + i * 3);
        }
    }

    void spokes(int id, Vec3 at, int n, double r, int delay) {
        for (int i = 0; i < n; ++i) {
            this.f.strike(id, at.add(Fight.polar(r, (double)i * (Math.PI * 2) / (double)n)), 1.2, delay);
        }
    }

    void stormPulse(Vec3 at, int ticks) {
        this.f.over(0, ticks, k -> {
            if (k % 15 == 0) {
                this.f.pulse(100, at, 2.65, 4.0, 0.0);
            }
        });
    }

    void dash(Vec3 to, int lead, int duration) {
        Vec3 from = this.b.position();
        this.f.over(lead, duration, k -> {
            Vec3 next = from.lerp(to, ((double)k + 1.0) / (double)duration);
            if (this.f.level().noCollision((Entity)this.b, this.b.getBoundingBox().move(next.subtract(this.b.position())))) {
                this.f.move(next);
            }
            this.f.pulse(102, this.b.position(), 1.4, 2.0, 0.0);
        });
    }

    void killing(LivingEntity reaper, LivingEntity who) {
        if (reaper instanceof Mob) {
            Mob mob = (Mob)reaper;
            this.reapers.add(mob);
            mob.setNoAi(true);
            mob.setNoGravity(true);
            mob.setDeltaMovement(Vec3.ZERO);
        }
        Vec3 origin = reaper.getEyePosition();
        Vec3[] aim = new Vec3[]{Fight.middle(who)};
        this.f.sound(SoundEvents.WARDEN_SONIC_CHARGE, origin, 1.25f, 0.67f);
        this.f.over(0, 60, k -> {
            if (!reaper.isAlive()) {
                return;
            }
            if (k < 40 && who.isAlive()) {
                aim[0] = Fight.middle(who);
            }
            Vec3 end = origin.add(aim[0].subtract(origin).normalize().scale(48.0));
            if (k == 40) {
                this.f.sound(SoundEvents.ANVIL_LAND, origin, 0.43f, 1.9f);
            }
            if (k == 59) {
                NativeEffects.discharge(this.f, 92, origin, end);
                for (LivingEntity e : this.f.people(new AABB(origin, end).inflate(1.0))) {
                    if (!e.getBoundingBox().inflate(0.47).clip(origin, end).isPresent()) continue;
                    this.f.hit(e, 92, 1.0);
                }
                if (reaper instanceof Mob) {
                    Mob mob = (Mob)reaper;
                    this.reapers.remove(mob);
                    mob.setNoAi(false);
                    mob.setNoGravity(false);
                    mob.setTarget(this.b.getTarget());
                }
            }
        });
    }

    void fangRow(Vec3 start, Vec3 goal, int lead) {
        Vec3 dir = Fight.horizontal(goal.subtract(start));
        for (int i = 0; i < 7; ++i) {
            this.f.strike(106, start.add(dir.scale((double)(i + 1) * 2.15)), 0.9, lead + i * 2);
        }
    }

    void doubleRow(Vec3 at, int lead) {
        Vec3 dir = this.f.toward();
        Vec3 right = this.f.perpendicular();
        for (int sign : new int[]{-1, 1}) {
            for (int j = -2; j <= 2; ++j) {
                Vec3 pos = at.add(right.scale((double)(2 * sign))).add(dir.scale((double)j * 2.1));
                this.f.strike(106, pos, 0.92, lead + (sign > 0 ? 6 : 0));
            }
        }
    }

    void spikes(Vec3 center, double r, double gap) {
        for (int i = 0; i < 6; ++i) {
            this.f.strike(109, center.add(Fight.polar(r, gap + Math.PI * 2 * (double)i / 6.0)), 0.9, 13);
        }
    }

    void chest() {
        Vec3 p = this.b.position().add(this.f.perpendicular().scale(0.9));
        NativeEffects.portal(this.f, p);
        Display.BlockDisplay chest = (Display.BlockDisplay)EntityType.BLOCK_DISPLAY.create((Level)this.f.level());
        if (chest != null) {
            CompoundTag data = new CompoundTag();
            data.put("block_state", (Tag)NbtUtils.writeBlockState((BlockState)Blocks.ENDER_CHEST.defaultBlockState()));
            chest.load(data);
            chest.setPos(p.add(-0.5, 0.0, -0.5));
            NativeEffects.spawn(this.f, chest);
            this.f.later(24, () -> ((Display.BlockDisplay)chest).discard());
        }
        this.f.sound(SoundEvents.ENDER_CHEST_OPEN, this.b.position(), 1.1f, 1.0f);
        this.f.later(21, () -> this.f.sound(SoundEvents.ENDER_CHEST_CLOSE, p, 0.7f, 1.0f));
    }
}


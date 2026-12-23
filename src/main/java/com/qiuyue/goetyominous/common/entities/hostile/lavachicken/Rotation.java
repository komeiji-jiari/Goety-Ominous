package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.utils.MiscCapHelper;
import java.util.Arrays;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

final class Rotation {
    private final Fight f;
    private final LavaChickenEntity b;
    private static final int[] RATE = new int[]{0, 32, 48, 72, 108, 162, 243};
    private int pick;
    private int closeTicks;
    private int lastPull;
    private int lastLaser;
    private int slot;
    private int group;
    private long next;
    private int pass;
    private final Footwork footwork;
    int casts;
    private boolean near;
    private boolean pendingShock;
    private final int[] lastGroup = new int[21];
    private static final int[][][] PATTERNS = new int[][][]{new int[0][], new int[0][], new int[][]{{24, 23, 21, 39}, {28, 26, 22, 37}, {30, 40, 29, 25, 35}, {31, 32, 33, 36, 20, 27, 21}}, new int[][]{{41, 46, 53, 54, 44}, {50, 43, 58, 57, 48}, {51, 59, 61, 49, 47}, {52, 55, 42, 56, 45, 60}}, new int[][]{{68, 63, 72, 64, 73}, {65, 76, 70, 82, 66}, {62, 71, 69, 78, 77}, {74, 67, 75, 80, 81, 79}}, new int[][]{{83, 84, 94, 97, 95}, {87, 88, 99, 85, 100, 103}, {89, 90, 102, 91, 101}, {86, 93, 98, 96, 104}}, new int[][]{{114, 122, 110, 106, 116}, {105, 123, 111, 118, 108}, {124, 109, 112, 110, 113, 117}, {115, 119, 121, 120, 107}}};
    static final int[][] ORDER = new int[][]{new int[0], {6, 3, 4, 106, 39, 14}, {114, 63, 23, 72, 116, 110}, {41, 53, 54, 48, 43, 44}, {24, 83, 84, 94, 17, 97}, {9, 2, 21, 38, 12, 95}, {15, 108, 66, 85, 64, 73}, {30, 28, 22, 29, 51, 61}, {25, 26, 46, 70, 82, 76}, {31, 37, 32, 33, 65}, {10, 50, 58, 57, 60, 49}, {35, 36, 100, 56, 103, 104}, {68, 62, 71, 69, 78, 77}, {52, 55, 45, 42, 47, 59}, {87, 88, 99, 93, 20, 27}, {89, 90, 13, 102, 91, 101}, {80, 81, 74, 119, 67, 75}, {122, 123, 124, 105, 111, 112}, {86, 40, 98, 79, 96, 92}, {109, 120, 117, 118, 115, 113}, {11, 121, 107, 18}};

    static int interval(int life, int ticks) {
        if (life == 7 || ticks <= 0) {
            return 0;
        }
        return Math.max(1, (int)Math.round((double)ticks * 32.0 / (double)RATE[life]));
    }

    private long now() {
        return (long)this.f.age * (long)RATE[this.b.life()];
    }

    private int after(int unscaled) {
        long remaining = this.next + (long)unscaled * 32L - this.now();
        int rate = RATE[this.b.life()];
        return (int)Math.max(0L, (remaining + (long)rate - 1L) / (long)rate);
    }

    private void schedule(int offset, Runnable task) {
        this.f.later(this.after(offset), task);
    }

    private void advance(int ticks) {
        this.next += (long)ticks * 32L;
    }

    void stop() {
        this.footwork.stop();
    }

    Rotation(Fight f) {
        this.f = f;
        this.b = f.b;
        this.footwork = new Footwork(this.b);
    }

    void reset() {
        this.pass = 0;
        this.casts = 0;
        this.group = 0;
        this.slot = 0;
        this.lastLaser = 0;
        this.lastPull = 0;
        this.closeTicks = 0;
        this.pick = 0;
        this.next = 0;
        this.pendingShock = false;
        this.near = false;
        Arrays.fill(this.lastGroup, 0);
    }

    void resume() {
        this.reset();
        if (this.b.life() < 7) {
            this.next = this.now();
        }
    }

    void unlocked() {
        if (this.b.life() == 7) {
            return;
        }
        this.next = Math.min(this.next, this.now() + 384L);
        this.pick = this.b.tier() + 1;
    }

    boolean use(int id) {
        if (!this.f.ready(id) || !this.f.school.cast(id)) {
            return false;
        }
        this.f.consume(id);
        ++this.casts;
        return true;
    }

    void tick() {
        LivingEntity t = this.f.target;
        double d = this.b.distanceTo((Entity)t);
        int n = this.closeTicks = d < 4.5 ? this.closeTicks + 1 : 0;
        if (this.b.life() == 7) {
            this.last(d);
            return;
        }
        this.footwork.tick(t);
        if (this.b.life() == 1) {
            this.first(d);
            return;
        }
        if (this.b.life() == 2 && d < 5.0) {
            this.use(38);
        }
        if (this.b.life() == 3 && this.b.tier() > 0 && this.f.lastVelocity.lengthSqr() < 4.0E-4 && this.f.age % Rotation.interval(this.b.life(), 16) == 0) {
            this.use(43);
        }
        if (this.b.life() == 3 && this.b.tier() == 3 && d <= 5.5) {
            this.use(d <= 3.0 ? 45 : 60);
        }
        if (this.b.life() == 4) {
            if (!this.b.hasEffect((MobEffect)GoetyEffects.CHILL_HIDE.get())) {
                this.use(68);
            }
            if (this.b.tier() >= 2) {
                if (this.closeTicks == 1) {
                    this.use(69);
                }
                if (this.closeTicks >= 19) {
                    this.use(77);
                }
            }
        }
        if (this.b.life() == 5 && this.f.age % Rotation.interval(this.b.life(), 20) == 0 && d <= 6.0) {
            this.use(95);
        }
        if (this.b.life() == 6 && this.b.tier() >= 2 && this.closeTicks >= 33 && this.f.age % Rotation.interval(this.b.life(), 20) == 0) {
            this.use(117);
        }
        if (this.now() < this.next) {
            return;
        }
        int which = Math.floorMod(this.pick++, this.b.tier() + 1);
        int[] ids = PATTERNS[this.b.life()][which];
        if (this.b.life() == 6 && which == 0) {
            if (this.f.age == 0) {
                this.use(114);
            }
            this.use(122);
            this.use(110);
            if (this.use(106)) {
                this.schedule(20, () -> {
                    if (this.use(116)) {
                        this.f.school.fangRow(this.b.position(), this.f.target.position(), 9);
                    }
                });
            }
            this.advance(55);
            return;
        }
        if (this.b.life() == 4 && which == 2) {
            this.use(62);
            this.use(71);
            this.schedule(21, () -> this.use(78));
            this.schedule(36, () -> this.use(66));
            this.advance(71);
            return;
        }
        if (this.b.life() == 6 && which == 2) {
            this.f.memory = this.b.position();
            this.use(116);
        }
        int gap = this.b.life() == 5 ? 11 : 10;
        for (int k = 0; k < ids.length; ++k) {
            int id = ids[k];
            if (id == 117 && this.closeTicks < 33 || id == 114 && this.f.age > 0) continue;
            this.schedule(k * gap, () -> this.use(id));
        }
        this.advance(ids.length * gap + 9);
    }

    private void first(double distance) {
        boolean inside;
        if (!this.b.hasEffect((MobEffect)GoetyEffects.IRON_HIDE.get())) {
            this.use(9);
        }
        this.use(2);
        if (!this.f.target.isCurrentlyGlowing()) {
            this.use(6);
        }
        if (this.b.tier() < 1) {
            if (this.use(3)) {
                this.f.sound(SoundEvents.BLAZE_SHOOT, this.b.position(), 0.47f, 1.65f);
            }
            return;
        }
        if (this.f.ready(3) && this.f.ready(4)) {
            Vec3 at = Fight.middle(this.f.target);
            for (int sign : new int[]{-1, 1}) {
                this.f.bolt(3, this.b.getEyePosition(), at, (double)sign * Math.toRadians(11.0), true);
            }
            this.f.bolt(4, this.b.getEyePosition(), at, 0.0, true);
            this.f.consume(3);
            this.f.consume(4);
            this.f.sound(SoundEvents.BLAZE_SHOOT, this.b.position(), 0.6f, 1.48f);
        }
        if (this.f.clock % 10 == 0) {
            this.use(17);
        }
        if (this.f.clock >= this.lastPull && (distance > 16.0 || this.f.lastVelocity.length() > 0.33 || this.f.age % 153 == 0) && this.use(15)) {
            this.lastPull = this.f.clock + 112;
        }
        if (this.b.tier() < 2) {
            return;
        }
        if (MiscCapHelper.getShields((LivingEntity)this.b) <= 0) {
            this.use(10);
        }
        this.use(11);
        boolean bl = inside = distance <= this.f.shockRadius();
        if (inside && !this.near) {
            this.pendingShock = true;
        }
        if (!inside) {
            this.pendingShock = false;
        }
        if (this.pendingShock && this.use(12)) {
            this.pendingShock = false;
        }
        this.near = inside;
        if (this.b.tier() < 3) {
            return;
        }
        this.use(18);
        if (this.f.clock >= this.lastLaser && this.use(19)) {
            this.lastLaser = this.f.clock + 70;
        }
    }

    private void last(double distance) {
        for (int attempt = 0; attempt < Repertoire.FOCUS_COUNT; ++attempt) {
            if (this.slot == 0) {
                this.group = this.pass++ == 0 ? 1 : this.choose(distance);
                this.lastGroup[this.group] = this.pass;
            }
            int id = ORDER[this.group][this.slot];
            this.slot = (this.slot + 1) % ORDER[this.group].length;
            if (id == 106) {
                this.f.school.doubleRow(this.f.target.position(), 11);
                this.f.consume(106);
                ++this.casts;
                return;
            }
            if (!this.use(id)) continue;
            return;
        }
    }

    private int choose(double d) {
        int best = 1;
        double score = Double.NEGATIVE_INFINITY;
        for (int i = 1; i < ORDER.length; ++i) {
            double value = (double)((this.pass - this.lastGroup[i]) * 4) + this.b.getRandom().nextDouble() * 3.0;
            if (d < 6.0 && (i == 5 || i == 15 || i == 12)) {
                value += 6.0;
            }
            if (d > 13.0 && (i == 1 || i == 2)) {
                value += 4.0;
            }
            if (!(value > score)) continue;
            score = value;
            best = i;
        }
        return best;
    }
}


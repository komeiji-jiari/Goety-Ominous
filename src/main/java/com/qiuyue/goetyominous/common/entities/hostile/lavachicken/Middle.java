package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

final class Middle {
    private final Fight f;
    private final LavaChickenEntity b;
    private final School s;
    private final Army a;
    private static final int[] OCTANTS = new int[]{1, 5, 3, 7, 2, 6, 4, 8};

    Middle(Fight f) {
        this.f = f;
        this.b = f.b;
        this.s = f.school;
        this.a = f.army;
    }

    void tick(int t) {
        switch (this.b.life()) {
            case 2: {
                this.wild(t);
                break;
            }
            case 3: {
                this.sea(t);
                break;
            }
            case 4: {
                this.frost(t);
                break;
            }
            case 5: {
                this.storm(t);
                break;
            }
            case 6: {
                this.voidMagic(t);
            }
        }
    }

    private void wild(int t) {
        Vec3 c = this.f.center;
        if (t == 0) {
            this.a.ring(30, c, 4, 14.0, 0.0, 0.7853981633974483);
            this.a.ring(24, c, 8, 17.0, 0.0, 0.0);
            this.a.ring(25, c, 4, 18.0, 0.0, 0.33);
            this.a.ring(26, c, 4, 15.0, 0.0, 0.65);
        }
        if (t < 60) {
            double radius = 20.0 - (double)t * 0.22;
            if (t % 15 == 0) {
                this.s.vines(c, radius, 8);
                if (t % 30 == 0) {
                    this.f.strike(29, this.f.target.position(), 1.8, 13);
                } else {
                    this.s.spokes(22, c, 8, radius - 2.0, 14);
                }
            }
        }
        if (t == 60) {
            this.f.start = this.b.position();
            this.s.whirlwind(80);
            this.s.vortex(c, 70, 12.0, 0.12);
            this.a.ring(20, c, 2, 9.0, 3.0, 0.0);
            this.a.ring(27, c, 2, 11.0, 3.0, 1.57);
        }
        if (t >= 60 && t < 140) {
            int u = t - 60;
            this.f.move(this.f.start.lerp(c.add(0.0, 15.0, 0.0), Math.min(1.0, (double)(u + 1) / 21.0)));
            int index = 0;
            for (LivingEntity mob : this.a.members) {
                int id = this.a.focus(mob);
                double phase = (double)index++ * 2.4;
                if (id == 20 || id == 27) {
                    Vec3 p = c.add(Fight.polar(id == 20 ? 7.0 : 10.0, phase + (double)u * (id == 20 ? 0.09 : -0.09))).add(0.0, 2.0 + Math.sin((double)u * 0.12), 0.0);
                    mob.setPos(p);
                    continue;
                }
                int release = id == 26 ? 19 : (id == 24 ? 35 : (id == 25 ? 51 : -1));
                if (u < release) {
                    mob.setPos(c.add(Fight.polar(8.0, phase + (double)u * 0.16)).add(0.0, Math.min(8.0, 1.0 + (double)u * 0.38), 0.0));
                    mob.fallDistance = 0.0f;
                    continue;
                }
                if (u != release) continue;
                Vec3 aim = this.f.predict(11.0).add(Fight.polar(2.2, phase));
                mob.setDeltaMovement(aim.subtract(mob.position()).scale(0.09).add(0.0, 0.21, 0.0));
                mob.hasImpulse = true;
                this.f.later(13, () -> this.f.pulse(id, aim, 1.4, 1.8, 0.0));
            }
            if (u >= 15 && u % 4 == 0) {
                Vec3 q = c.add(Fight.polar(6.0, (double)u * 0.38));
                this.f.aim(21, this.b.getEyePosition(), q, 1.18);
            }
        }
        if (t == 140) {
            this.f.clearShots();
            this.f.stopActions();
        }
        if (t >= 140 && t < 240) {
            int k = t - 140;
            int round = k / 25;
            int local = k % 25;
            if (local == 0) {
                this.f.lock = this.f.target.position();
                if (round % 2 == 0) {
                    this.s.lift(this.f.lock, 12, round == 2);
                }
            }
            if (local == 10 || round == 2 && local == 16) {
                double h = round % 2 == 0 ? 0.62 : 2.65;
                Vec3 base = this.f.lock.add(0.0, h, 0.0);
                for (int j = 0; j < 14; ++j) {
                    Vec3 d = Fight.polar(1.0, (double)j * (Math.PI * 2) / 14.0);
                    Entity blade = this.f.shot(39, base.add(d.scale(6.0)), d.scale(-1.0), 1.1);
                    this.f.later(12, () -> ((Entity)blade).discard());
                }
                if (round == 3) {
                    this.f.pulse(38, this.f.lock, 5.0, 1.5, 0.75);
                }
            }
            if (local == 23 && round < 3) {
                this.f.pulse(40, this.f.lock, 2.0, 1.0, 0.0);
            }
        }
        if (t == 240) {
            this.f.lock = this.f.old();
            this.s.grapple(this.f.lock, 19);
        }
        if (t == 259) {
            this.f.pulse(38, this.f.lock, 6.0, 3.0, 1.1);
            for (int i = 1; i <= 4; ++i) {
                this.s.spokes(22, this.f.lock, 8, 2 * i, 4 + i * 3);
            }
            this.f.strike(25, this.f.lock, 2.7, 17);
            this.a.spawn(25, this.f.lock.add(0.0, 6.0, 0.0));
        }
        if (t == 280) {
            this.s.vortex(this.f.lock, 18, 7.0, 0.16);
        }
        if (t >= 280) {
            this.f.move(this.f.lock.add(Fight.polar(1.8, (double)(t - 280) * 0.31)).add(0.0, Math.sin((double)(t - 280) * Math.PI / 20.0) * 5.0, 0.0));
        }
    }

    private void sea(int t) {
        Vec3 c = this.f.center;
        if (t == 0) {
            this.f.move(c.add(0.0, 1.0, 0.0));
            this.f.terrain.raise(c);
            this.a.ring(58, c, 4, 9.0, 0.0, 0.7853981633974483);
            this.a.ring(46, c, 4, 7.0, 0.0, 0.0);
        }
        if (t < 60 && t % 18 == 2) {
            this.s.cast(54);
            if (t == 20) {
                this.s.cast(57);
            }
        }
        if (t == 60) {
            this.s.mines(c, 6, 11.0, 24);
            for (int i = 0; i < 5; ++i) {
                this.s.acid(c.add(Fight.polar(9.0, (double)i * (Math.PI * 2) / 5.0 + 0.06)), 69);
            }
        }
        if (t == 70 || t == 93) {
            this.s.cast(53);
        }
        if (t == 82) {
            this.s.tide(c, 16.0, 40);
        }
        if (t == 100 || t == 119) {
            this.s.cast(44);
        }
        if (t == 126) {
            this.f.ray(60, this.b.getEyePosition(), Fight.middle(this.f.target), 9.0, 0.72, 8);
        }
        if (t == 140) {
            this.s.cast(50);
            this.f.terrain.rotate(12);
        }
        if (t == 158) {
            this.f.lock = this.f.target.position();
            this.f.ray(49, this.b.getEyePosition(), Fight.middle(this.f.target), 29.0, 0.55, 24);
        }
        if (t == 183) {
            this.f.strike(43, this.f.lock, 2.0, 13);
        }
        if (t == 198) {
            this.f.terrain.pulverize(this.f.lock);
            this.f.terrain.sand(c.add(Fight.polar(4.5, 3.9269908169872414)));
            this.f.terrain.sand(this.f.target.position().add(Fight.polar(3.6, 0.6)));
        }
        if (t == 220) {
            this.f.move(c.add(0.0, 4.0, 0.0));
            this.f.radial(52, c.add(0.0, 1.0, 0.0), 10, 0.62, 0.2);
        }
        if (t == 236) {
            this.f.radial(55, c.add(0.0, 0.9, 0.0), 14, 0.65, 0.4);
        }
        if (t >= 242 && t <= 254) {
            this.f.move(c.add(0.0, (double)(4 * (254 - t)) / 12.0, 0.0));
        }
        if (t == 255) {
            this.f.pulse(45, c, 5.0, 2.0, 0.64);
        }
        if (t == 280) {
            this.f.terrain.shockFloor(42, c, 16.0);
            this.f.terrain.shockFloor(56, c, 16.0);
            this.f.sound(SoundEvents.LIGHTNING_BOLT_IMPACT, c, 1.3f, 0.8f);
        }
    }

    private void frost(int t) {
        int i;
        Vec3 c = this.f.center;
        if (t == 0) {
            this.f.move(c);
            this.s.cast(68);
            this.a.ring(70, c, 2, 8.0, 0.0, 0.0);
            this.a.ring(81, c, 4, 12.0, 2.0, 0.7853981633974483);
            this.a.ring(80, c, 2, 13.0, 4.0, 0.7);
            this.a.ring(82, c, 4, 14.0, 0.0, 0.0);
            for (i = 0; i < 4; ++i) {
                Vec3 at = c.add(Fight.polar(10.0, (double)i * Math.PI / 2.0 + 0.42));
                this.f.aim(76, at.add(0.0, 12.0, 0.0), at, 0.55);
            }
        }
        if (t == 80 || t == 106 || t == 132) {
            Vec3 muzzle = c.add(0.0, 0.95, 0.0);
            for (int i2 = 0; i2 < 24; ++i2) {
                int id = t == 80 ? 63 : (t == 106 ? 72 : (i2 % 2 == 0 ? 63 : 72));
                this.f.shot(id, muzzle, Fight.polar(1.0, Math.PI * 2 * (double)i2 / 24.0 + (t == 106 ? 0.1308996938995747 : 0.0)), 0.72);
            }
            this.f.sound(SoundEvents.BLAZE_SHOOT, c, 0.9f, t == 106 ? 0.8f : 1.5f);
        }
        if (t == 89) {
            this.s.iceLanes(c, new Vec3(1.0, 0.0, 0.0));
        }
        if (t == 97 || t == 121) {
            this.f.fire(79, 0.78);
        }
        if (t == 112) {
            this.s.hail(65, this.f.old(), 3, 12);
        }
        if (t == 127) {
            this.f.strike(66, this.f.old(), 2.1, 16);
        }
        if (t == 140) {
            this.s.cast(73);
        }
        if (t == 160) {
            this.f.clearShots();
            this.f.move(c);
        }
        if (t >= 160 && t < 260) {
            int k = t - 160;
            double turn = (double)Math.min(40, k) * 0.012 + (double)Math.max(0, k - 40) * 0.023;
            if (k % 2 == 0) {
                for (int i3 = 0; i3 < 4; ++i3) {
                    Vec3 edge = c.add(Fight.polar(17.0, (double)i3 * Math.PI / 2.0 + turn)).add(0.0, 0.85, 0.0);
                    this.f.beam(i3 % 2 == 0 ? 62 : 71, c.add(0.0, 0.85, 0.0), edge, 0.52, k >= 10);
                }
            }
            if (k == 30) {
                this.f.pulse(69, c, 4.4, 2.4, 0.0);
            }
            if (k == 45) {
                this.s.spokes(78, c, 6, 11.0, 21);
            }
            if (k == 91) {
                this.f.pulse(77, c, 5.5, 3.5, 0.58);
            }
        }
        if (t == 260) {
            this.f.start = this.b.position();
            this.f.lock = this.f.floor(c);
            this.f.radial(74, c.add(0.0, 0.72, 0.0), 8, 0.52, 0.0);
        }
        if (t >= 260 && t < 340) {
            int round = (t - 260) / 20;
            int k = (t - 260) % 20;
            this.f.move(c.add(Math.sin((double)(t - 260) * 0.09) * 4.0, Math.min(11.0, (double)(t - 259) * 0.58), 0.0));
            if (k == 0) {
                int[] snow = new int[]{-1, 1, 0, -1};
                int[] fire = new int[]{1, 0, -1, 1};
                this.lane(67, c, snow[round]);
                this.lane(75, c, fire[round]);
            }
        }
        if (t == 340) {
            this.f.start = this.b.position();
            for (i = 0; i < 16; ++i) {
                Vec3 from = this.f.lock.add(Fight.polar(9.0, (double)i * (Math.PI * 2) / 16.0)).add(0.0, 8.0, 0.0);
                this.f.aim(i % 2 == 0 ? 63 : 72, from, this.f.lock, 0.86);
            }
        }
        if (t >= 340) {
            this.f.move(this.f.start.lerp(this.f.lock, Math.min(1.0, (double)(t - 339) / 14.0)));
        }
        if (t == 354) {
            this.f.pulse(74, this.f.lock, 3.0, 3.0, 0.5);
        }
    }

    private void lane(int id, Vec3 center, int x) {
        for (int j = -3; j <= 3; ++j) {
            this.f.strike(id, center.add((double)(x * 6), 0.0, (double)(j * 3)), 2.95, 15);
        }
    }

    private void storm(int t) {
        Vec3 c = this.f.center;
        if (t == 0) {
            for (int j = 0; j < 4; ++j) {
                int i;
                Vec3 d = Fight.polar(1.0, (double)j * Math.PI / 2.0);
                Vec3 side = d.yRot(1.5707964f);
                Vec3 base = c.add(d.scale(17.0));
                for (i = -1; i <= 1; ++i) {
                    this.a.form(83, this.f.floor(base.add(side.scale((double)i * 1.7))), j * 3 + i + 1);
                }
                for (i = -1; i <= 1; ++i) {
                    this.a.form(84, this.f.floor(base.add(d.scale(2.0)).add(side.scale((double)i * 1.7))), j * 3 + i + 1);
                }
                this.a.spawn(89, this.f.floor(base.subtract(d.scale(2.0)).add(side)));
                this.a.form(90, this.f.floor(base.subtract(d.scale(2.0)).subtract(side)), j);
            }
        }
        if (t == 8 || t == 26 || t == 44 || t == 62) {
            this.a.charge(7);
        }
        if (t == 32 || t == 72) {
            this.f.ray(95, this.b.getEyePosition(), Fight.middle(this.f.target), 20.0, 0.35, 9);
        }
        if (t == 100) {
            this.a.ring(87, c, 4, 10.0, 1.0, 0.0);
        }
        if (t == 115) {
            this.a.ring(88, c, 4, 12.0, 6.0, 0.64);
        }
        if (t == 126) {
            this.a.ring(99, c, 4, 8.0, 3.0, 0.33);
        }
        if (t == 135) {
            for (int i = 0; i < 4; ++i) {
                this.s.stormPulse(c.add(Fight.polar(6.0, (double)i * Math.PI / 2.0)), 60);
            }
        }
        if (t == 146) {
            this.s.cast(85);
        }
        if (t == 155) {
            this.a.ring(93, c, 3, 7.0, 2.0, 0.0);
        }
        if (t == 172 || t == 186) {
            this.s.cast(97);
        }
        if (t == 200) {
            this.f.clearShots();
        }
        if (t >= 200 && t < 300) {
            int round = (t - 200) / 25;
            int k = (t - 200) % 25;
            if (k == 0) {
                this.f.start = this.b.position();
                this.f.lock = this.f.target.position().add(this.f.toward().scale(3.0));
                this.s.dash(this.f.lock, 9, 7);
            }
            if (round == 0 && k == 16) {
                this.f.pulse(101, this.b.position(), 5.0, 2.0, 0.88);
            }
            if (round == 1 && k == 9) {
                for (int i = 1; i <= 6; ++i) {
                    this.f.strike(103, this.f.start.lerp(this.f.lock, (double)i / 6.0), 1.4, 16);
                }
            }
            if (round == 2 && k == 13) {
                this.s.cast(91);
            }
            if (round == 2 && k == 16) {
                this.f.strike(96, this.f.target.position(), 2.7, 8);
            }
            if (round == 3 && k == 16) {
                this.s.cast(98);
            }
        }
        if (t == 300) {
            this.f.clearShots();
            this.a.spawn(86, this.f.floor(this.f.target.position().add(new Vec3(6.0, 0.0, 2.0))));
        }
        if (t == 301 || t == 313 || t == 324) {
            this.s.spokes(104, c, 4, t == 301 ? 13.0 : (t == 313 ? 9.0 : 5.0), 11);
        }
        if (t == 340) {
            this.f.stopActions();
            this.f.clearShots();
            this.s.cast(92);
        }
    }

    private Vec3 octant(int n) {
        return this.f.center.add(Fight.polar(12.0, -1.5707963267948966 + (double)(OCTANTS[n] - 1) * Math.PI / 4.0));
    }

    private void voidMagic(int t) {
        int i;
        Vec3 c = this.f.center;
        if (t == 0) {
            this.s.chest();
            this.f.memory = this.b.position();
            this.a.ring(122, c, 4, 8.0, 0.0, 0.0);
            this.a.ring(123, c, 4, 11.0, 0.0, 0.7853981633974483);
            this.a.ring(124, c, 4, 10.0, 0.0, 0.48);
            this.a.ring(105, c, 8, 13.0, 3.0, 0.16);
        }
        if (t == 43) {
            this.a.rally(false);
        }
        if (t == 69) {
            this.a.rally(true);
        }
        if (t >= 100 && t < 196 && (t - 100) % 12 == 0) {
            i = (t - 100) / 12;
            this.f.blink(this.octant(i));
            this.s.fangRow(this.b.position(), this.f.target.position(), 6);
            this.f.fan(110, this.b.getEyePosition(), Fight.middle(this.f.target), 3, 14.0, 1.22);
        }
        if (t == 197) {
            this.f.blink(this.f.memory);
        }
        if (t == 200) {
            this.b.setInvisible(true);
            this.f.escapeUntil = this.f.clock + 91;
            this.s.vortex(c, 73, 10.0, 0.19);
        }
        if (t == 211 || t == 247) {
            this.s.cast(120);
        }
        if (t == 221 || t == 257) {
            for (i = 0; i < 4; ++i) {
                Vec3 vec3 = c.add(Fight.polar(12.0, (double)i * Math.PI / 2.0)).add(0.0, 1.0, 0.0);
                this.f.aim(121, vec3, c.add(0.0, 1.0, 0.0), 0.74);
            }
        }
        if (t == 235 && this.b.hostile(this.f.target) && (double)this.b.distanceTo((Entity)this.f.target) <= 4.5) {
            this.f.terrain.banish(this.f.target, c);
        }
        if (t == 243 && !this.b.hasLineOfSight((Entity)this.f.target)) {
            this.f.terrain.tunnel(c.add(6.0, 0.0, 0.0));
        }
        if (t == 292) {
            this.b.setInvisible(false);
            this.f.clearShots();
            this.f.stopActions();
            this.f.blink(this.f.memory);
        }
        if (t == 300) {
            this.s.spikes(c, 11.0, 0.0);
        }
        if (t == 315 || t == 334) {
            for (i = -5; i <= 5; ++i) {
                if (Math.abs(i) <= 1 || Math.abs(i) == 3 || Math.abs(i) == 5) continue;
                for (int side : new int[]{-1, 1}) {
                    Vec3 edge = t == 315 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 0.0, 1.0);
                    Vec3 along = edge.yRot(1.5707964f);
                    for (int step = 0; step < 2; ++step) {
                        Vec3 pos = c.add(edge.scale((double)side * (7.0 - (double)step * 4.8))).add(along.scale((double)i * 1.45));
                        this.f.strike(106, pos, 1.25, 9 + step * 3);
                    }
                }
            }
        }
        if (t == 354) {
            this.f.lock = this.f.old();
            for (i = -5; i <= 5; ++i) {
                if (Math.abs(i) <= 1) continue;
                Vec3 vec3 = c.add((double)i * 1.6, 0.0, 0.0);
                this.f.strike(108, vec3, 1.46, 20);
                this.f.strike(106, vec3, 1.46, 20);
            }
        }
        if (t == 376) {
            this.s.spokes(107, this.f.lock, 5, 2.6, 12);
        }
        if (t == 380) {
            this.f.strike(107, this.f.lock, 1.7, 10);
        }
    }
}


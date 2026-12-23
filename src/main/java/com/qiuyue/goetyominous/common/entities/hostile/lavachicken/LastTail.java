package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.utils.MiscCapHelper;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

final class LastTail {
    private final Fight f;
    private final LavaChickenEntity b;
    private final School s;
    private final Army a;
    final List<Integer> performed = new ArrayList<Integer>(Repertoire.FOCUS_COUNT);
    final List<Integer> capped = new ArrayList<Integer>();

    LastTail(Fight f) {
        this.f = f;
        this.b = f.b;
        this.s = f.school;
        this.a = f.army;
    }

    private void perform(int id, Runnable action) {
        action.run();
        this.performed.add(id);
    }

    private void play(int ... ids) {
        for (int id : ids) {
            if (this.s.cast(id)) {
                this.performed.add(id);
                continue;
            }
            if (id != 11 && (id != 92 || this.a.find(86) != null) && id != 17 && id != 111 && id != 112) continue;
            this.capped.add(id);
        }
    }

    private void troop(int id, Vec3 at) {
        LivingEntity mob = this.a.squad(id, this.f.floor(at).add(0.0, id == 105 || id == 88 || id == 99 ? 2.0 : 0.0, 0.0));
        if (mob == null && this.a.supportReady() && !this.a.full()) {
            mob = this.a.squad(id, this.f.floor(at).add(0.0, 3.0, 0.0));
        }
        if (mob == null && (mob = this.a.find(id)) == null) {
            this.capped.add(id);
            return;
        }
        if (mob != null) {
            this.performed.add(id);
            Vec3 path = Fight.horizontal(this.f.target.position().subtract(mob.position()));
            mob.setDeltaMovement(path.scale(0.54).add(0.0, 0.15, 0.0));
            mob.hasImpulse = true;
        }
    }

    private void cut(boolean removeWalls) {
        this.f.stopActions();
        this.f.clearShots();
        this.f.clearEchoes();
        if (removeWalls) {
            this.f.terrain.clear();
        }
        this.b.setInvisible(false);
    }

    void tick(int t) {
        if (t == 0) {
            this.performed.clear();
            this.capped.clear();
        }
        if (t < 100) {
            this.entrance(t);
        } else if (t < 200) {
            this.army(t - 100);
        } else if (t < 300) {
            this.stone(t - 200);
        } else if (t < 400) {
            this.wind(t - 300);
        } else if (t < 520) {
            this.thunder(t - 400);
        } else if (t < 640) {
            this.dual(t - 520);
        } else {
            this.farewell(t - 640);
        }
    }

    private void entrance(int t) {
        switch (t) {
            case 0: {
                this.play(114, 9, 2);
                this.f.lock = this.f.target.position();
                break;
            }
            case 5: {
                this.play(21);
                break;
            }
            case 10: {
                this.play(63);
                break;
            }
            case 15: {
                this.play(72);
                break;
            }
            case 19: {
                this.play(23);
                break;
            }
            case 33: {
                this.play(116);
                break;
            }
            case 35: {
                this.play(110);
                break;
            }
            case 41: {
                this.play(38);
                break;
            }
            case 47: {
                this.play(12);
                break;
            }
            case 51: {
                this.play(95);
                break;
            }
            case 58: {
                this.play(15);
                break;
            }
            case 65: {
                this.play(108);
                break;
            }
            case 69: {
                this.perform(66, () -> this.f.strike(66, this.f.lock.add(this.f.perpendicular().scale(3.0)), 1.9, 13));
                break;
            }
            case 73: {
                this.play(85);
                break;
            }
            case 74: {
                this.perform(64, () -> {
                    Vec3 side = this.f.perpendicular();
                    for (int i = 0; i < 3; ++i) {
                        this.f.strike(64, this.f.lock.add(side.scale(2.0 + (double)i * 1.7)), 1.35, 9 + i * 4);
                    }
                });
                break;
            }
            case 78: {
                this.perform(73, () -> {
                    Vec3 p = this.f.lock.add(this.f.perpendicular().scale(5.0));
                    this.f.aim(73, p.add(0.0, 8.0, 0.0), p, 0.68);
                });
            }
        }
    }

    private void army(int t) {
        Vec3 p = this.f.target.position();
        switch (t) {
            case 0: {
                this.cut(true);
                this.f.center = p;
                this.troop(24, p.add(6.0, 0.0, 1.6));
                this.troop(83, p.add(5.0, 0.0, -1.6));
                this.troop(84, p.add(8.0, 0.0, -2.5));
                break;
            }
            case 4: {
                this.play(17);
                break;
            }
            case 6: {
                this.perform(94, () -> this.a.charge(3));
                break;
            }
            case 12: {
                this.play(97);
                break;
            }
            case 33: {
                this.f.clearShots();
                this.troop(25, p.add(-4.0, 0.0, 6.0));
                this.troop(26, p.add(-2.0, 0.0, 6.0));
                this.troop(46, p.add(0.0, 0.0, 6.0));
                this.troop(70, p.add(2.0, 0.0, 6.0));
                this.troop(82, p.add(4.0, 0.0, 6.0));
                this.play(76);
                break;
            }
            case 66: {
                this.f.clearShots();
                this.troop(122, p.add(-6.0, 0.0, -2.0));
                this.troop(123, p.add(-7.0, 0.0, 0.0));
                this.troop(124, p.add(-6.0, 0.0, 3.5));
                this.troop(105, p.add(-6.0, 0.0, -4.0));
                break;
            }
            case 75: {
                this.play(111);
                break;
            }
            case 84: {
                this.play(112);
            }
        }
    }

    private void stone(int t) {
        switch (t) {
            case 0: {
                this.cut(true);
                this.f.center = this.f.target.position();
                this.f.move(this.f.center.add(0.0, 1.0, 0.0));
                this.play(10, 50, 41);
                break;
            }
            case 5: {
                this.play(53);
                break;
            }
            case 10: {
                this.play(54);
                break;
            }
            case 17: {
                this.perform(48, () -> this.f.terrain.rotate(8));
                break;
            }
            case 22: {
                this.troop(58, this.f.center.add(6.0, 0.0, 5.0));
                break;
            }
            case 26: {
                this.play(57);
                break;
            }
            case 32: {
                this.perform(60, () -> this.f.ray(60, this.b.getEyePosition(), Fight.middle(this.f.target), 11.0, 0.58, 8));
                break;
            }
            case 38: {
                this.play(49);
                break;
            }
            case 49: {
                this.play(43);
                break;
            }
            case 54: {
                this.play(44);
                break;
            }
            case 60: {
                this.perform(47, () -> {
                    this.f.terrain.pulverize(this.f.target.position());
                    this.f.terrain.sand(this.f.center.add(-3.0, 0.0, -3.0));
                    this.f.terrain.sand(this.f.target.position().add(3.0, 0.0, 0.0));
                });
                break;
            }
            case 62: {
                this.play(52);
                break;
            }
            case 67: {
                this.play(55);
                break;
            }
            case 73: {
                this.play(45);
                break;
            }
            case 78: {
                this.perform(59, () -> this.s.acid(this.f.target.position(), 20));
                break;
            }
            case 83: {
                this.perform(42, () -> this.f.later(12, () -> this.f.terrain.shockFloor(42, this.f.center, 13.0)));
            }
        }
    }

    private void wind(int t) {
        Vec3 p = this.f.target.position();
        switch (t) {
            case 0: {
                this.cut(false);
                this.f.center = p;
                MiscCapHelper.setShields((LivingEntity)this.b, (int)0);
                this.troop(30, p.add(7.0, 0.0, 3.0));
                if (!this.a.supportReady() || this.a.full()) {
                    this.capped.add(28);
                    break;
                }
                this.perform(28, () -> this.s.vines(p, 6.0, 5));
                break;
            }
            case 1: {
                this.perform(29, () -> this.f.strike(29, p, 1.75, 4));
                break;
            }
            case 5: {
                this.perform(22, () -> this.s.spokes(22, p, 5, 6.5, 9));
                break;
            }
            case 12: {
                this.perform(51, () -> this.s.mines(p.add(4.0, 0.0, 0.0), 3, 2.8, 11));
                break;
            }
            case 24: {
                this.perform(61, () -> this.s.tide(this.f.center.add(-4.0, 0.0, 0.0), 15.0, 20));
                break;
            }
            case 25: {
                this.perform(31, () -> this.s.lift(p, 15, false));
                break;
            }
            case 29: {
                this.perform(37, () -> this.s.lift(p.add(2.0, 0.0, 0.0), 14, true));
                break;
            }
            case 32: {
                this.perform(35, () -> this.s.whirlwind(34));
                break;
            }
            case 34: {
                this.play(32);
                break;
            }
            case 45: {
                this.perform(33, () -> {
                    Vec3 from = this.b.position();
                    this.f.over(0, 34, k -> this.f.move(from.lerp(p.add(8.0, 6.0, 0.0), (double)(k + 1) / 34.0)));
                });
                break;
            }
            case 48: {
                this.play(65);
                break;
            }
            case 54: {
                this.perform(36, () -> this.s.vortex(p.add(0.0, 0.0, 3.0), 18, 5.0, 0.12));
                break;
            }
            case 58: {
                this.perform(100, () -> this.s.stormPulse(p.add(-4.0, 0.0, 1.0), 33));
                break;
            }
            case 64: {
                this.perform(56, () -> this.f.strike(56, p, 2.0, 12));
                break;
            }
            case 69: {
                this.play(103);
                break;
            }
            case 78: {
                this.perform(104, () -> this.s.spokes(104, p, 4, 4.6, 13));
                break;
            }
            case 90: {
                this.f.move(this.f.floor(this.f.center.add(6.0, 0.0, 1.0)));
            }
        }
    }

    private void thunder(int t) {
        Vec3 p = this.f.target.position();
        switch (t) {
            case 0: {
                this.cut(false);
                this.f.center = p;
                int i = 0;
                for (int id : new int[]{87, 88, 99, 93, 20, 27}) {
                    this.troop(id, p.add(Fight.polar(7.0, (double)i++ * 0.58)));
                }
                this.troop(89, p.add(-5.0, 0.0, 3.5));
                this.troop(90, p.add(-5.0, 0.0, -3.5));
                break;
            }
            case 3: {
                this.play(13);
                break;
            }
            case 5: {
                this.play(102);
                break;
            }
            case 21: {
                this.perform(91, () -> {
                    NativeEffects.discharge(this.f, 91, Fight.middle(this.f.target), this.b.getEyePosition());
                    if (this.b.distanceTo((Entity)this.f.target) < 8.0f) {
                        this.f.hit(this.f.target, 91, 1.0);
                    }
                });
                break;
            }
            case 24: {
                this.play(101);
                break;
            }
            case 26: {
                this.play(40);
                break;
            }
            case 31: {
                this.play(98);
                break;
            }
            case 34: {
                this.play(79);
                break;
            }
            case 36: {
                this.play(96);
                break;
            }
            case 56: {
                this.cut(false);
                this.troop(86, p.add(6.0, 0.0, 0.0));
                break;
            }
            case 60: {
                this.play(92);
            }
        }
    }

    private void dual(int t) {
        Vec3 p = this.f.target.position();
        switch (t) {
            case 0: {
                this.cut(false);
                this.f.memory = this.b.position();
                this.f.center = p;
                this.play(68, 109, 120);
                break;
            }
            case 6: {
                this.play(117);
                break;
            }
            case 10: {
                this.perform(118, () -> this.f.terrain.tunnel(this.f.center.add(-5.0, 0.0, 2.0)));
                break;
            }
            case 19: {
                this.perform(115, () -> {
                    this.b.setInvisible(true);
                    this.f.escapeUntil = this.f.clock + 12;
                });
                break;
            }
            case 31: {
                this.b.setInvisible(false);
                this.f.terrain.clear();
                this.play(78);
                break;
            }
            case 32: {
                this.perform(62, () -> this.s.breath(62, this.b.getEyePosition(), Fight.middle(this.f.target), -0.78, 0.05, 31));
                break;
            }
            case 33: {
                this.perform(71, () -> this.s.breath(71, this.b.getEyePosition(), Fight.middle(this.f.target), 0.78, -0.05, 31));
                break;
            }
            case 40: {
                this.play(69);
                break;
            }
            case 48: {
                this.troop(80, p.add(7.0, 0.0, 2.0));
                this.troop(81, p.add(-7.0, 0.0, -2.0));
                break;
            }
            case 59: {
                this.play(77);
                break;
            }
            case 69: {
                this.play(74);
                break;
            }
            case 73: {
                this.perform(119, () -> this.s.vortex(p, 14, 7.0, 0.24));
                break;
            }
            case 87: {
                this.perform(67, () -> this.s.hail(67, p, 4, 9));
                break;
            }
            case 92: {
                this.perform(75, () -> this.s.hail(75, this.f.predict(9.0), 3, 12));
                break;
            }
            case 114: {
                this.perform(113, () -> this.f.blink(this.f.memory));
            }
        }
    }

    private void farewell(int t) {
        if (t == 0) {
            this.cut(true);
        }
        switch (t) {
            case 4: {
                this.play(11);
                break;
            }
            case 7: {
                this.perform(6, () -> this.f.glow(this.f.target));
                break;
            }
            case 12: {
                this.play(121);
                break;
            }
            case 51: {
                this.perform(4, () -> this.f.bolt(4, this.b.getEyePosition(), this.f.old().add(0.0, 0.75, 0.0), 0.0, false));
                break;
            }
            case 56: {
                this.perform(39, () -> this.f.aim(39, this.b.getEyePosition(), this.f.old().add(0.0, 0.75, 0.0), 1.09));
                break;
            }
            case 80: {
                this.f.lock = this.f.target.position();
                this.perform(106, () -> this.s.doubleRow(this.f.lock, 10));
                break;
            }
            case 84: {
                this.perform(14, () -> this.s.arrows(this.f.lock, 15));
                break;
            }
            case 99: {
                this.perform(107, () -> {
                    Vec3 old = this.f.old();
                    this.s.spokes(107, old, 7, 1.8, 12);
                    this.f.strike(107, old, 1.2, 12);
                });
                break;
            }
            case 120: {
                this.cut(true);
                Vec3 p = this.f.target.position();
                Vec3 from = this.f.floor(p.add(Fight.horizontal(this.b.position().subtract(p)).scale(8.0)));
                if (this.f.safe((Entity)this.b, from)) {
                    this.f.move(from);
                }
                this.perform(18, () -> this.s.sonic(false, 12));
                break;
            }
            case 140: {
                this.cut(true);
                Vec3 at = Fight.middle(this.f.target);
                this.perform(3, () -> this.f.bolt(3, this.b.getEyePosition(), at, 0.0, false));
                this.f.sound(SoundEvents.BLAZE_SHOOT, this.b.position(), 0.63f, 1.45f);
            }
        }
    }
}


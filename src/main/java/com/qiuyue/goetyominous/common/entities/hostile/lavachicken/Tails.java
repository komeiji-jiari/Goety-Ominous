package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.common.entities.ally.Doppelganger;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

final class Tails {
    final Fight f;
    final LavaChickenEntity b;
    final Middle middle;
    final LastTail last;

    Tails(Fight f) {
        this.f = f;
        this.b = f.b;
        this.middle = new Middle(f);
        this.last = new LastTail(f);
    }

    void tick(int t) {
        if (t == Repertoire.GUARD_TICK[this.b.life()]) {
            this.f.army.guardWave(this.b.life());
        }
        switch (this.b.life()) {
            case 1: {
                this.first(t);
                break;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                this.middle.tick(t);
                break;
            }
            case 7: {
                this.last.tick(t);
                break;
            }
            default: {
                throw new IllegalStateException("Unregistered life " + this.b.life());
            }
        }
    }

    private void first(int t) {
        if (t == 0) {
            this.f.move(this.f.target.position().add(0.0, 5.0, 0.0));
            this.f.ignite(this.f.target.position());
            this.f.sound(SoundEvents.ILLUSIONER_MIRROR_MOVE, this.b.position(), 1.1f, 0.88f);
        }
        if (t < 60) {
            this.f.move(this.f.target.position().add(0.0, 5.0, 0.0));
        }
        if (t >= 60 && t < 220) {
            int k = (t - 60) % 40;
            if (k == 0) {
                this.f.start = this.b.position();
                this.f.lock = this.f.old();
            }
            if (k < 12) {
                this.f.move(this.f.start.lerp(this.f.lock, Math.pow((double)(k + 1) / 12.0, 2.0)));
            }
            if (k == 11) {
                this.f.wave();
                if (this.f.waves == 7) {
                    this.f.anchor = this.b.position();
                    this.f.fixed = true;
                }
            }
            if (k >= 16 && k < 28) {
                double progress = (double)(k - 15) / 12.0;
                this.f.move(this.f.lock.lerp(this.f.target.position().add(0.0, 5.0, 0.0), progress));
            }
            if (k == 27) {
                this.f.wave();
            }
        }
        Vec3 center = this.f.fixed ? this.f.anchor : this.f.target.position();
        double offset = t <= 40 ? 10.0 : Math.min(20.0, 10.0 + 0.5 * (double)(t - 40));
        this.f.spinMirrors(center, offset, t);
        if (t % 32 == 8 && t < 300) {
            this.f.mirrorFan();
        }
        if (t >= 220) {
            for (int i = 0; i < 4; ++i) {
                Doppelganger mirror = this.f.echoes[i];
                if (mirror == null || t < 236) continue;
                Vec3 ray = this.f.anchor.add(0.0, 0.9, 0.0).subtract(mirror.getEyePosition()).yRot((float)((double)(t - 265) * 0.0045));
                this.f.school.trackCorruption((LivingEntity)mirror, ray);
            }
            if (t == 231 || t == 273) {
                this.f.school.sonic(false, 18);
            }
            if (t >= 300) {
                this.f.move(this.b.position().lerp(this.f.floor(this.f.anchor), 0.28));
            }
        }
    }
}


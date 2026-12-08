package com.qiuyue.goetyominous.client.render.impact;

import com.Polarice3.Goety.client.particles.CircleExplodeParticleOption;
import com.Polarice3.Goety.client.particles.LichShockwaveParticleOption;
import com.Polarice3.Goety.client.particles.SoulSummonVFX;
import com.Polarice3.Goety.client.particles.SphereExplodeParticleOption;
import com.Polarice3.Goety.utils.ColorUtil;
import com.qiuyue.goetyominous.common.network.SSoulBoltImpactPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;

public final class SoulImpactClient {

    private static final Set<Long> SEEN = new HashSet<>();

    public static void handle(SSoulBoltImpactPacket msg) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        if (!SEEN.add(msg.getImpactId())) {
            return;
        }
        if (SEEN.size() > 1024) {
            SEEN.clear();
        }
        Vec3 pos = msg.getPosition();
        RandomSource random = level.random;
        if (msg.getExplosionRadius() > 0) {
            ColorUtil color = new ColorUtil(2804175);
            level.addParticle(new CircleExplodeParticleOption(color.red, color.green, color.blue,
                            msg.getExplosionRadius(), 1), true,
                    pos.x, pos.y + 0.5D, pos.z, 0.0D, 0.0D, 0.0D);
            level.addParticle(new SphereExplodeParticleOption(color.red, color.green, color.blue,
                            msg.getExplosionRadius(), 1), true,
                    pos.x, pos.y + 0.5D, pos.z, 0.0D, 0.0D, 0.0D);
            int souls = 2 + random.nextInt(2);
            for (int i = 0; i < souls; i++) {
                SoulSummonVFX.bombSoul(level, pos, random, false);
            }
            return;
        }
        SoulSummonVFX.bombSoul(level, pos, random, false);
        for (int i = 0; i < 5; i++) {
            SoulSummonVFX.cubeFloatingSpark(level, pos, random, false);
        }
        for (int i = 0; i < 8; i++) {
            SoulSummonVFX.soulStreak(level, pos, random, false);
        }
        for (int i = 0; i < 5; i++) {
            SoulSummonVFX.soulLava(level, pos, random, false);
        }
        level.addParticle(new LichShockwaveParticleOption(new ColorUtil(0xDAFDFF), 3.0F, 2.0F, 2, 16), true,
                pos.x, pos.y + 0.1D, pos.z, 0.0D, 0.0D, 0.0D);
    }

    private SoulImpactClient() {
    }
}

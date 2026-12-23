package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.common.entities.projectiles.BlossomThorn;
import com.Polarice3.Goety.common.entities.projectiles.EarthFist;
import com.Polarice3.Goety.common.entities.projectiles.EntangleVines;
import com.Polarice3.Goety.common.entities.projectiles.Fangs;
import com.Polarice3.Goety.common.entities.projectiles.IceChunk;
import com.Polarice3.Goety.common.entities.projectiles.Spike;
import com.Polarice3.Goety.common.entities.projectiles.ViciousTooth;
import com.Polarice3.Goety.common.entities.util.FirePillar;
import com.Polarice3.Goety.common.network.ModNetwork;
import com.Polarice3.Goety.common.network.server.SLightningPacket;
import com.Polarice3.Goety.common.network.server.SThunderBoltPacket;
import com.Polarice3.Goety.utils.CuriosFinder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

final class NativeEffects {
    private NativeEffects() {
    }

    static <T extends Entity> T spawn(Fight f, T e) {
        Army.markEffect(e, f.b);
        if (f.level().addFreshEntity(e)) {
            f.remnants.add(e);
        }
        return e;
    }

    static void gust(Fight f, Vec3 p) {
        ParticleType particle = (ParticleType)ForgeRegistries.PARTICLE_TYPES.getValue(ResourceLocation.fromNamespaceAndPath((String)"goetyominous", (String)"small_gust"));
        if (particle instanceof SimpleParticleType) {
            SimpleParticleType gust = (SimpleParticleType)particle;
            f.level().sendParticles((ParticleOptions)gust, p.x, p.y, p.z, 1, 0.0, 0.0, 0.0, 0.0);
        }
    }

    static void portal(Fight f, Vec3 p) {
        f.level().sendParticles((ParticleOptions)ParticleTypes.PORTAL, p.x, p.y, p.z, f.b.life() == 7 ? 3 : 8, 0.27, 0.38, 0.27, 0.33);
    }

    static void burst(Fight f, int id, Vec3 p, double radius) {
        ParticleOptions effect = switch (id) {
            case 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31 -> ParticleTypes.HAPPY_VILLAGER;
            case 32, 33, 35, 36, 37, 38, 39, 40 -> (SimpleParticleType)ModParticleTypes.WIND_BLAST.get();
            case 41, 42, 43, 44, 45, 47, 49, 51 -> new BlockParticleOption(ParticleTypes.BLOCK, Blocks.STONE.defaultBlockState());
            case 53, 54, 55, 56, 57, 58, 59, 60, 61 -> ParticleTypes.SPLASH;
            case 62, 63, 64, 65, 66, 67, 68, 69 -> (SimpleParticleType)ModParticleTypes.FROST.get();
            case 71, 72, 73, 74, 75, 76, 77, 78 -> (SimpleParticleType)ModParticleTypes.SMALL_FIRE.get();
            case 85 -> (SimpleParticleType)ModParticleTypes.WRAITH_FIRE.get();
            case 91 -> (SimpleParticleType)ModParticleTypes.LEECH.get();
            case 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104 -> (SimpleParticleType)ModParticleTypes.ELECTRIC.get();
            case 113, 115, 116, 117, 118, 119, 120, 121 -> ParticleTypes.REVERSE_PORTAL;
            default -> ParticleTypes.ENCHANT;
        };
        double spread = Math.max(0.1, radius * 0.37);
        f.level().sendParticles((ParticleOptions)effect, p.x, p.y + 0.18, p.z, Math.min(f.b.life() == 7 ? 4 : 10, 2 + (int)(radius * 2.0)), spread, 0.15, spread, 0.055);
    }

    static void discharge(Fight f, int id, Vec3 a, Vec3 z) {
        if (id == 95 || id == 96 || id == 92 || id == 94) {
            for (ServerPlayer player : f.b.bossInfo.getPlayers()) {
                if (id == 95 || id == 94) {
                    ModNetwork.sendToClient((ServerPlayer)player, new SLightningPacket(a, z, 3));
                    continue;
                }
                ModNetwork.sendToClient((ServerPlayer)player, new SThunderBoltPacket(a, z, 5));
            }
            return;
        }
        if (id == 49) {
            NativeEffects.burst(f, id, z, 1.0);
            return;
        }
        Vec3 delta = z.subtract(a);
        double length = delta.length();
        if (length < 0.01) {
            return;
        }
        Vec3 direction = delta.normalize();
        SimpleParticleType particle = switch (id) {
            case 18 -> ParticleTypes.SONIC_BOOM;
            case 62 -> (SimpleParticleType)ModParticleTypes.FROST.get();
            case 71 -> (SimpleParticleType)ModParticleTypes.FLAMETHROWER.get();
            case 53 -> ParticleTypes.BUBBLE_POP;
            case 91 -> (SimpleParticleType)ModParticleTypes.LEECH.get();
            default -> (SimpleParticleType)ModParticleTypes.BUBBLE_STREAM.get();
        };
        int samples = (int)Math.ceil(length / (id == 18 ? 1.0 : (f.b.life() == 7 ? 3.0 : 1.8)));
        for (int step = 1; step <= samples; ++step) {
            Vec3 p = a.add(direction.scale(length * (double)step / (double)samples));
            f.level().sendParticles((ParticleOptions)particle, p.x, p.y, p.z, 1, 0.0, 0.0, 0.0, 0.0);
        }
    }

    static void strike(Fight f, int id, Vec3 ground, double radius) {
        ServerLevel world = f.level();
        LavaChickenEntity boss = f.b;
        double x = ground.x;
        double y = ground.y;
        double z = ground.z;
        float yaw = (float)Math.atan2(z - boss.getZ(), x - boss.getX());
        switch (id) {
            case 22: {
                NativeEffects.spawn(f, new BlossomThorn((Level)world, x, y, z, 0, (LivingEntity)boss));
                break;
            }
            case 29: {
                EntangleVines vines = new EntangleVines((Level)world, (LivingEntity)boss, BlockPos.containing((Position)ground));
                vines.setDamaging(CuriosFinder.hasWildRobe((LivingEntity)boss));
                NativeEffects.spawn(f, vines);
                break;
            }
            case 43: {
                EarthFist fist = new EarthFist((Level)world, ground, (LivingEntity)boss);
                fist.setWarmupDelayTicks(0);
                fist.setYRot(yaw * 180.0f / (float)Math.PI);
                NativeEffects.spawn(f, fist);
                break;
            }
            case 56: 
            case 64: 
            case 103: 
            case 104: {
                if (id == 103 || id == 104) {
                    f.sound(SoundEvents.LIGHTNING_BOLT_IMPACT, ground, 0.36f, 1.5f);
                }
                f.pulse(id, ground, radius, 2.5, 0.0);
                break;
            }
            case 65: 
            case 67: {
                f.aim(63, ground.add(0.0, 8.0, 0.0), ground, 1.42);
                break;
            }
            case 66: {
                IceChunk chunk = new IceChunk((Level)world, (LivingEntity)boss, null);
                chunk.setPos(ground.add(0.0, 4.0, 0.0));
                chunk.setStaff(Focus.amplified(id));
                NativeEffects.spawn(f, chunk);
                break;
            }
            case 75: {
                f.aim(75, ground.add(0.0, 12.0, 0.0), ground, 0.91);
                break;
            }
            case 78: {
                FirePillar flames = new FirePillar((Level)world, x, y, z);
                flames.setOwner((LivingEntity)boss);
                flames.setDuration(45);
                flames.setWarmUp(0);
                NativeEffects.spawn(f, flames);
                break;
            }
            case 96: {
                NativeEffects.discharge(f, id, ground.add(0.0, 3.0, 0.0), ground);
                f.sound(SoundEvents.LIGHTNING_BOLT_IMPACT, ground, 0.75f, 1.2f);
                f.pulse(id, ground, radius, 3.4, 0.0);
                break;
            }
            case 106: 
            case 107: {
                NativeEffects.spawn(f, new Fangs((Level)world, x, y, z, yaw, 0, (LivingEntity)boss));
                break;
            }
            case 108: {
                ViciousTooth tooth = new ViciousTooth((Level)world, (LivingEntity)boss);
                tooth.setPos(ground.add(0.0, 4.0, 0.0));
                NativeEffects.spawn(f, tooth);
                break;
            }
            case 109: {
                if (f.remnants.stream().filter(e -> e instanceof Spike && !e.isRemoved()).limit(6L).count() >= 6L) {
                    return;
                }
                Spike spike = NativeEffects.spawn(f, new Spike((Level)world, x, y, z, yaw, 0, (LivingEntity)boss));
                f.later(36, () -> ((Spike)spike).discard());
                break;
            }
            default: {
                f.pulse(id, ground, radius, 3.4, 0.0);
            }
        }
    }
}


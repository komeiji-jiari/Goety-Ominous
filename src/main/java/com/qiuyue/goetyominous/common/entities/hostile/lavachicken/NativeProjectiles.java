package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.common.entities.projectiles.BouncyBubble;
import com.Polarice3.Goety.common.entities.projectiles.ElectroOrb;
import com.Polarice3.Goety.common.entities.projectiles.GlowLight;
import com.Polarice3.Goety.common.entities.projectiles.HellBlast;
import com.Polarice3.Goety.common.entities.projectiles.HellBolt;
import com.Polarice3.Goety.common.entities.projectiles.IceSpear;
import com.Polarice3.Goety.common.entities.projectiles.IceSpike;
import com.Polarice3.Goety.common.entities.projectiles.Lavaball;
import com.Polarice3.Goety.common.entities.projectiles.MagmaBomb;
import com.Polarice3.Goety.common.entities.projectiles.ModFireball;
import com.Polarice3.Goety.common.entities.projectiles.ModWitherSkull;
import com.Polarice3.Goety.common.entities.projectiles.PoisonQuill;
import com.Polarice3.Goety.common.entities.projectiles.Pyroclast;
import com.Polarice3.Goety.common.entities.projectiles.RainArrow;
import com.Polarice3.Goety.common.entities.projectiles.RazorWind;
import com.Polarice3.Goety.common.entities.projectiles.SmackStone;
import com.Polarice3.Goety.common.entities.projectiles.SpellEntity;
import com.Polarice3.Goety.common.entities.projectiles.SpellTargetProjectile;
import com.Polarice3.Goety.common.entities.projectiles.SteamMissile;
import com.Polarice3.Goety.common.entities.projectiles.SurgingOrb;
import com.Polarice3.Goety.common.entities.projectiles.SwordProjectile;
import com.Polarice3.Goety.common.entities.projectiles.VoidShock;
import com.Polarice3.Goety.common.entities.projectiles.VoidShockBomb;
import com.Polarice3.Goety.common.entities.projectiles.VoidSlash;
import com.Polarice3.Goety.common.items.ModItems;
import com.Polarice3.Goety.config.SpellConfig;
import com.Polarice3.Goety.utils.CuriosFinder;
import com.Polarice3.Goety.utils.WandUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

final class NativeProjectiles {
    private NativeProjectiles() {
    }

    static Entity launch(Fight fight, int id, Vec3 from, Vec3 direction, double speed) {
        LavaChickenEntity caster = fight.b;
        ServerLevel world = fight.level();
        Vec3 v = direction.normalize();
        boolean enhanced = Focus.amplified(id);
        Entity shot = switch (id) {
            case 6 -> new GlowLight((Level)world, (LivingEntity)caster);
            case 14 -> {
                RainArrow rain = new RainArrow((Level)world, (LivingEntity)caster);
                rain.setBaseDamage(4.0 + (Double)SpellConfig.ArrowRainExtraDamage.get());
                yield rain;
            }
            case 21 -> {
                PoisonQuill dart = new PoisonQuill((Level)world, (LivingEntity)caster);
                dart.setSpear(enhanced, 1);
                dart.setDuration(Focus.get(id).defaultStats().getDuration());
                yield dart;
            }
            case 39 -> {
                RazorWind razor = new RazorWind((Level)world, (LivingEntity)caster);
                float extra = (float)Focus.get(id).defaultStats().getRadius() + (enhanced ? 0.5f : 0.0f);
                razor.setRadius(0.3f + extra);
                razor.setMaxRadius(razor.getMaxRadius() + extra);
                razor.setDamage(Focus.damage(id) * WandUtil.damageMultiply());
                razor.setMaxLifeSpan(40);
                yield razor;
            }
            case 44 -> new SmackStone((LivingEntity)caster, (Level)world);
            case 52 -> {
                Pyroclast lava = new Pyroclast((LivingEntity)caster, (Level)world);
                lava.setDangerous(false);
                yield lava;
            }
            case 54 -> new BouncyBubble((LivingEntity)caster, v.x, v.y, v.z, (Level)world);
            case 55 -> new SteamMissile((LivingEntity)caster, v.x, v.y, v.z, (Level)world);
            case 63 -> {
                if (enhanced) {
                    yield new IceSpear((LivingEntity)caster, (Level)world);
                }
                yield new IceSpike((LivingEntity)caster, (Level)world);
            }
            case 72, 74 -> {
                if (CuriosFinder.hasUnholySet((LivingEntity)caster)) {
                    HellBolt bolt = new HellBolt((LivingEntity)caster, v.x, v.y, v.z, (Level)world);
                    bolt.setDamage(Focus.damage(72) * WandUtil.damageMultiply());
                    yield bolt;
                }
                ModFireball fire = new ModFireball((Level)world, (LivingEntity)caster, v.x, v.y, v.z);
                fire.setDangerous(false);
                yield fire;
            }
            case 73, 75 -> {
                if (CuriosFinder.hasUnholySet((LivingEntity)caster)) {
                    yield new HellBlast((LivingEntity)caster, v.x, v.y, v.z, (Level)world);
                }
                Lavaball ball = new Lavaball((Level)world, (LivingEntity)caster, v.x, v.y, v.z);
                ball.setDangerous(false);
                ball.setUpgraded(enhanced);
                yield ball;
            }
            case 76 -> {
                MagmaBomb bomb = new MagmaBomb((LivingEntity)caster, (Level)world);
                bomb.setStaff(enhanced);
                bomb.setExplosionPower((float)Focus.get(id).defaultStats().getRadius() + (float)(enhanced ? 1 : 0));
                yield bomb;
            }
            case 79 -> {
                ModWitherSkull skull = new ModWitherSkull((Level)world, (LivingEntity)caster, v.x, v.y, v.z);
                skull.setDangerous(true);
                yield skull;
            }
            case 97 -> new ElectroOrb((Level)world, (LivingEntity)caster, fight.target);
            case 98 -> {
                SurgingOrb orb = new SurgingOrb((LivingEntity)caster, v.x, v.y, v.z, (Level)world);
                orb.setStaff(enhanced);
                orb.setTarget(fight.target);
                yield orb;
            }
            case 110 -> new SwordProjectile((LivingEntity)caster, (Level)world, new ItemStack((ItemLike)ModItems.BLADE_OF_ENDER.get()));
            case 120 -> {
                VoidShock star = new VoidShock((LivingEntity)caster, fight.target, (Level)world);
                star.setPower(v.scale(speed), 10);
                yield star;
            }
            case 121 -> new VoidShockBomb((LivingEntity)caster, (Level)world);
            default -> throw new IllegalArgumentException("No native projectile for " + id);
        };
        if (shot instanceof SpellTargetProjectile) {
            SpellTargetProjectile p = (SpellTargetProjectile)shot;
            p.setStaff(enhanced);
        }
        if (shot instanceof SpellEntity) {
            SpellEntity spell = (SpellEntity)shot;
            spell.setStaff(enhanced);
            spell.setCastingStaff(Focus.staff(id));
        }
        if (shot instanceof Projectile) {
            Projectile projectile = (Projectile)shot;
            projectile.setOwner((Entity)caster);
        }
        if (shot instanceof AbstractArrow) {
            AbstractArrow arrow = (AbstractArrow)shot;
            arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
        }
        shot.setPos(from);
        shot.setYRot((float)Math.toDegrees(Math.atan2(-v.x, v.z)));
        shot.setXRot((float)Math.toDegrees(-Math.atan2(v.y, v.horizontalDistance())));
        if (shot instanceof RazorWind) {
            RazorWind slash = (RazorWind)shot;
            slash.slash(v, speed);
        } else if (shot instanceof AbstractArrow) {
            AbstractArrow arrow = (AbstractArrow)shot;
            arrow.shoot(v.x, v.y, v.z, (float)speed, 0.0f);
        } else {
            shot.setDeltaMovement(v.scale(speed));
        }
        if (id == 6 || id == 110 || id == 63 || id == 21) {
            shot.setNoGravity(true);
        }
        Army.markEffect((Entity)shot, caster);
        if (world.addFreshEntity((Entity)shot)) {
            fight.shots.add((Entity)shot);
        }
        if (id == 39) {
            VoidSlash extra = new VoidSlash((Level)world, (LivingEntity)caster);
            extra.setOwner((Entity)caster);
            extra.setPos(from);
            extra.setRadius(0.8f);
            extra.setMaxRadius(extra.getMaxRadius() + 0.5f);
            extra.setDamage(Focus.damage(39) * WandUtil.damageMultiply());
            extra.setMaxLifeSpan(40);
            extra.slash(v.yRot(0.09f), speed);
            if (world.addFreshEntity((Entity)extra)) {
                fight.shots.add((Entity)extra);
            }
        } else if (id == 98) {
            Vec3 next = v.yRot(0.2617994f);
            SurgingOrb orange = new SurgingOrb((LivingEntity)caster, next.x, next.y, next.z, (Level)world);
            orange.setOwner((Entity)caster);
            orange.setOrange(true);
            orange.setStaff(true);
            orange.setTarget(fight.target);
            orange.setPos(from);
            orange.setDeltaMovement(next.scale(speed));
            if (world.addFreshEntity((Entity)orange)) {
                fight.shots.add((Entity)orange);
            }
        }
        return shot;
    }
}


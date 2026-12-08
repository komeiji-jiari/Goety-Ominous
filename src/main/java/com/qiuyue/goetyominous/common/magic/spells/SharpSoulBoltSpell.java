package com.qiuyue.goetyominous.common.magic.spells;

import com.Polarice3.Goety.api.magic.SpellType;
import com.Polarice3.Goety.common.enchantments.ModEnchantments;
import com.Polarice3.Goety.common.magic.SpellStat;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.WandUtil;
import com.goety_soul_witch.common.util.MultiUseSpell;
import com.goety_soul_witch.registry.ModSpellType;
import com.qiuyue.goetyominous.common.entities.projectile.SharpSoulBolt;
import com.qiuyue.goetyominous.common.scope.SniperFireContext;
import com.qiuyue.goetyominous.config.SpellConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class SharpSoulBoltSpell extends MultiUseSpell {

    private static final float INACCURACY = 0.05F;
    private static final double SPEED = 12.0D;

    @Override
    public SpellStat defaultStats() {
        return super.defaultStats().setRadius(2.0D);
    }

    @Override
    public int defaultSoulCost() {
        return SpellConfig.SharpSoulBoltSoulCost.get();
    }

    @Override
    public int defaultCastDuration() {
        return 0;
    }

    @Override
    public int maxUsesBeforeCooldown() {
        return SpellConfig.SharpSoulBoltUses.get();
    }

    @Override
    public int cooldownAfterUses() {
        return SpellConfig.SharpSoulBoltCooldown.get();
    }

    @Override
    protected int getMaxUsesForStaff(ItemStack staff) {
        int uses = this.maxUsesBeforeCooldown();
        if (this.rightStaff(staff)) {
            uses += 5;
        }
        return uses;
    }

    @Override
    public SpellType getSpellType() {
        return ModSpellType.SOUL;
    }

    @Override
    public boolean conditionsMet(ServerLevel worldIn, LivingEntity caster) {
        return false;
    }

    @Override
    public SoundEvent CastingSound() {
        return ModSounds.SOUL_BOLT_CAST.get();
    }

    @Override
    public List<Enchantment> acceptedEnchantments() {
        return List.of(
                ModEnchantments.POTENCY.get(),
                ModEnchantments.VELOCITY.get(),
                ModEnchantments.RADIUS.get(),
                ModEnchantments.MAGNET.get()
        );
    }

    @Override
    protected void executeSpellEffect(ServerLevel worldIn, LivingEntity caster, ItemStack staff, SpellStat spellStat) {
        Vec3 direction = SniperFireContext.take(caster);
        if (direction == null || direction.lengthSqr() < 1.0E-6D) {
            direction = caster.getViewVector(1.0F);
        }
        Vec3 look = applyInaccuracy(direction, INACCURACY, worldIn.random);
        int potency = WandUtil.getPotencyLevel(caster) + spellStat.getPotency();
        float damage = SpellConfig.SharpSoulBoltDamage.get().floatValue() + potency;
        float explosionDamage = SpellConfig.SharpSoulBoltDamage.get().floatValue() * 0.5F + potency;
        float velocity = spellStat.getVelocity();
        if (WandUtil.enchantedFocus(caster)) {
            velocity += WandUtil.getLevels(ModEnchantments.VELOCITY.get(), caster) / 3.0F;
        }
        int explosionRadius = caster.isCrouching()
                ? (int) spellStat.getRadius() + WandUtil.getLevels(ModEnchantments.RADIUS.get(), caster)
                : 0;
        boolean magnet = WandUtil.getLevels(ModEnchantments.MAGNET.get(), caster) > 0;
        SharpSoulBolt bolt = new SharpSoulBolt(worldIn, caster);
        Vec3 eye = caster.getEyePosition();
        Vec3 spawn = eye.add(look.scale(0.1D));
        bolt.setPos(spawn);
        bolt.setDeltaMovement(look.scale(SPEED + velocity));
        ProjectileUtil.rotateTowardsMovement(bolt, 360.0F);
        bolt.setExtraDamage(damage);
        bolt.setExplosion(explosionDamage, explosionRadius);
        bolt.setMagnet(magnet);
        worldIn.addFreshEntity(bolt);
        worldIn.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                ModSounds.CAST_SPELL.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    private static Vec3 applyInaccuracy(Vec3 direction, float degrees, RandomSource random) {
        Vec3 dir = direction.normalize();
        double radians = degrees * Mth.DEG_TO_RAD;
        if (radians <= 0.0D) {
            return dir;
        }
        Vec3 up = Math.abs(dir.y) < 0.99D ? new Vec3(0.0D, 1.0D, 0.0D) : new Vec3(1.0D, 0.0D, 0.0D);
        Vec3 u = dir.cross(up).normalize();
        Vec3 v = dir.cross(u).normalize();
        double angle = radians * Math.sqrt(random.nextDouble());
        double phi = random.nextDouble() * Math.PI * 2.0D;
        return dir.add(u.scale(Math.sin(angle) * Math.cos(phi)))
                .add(v.scale(Math.sin(angle) * Math.sin(phi)))
                .normalize();
    }
}

package com.qiuyue.goetyominous.common.magic.spells;

import com.Polarice3.Goety.api.magic.SpellType;
import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.enchantments.ModEnchantments;
import com.Polarice3.Goety.common.magic.BreathingSpell;
import com.Polarice3.Goety.common.magic.SpellStat;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.Polarice3.Goety.utils.WandUtil;
import com.qiuyue.goetyominous.config.SpellConfig;
import java.util.List;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class AbyssBreathSpell extends BreathingSpell {

    public interface KeyStaffBonus {
        float amplifyDamage(LivingEntity target, float amount);

        void applyCurseOnHit(LivingEntity target, ItemStack staff);
    }

    private static final ResourceLocation KEY_OF_RLYEH = new ResourceLocation("goetyominous", "key_of_rlyeh");
    private static volatile KeyStaffBonus keyStaffBonus;

    public static void setKeyStaffBonus(KeyStaffBonus bonus) {
        keyStaffBonus = bonus;
    }

    @Override
    public SpellStat defaultStats() {
        return super.defaultStats().setRange(8).setDuration(1);
    }

    @Override
    public int defaultSoulCost() {
        return SpellConfig.AbyssBreathSoulCost.get();
    }

    @Override
    public int shotsNumber() {
        return SpellConfig.AbyssBreathDuration.get();
    }

    @Override
    public int defaultSpellCooldown() {
        return SpellConfig.AbyssBreathCooldown.get();
    }

    @Override
    public SoundEvent CastingSound() {
        return ModSounds.ABYSS_PREPARE_SPELL.get();
    }

    @Override
    public SoundEvent loopSound(LivingEntity caster) {
        return ModSounds.WATER_JET.get();
    }

    @Override
    public SpellType getSpellType() {
        return SpellType.ABYSS;
    }

    @Override
    public List<Enchantment> acceptedEnchantments() {
        return List.of(ModEnchantments.POTENCY.get(), ModEnchantments.RANGE.get(), ModEnchantments.DURATION.get());
    }

    @Override
    public boolean conditionsMet(ServerLevel level, LivingEntity caster, SpellStat stat) {
        if (caster instanceof Mob mob && mob.getTarget() != null) {
            int range = stat.getRange();
            if (WandUtil.enchantedFocus(caster)) {
                range += WandUtil.getRangeLevel(caster);
            }
            return mob.hasLineOfSight(mob.getTarget()) && (double) mob.distanceTo(mob.getTarget()) <= (double) range + 4.0D;
        }
        return super.conditionsMet(level, caster, stat);
    }

    @Override
    public void showWandBreath(LivingEntity caster, ItemStack staff, SpellStat stat) {
        int range = stat.getRange();
        if (WandUtil.enchantedFocus(caster)) {
            range += WandUtil.getRangeLevel(caster);
        }
        ParticleOptions trail = ModParticleTypes.WATER_TRAIL.get();
        ParticleOptions bubbles = ModParticleTypes.BUBBLE_STREAM.get();
        if (this.rightStaff(staff)) {
            this.dragonBreathAttack(trail, caster, 5, (double) range / 10.0D * 0.35D, 0.5D);
            this.dragonBreathAttack(bubbles, caster, 5, (double) range / 10.0D * 0.35D, 0.5D);
        } else {
            this.dragonBreathAttack(trail, caster, 5, (double) range / 10.0D * 0.55D, 0.05D);
            this.dragonBreathAttack(bubbles, caster, 5, (double) range / 10.0D * 0.55D, 0.05D);
        }
    }

    @Override
    public void SpellResult(ServerLevel worldIn, LivingEntity caster, ItemStack staff, SpellStat stat) {
        int range = stat.getRange();
        int duration = stat.getDuration();
        float potency = (float) stat.getPotency();
        if (WandUtil.enchantedFocus(caster)) {
            range += WandUtil.getRangeLevel(caster);
            duration += WandUtil.getLevels(ModEnchantments.DURATION.get(), caster);
            potency += (float) WandUtil.getPotencyLevel(caster);
        }

        float damage = (float) (SpellConfig.AbyssBreathDamage.get() * WandUtil.damageMultiply()) + potency;
        if (this.rightStaff(staff)) {
            damage *= 2.0F;
        }
        if (isKeyOfRlyeh(staff)) {
            damage += 1.0F;
        }

        boolean keyStaff = isKeyOfRlyeh(staff);
        boolean rightStaff = this.rightStaff(staff);
        KeyStaffBonus bonus = keyStaff ? keyStaffBonus : null;
        DamageSource source = ModDamageSource.directDrench(caster);
        for (Entity target : this.getBreathTarget(caster, (double) range)) {
            LivingEntity living = MobUtil.getLivingTarget(target);
            if (living == null) {
                continue;
            }
            float hitDamage = bonus != null ? bonus.amplifyDamage(living, damage) : damage;
            if (living.hurt(source, hitDamage)) {
                if (bonus != null) {
                    bonus.applyCurseOnHit(living, staff);
                }
                if (rightStaff) {
                    living.addEffect(new MobEffectInstance(GoetyEffects.SAPPED.get(), MathHelper.secondsToTicks(5) * duration));
                }
            }
        }

        HitResult hit = this.rayTrace(worldIn, caster, range, 3.0D);
        if (hit.getType() != HitResult.Type.MISS) {
            Vec3 vec = hit.getLocation();
            double offset = hit instanceof EntityHitResult entityHit ? entityHit.getEntity().getBbHeight() / 2.0F : 0.0D;
            worldIn.sendParticles(ModParticleTypes.WATER_TRAIL.get(),
                    vec.x, vec.y + offset, vec.z, 1, 0.0D, 0.0D, 0.0D, 0.15D);
        }
    }

    private static boolean isKeyOfRlyeh(ItemStack stack) {
        return !stack.isEmpty() && KEY_OF_RLYEH.equals(ForgeRegistries.ITEMS.getKey(stack.getItem()));
    }
}

package com.qiuyue.goetyominous.common.magic.spells;

import com.Polarice3.Goety.api.magic.SpellType;
import com.Polarice3.Goety.common.enchantments.ModEnchantments;
import com.Polarice3.Goety.common.magic.SpellStat;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.WandUtil;
import com.goety_soul_witch.common.util.MultiUseSpell;
import com.goety_soul_witch.registry.ModSpellType;
import com.qiuyue.goetyominous.common.entities.projectile.SoulBombProjectile;
import com.qiuyue.goetyominous.common.network.SRecoilPacket;
import com.qiuyue.goetyominous.config.SpellConfig;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.phys.Vec3;

public class SoulBombSpell extends MultiUseSpell {

    private static final float BASE_VELOCITY = 1.4F;
    private static final float VELOCITY_PER_LEVEL = 0.2F;
    private static final float INACCURACY = 7.0F;
    private static final float BASE_RADIUS = 3.0F;
    private static final int BASE_SOUL_BURN_TICKS = 100;
    private static final int SOUL_BURN_PER_DURATION_LEVEL = 20;
    private static final float RECOIL_STRENGTH = 0.5F;
    private static final float RECOIL_PITCH = 6.0F;

    @Override
    public int defaultSoulCost() {
        return SpellConfig.SoulBombSoulCost.get();
    }

    @Override
    public int defaultCastDuration() {
        return 0;
    }

    @Override
    public int maxUsesBeforeCooldown() {
        return SpellConfig.SoulBombUses.get();
    }

    @Override
    public int cooldownAfterUses() {
        return SpellConfig.SoulBombCooldown.get();
    }

    @Override
    protected int getMaxUsesForStaff(ItemStack staff) {
        int uses = this.maxUsesBeforeCooldown();
        if (this.rightStaff(staff)) {
            uses += 2;
        }
        return uses;
    }

    @Override
    public SoundEvent CastingSound() {
        return ModSounds.SOUL_BOLT_CAST.get();
    }

    @Override
    public SpellType getSpellType() {
        return ModSpellType.SOUL;
    }

    @Override
    public List<Enchantment> acceptedEnchantments() {
        return List.of(
                ModEnchantments.POTENCY.get(),
                ModEnchantments.RADIUS.get(),
                ModEnchantments.DURATION.get(),
                ModEnchantments.VELOCITY.get()
        );
    }

    private void applyRecoil(LivingEntity caster) {
        Vec3 look = caster.getLookAngle().normalize();
        caster.push(-look.x * RECOIL_STRENGTH, -look.y * RECOIL_STRENGTH * 0.5D, -look.z * RECOIL_STRENGTH);
        if (caster instanceof ServerPlayer serverPlayer) {
            serverPlayer.hurtMarked = true;
            SRecoilPacket.send(serverPlayer, RECOIL_PITCH);
        }
    }

    @Override
    protected void executeSpellEffect(ServerLevel worldIn, LivingEntity caster, ItemStack staff, SpellStat spellStat) {
        boolean nameless = staff.is(com.Polarice3.Goety.common.items.ModItems.NAMELESS_STAFF.get());
        int potency = WandUtil.getPotencyLevel(caster) + spellStat.getPotency();
        float damage = SpellConfig.SoulBombDamage.get().floatValue() + potency;
        float radius = BASE_RADIUS
                + WandUtil.getLevels(ModEnchantments.RADIUS.get(), caster)
                + (float) spellStat.getRadius();
        int soulBurnTicks = BASE_SOUL_BURN_TICKS
                + WandUtil.getLevels(ModEnchantments.DURATION.get(), caster) * SOUL_BURN_PER_DURATION_LEVEL
                + spellStat.getDuration();
        float velocity = BASE_VELOCITY
                + spellStat.getVelocity()
                + WandUtil.getLevels(ModEnchantments.VELOCITY.get(), caster) * VELOCITY_PER_LEVEL;

        SoulBombProjectile bomb = new SoulBombProjectile(caster, worldIn);
        bomb.setDamage(damage);
        bomb.setNecro(nameless);
        bomb.setExplosionRadius(radius);
        bomb.setSoulBurnTicks(soulBurnTicks);
        bomb.shootFromRotation(caster, caster.getXRot(), caster.getYRot(), 0.0F, velocity, INACCURACY);
        worldIn.addFreshEntity(bomb);
        this.playSound(worldIn, caster, ModSounds.GRAVE_MONSTROSITY_BELCH.get());
        this.applyRecoil(caster);
    }
}

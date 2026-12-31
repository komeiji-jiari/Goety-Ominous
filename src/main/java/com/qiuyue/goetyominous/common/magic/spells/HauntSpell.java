package com.qiuyue.goetyominous.common.magic.spells;

import com.Polarice3.Goety.api.items.magic.IWand;
import com.Polarice3.Goety.api.magic.IChargingSpell;
import com.Polarice3.Goety.api.magic.SpellType;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.enchantments.ModEnchantments;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.ally.undead.Haunt;
import com.Polarice3.Goety.common.items.ModItems;
import com.Polarice3.Goety.common.magic.SpellStat;
import com.Polarice3.Goety.common.magic.SummonSpell;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.SoundUtil;
import com.Polarice3.Goety.utils.WandUtil;
import com.qiuyue.goetyominous.common.entities.ally.mobs.NecroHaunt;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.config.SpellConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class HauntSpell extends SummonSpell implements IChargingSpell {
    private static final int INTERVAL_TICKS = 30;
    private static final String SUMMON_COUNT_KEY = "HauntSummonCount";

    @Override
    public int defaultSoulCost() {
        return SpellConfig.HauntSoulCost.get();
    }

    @Override
    public int defaultCastDuration() {
        return 72000;
    }

    @Override
    public int defaultSpellCooldown() {
        return SpellConfig.HauntCoolDown.get();
    }

    @Override
    public int SummonDownDuration() {
        return SpellConfig.HauntSummonDown.get();
    }

    @Override
    public int Cooldown() {
        return INTERVAL_TICKS;
    }

    @Override
    public int shotsNumber(LivingEntity caster, ItemStack staff) {
        return Math.max(1, SpellConfig.HauntMaxCastTime.get() / INTERVAL_TICKS);
    }

    @Override
    public SpellType getSpellType() {
        return SpellType.NECROMANCY;
    }

    @Override
    public List<Enchantment> acceptedEnchantments() {
        List<Enchantment> list = new ArrayList<>();
        list.add(ModEnchantments.POTENCY.get());
        list.add(ModEnchantments.DURATION.get());
        return list;
    }

    @Override
    public SoundEvent CastingSound() {
        return ModSounds.PREPARE_SUMMON.get();
    }

    @Override
    public Predicate<LivingEntity> summonPredicate() {
        return livingEntity -> livingEntity instanceof Haunt;
    }

    @Override
    public int summonLimit() {
        return SpellConfig.HauntLimit.get();
    }

    @Override
    public void useSpell(ServerLevel worldIn, LivingEntity caster, ItemStack staff, int castTime, SpellStat spellStat) {
        if (castTime <= 1 && staff.getTag() != null) {
            staff.getTag().putInt("Cool", 0);
            staff.getTag().putInt(SUMMON_COUNT_KEY, 0);
        }
    }

    @Override
    public void SpellResult(ServerLevel worldIn, LivingEntity caster, ItemStack staff, SpellStat spellStat) {
        this.commonResult(worldIn, caster);
        int potency = spellStat.getPotency();
        int duration = spellStat.getDuration();
        if (WandUtil.enchantedFocus(caster)) {
            potency += WandUtil.getPotencyLevel(caster);
            duration += WandUtil.getLevels(ModEnchantments.DURATION.get(), caster) + 1;
        }
        if (!this.isShifting(caster)) {
            int count = 2;
            boolean nameless = staff.is(ModItems.NAMELESS_STAFF.get());
            if (nameless) {
                count = 4;
            } else if (this.rightStaff(staff)) {
                count = 3;
            }
            for (int i = 0; i < count; ++i) {
                Haunt summoned = nameless
                        ? new NecroHaunt(ModEntityTypes.NECRO_HAUNT.get(), worldIn)
                        : new Haunt(ModEntityType.HAUNT.get(), worldIn);
                summoned.setTrueOwner(caster);
                summoned.moveTo(BlockFinder.SummonRadius(caster.blockPosition(), summoned, worldIn), 0.0F, 0.0F);
                MobUtil.moveDownToGround(summoned);
                summoned.setPersistenceRequired();
                summoned.setLimitedLife(MobUtil.getSummonLifespan(worldIn) * duration);
                summoned.finalizeSpawn(worldIn, caster.level().getCurrentDifficultyAt(caster.blockPosition()), MobSpawnType.MOB_SUMMONED, (SpawnGroupData) null, (CompoundTag) null);
                this.buffSummon(caster, summoned, potency);
                this.SummonSap(caster, summoned);
                this.setTarget(caster, summoned);
                if (worldIn.addFreshEntity(summoned)) {
                    this.uponSummon(worldIn, caster, staff, summoned);
                }
                this.summonAdvancement(caster, summoned);
            }
            this.addSummonCount(staff);
            SoundUtil.playNecromancerSummon(caster);
        }
        if (this.shotsFired(staff) >= this.shotsNumber(caster, staff)) {
            this.finishSummonDown(caster, staff);
        }
    }

    @Override
    public void stopSpell(ServerLevel worldIn, LivingEntity caster, ItemStack staff, ItemStack focus, int castTime, SpellStat spellStat) {
        super.stopSpell(worldIn, caster, staff, focus, castTime, spellStat);
        this.finishSummonDown(caster, staff);
    }

    private int shotsFired(ItemStack staff) {
        if (staff != null && staff.getItem() instanceof IWand wand) {
            return wand.ShotsFired(staff);
        }
        return 0;
    }

    private void addSummonCount(ItemStack staff) {
        if (staff.getTag() != null) {
            staff.getTag().putInt(SUMMON_COUNT_KEY, staff.getTag().getInt(SUMMON_COUNT_KEY) + 1);
        }
    }

    private void finishSummonDown(LivingEntity caster, ItemStack staff) {
        if (staff == null || staff.getTag() == null) {
            return;
        }
        int count = staff.getTag().getInt(SUMMON_COUNT_KEY);
        staff.getTag().putInt(SUMMON_COUNT_KEY, 0);
        if (count <= 0) {
            return;
        }
        int maxShots = this.shotsNumber(caster, staff);
        int duration = (int) ((long) SpellConfig.HauntSummonDown.get() * count / maxShots);
        if (duration > 0) {
            this.applySummonDown(caster, duration);
        }
    }

    private void applySummonDown(LivingEntity caster, int duration) {
        if (!com.Polarice3.Goety.config.SpellConfig.SummonDown.get()) {
            return;
        }
        MobEffectInstance current = caster.getEffect(GoetyEffects.SUMMON_DOWN.get());
        int amplifier = 1;
        if (current != null) {
            amplifier += current.getAmplifier();
            caster.removeEffectNoUpdate(GoetyEffects.SUMMON_DOWN.get());
        } else {
            --amplifier;
        }
        amplifier = Mth.clamp(amplifier, 0, 4);
        if (caster instanceof Player && WandUtil.enchantedFocus(caster)) {
            duration = Mth.floor((float) duration * 1.5F);
        }
        caster.addEffect(new MobEffectInstance(GoetyEffects.SUMMON_DOWN.get(), duration, amplifier, false, false, true));
    }
}

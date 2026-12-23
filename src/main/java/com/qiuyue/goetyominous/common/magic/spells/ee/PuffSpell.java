package com.qiuyue.goetyominous.common.magic.spells.ee;

import com.Polarice3.Goety.api.magic.SpellType;
import com.Polarice3.Goety.common.enchantments.ModEnchantments;
import com.Polarice3.Goety.common.magic.SpellStat;
import com.Polarice3.Goety.common.magic.SummonSpell;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.WandUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import com.qiuyue.goetyominous.common.entities.ally.ee.PuffBugServant;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.config.ee.EeConfig;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

public class PuffSpell extends SummonSpell {
    public PuffSpell() {
    }

    public int defaultSoulCost() {
        return EeConfig.PuffCost.get();
    }

    public int defaultCastDuration() {
        return EeConfig.PuffDuration.get();
    }

    public int SummonDownDuration() {
        return EeConfig.PuffSummonDown.get();
    }

    public SoundEvent CastingSound() {
        return (SoundEvent) ModSounds.VOID_PREPARE_SPELL.get();
    }

    public int defaultSpellCooldown() {
        return EeConfig.PuffCoolDown.get();
    }

    public SpellType getSpellType() {
        return SpellType.VOID;
    }

    public List<Enchantment> acceptedEnchantments() {
        List<Enchantment> list = new ArrayList();
        list.add((Enchantment) ModEnchantments.POTENCY.get());
        list.add((Enchantment) ModEnchantments.DURATION.get());
        return list;
    }

    public Predicate<LivingEntity> summonPredicate() {
        return livingEntity -> livingEntity instanceof PuffBugServant;
    }

    public int summonLimit() {
        return (Integer) EeConfig.PuffBugServantLimit.get();
    }

    @Override
    public void commonResult(ServerLevel worldIn, LivingEntity caster) {
        if (this.isShifting(caster)) {
            for (Entity entity : worldIn.getAllEntities()) {
                if (entity instanceof LivingEntity living
                        && this.summonPredicate().test(living)) {
                    this.teleportServants(caster, entity);
                }
            }
            this.commonResultHit(worldIn, caster);
        }
    }

    public void SpellResult(ServerLevel worldIn, LivingEntity caster, ItemStack staff, SpellStat spellStat) {
        this.commonResult(worldIn, caster);
        int potency = spellStat.getPotency();
        int duration = spellStat.getDuration();
        if (WandUtil.enchantedFocus(caster)) {
            potency += WandUtil.getPotencyLevel(caster);
            duration += WandUtil.getLevels(ModEnchantments.DURATION.get(), caster) + 1;
        }
        if (!this.isShifting(caster)) {
            int count = this.rightStaff(staff) ? 4 : 2 + worldIn.random.nextInt(2);
            for (int i = 0; i < count; ++i) {
                PuffBugServant bug = new PuffBugServant(EeEntityRegistry.PUFF_BUG_SERVANT.get(), worldIn);
                BlockPos blockPos = BlockFinder.SummonRadius(caster.blockPosition(), bug, worldIn);
                if (caster.isUnderWater()) {
                    blockPos = BlockFinder.SummonWaterRadius(caster, worldIn);
                }
                bug.setTrueOwner(ServantAllyUtil.getSummonOwner(caster));
                bug.moveTo(blockPos, 0.0F, 0.0F);
                MobUtil.moveDownToGround(bug);
                bug.setLimitedLife(MobUtil.getSummonLifespan(worldIn) * duration);
                bug.setPersistenceRequired();
                bug.finalizeSpawn(worldIn, caster.level().getCurrentDifficultyAt(caster.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                this.buffSummon(caster, bug, potency);
                this.SummonSap(caster, bug);
                this.setTarget(caster, bug);
                if (worldIn.addFreshEntity(bug)) {
                    this.uponSummon(worldIn, caster, staff, bug);
                }
                this.summonAdvancement(caster, bug);
            }
            this.SummonDown(caster);
            this.playSound(worldIn, caster, (SoundEvent) ModSounds.SUMMON_SPELL.get());
        }
    }
}

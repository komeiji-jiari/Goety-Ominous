package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.api.items.magic.IWand;
import com.Polarice3.Goety.api.magic.SpellType;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.magic.SpellStat;
import com.Polarice3.Goety.common.magic.spells.geomancy.MinistrousSpell;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GaleMinistrosity;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.Tags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MinistrousSpell.class)
public class MinistrousSpellGaleMixin {

    @ModifyVariable(method = "SpellResult", at = @At("STORE"), name = "summonedentity", require = 1, remap = false)
    private Summoned goetyominous$galeMinistrosity(Summoned summoned, ServerLevel worldIn, LivingEntity caster,
                                                   ItemStack staff, SpellStat spellStat) {
        if (summoned == null || summoned instanceof GaleMinistrosity) {
            return summoned;
        }
        if (isWindStaff(staff) || worldIn.getBiome(caster.blockPosition()).is(Tags.Biomes.IS_MOUNTAIN)) {
            return new GaleMinistrosity(ModEntityTypes.GALE_MINISTROSITY.get(), worldIn);
        }
        return summoned;
    }

    private static boolean isWindStaff(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof IWand wand
                && wand.getSpellTypes().contains(SpellType.WIND);
    }
}

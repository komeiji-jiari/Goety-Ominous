package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.blocks.SpiderMotherDenBlock;
import com.Polarice3.Goety.common.entities.hostile.BroodMother;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.qiuyue.goetyominous.common.init.ModEffects;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SpiderMotherDenBlock.class)
public abstract class SpiderMotherDenOminousMixin {

    @ModifyExpressionValue(method = "playerDestroy", require = 1,
            at = @At(value = "NEW", target = "com/Polarice3/Goety/common/entities/hostile/BroodMother"))
    private BroodMother goetyominous$ominousBroodMother(BroodMother original, @Local(argsOnly = true) Player player) {
        if (player.hasEffect(MobEffects.BAD_OMEN) || player.hasEffect(ModEffects.TRIAL_OMEN.get())) {
            BroodMother ominous = (BroodMother) ModEntityTypes.OMINOUS_BROOD_MOTHER.get().create(original.level());
            if (ominous != null) {
                return ominous;
            }
        }
        return original;
    }
}

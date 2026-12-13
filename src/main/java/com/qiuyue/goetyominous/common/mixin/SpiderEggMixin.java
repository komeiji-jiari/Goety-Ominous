package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.ally.spider.SpiderServant;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.neutral.SpiderEgg;
import com.Polarice3.Goety.utils.MobUtil;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractBoneBroodMother;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractIcyBroodMother;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractWebBroodMother;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(SpiderEgg.class)
public class SpiderEggMixin {

    @Inject(method = "hatchEgg", at = @At("RETURN"), remap = false)
    private void goetyominous$onHatchEgg(CallbackInfo ci) {
        SpiderEgg egg = (SpiderEgg) (Object) this;
        Level level = egg.level();
        if (level.isClientSide) return;
        if (egg.getTrueOwner() instanceof AbstractBroodMother broodMother && broodMother.isHostile()) {
            return;
        }

        int lifespan = MobUtil.getSummonLifespan(level) * 1;
        List<SpiderServant> spiders = level.getEntitiesOfClass(SpiderServant.class, egg.getBoundingBox().inflate(2));
        for (SpiderServant spider : spiders) {
            if (spider.getTrueOwner() == egg.getTrueOwner()) {
                spider.setLimitedLife(lifespan);
                break;
            }
        }
    }

    @ModifyExpressionValue(method = "hatchEgg", at = @At(value = "INVOKE",
            target = "Lcom/Polarice3/Goety/common/entities/ally/spider/SpiderServant;getVariant(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/entity/EntityType;"),
            require = 1, remap = false)
    private EntityType<?> goetyominous$icyVariant(EntityType<?> original) {
        SpiderEgg egg = (SpiderEgg) (Object) this;
        if (egg.getTrueOwner() instanceof AbstractIcyBroodMother) {
            return ModEntityType.ICY_SPIDER_SERVANT.get();
        }
        if (egg.getTrueOwner() instanceof AbstractWebBroodMother) {
            return ModEntityType.WEB_SPIDER_SERVANT.get();
        }
        if (egg.getTrueOwner() instanceof AbstractBoneBroodMother) {
            return ModEntityType.BONE_SPIDER_SERVANT.get();
        }
        return original;
    }
}

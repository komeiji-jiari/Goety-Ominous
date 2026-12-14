package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.blocks.SpiderMotherDenBlock;
import com.Polarice3.Goety.common.entities.hostile.BroodMother;
import com.Polarice3.Goety.utils.MobUtil;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBoneBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBroodMotherFire;
import com.qiuyue.goetyominous.common.entities.hostile.OminousCaveBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousIcyBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousWebBroodMother;
import com.qiuyue.goetyominous.common.init.ModEffects;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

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

    @ModifyArg(method = "playerDestroy", require = 1,
            at = @At(value = "INVOKE",
                    target = "Lcom/Polarice3/Goety/common/entities/util/SummonCircleBoss;<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/entity/Entity;)V"),
            index = 2)
    private Entity goetyominous$ominousBroodMotherVariant(Entity original,
                                                          @Local(argsOnly = true) Player player,
                                                          @Local(argsOnly = true) Level level,
                                                          @Local(argsOnly = true) BlockPos pos) {
        if (player.hasEffect(MobEffects.BAD_OMEN) || player.hasEffect(ModEffects.TRIAL_OMEN.get())) {
            int choice = player.getRandom().nextInt(6);
            if (choice == 1) {
                OminousCaveBroodMother cave = ModEntityTypes.OMINOUS_BROOD_MOTHER_CAVE.get().create(level);
                if (cave != null) {
                    cave.setPos(Vec3.atBottomCenterOf(pos));
                    if (level instanceof ServerLevel serverLevel) {
                        cave.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(pos), MobSpawnType.TRIGGERED, null, null);
                    }
                    if (MobUtil.validEntity(player)) {
                        cave.setTarget(player);
                    }
                    cave.setPersistenceRequired();
                    return cave;
                }
            } else if (choice == 2) {
                OminousIcyBroodMother icy = ModEntityTypes.OMINOUS_BROOD_MOTHER_ICY.get().create(level);
                if (icy != null) {
                    icy.setPos(Vec3.atBottomCenterOf(pos));
                    if (level instanceof ServerLevel serverLevel) {
                        icy.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(pos), MobSpawnType.TRIGGERED, null, null);
                    }
                    if (MobUtil.validEntity(player)) {
                        icy.setTarget(player);
                    }
                    icy.setPersistenceRequired();
                    return icy;
                }
            } else if (choice == 3) {
                OminousWebBroodMother web = ModEntityTypes.OMINOUS_BROOD_MOTHER_WEB.get().create(level);
                if (web != null) {
                    web.setPos(Vec3.atBottomCenterOf(pos));
                    if (level instanceof ServerLevel serverLevel) {
                        web.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(pos), MobSpawnType.TRIGGERED, null, null);
                    }
                    if (MobUtil.validEntity(player)) {
                        web.setTarget(player);
                    }
                    web.setPersistenceRequired();
                    return web;
                }
            } else if (choice == 4) {
                OminousBoneBroodMother bone = ModEntityTypes.OMINOUS_BROOD_MOTHER_BONE.get().create(level);
                if (bone != null) {
                    bone.setPos(Vec3.atBottomCenterOf(pos));
                    if (level instanceof ServerLevel serverLevel) {
                        bone.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(pos), MobSpawnType.TRIGGERED, null, null);
                    }
                    if (MobUtil.validEntity(player)) {
                        bone.setTarget(player);
                    }
                    bone.setPersistenceRequired();
                    return bone;
                }
            } else if (choice == 5) {
                OminousBroodMotherFire fire = ModEntityTypes.OMINOUS_BROOD_MOTHER_FIRE.get().create(level);
                if (fire != null) {
                    fire.setPos(Vec3.atBottomCenterOf(pos));
                    if (level instanceof ServerLevel serverLevel) {
                        fire.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(pos), MobSpawnType.TRIGGERED, null, null);
                    }
                    if (MobUtil.validEntity(player)) {
                        fire.setTarget(player);
                    }
                    fire.setPersistenceRequired();
                    return fire;
                }
            }
        }
        return original;
    }
}

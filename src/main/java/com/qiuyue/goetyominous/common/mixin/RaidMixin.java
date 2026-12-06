package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.utils.SEHelper;
import com.qiuyue.goetyominous.common.raid.RaidSpawnController;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raid;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Raid.class)
public class RaidMixin {

    @Shadow @Final private ServerLevel level;
    @Shadow public int getGroupsSpawned() { return 0; }
    @Unique private int goetyominous$triggerSe;
    @Unique private boolean goetyominous$hasTrigger;

    @Inject(method = "absorbBadOmen", at = @At("HEAD"))
    private void goetyominous$captureTriggerSe(Player player, CallbackInfo ci) {
        if (!this.goetyominous$hasTrigger) {
            this.goetyominous$triggerSe = SEHelper.getSoulAmountInt(player);
            this.goetyominous$hasTrigger = true;
        }
    }

    @Inject(method = "save", at = @At("RETURN"))
    private void goetyominous$saveTriggerSe(CompoundTag tag, CallbackInfoReturnable<CompoundTag> cir) {
        CompoundTag out = cir.getReturnValue();
        out.putInt("GoetyOminousRaidSe", this.goetyominous$triggerSe);
        out.putBoolean("GoetyOminousRaidSeSet", this.goetyominous$hasTrigger);
    }

    @Inject(method = "<init>(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;)V", at = @At("RETURN"))
    private void goetyominous$readTriggerSe(ServerLevel level, CompoundTag tag, CallbackInfo ci) {
        this.goetyominous$triggerSe = tag.getInt("GoetyOminousRaidSe");
        this.goetyominous$hasTrigger = tag.getBoolean("GoetyOminousRaidSeSet");
    }

    @Inject(method = "spawnGroup", at = @At("RETURN"))
    private void goetyominous$addCustomRaiders(BlockPos pos, CallbackInfo ci) {
        if (!this.goetyominous$hasTrigger) {
            return;
        }
        RaidSpawnController.spawnExtraRaiders((Raid) (Object) this, this.level,
                this.getGroupsSpawned(), pos, this.goetyominous$triggerSe);
    }
}

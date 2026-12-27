package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.items.magic.DarkWand;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractPiglinServant;
import com.qiuyue.goetyominous.common.entities.ally.neutral.PiglinSquadHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DarkWand.class)
public class DarkWandPiglinSquadDisbandMixin {
    @Redirect(method = "onLeftClickEntity", remap = false,
            at = @At(value = "INVOKE", target = "Lcom/Polarice3/Goety/api/entities/ally/IServant;updateMoveMode(Lnet/minecraft/world/entity/player/Player;)V"))
    private void goetyominous$piglinSquadDisbandClick(IServant servant, Player player) {
        if (!tryDisband(servant, player)) {
            servant.updateMoveMode(player);
        }
    }

    @Redirect(method = "interactLivingEntity",
            at = @At(value = "INVOKE", target = "Lcom/Polarice3/Goety/api/entities/ally/IServant;updateMoveMode(Lnet/minecraft/world/entity/player/Player;)V"))
    private void goetyominous$piglinSquadDisbandInteract(IServant servant, Player player) {
        if (!tryDisband(servant, player)) {
            servant.updateMoveMode(player);
        }
    }

    private static boolean tryDisband(IServant servant, Player player) {
        if (servant instanceof Summoned self && PiglinSquadHelper.isExternalEligible(self)) {
            AbstractPiglinServant leader = PiglinSquadHelper.getLeader(self);
            if (leader != null) {
                player.displayClientMessage(Component.translatable("info.goety.servant.removeLeader",
                        self.getDisplayName(), leader.getDisplayName()), true);
                PiglinSquadHelper.setLeader(self, null);
                self.playSound(SoundEvents.ZOMBIE_VILLAGER_CONVERTED, 1.0F, 1.0F);
                return true;
            }
        }
        return false;
    }
}

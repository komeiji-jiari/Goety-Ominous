package com.qiuyue.goetyominous.client.scope;

import com.Polarice3.Goety.api.items.magic.IFocus;
import com.Polarice3.Goety.api.items.magic.IWand;
import com.Polarice3.Goety.common.enchantments.ModEnchantments;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.magic.spells.SharpSoulBoltSpell;
import com.qiuyue.goetyominous.common.network.ModNetwork;
import com.qiuyue.goetyominous.common.network.SScopeStatePacket;
import com.qiuyue.goetyominous.common.network.SSniperFirePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT)
public final class SniperScopeClient {

    private static final int FIRE_INTERVAL_TICKS = 10;
    private static boolean scoped;
    private static InteractionHand scopedHand;
    private static boolean attackHeldLast;
    private static long lastFireTick;

    public static boolean isScoped() {
        return scoped;
    }

    public static InteractionHand getScopedHand() {
        return scopedHand;
    }

    public static float getScopeLerpFactor() {
        if (!scoped || scopedHand == null) {
            return 0.5F;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return 0.5F;
        }
        ItemStack focus = IWand.getFocus(player.getItemInHand(scopedHand));
        if (focus.isEmpty()) {
            return 0.5F;
        }
        int level = EnchantmentHelper.getItemEnchantmentLevel(ModEnchantments.VELOCITY.get(), focus);
        return level <= 0 ? 0.5F : Math.min(0.75F, 0.5F + level * 0.05F);
    }

    public static SharpSoulBoltSpell findSpell(LocalPlayer player, InteractionHand hand) {
        ItemStack staff = player.getItemInHand(hand);
        if (!(staff.getItem() instanceof IWand)) {
            return null;
        }
        ItemStack focus = IWand.getFocus(staff);
        if (focus.isEmpty() || !(focus.getItem() instanceof IFocus iFocus)) {
            return null;
        }
        if (iFocus.getSpell() instanceof SharpSoulBoltSpell spell) {
            return spell;
        }
        return null;
    }

    @SubscribeEvent
    public static void onInteractionKeyMappingTriggered(InputEvent.InteractionKeyMappingTriggered event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.screen != null) {
            return;
        }
        if (event.isUseItem()) {
            InteractionHand hand = findScopeHand(player, event.getHand());
            if (hand != null) {
                event.setCanceled(true);
                event.setSwingHand(false);
                if (!scoped) {
                    startScope(player, hand);
                }
            }
        } else if (event.isAttack() && scoped) {
            event.setCanceled(true);
            event.setSwingHand(false);
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            reset();
            return;
        }
        if (scoped) {
            boolean valid = minecraft.screen == null
                    && minecraft.options.keyUse.isDown()
                    && player.isAlive();
            if (valid && findSpell(player, scopedHand) == null) {
                valid = false;
            }
            if (!valid) {
                stopScope(player);
            }
        }
        boolean attack = minecraft.options.keyAttack.isDown();
        if (scoped && attack && !attackHeldLast) {
            fire(player);
        }
        attackHeldLast = attack;
    }

    @SubscribeEvent
    public static void onRenderHand(RenderHandEvent event) {
        if (scoped) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        reset();
    }

    @SubscribeEvent
    public static void onClone(ClientPlayerNetworkEvent.Clone event) {
        reset();
    }

    private static InteractionHand findScopeHand(LocalPlayer player, InteractionHand preferred) {
        if (findSpell(player, preferred) != null) {
            return preferred;
        }
        InteractionHand other = preferred == InteractionHand.MAIN_HAND
                ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        return findSpell(player, other) != null ? other : null;
    }

    private static void startScope(LocalPlayer player, InteractionHand hand) {
        scoped = true;
        scopedHand = hand;
        ModNetwork.CHANNEL.sendToServer(new SScopeStatePacket(true, hand));
        player.playSound(SoundEvents.SPYGLASS_USE, 1.0F, 1.0F);
    }

    private static void stopScope(LocalPlayer player) {
        if (!scoped) {
            return;
        }
        InteractionHand hand = scopedHand;
        reset();
        if (hand != null) {
            ModNetwork.CHANNEL.sendToServer(new SScopeStatePacket(false, hand));
        }
        player.playSound(SoundEvents.SPYGLASS_STOP_USING, 1.0F, 1.0F);
    }

    private static void fire(LocalPlayer player) {
        if (scopedHand == null) {
            return;
        }
        ItemStack staff = player.getItemInHand(scopedHand);
        SharpSoulBoltSpell spell = findSpell(player, scopedHand);
        if (spell == null || spell.isCoolingDown(player, staff)) {
            return;
        }
        long now = player.level().getGameTime();
        if (now - lastFireTick < FIRE_INTERVAL_TICKS) {
            return;
        }
        lastFireTick = now;
        ModNetwork.CHANNEL.sendToServer(new SSniperFirePacket(scopedHand, player.getViewVector(1.0F)));
        SniperScopeRecoil.kick(player.isCrouching());
    }

    private static void reset() {
        scoped = false;
        scopedHand = null;
        attackHeldLast = false;
        lastFireTick = 0L;
        SniperScopeRecoil.reset();
    }

    private SniperScopeClient() {
    }
}

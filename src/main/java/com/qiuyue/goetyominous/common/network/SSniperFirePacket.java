package com.qiuyue.goetyominous.common.network;

import com.Polarice3.Goety.common.items.magic.DarkWand;
import com.qiuyue.goetyominous.common.magic.spells.SharpSoulBoltSpell;
import com.qiuyue.goetyominous.common.scope.SniperFireContext;
import com.qiuyue.goetyominous.common.scope.SniperScopeTracker;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SSniperFirePacket {

    private final InteractionHand hand;
    private final Vec3 direction;

    public SSniperFirePacket(InteractionHand hand, Vec3 direction) {
        this.hand = hand;
        this.direction = direction;
    }

    public static void encode(SSniperFirePacket msg, FriendlyByteBuf buf) {
        buf.writeEnum(msg.hand);
        buf.writeDouble(msg.direction.x);
        buf.writeDouble(msg.direction.y);
        buf.writeDouble(msg.direction.z);
    }

    public static SSniperFirePacket decode(FriendlyByteBuf buf) {
        return new SSniperFirePacket(buf.readEnum(InteractionHand.class),
                new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()));
    }

    public static void handle(SSniperFirePacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null || !player.isAlive() || player.isSpectator()) {
                return;
            }
            if (!SniperScopeTracker.isScoped(player, msg.hand)) {
                return;
            }
            ItemStack staff = player.getItemInHand(msg.hand);
            SharpSoulBoltSpell spell = SniperScopeTracker.findSpell(staff);
            if (spell == null || !(staff.getItem() instanceof DarkWand wand)) {
                return;
            }
            long now = player.level().getGameTime();
            if (!SniperScopeTracker.canFire(player, now)) {
                return;
            }
            if (spell.isCoolingDown(player, staff)) {
                return;
            }
            Vec3 direction = msg.direction;
            if (!Double.isFinite(direction.x) || !Double.isFinite(direction.y) || !Double.isFinite(direction.z)
                    || direction.lengthSqr() < 1.0E-6D) {
                return;
            }
            staff.getOrCreateTag();
            SniperFireContext.put(player, direction.normalize());
            try {
                wand.MagicResults(staff, player.level(), player, spell);
            } finally {
                SniperFireContext.clear(player);
            }
            SniperScopeTracker.markFire(player, now);
        });
        context.setPacketHandled(true);
    }
}

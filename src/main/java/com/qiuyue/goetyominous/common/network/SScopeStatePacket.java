package com.qiuyue.goetyominous.common.network;

import com.qiuyue.goetyominous.common.scope.SniperScopeTracker;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SScopeStatePacket {

    private final boolean scoped;
    private final InteractionHand hand;

    public SScopeStatePacket(boolean scoped, InteractionHand hand) {
        this.scoped = scoped;
        this.hand = hand;
    }

    public static void encode(SScopeStatePacket msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.scoped);
        buf.writeEnum(msg.hand);
    }

    public static SScopeStatePacket decode(FriendlyByteBuf buf) {
        return new SScopeStatePacket(buf.readBoolean(), buf.readEnum(InteractionHand.class));
    }

    public static void handle(SScopeStatePacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null) {
                return;
            }
            if (msg.scoped) {
                if (!SniperScopeTracker.setScoped(player, msg.hand)) {
                    SniperScopeTracker.clear(player);
                }
            } else {
                SniperScopeTracker.clear(player);
            }
        });
        context.setPacketHandled(true);
    }
}

package com.qiuyue.goetyominous.common.network;

import com.qiuyue.goetyominous.client.RecoilClientHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.function.Supplier;

public class SRecoilPacket {

    private final float pitch;

    public SRecoilPacket(float pitch) {
        this.pitch = pitch;
    }

    public static void send(ServerPlayer player, float pitch) {
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SRecoilPacket(pitch));
    }

    public static void encode(SRecoilPacket msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.pitch);
    }

    public static SRecoilPacket decode(FriendlyByteBuf buf) {
        return new SRecoilPacket(buf.readFloat());
    }

    public static void handle(SRecoilPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            return;
        }
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> RecoilClientHandler.apply(msg.pitch)));
        context.setPacketHandled(true);
    }
}

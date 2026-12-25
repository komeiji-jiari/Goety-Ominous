package com.qiuyue.goetyominous.common.network;

import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class WarBoarStompPacket {
    private final int entityId;
    private final boolean pressing;

    public WarBoarStompPacket(int entityId, boolean pressing) {
        this.entityId = entityId;
        this.pressing = pressing;
    }

    public static void encode(WarBoarStompPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.entityId);
        buf.writeBoolean(msg.pressing);
    }

    public static WarBoarStompPacket decode(FriendlyByteBuf buf) {
        return new WarBoarStompPacket(buf.readInt(), buf.readBoolean());
    }

    public static void handle(WarBoarStompPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                Entity vehicle = player.getVehicle();
                if (vehicle instanceof WarBoar boar && vehicle.getId() == msg.entityId
                        && boar.getControllingPassenger() == player) {
                    boar.setRiderStompHeld(msg.pressing);
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}

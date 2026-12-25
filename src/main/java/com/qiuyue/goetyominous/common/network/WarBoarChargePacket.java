package com.qiuyue.goetyominous.common.network;

import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class WarBoarChargePacket {
    private final int entityId;

    public WarBoarChargePacket(int entityId) {
        this.entityId = entityId;
    }

    public static void encode(WarBoarChargePacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.entityId);
    }

    public static WarBoarChargePacket decode(FriendlyByteBuf buf) {
        return new WarBoarChargePacket(buf.readInt());
    }

    public static void handle(WarBoarChargePacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                Entity vehicle = player.getVehicle();
                if (vehicle instanceof WarBoar boar && vehicle.getId() == msg.entityId
                        && boar.getControllingPassenger() == player) {
                    boar.triggerRiderCharge();
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}

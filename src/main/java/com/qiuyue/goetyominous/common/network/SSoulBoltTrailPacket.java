package com.qiuyue.goetyominous.common.network;

import com.qiuyue.goetyominous.client.render.trail.SoulTrailClient;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SSoulBoltTrailPacket {

    private final int entityId;
    private final Vec3 from;
    private final Vec3 to;

    public SSoulBoltTrailPacket(int entityId, Vec3 from, Vec3 to) {
        this.entityId = entityId;
        this.from = from;
        this.to = to;
    }

    public int getEntityId() {
        return this.entityId;
    }

    public Vec3 getFrom() {
        return this.from;
    }

    public Vec3 getTo() {
        return this.to;
    }

    public static void encode(SSoulBoltTrailPacket msg, FriendlyByteBuf buf) {
        buf.writeVarInt(msg.entityId);
        buf.writeDouble(msg.from.x);
        buf.writeDouble(msg.from.y);
        buf.writeDouble(msg.from.z);
        buf.writeDouble(msg.to.x);
        buf.writeDouble(msg.to.y);
        buf.writeDouble(msg.to.z);
    }

    public static SSoulBoltTrailPacket decode(FriendlyByteBuf buf) {
        return new SSoulBoltTrailPacket(buf.readVarInt(),
                new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
                new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()));
    }

    public static void handle(SSoulBoltTrailPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            return;
        }
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> SoulTrailClient.handle(msg)));
        context.setPacketHandled(true);
    }
}

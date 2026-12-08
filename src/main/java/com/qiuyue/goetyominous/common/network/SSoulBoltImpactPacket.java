package com.qiuyue.goetyominous.common.network;

import com.qiuyue.goetyominous.client.render.impact.SoulImpactClient;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SSoulBoltImpactPacket {

    private final Vec3 position;
    private final Vec3 motion;
    private final Vec3 normal;
    private final float damage;
    private final int explosionRadius;
    private final long impactId;

    public SSoulBoltImpactPacket(Vec3 position, Vec3 motion, Vec3 normal, float damage, int explosionRadius, long impactId) {
        this.position = position;
        this.motion = motion;
        this.normal = normal;
        this.damage = damage;
        this.explosionRadius = explosionRadius;
        this.impactId = impactId;
    }

    public Vec3 getPosition() {
        return this.position;
    }

    public Vec3 getMotion() {
        return this.motion;
    }

    public Vec3 getNormal() {
        return this.normal;
    }

    public float getDamage() {
        return this.damage;
    }

    public int getExplosionRadius() {
        return this.explosionRadius;
    }

    public long getImpactId() {
        return this.impactId;
    }

    public static void encode(SSoulBoltImpactPacket msg, FriendlyByteBuf buf) {
        buf.writeDouble(msg.position.x);
        buf.writeDouble(msg.position.y);
        buf.writeDouble(msg.position.z);
        buf.writeDouble(msg.motion.x);
        buf.writeDouble(msg.motion.y);
        buf.writeDouble(msg.motion.z);
        buf.writeDouble(msg.normal.x);
        buf.writeDouble(msg.normal.y);
        buf.writeDouble(msg.normal.z);
        buf.writeFloat(msg.damage);
        buf.writeVarInt(msg.explosionRadius);
        buf.writeLong(msg.impactId);
    }

    public static SSoulBoltImpactPacket decode(FriendlyByteBuf buf) {
        return new SSoulBoltImpactPacket(
                new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
                new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
                new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble()),
                buf.readFloat(), buf.readVarInt(), buf.readLong());
    }

    public static void handle(SSoulBoltImpactPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            return;
        }
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> SoulImpactClient.handle(msg)));
        context.setPacketHandled(true);
    }
}

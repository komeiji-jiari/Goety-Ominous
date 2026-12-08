package com.qiuyue.goetyominous.client.render.trail;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.network.SSoulBoltTrailPacket;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT)
public final class SoulTrailClient {

    private static final int MAX_POINTS = 16;
    private static final int LINGER_TICKS = 12;
    private static final int IDLE_GRACE = 1;
    private static final double EPSILON = 1.0E-9D;
    private static final Map<Integer, Trail> TRAILS = new HashMap<>();

    public static void handle(SSoulBoltTrailPacket msg) {
        TRAILS.computeIfAbsent(msg.getEntityId(), id -> new Trail()).add(msg.getFrom(), msg.getTo());
    }

    public static Collection<Trail> getTrails() {
        return TRAILS.values();
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Iterator<Trail> iterator = TRAILS.values().iterator();
        while (iterator.hasNext()) {
            if (iterator.next().tickIdle()) {
                iterator.remove();
            }
        }
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        TRAILS.clear();
    }

    @SubscribeEvent
    public static void onClone(ClientPlayerNetworkEvent.Clone event) {
        TRAILS.clear();
    }

    public static final class Trail {

        private final List<Vec3> points = new ArrayList<>();
        private int idleTicks;
        private Vec3 lastFrom;
        private Vec3 lastTo;

        private void add(Vec3 from, Vec3 to) {
            if (this.lastFrom != null
                    && this.lastFrom.distanceToSqr(from) <= EPSILON
                    && this.lastTo.distanceToSqr(to) <= EPSILON) {
                this.idleTicks = 0;
                return;
            }
            this.lastFrom = from;
            this.lastTo = to;
            Vec3 last = this.points.isEmpty() ? null : this.points.get(this.points.size() - 1);
            if (last == null || last.distanceToSqr(from) > EPSILON) {
                this.points.add(from);
            }
            last = this.points.get(this.points.size() - 1);
            if (last.distanceToSqr(to) > EPSILON) {
                this.points.add(to);
            }
            while (this.points.size() > MAX_POINTS) {
                this.points.remove(0);
            }
            this.idleTicks = 0;
        }

        public List<Vec3> getPoints() {
            return this.points;
        }

        public boolean isActive() {
            return this.idleTicks <= IDLE_GRACE;
        }

        public float getFade() {
            if (this.idleTicks <= IDLE_GRACE) {
                return 1.0F;
            }
            return Math.max(0.0F, 1.0F - (float) (this.idleTicks - IDLE_GRACE) / LINGER_TICKS);
        }

        private boolean tickIdle() {
            this.idleTicks++;
            return this.idleTicks > LINGER_TICKS + IDLE_GRACE;
        }
    }

    private SoulTrailClient() {
    }
}

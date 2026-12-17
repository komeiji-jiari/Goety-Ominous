package com.qiuyue.goetyominous.common.entities.ai;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;

public final class JumpArcSolver {

    public record Params(double gravity, boolean inWater, EntityDimensions dimensions, int maxAirTicks) {
    }

    public record Arc(boolean crossed, Vec3 landing, double traveled, int arrivalTick, int blockedTick,
                      int waterTick) {
        public double missTo(Vec3 target) {
            double dx = this.landing.x - target.x;
            double dz = this.landing.z - target.z;
            return Math.sqrt(dx * dx + dz * dz);
        }
    }

    public record Solution(Vec3 velocity, Arc arc) {
    }

    public static final class WorldCache {
        private final Long2ObjectOpenHashMap<FluidState> fluids = new Long2ObjectOpenHashMap<>();
        private final Map<WaterKey, Boolean> water = new HashMap<>();
    }

    private record WaterKey(double x, double y, double z, double width, double height) {
    }

    private JumpArcSolver() {
    }

    private static Optional<Vec3> ideal(Vec3 origin, Vec3 target, float maxVelocity, int angle, double gravity) {
        Vec3 vec3_3 = target.subtract(origin);
        float f = (float) angle * (float) Math.PI / 180.0F;
        double d0 = Math.atan2(vec3_3.z, vec3_3.x);
        double d1 = vec3_3.x * vec3_3.x + vec3_3.z * vec3_3.z;
        double d2 = Math.sqrt(d1);
        double d3 = vec3_3.y;
        double d4 = gravity;
        double d5 = Math.sin(2.0F * f);
        double d6 = Math.pow(Math.cos(f), 2.0D);
        double d7 = Math.sin(f);
        double d8 = Math.cos(f);
        double d9 = Math.sin(d0);
        double d10 = Math.cos(d0);
        double d11 = d1 * d4 / (d2 * d5 - 2.0D * d3 * d6);
        if (d11 < 0.0D || Double.isNaN(d11)) {
            return Optional.empty();
        }
        double d12 = Math.sqrt(d11);
        if (d12 > (double) maxVelocity || Double.isNaN(d12)) {
            return Optional.empty();
        }
        double d13 = d12 * d8;
        double d14 = d12 * d7;
        return Optional.of(new Vec3(d13 * d10, d14, d13 * d9).scale(0.95F));
    }

    private static Arc simulate(Vec3 origin, Vec3 velocity, Vec3 target, Params params, Level level, Entity collider,
                                boolean checkCollision, BlockPos.MutableBlockPos cursor, @Nullable WorldCache cache) {
        double px = origin.x;
        double py = origin.y;
        double pz = origin.z;
        double vx = velocity.x;
        double vy = velocity.y;
        double vz = velocity.z;
        int waterTick = -1;
        boolean inWater = params.inWater();
        for (int tick = 0; tick < params.maxAirTicks(); tick++) {
            if (tick > 0) {
                boolean nowInWater = touchesWater(level, params.dimensions(), px, py, pz, cursor, cache);
                if (nowInWater && !inWater && waterTick < 0) {
                    waterTick = tick;
                }
                inWater = nowInWater;
            }
            boolean falling = vy <= 0.0D;
            double ox = px;
            double oy = py;
            double oz = pz;
            px = ox + vx;
            py = oy + vy;
            pz = oz + vz;
            if (checkCollision) {
                if (vy < 0.0D && oy >= target.y && py <= target.y) {
                    double t = (oy - target.y) / (oy - py);
                    Vec3 crossing = new Vec3(ox + vx * t, oy + vy * t, oz + vz * t);
                    Vec3 crossHit = sweepCollision(level, collider, params.dimensions(),
                            ox, oy, oz, vx * t, vy * t, vz * t);
                    if (crossHit != null) {
                        double cdx = crossHit.x - origin.x;
                        double cdz = crossHit.z - origin.z;
                        return new Arc(false, crossHit, Math.sqrt(cdx * cdx + cdz * cdz), tick + 1, tick, waterTick);
                    }
                    if (level.noCollision(collider, params.dimensions().makeBoundingBox(crossing))) {
                        return crossedArc(origin, crossing, tick, waterTick);
                    }
                }
                Vec3 hit = sweepCollision(level, collider, params.dimensions(), ox, oy, oz, vx, vy, vz);
                if (hit != null) {
                    double dx = hit.x - origin.x;
                    double dz = hit.z - origin.z;
                    return new Arc(false, hit, Math.sqrt(dx * dx + dz * dz), tick + 1, tick, waterTick);
                }
            } else if (vy < 0.0D && oy >= target.y && py <= target.y) {
                double t = (oy - target.y) / (oy - py);
                return crossedArc(origin, new Vec3(ox + vx * t, oy + vy * t, oz + vz * t), tick, waterTick);
            }
            if (inWater) {
                double f4 = 0.8D;
                double nvy = vy * 0.8D;
                if (falling && Math.abs(nvy - 0.005D) >= 0.003D
                        && Math.abs(nvy - params.gravity() / 16.0D) < 0.003D) {
                    nvy = -0.003D;
                } else {
                    nvy -= params.gravity() / 16.0D;
                }
                vx *= f4;
                vy = nvy;
                vz *= f4;
            } else {
                vy = vy - params.gravity();
            }
        }
        double dx = px - origin.x;
        double dz = pz - origin.z;
        return new Arc(false, new Vec3(px, py, pz), Math.sqrt(dx * dx + dz * dz), params.maxAirTicks(), -1, waterTick);
    }

    private static Vec3 sweepCollision(Level level, Entity collider, EntityDimensions dimensions,
                                       double x, double y, double z, double mx, double my, double mz) {
        Vec3 yHit = sweepAxis(level, collider, dimensions, x, y, z, 0.0D, my, 0.0D);
        if (yHit != null) {
            return yHit;
        }
        double afterY = y + my;
        if (Math.abs(mx) >= Math.abs(mz)) {
            Vec3 xHit = sweepAxis(level, collider, dimensions, x, afterY, z, mx, 0.0D, 0.0D);
            if (xHit != null) {
                return xHit;
            }
            return sweepAxis(level, collider, dimensions, x + mx, afterY, z, 0.0D, 0.0D, mz);
        }
        Vec3 zHit = sweepAxis(level, collider, dimensions, x, afterY, z, 0.0D, 0.0D, mz);
        if (zHit != null) {
            return zHit;
        }
        return sweepAxis(level, collider, dimensions, x, afterY, z + mz, mx, 0.0D, 0.0D);
    }

    private static Vec3 sweepAxis(Level level, Entity collider, EntityDimensions dimensions,
                                  double x, double y, double z, double dx, double dy, double dz) {
        double lengthSqr = dx * dx + dy * dy + dz * dz;
        if (lengthSqr < 1.0E-12D) {
            return null;
        }
        int steps = Math.max(1, (int) Math.ceil(Math.sqrt(lengthSqr) / 0.25D));
        for (int step = 1; step <= steps; step++) {
            double f = (double) step / (double) steps;
            Vec3 point = new Vec3(x + dx * f, y + dy * f, z + dz * f);
            if (!level.noCollision(collider, dimensions.makeBoundingBox(point))) {
                return point;
            }
        }
        return null;
    }

    private static Arc crossedArc(Vec3 origin, Vec3 landing, int tick, int waterTick) {
        double dx = landing.x - origin.x;
        double dz = landing.z - origin.z;
        return new Arc(true, landing, Math.sqrt(dx * dx + dz * dz), tick + 1, -1, waterTick);
    }

    public static boolean touchesWater(Level level, EntityDimensions dimensions, Vec3 pos) {
        return touchesWater(level, dimensions, pos, null);
    }

    public static boolean touchesWater(Level level, EntityDimensions dimensions, Vec3 pos, @Nullable WorldCache cache) {
        return touchesWater(level, dimensions, pos.x, pos.y, pos.z, new BlockPos.MutableBlockPos(), cache);
    }

    private static FluidState fluidState(Level level, BlockPos.MutableBlockPos cursor, @Nullable WorldCache cache) {
        if (cache == null) {
            return level.getFluidState(cursor);
        }
        long key = cursor.asLong();
        FluidState cached = cache.fluids.get(key);
        if (cached != null) {
            return cached;
        }
        FluidState fluid = level.getFluidState(cursor);
        cache.fluids.put(key, fluid);
        return fluid;
    }

    private static boolean touchesWater(Level level, EntityDimensions dimensions, double px, double py, double pz,
                                        BlockPos.MutableBlockPos cursor, @Nullable WorldCache cache) {
        WaterKey key = cache == null ? null : new WaterKey(px, py, pz, dimensions.width, dimensions.height);
        if (key != null) {
            Boolean cached = cache.water.get(key);
            if (cached != null) {
                return cached;
            }
        }
        boolean result = scanWater(level, dimensions, px, py, pz, cursor, cache);
        if (key != null) {
            cache.water.put(key, result);
        }
        return result;
    }

    private static boolean scanWater(Level level, EntityDimensions dimensions, double px, double py, double pz,
                                     BlockPos.MutableBlockPos cursor, @Nullable WorldCache cache) {
        double half = dimensions.width / 2.0D;
        double minX = px - half + 0.001D;
        double maxX = px + half - 0.001D;
        double minY = py + 0.001D;
        double maxY = py + dimensions.height - 0.001D;
        double minZ = pz - half + 0.001D;
        double maxZ = pz + half - 0.001D;
        int x0 = (int) Math.floor(minX);
        int x1 = (int) Math.ceil(maxX);
        int y0 = (int) Math.floor(minY);
        int y1 = (int) Math.ceil(maxY);
        int z0 = (int) Math.floor(minZ);
        int z1 = (int) Math.ceil(maxZ);
        boolean nearFluid = false;
        for (int x = x0; x < x1 && !nearFluid; x++) {
            for (int y = y0; y < y1 && !nearFluid; y++) {
                for (int z = z0; z < z1 && !nearFluid; z++) {
                    cursor.set(x, y, z);
                    nearFluid = !fluidState(level, cursor, cache).isEmpty();
                }
            }
        }
        if (!nearFluid) {
            return false;
        }
        for (int x = x0; x < x1; x++) {
            for (int y = y0; y < y1; y++) {
                for (int z = z0; z < z1; z++) {
                    cursor.set(x, y, z);
                    FluidState fluid = fluidState(level, cursor, cache);
                    if (!fluid.is(FluidTags.WATER)) {
                        continue;
                    }
                    double height = fluid.getHeight(level, cursor);
                    if (height > 0.0D && (double) y + height >= minY) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Optional<Solution> solveForAngle(Vec3 origin, Vec3 target, Params params, float maxVelocity,
                                                   int angle, Level level, Entity collider) {
        return solveForAngle(origin, target, params, maxVelocity, angle, level, collider, null);
    }

    public static Optional<Solution> solveForAngle(Vec3 origin, Vec3 target, Params params, float maxVelocity,
                                                   int angle, Level level, Entity collider, @Nullable WorldCache cache) {
        return solveDetailed(origin, target, params, maxVelocity, angle, level, collider,
                new BlockPos.MutableBlockPos(), cache);
    }

    private static Optional<Solution> solveDetailed(Vec3 origin, Vec3 target, Params params, float maxVelocity,
                                                    int angle, Level level, Entity collider, BlockPos.MutableBlockPos cursor,
                                                    @Nullable WorldCache cache) {
        Optional<Vec3> idealOpt = ideal(origin, target, maxVelocity, angle, params.gravity());
        if (idealOpt.isEmpty()) {
            return Optional.empty();
        }
        Vec3 ideal = idealOpt.get();
        boolean targetInWater = touchesWater(level, params.dimensions(), target.x, target.y, target.z, cursor, cache);
        double dx = target.x - origin.x;
        double dz = target.z - origin.z;
        double aim = Math.max(0.5D, Math.sqrt(dx * dx + dz * dz));
        double speed = ideal.length();
        if (speed < 1.0E-3D) {
            return Optional.empty();
        }
        double low = 1.0D;
        double high = Math.max(1.0D, (double) maxVelocity / speed);
        Arc lowArc = simulate(origin, ideal.scale(low), target, params, level, collider, false, cursor, cache);
        double lowDistance = lowArc.crossed() ? lowArc.traveled() : Double.NaN;
        if (!Double.isNaN(lowDistance) && lowDistance >= aim - 0.25D) {
            if (lowDistance > aim + 1.0D) {
                double over = low;
                double under = low;
                for (int i = 0; i < 7 && under > 0.02D; i++) {
                    under *= 0.5D;
                    Arc probeArc = simulate(origin, ideal.scale(under), target, params, level, collider, false, cursor, cache);
                    double probeDistance = probeArc.crossed() ? probeArc.traveled() : Double.NaN;
                    if (!Double.isNaN(probeDistance) && probeDistance >= aim - 0.25D && probeDistance <= aim + 1.0D) {
                        Vec3 vector = ideal.scale(under);
                        Arc arc = simulate(origin, vector, target, params, level, collider, true, cursor, cache);
                        return finish(vector, arc, target, targetInWater, level, collider, params);
                    }
                    if (Double.isNaN(probeDistance) || probeDistance < aim - 0.25D) {
                        return bisectSolve(origin, target, params, ideal, aim, under, over, level, collider,
                                targetInWater, cursor, cache);
                    }
                    over = under;
                }
                return Optional.empty();
            }
            Vec3 vector = ideal.scale(low);
            Arc arc = simulate(origin, vector, target, params, level, collider, true, cursor, cache);
            return finish(vector, arc, target, targetInWater, level, collider, params);
        }
        Arc highArc = simulate(origin, ideal.scale(high), target, params, level, collider, false, cursor, cache);
        double highDistance = highArc.crossed() ? highArc.traveled() : Double.NaN;
        if (Double.isNaN(highDistance)) {
            double found = Double.NaN;
            for (int i = 15; i >= 1; i--) {
                double probe = low + (high - low) * ((double) i / 16.0D);
                Arc probeArc = simulate(origin, ideal.scale(probe), target, params, level, collider, false, cursor, cache);
                if (probeArc.crossed() && probeArc.traveled() >= aim) {
                    found = probe;
                    break;
                }
            }
            if (Double.isNaN(found)) {
                return Optional.empty();
            }
            high = found;
        } else if (highDistance < aim) {
            return Optional.empty();
        }
        Vec3 vector = bisectVector(origin, target, params, ideal, aim, low, high, level, collider, cursor, cache);
        Arc arc = simulate(origin, vector, target, params, level, collider, true, cursor, cache);
        return finish(vector, arc, target, targetInWater, level, collider, params);
    }

    private static Vec3 bisectVector(Vec3 origin, Vec3 target, Params params, Vec3 ideal,
                                     double aim, double low, double high,
                                     Level level, Entity collider, BlockPos.MutableBlockPos cursor,
                                     @Nullable WorldCache cache) {
        for (int i = 0; i < 28 && high - low > 1.0E-4D; i++) {
            double mid = (low + high) * 0.5D;
            Arc arc = simulate(origin, ideal.scale(mid), target, params, level, collider, false, cursor, cache);
            double distance = arc.crossed() ? arc.traveled() : Double.NaN;
            if (Double.isNaN(distance) || distance < aim) {
                low = mid;
            } else {
                high = mid;
            }
        }
        return ideal.scale((low + high) * 0.5D);
    }

    private static Optional<Solution> finish(Vec3 vector, Arc arc, Vec3 target, boolean targetInWater,
                                             Level level, Entity collider, Params params) {
        if (!arc.crossed()) {
            return Optional.empty();
        }
        if (arc.missTo(target) > 2.0D) {
            return Optional.empty();
        }
        if (!targetInWater && arc.waterTick() >= 0) {
            return Optional.empty();
        }
        if (!targetInWater && !supported(level, collider, params.dimensions(), arc.landing())) {
            return Optional.empty();
        }
        return Optional.of(new Solution(vector, arc));
    }

    private static boolean supported(Level level, Entity collider, EntityDimensions dimensions, Vec3 landing) {
        return !level.noCollision(collider, dimensions.makeBoundingBox(landing.subtract(0.0D, 0.05D, 0.0D)));
    }

    private static Optional<Solution> bisectSolve(Vec3 origin, Vec3 target, Params params, Vec3 ideal,
                                                  double aim, double low, double high,
                                                  Level level, Entity collider, boolean targetInWater,
                                                  BlockPos.MutableBlockPos cursor, @Nullable WorldCache cache) {
        Vec3 vector = bisectVector(origin, target, params, ideal, aim, low, high, level, collider, cursor, cache);
        Arc arc = simulate(origin, vector, target, params, level, collider, true, cursor, cache);
        return finish(vector, arc, target, targetInWater, level, collider, params);
    }
}

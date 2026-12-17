package com.qiuyue.goetyominous.common.entities.ai;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.common.ForgeMod;

public final class JumpPursuitPlanner {

    private static final int RING_BEARINGS = 12;
    private static final double[] RING_FRACTIONS = {0.0D, 1.0D / 3.0D, 2.0D / 3.0D, 1.0D};
    private static final double[] ROUTE_RADII = {1.0D, 2.0D, 3.0D};
    private static final double[] CEILING_RADII = {3.0D, 6.0D, 9.0D};
    private static final int MAX_CANDIDATES = 160;
    private static final int SOLVE_BUDGET = 24;
    private static final int CLIMB_SOLVE_BUDGET = 64;
    private static final double ROUTE_MAX_RISE = 16.0D;
    private static final int ROUTE_CANDIDATES = 72;
    private static final int ROUTE_SOLVE_PER_NODE = 12;
    private static final int ROUTE_SOLVE_BUDGET = 48;
    private static final int ROUTE_FRONTIER = 8;
    private static final int PLAN_SIZE = 8;
    private static final int LOOKAHEAD = 6;
    private static final int LOOKAHEAD_ANGLES = 3;
    private static final int LOOKAHEAD_BUDGET = LOOKAHEAD * LOOKAHEAD_ANGLES * 3;
    private static final int REJECT_SAME_POS = 0;
    private static final int REJECT_RISE = 1;
    private static final int REJECT_PLANAR = 2;
    private static final int REJECT_LAUNCH = 3;
    private static final int REJECT_SIGHT = 4;

    public static final class Profile {
        private final float maxVelocity;
        private final int maxAirTicks;
        private final int requiredAirAbove;
        private final List<Integer> flatAngles;
        private final List<Integer> climbAngles;
        private final List<Integer> steepAngles;
        private final List<Integer> clearanceSteepAngles;
        private final List<Integer> flatClearanceAngles;
        private final List<Integer> climbClearanceAngles;
        private final float minHop;
        private final float maxHop;
        private final double snapRange;
        private final double minPlanarDistance;

        public Profile(float maxVelocity, int maxAirTicks, int requiredAirAbove,
                       List<Integer> flatAngles, List<Integer> climbAngles,
                       List<Integer> steepAngles, List<Integer> clearanceSteepAngles,
                       float minHop, float maxHop, double snapRange, double minPlanarDistance) {
            this.maxVelocity = maxVelocity;
            this.maxAirTicks = maxAirTicks;
            this.requiredAirAbove = requiredAirAbove;
            this.flatAngles = flatAngles;
            this.climbAngles = climbAngles;
            this.steepAngles = steepAngles;
            this.clearanceSteepAngles = clearanceSteepAngles;
            this.flatClearanceAngles = mergeAngles(flatAngles, clearanceSteepAngles);
            this.climbClearanceAngles = mergeAngles(climbAngles, clearanceSteepAngles);
            this.minHop = minHop;
            this.maxHop = maxHop;
            this.snapRange = snapRange;
            this.minPlanarDistance = minPlanarDistance;
        }

        private static List<Integer> mergeAngles(List<Integer> primary, List<Integer> fallback) {
            List<Integer> merged = new ArrayList<>(primary);
            for (int angle : fallback) {
                if (!merged.contains(angle)) {
                    merged.add(angle);
                }
            }
            return List.copyOf(merged);
        }

        public List<Integer> angles(boolean clearance, double rise) {
            if (rise > 6.0D) {
                return clearance ? this.clearanceSteepAngles : this.steepAngles;
            }
            if (rise > 2.0D) {
                return clearance ? this.climbClearanceAngles : this.climbAngles;
            }
            return clearance ? this.flatClearanceAngles : this.flatAngles;
        }

        public float maxVelocity() {
            return this.maxVelocity;
        }

        public int maxAirTicks() {
            return this.maxAirTicks;
        }

        public int requiredAirAbove() {
            return this.requiredAirAbove;
        }

        public float minHop() {
            return this.minHop;
        }

        public float maxHop() {
            return this.maxHop;
        }

        public double snapRange() {
            return this.snapRange;
        }

        public double minPlanarDistance() {
            return this.minPlanarDistance;
        }
    }

    public enum Mode {
        PURSUE,
        CLIMB,
        DESCEND,
        VAULT,
        FOLLOW,
        RETREAT,
        STAGE
    }

    public record Request(Mode mode, Vec3 aim, Vec3 aimVelocity,
                          double minRise, double maxRise,
                          boolean ignoreSight, boolean clearance,
                          float sectorBiasDeg, double ringMin, double ringMax,
                          double minProgress, int maxCandidates) {
    }

    public record Landing(BlockPos pos, double effectiveScore) {
    }

    public record Plan(List<Landing> landings) {
    }

    public record Route(List<Landing> hops) {
    }

    private static final class RouteNode {
        private final BlockPos pos;
        private final Vec3 from;
        @Nullable
        private final RouteNode parent;
        @Nullable
        private final Landing landing;
        private final double score;

        private RouteNode(BlockPos pos, Vec3 from, @Nullable RouteNode parent, @Nullable Landing landing, double score) {
            this.pos = pos;
            this.from = from;
            this.parent = parent;
            this.landing = landing;
            this.score = score;
        }
    }

    private JumpPursuitPlanner() {
    }

    public static boolean climbReachable(Mob mob, Profile profile, Vec3 origin, Request request, int budget) {
        Level level = mob.level();
        int cap = Math.max(1, Math.min(MAX_CANDIDATES, request.maxCandidates()));
        LinkedHashSet<BlockPos> positions = collectPositions(mob, profile, origin, request, cap);
        Vec3 aim = request.aim();
        List<BlockPos> filtered = new ArrayList<>();
        for (BlockPos pos : positions) {
            if (acceptReason(mob, profile, request, origin, pos) < 0) {
                filtered.add(pos);
            }
        }
        filtered = sortCandidates(request, origin, aim, filtered);
        double gravity = mob.getAttributeValue(ForgeMod.ENTITY_GRAVITY.get());
        EntityDimensions dimensions = mob.getDimensions(Pose.STANDING);
        JumpArcSolver.WorldCache world = new JumpArcSolver.WorldCache();
        JumpArcSolver.Params params = new JumpArcSolver.Params(gravity,
                JumpArcSolver.touchesWater(level, dimensions, origin, world),
                dimensions, profile.maxAirTicks());
        int solved = 0;
        double current = request.minProgress() > 0.0D ? currentScore(origin, aim, request.mode()) : Double.NEGATIVE_INFINITY;
        boolean aimInWater = isDeepWater(level, BlockPos.containing(aim));
        Vec3 originEye = origin.add(0.0D, mob.getEyeHeight(), 0.0D);
        for (BlockPos pos : filtered) {
            if (solved >= budget) {
                break;
            }
            Vec3 target = Vec3.atBottomCenterOf(pos);
            boolean ok = false;
            for (int angle : profile.angles(request.clearance(), target.y - origin.y)) {
                if (solved >= budget) {
                    break;
                }
                ++solved;
                if (JumpArcSolver.solveForAngle(origin, target, params, profile.maxVelocity(),
                        angle, level, mob, world).isPresent()) {
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                continue;
            }
            if (request.minProgress() > 0.0D) {
                boolean los = hasSight(mob, originEye, pos.getCenter())
                        || hasSight(mob, originEye, pos.above(profile.requiredAirAbove()).getCenter());
                if (score(mob, request, origin, aim, pos, aimInWater, los) > current - request.minProgress()) {
                    continue;
                }
            }
            return true;
        }
        return false;
    }

    private static LinkedHashSet<BlockPos> collectPositions(Mob mob, Profile profile, Vec3 origin, Request request,
                                                            int cap) {
        Vec3 aim = request.aim();
        LinkedHashSet<BlockPos> positions = new LinkedHashSet<>();
        if (request.mode() == Mode.CLIMB) {
            int latticeLimit = Math.min(cap, Math.max(1, cap / 2));
            addClimbOriginLattice(mob, profile, origin, aim, positions, latticeLimit);
            collectClimbColumns(mob, profile, origin, aim, request, positions,
                    Math.min(cap, latticeLimit + Math.max(1, cap / 3)));
        }
        addRings(mob, profile, origin, aim, request, positions, cap);
        addBeams(mob, profile, origin, aim, request, positions, cap);
        if (aim.y > origin.y + 2.0D
                && (request.mode() == Mode.VAULT || request.mode() == Mode.PURSUE)) {
            for (int b = 0; b < 8 && positions.size() < cap; b++) {
                float yaw = request.sectorBiasDeg() + b * (360.0F / 8);
                Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
                for (double radius : CEILING_RADII) {
                    if (positions.size() >= cap) {
                        break;
                    }
                    addColumnSurfaces(mob, profile, origin.x + dir.x * radius, origin.z + dir.z * radius,
                            origin.y - 2.0D, origin.y + 12.0D, positions, cap);
                }
            }
        }
        return positions;
    }

    public static Plan plan(Mob mob, Profile profile, Request request) {
        Vec3 origin = mob.position();
        Vec3 aim = request.aim();
        int cap = Math.max(1, Math.min(MAX_CANDIDATES, request.maxCandidates()));
        LinkedHashSet<BlockPos> positions = collectPositions(mob, profile, origin, request, cap);
        List<BlockPos> filtered = new ArrayList<>();
        for (BlockPos pos : positions) {
            if (acceptReason(mob, profile, request, origin, pos) < 0) {
                filtered.add(pos);
            }
        }
        filtered = sortCandidates(request, origin, aim, filtered);
        double current = request.minProgress() > 0.0D ? currentScore(origin, aim, request.mode()) : Double.NEGATIVE_INFINITY;
        Level level = mob.level();
        boolean aimInWater = isDeepWater(level, BlockPos.containing(aim));
        double gravity = mob.getAttributeValue(ForgeMod.ENTITY_GRAVITY.get());
        EntityDimensions dimensions = mob.getDimensions(Pose.STANDING);
        JumpArcSolver.WorldCache world = new JumpArcSolver.WorldCache();
        JumpArcSolver.Params params = new JumpArcSolver.Params(gravity,
                JumpArcSolver.touchesWater(level, dimensions, origin, world),
                dimensions, profile.maxAirTicks());
        List<Landing> landings = new ArrayList<>();
        int[] solved = new int[1];
        int[] lookaheadSolved = new int[1];
        int budget = request.mode() == Mode.CLIMB ? CLIMB_SOLVE_BUDGET : SOLVE_BUDGET;
        Vec3 originEye = origin.add(0.0D, mob.getEyeHeight(), 0.0D);
        for (BlockPos pos : filtered) {
            if (solved[0] >= budget) {
                break;
            }
            Vec3 target = Vec3.atBottomCenterOf(pos);
            Optional<JumpArcSolver.Solution> solution = Optional.empty();
            for (int angle : profile.angles(request.clearance(), target.y - origin.y)) {
                if (solved[0] >= budget) {
                    break;
                }
                ++solved[0];
                solution = JumpArcSolver.solveForAngle(origin, target, params, profile.maxVelocity(), angle, level, mob, world);
                if (solution.isPresent()) {
                    break;
                }
            }
            if (solution.isEmpty()) {
                continue;
            }
            boolean los = hasSight(mob, originEye, pos.getCenter())
                    || hasSight(mob, originEye, pos.above(profile.requiredAirAbove()).getCenter());
            double score = score(mob, request, origin, aim, pos, aimInWater, los);
            if (request.minProgress() > 0.0D && score > current - request.minProgress()) {
                continue;
            }
            boolean lookahead = request.mode() != Mode.FOLLOW && request.mode() != Mode.RETREAT
                    && landings.size() < LOOKAHEAD;
            landings.add(buildLanding(mob, profile, request, aim, level, gravity, dimensions,
                    pos, solution.get(), score, lookahead, world, lookaheadSolved, LOOKAHEAD_BUDGET));
        }
        landings.sort(Comparator.comparingDouble(Landing::effectiveScore));
        List<Landing> top = landings.size() > PLAN_SIZE ? new ArrayList<>(landings.subList(0, PLAN_SIZE)) : landings;
        return new Plan(top);
    }

    public static Route planRoute(Mob mob, Profile profile, Vec3 aim, boolean clearance, int maxHops) {
        return planRoute(mob, profile, aim, clearance, maxHops, false);
    }

    public static Route planRoute(Mob mob, Profile profile, Vec3 aim, boolean clearance, int maxHops, boolean allowPartial) {
        return planRoute(mob, profile, mob.position(), aim, clearance, maxHops, allowPartial);
    }

    public static Route planRoute(Mob mob, Profile profile, Vec3 origin, Vec3 aim, boolean clearance, int maxHops, boolean allowPartial) {
        Level level = mob.level();
        boolean aimInWater = isDeepWater(level, BlockPos.containing(aim));
        double gravity = mob.getAttributeValue(ForgeMod.ENTITY_GRAVITY.get());
        EntityDimensions dimensions = mob.getDimensions(Pose.STANDING);
        JumpArcSolver.WorldCache world = new JumpArcSolver.WorldCache();
        LinkedHashSet<Long> visited = new LinkedHashSet<>();
        visited.add(BlockPos.containing(origin).asLong());
        List<RouteNode> frontier = new ArrayList<>();
        frontier.add(new RouteNode(BlockPos.containing(origin), origin, null, null, 0.0D));
        int solved = 0;
        RouteNode bestOpen = null;
        for (int depth = 1; depth <= maxHops && !frontier.isEmpty() && solved < ROUTE_SOLVE_BUDGET; depth++) {
            List<RouteNode> next = new ArrayList<>();
            RouteNode bestGoal = null;
            for (RouteNode node : frontier) {
                if (solved >= ROUTE_SOLVE_BUDGET) {
                    break;
                }
                boolean inWater = JumpArcSolver.touchesWater(level, dimensions, node.from, world);
                JumpArcSolver.Params params = new JumpArcSolver.Params(gravity, inWater, dimensions, profile.maxAirTicks());
                LinkedHashSet<BlockPos> raw = new LinkedHashSet<>();
                collectRouteCandidates(mob, profile, node.from, aim, raw);
                List<BlockPos> feasible = new ArrayList<>();
                for (BlockPos pos : raw) {
                    if (routeAccept(mob, profile, node.from, pos, aimInWater)) {
                        feasible.add(pos);
                    }
                }
                Map<BlockPos, Double> stepCosts = new LinkedHashMap<>();
                for (BlockPos pos : feasible) {
                    stepCosts.put(pos, routeScore(pos, aim));
                }
                feasible.sort((a, b) -> {
                    int compared = Double.compare(stepCosts.get(a), stepCosts.get(b));
                    return compared != 0 ? compared : Long.compare(a.asLong(), b.asLong());
                });
                feasible = interleaveLayers(feasible);
                int tried = 0;
                for (BlockPos pos : feasible) {
                    if (solved >= ROUTE_SOLVE_BUDGET || tried >= ROUTE_SOLVE_PER_NODE) {
                        break;
                    }
                    Vec3 target = Vec3.atBottomCenterOf(pos);
                    Optional<JumpArcSolver.Solution> solution = Optional.empty();
                    for (int angle : profile.angles(clearance, target.y - node.from.y)) {
                        if (solved >= ROUTE_SOLVE_BUDGET || tried >= ROUTE_SOLVE_PER_NODE) {
                            break;
                        }
                        ++tried;
                        ++solved;
                        solution = JumpArcSolver.solveForAngle(node.from, target, params, profile.maxVelocity(), angle, level, mob, world);
                        if (solution.isPresent()) {
                            break;
                        }
                    }
                    if (solution.isEmpty()) {
                        continue;
                    }
                    double score = routeScore(pos, aim);
                    double ax = pos.getX() + 0.5D - aim.x;
                    double ay = pos.getY() - aim.y;
                    double az = pos.getZ() + 0.5D - aim.z;
                    double sightPlanar = Math.sqrt(ax * ax + az * az);
                    boolean sight = sightPlanar <= 13.0D && Math.abs(ay) <= 3.0D && routeHasSight(mob, pos, aim);
                    Landing landing = new Landing(pos, score);
                    RouteNode child = new RouteNode(pos, target, node, landing, score);
                    if (Math.sqrt(ax * ax + ay * ay + az * az) <= 3.5D || sight) {
                        if (bestGoal == null || score < bestGoal.score) {
                            bestGoal = child;
                        }
                        continue;
                    }
                    if (allowPartial && (bestOpen == null || score < bestOpen.score)) {
                        bestOpen = child;
                    }
                    if (depth < maxHops && visited.add(pos.asLong())) {
                        next.add(child);
                    }
                }
            }
            if (bestGoal != null) {
                return new Route(routeHops(bestGoal));
            }
            next.sort((a, b) -> Double.compare(a.score, b.score));
            if (next.size() > ROUTE_FRONTIER) {
                next = new ArrayList<>(next.subList(0, ROUTE_FRONTIER));
            }
            frontier = next;
        }
        if (allowPartial && bestOpen != null) {
            double originScore = routeScore(BlockPos.containing(origin), aim);
            if (bestOpen.score < originScore - 1.0D) {
                return new Route(routeHops(bestOpen));
            }
        }
        return new Route(List.of());
    }

    private static List<BlockPos> sortCandidates(Request request, Vec3 origin, Vec3 aim, List<BlockPos> filtered) {
        Map<BlockPos, Double> costs = new LinkedHashMap<>();
        for (BlockPos pos : filtered) {
            double cost = request.mode() == Mode.CLIMB
                    ? climbCost(origin, pos)
                    : cheap(origin, request, pos, aim);
            costs.put(pos, cost);
        }
        filtered.sort((a, b) -> {
            int compared = Double.compare(costs.get(a), costs.get(b));
            return compared != 0 ? compared : Long.compare(a.asLong(), b.asLong());
        });
        return request.mode() == Mode.CLIMB ? interleaveLayers(filtered) : filtered;
    }

    private static List<BlockPos> interleaveLayers(List<BlockPos> sorted) {
        Map<Integer, List<BlockPos>> layers = new LinkedHashMap<>();
        for (BlockPos pos : sorted) {
            layers.computeIfAbsent(pos.getY(), k -> new ArrayList<>()).add(pos);
        }
        if (layers.size() <= 1) {
            return sorted;
        }
        List<List<BlockPos>> groups = new ArrayList<>(layers.values());
        List<BlockPos> out = new ArrayList<>(sorted.size());
        for (int i = 0; out.size() < sorted.size(); i++) {
            boolean any = false;
            for (List<BlockPos> group : groups) {
                if (i < group.size()) {
                    out.add(group.get(i));
                    any = true;
                }
            }
            if (!any) {
                break;
            }
        }
        return out;
    }

    private static List<Landing> routeHops(RouteNode goal) {
        List<Landing> hops = new ArrayList<>();
        for (RouteNode node = goal; node != null; node = node.parent) {
            if (node.landing != null) {
                hops.add(node.landing);
            }
        }
        Collections.reverse(hops);
        return hops;
    }

    private static void collectRouteCandidates(Mob mob, Profile profile, Vec3 center, Vec3 aim,
                                               LinkedHashSet<BlockPos> out) {
        double aimX = Math.floor(aim.x);
        double aimZ = Math.floor(aim.z);
        for (int dx = -6; dx <= 6 && out.size() < ROUTE_CANDIDATES; dx += 3) {
            for (int dz = -6; dz <= 6 && out.size() < ROUTE_CANDIDATES; dz += 3) {
                addColumnSurfaces(mob, profile, aimX + dx + 0.5D, aimZ + dz + 0.5D,
                        aim.y - profile.snapRange(), aim.y + profile.snapRange(), out, ROUTE_CANDIDATES);
            }
        }
        double lo = Math.max(3.0D, (double) profile.minHop() * 0.5D);
        double hi = profile.maxHop();
        double top = center.y + profile.snapRange();
        double bottom = center.y - profile.snapRange();
        for (int b = 0; b < RING_BEARINGS && out.size() < ROUTE_CANDIDATES; b++) {
            float yaw = b * (360.0F / RING_BEARINGS);
            Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
            for (double radius : ROUTE_RADII) {
                Vec3 column = center.add(dir.scale(radius));
                addColumnSurfaces(mob, profile, column.x, column.z, bottom, top, out, ROUTE_CANDIDATES);
            }
            for (double fraction : RING_FRACTIONS) {
                if (out.size() >= ROUTE_CANDIDATES) {
                    return;
                }
                Vec3 column = center.add(dir.scale(lo + (hi - lo) * fraction));
                addColumnSurfaces(mob, profile, column.x, column.z, bottom, top, out, ROUTE_CANDIDATES);
            }
        }
    }

    private static boolean routeAccept(Mob mob, Profile profile, Vec3 from, BlockPos pos, boolean aimInWater) {
        if (pos.equals(BlockPos.containing(from))) {
            return false;
        }
        double rise = pos.getY() - from.y;
        if (rise < -24.0D || rise > ROUTE_MAX_RISE) {
            return false;
        }
        double dx = pos.getX() + 0.5D - from.x;
        double dz = pos.getZ() + 0.5D - from.z;
        double planar = Math.sqrt(dx * dx + dz * dz);
        if (planar < 0.5D || planar > (double) profile.maxHop() + 3.0D) {
            return false;
        }
        Level level = mob.level();
        if (!aimInWater && isDeepWater(level, pos)) {
            return false;
        }
        return launchSpaceClear(mob, pos);
    }

    private static double routeScore(BlockPos pos, Vec3 aim) {
        return forwardScore(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, aim);
    }

    private static double forwardScore(double x, double y, double z, Vec3 aim) {
        return forwardScore(x, y, z, aim, 1.5D);
    }

    private static double forwardScore(double x, double y, double z, Vec3 aim, double heightWeight) {
        double dx = x - aim.x;
        double dz = z - aim.z;
        return Math.sqrt(dx * dx + dz * dz) + Math.max(0.0D, aim.y - y) * heightWeight;
    }

    private static boolean routeHasSight(Mob mob, BlockPos pos, Vec3 target) {
        Vec3 eye = new Vec3(pos.getX() + 0.5D, pos.getY() + mob.getEyeHeight(), pos.getZ() + 0.5D);
        return hasSight(mob, eye, target);
    }

    public static Vec3 lead(@Nullable LivingEntity target, double ticks, double maxTicks) {
        if (target == null) {
            return Vec3.ZERO;
        }
        double time = Mth.clamp(ticks, 0.0D, maxTicks);
        Vec3 velocity = target.getDeltaMovement();
        double horizontal = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
        double scale = horizontal > 0.6D ? 0.6D / horizontal : 1.0D;
        double y = target.onGround() ? 0.0D : Mth.clamp(velocity.y, -0.6D, 0.6D);
        return target.position().add(velocity.x * scale * time, y * time, velocity.z * scale * time);
    }

    public static boolean launchClear(Mob mob) {
        return launchClear(mob, mob.position(), mob.blockPosition());
    }

    public static boolean launchClear(Mob mob, Vec3 point) {
        return launchClear(mob, point, BlockPos.containing(point));
    }

    private static boolean launchClear(Mob mob, Vec3 point, BlockPos pos) {
        if (!standingFits(mob, point)) {
            return false;
        }
        return launchSpaceClear(mob, pos);
    }

    public static boolean launchSpaceClear(Mob mob, BlockPos pos) {
        Level level = mob.level();
        if (level.getBlockState(pos).is(Blocks.HONEY_BLOCK)) {
            return false;
        }
        return shaftClear(level, pos, Mth.ceil(mob.getBbHeight()));
    }

    private static boolean shaftClear(Level level, BlockPos pos, int top) {
        for (int i = top; i <= top + 1; i++) {
            BlockPos above = pos.relative(Direction.UP, i);
            if (!level.getBlockState(above).isAir()
                    && !level.getFluidState(above).is(FluidTags.WATER)) {
                return false;
            }
        }
        return true;
    }

    public static boolean standingFits(Mob mob, Vec3 center) {
        return mob.level().noCollision(mob, mob.getDimensions(Pose.STANDING).makeBoundingBox(center));
    }

    public static boolean unsafeFoot(Mob mob, Level level, BlockPos feet) {
        return unsafeFoot(mob, level, feet, level.getBlockState(feet.below()));
    }

    private static boolean unsafeFoot(Mob mob, Level level, BlockPos feet, BlockState support) {
        return mob.getType().isBlockDangerous(support)
                || mob.getType().isBlockDangerous(level.getBlockState(feet))
                || level.getFluidState(feet).is(FluidTags.LAVA);
    }

    public static boolean isShallowWater(Level level, BlockPos feet) {
        FluidState fluid = level.getFluidState(feet);
        if (!fluid.is(FluidTags.WATER)) {
            return false;
        }
        BlockPos below = feet.below();
        BlockState support = level.getBlockState(below);
        if (support.getCollisionShape(level, below).isEmpty()) {
            return false;
        }
        BlockPos above = feet.above();
        FluidState aboveFluid = level.getFluidState(above);
        return !aboveFluid.is(FluidTags.WATER) || aboveFluid.getHeight(level, above) <= 0.0D;
    }

    public static boolean isDeepWater(Level level, BlockPos feet) {
        return level.getFluidState(feet).is(FluidTags.WATER) && !isShallowWater(level, feet);
    }

    public static Optional<Vec3> solveLive(Mob mob, Profile profile, BlockPos landing, boolean clearance) {
        Vec3 target = Vec3.atBottomCenterOf(landing);
        JumpArcSolver.Params params = params(mob, profile);
        for (int angle : profile.angles(clearance, target.y - mob.getY())) {
            Optional<JumpArcSolver.Solution> solution = JumpArcSolver.solveForAngle(
                    mob.position(), target, params, profile.maxVelocity(), angle, mob.level(), mob);
            if (solution.isPresent()) {
                return Optional.of(solution.get().velocity());
            }
        }
        return Optional.empty();
    }

    private static JumpArcSolver.Params params(Mob mob, Profile profile) {
        double gravity = mob.getAttributeValue(ForgeMod.ENTITY_GRAVITY.get());
        EntityDimensions dimensions = mob.getDimensions(Pose.STANDING);
        return new JumpArcSolver.Params(gravity,
                JumpArcSolver.touchesWater(mob.level(), dimensions, mob.position()),
                dimensions, profile.maxAirTicks());
    }

    private static void addRings(Mob mob, Profile profile, Vec3 origin, Vec3 aim, Request request,
                                 LinkedHashSet<BlockPos> out, int cap) {
        double lo = request.ringMin();
        double hi = request.ringMax();
        if (hi < lo) {
            double swap = lo;
            lo = hi;
            hi = swap;
        }
        if (request.mode() == Mode.CLIMB) {
            addRing(mob, profile, out, cap, origin, lo, hi, request.sectorBiasDeg(), RING_BEARINGS);
        } else if (request.mode() == Mode.STAGE) {
            addRing(mob, profile, out, cap, origin, lo, hi, request.sectorBiasDeg(), 24);
        } else if (request.mode() == Mode.DESCEND) {
            addRing(mob, profile, out, cap, aim, lo, hi, request.sectorBiasDeg(), RING_BEARINGS);
            addRing(mob, profile, out, cap, origin, 5.0D, 12.0D, request.sectorBiasDeg() + 15.0F, RING_BEARINGS);
        } else {
            addRing(mob, profile, out, cap, aim, lo, hi, request.sectorBiasDeg(), RING_BEARINGS);
        }
    }

    private static void addRing(Mob mob, Profile profile, LinkedHashSet<BlockPos> out, int cap,
                                Vec3 center, double lo, double hi, float bias, int bearings) {
        double minY = center.y - profile.snapRange();
        double maxY = center.y + profile.snapRange();
        for (int b = 0; b < bearings; b++) {
            if (out.size() >= cap) {
                return;
            }
            float yaw = bias + b * (360.0F / bearings);
            Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
            for (double fraction : RING_FRACTIONS) {
                if (out.size() >= cap) {
                    return;
                }
                double scale = lo + (hi - lo) * fraction;
                addColumnSurfaces(mob, profile, center.x + dir.x * scale, center.z + dir.z * scale,
                        minY, maxY, out, cap);
            }
        }
    }

    private static void addBeams(Mob mob, Profile profile, Vec3 origin, Vec3 aim, Request request,
                                 LinkedHashSet<BlockPos> out, int cap) {
        Vec3 flat = new Vec3(aim.x - origin.x, 0.0D, aim.z - origin.z);
        Vec3 dir = flat.lengthSqr() < 1.0E-4D
                ? Vec3.directionFromRotation(0.0F, request.sectorBiasDeg()) : flat.normalize();
        Vec3 side = new Vec3(-dir.z, 0.0D, dir.x);
        double min = Math.max(3.0D, (double) profile.minHop() * 0.5D);
        double max = profile.maxHop();
        double minY = origin.y - profile.snapRange();
        double maxY = origin.y + profile.snapRange();
        for (int i = 0; i < 6; i++) {
            if (out.size() >= cap) {
                return;
            }
            double distance = min + (max - min) * (i / 5.0D);
            double fx = origin.x + dir.x * distance;
            double fz = origin.z + dir.z * distance;
            double sx = side.x * (distance * 0.35D);
            double sz = side.z * (distance * 0.35D);
            addColumnSurfaces(mob, profile, fx, fz, minY, maxY, out, cap);
            addColumnSurfaces(mob, profile, fx + sx, fz + sz, minY, maxY, out, cap);
            addColumnSurfaces(mob, profile, fx - sx, fz - sz, minY, maxY, out, cap);
        }
    }

    private static void addColumnSurfaces(Mob mob, Profile profile, double x, double z, double minY, double maxY,
                                          LinkedHashSet<BlockPos> out, int limit) {
        if (out.size() >= limit) {
            return;
        }
        Level level = mob.level();
        int bx = Mth.floor(x);
        int bz = Mth.floor(z);
        int from = Mth.floor(minY);
        int to = Mth.floor(maxY);
        for (int fy = from; fy <= to && out.size() < limit; fy++) {
            BlockPos feet = new BlockPos(bx, fy, bz);
            BlockPos below = feet.below();
            BlockState support = level.getBlockState(below);
            VoxelShape supportShape = support.getCollisionShape(level, below);
            if (supportShape.isEmpty() || supportShape.max(Direction.Axis.Y) < 0.999D
                    || supportShape.max(Direction.Axis.Y) > 1.001D) {
                continue;
            }
            if (unsafeFoot(mob, level, feet, support)) {
                continue;
            }
            if (!standingFits(mob, Vec3.atBottomCenterOf(feet))) {
                continue;
            }
            out.add(feet);
        }
    }

    private static double maxJumpRise(Mob mob, Profile profile) {
        double gravity = mob.getAttributeValue(ForgeMod.ENTITY_GRAVITY.get());
        if (gravity <= 1.0E-4D) {
            return 0.0D;
        }
        double velocity = profile.maxVelocity();
        return velocity * velocity / (2.0D * gravity);
    }

    private static void addClimbOriginLattice(Mob mob, Profile profile, Vec3 origin, Vec3 aim,
                                              LinkedHashSet<BlockPos> positions, int limit) {
        double reach = (double) profile.maxHop() + 1.5D;
        double low = origin.y + 0.5D;
        double riseCap = origin.y + maxJumpRise(mob, profile);
        double top = Math.min(Math.max(origin.y, aim.y) + 3.0D, riseCap + 1.0D);
        int baseX = Mth.floor(origin.x);
        int baseZ = Mth.floor(origin.z);
        int radius = Mth.ceil(reach);
        for (int r = 1; r <= radius && positions.size() < limit; r++) {
            for (int dx = -r; dx <= r && positions.size() < limit; dx++) {
                for (int dz = -r; dz <= r && positions.size() < limit; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) != r) {
                        continue;
                    }
                    if ((double) (dx * dx + dz * dz) > reach * reach) {
                        continue;
                    }
                    addColumnSurfaces(mob, profile, baseX + dx + 0.5D, baseZ + dz + 0.5D, low, top, positions, limit);
                }
            }
        }
    }

    private static void collectClimbColumns(Mob mob, Profile profile, Vec3 origin, Vec3 aim, Request request,
                                            LinkedHashSet<BlockPos> positions, int cap) {
        double lo = Math.min(request.ringMin(), request.ringMax());
        double hi = Math.max(request.ringMin(), request.ringMax());
        double low = origin.y + 0.5D;
        double riseCap = origin.y + maxJumpRise(mob, profile);
        double top = Math.min(Math.max(origin.y, aim.y) + 3.0D, riseCap + 1.0D);
        double ceilingTop = Math.min(Math.max(origin.y + 12.0D, aim.y + 2.0D), riseCap + 2.0D);
        int aimX = Mth.floor(aim.x);
        int aimZ = Mth.floor(aim.z);
        for (int r = 0; r <= 6 && positions.size() < cap; r++) {
            for (int dx = -r; dx <= r && positions.size() < cap; dx++) {
                for (int dz = -r; dz <= r && positions.size() < cap; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) != r || dx * dx + dz * dz > 36) {
                        continue;
                    }
                    addColumnSurfaces(mob, profile, aimX + dx + 0.5D, aimZ + dz + 0.5D, low, top, positions, cap);
                }
            }
        }
        for (int b = 0; b < RING_BEARINGS && positions.size() < cap; b++) {
            float yaw = request.sectorBiasDeg() + b * (360.0F / RING_BEARINGS);
            Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
            for (double fraction : RING_FRACTIONS) {
                if (positions.size() >= cap) {
                    break;
                }
                Vec3 column = aim.add(dir.scale(lo + (hi - lo) * fraction));
                addColumnSurfaces(mob, profile, column.x, column.z, low, top, positions, cap);
            }
        }
        Vec3 flat = new Vec3(aim.x - origin.x, 0.0D, aim.z - origin.z);
        double length = flat.length();
        if (length > 1.0D) {
            int steps = Mth.clamp((int) Math.ceil(length / 2.0D), 1, 8);
            for (int i = 1; i <= steps && positions.size() < cap; i++) {
                Vec3 column = origin.add(flat.scale((double) i / (double) (steps + 1)));
                addColumnSurfaces(mob, profile, column.x, column.z, low, top, positions, cap);
            }
        }
        for (int b = 0; b < RING_BEARINGS && positions.size() < cap; b++) {
            float yaw = request.sectorBiasDeg() + b * (360.0F / RING_BEARINGS);
            Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
            for (double radius : CEILING_RADII) {
                if (positions.size() >= cap) {
                    break;
                }
                addColumnSurfaces(mob, profile, origin.x + dir.x * radius, origin.z + dir.z * radius,
                        origin.y - 2.0D, ceilingTop, positions, cap);
            }
        }
    }

    private static int acceptReason(Mob mob, Profile profile, Request request, Vec3 origin, BlockPos pos) {
        if (pos.equals(BlockPos.containing(origin))) {
            return REJECT_SAME_POS;
        }
        double rise = pos.getY() - origin.y;
        if (rise < request.minRise() || rise > request.maxRise()) {
            return REJECT_RISE;
        }
        double dx = pos.getX() + 0.5D - origin.x;
        double dz = pos.getZ() + 0.5D - origin.z;
        double plain = Math.sqrt(dx * dx + dz * dz);
        double minimum;
        if (request.mode() == Mode.CLIMB || request.mode() == Mode.VAULT || request.mode() == Mode.STAGE) {
            minimum = 0.75D;
        } else {
            minimum = profile.minPlanarDistance();
        }
        if (plain < minimum) {
            return REJECT_PLANAR;
        }
        if (request.mode() == Mode.CLIMB && plain > (double) profile.maxHop() + 1.5D) {
            return REJECT_PLANAR;
        }
        if (!launchSpaceClear(mob, pos)) {
            return REJECT_LAUNCH;
        }
        if (!request.ignoreSight()) {
            Vec3 eye = origin.add(0.0D, mob.getEyeHeight(), 0.0D);
            if (!hasSight(mob, eye, pos.getCenter())
                    && !hasSight(mob, eye, pos.above(profile.requiredAirAbove()).getCenter())) {
                return REJECT_SIGHT;
            }
        }
        return -1;
    }

    public static boolean clipClear(Mob mob, Vec3 from, Vec3 to) {
        return mob.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, mob)).getType() == HitResult.Type.MISS;
    }

    public static boolean hasSight(Mob mob, Vec3 from, Vec3 to) {
        return from.distanceTo(to) <= 64.0D && clipClear(mob, from, to);
    }

    private static double climbCost(Vec3 origin, BlockPos pos) {
        double dx = pos.getX() + 0.5D - origin.x;
        double dz = pos.getZ() + 0.5D - origin.z;
        double planar = Math.sqrt(dx * dx + dz * dz);
        double rise = Math.max(0.0D, pos.getY() - origin.y);
        return planar + rise * 0.5D + Math.max(0.0D, rise - planar) * 1.5D;
    }

    private static double cheap(Vec3 origin, Request request, BlockPos pos, Vec3 aim) {
        Vec3 center = Vec3.atBottomCenterOf(pos);
        if (request.mode() == Mode.DESCEND) {
            return center.distanceTo(aim);
        }
        if (request.mode() == Mode.STAGE) {
            double dx = center.x - origin.x;
            double dz = center.z - origin.z;
            double lo = Math.min(request.ringMin(), request.ringMax());
            double hi = Math.max(request.ringMin(), request.ringMax());
            return Math.abs(Math.sqrt(dx * dx + dz * dz) - (lo + hi) * 0.5D) * 0.5D - (center.y - origin.y);
        }
        return forwardScore(center.x, center.y, center.z, aim);
    }

    private static double currentScore(Vec3 origin, Vec3 aim, Mode mode) {
        if (mode == Mode.DESCEND) {
            return origin.distanceTo(aim);
        }
        double heightWeight = mode == Mode.CLIMB ? 3.0D : 1.5D;
        return forwardScore(origin.x, origin.y, origin.z, aim, heightWeight);
    }

    private static double score(Mob mob, Request request, Vec3 origin, Vec3 aim, BlockPos pos,
                                boolean aimInWater, boolean hasLos) {
        Vec3 center = Vec3.atBottomCenterOf(pos);
        if (request.mode() == Mode.DESCEND) {
            return center.distanceTo(aim);
        }
        double heightWeight = request.mode() == Mode.CLIMB ? 3.0D : 1.5D;
        double score = forwardScore(center.x, center.y, center.z, aim, heightWeight);
        if (request.mode() == Mode.PURSUE || request.mode() == Mode.CLIMB || request.mode() == Mode.VAULT) {
            if (hasLos) {
                score -= 1.0D;
            }
            if (request.mode() == Mode.PURSUE) {
                Vec3 toward = new Vec3(aim.x - origin.x, 0.0D, aim.z - origin.z);
                Vec3 landed = new Vec3(center.x - origin.x, 0.0D, center.z - origin.z);
                if (toward.lengthSqr() > 1.0E-4D && landed.lengthSqr() > 1.0E-4D) {
                    double overshoot = landed.dot(toward.normalize()) - toward.length();
                    if (overshoot > 0.0D) {
                        score += Math.min(1.0D, overshoot);
                    }
                }
            }
        }
        if (isDeepWater(mob.level(), pos) && !aimInWater) {
            score += 4.0D;
        }
        return score;
    }

    private static Landing buildLanding(Mob mob, Profile profile, Request request, Vec3 aim, Level level,
                                        double gravity, EntityDimensions dimensions, BlockPos pos,
                                        JumpArcSolver.Solution solution, double score,
                                        boolean applyLookahead, JumpArcSolver.WorldCache world,
                                        int[] solved, int budget) {
        int arrivalTicks = solution.arc().arrivalTick();
        if (!applyLookahead) {
            return new Landing(pos, score);
        }
        Vec3 nextOrigin = Vec3.atBottomCenterOf(pos);
        boolean water = JumpArcSolver.touchesWater(level, dimensions, nextOrigin, world);
        JumpArcSolver.Params params = new JumpArcSolver.Params(gravity, water, dimensions, profile.maxAirTicks());
        Vec3 aim2 = aim.add(request.aimVelocity().scale(Math.min(10.0D, arrivalTicks)));
        double nextScore = Double.NaN;
        Vec3 side = Vec3.ZERO;
        int nextTargetCount = 1;
        if (request.mode() == Mode.STAGE) {
            Vec3 flat = new Vec3(aim.x - mob.getX(), 0.0D, aim.z - mob.getZ());
            side = flat.lengthSqr() < 1.0E-4D
                    ? Vec3.ZERO : new Vec3(-flat.z, 0.0D, flat.x).normalize().scale(4.0D);
            nextTargetCount = 3;
        }
        List<Integer> nextAngles = profile.angles(request.clearance(), aim2.y - nextOrigin.y);
        for (int k = 0; k < nextTargetCount; k++) {
            Vec3 nextAim = k == 0 ? aim2 : k == 1 ? aim2.add(side) : aim2.subtract(side);
            int tried = 0;
            double offset = k == 0 ? 0.0D : 2.0D;
            for (int candidateAngle : nextAngles) {
                if (tried++ >= LOOKAHEAD_ANGLES || solved[0] >= budget) {
                    break;
                }
                ++solved[0];
                Optional<JumpArcSolver.Solution> probe = JumpArcSolver.solveForAngle(
                        nextOrigin, nextAim, params, profile.maxVelocity(), candidateAngle, level, mob, world);
                if (probe.isEmpty()) {
                    continue;
                }
                Vec3 landed = probe.get().arc().landing();
                double candidate = forwardScore(landed.x, landed.y, landed.z, nextAim) + offset;
                if (Double.isNaN(nextScore) || candidate < nextScore) {
                    nextScore = candidate;
                }
                break;
            }
            if (solved[0] >= budget) {
                break;
            }
        }
        double dx = pos.getX() + 0.5D - aim.x;
        double dz = pos.getZ() + 0.5D - aim.z;
        double planarToAim = Math.sqrt(dx * dx + dz * dz);
        double effective;
        if (request.mode() == Mode.STAGE) {
            effective = Double.isNaN(nextScore)
                    ? 40.0D + planarToAim
                    : nextScore + score * 0.1D;
        } else if (Double.isNaN(nextScore)) {
            effective = score + (planarToAim <= 3.5D ? 0.0D : 5.0D);
        } else {
            effective = score * 0.7D + nextScore * 0.3D;
        }
        return new Landing(pos, effective);
    }
}

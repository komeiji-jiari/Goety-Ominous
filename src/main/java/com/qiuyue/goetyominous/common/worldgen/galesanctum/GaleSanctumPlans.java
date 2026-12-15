package com.qiuyue.goetyominous.common.worldgen.galesanctum;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.worldgen.crypt.CatacombsStructure;
import com.qiuyue.goetyominous.common.worldgen.crypt.CryptTerrain;
import com.qiuyue.goetyominous.common.worldgen.crypt.CryptWingStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.jetbrains.annotations.Nullable;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class GaleSanctumPlans {
    public static final ResourceLocation ID = new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum");
    public static final ResourceLocation MAIN_ID = new ResourceLocation("goety", "wind_shrine");
    public static final ResourceLocation CLASSIC_POOL = new ResourceLocation("goety", "wind_shrine/start_pool");
    public static final List<ResourceLocation> WINGS = List.of(
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_a"),
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_b"),
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_c"),
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_d"),
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_e"),
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_f"),
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_g"),
            new ResourceLocation(GoetyOminous.MOD_ID, "gale_sanctum_expansion_h"));
    private static final int CACHE_SIZE = 512;
    private static final int START_CACHE_SIZE = 512;
    private static final int PLAN_WAIT_SECONDS = 120;
    private static final Map<CacheKey, Map<Long, Optional<Plan>>> CACHES = new LinkedHashMap<>();
    private static final Map<PlanKey, CompletableFuture<Optional<Plan>>> IN_FLIGHT = new ConcurrentHashMap<>();
    private static final Map<StartKey, List<StructurePiece>> STARTS = Collections.synchronizedMap(new LinkedHashMap<StartKey, List<StructurePiece>>(128, 0.75F, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<StartKey, List<StructurePiece>> eldest) {
            return this.size() > START_CACHE_SIZE;
        }
    });
    private static final ThreadLocal<int[]> DEPTH = ThreadLocal.withInitial(() -> new int[1]);

    private record CacheKey(ChunkGenerator generator, long seed) {
    }

    private record PlanKey(ChunkGenerator generator, long seed, long candidate) {
    }

    private record StartKey(ChunkGenerator generator, long seed, Structure structure, long chunk) {
    }

    public record Resolver(RegistryAccess registryAccess, ChunkGenerator generator, RandomState randomState, StructureTemplateManager templates, long seed, LevelHeightAccessor heightAccessor) {
        public static Resolver of(WorldGenRegion region, ChunkGenerator generator) {
            return new Resolver(region.registryAccess(), generator, region.getLevel().getChunkSource().randomState(), region.getLevel().getStructureManager(), region.getSeed(), region);
        }

        public static Resolver of(Structure.GenerationContext context) {
            return new Resolver(context.registryAccess(), context.chunkGenerator(), context.randomState(), context.structureTemplateManager(), context.seed(), context.heightAccessor());
        }

        public StructureStart generate(Structure structure, ChunkPos chunkPos) {
            return structure.generate(this.registryAccess, this.generator, this.generator.getBiomeSource(), this.randomState, this.templates, this.seed, chunkPos, 0, this.heightAccessor, structure.biomes()::contains);
        }
    }

    public record Door(BlockPos jigsaw, Direction facing) {
        public BlockPos target() {
            return this.jigsaw.relative(this.facing);
        }
    }

    public static final class Footprint {
        public final int minX;
        public final int minZ;
        public final int maxX;
        public final int maxZ;
        public final int floorY;
        boolean stairs;
        int height;
        private boolean sloped;
        private boolean alongX;
        private int floorAtMin;
        private int floorAtMax;

        Footprint(int minX, int minZ, int maxX, int maxZ, int floorY) {
            this.minX = minX;
            this.minZ = minZ;
            this.maxX = maxX;
            this.maxZ = maxZ;
            this.floorY = floorY;
            this.floorAtMin = floorY;
            this.floorAtMax = floorY;
        }

        public double distanceTo(int x, int z) {
            int dx = x < this.minX ? this.minX - x : x > this.maxX ? x - this.maxX : 0;
            int dz = z < this.minZ ? this.minZ - z : z > this.maxZ ? z - this.maxZ : 0;
            if (dx == 0 && dz == 0) {
                return 0.0D;
            }
            return Math.sqrt(dx * dx + dz * dz) * 0.82D + Math.max(dx, dz) * 0.18D;
        }

        public int floorAt(int x, int z) {
            if (!this.sloped) {
                return this.floorY;
            }
            int min = this.alongX ? this.minX : this.minZ;
            int max = this.alongX ? this.maxX : this.maxZ;
            int pos = Mth.clamp(this.alongX ? x : z, min, max);
            double progress = max == min ? 0.0D : (double) (pos - min) / (max - min);
            return (int) Math.round(Mth.lerp(progress, this.floorAtMin, this.floorAtMax));
        }

        private boolean touchesEnd(Footprint other, boolean atMin) {
            if (this.alongX) {
                int face = atMin ? this.minX - 1 : this.maxX + 1;
                return other.minX <= face && other.maxX >= face && other.maxZ >= this.minZ && other.minZ <= this.maxZ;
            }
            int face = atMin ? this.minZ - 1 : this.maxZ + 1;
            return other.minZ <= face && other.maxZ >= face && other.maxX >= this.minX && other.minX <= this.maxX;
        }
    }

    public record Plan(long seed, ChunkPos chunk, int summitY, int slopeRadius, BlockPos center, List<Optional<Door>> doors, List<BoundingBox> parentBoxes, List<List<BoundingBox>> wingBoxes, List<Footprint> footprints, BoundingBox hull) {
        public Optional<Door> door(int index) {
            return index < this.doors.size() ? this.doors.get(index) : Optional.empty();
        }

        public List<BoundingBox> obstaclesFor(int index) {
            List<BoundingBox> result = new ArrayList<>(this.parentBoxes);
            for (int i = 0; i < Math.min(index, this.wingBoxes.size()); i++) {
                result.addAll(this.wingBoxes.get(i));
            }
            return result;
        }

        public int reach() {
            return this.slopeRadius + GaleSanctumTerrain.PLATEAU_MARGIN + GaleSanctumTerrain.maxWarp(this.slopeRadius) + 2;
        }

        public boolean touches(ChunkPos chunkPos) {
            return this.touches(chunkPos.getMinBlockX(), chunkPos.getMinBlockZ(), chunkPos.getMaxBlockX(), chunkPos.getMaxBlockZ(), this.reach());
        }

        public boolean touches(int minX, int minZ, int maxX, int maxZ, int reach) {
            return maxX >= this.hull.minX() - reach && minX <= this.hull.maxX() + reach && maxZ >= this.hull.minZ() - reach && minZ <= this.hull.maxZ() + reach;
        }
    }

    private GaleSanctumPlans() {
    }

    public static boolean possibleIn(@Nullable ChunkGeneratorStructureState state) {
        if (state == null) {
            return false;
        }
        for (Holder<StructureSet> set : state.possibleStructureSets()) {
            if (set.is(MAIN_ID)) {
                return true;
            }
        }
        return false;
    }

    public static List<Plan> forChunk(WorldGenRegion region, ChunkGenerator generator) {
        ChunkGeneratorStructureState state = region.getLevel().getChunkSource().getGeneratorState();
        if (!possibleIn(state)) {
            return List.of();
        }
        Resolver resolver = Resolver.of(region, generator);
        Optional<GaleSanctumStructure> shrine = shrine(resolver.registryAccess());
        if (shrine.isEmpty()) {
            return List.of();
        }
        int reachChunks = Math.floorDiv(shrine.get().maxDistanceFromCenter + shrine.get().slopeRadius + 160, 16) + 1;
        ChunkPos current = region.getCenter();
        List<Plan> plans = new ArrayList<>();
        for (ChunkPos candidate : candidates(resolver.registryAccess(), resolver.seed, current, reachChunks, state)) {
            Optional<Plan> plan = plan(resolver, candidate);
            if (plan.isPresent() && plan.get().touches(current)) {
                plans.add(plan.get());
            }
        }
        return plans;
    }

    public static Optional<Plan> shrineWithDoorIn(Resolver resolver, ChunkPos chunkPos, int door, int searchChunks) {
        for (ChunkPos candidate : candidates(resolver.registryAccess(), resolver.seed, chunkPos, searchChunks, CryptTerrain.structureState())) {
            Optional<Plan> plan = plan(resolver, candidate);
            if (plan.isEmpty()) {
                continue;
            }
            Optional<Door> found = plan.get().door(door);
            if (found.isPresent() && new ChunkPos(found.get().target()).equals(chunkPos)) {
                return plan;
            }
        }
        return Optional.empty();
    }

    public static List<ChunkPos> candidates(RegistryAccess registryAccess, long seed, ChunkPos around, int searchChunks, @Nullable ChunkGeneratorStructureState state) {
        Optional<RandomSpreadStructurePlacement> spread = spread(registryAccess);
        if (spread.isEmpty()) {
            return List.of();
        }
        int spacing = spread.get().spacing();
        Set<Long> visited = new HashSet<>();
        List<ChunkPos> result = new ArrayList<>();
        for (int rx = Math.floorDiv(around.x - searchChunks, spacing); rx <= Math.floorDiv(around.x + searchChunks, spacing); rx++) {
            for (int rz = Math.floorDiv(around.z - searchChunks, spacing); rz <= Math.floorDiv(around.z + searchChunks, spacing); rz++) {
                ChunkPos candidate = spread.get().getPotentialStructureChunk(seed, rx * spacing, rz * spacing);
                if (candidate.getChessboardDistance(around) > searchChunks || !visited.add(candidate.toLong())) {
                    continue;
                }
                if (state != null && !spread.get().isStructureChunk(state, candidate.x, candidate.z)) {
                    continue;
                }
                result.add(candidate);
            }
        }
        return result;
    }

    public static Optional<RandomSpreadStructurePlacement> spread(RegistryAccess registryAccess) {
        Registry<StructureSet> sets = registryAccess.registryOrThrow(Registries.STRUCTURE_SET);
        StructureSet set = sets.get(MAIN_ID);
        if (set == null || !(set.placement() instanceof RandomSpreadStructurePlacement spread)) {
            return Optional.empty();
        }
        for (StructureSet.StructureSelectionEntry entry : set.structures()) {
            if (entry.structure().is(MAIN_ID)) {
                return Optional.of(spread);
            }
        }
        return Optional.empty();
    }

    static Optional<GaleSanctumStructure> shrine(RegistryAccess registryAccess) {
        Structure structure = registryAccess.registryOrThrow(Registries.STRUCTURE).get(ID);
        return structure instanceof GaleSanctumStructure shrine ? Optional.of(shrine) : Optional.empty();
    }

    public static boolean isShrinePiece(StructurePiece piece) {
        return piece instanceof PoolElementStructurePiece pool && pool.getElement().toString().contains("goetyominous:wind_shrine/");
    }

    public static boolean isMainShrine(Structure structure, RegistryAccess registryAccess) {
        return structure instanceof GaleSanctumStructure
                || MAIN_ID.equals(registryAccess.registryOrThrow(Registries.STRUCTURE).getKey(structure));
    }

    private static final int RESERVED_MARGIN = 200;
    private static final ThreadLocal<ReserveMemo> RESERVE = ThreadLocal.withInitial(ReserveMemo::new);

    private static final class ReserveMemo {
        private WeakReference<ChunkGenerator> generator;
        private long seed;
        private long chunk;
        private boolean valid;
        private boolean value;

        boolean matches(ChunkGenerator generator, long seed, long chunk) {
            return this.valid && this.generator.get() == generator && this.seed == seed && this.chunk == chunk;
        }

        void set(ChunkGenerator generator, long seed, long chunk, boolean value) {
            this.generator = new WeakReference<>(generator);
            this.seed = seed;
            this.chunk = chunk;
            this.valid = true;
            this.value = value;
        }
    }

    public static boolean reservesSurface(Structure structure, RegistryAccess registryAccess, ChunkGenerator generator, RandomState randomState, StructureTemplateManager templates, long seed, LevelHeightAccessor heightAccessor, ChunkPos chunkPos) {
        if (isMainShrine(structure, registryAccess) || structure instanceof GaleSanctumExpansionStructure || structure instanceof CatacombsStructure || structure instanceof CryptWingStructure || structure.step() != GenerationStep.Decoration.SURFACE_STRUCTURES) {
            return false;
        }
        ChunkGeneratorStructureState state = CryptTerrain.structureState();
        if (!possibleIn(state)) {
            return false;
        }
        Optional<GaleSanctumStructure> shrine = shrine(registryAccess);
        if (shrine.isEmpty()) {
            return false;
        }
        ReserveMemo memo = RESERVE.get();
        long chunk = chunkPos.toLong();
        if (memo.matches(generator, seed, chunk)) {
            return memo.value;
        }
        Resolver resolver = new Resolver(registryAccess, generator, randomState, templates, seed, heightAccessor);
        int reachChunks = Math.floorDiv(shrine.get().maxDistanceFromCenter + RESERVED_MARGIN, 16) + 2;
        boolean reserved = false;
        for (ChunkPos candidate : candidates(registryAccess, seed, chunkPos, reachChunks, state)) {
            Optional<Plan> plan = plan(resolver, candidate);
            if (plan.isPresent()) {
                BoundingBox hull = plan.get().hull();
                if (chunkPos.getMaxBlockX() >= hull.minX() - RESERVED_MARGIN && chunkPos.getMinBlockX() <= hull.maxX() + RESERVED_MARGIN
                        && chunkPos.getMaxBlockZ() >= hull.minZ() - RESERVED_MARGIN && chunkPos.getMinBlockZ() <= hull.maxZ() + RESERVED_MARGIN) {
                    reserved = true;
                    break;
                }
            }
        }
        memo.set(generator, seed, chunk, reserved);
        return reserved;
    }

    public static Optional<Plan> plan(Resolver resolver, ChunkPos candidate) {
        Map<Long, Optional<Plan>> partial = PARTIAL.get();
        Optional<Plan> inProgress = partial.get(candidate.toLong());
        if (inProgress != null) {
            return inProgress;
        }
        Map<Long, Optional<Plan>> cache = cacheFor(resolver);
        Optional<Plan> cached = cache.get(candidate.toLong());
        if (cached != null) {
            return cached;
        }
        if (DEPTH.get()[0] > 0) {
            return compute(resolver, candidate, cache);
        }
        PlanKey key = new PlanKey(resolver.generator(), resolver.seed(), candidate.toLong());
        CompletableFuture<Optional<Plan>> mine = new CompletableFuture<>();
        CompletableFuture<Optional<Plan>> existing = IN_FLIGHT.putIfAbsent(key, mine);
        if (existing == null) {
            try {
                Optional<Plan> plan = compute(resolver, candidate, cache);
                mine.complete(plan);
                return plan;
            } catch (RuntimeException | Error throwable) {
                mine.completeExceptionally(throwable);
                throw throwable;
            } finally {
                IN_FLIGHT.remove(key, mine);
            }
        }
        try {
            return existing.get(PLAN_WAIT_SECONDS, TimeUnit.SECONDS);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException | TimeoutException failed) {
        }
        return compute(resolver, candidate, cache);
    }

    private static Optional<Plan> compute(Resolver resolver, ChunkPos candidate, Map<Long, Optional<Plan>> cache) {
        long timingStart = GaleSanctumTerrain.Timing.start();
        int[] depth = DEPTH.get();
        depth[0]++;
        Map<Long, Optional<Plan>> partial = PARTIAL.get();
        Optional<Plan> plan = Optional.empty();
        GaleSanctumBlend.suppress();
        try {
            Optional<GaleSanctumStructure> shrine = shrine(resolver.registryAccess());
            if (shrine.isPresent()) {
                StructureStart start = resolver.generate(shrine.get(), candidate);
                if (start.isValid()) {
                    BlockPos center = GaleSanctumExits.center(start.getPieces());
                    List<Optional<Door>> doors = GaleSanctumExits.doors(start.getPieces(), resolver.templates(), resolver.seed(), center);
                    List<BoundingBox> parentBoxes = new ArrayList<>();
                    for (StructurePiece piece : start.getPieces()) {
                        if (piece instanceof PoolElementStructurePiece) {
                            parentBoxes.add(piece.getBoundingBox());
                        }
                    }
                    PlanBuilder builder = new PlanBuilder(resolver, shrine.get(), candidate, start, center, doors, parentBoxes);
                    Plan current = builder.plan();
                    partial.put(candidate.toLong(), Optional.of(current));
                    Registry<Structure> structures = resolver.registryAccess().registryOrThrow(Registries.STRUCTURE);
                    for (int door = 0; door < WINGS.size(); door++) {
                        Structure wing = structures.get(WINGS.get(door));
                        Optional<Door> exit = current.door(door);
                        Optional<StructureStart> wingStart = Optional.empty();
                        if (wing != null && exit.isPresent()) {
                            StructureStart generated = resolver.generate(wing, new ChunkPos(exit.get().target()));
                            wingStart = generated.isValid() ? Optional.of(generated) : Optional.empty();
                        }
                        builder.addWing(wingStart);
                        current = builder.plan();
                        partial.put(candidate.toLong(), Optional.of(current));
                    }
                    plan = Optional.of(current);
                }
            }
        } finally {
            GaleSanctumBlend.resume();
            partial.remove(candidate.toLong());
            depth[0]--;
        }
        Optional<Plan> stored = cache.putIfAbsent(candidate.toLong(), plan);
        GaleSanctumTerrain.Timing.plan(timingStart, candidate);
        return stored != null ? stored : plan;
    }

    private static final ThreadLocal<Map<Long, Optional<Plan>>> PARTIAL = ThreadLocal.withInitial(java.util.HashMap::new);

    private static final class PlanBuilder {
        private final Resolver resolver;
        private final GaleSanctumStructure shrine;
        private final ChunkPos chunk;
        private final StructureStart start;
        private final BlockPos center;
        private final List<Optional<Door>> doors;
        private final List<BoundingBox> parentBoxes;
        private final List<List<BoundingBox>> wingBoxes = new ArrayList<>();
        private final List<PieceInfo> pieces = new ArrayList<>();
        private final List<BoundingBox> allBoxes = new ArrayList<>();

        private PlanBuilder(Resolver resolver, GaleSanctumStructure shrine, ChunkPos chunk, StructureStart start, BlockPos center, List<Optional<Door>> doors, List<BoundingBox> parentBoxes) {
            this.resolver = resolver;
            this.shrine = shrine;
            this.chunk = chunk;
            this.start = start;
            this.center = center;
            this.doors = doors;
            this.parentBoxes = parentBoxes;
            this.add(start, false);
        }

        private void addWing(Optional<StructureStart> wing) {
            if (wing.isPresent()) {
                this.add(wing.get(), true);
            } else {
                this.wingBoxes.add(List.of());
            }
        }

        private void add(StructureStart current, boolean wing) {
            List<BoundingBox> boxes = new ArrayList<>();
            List<PieceInfo> added = new ArrayList<>();
            for (StructurePiece piece : current.getPieces()) {
                BoundingBox box = piece.getBoundingBox();
                boxes.add(box);
                if (piece instanceof PoolElementStructurePiece poolPiece) {
                    added.add(new PieceInfo(box, poolPiece.getElement().toString().contains("stairs")));
                }
            }
            if (wing) {
                this.wingBoxes.add(List.copyOf(boxes));
            }
            for (PieceInfo info : added) {
                info.resting = restsOnAny(info.box, this.allBoxes);
            }
            for (PieceInfo info : this.pieces) {
                if (!info.resting) {
                    info.resting = restsOnAny(info.box, boxes);
                }
            }
            for (PieceInfo info : added) {
                if (!info.resting) {
                    info.resting = restsOnAny(info.box, boxes);
                }
            }
            this.pieces.addAll(added);
            this.allBoxes.addAll(boxes);
        }

        private Plan plan() {
            Map<Long, Footprint> byBox = new LinkedHashMap<>();
            List<Footprint> stairs = new ArrayList<>();
            BoundingBox hull = null;
            for (PieceInfo info : this.pieces) {
                if (info.resting || info.thin) {
                    continue;
                }
                BoundingBox box = info.box;
                long key = ((long) box.minX() & 0xFFFFL) | (((long) box.minZ() & 0xFFFFL) << 16) | (((long) box.maxX() & 0xFFFFL) << 32) | (((long) box.maxZ() & 0xFFFFL) << 48);
                Footprint existing = byBox.get(key);
                if (existing == null || box.minY() < existing.floorY) {
                    Footprint footprint = new Footprint(box.minX(), box.minZ(), box.maxX(), box.maxZ(), box.minY());
                    footprint.height = box.getYSpan();
                    byBox.put(key, footprint);
                    if (info.stair) {
                        footprint.alongX = box.getXSpan() > box.getZSpan();
                        stairs.add(footprint);
                        footprint.stairs = true;
                    }
                }
                hull = hull == null ? new BoundingBox(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ()) : hull.encapsulate(box);
            }
            List<Footprint> footprints = List.copyOf(byBox.values());
            for (Footprint stair : stairs) {
                slopeStairs(stair, footprints);
            }
            if (hull == null) {
                hull = this.start.getBoundingBox();
            }
            return new Plan(this.resolver.seed(), this.chunk, this.shrine.summitY, this.shrine.slopeRadius, this.center, this.doors, List.copyOf(this.parentBoxes), List.copyOf(this.wingBoxes), footprints, hull);
        }
    }

    private static final class PieceInfo {
        private final BoundingBox box;
        private final boolean thin;
        private final boolean stair;
        private boolean resting;

        private PieceInfo(BoundingBox box, boolean stair) {
            this.box = box;
            this.thin = box.getXSpan() <= 3 && box.getZSpan() <= 3 || box.getXSpan() <= 2 || box.getZSpan() <= 2;
            this.stair = stair;
        }
    }

    private static boolean restsOnAny(BoundingBox box, List<BoundingBox> all) {
        for (BoundingBox other : all) {
            if (restsOnAnotherPiece(box, other)) {
                return true;
            }
        }
        return false;
    }

    private static boolean restsOnAnotherPiece(BoundingBox box, BoundingBox other) {
        if (other == box || other.getXSpan() <= 2 || other.getZSpan() <= 2) {
            return false;
        }
        boolean below = other.maxY() + 1 >= box.minY() - 1 && other.maxY() + 1 <= box.minY() + 1 && other.minY() < box.minY();
        return below && Math.min(box.maxX(), other.maxX()) >= Math.max(box.minX(), other.minX()) && Math.min(box.maxZ(), other.maxZ()) >= Math.max(box.minZ(), other.minZ());
    }

    private static void slopeStairs(Footprint stair, List<Footprint> footprints) {
        int bottom = stair.floorY;
        int top = stair.floorY + Math.max(0, stair.height - 11);
        int atMin = Integer.MIN_VALUE;
        int atMax = Integer.MIN_VALUE;
        for (Footprint other : footprints) {
            if (other == stair) {
                continue;
            }
            int level = Math.abs(other.floorY - top) <= 2 ? top : Math.abs(other.floorY - bottom) <= 2 ? bottom : Integer.MIN_VALUE;
            if (level == Integer.MIN_VALUE) {
                continue;
            }
            if (stair.touchesEnd(other, true)) {
                atMin = Math.max(atMin, level);
            }
            if (stair.touchesEnd(other, false)) {
                atMax = Math.max(atMax, level);
            }
        }
        if (atMin == Integer.MIN_VALUE && atMax == Integer.MIN_VALUE) {
            return;
        }
        if (atMin == Integer.MIN_VALUE) {
            atMin = atMax == top ? bottom : top;
        }
        if (atMax == Integer.MIN_VALUE) {
            atMax = atMin == top ? bottom : top;
        }
        stair.floorAtMin = atMin;
        stair.floorAtMax = atMax;
        stair.sloped = true;
    }

    private static Map<Long, Optional<Plan>> cacheFor(Resolver resolver) {
        CacheKey key = new CacheKey(resolver.generator(), resolver.seed());
        synchronized (CACHES) {
            Map<Long, Optional<Plan>> cache = CACHES.get(key);
            if (cache == null) {
                if (CACHES.size() >= 8) {
                    CACHES.remove(CACHES.keySet().iterator().next());
                }
                cache = Collections.synchronizedMap(new LinkedHashMap<>(128, 0.75F, true) {
                    @Override
                    protected boolean removeEldestEntry(Map.Entry<Long, Optional<Plan>> eldest) {
                        return this.size() > CACHE_SIZE;
                    }
                });
                CACHES.put(key, cache);
            }
            return cache;
        }
    }

    static List<StructurePiece> cachedPieces(ChunkGenerator generator, long seed, Structure structure, ChunkPos chunk) {
        return STARTS.get(new StartKey(generator, seed, structure, chunk.toLong()));
    }

    static void storePieces(ChunkGenerator generator, long seed, Structure structure, ChunkPos chunk, List<StructurePiece> pieces) {
        STARTS.put(new StartKey(generator, seed, structure, chunk.toLong()), List.copyOf(pieces));
    }

    public static void clearCaches() {
        synchronized (CACHES) {
            CACHES.clear();
        }
        STARTS.clear();
        IN_FLIGHT.clear();
    }
}

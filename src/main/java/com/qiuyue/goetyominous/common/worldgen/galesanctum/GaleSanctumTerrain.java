package com.qiuyue.goetyominous.common.worldgen.galesanctum;

import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.Polarice3.Goety.common.blocks.RedMossBlock;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.worldgen.crypt.CryptTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraftforge.common.Tags;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;

public final class GaleSanctumTerrain {
    public static final int PLATEAU_MARGIN = 3;
    private static final int PROTECT_MARGIN = 6;
    private static final int PROTECT_FADE = 22;
    private static final int FOREIGN_SEARCH_CHUNKS = 8;
    private static final double STAIR_MARGIN = 1.0D;
    private static final double STAIR_FADE = 2.5D;
    private static final int MOAT_RADIUS = 5;
    private static final int BLEND_DISTANCE = 6;
    private static final int MIN_SLOPE_RADIUS = 22;
    private static final double WILD_BOOST = 1.5D;
    private static final double SLOPE_PER_LIFT = 1.0D;
    private static final double SLOPE_SHAPE_MIN = 0.7D;
    private static final double SLOPE_SHAPE_MAX = 2.6D;
    private static final double EDGE_WARP = 0.3D;
    private static final double RADIUS_WANDER = 0.6D;
    private static final int MAX_SCAN = 96;
    private static final ResourceKey<ConfiguredFeature<?, ?>> WINDSWEPT_TREE = ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation("goety", "windswept_tree"));
    private static final ResourceKey<ConfiguredFeature<?, ?>> PINE_TREE = ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation("goety", "pine_tree"));
    private static final ResourceKey<ConfiguredFeature<?, ?>> MEGA_PINE_TREE = ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation("goety", "mega_pine_tree"));
    private static final int SNOW_BAND = 30;
    private static final int PEAKS_BAND = 55;
    private static final int PEAKS_FADE = 12;
    private static final double STEEP_RATE_MIN = 1.3D;
    private static final double STEEP_RATE_MAX = 2.4D;
    private static final double GENTLE_RATE_MIN = 0.3D;
    private static final double GENTLE_RATE_MAX = 0.55D;
    private static final double FOOT_LENGTH = 55.0D;
    private static final double FOOT_BLEND = 150.0D;
    public static final int FOOT_BLEND_MAX = (int) Math.ceil(FOOT_BLEND * 1.25D) + 1;
    private static final double FOOT_RELIEF = 6.0D;
    private static final double FOOT_NATURAL_START = 24.0D;
    private static final double FOOT_NATURAL_LENGTH = 64.0D;
    private static final double PROFILE_ROLL = 8.0D;
    private static final double PROFILE_ROLL_FINE = 4.0D;
    private static final double SHOULDER = 10.0D;
    private static final double EDGE_BLEND = 40.0D;
    private static final double CRAG_BLEND = 14.0D;
    private static final double SPINE_FADE = 20.0D;
    private static final double SPINE_AMPLITUDE = 9.0D;
    private static final int MAX_STEP = 3;
    private static final int FOOT_PAINT = 16;
    private static final double PAINT_MEANDER = 15.0D;
    private static final double FEATHER_REACH = 9.0D;
    private static final double BIOME_FRINGE_BASE = 20.0D;
    private static final double BIOME_FRINGE_BROAD = 32.0D;
    private static final double BIOME_FRINGE_MID = 20.0D;
    private static final double BIOME_FRINGE_RIDGE = 26.0D;
    private static final double BIOME_FRINGE_FINE = 12.0D;
    private static final double BIOME_FRINGE_DETAIL = 6.0D;
    private static final double BIOME_FRINGE_GRAIN = 2.0D;
    private static final double BIOME_FRINGE_BAY = 35.0D;
    private static final double BIOME_CELL_DITHER_CELL = 5.0D;
    private static final double BIOME_CELL_DITHER_WIDE = 3.0D;
    private static final double BIOME_CELL_DITHER_SCALE = 32.0D;
    private static final int BIOME_FLOOR_SLACK = 16;
    private static final int REBIOME_DEPTH = 16;
    private static final Map<Long, byte[]> SNOW_PLANS = new ConcurrentHashMap<>();
    private static final int FACE_DEPTH_MAX = 24;
    private static final int STONE_BLEND = 16;
    private static final int SUMMIT_ROCK_DEPTH = 6;
    private static final int TREE_SPACING = 5;
    private static final double SNOW_LINE_WOBBLE = 6.0D;
    private static final double SNOW_LINE_DETAIL = 2.5D;
    public static final ResourceKey<Biome> WINDSWEPT_PEAKS_BIOME = ResourceKey.create(Registries.BIOME, new ResourceLocation(GoetyOminous.MOD_ID, "windswept_peaks"));

    private record TreeSpot(BlockPos pos, ResourceKey<ConfiguredFeature<?, ?>> feature) {
    }

    private GaleSanctumTerrain() {
    }

    public static int maxWarp(int slopeRadius) {
        return Mth.ceil(slopeRadius * (1.0D + RADIUS_WANDER) * (1.0D + EDGE_WARP)) - slopeRadius;
    }

    public static void cleanup(ChunkAccess chunk) {
        if (chunk.getStatus().isOrAfter(ChunkStatus.FULL)) {
            return;
        }
        ChunkPos chunkPos = chunk.getPos();
        byte[] plan = SNOW_PLANS.remove(chunkPos.toLong());
        boolean shrine = false;
        for (LevelChunkSection section : chunk.getSections()) {
            if (section != null && section.getBiomes().maybeHas(GaleSanctumTerrain::isShrineBiome)) {
                shrine = true;
                break;
            }
        }
        if (plan == null && !shrine) {
            return;
        }
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        int minY = chunk.getMinBuildHeight();
        int maxY = chunk.getMaxBuildHeight();
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                int mode = plan == null ? 0 : plan[lx + lz * 16];
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                int top = chunk.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
                if (top < minY || top >= maxY) {
                    continue;
                }
                if (mode == 0) {
                    continue;
                }
                if (mode == 1) {
                    BlockState state = chunk.getBlockState(cursor.set(x, top, z));
                    if (state.is(Blocks.SNOW)) {
                        chunk.setBlockState(cursor, Blocks.AIR.defaultBlockState(), false);
                        top--;
                        state = chunk.getBlockState(cursor.set(x, top, z));
                    }
                    if (state.is(Blocks.SNOW_BLOCK) || state.is(Blocks.POWDER_SNOW)) {
                        state = ModBlocks.RED_MOSS_DIRT.get().defaultBlockState();
                        chunk.setBlockState(cursor, state, false);
                    }
                    if (state.hasProperty(BlockStateProperties.SNOWY) && state.getValue(BlockStateProperties.SNOWY)) {
                        chunk.setBlockState(cursor, state.setValue(BlockStateProperties.SNOWY, false), false);
                    }
                } else {
                    ensureSnow(chunk, x, top, z, cursor);
                }
            }
        }
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                int top = chunk.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
                for (int y = top; y > chunk.getMinBuildHeight(); y--) {
                    BlockState state = chunk.getBlockState(cursor.set(x, y, z));
                    if (state.isAir()) {
                        continue;
                    }
                    if (!(state.getBlock() instanceof BushBlock)) {
                        break;
                    }
                    if (!chunk.getBlockState(cursor.set(x, y - 1, z)).isAir()) {
                        continue;
                    }
                    if (state.getBlock() instanceof DoublePlantBlock && y + 1 < chunk.getMaxBuildHeight()) {
                        chunk.setBlockState(cursor.set(x, y + 1, z), Blocks.AIR.defaultBlockState(), false);
                    }
                    chunk.setBlockState(cursor.set(x, y, z), Blocks.AIR.defaultBlockState(), false);
                }
            }
        }
        settleRedMoss(chunk);
    }

    private static void ensureSnow(ChunkAccess chunk, int x, int top, int z, BlockPos.MutableBlockPos cursor) {
        if (top + 1 >= chunk.getMaxBuildHeight()) {
            return;
        }
        BlockState state = chunk.getBlockState(cursor.set(x, top, z));
        if (state.is(BlockTags.SNOW) || state.is(BlockTags.LOGS) || state.is(BlockTags.LEAVES)
                || !state.isFaceSturdy(chunk, cursor, Direction.UP)) {
            return;
        }
        if (!chunk.getBlockState(cursor.set(x, top + 1, z)).isAir()) {
            return;
        }
        chunk.setBlockState(cursor.set(x, top + 1, z), Blocks.SNOW.defaultBlockState(), false);
    }

    private static void settleRedMoss(ChunkAccess chunk) {
        ChunkPos chunkPos = chunk.getPos();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos coverPos = new BlockPos.MutableBlockPos();
        int maxY = chunk.getMaxBuildHeight() - 1;
        for (int s = 0; s < chunk.getSectionsCount(); s++) {
            LevelChunkSection section = chunk.getSection(s);
            if (section == null || section.hasOnlyAir() || !section.maybeHas(state -> state.getBlock() instanceof RedMossBlock)) {
                continue;
            }
            int bottom = SectionPos.sectionToBlockCoord(chunk.getSectionYFromSectionIndex(s));
            for (int ly = 0; ly < 16 && bottom + ly < maxY; ly++) {
                for (int lx = 0; lx < 16; lx++) {
                    for (int lz = 0; lz < 16; lz++) {
                        BlockState state = section.getBlockState(lx, ly, lz);
                        if (!(state.getBlock() instanceof RedMossBlock moss)) {
                            continue;
                        }
                        pos.set(chunkPos.getMinBlockX() + lx, bottom + ly, chunkPos.getMinBlockZ() + lz);
                        coverPos.setWithOffset(pos, Direction.UP);
                        BlockState cover = chunk.getBlockState(coverPos);
                        BlockState result;
                        if (!mossSurvives(chunk, state, pos, cover, coverPos)) {
                            result = moss.convertState;
                        } else if (state.hasProperty(BlockStateProperties.SNOWY)) {
                            result = state.setValue(BlockStateProperties.SNOWY, cover.is(BlockTags.SNOW));
                        } else {
                            continue;
                        }
                        if (result != state) {
                            chunk.setBlockState(pos, result, false);
                        }
                    }
                }
            }
        }
    }

    private static boolean mossSurvives(ChunkAccess chunk, BlockState state, BlockPos pos, BlockState cover, BlockPos coverPos) {
        if (cover.is(Blocks.SNOW) && cover.getValue(SnowLayerBlock.LAYERS) == 1) {
            return true;
        }
        if (cover.getFluidState().getAmount() == 8) {
            return false;
        }
        return LightEngine.getLightBlockInto(chunk, state, pos, cover, coverPos, Direction.UP, cover.getLightBlock(chunk, coverPos)) < 15;
    }

    public static void apply(WorldGenLevel level, ChunkAccess chunk, ChunkGenerator generator, StructureManager structureManager) {
        if (!(level instanceof WorldGenRegion region)) {
            return;
        }
        long settleStart = Timing.start();
        GaleSanctumBlend.settle(chunk, region.getLevel().getChunkSource().randomState());
        Timing.end(Timing.SETTLE, settleStart);
        long plansStart = Timing.start();
        List<GaleSanctumPlans.Plan> plans = GaleSanctumPlans.forChunk(region, generator);
        Timing.end(Timing.PLANS, plansStart);
        if (!plans.isEmpty()) {
            long foreignStart = Timing.start();
            List<BoundingBox> foreign = foreignPieces(region, structureManager, chunk.getPos());
            Timing.end(Timing.FOREIGN, foreignStart);
            long shapeStart = Timing.start();
            for (GaleSanctumPlans.Plan plan : plans) {
                shape(region, chunk, generator, plan, foreign);
            }
            CryptTerrain.refreshHeightmaps(chunk);
            Timing.end(Timing.SHAPE, shapeStart);
            Timing.active();
        }
        Timing.chunk();
    }

    private static boolean isForeign(Structure structure, RegistryAccess registryAccess) {
        return !GaleSanctumPlans.isMainShrine(structure, registryAccess) && !(structure instanceof GaleSanctumExpansionStructure) && structure.step() == GenerationStep.Decoration.SURFACE_STRUCTURES;
    }

    private static List<BoundingBox> foreignPieces(WorldGenRegion region, StructureManager structureManager, ChunkPos chunkPos) {
        List<BoundingBox> boxes = new ArrayList<>();
        Set<StructureStart> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        for (int dx = -FOREIGN_SEARCH_CHUNKS; dx <= FOREIGN_SEARCH_CHUNKS; dx++) {
            for (int dz = -FOREIGN_SEARCH_CHUNKS; dz <= FOREIGN_SEARCH_CHUNKS; dz++) {
                if (!region.hasChunk(chunkPos.x + dx, chunkPos.z + dz)) {
                    continue;
                }
                ChunkAccess neighbour;
                try {
                    neighbour = region.getChunk(chunkPos.x + dx, chunkPos.z + dz);
                } catch (RuntimeException ignored) {
                    continue;
                }
                for (Map.Entry<Structure, StructureStart> entry : neighbour.getAllStarts().entrySet()) {
                    if (isForeign(entry.getKey(), region.registryAccess()) && entry.getValue().isValid() && seen.add(entry.getValue())) {
                        collectForeign(entry.getValue(), chunkPos, boxes);
                    }
                }
            }
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                ChunkPos neighbour = new ChunkPos(chunkPos.x + dx, chunkPos.z + dz);
                if (!region.hasChunk(neighbour.x, neighbour.z)) {
                    continue;
                }
                List<StructureStart> starts;
                try {
                    starts = structureManager.startsForStructure(neighbour, structure -> isForeign(structure, region.registryAccess()));
                } catch (RuntimeException ignored) {
                    continue;
                }
                for (StructureStart start : starts) {
                    if (seen.add(start)) {
                        collectForeign(start, chunkPos, boxes);
                    }
                }
            }
        }
        return boxes;
    }

    private static void collectForeign(StructureStart start, ChunkPos chunkPos, List<BoundingBox> boxes) {
        int reach = PROTECT_MARGIN + PROTECT_FADE + 2;
        for (StructurePiece piece : start.getPieces()) {
            BoundingBox box = piece.getBoundingBox();
            if (box.maxX() >= chunkPos.getMinBlockX() - reach && box.minX() <= chunkPos.getMaxBlockX() + reach
                    && box.maxZ() >= chunkPos.getMinBlockZ() - reach && box.minZ() <= chunkPos.getMaxBlockZ() + reach) {
                boxes.add(box);
            }
        }
    }

    private static double protection(List<BoundingBox> foreign, int x, int z) {
        double weight = 1.0D;
        for (BoundingBox box : foreign) {
            int dx = x < box.minX() ? box.minX() - x : x > box.maxX() ? x - box.maxX() : 0;
            int dz = z < box.minZ() ? box.minZ() - z : z > box.maxZ() ? z - box.maxZ() : 0;
            double distance = Math.sqrt(dx * dx + dz * dz);
            double t = Mth.clamp((distance - PROTECT_MARGIN) / PROTECT_FADE, 0.0D, 1.0D);
            weight = Math.min(weight, t * t * (3.0D - 2.0D * t));
        }
        return weight;
    }

    private static final int NONE = Integer.MIN_VALUE;
    private static final double BANK_SLOPE = 0.7D;
    private static final int BANK_FLAT = 2;
    private static final int BANK_REACH = 32;
    private static final double CAP_FADE_RATE = 2.0D;

    record Slope(GaleSanctumPlans.Footprint nearestFootprint, double nearest, int floorY, int cap, double steepRate,
                 double gentleRate, double steepDrop, double steepLength, double windsweptTop, double windsweptLength,
                 double beyond, double d) {
        double footStart() {
            return this.steepLength + this.windsweptLength;
        }
    }

    @Nullable
    static Slope slope(GaleSanctumPlans.Plan plan, int x, int z, double[] distances, int limit) {
        List<GaleSanctumPlans.Footprint> footprints = plan.footprints();
        double nearest = Double.MAX_VALUE;
        GaleSanctumPlans.Footprint nearestFootprint = null;
        for (int i = 0; i < footprints.size(); i++) {
            distances[i] = footprints.get(i).distanceTo(x, z);
            if (distances[i] < nearest) {
                nearest = distances[i];
                nearestFootprint = footprints.get(i);
            }
        }
        if (nearest > limit || nearestFootprint == null) {
            return null;
        }
        double weightSum = 0.0D;
        double floorSum = 0.0D;
        int cap = Integer.MAX_VALUE;
        boolean stairs = nearestFootprint.stairs;
        double margin = stairs ? STAIR_MARGIN : PLATEAU_MARGIN;
        boolean hard = stairs ? nearest <= margin : nearest <= 0.0D;
        for (int i = 0; i < footprints.size(); i++) {
            double extra = distances[i] - nearest;
            GaleSanctumPlans.Footprint footprint = footprints.get(i);
            if (hard) {
                if (extra <= 0.0D) {
                    weightSum = 1.0D;
                    floorSum = footprint.floorAt(x, z);
                }
                continue;
            }
            if (extra <= BLEND_DISTANCE) {
                double w = 1.0D - extra / (BLEND_DISTANCE + 0.5D);
                w *= w;
                weightSum += w;
                floorSum += w * footprint.floorAt(x, z);
            }
            if (distances[i] <= BANK_REACH && extra <= BLEND_DISTANCE + BANK_FLAT) {
                cap = Math.min(cap, footprint.floorAt(x, z) + (int) Math.floor(Math.max(0.0D, distances[i] - BANK_FLAT) * BANK_SLOPE));
            }
        }
        int floorY = (int) Math.round(floorSum / weightSum);
        long seed = plan.seed();
        int snowLine = plan.summitY() - SNOW_BAND;
        int peaksFoot = snowLine - PEAKS_BAND;
        double steepRate = STEEP_RATE_MIN + (STEEP_RATE_MAX - STEEP_RATE_MIN) * unit(perlin(seed ^ 0x3A9D51C7E2B86F04L, x * 0.02D, z * 0.02D));
        double gentleRate = gentleRate(seed, x, z);
        double footLength = FOOT_LENGTH * (0.7D + 0.6D * unit(perlin(seed ^ 0x1C9E5A3F7D2B8460L, x * 0.02D, z * 0.02D)));
        double steepDrop = Math.max(0.0D, floorY - snowLine);
        double steepLength = steepDrop / steepRate;
        double windsweptTop = Math.min(floorY, snowLine);
        double windsweptLength = Math.max(0.0D, windsweptTop - peaksFoot) / gentleRate;
        double total = steepLength + windsweptLength + footLength;
        double beyond = nearest - margin;
        double warp = beyond <= 0.0D ? 0.0D : boundaryOffset(seed, x, z) * total * EDGE_WARP * Math.min(1.0D, beyond / 20.0D);
        double d = Math.max(0.0D, beyond - warp);
        return new Slope(nearestFootprint, nearest, floorY, cap, steepRate, gentleRate, steepDrop, steepLength, windsweptTop, windsweptLength, beyond, d);
    }

    public static int footReach(GaleSanctumPlans.Plan plan) {
        return plan.reach() + FOOT_BLEND_MAX;
    }

    private static double profileSpan(GaleSanctumPlans.Plan plan) {
        double maxFloor = Double.NEGATIVE_INFINITY;
        for (GaleSanctumPlans.Footprint footprint : plan.footprints()) {
            double floor = Math.max(footprint.floorY, footprint.floorY + Math.max(0, footprint.height - 11));
            maxFloor = Math.max(maxFloor, floor);
        }
        int snowLine = plan.summitY() - SNOW_BAND;
        int peaksFoot = snowLine - PEAKS_BAND;
        double steepDrop = Math.max(0.0D, maxFloor - snowLine);
        double steepLength = steepDrop / STEEP_RATE_MIN;
        double windsweptTop = Math.min(maxFloor, snowLine);
        double windsweptLength = Math.max(0.0D, windsweptTop - peaksFoot) / GENTLE_RATE_MIN;
        return steepLength + windsweptLength + FOOT_LENGTH * 1.3D;
    }

    static double coveredDistance(GaleSanctumPlans.Plan plan, int x, int z) {
        return FootField.of(plan).coveredDistance(x, z);
    }

    private static boolean biomeExact(FootField field, long seed, Column column, int x, int z) {
        Slope slope = column.slope;
        if (slope == null) {
            return false;
        }
        if (slope.beyond() <= 0.0D || slope.d() <= slope.footStart() + biomeFringe(seed, x, z) - BIOME_FRINGE_BASE) {
            return true;
        }
        return field.biomeHoleNear(x, z);
    }

    @Nullable
    public static double[] foot(GaleSanctumPlans.Plan plan, int x, int z, double dd, int ground) {
        if (Double.isNaN(dd)) {
            return null;
        }
        long seed = plan.seed();
        int peaksFoot = plan.summitY() - SNOW_BAND - PEAKS_BAND;
        if (dd <= 0.0D) {
            return new double[]{1.0D, peaksFoot};
        }
        double length = FOOT_BLEND * (0.75D + 0.5D * unit(perlin(seed ^ 0x4A7C2E9B1D5F3068L, x * 0.01D, z * 0.01D)));
        if (dd >= length) {
            return null;
        }
        double t = dd / length;
        double weight = 1.0D - t * t * (3.0D - 2.0D * t);
        double rate = gentleRate(seed, x, z);
        double relief = perlin(seed ^ 0x58E1B3D97A2C4F06L, x * 0.025D, z * 0.025D)
                * FOOT_RELIEF * Math.min(1.0D, dd / 16.0D) * (1.0D - t);
        double height = peaksFoot - rate * dd + relief;
        double natural = smooth01(Mth.clamp((dd - FOOT_NATURAL_START) / FOOT_NATURAL_LENGTH, 0.0D, 1.0D));
        return new double[]{weight, Mth.lerp(natural, height, ground)};
    }

    private static final class FootField {
        private static final int STEP = 4;
        private static final Map<GaleSanctumPlans.Plan, FootField> FIELDS = new com.google.common.collect.MapMaker().weakKeys().makeMap();
        private final int minX;
        private final int minZ;
        private final int width;
        private final int depth;
        private final float[] distance;
        private final boolean[] biome;
        private final boolean[] hole;

        static FootField of(GaleSanctumPlans.Plan plan) {
            FootField field = FIELDS.get(plan);
            if (field == null) {
                synchronized (plan) {
                    field = FIELDS.get(plan);
                    if (field == null) {
                        field = new FootField(plan);
                        FIELDS.put(plan, field);
                    }
                }
            }
            return field;
        }

        private FootField(GaleSanctumPlans.Plan plan) {
            long timingStart = Timing.start();
            double underReach = Math.min(plan.reach(), PLATEAU_MARGIN + 1.3D * profileSpan(plan));
            int margin = (int) Math.ceil(underReach) + FOOT_BLEND_MAX + 2 * STEP;
            BoundingBox hull = plan.hull();
            this.minX = Math.floorDiv(hull.minX() - margin, STEP) * STEP;
            this.minZ = Math.floorDiv(hull.minZ() - margin, STEP) * STEP;
            this.width = (hull.maxX() + margin - this.minX) / STEP + 1;
            this.depth = (hull.maxZ() + margin - this.minZ) / STEP + 1;
            double[] squared = new double[this.width * this.depth];
            boolean[] raw = new boolean[squared.length];
            boolean[] biomeRaw = new boolean[squared.length];
            boolean[] core = new boolean[squared.length];
            double[] distances = new double[plan.footprints().size()];
            int reach = plan.reach();
            long seed = plan.seed();
            for (int gx = 0; gx < this.width; gx++) {
                for (int gz = 0; gz < this.depth; gz++) {
                    int x = this.minX + gx * STEP;
                    int z = this.minZ + gz * STEP;
                    Slope slope = slope(plan, x, z, distances, reach);
                    boolean center = slope != null && slope.beyond() <= 0.0D;
                    int index = gx * this.depth + gz;
                    raw[index] = center || slope != null && slope.d() <= slope.footStart();
                    biomeRaw[index] = center || slope != null && slope.d() <= slope.footStart() + biomeFringe(seed, x, z) - BIOME_FRINGE_BASE;
                    core[index] = center;
                }
            }
            boolean[] kept = connected(raw, core, this.width, this.depth);
            this.biome = connected(biomeRaw, core, this.width, this.depth);
            this.hole = enclosedHoles(this.biome, this.width, this.depth);
            for (int i = 0; i < squared.length; i++) {
                squared[i] = kept[i] ? 0.0D : Double.POSITIVE_INFINITY;
            }
            transform(squared, this.width, this.depth);
            this.distance = new float[squared.length];
            for (int i = 0; i < squared.length; i++) {
                this.distance[i] = (float) (Math.sqrt(squared[i]) * STEP);
            }
            Timing.footField(timingStart, this.width * this.depth);
        }

        private static boolean[] connected(boolean[] raw, boolean[] core, int width, int depth) {
            boolean[] kept = new boolean[raw.length];
            int[] queue = new int[raw.length];
            int head = 0;
            int tail = 0;
            for (int i = 0; i < raw.length; i++) {
                if (core[i]) {
                    kept[i] = true;
                    queue[tail++] = i;
                }
            }
            if (tail == 0) {
                return raw;
            }
            while (head < tail) {
                int index = queue[head++];
                int gx = index / depth;
                int gz = index - gx * depth;
                for (int dx = -1; dx <= 1; dx++) {
                    int nx = gx + dx;
                    if (nx < 0 || nx >= width) {
                        continue;
                    }
                    for (int dz = -1; dz <= 1; dz++) {
                        int nz = gz + dz;
                        if (nz < 0 || nz >= depth) {
                            continue;
                        }
                        int next = nx * depth + nz;
                        if (raw[next] && !kept[next]) {
                            kept[next] = true;
                            queue[tail++] = next;
                        }
                    }
                }
            }
            return kept;
        }

        private static boolean[] enclosedHoles(boolean[] biome, int width, int depth) {
            boolean[] open = new boolean[biome.length];
            int[] queue = new int[biome.length];
            int head = 0;
            int tail = 0;
            for (int gx = 0; gx < width; gx++) {
                int a = gx * depth;
                int b = a + depth - 1;
                if (!biome[a] && !open[a]) {
                    open[a] = true;
                    queue[tail++] = a;
                }
                if (!biome[b] && !open[b]) {
                    open[b] = true;
                    queue[tail++] = b;
                }
            }
            for (int gz = 0; gz < depth; gz++) {
                int a = gz;
                int b = (width - 1) * depth + gz;
                if (!biome[a] && !open[a]) {
                    open[a] = true;
                    queue[tail++] = a;
                }
                if (!biome[b] && !open[b]) {
                    open[b] = true;
                    queue[tail++] = b;
                }
            }
            while (head < tail) {
                int index = queue[head++];
                int gx = index / depth;
                int gz = index - gx * depth;
                for (int dx = -1; dx <= 1; dx++) {
                    int nx = gx + dx;
                    if (nx < 0 || nx >= width) {
                        continue;
                    }
                    for (int dz = -1; dz <= 1; dz++) {
                        int nz = gz + dz;
                        if (nz < 0 || nz >= depth) {
                            continue;
                        }
                        int next = nx * depth + nz;
                        if (!biome[next] && !open[next]) {
                            open[next] = true;
                            queue[tail++] = next;
                        }
                    }
                }
            }
            boolean[] hole = new boolean[biome.length];
            for (int i = 0; i < biome.length; i++) {
                if (!biome[i] && !open[i]) {
                    biome[i] = true;
                    hole[i] = true;
                }
            }
            return hole;
        }

        private double sample(float[] field, int x, int z) {
            double fx = (x - this.minX) / (double) STEP;
            double fz = (z - this.minZ) / (double) STEP;
            int gx = Mth.floor(fx);
            int gz = Mth.floor(fz);
            if (gx < 0 || gz < 0 || gx + 1 >= this.width || gz + 1 >= this.depth) {
                return Double.NaN;
            }
            double tx = fx - gx;
            double tz = fz - gz;
            double d00 = field[gx * this.depth + gz];
            double d10 = field[(gx + 1) * this.depth + gz];
            double d01 = field[gx * this.depth + gz + 1];
            double d11 = field[(gx + 1) * this.depth + gz + 1];
            if (Double.isInfinite(d00) || Double.isInfinite(d10) || Double.isInfinite(d01) || Double.isInfinite(d11)) {
                return Double.NaN;
            }
            return Mth.lerp(tz, Mth.lerp(tx, d00, d10), Mth.lerp(tx, d01, d11));
        }

        double coveredDistance(int x, int z) {
            return sample(this.distance, x, z);
        }

        boolean biomeZone(int x, int z) {
            int gx = Math.floorDiv(x - this.minX, STEP);
            int gz = Math.floorDiv(z - this.minZ, STEP);
            if (gx < 0 || gz < 0 || gx >= this.width || gz >= this.depth) {
                return false;
            }
            return this.biome[gx * this.depth + gz];
        }

        boolean biomeInterior(int x, int z) {
            int gx = Math.floorDiv(x - this.minX, STEP);
            int gz = Math.floorDiv(z - this.minZ, STEP);
            for (int dx = -1; dx <= 1; dx++) {
                int nx = gx + dx;
                if (nx < 0 || nx >= this.width) {
                    return false;
                }
                for (int dz = -1; dz <= 1; dz++) {
                    int nz = gz + dz;
                    if (nz < 0 || nz >= this.depth) {
                        return false;
                    }
                    if (!this.biome[nx * this.depth + nz]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean biomeNear(int x, int z) {
            int gx = Math.floorDiv(x - this.minX, STEP);
            int gz = Math.floorDiv(z - this.minZ, STEP);
            for (int dx = -2; dx <= 2; dx++) {
                int nx = gx + dx;
                if (nx < 0 || nx >= this.width) {
                    continue;
                }
                for (int dz = -2; dz <= 2; dz++) {
                    int nz = gz + dz;
                    if (nz < 0 || nz >= this.depth) {
                        continue;
                    }
                    if (this.biome[nx * this.depth + nz]) {
                        return true;
                    }
                }
            }
            return false;
        }

        boolean biomeHoleNear(int x, int z) {
            int gx = Math.floorDiv(x - this.minX, STEP);
            int gz = Math.floorDiv(z - this.minZ, STEP);
            for (int dx = -1; dx <= 1; dx++) {
                int nx = gx + dx;
                if (nx < 0 || nx >= this.width) {
                    continue;
                }
                for (int dz = -1; dz <= 1; dz++) {
                    int nz = gz + dz;
                    if (nz < 0 || nz >= this.depth) {
                        continue;
                    }
                    if (this.hole[nx * this.depth + nz]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private static void transform(double[] grid, int width, int depth) {
            double[] line = new double[Math.max(width, depth)];
            double[] out = new double[line.length];
            int[] hulls = new int[line.length];
            double[] bounds = new double[line.length + 1];
            for (int gx = 0; gx < width; gx++) {
                for (int gz = 0; gz < depth; gz++) {
                    line[gz] = grid[gx * depth + gz];
                }
                transform1d(line, depth, out, hulls, bounds);
                for (int gz = 0; gz < depth; gz++) {
                    grid[gx * depth + gz] = out[gz];
                }
            }
            for (int gz = 0; gz < depth; gz++) {
                for (int gx = 0; gx < width; gx++) {
                    line[gx] = grid[gx * depth + gz];
                }
                transform1d(line, width, out, hulls, bounds);
                for (int gx = 0; gx < width; gx++) {
                    grid[gx * depth + gz] = out[gx];
                }
            }
        }

        private static void transform1d(double[] f, int n, double[] out, int[] hulls, double[] bounds) {
            int k = -1;
            for (int q = 0; q < n; q++) {
                if (Double.isInfinite(f[q])) {
                    continue;
                }
                while (k >= 0) {
                    int p = hulls[k];
                    double s = ((f[q] + q * (double) q) - (f[p] + p * (double) p)) / (2.0D * (q - p));
                    if (s <= bounds[k]) {
                        k--;
                    } else {
                        break;
                    }
                }
                k++;
                hulls[k] = q;
                bounds[k] = k == 0 ? Double.NEGATIVE_INFINITY : ((f[q] + q * (double) q) - (f[hulls[k - 1]] + hulls[k - 1] * (double) hulls[k - 1])) / (2.0D * (q - hulls[k - 1]));
                bounds[k + 1] = Double.POSITIVE_INFINITY;
            }
            if (k < 0) {
                Arrays.fill(out, 0, n, Double.POSITIVE_INFINITY);
                return;
            }
            int j = 0;
            for (int q = 0; q < n; q++) {
                while (bounds[j + 1] < q) {
                    j++;
                }
                double dq = q - hulls[j];
                out[q] = dq * dq + f[hulls[j]];
            }
        }
    }

    private static final class Column {
        boolean active;
        double nearest;
        int naturalY;
        int surfaceY;
        int waterTop = NONE;
        int cap = Integer.MAX_VALUE;
        int target;
        boolean stairs;
        boolean paint;
        boolean core;
        boolean feather;
        boolean rockFace;
        Slope slope;
        double protect = 1.0D;
    }

    private static void shape(WorldGenRegion region, ChunkAccess chunk, ChunkGenerator generator, GaleSanctumPlans.Plan plan, List<BoundingBox> foreign) {
        ChunkPos chunkPos = chunk.getPos();
        BoundingBox hull = plan.hull();
        int gapX = Math.max(0, Math.max(hull.minX() - chunkPos.getMaxBlockX(), chunkPos.getMinBlockX() - hull.maxX()));
        int gapZ = Math.max(0, Math.max(hull.minZ() - chunkPos.getMaxBlockZ(), chunkPos.getMinBlockZ() - hull.maxZ()));
        if (gapX > 0 || gapZ > 0) {
            double skip = (PLATEAU_MARGIN + FOOT_PAINT + PAINT_MEANDER + FEATHER_REACH + 1.3D * profileSpan(plan)) / 0.82D;
            if (Math.sqrt(gapX * (double) gapX + gapZ * (double) gapZ) - 3.0D > skip) {
                return;
            }
        }
        int minBuildY = chunk.getMinBuildHeight();
        int maxY = chunk.getMaxBuildHeight() - 1;
        int reach = plan.reach();
        int snowLine = plan.summitY() - SNOW_BAND;
        int peaksFoot = snowLine - PEAKS_BAND;
        long seed = plan.seed();
        FootField field = FootField.of(plan);
        double spineAxis = spineAngle(plan);
        int spineCount = spineCount(plan);
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        List<GaleSanctumPlans.Footprint> footprints = plan.footprints();
        double[] distances = new double[footprints.size()];
        Column[][] grid = new Column[20][20];
        int originX = chunkPos.getMinBlockX() - 2;
        int originZ = chunkPos.getMinBlockZ() - 2;
        WaterProfile water = null;
        long gridStart = Timing.start();

        for (int gx = 0; gx < 20; gx++) {
            for (int gz = 0; gz < 20; gz++) {
                Column column = new Column();
                grid[gx][gz] = column;
                int x = originX + gx;
                int z = originZ + gz;
                boolean inside = gx >= 2 && gx <= 17 && gz >= 2 && gz <= 17;

                Slope slope = slope(plan, x, z, distances, reach);
                if (slope == null) {
                    continue;
                }
                column.slope = slope;
                double beyond = slope.beyond();
                double d = slope.d();
                if (beyond > 0.0D && d >= slope.footStart() + FOOT_PAINT + paintMeander(seed, x, z)) {
                    continue;
                }
                double nearest = slope.nearest();
                int floorY = slope.floorY();

                int sx = inside ? x : Mth.clamp(x, chunkPos.getMinBlockX(), chunkPos.getMaxBlockX());
                int sz = inside ? z : Mth.clamp(z, chunkPos.getMinBlockZ(), chunkPos.getMaxBlockZ());
                int surfaceY = Mth.clamp(heightAt(region, chunk, true, sx, sz), minBuildY, maxY);
                int naturalY = findNaturalTerrainY(region, chunk, true, sx, sz, surfaceY, minBuildY, cursor);
                int lift = floorY - naturalY;
                if (lift == 0 && nearest > PLATEAU_MARGIN) {
                    continue;
                }
                if (water == null) {
                    long waterStart = Timing.start();
                    water = WaterProfile.sample(region, chunk, chunkPos, minBuildY);
                    Timing.end(Timing.WATER, waterStart);
                }
                column.active = true;
                column.nearest = nearest;
                column.slope = slope;
                column.naturalY = naturalY;
                column.surfaceY = surfaceY;
                column.cap = slope.cap();
                column.waterTop = water.surface(x, z);
                column.stairs = slope.nearestFootprint() != null && slope.nearestFootprint().stairs;
            }
        }

        int[][] smoothNatural = new int[20][20];
        for (int gx = 0; gx < 20; gx++) {
            for (int gz = 0; gz < 20; gz++) {
                Column column = grid[gx][gz];
                if (!column.active) {
                    smoothNatural[gx][gz] = NONE;
                    continue;
                }
                double sum = 0.0D;
                double weights = 0.0D;
                for (int dx = -2; dx <= 2; dx++) {
                    int nx = gx + dx;
                    if (nx < 0 || nx >= 20) {
                        continue;
                    }
                    for (int dz = -2; dz <= 2; dz++) {
                        int nz = gz + dz;
                        if (nz < 0 || nz >= 20) {
                            continue;
                        }
                        Column other = grid[nx][nz];
                        int ax = Math.abs(dx);
                        int az = Math.abs(dz);
                        double w = ax == 0 && az == 0 ? 24.0D
                                : ax + az == 1 ? 4.0D
                                : ax == 1 && az == 1 ? 2.0D
                                : ax + az == 2 ? 1.0D : 0.5D;
                        sum += w * (other.active ? other.naturalY : column.naturalY);
                        weights += w;
                    }
                }
                smoothNatural[gx][gz] = (int) Math.round(sum / weights);
            }
        }

        for (int gx = 0; gx < 20; gx++) {
            for (int gz = 0; gz < 20; gz++) {
                Column column = grid[gx][gz];
                if (!column.active) {
                    continue;
                }
                int x = originX + gx;
                int z = originZ + gz;
                int naturalY = column.naturalY;
                int smoothY = smoothNatural[gx][gz];
                Slope slope = column.slope;
                double beyond = slope.beyond();
                double d = slope.d();
                GaleSanctumPlans.Footprint nearestFootprint = slope.nearestFootprint();
                double nearest = slope.nearest();
                int cap = column.cap;
                int floorY = slope.floorY();

                boolean pastProfile = beyond > 0.0D && d > slope.footStart();
                int targetY;
                if (beyond <= 0.0D) {
                    targetY = floorY;
                } else if (pastProfile) {
                    targetY = naturalY;
                } else {
                    double wild = wildness(seed, x, z) * Math.min(1.0D, beyond / 10.0D);
                    double boost = 1.0D + (WILD_BOOST - 1.0D) * wild;
                    double fade = Math.min(1.0D, beyond / (nearestFootprint != null && nearestFootprint.stairs ? STAIR_FADE : 8.0D));
                    double stairScale = nearestFootprint != null && nearestFootprint.stairs ? 0.35D : 1.0D;
                    double footStart = slope.footStart();
                    double steepRate = slope.steepRate();
                    double gentleRate = slope.gentleRate();
                    double steepDrop = slope.steepDrop();
                    double steepLength = slope.steepLength();
                    double windsweptTop = slope.windsweptTop();
                    double shoulder = steepDrop <= 0.0D ? 0.0D
                            : Math.min(SHOULDER, Math.max(0.0D, footStart - steepLength));
                    double rockEnd = steepLength + shoulder * 0.5D;
                    double h;
                    if (d <= rockEnd) {
                        h = shoulder > 0.0D && d < shoulder
                                ? floorY - steepRate * d * d / (2.0D * shoulder)
                                : floorY - steepRate * (d - shoulder * 0.5D);
                    } else {
                        h = windsweptTop - gentleRate * (d - rockEnd);
                        if (shoulder > 0.0D) {
                            h -= gentleRate * shoulder * 0.5D * (d - rockEnd) / Math.max(1.0D, footStart - rockEnd);
                        }
                    }
                    double cragIn = smooth01(Mth.clamp((d - 2.0D) / (shoulder + 16.0D), 0.0D, 1.0D));
                    double cragOut = 1.0D - smooth01(Mth.clamp((d - (rockEnd - CRAG_BLEND)) / (2.0D * CRAG_BLEND), 0.0D, 1.0D));
                    double edgeOut = 1.0D - smooth01(Mth.clamp((d - (footStart - EDGE_BLEND)) / EDGE_BLEND, 0.0D, 1.0D));
                    double cragWindow = cragIn * cragOut * edgeOut;
                    double reliefWindow = (1.0D - cragOut) * edgeOut;
                    double spineWindow = smooth01(Mth.clamp((d - shoulder) / SPINE_FADE, 0.0D, 1.0D)) * edgeOut;
                    if (steepDrop > 0.0D && cragWindow > 0.0D) {
                        for (int i = 0; i < footprints.size(); i++) {
                            distances[i] = footprints.get(i).distanceTo(x, z);
                        }
                        double dirX = 0.0D;
                        double dirZ = 0.0D;
                        double dirWeight = 0.0D;
                        for (int i = 0; i < footprints.size(); i++) {
                            double extra = distances[i] - nearest;
                            if (extra > 16.0D) {
                                continue;
                            }
                            GaleSanctumPlans.Footprint footprint = footprints.get(i);
                            double ox = x < footprint.minX ? x - footprint.minX : x > footprint.maxX ? x - footprint.maxX : 0.0D;
                            double oz = z < footprint.minZ ? z - footprint.minZ : z > footprint.maxZ ? z - footprint.maxZ : 0.0D;
                            double length = Math.sqrt(ox * ox + oz * oz);
                            if (length < 1.0E-6D) {
                                continue;
                            }
                            double stepX = 0.82D * ox / length;
                            double stepZ = 0.82D * oz / length;
                            double ax = Math.abs(ox);
                            double az = Math.abs(oz);
                            if (ax > az) {
                                stepX += 0.18D * Math.signum(ox);
                            } else if (az > ax) {
                                stepZ += 0.18D * Math.signum(oz);
                            }
                            double weight = 1.0D - extra / 16.0D;
                            weight *= weight;
                            dirX += stepX * weight;
                            dirZ += stepZ * weight;
                            dirWeight += weight;
                        }
                        double length = Math.sqrt(dirX * dirX + dirZ * dirZ);
                        if (dirWeight > 0.0D && length > 1.0E-6D) {
                            dirX /= length;
                            dirZ /= length;
                            double u = x * dirX + z * dirZ;
                            double v = -x * dirZ + z * dirX;
                            double coarse = 1.0D - 2.0D * Math.abs(perlin(seed ^ 0x5E8C1A7D3B9F2046L, u * 0.011D, v * 0.05D));
                            double fine = 1.0D - 2.0D * Math.abs(perlin(seed ^ 0x9D3F7B2E6A1C8450L, u * 0.028D, v * 0.12D));
                            double crag = Mth.clamp(coarse * 0.72D + fine * 0.28D - 0.32D, -1.0D, 1.0D);
                            double amplitude = (4.0D + 3.5D * Math.min(1.0D, steepDrop / 45.0D)) * boost * fade * stairScale;
                            h += crag * amplitude * cragWindow;
                        }
                    }
                    h += relief(seed, x, z) * 1.8D * boost * fade * stairScale * reliefWindow;
                    h += spine(seed, x, z, spineAxis, spineCount) * SPINE_AMPLITUDE * fade * stairScale * spineWindow;
                    double half = Math.max(1.0D, (footStart - rockEnd) * 0.5D);
                    double envelope = Mth.clamp((d - rockEnd) / half, 0.0D, 1.0D) * Mth.clamp((footStart - d) / half, 0.0D, 1.0D);
                    h += (perlin(seed ^ 0x3C8F1A7D5B2E9640L, x * 0.012D, z * 0.012D) * PROFILE_ROLL
                            + perlin(seed ^ 0x7E2B9D4C1A6F8350L, x * 0.03D, z * 0.03D) * PROFILE_ROLL_FINE) * envelope;
                    h += perlin(seed ^ 0x1F6C9B3D7A2E5840L, x * 0.013D, z * 0.013D) * 4.0D * fade * stairScale * edgeOut;
                    double drop = Math.max(0.0D, smoothY - h);
                    double edgeBand = Math.min(140.0D, EDGE_BLEND + drop * 0.9D);
                    double edge = smooth01(Mth.clamp((d - (footStart - edgeBand)) / edgeBand, 0.0D, 1.0D));
                    column.feather = edge > 0.0D;
                    if (edge > 0.0D) {
                        h = Mth.lerp(edge, h, smoothY);
                    }
                    double cut = naturalY - h;
                    if (cut > 0.0D) {
                        double span = Math.max(1.0D, Math.min(footStart - rockEnd, 16.0D + 0.8D * cut));
                        double restore = smooth01(Mth.clamp((d - rockEnd) / span, 0.0D, 1.0D));
                        h += cut * restore;
                    }
                    targetY = (int) Math.round(h);
                }
                if (targetY < naturalY && column.waterTop == NONE) {
                    int bank = water.bankFloor(x, z);
                    if (bank != NONE) {
                        targetY = Math.max(targetY, Math.min(naturalY, bank));
                    }
                }
                double capGap = Math.max(0.0D, (double) floorY - cap);
                int effectiveCap = cap;
                if (capGap > 0.0D) {
                    double capReach = Math.max(1.0D, capGap / CAP_FADE_RATE);
                    double capT = smooth01(Mth.clamp(beyond / capReach, 0.0D, 1.0D));
                    effectiveCap = (int) Math.round(Mth.lerp(capT, floorY, cap));
                }
                column.target = Math.min(targetY, effectiveCap);
                column.cap = effectiveCap;
                column.paint = beyond <= 0.0D || Math.abs(column.target - column.naturalY) > 2;
                column.core = beyond <= 0.0D;
                column.rockFace = beyond <= 0.0D || d <= slope.footStart() - 8.0D;
            }
        }
        Timing.end(Timing.GRID, gridStart);

        long protectStart = Timing.start();
        if (!foreign.isEmpty()) {
            for (int gx = 0; gx < 20; gx++) {
                for (int gz = 0; gz < 20; gz++) {
                    Column column = grid[gx][gz];
                    if (!column.active) {
                        continue;
                    }
                    double weight = protection(foreign, originX + gx, originZ + gz);
                    column.protect = weight;
                    if (weight <= 0.0D) {
                        column.active = false;
                        continue;
                    }
                    column.target = (int) Math.round(Mth.lerp(weight, column.naturalY, column.target));
                    column.cap = weight < 1.0D ? Math.max(column.cap, column.target) : column.cap;
                    column.paint = column.paint && Math.abs(column.target - column.naturalY) > 2;
                }
            }
        }
        Timing.end(Timing.PROTECT, protectStart);

        int[][] smoothed = new int[16][16];
        long smoothStart = Timing.start();
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                Column column = grid[lx + 2][lz + 2];
                if (!column.active) {
                    continue;
                }
                if (column.nearest <= PLATEAU_MARGIN) {
                    smoothed[lx][lz] = column.target;
                    continue;
                }
                int radius = 1;
                double sum = 0.0D;
                double weights = 0.0D;
                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        Column other = grid[lx + 2 + dx][lz + 2 + dz];
                        double w = dx == 0 && dz == 0 ? 12.0D : dx == 0 || dz == 0 ? 2.0D : 1.0D;
                        if (other.active) {
                            sum += w * other.target;
                        } else {
                            sum += w * column.target;
                        }
                        weights += w;
                    }
                }
                smoothed[lx][lz] = Math.min((int) Math.round(sum / weights), column.cap);
            }
        }
        Timing.end(Timing.SMOOTH, smoothStart);
        int[][] limited = new int[20][20];
        for (int gx = 0; gx < 20; gx++) {
            for (int gz = 0; gz < 20; gz++) {
                Column column = grid[gx][gz];
                limited[gx][gz] = column.active ? column.target : NONE;
            }
        }
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                if (grid[lx + 2][lz + 2].active) {
                    limited[lx + 2][lz + 2] = smoothed[lx][lz];
                }
            }
        }
        for (int iteration = 0; iteration < 2; iteration++) {
            int[][] source = new int[20][20];
            for (int gx = 0; gx < 20; gx++) {
                System.arraycopy(limited[gx], 0, source[gx], 0, 20);
            }
            for (int gx = 2; gx <= 17; gx++) {
                for (int gz = 2; gz <= 17; gz++) {
                    Column column = grid[gx][gz];
                    if (!column.active || column.nearest <= PLATEAU_MARGIN || column.stairs) {
                        continue;
                    }
                    int low = Integer.MAX_VALUE;
                    int high = Integer.MIN_VALUE;
                    int neighbors = 0;
                    for (int dir = 0; dir < 4; dir++) {
                        int nx = gx + (dir == 0 ? 1 : dir == 1 ? -1 : 0);
                        int nz = gz + (dir == 2 ? 1 : dir == 3 ? -1 : 0);
                        Column other = grid[nx][nz];
                        int value = source[nx][nz];
                        if (!other.active || other.stairs || value == NONE) {
                            continue;
                        }
                        low = Math.min(low, value);
                        high = Math.max(high, value);
                        neighbors++;
                    }
                    if (neighbors == 0) {
                        continue;
                    }
                    int floor = high - MAX_STEP;
                    int ceiling = low + MAX_STEP;
                    int value = source[gx][gz];
                    limited[gx][gz] = floor > ceiling ? (low + high) / 2 : Mth.clamp(value, floor, ceiling);
                }
            }
        }

        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                Column column = grid[lx + 2][lz + 2];
                if (!column.active) {
                    continue;
                }
                column.target = Math.min(limited[lx + 2][lz + 2], column.cap);
                column.paint = column.paint && (column.core || (!column.feather && Math.abs(column.target - column.naturalY) > 5));
            }
        }
        long rebiomeStart = Timing.start();
        rebiome(region, chunk, grid, plan, seed, snowLine);
        Timing.end(Timing.REBIOME, rebiomeStart);

        int seaLevel = generator.getSeaLevel();
        List<TreeSpot> treeSpots = new ArrayList<>();
        int[][] finalTop = new int[16][16];
        for (int[] row : finalTop) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        byte[] snowPlan = new byte[256];
        boolean anyPlan = false;
        long writeStart = Timing.start();
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                Column column = grid[lx + 2][lz + 2];
                if (!column.active) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                int targetY = Mth.clamp(Math.min(limited[lx + 2][lz + 2], column.cap), minBuildY + 1, maxY - 1);
                int naturalY = column.naturalY;
                finalTop[lx][lz] = Integer.MIN_VALUE;
                if (targetY < naturalY) {
                    if (column.waterTop != NONE) {
                        continue;
                    }
                    targetY = Math.max(targetY, Math.min(naturalY, seaLevel + 1));
                    int bank = water.bankFloor(x, z);
                    if (bank != NONE) {
                        targetY = Math.max(targetY, Math.min(naturalY, bank));
                    }
                }
                int localSnowLine = snowLineAt(seed, x, z, snowLine);
                double peaks = peaksShare(seed, column.slope, x, z);
                boolean snowBand = targetY >= localSnowLine;
                boolean shrine = (column.core || targetY >= peaksFoot - BIOME_FLOOR_SLACK)
                        && field.biomeNear(x, z)
                        && (field.biomeInterior(x, z) || biomeExact(field, seed, column, x, z));
                boolean snowySurface = shrine
                        ? snowBand || chunk.getNoiseBiome(x >> 2, targetY >> 2, z >> 2).is(Biomes.JAGGED_PEAKS)
                        : snowySurfaceAt(chunk, x, targetY, z, snowBand);
                if (targetY > naturalY) {
                    raiseColumn(chunk, x, z, naturalY, targetY, column.surfaceY, minBuildY, snowySurface, cursor);
                } else if (targetY < naturalY) {
                    cutColumn(chunk, x, z, naturalY, targetY, column.surfaceY, snowySurface, cursor);
                    int flood = water.floodLevel(x, z);
                    for (int y = targetY + 1; y <= Math.min(flood, maxY); y++) {
                        if (chunk.getBlockState(cursor.set(x, y, z)).isAir()) {
                            chunk.setBlockState(cursor, Blocks.WATER.defaultBlockState(), false);
                        }
                    }
                }
                finalTop[lx][lz] = targetY;
                if (!shrine) {
                    continue;
                }
                snowPlan[lx + lz * 16] = (byte) (snowySurface ? 2 : 1);
                anyPlan = true;
                boolean beyondApron = column.nearest > PLATEAU_MARGIN + 2 && column.protect >= 1.0D;
                BlockState top = chunk.getBlockState(cursor.set(x, targetY, z));
                if (!snowBand && chunk.getNoiseBiome(x >> 2, targetY >> 2, z >> 2).is(Biomes.JAGGED_PEAKS)) {
                    continue;
                }
                if (beyondApron && snowBand && isRocky(seed, x, z) && (top.is(Blocks.GRASS_BLOCK) || top.is(Blocks.SNOW_BLOCK) || top.is(Blocks.DIRT) || top.is(Blocks.PODZOL))) {
                    BlockState outcrop = mountainStone(seed, x, targetY, z, snowLine, peaksFoot);
                    chunk.setBlockState(cursor, outcrop != null ? outcrop : Blocks.STONE.defaultBlockState(), false);
                    continue;
                }
                top = windsweptSurface(chunk, seed, x, targetY, z, top, peaks, snowBand, snowySurface, shrine, cursor);
                if (column.nearest > PLATEAU_MARGIN + MOAT_RADIUS && isTreeSpot(seed, x, z, peaks > 0.5D && !snowBand) && isTreeGround(top)) {
                    ResourceKey<ConfiguredFeature<?, ?>> feature = treeFor(seed, x, z, peaks, snowBand);
                    if (feature != null) {
                        if (top.is(Blocks.SNOW_BLOCK) || top.is(Blocks.POWDER_SNOW)) {
                            chunk.setBlockState(cursor.set(x, targetY, z), ModBlocks.SNOWY_DARK_DIRT.get().defaultBlockState(), false);
                        }
                        treeSpots.add(new TreeSpot(new BlockPos(x, targetY + 1, z), feature));
                        continue;
                    }
                }
                if ((snowBand || peaks > 0.0D) && beyondApron && targetY + 1 <= maxY && chunk.getBlockState(cursor.set(x, targetY + 1, z)).isAir()) {
                    groundCover(chunk, seed, x, targetY + 1, z, top, peaks, cursor);
                }
            }
        }
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                Column column = grid[lx + 2][lz + 2];
                if (column.stairs) {
                    continue;
                }
                if (column.active) {
                    int settled = Mth.clamp(Math.min(limited[lx + 2][lz + 2], column.cap), minBuildY + 1, maxY - 1);
                    if (settled != column.naturalY || column.waterTop != NONE) {
                        continue;
                    }
                }
                Column west = grid[lx + 1][lz + 2];
                Column east = grid[lx + 3][lz + 2];
                Column north = grid[lx + 2][lz + 3];
                Column south = grid[lx + 2][lz + 1];
                if (west.stairs || east.stairs || north.stairs || south.stairs) {
                    continue;
                }
                int westTarget = limited[lx + 1][lz + 2];
                int eastTarget = limited[lx + 3][lz + 2];
                int northTarget = limited[lx + 2][lz + 3];
                int southTarget = limited[lx + 2][lz + 1];
                int ref = NONE;
                if (westTarget != NONE && eastTarget != NONE) {
                    ref = Math.max(westTarget, eastTarget);
                }
                if (northTarget != NONE && southTarget != NONE) {
                    int vertical = Math.max(northTarget, southTarget);
                    ref = ref == NONE ? vertical : Math.min(ref, vertical);
                }
                if (ref == NONE) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                if (!foreign.isEmpty() && protection(foreign, x, z) < 1.0D) {
                    continue;
                }
                int top = Math.max(column.surfaceY, heightOf(chunk, x, z, Heightmap.Types.WORLD_SURFACE_WG, Heightmap.Types.WORLD_SURFACE) - 1);
                if (top - ref <= 2) {
                    continue;
                }
                boolean cold = false;
                boolean blocked = false;
                int scan = Math.max(minBuildY, ref - 6);
                for (int y = top; y >= scan; y--) {
                    BlockState state = chunk.getBlockState(cursor.set(x, y, z));
                    if (state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || !state.getFluidState().isEmpty()) {
                        blocked = true;
                        break;
                    }
                    if (y > ref && (state.is(BlockTags.SNOW) || state.is(BlockTags.ICE))) {
                        cold = true;
                    }
                }
                if (blocked || !cold) {
                    continue;
                }
                int localSnowLine = snowLineAt(seed, x, z, snowLine);
                boolean snowBand = ref >= localSnowLine;
                boolean shrine = (column.core || ref >= peaksFoot - BIOME_FLOOR_SLACK)
                        && field.biomeNear(x, z)
                        && (field.biomeInterior(x, z) || biomeExact(field, seed, column, x, z));
                boolean snowySurface = shrine
                        ? snowBand || chunk.getNoiseBiome(x >> 2, ref >> 2, z >> 2).is(Biomes.JAGGED_PEAKS)
                        : snowySurfaceAt(chunk, x, ref, z, snowBand);
                cutColumn(chunk, x, z, ref, ref, top, snowySurface, cursor);
                finalTop[lx][lz] = ref;
                double nearest = 0.0D;
                if (westTarget != NONE) {
                    nearest = Math.max(nearest, west.nearest);
                }
                if (eastTarget != NONE) {
                    nearest = Math.max(nearest, east.nearest);
                }
                if (northTarget != NONE) {
                    nearest = Math.max(nearest, north.nearest);
                }
                if (southTarget != NONE) {
                    nearest = Math.max(nearest, south.nearest);
                }
                column.nearest = nearest;
                column.rockFace = true;
                if (shrine) {
                    snowPlan[lx + lz * 16] = (byte) (snowySurface ? 2 : 1);
                    anyPlan = true;
                }
            }
        }
        CryptTerrain.refreshHeightmaps(chunk);
        int[][] fringeHeight = new int[24][24];
        int[][] plugGround = new int[24][24];
        boolean[][] fringeSnow = new boolean[24][24];
        for (int gx = 0; gx < 24; gx++) {
            for (int gz = 0; gz < 24; gz++) {
                int fx = chunkPos.getMinBlockX() + gx - 4;
                int fz = chunkPos.getMinBlockZ() + gz - 4;
                boolean inside = fx >= chunkPos.getMinBlockX() && fx <= chunkPos.getMaxBlockX()
                        && fz >= chunkPos.getMinBlockZ() && fz <= chunkPos.getMaxBlockZ();
                int hy = heightAt(region, chunk, inside, fx, fz) - 1;
                BlockState surface = inside ? chunk.getBlockState(cursor.set(fx, hy, fz)) : region.getBlockState(cursor.set(fx, hy, fz));
                if (surface.is(Blocks.SNOW)) {
                    fringeSnow[gx][gz] = true;
                    hy--;
                }
                fringeHeight[gx][gz] = hy;
                int ground = NONE;
                for (int y = hy; y >= minBuildY && y > hy - 8; y--) {
                    BlockState state = stateAt(region, chunk, inside, cursor.set(fx, y, fz));
                    if (state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || !state.getFluidState().isEmpty()) {
                        break;
                    }
                    if (state.is(Blocks.SNOW) || state.is(Blocks.POWDER_SNOW)
                            || !state.isFaceSturdy(inside ? chunk : region, cursor, Direction.UP)) {
                        continue;
                    }
                    ground = y;
                    break;
                }
                plugGround[gx][gz] = ground;
            }
        }
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                Column column = grid[lx + 2][lz + 2];
                if (column.stairs) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                int g = plugGround[lx + 4][lz + 4];
                int west = plugGround[lx + 3][lz + 4];
                int east = plugGround[lx + 5][lz + 4];
                int north = plugGround[lx + 4][lz + 3];
                int south = plugGround[lx + 4][lz + 5];
                if (g == NONE || west == NONE || east == NONE || north == NONE || south == NONE) {
                    continue;
                }
                if (west <= g || east <= g || north <= g || south <= g) {
                    continue;
                }
                int lowest = Math.min(Math.min(west, east), Math.min(north, south));
                if (lowest - g > 2) {
                    continue;
                }
                BlockState base = chunk.getBlockState(cursor.set(x, g, z));
                boolean fluidAbove = !chunk.getFluidState(cursor.set(x, g + 1, z)).isEmpty();
                int snowNeighbors = 0;
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        if ((dx != 0 || dz != 0) && fringeSnow[lx + 4 + dx][lz + 4 + dz]) {
                            snowNeighbors++;
                        }
                    }
                }
                String skip = null;
                if (!column.active && !column.rockFace && !field.biomeZone(x, z)) {
                    skip = "zone";
                } else if (!foreign.isEmpty() && protection(foreign, x, z) < 1.0D) {
                    skip = "protect";
                } else if (!base.isFaceSturdy(chunk, cursor.set(x, g, z), Direction.UP)
                        || base.is(BlockTags.LEAVES) || base.is(BlockTags.LOGS)) {
                    skip = "ground:" + base.getBlock();
                } else if (fluidAbove) {
                    skip = "fluid";
                }
                if (skip != null) {
                    GoetyOminous.LOGGER.info("[galesanctum-pit] skip {} {} g={} low={} snow={} reason={}",
                            x, z, g, lowest, snowNeighbors, skip);
                    continue;
                }
                for (int y = g + 1; y <= lowest; y++) {
                    chunk.setBlockState(cursor.set(x, y, z), Blocks.SNOW_BLOCK.defaultBlockState(), false);
                }
                ensureSnow(chunk, x, lowest, z, cursor);
                fringeHeight[lx + 4][lz + 4] = lowest;
                plugGround[lx + 4][lz + 4] = lowest;
                fringeSnow[lx + 4][lz + 4] = true;
                finalTop[lx][lz] = lowest;
                if (field.biomeNear(x, z) && (field.biomeInterior(x, z) || biomeExact(field, seed, column, x, z))) {
                    snowPlan[lx + lz * 16] = 2;
                    anyPlan = true;
                }
            }
        }
        int[][] fringeErode = new int[24][24];
        int[][] fringeOpen = new int[24][24];
        for (int gx = 2; gx < 22; gx++) {
            for (int gz = 2; gz < 22; gz++) {
                int lo = Integer.MAX_VALUE;
                for (int dx = -2; dx <= 2; dx++) {
                    for (int dz = -2; dz <= 2; dz++) {
                        lo = Math.min(lo, fringeHeight[gx + dx][gz + dz]);
                    }
                }
                fringeErode[gx][gz] = lo;
            }
        }
        for (int gx = 4; gx < 20; gx++) {
            for (int gz = 4; gz < 20; gz++) {
                int hi = Integer.MIN_VALUE;
                for (int dx = -2; dx <= 2; dx++) {
                    for (int dz = -2; dz <= 2; dz++) {
                        hi = Math.max(hi, fringeErode[gx + dx][gz + dz]);
                    }
                }
                fringeOpen[gx][gz] = hi;
            }
        }
        int[] fringeRing = new int[4];
        List<int[]> fringeCuts = new ArrayList<>();
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                Column column = grid[lx + 2][lz + 2];
                if (column.active || column.stairs) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                if (!field.biomeZone(x, z)) {
                    continue;
                }
                if (!foreign.isEmpty() && protection(foreign, x, z) < 1.0D) {
                    continue;
                }
                int top = fringeHeight[lx + 4][lz + 4];
                if (top - fringeOpen[lx + 4][lz + 4] <= 2) {
                    continue;
                }
                fringeRing[0] = fringeHeight[lx + 3][lz + 4];
                fringeRing[1] = fringeHeight[lx + 5][lz + 4];
                fringeRing[2] = fringeHeight[lx + 4][lz + 3];
                fringeRing[3] = fringeHeight[lx + 4][lz + 5];
                Arrays.sort(fringeRing);
                int ref = Math.min(top, fringeRing[1]);
                if (top - ref <= 2) {
                    continue;
                }
                boolean blocked = false;
                int scan = Math.max(minBuildY, ref - 6);
                for (int y = top; y >= scan; y--) {
                    BlockState state = chunk.getBlockState(cursor.set(x, y, z));
                    if (state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || !state.getFluidState().isEmpty()) {
                        blocked = true;
                        break;
                    }
                }
                if (blocked) {
                    continue;
                }
                Holder<Biome> biome = chunk.getNoiseBiome(x >> 2, top >> 2, z >> 2);
                if (!isShrineBiome(biome) && !biome.value().coldEnoughToSnow(new BlockPos(x, top + 1, z))) {
                    continue;
                }
                fringeCuts.add(new int[]{lx, lz, ref, top});
            }
        }
        for (int[] cut : fringeCuts) {
            int lx = cut[0];
            int lz = cut[1];
            int ref = cut[2];
            int top = cut[3];
            int x = chunkPos.getMinBlockX() + lx;
            int z = chunkPos.getMinBlockZ() + lz;
            Column column = grid[lx + 2][lz + 2];
            int localSnowLine = snowLineAt(seed, x, z, snowLine);
            boolean snowBand = ref >= localSnowLine;
            boolean shrine = (column.core || ref >= peaksFoot - BIOME_FLOOR_SLACK)
                    && field.biomeNear(x, z)
                    && (field.biomeInterior(x, z) || biomeExact(field, seed, column, x, z));
            boolean snowySurface = shrine
                    ? snowBand || chunk.getNoiseBiome(x >> 2, ref >> 2, z >> 2).is(Biomes.JAGGED_PEAKS)
                    : snowySurfaceAt(chunk, x, ref, z, snowBand);
            cutColumn(chunk, x, z, ref, ref, top, snowySurface, cursor);
            int snowNeighbors = 0;
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if ((dx != 0 || dz != 0) && fringeSnow[lx + 4 + dx][lz + 4 + dz]) {
                        snowNeighbors++;
                    }
                }
            }
            if (snowNeighbors >= 5) {
                ensureSnow(chunk, x, ref, z, cursor);
            }
            finalTop[lx][lz] = ref;
            grid[lx + 2][lz + 2].rockFace = true;
            if (shrine) {
                snowPlan[lx + lz * 16] = (byte) (snowySurface ? 2 : 1);
                anyPlan = true;
            }
        }
        Timing.end(Timing.WRITE, writeStart);
        if (anyPlan) {
            if (SNOW_PLANS.size() > 4096) {
                SNOW_PLANS.clear();
            }
            SNOW_PLANS.merge(chunkPos.toLong(), snowPlan, (old, fresh) -> {
                for (int i = 0; i < fresh.length; i++) {
                    if (fresh[i] != 0) {
                        old[i] = fresh[i];
                    }
                }
                return old;
            });
        }
        long summitStart = Timing.start();
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                int top = finalTop[lx][lz];
                if (top == Integer.MIN_VALUE || top < snowLine - STONE_BLEND / 2) {
                    continue;
                }
                if (!grid[lx + 2][lz + 2].rockFace) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                if (!field.biomeZone(x, z)) {
                    continue;
                }
                for (int y = top; y >= top - SUMMIT_ROCK_DEPTH; y--) {
                    BlockState state = chunk.getBlockState(cursor.set(x, y, z));
                    if (state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(Blocks.GRAVEL)) {
                        BlockState rock = mountainStone(seed, x, y, z, snowLine, peaksFoot, y == top);
                        if (rock != null) {
                            chunk.setBlockState(cursor, rock, false);
                        }
                    }
                }
            }
        }
        Timing.end(Timing.SUMMIT, summitStart);
        long faceStart = Timing.start();
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                int top = finalTop[lx][lz];
                if (top == Integer.MIN_VALUE || grid[lx + 2][lz + 2].nearest <= PLATEAU_MARGIN + 1 && top < snowLine || top < peaksFoot - STONE_BLEND / 2) {
                    continue;
                }
                if (!grid[lx + 2][lz + 2].rockFace) {
                    continue;
                }
                int lowest = top;
                for (int dir = 0; dir < 4; dir++) {
                    int nx = lx + (dir == 0 ? 1 : dir == 1 ? -1 : 0);
                    int nz = lz + (dir == 2 ? 1 : dir == 3 ? -1 : 0);
                    if (nx >= 0 && nx <= 15 && nz >= 0 && nz <= 15 && finalTop[nx][nz] != Integer.MIN_VALUE) {
                        lowest = Math.min(lowest, finalTop[nx][nz]);
                    }
                }
                int depth = Math.min(FACE_DEPTH_MAX, top - lowest);
                if (depth < 2) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                if (!field.biomeZone(x, z)) {
                    continue;
                }
                for (int y = top - 1; y >= Math.max(top - depth, peaksFoot - STONE_BLEND / 2); y--) {
                    BlockState state = chunk.getBlockState(cursor.set(x, y, z));
                    if (state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(BlockTags.DIRT) || state.is(Blocks.GRAVEL)) {
                        BlockState rock = mountainStone(seed, x, y, z, snowLine, peaksFoot);
                        if (rock != null) {
                            chunk.setBlockState(cursor, rock, false);
                        }
                    }
                }
            }
        }
        Timing.end(Timing.FACE, faceStart);
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                if (!field.biomeInterior(x, z)
                        && (!field.biomeNear(x, z) || !biomeExact(field, seed, grid[lx + 2][lz + 2], x, z))) {
                    continue;
                }
                int top = finalTop[lx][lz];
                if (top == Integer.MIN_VALUE) {
                    top = heightOf(chunk, x, z, Heightmap.Types.WORLD_SURFACE_WG, Heightmap.Types.WORLD_SURFACE);
                }
                if (top < minBuildY || top > maxY) {
                    continue;
                }
                BlockState state = chunk.getBlockState(cursor.set(x, top, z));
                if (!state.is(Blocks.GRASS_BLOCK) && !state.is(Blocks.DIRT) && !state.is(Blocks.PODZOL) && !state.is(Blocks.COARSE_DIRT)) {
                    continue;
                }
                if (!isShrineBiome(chunk.getNoiseBiome(x >> 2, top >> 2, z >> 2))) {
                    continue;
                }
                if (snowySurfaceAt(chunk, x, top, z, false)) {
                    continue;
                }
                if (!foreign.isEmpty() && protection(foreign, x, z) < 1.0D) {
                    continue;
                }
                if (!chunk.getBlockState(cursor.set(x, top + 1, z)).getFluidState().isEmpty()) {
                    continue;
                }
                chunk.setBlockState(cursor.set(x, top, z), ModBlocks.RED_MOSS_DIRT.get().defaultBlockState(), false);
            }
        }
        long treeStart = Timing.start();
        plantTrees(region, generator, seed, treeSpots);
        Timing.end(Timing.TREES, treeStart);
        fillEndPits(region, chunk, chunkPos, field, grid, finalTop, minBuildY, cursor);
    }

    private static void fillEndPits(WorldGenRegion region, ChunkAccess chunk, ChunkPos chunkPos, FootField field,
                                    Column[][] grid, int[][] finalTop, int minBuildY, BlockPos.MutableBlockPos cursor) {
        int[][] ground = new int[18][18];
        int maxX = chunkPos.getMaxBlockX();
        int maxZ = chunkPos.getMaxBlockZ();
        for (int gx = 0; gx < 18; gx++) {
            for (int gz = 0; gz < 18; gz++) {
                int x = chunkPos.getMinBlockX() + gx - 1;
                int z = chunkPos.getMinBlockZ() + gz - 1;
                boolean inside = x >= chunkPos.getMinBlockX() && x <= maxX && z >= chunkPos.getMinBlockZ() && z <= maxZ;
                int top = heightAt(region, chunk, inside, x, z);
                int g = NONE;
                for (int y = top; y >= minBuildY && y > top - 12; y--) {
                    BlockState state = stateAt(region, chunk, inside, cursor.set(x, y, z));
                    if (state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || !state.getFluidState().isEmpty()) {
                        break;
                    }
                    if (state.is(Blocks.SNOW) || state.is(Blocks.POWDER_SNOW)
                            || !state.isFaceSturdy(inside ? chunk : region, cursor, Direction.UP)) {
                        continue;
                    }
                    g = y;
                    break;
                }
                ground[gx][gz] = g;
            }
        }
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                int g = ground[lx + 1][lz + 1];
                if (g == NONE) {
                    continue;
                }
                int west = ground[lx][lz + 1];
                int east = ground[lx + 2][lz + 1];
                int north = ground[lx + 1][lz];
                int south = ground[lx + 1][lz + 2];
                if (west == NONE || east == NONE || north == NONE || south == NONE) {
                    continue;
                }
                if (west <= g || east <= g || north <= g || south <= g) {
                    continue;
                }
                int lowest = Math.min(Math.min(west, east), Math.min(north, south));
                if (lowest - g > 2) {
                    continue;
                }
                Column column = grid[lx + 2][lz + 2];
                if (column.stairs) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + lx;
                int z = chunkPos.getMinBlockZ() + lz;
                if (!column.active && !column.rockFace && !field.biomeZone(x, z)) {
                    continue;
                }
                BlockState cover = chunk.getBlockState(cursor.set(x, g + 1, z));
                if (!cover.isAir() && !cover.is(Blocks.SNOW) && !cover.is(Blocks.POWDER_SNOW)
                        && !(cover.getBlock() instanceof BushBlock)) {
                    continue;
                }
                GoetyOminous.LOGGER.info("[galesanctum-endpit] {} {} g={} low={} wens={} {} {} {} top={} active={} rock={}",
                        x, z, g, lowest, west, east, north, south, finalTop[lx][lz], column.active, column.rockFace);
                for (int y = g + 1; y <= lowest; y++) {
                    chunk.setBlockState(cursor.set(x, y, z), Blocks.SNOW_BLOCK.defaultBlockState(), false);
                }
                ensureSnow(chunk, x, lowest, z, cursor);
                finalTop[lx][lz] = lowest;
            }
        }
    }

    private static int heightAt(WorldGenRegion region, ChunkAccess chunk, boolean inside, int x, int z) {
        return heightOf(inside ? chunk : region.getChunk(x >> 4, z >> 4), x, z, Heightmap.Types.WORLD_SURFACE_WG, Heightmap.Types.WORLD_SURFACE);
    }

    private static int heightOf(ChunkAccess chunk, int x, int z, Heightmap.Types worldGen, Heightmap.Types finished) {
        Heightmap.Types type = chunk.hasPrimedHeightmap(worldGen) ? worldGen : chunk.hasPrimedHeightmap(finished) ? finished : worldGen;
        return chunk.getHeight(type, x, z);
    }

    private static BlockState stateAt(WorldGenRegion region, ChunkAccess chunk, boolean inside, BlockPos pos) {
        return inside ? chunk.getBlockState(pos) : region.getBlockState(pos);
    }

    private static final class WaterProfile {
        static final int MARGIN = 12;
        static final int BANK = 6;
        static final int FLOOD = 5;
        private final int originX;
        private final int originZ;
        private final int size;
        private final int[] surface;
        private final List<int[]> water = new ArrayList<>();

        private WaterProfile(int originX, int originZ, int size) {
            this.originX = originX;
            this.originZ = originZ;
            this.size = size;
            this.surface = new int[size * size];
        }

        static WaterProfile sample(WorldGenRegion region, ChunkAccess chunk, ChunkPos chunkPos, int minBuildY) {
            int size = 16 + 2 * MARGIN;
            WaterProfile profile = new WaterProfile(chunkPos.getMinBlockX() - MARGIN, chunkPos.getMinBlockZ() - MARGIN, size);
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            for (int x = profile.originX; x < profile.originX + size; x++) {
                for (int z = profile.originZ; z < profile.originZ + size; z++) {
                    boolean inside = x >= chunkPos.getMinBlockX() && x <= chunkPos.getMaxBlockX() && z >= chunkPos.getMinBlockZ() && z <= chunkPos.getMaxBlockZ();
                    int index = profile.index(x, z);
                    profile.surface[index] = NONE;
                    int top = heightAt(region, chunk, inside, x, z) - 1;
                    int floor = Math.max(minBuildY, heightOf(inside ? chunk : region.getChunk(x >> 4, z >> 4), x, z, Heightmap.Types.OCEAN_FLOOR_WG, Heightmap.Types.OCEAN_FLOOR) - 1);
                    for (int y = top; y >= floor; y--) {
                        BlockState state = stateAt(region, chunk, inside, pos.set(x, y, z));
                        if (state.getFluidState().is(net.minecraft.tags.FluidTags.WATER)) {
                            profile.surface[index] = y;
                            profile.water.add(new int[]{x, z, y});
                            break;
                        }
                        if (state.is(BlockTags.ICE)) {
                            if (y > minBuildY && stateAt(region, chunk, inside, pos.set(x, y - 1, z)).getFluidState().is(net.minecraft.tags.FluidTags.WATER)) {
                                profile.surface[index] = y;
                                profile.water.add(new int[]{x, z, y});
                            }
                            break;
                        }
                    }
                }
            }
            return profile;
        }

        private int index(int x, int z) {
            return (x - this.originX) * this.size + (z - this.originZ);
        }

        private boolean covers(int x, int z) {
            return x >= this.originX && x < this.originX + this.size && z >= this.originZ && z < this.originZ + this.size;
        }

        int surface(int x, int z) {
            return this.covers(x, z) ? this.surface[this.index(x, z)] : NONE;
        }

        int bankFloor(int x, int z) {
            int floor = NONE;
            for (int[] column : this.water) {
                double d = Math.hypot(column[0] - x, column[1] - z);
                floor = Math.max(floor, column[2] - (int) Math.floor(Math.max(0.0D, d - BANK)));
            }
            return floor;
        }

        int floodLevel(int x, int z) {
            int level = NONE;
            for (int[] column : this.water) {
                if (Math.hypot(column[0] - x, column[1] - z) <= FLOOD) {
                    level = Math.max(level, column[2]);
                }
            }
            return level;
        }
    }

    private static boolean isRocky(long seed, int x, int z) {
        return perlin(seed ^ 0x2D7A4F9C1B6E8350L, x * 0.06D, z * 0.06D) + ridged(seed, x, z) * 0.25D > 0.42D;
    }

    private static void groundCover(ChunkAccess chunk, long seed, int x, int y, int z, BlockState top, double peaks, BlockPos.MutableBlockPos cursor) {
        int roll = Math.floorMod(hash(seed ^ 0x7F1B3D9A5C2E4068L, x, z), 240);
        BlockState cover = null;
        boolean windsweptGround = top.is(ModBlocks.DARK_DIRT.get()) || top.is(ModBlocks.COBBLED_DARK_DIRT.get()) || top.is(ModBlocks.RED_MOSS_BLOCK.get()) || top.is(ModBlocks.RED_MOSS_DIRT.get());
        if (windsweptGround || (top.is(Blocks.GRASS_BLOCK) || top.is(Blocks.PODZOL)) && roll % 7 < peaks * 7) {
            cover = roll < 50 ? ModBlocks.SIENNA_GRASS.get().defaultBlockState() : roll < 62 ? ModBlocks.SIENNA_FERN.get().defaultBlockState() : roll < 66 ? ModBlocks.WINDSWEPT_DEAD_BUSH.get().defaultBlockState() : null;
        } else if (top.is(Blocks.GRASS_BLOCK) || top.is(Blocks.PODZOL)) {
            cover = roll < 56 ? Blocks.GRASS.defaultBlockState() : roll < 72 ? Blocks.FERN.defaultBlockState() : roll == 72 ? Blocks.DANDELION.defaultBlockState() : roll == 73 ? Blocks.POPPY.defaultBlockState() : roll == 74 ? Blocks.AZURE_BLUET.defaultBlockState() : null;
        } else if (top.is(Blocks.SNOW_BLOCK) && roll < 48) {
            cover = Blocks.SNOW.defaultBlockState();
        }
        if (cover != null) {
            chunk.setBlockState(cursor.set(x, y, z), cover, false);
        }
    }

    private static boolean isTreeGround(BlockState top) {
        return top.is(ModBlocks.RED_MOSS_DIRT.get()) || top.is(ModBlocks.DARK_DIRT.get()) || top.is(Blocks.GRASS_BLOCK) || top.is(Blocks.PODZOL) || top.is(Blocks.DIRT) || top.is(Blocks.COARSE_DIRT) || top.is(Blocks.SNOW_BLOCK) || top.is(Blocks.POWDER_SNOW) || top.is(Blocks.MOSS_BLOCK);
    }

    private static boolean isTreeSpot(long seed, int x, int z) {
        return isTreeSpot(seed, x, z, false);
    }

    private static boolean isTreeSpot(long seed, int x, int z, boolean windswept) {
        if (!isRawTreeSpot(seed, x, z, windswept)) {
            return false;
        }
        int rank = spotRank(seed, x, z);
        for (int dx = -TREE_SPACING; dx <= TREE_SPACING; dx++) {
            for (int dz = -TREE_SPACING; dz <= TREE_SPACING; dz++) {
                if ((dx != 0 || dz != 0) && isRawTreeSpot(seed, x + dx, z + dz, windswept) && spotRank(seed, x + dx, z + dz) > rank) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isRawTreeSpot(long seed, int x, int z, boolean windswept) {
        double grove = perlin(seed ^ 0x3A7C1E9B5D2F8064L, x * 0.03D, z * 0.03D);
        if (!windswept && grove < -0.25D) {
            return false;
        }
        int density = windswept ? (grove > 0.2D ? 10 : 22) : grove > 0.3D ? 20 : 48;
        return Math.floorMod(hash(seed ^ 0x51E2B7A4C9D3F086L, x, z), density) == 0;
    }

    private static int spotRank(long seed, int x, int z) {
        return Math.floorMod(hash(seed ^ 0x2F7C1A9E4B6D8350L, x, z), 1 << 20) * 4096 + Math.floorMod(x, 64) * 64 + Math.floorMod(z, 64);
    }

    private static int snowLineAt(long seed, int x, int z, int snowLine) {
        double broad = perlin(seed ^ 0x3D8A6F1C9B2E7450L, x * 0.018D, z * 0.018D);
        double detail = perlin(seed ^ 0x7E1C4B9A2D6F8305L, x * 0.07D, z * 0.07D);
        return snowLine + (int) Math.round(broad * SNOW_LINE_WOBBLE + detail * SNOW_LINE_DETAIL);
    }

    private static double peaksShare(long seed, Slope slope, int x, int z) {
        if (slope == null) {
            return 0.0D;
        }
        double fade = PEAKS_FADE / Math.max(0.05D, slope.gentleRate());
        double share = (slope.footStart() - slope.d()) / fade;
        share += perlin(seed ^ 0x5B8D2F7A3C1E9640L, x * 0.05D, z * 0.05D) * 0.3D;
        return Mth.clamp(share, 0.0D, 1.0D);
    }

    private static double biomeEdgeOffset(long seed, int x, int z) {
        double warp = perlin(seed ^ 0x5D3C9A1F7B2E6408L, x * 0.012D, z * 0.012D) * 80.0D;
        double broad = perlin(seed ^ 0x1E5B8D3A7C2F9640L, (x + warp) * 0.006D, (z + warp) * 0.006D);
        double ridge = 1.0D - 2.0D * Math.abs(perlin(seed ^ 0x6A9C2E5B8D1F7340L, x * 0.024D, z * 0.024D));
        double cell = (hash(seed ^ 0x2A9F5C7E1B4D6308L, x >> 2, z >> 2) & 0xFFFF) / 65535.0D * 2.0D - 1.0D;
        return broad * 65.0D + ridge * 15.0D + cell * 2.0D;
    }

    private static double paintMeander(long seed, int x, int z) {
        double broad = perlin(seed ^ 0x6B2D8F4A1C9E7350L, x * 0.017D, z * 0.017D) * 9.0D;
        double fine = perlin(seed ^ 0x3A7E1C5B9D2F8460L, x * 0.047D, z * 0.047D) * 3.0D;
        double cell = (Math.floorMod(hash(seed ^ 0x7C1B4E9A3D5F8206L, x >> 2, z >> 2), 256) / 255.0D * 2.0D - 1.0D) * 3.0D;
        return broad + fine + cell;
    }

    private static double biomeFringe(long seed, int x, int z) {
        double fringe = BIOME_FRINGE_BASE;
        fringe += perlin(seed ^ 0x6C3A9F5D2B8E7401L, x * 0.0035D, z * 0.0035D) * BIOME_FRINGE_BROAD;
        fringe += perlin(seed ^ 0x1D7E4B9A6C2F8503L, x * 0.008D, z * 0.008D) * BIOME_FRINGE_MID;
        fringe += (1.0D - 2.0D * Math.abs(perlin(seed ^ 0x7E4B2D9C6A1F8503L, x * 0.006D, z * 0.006D))) * BIOME_FRINGE_RIDGE;
        fringe += perlin(seed ^ 0x5A9C2E7B4D1F6308L, x * 0.018D, z * 0.018D) * BIOME_FRINGE_FINE;
        fringe += perlin(seed ^ 0x3F8B1D6A9C4E7502L, x * 0.045D, z * 0.045D) * BIOME_FRINGE_DETAIL;
        fringe += perlin(seed ^ 0x2B6D9E4A7C1F8503L, x * 0.09D, z * 0.09D) * BIOME_FRINGE_GRAIN;
        fringe += biomeCellDither(seed, x, z);
        return Math.max(BIOME_FRINGE_BASE - BIOME_FRINGE_BAY, fringe);
    }

    private static double biomeCellDither(long seed, int x, int z) {
        return cellValue(seed ^ 0x3C7A1E9D5B2F8460L, x >> 2, z >> 2) * BIOME_CELL_DITHER_CELL
                + valueNoise(seed ^ 0x5D2F8A1C4B7E9360L, x / BIOME_CELL_DITHER_SCALE, z / BIOME_CELL_DITHER_SCALE) * BIOME_CELL_DITHER_WIDE;
    }

    private static double valueNoise(long seed, double x, double z) {
        int x0 = Mth.floor(x);
        int z0 = Mth.floor(z);
        double fx = fade(x - x0);
        double fz = fade(z - z0);
        double n00 = cellValue(seed, x0, z0);
        double n10 = cellValue(seed, x0 + 1, z0);
        double n01 = cellValue(seed, x0, z0 + 1);
        double n11 = cellValue(seed, x0 + 1, z0 + 1);
        return Mth.lerp(fz, Mth.lerp(fx, n00, n10), Mth.lerp(fx, n01, n11));
    }

    private static double cellValue(long seed, int x, int z) {
        return (hash(seed, x, z) & 0xFFFF) / 65535.0D * 2.0D - 1.0D;
    }

    private static BlockState windsweptSurface(ChunkAccess chunk, long seed, int x, int y, int z, BlockState top, double peaks, boolean snowBand, boolean snowySurface, boolean shrine, BlockPos.MutableBlockPos cursor) {
        int roll = Math.floorMod(hash(seed ^ 0x2C9F6E1B4D8A7350L, x, z), 100);
        BlockState replacement = null;
        if (top.is(Blocks.SNOW_BLOCK) && !snowBand && shrine && !snowySurface) {
            replacement = ModBlocks.RED_MOSS_DIRT.get().defaultBlockState();
        } else if (top.is(Blocks.SNOW_BLOCK)) {
            if (roll < 6) {
                replacement = ModBlocks.SNOWY_RED_MOSS_BLOCK.get().defaultBlockState();
            }
        } else if (!snowBand && shrine && isTurfOrRock(top) && !snowySurface) {
            replacement = ModBlocks.RED_MOSS_DIRT.get().defaultBlockState();
        } else if (!snowBand && !snowySurface && (top.is(Blocks.GRASS_BLOCK) || top.is(Blocks.DIRT) || top.is(Blocks.PODZOL) || top.is(Blocks.COARSE_DIRT)) && roll < peaks * 100.0D) {
            replacement = ModBlocks.RED_MOSS_DIRT.get().defaultBlockState();
        }
        if (replacement == null) {
            return top;
        }
        chunk.setBlockState(cursor.set(x, y, z), replacement, false);
        return replacement;
    }

    private static boolean isShrineBiome(Holder<Biome> biome) {
        return biome.is(WINDSWEPT_PEAKS_BIOME) || biome.is(Biomes.JAGGED_PEAKS) || biome.is(Biomes.SNOWY_SLOPES);
    }

    private static boolean snowySurfaceAt(ChunkAccess chunk, int x, int y, int z, boolean snowBand) {
        Holder<Biome> biome = chunk.getNoiseBiome(x >> 2, y >> 2, z >> 2);
        if (snowBand && isShrineBiome(biome)) {
            return true;
        }
        return biome.value().coldEnoughToSnow(new BlockPos(x, y + 1, z));
    }

    private static boolean isTurfOrRock(BlockState top) {
        return top.is(Blocks.GRASS_BLOCK) || top.is(Blocks.DIRT) || top.is(Blocks.PODZOL) || top.is(Blocks.COARSE_DIRT) || top.is(Blocks.STONE) || top.is(Blocks.ANDESITE) || top.is(Blocks.GRAVEL) || top.is(Blocks.SNOW_BLOCK) || top.is(Blocks.MOSS_BLOCK) || top.is(ModBlocks.DARK_DIRT.get());
    }

    private static boolean touchesTree(WorldGenRegion region, BlockPos pos) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                for (int dy = 0; dy <= 7; dy++) {
                    BlockState state = region.getBlockState(cursor.set(pos.getX() + dx, pos.getY() + dy, pos.getZ() + dz));
                    if (state.is(BlockTags.LOGS) || state.is(BlockTags.LEAVES)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static ResourceKey<ConfiguredFeature<?, ?>> treeFor(long seed, int x, int z, double peaks, boolean snowBand) {
        int roll = Math.floorMod(hash(seed ^ 0x4D7B1E9A6C2F8530L, x, z), 20);
        if (snowBand) {
            return roll < 4 ? WINDSWEPT_TREE : null;
        }
        if (roll < 9) {
            return PINE_TREE;
        }
        if (roll == 9 && peaks < 0.8D) {
            return MEGA_PINE_TREE;
        }
        return WINDSWEPT_TREE;
    }

    private static void rebiome(WorldGenRegion region, ChunkAccess chunk, Column[][] grid, GaleSanctumPlans.Plan plan, long seed, int snowLine) {
        Registry<Biome> biomes = region.registryAccess().registryOrThrow(Registries.BIOME);
        Holder<Biome> peaks = biomes.getHolderOrThrow(Biomes.JAGGED_PEAKS);
        Holder<Biome> windswept = biomes.getHolder(WINDSWEPT_PEAKS_BIOME).<Holder<Biome>>map(h -> h).orElseGet(() -> biomes.getHolderOrThrow(Biomes.WINDSWEPT_GRAVELLY_HILLS));
        FootField field = FootField.of(plan);
        int peaksFoot = snowLine - PEAKS_BAND;
        ChunkPos chunkPos = chunk.getPos();
        boolean[][] painted = new boolean[4][4];
        for (int cx = 0; cx < 4; cx++) {
            for (int cz = 0; cz < 4; cz++) {
                for (int ox = 0; ox < 4 && !painted[cx][cz]; ox++) {
                    for (int oz = 0; oz < 4; oz++) {
                        Column cell = grid[cx * 4 + ox + 2][cz * 4 + oz + 2];
                        if (cell.active && (cell.core || cell.target >= peaksFoot - BIOME_FLOOR_SLACK)) {
                            painted[cx][cz] = true;
                            break;
                        }
                    }
                }
            }
        }
        for (int cx = 0; cx < 4; cx++) {
            for (int cz = 0; cz < 4; cz++) {
                if (!painted[cx][cz]) {
                    continue;
                }
                int x = chunkPos.getMinBlockX() + cx * 4 + 2;
                int z = chunkPos.getMinBlockZ() + cz * 4 + 2;
                int low = Integer.MAX_VALUE;
                int high = Integer.MIN_VALUE;
                for (int ox = 0; ox < 4; ox++) {
                    for (int oz = 0; oz < 4; oz++) {
                        Column column = grid[cx * 4 + ox + 2][cz * 4 + oz + 2];
                        if (!column.active) {
                            continue;
                        }
                        low = Math.min(low, Math.min(column.target, column.naturalY) - REBIOME_DEPTH);
                        high = Math.max(high, Math.max(column.target, column.naturalY) + 4);
                    }
                }
                if (low > high || !field.biomeZone(x, z)) {
                    continue;
                }
                int localSnowLine = snowLineAt(seed, x, z, snowLine);
                for (int s = 0; s < chunk.getSectionsCount(); s++) {
                    LevelChunkSection section = chunk.getSection(s);
                    if (!(section.getBiomes() instanceof PalettedContainer<?>)) {
                        continue;
                    }
                    PalettedContainer<Holder<Biome>> container = (PalettedContainer<Holder<Biome>>) section.getBiomes();
                    int bottom = SectionPos.sectionToBlockCoord(chunk.getSectionYFromSectionIndex(s));
                    if (bottom + 15 < low || bottom > high) {
                        continue;
                    }
                    for (int cy = 0; cy < 4; cy++) {
                        int y = bottom + cy * 4 + 2;
                        if (y < low || y > high) {
                            continue;
                        }
                        if (y >= localSnowLine) {
                            container.set(cx, cy, cz, peaks);
                        } else {
                            container.set(cx, cy, cz, windswept);
                        }
                    }
                }
            }
        }
    }

    private static void plantTrees(WorldGenRegion region, ChunkGenerator generator, long seed, List<TreeSpot> spots) {
        if (spots.isEmpty()) {
            return;
        }
        Registry<ConfiguredFeature<?, ?>> features = region.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE);
        for (TreeSpot spot : spots) {
            if (!region.getBlockState(spot.pos()).isAir() || touchesTree(region, spot.pos())) {
                continue;
            }
            Optional<Holder.Reference<ConfiguredFeature<?, ?>>> tree = features.getHolder(spot.feature());
            if (tree.isEmpty()) {
                continue;
            }
            RandomSource random = RandomSource.create(hash(seed, spot.pos().getX(), spot.pos().getZ()));
            tree.get().value().place(region, generator, random, spot.pos());
        }
    }

    private static int terrace(long seed, int x, int z, int targetY, int naturalY, double t) {
        int dy = Math.abs(targetY - naturalY);
        if (dy < 6 || t <= 0.1D || t >= 0.9D) {
            return targetY;
        }
        double zone = perlin(seed ^ 0x6E2A9C4F1B8D3075L, x * 0.018D, z * 0.018D) * 0.7D + perlin(seed ^ 0x1D4B7A9E3C6F5820L, x * 0.05D, z * 0.05D) * 0.3D;
        if (zone <= 0.35D) {
            return targetY;
        }
        int step = zone > 0.55D && dy >= 12 ? 4 : 3;
        return Math.round((float) targetY / step) * step;
    }

    private static int findNaturalTerrainY(WorldGenRegion region, ChunkAccess chunk, boolean inside, int x, int z, int surfaceY, int minBuildY, BlockPos.MutableBlockPos cursor) {
        int limit = Math.max(minBuildY, surfaceY - MAX_SCAN);
        for (int y = surfaceY; y >= limit; y--) {
            BlockState state = stateAt(region, chunk, inside, cursor.set(x, y, z));
            if (isGround(state)) {
                return y;
            }
        }
        return limit;
    }

    private static void raiseColumn(ChunkAccess chunk, int x, int z, int naturalY, int targetY, int surfaceY, int minBuildY, boolean snowySurface, BlockPos.MutableBlockPos cursor) {
        int height = targetY - naturalY;
        int coreDepth = height + 4;
        BlockState[] core = new BlockState[coreDepth];
        for (int i = 0; i < coreDepth; i++) {
            int sampleY = naturalY - i;
            BlockState sample = sampleY < minBuildY ? Blocks.STONE.defaultBlockState() : chunk.getBlockState(cursor.set(x, sampleY, z));
            core[i] = isGround(sample) ? sample : sampleY < 0 ? Blocks.DEEPSLATE.defaultBlockState() : Blocks.STONE.defaultBlockState();
        }
        BlockState oldTop = core[0];
        for (int i = 0; i < height; i++) {
            int y = naturalY + 1 + i;
            BlockState existing = chunk.getBlockState(cursor.set(x, y, z));
            if (!canReplace(existing)) {
                continue;
            }
            int coreIndex = Math.min(coreDepth - 1, height - 1 - i);
            chunk.setBlockState(cursor, core[coreIndex], false);
        }
        if (isOrganicTop(oldTop) && height > 0) {
            chunk.setBlockState(cursor.set(x, naturalY, z), Blocks.DIRT.defaultBlockState(), false);
        }
        stripAbove(chunk, x, z, targetY, Math.max(surfaceY, heightOf(chunk, x, z, Heightmap.Types.WORLD_SURFACE_WG, Heightmap.Types.WORLD_SURFACE)), cursor);
        capSurface(chunk, x, targetY, z, snowySurface, cursor);
    }

    private static void cutColumn(ChunkAccess chunk, int x, int z, int naturalY, int targetY, int surfaceY, boolean snowySurface, BlockPos.MutableBlockPos cursor) {
        int top = Math.max(surfaceY, heightOf(chunk, x, z, Heightmap.Types.WORLD_SURFACE_WG, Heightmap.Types.WORLD_SURFACE));
        for (int y = top; y > targetY; y--) {
            BlockState existing = chunk.getBlockState(cursor.set(x, y, z));
            if (!existing.is(BlockTags.LEAVES) && !existing.is(BlockTags.LOGS) && canReplace(existing)) {
                chunk.setBlockState(cursor, Blocks.AIR.defaultBlockState(), false);
            }
        }
        capSurface(chunk, x, targetY, z, snowySurface, cursor);
    }

    private static void capSurface(ChunkAccess chunk, int x, int y, int z, boolean snowySurface, BlockPos.MutableBlockPos cursor) {
        if (y + 1 < chunk.getMaxBuildHeight() && !chunk.getFluidState(cursor.set(x, y + 1, z)).isEmpty()) {
            BlockState bed = chunk.getBlockState(cursor.set(x, y, z));
            if (bed.is(BlockTags.DIRT)) {
                chunk.setBlockState(cursor, Blocks.GRAVEL.defaultBlockState(), false);
            }
            return;
        }
        BlockState top = chunk.getBlockState(cursor.set(x, y, z));
        if (!(top.is(Blocks.DIRT) || top.is(Blocks.COARSE_DIRT) || top.is(Blocks.ROOTED_DIRT) || top.is(Blocks.MUD) || top.is(Blocks.GRASS_BLOCK) || top.is(Blocks.PODZOL))) {
            return;
        }
        Holder<Biome> biome = chunk.getNoiseBiome(x >> 2, y >> 2, z >> 2);
        BlockPos pos = cursor.immutable();
        boolean cold = isShrineBiome(biome) ? snowySurface : biome.value().coldEnoughToSnow(pos.above());
        BlockState cap;
        if (cold) {
            cap = Blocks.SNOW_BLOCK.defaultBlockState();
        } else if (top.is(Blocks.PODZOL) || top.is(Blocks.GRASS_BLOCK)) {
            cap = top;
        } else {
            cap = Blocks.GRASS_BLOCK.defaultBlockState();
        }
        chunk.setBlockState(cursor.set(x, y, z), cap, false);
    }

    private static void stripAbove(ChunkAccess chunk, int x, int z, int groundY, int top, BlockPos.MutableBlockPos cursor) {
        for (int y = groundY + 1; y <= top; y++) {
            BlockState state = chunk.getBlockState(cursor.set(x, y, z));
            if (state.isAir() || !state.getFluidState().isEmpty()) {
                continue;
            }
            if (state.is(BlockTags.SNOW) || state.is(BlockTags.REPLACEABLE) || state.is(BlockTags.FLOWERS) || state.is(BlockTags.SAPLINGS)) {
                chunk.setBlockState(cursor, Blocks.AIR.defaultBlockState(), false);
            }
        }
    }

    private static boolean isGround(BlockState state) {
        if (state.isAir() || !state.getFluidState().isEmpty() || state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS)) {
            return false;
        }
        return state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(BlockTags.DIRT) || state.is(BlockTags.SAND) || state.is(BlockTags.TERRACOTTA)
                || state.is(BlockTags.SNOW) && !state.is(Blocks.SNOW) || state.is(BlockTags.STONE_ORE_REPLACEABLES) || state.is(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
                || state.is(Tags.Blocks.ORES) || state.is(Blocks.GRAVEL) || state.is(Blocks.CLAY) || state.is(Blocks.MUD) || state.is(Blocks.PACKED_ICE)
                || state.is(Blocks.CALCITE) || state.is(Blocks.SMOOTH_BASALT) || state.is(Blocks.MOSS_BLOCK) || state.is(Blocks.SANDSTONE) || state.is(Blocks.RED_SANDSTONE);
    }

    private static boolean canReplace(BlockState state) {
        if (state.is(Blocks.BEDROCK)) {
            return false;
        }
        return state.isAir() || !state.getFluidState().isEmpty() || state.canBeReplaced() || isGround(state)
                || state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || state.is(BlockTags.SNOW) || state.is(BlockTags.ICE)
                || state.is(Blocks.POWDER_SNOW) || state.is(BlockTags.FLOWERS) || state.is(BlockTags.SAPLINGS) || state.is(Blocks.POINTED_DRIPSTONE)
                || state.is(Blocks.DRIPSTONE_BLOCK) || state.is(Blocks.SPORE_BLOSSOM) || state.is(Blocks.MOSS_CARPET) || state.is(Blocks.AMETHYST_BLOCK)
                || state.is(Blocks.BUDDING_AMETHYST) || state.is(BlockTags.CAVE_VINES);
    }

    private static boolean isOrganicTop(BlockState state) {
        return state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.PODZOL) || state.is(Blocks.MYCELIUM) || state.is(Blocks.SNOW_BLOCK) || state.is(Blocks.POWDER_SNOW) || state.is(Blocks.MOSS_BLOCK);
    }

    private static double gentleRate(long seed, double x, double z) {
        return GENTLE_RATE_MIN + (GENTLE_RATE_MAX - GENTLE_RATE_MIN) * unit(perlin(seed ^ 0x5F1A3C9D2B7E6481L, x * 0.014D, z * 0.014D));
    }

    private static double boundaryOffset(long seed, int x, int z) {
        double broad = perlin(seed ^ 0x63317B9A4E2D8F15L, x * 0.012D, z * 0.012D);
        double detail = perlin(seed ^ 0x2F8D1E6A7C4B9350L, x * 0.035D, z * 0.035D);
        return Mth.clamp(broad * 0.75D + detail * 0.35D, -1.0D, 1.0D);
    }

    private static double wildness(long seed, int x, int z) {
        double broad = perlin(seed ^ 0x7C4E1B9D3A6F2058L, x * 0.016D, z * 0.016D) * 0.75D + perlin(seed ^ 0x3B9D6F2C8E1A4705L, x * 0.045D, z * 0.045D) * 0.25D;
        double t = Mth.clamp((broad - 0.12D) / 0.3D, 0.0D, 1.0D);
        return t * t * (3.0D - 2.0D * t);
    }

    private static double unit(double noise) {
        return Mth.clamp(noise * 0.5D + 0.5D, 0.0D, 1.0D);
    }

    private static BlockState mountainStone(long seed, int x, int y, int z, int snowLine, int peaksFoot) {
        return mountainStone(seed, x, y, z, snowLine, peaksFoot, false);
    }

    private static BlockState mountainStone(long seed, int x, int y, int z, int snowLine, int peaksFoot, boolean faceTop) {
        int roll = Math.floorMod(hash(seed ^ 0x1A6E3C9B5D7F2408L, x * 31 + y, z * 17 - y), 1000);
        double cragShare = Mth.clamp((y - (peaksFoot - STONE_BLEND / 2)) / (double) STONE_BLEND, 0.0D, 1.0D);
        if (roll >= cragShare * 1000.0D) {
            return null;
        }
        double highShare = Mth.clamp((y - (snowLine - STONE_BLEND / 2)) / (double) STONE_BLEND, 0.0D, 1.0D);
        if (roll < highShare * 1000.0D) {
            return faceTop && y < snowLine + STONE_BLEND / 2 && roll % 5 < 2 ? ModBlocks.RED_MOSS_HIGHROCK.get().defaultBlockState() : ModBlocks.HIGHROCK_BLOCK.get().defaultBlockState();
        }
        int midBand = (peaksFoot + snowLine) / 2;
        double siltShare = Mth.clamp((y - (midBand - STONE_BLEND / 2)) / (double) STONE_BLEND, 0.0D, 1.0D);
        if (roll < siltShare * 1000.0D) {
            if (faceTop && roll % 5 < 3) {
                return ModBlocks.RED_MOSS_SILTSTONE.get().defaultBlockState();
            }
            return roll % 7 == 0 ? ModBlocks.DIRTY_SILTSTONE_BLOCK.get().defaultBlockState() : ModBlocks.SILTSTONE_BLOCK.get().defaultBlockState();
        }
        return ModBlocks.CRAGROCKS_BLOCK.get().defaultBlockState();
    }

    private static double ridged(long seed, int x, int z) {
        double coarse = 1.0D - 2.0D * Math.abs(perlin(seed ^ 0x5E8C1A7D3B9F2046L, x * 0.09D, z * 0.09D));
        double fine = 1.0D - 2.0D * Math.abs(perlin(seed ^ 0x9D3F7B2E6A1C8450L, x * 0.21D, z * 0.21D));
        return Mth.clamp(coarse * 0.65D + fine * 0.45D, -1.0D, 1.0D);
    }

    private static double relief(long seed, int x, int z) {
        double bendX = perlin(seed ^ 0x0F6D3B8A2C5E7914L, x * 0.011D, z * 0.011D) * 18.0D;
        double bendZ = perlin(seed ^ 0x7A2E9C4B1D6F3850L, x * 0.011D, z * 0.011D) * 18.0D;
        double wx = x + bendX;
        double wz = z + bendZ;
        double ridged = 1.0D - 2.0D * Math.abs(perlin(seed ^ 0x4C8B2F6E9A1D7305L, wx * 0.028D, wz * 0.028D));
        double broad = perlin(seed ^ 0x1B7D4E9F2A6C8053L, wx * 0.019D, wz * 0.019D);
        double hummock = perlin(seed ^ 0x38F1C6A9D2E47B05L, wx * 0.045D, wz * 0.045D);
        double fine = perlin(seed ^ 0x6D2A8F3C7B1E9504L, wx * 0.1D, wz * 0.1D);
        return Mth.clamp(ridged * 0.2D + broad * 0.3D + hummock * 0.9D + fine * 0.25D, -1.5D, 1.5D);
    }

    private static double smooth01(double t) {
        return t * t * (3.0D - 2.0D * t);
    }

    private static double spineAngle(GaleSanctumPlans.Plan plan) {
        BoundingBox hull = plan.hull();
        double angle = hull.getXSpan() >= hull.getZSpan() ? 0.0D : Math.PI * 0.5D;
        double roll = Math.floorMod(hash(plan.seed() ^ 0x71C3A9E5D82B6407L, plan.center().getX(), plan.center().getZ()), 1000) / 1000.0D;
        return angle + (roll - 0.5D) * 0.8D;
    }

    private static int spineCount(GaleSanctumPlans.Plan plan) {
        return 2 + Math.floorMod(hash(plan.seed() ^ 0x2B7E94C1A6D3850FL, plan.center().getX(), plan.center().getZ()), 3);
    }

    private static double spine(long seed, int x, int z, double axis, int count) {
        double total = 0.0D;
        for (int i = 0; i < count; i++) {
            long layer = seed ^ (0x4F9A2C7E5B1D8360L + i * 0x9E3779B97F4A7C15L);
            double roll = unit(perlin(layer ^ 0x6A1D3F8C2B9E7405L, i * 31.7D, i * 17.3D)) - 0.5D;
            double angle = axis + (i - (count - 1) * 0.5D) * 0.55D + roll * 0.6D;
            double cos = Math.cos(angle);
            double sin = Math.sin(angle);
            double u = x * cos + z * sin;
            double v = -x * sin + z * cos;
            double ridge = Math.max(0.0D, 1.0D - 2.0D * Math.abs(perlin(layer, u * 0.008D, v * 0.026D)));
            total += ridge * ridge;
        }
        return total / count - 0.18D;
    }

    private static double perlin(long seed, double x, double z) {
        int x0 = Mth.floor(x);
        int z0 = Mth.floor(z);
        double fx = x - x0;
        double fz = z - z0;
        double u = fade(fx);
        double v = fade(fz);
        double n00 = gradient(hash(seed, x0, z0), fx, fz);
        double n10 = gradient(hash(seed, x0 + 1, z0), fx - 1.0D, fz);
        double n01 = gradient(hash(seed, x0, z0 + 1), fx, fz - 1.0D);
        double n11 = gradient(hash(seed, x0 + 1, z0 + 1), fx - 1.0D, fz - 1.0D);
        return Mth.clamp(Mth.lerp(v, Mth.lerp(u, n00, n10), Mth.lerp(u, n01, n11)) * 1.4142D, -1.0D, 1.0D);
    }

    private static double gradient(int hash, double x, double z) {
        return switch (hash & 7) {
            case 0 -> x + z;
            case 1 -> -x + z;
            case 2 -> x - z;
            case 3 -> -x - z;
            case 4 -> x;
            case 5 -> -x;
            case 6 -> z;
            default -> -z;
        };
    }

    private static int hash(long seed, int x, int z) {
        long v = seed + x * 0x9E3779B97F4A7C15L + z * 0xC2B2AE3D27D4EB4FL;
        v = (v ^ (v >>> 30)) * 0xBF58476D1CE4E5B9L;
        v = (v ^ (v >>> 27)) * 0x94D049BB133111EBL;
        return (int) (v ^ (v >>> 31));
    }

    private static double fade(double t) {
        return t * t * t * (t * (t * 6.0D - 15.0D) + 10.0D);
    }

    static final class Timing {
        static final boolean ON = "true".equalsIgnoreCase(System.getProperty("goetyominous.windShrineTiming", "false"));
        static final LongAdder ACTIVE = new LongAdder();
        static final LongAdder SETTLE = new LongAdder();
        static final LongAdder SETTLE_AREA = new LongAdder();
        static final LongAdder SETTLE_GRID = new LongAdder();
        static final LongAdder FOOT_CALLS = new LongAdder();
        static final LongAdder BASE_HEIGHT_CALLS = new LongAdder();
        static final LongAdder PLANS = new LongAdder();
        static final LongAdder FOREIGN = new LongAdder();
        static final LongAdder GRID = new LongAdder();
        static final LongAdder WATER = new LongAdder();
        static final LongAdder PROTECT = new LongAdder();
        static final LongAdder SMOOTH = new LongAdder();
        static final LongAdder WRITE = new LongAdder();
        static final LongAdder SUMMIT = new LongAdder();
        static final LongAdder FACE = new LongAdder();
        static final LongAdder TREES = new LongAdder();
        static final LongAdder REBIOME = new LongAdder();
        static final LongAdder SHAPE = new LongAdder();
        static final LongAdder SETTLE_SCAN = new LongAdder();
        static final LongAdder SETTLE_FILL = new LongAdder();
        static final LongAdder FOOT_FIELD_COUNT = new LongAdder();
        static final LongAdder FOOT_FIELD_NANOS = new LongAdder();
        static final LongAdder FOOT_FIELD_CELLS = new LongAdder();
        static final LongAdder PLAN_COUNT = new LongAdder();
        static final LongAdder PLAN_NANOS = new LongAdder();
        private static final AtomicLong CHUNKS = new AtomicLong();
        private static final ThreadLocal<int[]> SETTLE_DEPTH = ThreadLocal.withInitial(() -> new int[1]);

        static void beginSettle() {
            if (ON) {
                SETTLE_DEPTH.get()[0]++;
            }
        }

        static void endSettle() {
            if (ON) {
                SETTLE_DEPTH.get()[0]--;
            }
        }

        static void settleFoot() {
            if (ON && SETTLE_DEPTH.get()[0] > 0) {
                FOOT_CALLS.increment();
            }
        }

        static void settleBaseHeight() {
            if (ON && SETTLE_DEPTH.get()[0] > 0) {
                BASE_HEIGHT_CALLS.increment();
            }
        }

        static long start() {
            return ON ? System.nanoTime() : 0L;
        }

        static void end(LongAdder adder, long start) {
            if (ON && start != 0L) {
                adder.add(System.nanoTime() - start);
            }
        }

        static void active() {
            if (ON) {
                ACTIVE.increment();
            }
        }

        static void chunk() {
            if (!ON) {
                return;
            }
            long chunks = CHUNKS.incrementAndGet();
            if (chunks % 256L == 0L) {
                report(chunks);
            }
        }

        static void settleStats(int scanned, int filled) {
            if (!ON) {
                return;
            }
            SETTLE_SCAN.add(scanned);
            SETTLE_FILL.add(filled);
        }

        static void footField(long start, int cells) {
            if (!ON || start == 0L) {
                return;
            }
            long nanos = System.nanoTime() - start;
            FOOT_FIELD_COUNT.increment();
            FOOT_FIELD_NANOS.add(nanos);
            FOOT_FIELD_CELLS.add(cells);
            if (nanos >= 50_000_000L) {
                GoetyOminous.LOGGER.info("[galesanctum-timing] footfield {} ms cells={}", nanos / 1_000_000L, cells);
            }
        }

        static void plan(long start, ChunkPos chunk) {
            if (!ON || start == 0L) {
                return;
            }
            long nanos = System.nanoTime() - start;
            PLAN_COUNT.increment();
            PLAN_NANOS.add(nanos);
            if (nanos >= 100_000_000L) {
                GoetyOminous.LOGGER.info("[galesanctum-timing] plan {} {} took {} ms", chunk.x, chunk.z, nanos / 1_000_000L);
            }
        }

        private static void report(long chunks) {
            long active = ACTIVE.sum();
            long footFields = FOOT_FIELD_COUNT.sum();
            long plans = PLAN_COUNT.sum();
            GoetyOminous.LOGGER.info(String.format(Locale.ROOT,
                    "[galesanctum-timing] chunks=%d active=%d | settle=%.2fms (area=%.2f grid=%.2f scan=%.2f) foot=%.1f baseHeight=%.1f calls/chunk | plans=%.3fms | active avg: grid=%.2f water=%.2f protect=%.2f smooth=%.2f write=%.2f summit=%.2f face=%.2f trees=%.2f rebiome=%.2f shape=%.2f foreign=%.2f | settleScan=%.1f cols/chunk fill=%.1f blocks/chunk | footfield n=%d avg=%.1fms cells=%.0f | plan n=%d avg=%.1fms",
                    chunks, active,
                    ms(SETTLE, chunks), ms(SETTLE_AREA, chunks), ms(SETTLE_GRID, chunks),
                    ms(SETTLE, chunks) - ms(SETTLE_AREA, chunks) - ms(SETTLE_GRID, chunks),
                    per(FOOT_CALLS, chunks), per(BASE_HEIGHT_CALLS, chunks),
                    ms(PLANS, chunks),
                    ms(GRID, active), ms(WATER, active), ms(PROTECT, active), ms(SMOOTH, active), ms(WRITE, active),
                    ms(SUMMIT, active), ms(FACE, active), ms(TREES, active), ms(REBIOME, active), ms(SHAPE, active), ms(FOREIGN, active),
                    per(SETTLE_SCAN, chunks), per(SETTLE_FILL, chunks),
                    footFields, ms(FOOT_FIELD_NANOS, footFields),
                    footFields == 0L ? 0.0D : FOOT_FIELD_CELLS.sum() / (double) footFields,
                    plans, ms(PLAN_NANOS, plans)));
        }

        private static double ms(LongAdder adder, long count) {
            return count == 0L ? 0.0D : adder.sum() / (count * 1_000_000.0D);
        }

        private static double per(LongAdder adder, long count) {
            return count == 0L ? 0.0D : adder.sum() / (double) count;
        }
    }
}

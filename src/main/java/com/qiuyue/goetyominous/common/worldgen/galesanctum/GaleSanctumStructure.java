package com.qiuyue.goetyominous.common.worldgen.galesanctum;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.qiuyue.goetyominous.common.mixin.StructurePiecesBuilderAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class GaleSanctumStructure extends Structure {
    public static final Codec<GaleSanctumStructure> CODEC = RecordCodecBuilder.<GaleSanctumStructure>mapCodec(instance -> instance.group(
            settingsCodec(instance),
            StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(s -> s.startPool),
            ResourceLocation.CODEC.optionalFieldOf("start_jigsaw_name").forGetter(s -> s.startJigsawName),
            Codec.intRange(0, 30).fieldOf("size").forGetter(s -> s.maxDepth),
            Codec.intRange(1, 256).fieldOf("max_distance_from_center").forGetter(s -> s.maxDistanceFromCenter),
            Codec.INT.fieldOf("summit_y").forGetter(s -> s.summitY),
            Codec.intRange(8, 128).optionalFieldOf("sample_radius", 40).forGetter(s -> s.sampleRadius),
            Codec.INT.optionalFieldOf("min_surface", 100).forGetter(s -> s.minSurface),
            Codec.intRange(0, 256).optionalFieldOf("max_lift", 140).forGetter(s -> s.maxLift),
            Codec.intRange(0, 256).optionalFieldOf("max_cut", 48).forGetter(s -> s.maxCut),
            Codec.intRange(16, 192).optionalFieldOf("slope_radius", 128).forGetter(s -> s.slopeRadius)
    ).apply(instance, GaleSanctumStructure::new)).codec();

    public final Holder<StructureTemplatePool> startPool;
    public final Optional<ResourceLocation> startJigsawName;
    public final int maxDepth;
    public final int maxDistanceFromCenter;
    public final int summitY;
    public final int sampleRadius;
    public final int minSurface;
    public final int maxLift;
    public final int maxCut;
    public final int slopeRadius;

    public GaleSanctumStructure(StructureSettings settings, Holder<StructureTemplatePool> startPool, Optional<ResourceLocation> startJigsawName, int maxDepth, int maxDistanceFromCenter, int summitY, int sampleRadius, int minSurface, int maxLift, int maxCut, int slopeRadius) {
        super(settings);
        this.startPool = startPool;
        this.startJigsawName = startJigsawName;
        this.maxDepth = maxDepth;
        this.maxDistanceFromCenter = maxDistanceFromCenter;
        this.summitY = summitY;
        this.sampleRadius = sampleRadius;
        this.minSurface = minSurface;
        this.maxLift = maxLift;
        this.maxCut = maxCut;
        this.slopeRadius = slopeRadius;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        if (!this.isColdSite(context)) {
            return Optional.empty();
        }
        ChunkPos chunkPos = context.chunkPos();
        if (!this.isSiteSuitable(context)) {
            return Optional.empty();
        }
        BlockPos start = new BlockPos(chunkPos.getMinBlockX(), this.summitY, chunkPos.getMinBlockZ());
        Optional<GenerationStub> stub = JigsawPlacement.addPieces(context, this.startPool, this.startJigsawName, this.maxDepth, start, false, Optional.empty(), this.maxDistanceFromCenter);
        if (stub.isEmpty()) {
            return Optional.empty();
        }
        return stub.map(s -> new GenerationStub(start, Either.left(builder -> {
            List<StructurePiece> cached = GaleSanctumPlans.cachedPieces(context.chunkGenerator(), context.seed(), this, context.chunkPos());
            if (cached != null) {
                cached.forEach(builder::addPiece);
                return;
            }
            GaleSanctumPlacementRules.beginShrine(this.summitY, this.maxDepth, context.chunkPos());
            try {
                s.generator().ifLeft(generator -> generator.accept(builder));
            } finally {
                GaleSanctumPlacementRules.end();
            }
            List<StructurePiece> pieces = ((StructurePiecesBuilderAccessor) builder).goety$pieces();
            GaleSanctumDeadEnds.prune(pieces, context.structureTemplateManager(), context.registryAccess().registryOrThrow(Registries.TEMPLATE_POOL), context.seed());
            GaleSanctumExits.openExits(pieces, context.structureTemplateManager(), context.seed(), GaleSanctumExits.center(pieces));
            GaleSanctumPlans.storePieces(context.chunkGenerator(), context.seed(), this, context.chunkPos(), pieces);
        })));
    }

    public boolean isColdSite(GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();
        Holder<Biome> biome = context.biomeSource().getNoiseBiome(QuartPos.fromBlock(chunkPos.getMinBlockX()), QuartPos.fromBlock(this.summitY), QuartPos.fromBlock(chunkPos.getMinBlockZ()), context.randomState().sampler());
        return this.biomes().contains(biome);
    }

    private boolean isSiteSuitable(GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();
        int centerX = chunkPos.getMiddleBlockX();
        int centerZ = chunkPos.getMiddleBlockZ();
        int step = Math.max(1, this.sampleRadius / 2);
        int[] samples = new int[25];
        int i = 0;
        int highest = Integer.MIN_VALUE;
        int groundY = this.summitY - 1;
        int ceiling = groundY + this.maxCut;
        int low = 0;
        GaleSanctumBlend.suppress();
        try {
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    int height = context.chunkGenerator().getBaseHeight(centerX + dx * step, centerZ + dz * step, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState()) - 1;
                    if (height > ceiling) {
                        return false;
                    }
                    samples[i++] = height;
                    if (height > highest) {
                        highest = height;
                    }
                    if (height < this.minSurface && ++low > samples.length / 2) {
                        return false;
                    }
                }
            }
        } finally {
            GaleSanctumBlend.resume();
        }
        Arrays.sort(samples);
        int median = samples[samples.length / 2];
        if (median < this.minSurface) {
            return false;
        }
        if (groundY - median > this.maxLift) {
            return false;
        }
        return highest - groundY <= this.maxCut;
    }

    @Override
    public StructureType<?> type() {
        return GaleSanctumStructures.WIND_SHRINE.get();
    }
}

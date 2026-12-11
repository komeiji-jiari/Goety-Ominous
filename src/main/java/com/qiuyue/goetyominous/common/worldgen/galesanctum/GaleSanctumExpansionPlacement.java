package com.qiuyue.goetyominous.common.worldgen.galesanctum;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Vec3i;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;

import java.util.Optional;

public class GaleSanctumExpansionPlacement extends StructurePlacement {
    public static final Codec<GaleSanctumExpansionPlacement> CODEC = RecordCodecBuilder.<GaleSanctumExpansionPlacement>mapCodec(instance -> instance.group(
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("spacing").forGetter(p -> p.spacing),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("separation").forGetter(p -> p.separation),
            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("salt").forGetter(p -> p.shrineSalt),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("search_chunks", 4).forGetter(p -> p.searchChunks)
    ).apply(instance, GaleSanctumExpansionPlacement::new)).codec();

    private final int spacing;
    private final int separation;
    private final int searchChunks;
    private final int shrineSalt;
    private final RandomSpreadStructurePlacement shrineSpread;

    public GaleSanctumExpansionPlacement(int spacing, int separation, int salt, int searchChunks) {
        super(Vec3i.ZERO, FrequencyReductionMethod.DEFAULT, 1.0F, salt, Optional.empty());
        this.spacing = spacing;
        this.separation = separation;
        this.searchChunks = searchChunks;
        this.shrineSalt = salt;
        this.shrineSpread = new RandomSpreadStructurePlacement(spacing, separation, RandomSpreadType.LINEAR, salt);
    }

    private static final ThreadLocal<PlacementMemo> MEMO = ThreadLocal.withInitial(PlacementMemo::new);

    private static final class PlacementMemo {
        private long seed;
        private int x;
        private int z;
        private int spacing;
        private int separation;
        private int salt;
        private int searchChunks;
        private boolean valid;
        private boolean value;
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int x, int z) {
        long seed = state.getLevelSeed();
        PlacementMemo memo = MEMO.get();
        if (memo.valid && memo.seed == seed && memo.x == x && memo.z == z && memo.spacing == this.spacing
                && memo.separation == this.separation && memo.salt == this.shrineSalt && memo.searchChunks == this.searchChunks) {
            return memo.value;
        }
        boolean found = false;
        for (int rx = Math.floorDiv(x - this.searchChunks, this.spacing); rx <= Math.floorDiv(x + this.searchChunks, this.spacing); rx++) {
            for (int rz = Math.floorDiv(z - this.searchChunks, this.spacing); rz <= Math.floorDiv(z + this.searchChunks, this.spacing); rz++) {
                ChunkPos candidate = this.shrineSpread.getPotentialStructureChunk(seed, rx * this.spacing, rz * this.spacing);
                if (candidate.getChessboardDistance(new ChunkPos(x, z)) <= this.searchChunks) {
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        memo.seed = seed;
        memo.x = x;
        memo.z = z;
        memo.spacing = this.spacing;
        memo.separation = this.separation;
        memo.salt = this.shrineSalt;
        memo.searchChunks = this.searchChunks;
        memo.valid = true;
        memo.value = found;
        return found;
    }

    @Override
    public StructurePlacementType<?> type() {
        return GaleSanctumStructures.WIND_SHRINE_EXPANSION_PLACEMENT.get();
    }
}

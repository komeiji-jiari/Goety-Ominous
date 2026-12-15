package com.qiuyue.goetyominous.common.worldgen.crypt;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.Optional;

public class CatacombsStructure extends Structure {

    public static final Codec<CatacombsStructure> CODEC = RecordCodecBuilder.<CatacombsStructure>mapCodec(instance ->
            instance.group(settingsCodec(instance))
                    .apply(instance, CatacombsStructure::new)).codec();

    public CatacombsStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        return CryptGeneration.findGenerationPoint(context);
    }

    @Override
    public StructureType<?> type() {
        return CryptStructures.CATACOMBS.get();
    }
}

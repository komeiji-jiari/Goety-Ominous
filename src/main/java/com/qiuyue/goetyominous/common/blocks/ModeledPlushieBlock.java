package com.qiuyue.goetyominous.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ModeledPlushieBlock extends PlushieBlock {
    public enum Kind {
        GREEN_SMITH,
        NAMELESS_ONE,
        HEAVY_SILT_MARBLE
    }

    public static final float MODEL_SCALE = 0.85F;
    private static final VoxelShape MODEL_SHAPE = Block.box(
            8.0D - 6.262D * MODEL_SCALE, 0.0D, 8.0D - 6.262D * MODEL_SCALE,
            8.0D + 6.262D * MODEL_SCALE, 20.0D * MODEL_SCALE, 8.0D + 6.262D * MODEL_SCALE);
    private static final VoxelShape[][][][] MODELED_SHAPES = new VoxelShape[3][4][16][75];

    private final Kind kind;
    private final String glowTexture;

    public ModeledPlushieBlock(String name, Kind kind) {
        this(name, kind, null);
    }

    public ModeledPlushieBlock(String name, Kind kind, String glowTexture) {
        super(name);
        this.kind = kind;
        this.glowTexture = glowTexture;
    }

    public Kind getKind() {
        return this.kind;
    }

    public String getGlowTexture() {
        return this.glowTexture;
    }

    @Override
    public boolean canUpgrade() {
        return false;
    }

    @Override
    public boolean isIndestructible() {
        return true;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(SIZE) == 1 ? MODEL_SHAPE : super.getShape(state, level, pos, context);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(SIZE) == 1 ? MODEL_SHAPE : super.getCollisionShape(state, level, pos, context);
    }

    @Override
    protected float getModelHalfWidth() {
        return 6.262F * MODEL_SCALE;
    }

    @Override
    protected float getModelZMin() {
        return -6.262F * MODEL_SCALE;
    }

    @Override
    protected float getModelZMax() {
        return 6.262F * MODEL_SCALE;
    }

    @Override
    protected float getModelTop() {
        return 20.0F * MODEL_SCALE;
    }

    @Override
    protected VoxelShape[][][][] getShapeCache() {
        return MODELED_SHAPES;
    }
}

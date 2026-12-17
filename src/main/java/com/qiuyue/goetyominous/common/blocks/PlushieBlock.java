package com.qiuyue.goetyominous.common.blocks;

import com.Polarice3.Goety.init.ModSounds;
import com.qiuyue.goetyominous.common.blocks.entities.PlushieBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PlushieBlock extends BaseEntityBlock implements SimpleWaterloggedBlock, Equipable {
    public static final IntegerProperty ROTATION = BlockStateProperties.ROTATION_16;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final IntegerProperty SIZE = IntegerProperty.create("size", 1, 3);
    public static final BooleanProperty MASTER = BooleanProperty.create("master");
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    private static final VoxelShape SHAPE = Block.box(3.0D, 0.0D, 3.0D, 13.0D, 15.0D, 13.0D);
    private static final VoxelShape CELL_SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    private static final VoxelShape[][][][] SHAPES = new VoxelShape[3][4][16][75];

    public String name;
    public static final String EXPLOSION_PROOF_TEXTURE = "him";
    private static final String MESSAGE_KEY_PREFIX = "message.goetyominous.plushie.";
    private static final float PLUSHIE_MESSAGE_CHANCE = 0.3F;
    private static final SoundEvent[] CONDUIT_SOUNDS = new SoundEvent[]{
            SoundEvents.CONDUIT_ACTIVATE,
            SoundEvents.CONDUIT_AMBIENT,
            SoundEvents.CONDUIT_AMBIENT_SHORT,
            SoundEvents.CONDUIT_ATTACK_TARGET,
            SoundEvents.CONDUIT_DEACTIVATE
    };
    private static final List<RegistryObject<SoundEvent>> NECROMANCER_SOUNDS = List.of(
            ModSounds.NECROMANCER_AMBIENT,
            ModSounds.NECROMANCER_HURT,
            ModSounds.NECROMANCER_DEATH,
            ModSounds.NECROMANCER_STEP,
            ModSounds.NECROMANCER_LAUGH
    );

    protected PlushieBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public PlushieBlock(String name) {
        this(BlockBehaviour.Properties.of()
                .mapColor(MapColor.SNOW)
                .instrument(NoteBlockInstrument.GUITAR)
                .strength(0.8F)
                .sound(SoundType.WOOL)
                .noOcclusion()
                .instabreak()
                .pushReaction(PushReaction.BLOCK));
        this.name = name;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(ROTATION, 0)
                .setValue(WATERLOGGED, Boolean.FALSE)
                .setValue(SIZE, 1)
                .setValue(FACING, Direction.NORTH)
                .setValue(MASTER, Boolean.TRUE));
    }

    public PlushieBlock() {
        this("");
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.HEAD;
    }

    public String getPlushieName() {
        return this.name;
    }

    public boolean canUpgrade() {
        return true;
    }

    public boolean isUpgradeMaterial(ItemStack stack) {
        return stack.is(Items.WHITE_WOOL);
    }

    public boolean isIndestructible() {
        return EXPLOSION_PROOF_TEXTURE.equals(this.name);
    }

    @Override
    public float getExplosionResistance() {
        if (this.isIndestructible()) {
            return Float.MAX_VALUE;
        }
        return super.getExplosionResistance();
    }

    private SoundEvent getSqueezeSound(Level level) {
        if ("player_7".equals(this.name) || "player_seven".equals(this.name) || "eunice_carrill".equals(this.name)) {
            return level.random.nextBoolean() ? SoundEvents.CAT_HURT : SoundEvents.CAT_DEATH;
        }
        if ("lll152".equals(this.name)) {
            return SoundEvents.WITHER_AMBIENT;
        }
        if ("skillupper".equals(this.name)) {
            return level.random.nextBoolean() ? SoundEvents.AXOLOTL_HURT : SoundEvents.AXOLOTL_DEATH;
        }
        if ("wu1wu2".equals(this.name) || "heavy_silt_marble".equals(this.name)) {
            return SoundEvents.GENERIC_SPLASH;
        }
        if (this instanceof ApostlePlushieBlock) {
            return ModSounds.APOSTLE_AMBIENT.get();
        }
        if (this instanceof ModeledPlushieBlock) {
            return NECROMANCER_SOUNDS.get(level.random.nextInt(NECROMANCER_SOUNDS.size())).get();
        }
        if ("kun_kun".equals(this.name)) {
            return level.random.nextBoolean() ? SoundEvents.CHICKEN_HURT : SoundEvents.CHICKEN_DEATH;
        }
        if ("feardeepwindis".equals(this.name)) {
            return CONDUIT_SOUNDS[level.random.nextInt(CONDUIT_SOUNDS.length)];
        }
        return ModSounds.PLUSHIE_SQUEEZE.get();
    }

    private void sendPlushieMessage(Player player) {
        if (!"player_7".equals(this.name) && !"player_seven".equals(this.name) && !"eunice_carrill".equals(this.name)) {
            return;
        }
        if (player.getRandom().nextFloat() >= PLUSHIE_MESSAGE_CHANCE) {
            return;
        }
        List<String> messages = new ArrayList<>();
        for (Map.Entry<String, String> entry : Language.getInstance().getLanguageData().entrySet()) {
            if (entry.getKey().startsWith(MESSAGE_KEY_PREFIX) && !entry.getValue().isEmpty()) {
                messages.add(entry.getValue());
            }
        }
        if (!messages.isEmpty()) {
            player.displayClientMessage(Component.literal(
                    messages.get(player.getRandom().nextInt(messages.size()))), false);
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        BlockPos master = findMaster(level, pos, state);
        if (master != null && level.getBlockEntity(master) instanceof PlushieBlockEntity entity) {
            PlushieBlockEntity.startAnimating(entity);
        }
        if (level.isClientSide) {
            this.sendPlushieMessage(player);
            return InteractionResult.SUCCESS;
        }
        level.playSound(null, pos, this.getSqueezeSound(level), SoundSource.BLOCKS, 1.0F, 1.0F);
        level.gameEvent(player, GameEvent.BLOCK_ACTIVATE, pos);
        return InteractionResult.CONSUME;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        int size = getItemSize(context.getItemInHand());
        Direction away = Direction.fromYRot((double) context.getRotation());
        Direction left = away.getCounterClockWise();
        BlockState base = this.defaultBlockState()
                .setValue(ROTATION, Mth.floor((double) (context.getRotation() * 16.0F / 360.0F) + 0.5D) & 15)
                .setValue(WATERLOGGED, level.getFluidState(pos).getType() == Fluids.WATER)
                .setValue(SIZE, size)
                .setValue(FACING, away);
        if (size > 1) {
            CollisionContext collision = context.getPlayer() == null
                    ? CollisionContext.empty()
                    : CollisionContext.of(context.getPlayer());
            BlockState part = base.setValue(MASTER, Boolean.FALSE);
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    BlockPos column = pos.offset(i * away.getStepX() + j * left.getStepX(), 0,
                            i * away.getStepZ() + j * left.getStepZ());
                    for (int k = 0; k < size; k++) {
                        BlockPos check = column.above(k);
                        if (!level.isInWorldBounds(check) || !level.getBlockState(check).canBeReplaced()) {
                            return null;
                        }
                        if (!level.isUnobstructed(part, check, collision)) {
                            return null;
                        }
                    }
                }
            }
        }
        return base;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        if (level.isClientSide) {
            return;
        }
        int size = state.getValue(SIZE);
        if (size <= 1) {
            return;
        }
        Direction away = state.getValue(FACING);
        Direction left = away.getCounterClockWise();
        BlockState part = state.setValue(MASTER, Boolean.FALSE);
        for (int k = 0; k < size; k++) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (k == 0 && i == 0 && j == 0) {
                        continue;
                    }
                    BlockPos p = pos.offset(i * away.getStepX() + j * left.getStepX(), k,
                            i * away.getStepZ() + j * left.getStepZ());
                    level.setBlock(p, part.setValue(WATERLOGGED,
                            level.getFluidState(p).getType() == Fluids.WATER), 3);
                }
            }
        }
        for (int k = 0; k < size; k++) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    BlockPos cell = pos.offset(i * away.getStepX() + j * left.getStepX(), k,
                            i * away.getStepZ() + j * left.getStepZ());
                    BlockState placed = level.getBlockState(cell);
                    if (placed.is(this) && placed.getValue(SIZE) == size
                            && placed.getValue(MASTER) == (k == 0 && i == 0 && j == 0)) {
                        continue;
                    }
                    for (int a = 0; a < size; a++) {
                        for (int b = 0; b < size; b++) {
                            for (int c = 0; c < size; c++) {
                                BlockPos q = pos.offset(a * away.getStepX() + b * left.getStepX(), c,
                                        a * away.getStepZ() + b * left.getStepZ());
                                if (level.getBlockState(q).is(this)) {
                                    level.setBlock(q, Blocks.AIR.defaultBlockState(), 3);
                                }
                            }
                        }
                    }
                    if (!(placer instanceof Player player) || !player.isCreative()) {
                        Block.popResource(level, pos, stack.copyWithCount(1));
                    }
                    return;
                }
            }
        }
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(ROTATION, rotation.rotate(state.getValue(ROTATION), 16))
                .setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.setValue(ROTATION, mirror.mirror(state.getValue(ROTATION), 16))
                .setValue(FACING, mirror.mirror(state.getValue(FACING)));
    }

    @Override
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState,
                                  LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        if (!state.getValue(WATERLOGGED) && fluidState.getType() == Fluids.WATER) {
            level.setBlock(pos, state.setValue(WATERLOGGED, Boolean.TRUE), 3);
            level.scheduleTick(pos, fluidState.getType(), fluidState.getType().getTickDelay(level));
            return true;
        }
        return false;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.getCollisionShape(state, level, pos, context);
    }

    protected float getModelHalfWidth() {
        return 5.25F;
    }

    protected float getModelZMin() {
        return -4.25F;
    }

    protected float getModelZMax() {
        return 5.5F;
    }

    protected float getModelTop() {
        return 15.5F;
    }

    protected VoxelShape[][][][] getShapeCache() {
        return SHAPES;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int size = state.getValue(SIZE);
        if (size <= 1) {
            return SHAPE;
        }
        BlockPos master = findMaster(level, pos, state);
        if (master == null) {
            return CELL_SHAPE;
        }
        int dx = pos.getX() - master.getX();
        int dy = pos.getY() - master.getY();
        int dz = pos.getZ() - master.getZ();
        VoxelShape[] byCell = this.getShapeCache()[size - 1]
                [state.getValue(FACING).get2DDataValue()][state.getValue(ROTATION)];
        int key = ((dx + 2) * 5 + (dz + 2)) * 3 + dy;
        VoxelShape shape = byCell[key];
        if (shape == null) {
            shape = this.buildMultiShape(state, dx, dy, dz);
            byCell[key] = shape;
        }
        return shape;
    }

    private VoxelShape buildMultiShape(BlockState state, int dx, int dy, int dz) {
        int size = state.getValue(SIZE);
        Direction away = state.getValue(FACING);
        Direction left = away.getCounterClockWise();
        double angle = Math.toRadians(22.5D * state.getValue(ROTATION));
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        float halfWidth = this.getModelHalfWidth();
        float zMin = this.getModelZMin();
        float zMax = this.getModelZMax();
        double scale = size / 16.0D;
        double minX = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;
        double minZ = Double.MAX_VALUE;
        double maxZ = -Double.MAX_VALUE;
        for (float u : new float[]{-halfWidth, halfWidth}) {
            for (float v : new float[]{zMin, zMax}) {
                double x = (u * cos - v * sin) * scale;
                double z = (u * sin + v * cos) * scale;
                minX = Math.min(minX, x);
                maxX = Math.max(maxX, x);
                minZ = Math.min(minZ, z);
                maxZ = Math.max(maxZ, z);
            }
        }
        double centerX = 0.5D + (size - 1) * 0.5D * (away.getStepX() + left.getStepX());
        double centerZ = 0.5D + (size - 1) * 0.5D * (away.getStepZ() + left.getStepZ());
        double x0 = Math.max(0.0D, (centerX + minX - dx) * 16.0D);
        double x1 = Math.min(16.0D, (centerX + maxX - dx) * 16.0D);
        double z0 = Math.max(0.0D, (centerZ + minZ - dz) * 16.0D);
        double z1 = Math.min(16.0D, (centerZ + maxZ - dz) * 16.0D);
        double yTop = (this.getModelTop() * scale - dy) * 16.0D;
        double y0 = 0.0D;
        double y1 = dy == size - 1 && yTop > 16.0D ? yTop : Math.min(16.0D, yTop);
        if (x0 >= x1 || y0 >= y1 || z0 >= z1) {
            return Shapes.empty();
        }
        return Shapes.box(x0 / 16.0D, y0 / 16.0D, z0 / 16.0D, x1 / 16.0D, y1 / 16.0D, z1 / 16.0D);
    }

    @Override
    public ItemStack getCloneItemStack(BlockGetter level, BlockPos pos, BlockState state) {
        ItemStack stack = new ItemStack(this);
        int size = state.getValue(SIZE);
        if (size > 1) {
            setItemSize(stack, size);
        }
        return stack;
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!level.isClientSide && state.is(this) && !(newState.getBlock() instanceof PlushieBlock)) {
            int size = state.getValue(SIZE);
            if (size > 1) {
                BlockState masterState;
                BlockPos master;
                if (state.getValue(MASTER)) {
                    master = pos;
                    masterState = state;
                } else {
                    master = findMaster(level, pos, state);
                    masterState = master == null ? null : level.getBlockState(master);
                }
                if (master != null && masterState != null) {
                    Direction away = masterState.getValue(FACING);
                    Direction left = away.getCounterClockWise();
                    for (int k = 0; k < size; k++) {
                        for (int i = 0; i < size; i++) {
                            for (int j = 0; j < size; j++) {
                                BlockPos p = master.offset(i * away.getStepX() + j * left.getStepX(), k,
                                        i * away.getStepZ() + j * left.getStepZ());
                                if (p.equals(pos)) {
                                    continue;
                                }
                                BlockState other = level.getBlockState(p);
                                if (other.is(this) && other.getValue(SIZE) == size) {
                                    level.setBlock(p, other.getFluidState().createLegacyBlock(), 3);
                                }
                            }
                        }
                    }
                }
            }
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
        return false;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ROTATION, WATERLOGGED, SIZE, FACING, MASTER);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return state.getValue(MASTER) ? new PlushieBlockEntity(pos, state) : null;
    }

    @Nullable
    public static BlockPos findMaster(BlockGetter level, BlockPos pos, BlockState state) {
        if (state.getValue(MASTER)) {
            return pos;
        }
        int size = state.getValue(SIZE);
        if (size <= 1) {
            return pos;
        }
        for (int dy = -(size - 1); dy <= 0; dy++) {
            for (int dx = -(size - 1); dx <= size - 1; dx++) {
                for (int dz = -(size - 1); dz <= size - 1; dz++) {
                    BlockPos candidate = pos.offset(dx, dy, dz);
                    BlockState candidateState = level.getBlockState(candidate);
                    if (!candidateState.is(state.getBlock()) || !candidateState.getValue(MASTER)
                            || candidateState.getValue(SIZE) != size) {
                        continue;
                    }
                    Direction away = candidateState.getValue(FACING);
                    Direction left = away.getCounterClockWise();
                    int i = -(dx * away.getStepX() + dz * away.getStepZ());
                    int j = -(dx * left.getStepX() + dz * left.getStepZ());
                    if (i >= 0 && i < size && j >= 0 && j < size && -dy >= 0 && -dy < size) {
                        return candidate;
                    }
                }
            }
        }
        return null;
    }

    public static int getItemSize(ItemStack stack) {
        CompoundTag tag = stack.getTagElement(BlockItem.BLOCK_STATE_TAG);
        if (tag != null) {
            int size = tag.getInt("size");
            if (size > 0) {
                return Mth.clamp(size, 1, 3);
            }
            String raw = tag.getString("size");
            if (!raw.isEmpty()) {
                try {
                    return Mth.clamp(Integer.parseInt(raw), 1, 3);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return 1;
    }

    public static void setItemSize(ItemStack stack, int size) {
        if (size <= 1) {
            CompoundTag tag = stack.getTagElement(BlockItem.BLOCK_STATE_TAG);
            if (tag != null) {
                tag.remove("size");
                if (tag.isEmpty()) {
                    stack.removeTagKey(BlockItem.BLOCK_STATE_TAG);
                }
            }
            return;
        }
        stack.getOrCreateTagElement(BlockItem.BLOCK_STATE_TAG)
                .putString("size", Integer.toString(Mth.clamp(size, 1, 3)));
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return (world, pos, blockState, blockEntity) -> {
            if (blockEntity instanceof PlushieBlockEntity plushie) {
                PlushieBlockEntity.animation(plushie);
            }
        };
    }
}

package com.qiuyue.goetyominous.common.blocks;

import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.blocks.trial.TrialSoundTypes;
import com.qiuyue.goetyominous.common.entities.hostile.Hurricane;
import com.qiuyue.goetyominous.common.init.ModEffects;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.init.ModSounds;
import javax.annotation.Nullable;

import com.qiuyue.goetyominous.utils.HurricaneCoreSummon;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class WhirlingCageBlock extends Block {
    private static final double CORE_HEIGHT = 0.25D;
    private static final double BREAKER_RADIUS = 6.0D;
    private static final Map<ResourceKey<Level>, Map<BlockPos, UUID>> PENDING_BREAKER = new ConcurrentHashMap<>();

    public WhirlingCageBlock() {
        super(Properties.of()
                .mapColor(MapColor.METAL)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 1200.0F)
                .sound(TrialSoundTypes.TRIAL_SPAWNER)
                .noOcclusion()
                .isValidSpawn((state, level, pos, type) -> false)
                .isRedstoneConductor((state, level, pos) -> false)
                .isSuffocating((state, level, pos) -> false)
                .isViewBlocking((state, level, pos) -> false));
    }

    @Override
    public void playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (player != null && level instanceof ServerLevel serverLevel) {
            putBreaker(serverLevel, pos.immutable(), player);
        }
        super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (level instanceof ServerLevel serverLevel) {
            Player breaker = takeBreaker(serverLevel, pos);
            if (!state.is(newState.getBlock()) && !isMoving) {
                if (breaker != null && breaker.level() != level) {
                    breaker = null;
                }
                if (breaker == null) {
                    breaker = serverLevel.getNearestPlayer(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, BREAKER_RADIUS, true);
                }
                if (breaker == null || !breaker.isCreative()) {
                    this.spawnHurricane(serverLevel, pos, breaker);
                }
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    private static void putBreaker(ServerLevel level, BlockPos pos, Player player) {
        PENDING_BREAKER.computeIfAbsent(level.dimension(), key -> new ConcurrentHashMap<>()).put(pos, player.getUUID());
    }

    @Nullable
    private static Player takeBreaker(ServerLevel level, BlockPos pos) {
        ResourceKey<Level> dimension = level.dimension();
        Map<BlockPos, UUID> pending = PENDING_BREAKER.get(dimension);
        if (pending == null) {
            return null;
        }
        UUID uuid = pending.remove(pos);
        if (pending.isEmpty()) {
            PENDING_BREAKER.remove(dimension, pending);
        }
        return uuid == null ? null : level.getPlayerByUUID(uuid);
    }

    private void spawnHurricane(ServerLevel level, BlockPos pos, @Nullable Player player) {
        Hurricane hurricane = new Hurricane(ModEntityTypes.HURRICANE.get(), level);
        BlockPos support = pos.below();
        for (int i = 0; i < 8 && level.getBlockState(support).getCollisionShape(level, support).isEmpty(); i++) {
            support = support.below();
        }
        Vec3 ground = new Vec3(pos.getX() + 0.5D, support.getY() + 1.0D, pos.getZ() + 0.5D);
        hurricane.setPos(ground);
        hurricane.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED, null, null);
        if (player != null && MobUtil.validEntity(player)) {
            hurricane.setTarget(player);
        }
        hurricane.setPersistenceRequired();
        if (player != null && ModEffects.triggerOminous(player)) {
            Hurricane.applyOminousBoon(hurricane);
        }
        level.addFreshEntity(new HurricaneCoreSummon(level, ground.add(0.0D, CORE_HEIGHT, 0.0D), ground.y, hurricane));
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(3) == 0) {
            level.playLocalSound(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, ModSounds.BREEZE_WHIRL.get(), SoundSource.BLOCKS,
                    0.6F, 0.5F + random.nextFloat() * 0.3F, false);
        }
        double angle = random.nextDouble() * Math.PI * 2.0D;
        level.addParticle(ParticleTypes.CLOUD, pos.getX() + 0.5D + Math.cos(angle) * 0.3D, pos.getY() + 0.3D + random.nextDouble() * 0.4D,
                pos.getZ() + 0.5D + Math.sin(angle) * 0.3D, -Math.sin(angle) * 0.03D, 0.01D, Math.cos(angle) * 0.03D);
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return true;
    }

    @Override
    public float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0F;
    }
}

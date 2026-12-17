package com.qiuyue.goetyominous.common.items;

import com.Polarice3.Goety.common.items.revive.ReviveServantItem;
import com.Polarice3.Goety.common.ritual.RitualRequirements;
import com.Polarice3.Goety.config.ItemConfig;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.SEHelper;
import com.qiuyue.goetyominous.common.blocks.entities.HurricaneCoreBlockEntity;
import com.qiuyue.goetyominous.common.entities.ally.mobs.BreezeServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.HurricaneServant;
import com.qiuyue.goetyominous.common.entities.hostile.BreezeEntity;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import com.qiuyue.goetyominous.common.init.ModSounds;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

public class HurricaneCoreItem extends ReviveServantItem {

    private final Block block;

    public HurricaneCoreItem(Block block) {
        super(new Properties()
                .rarity(Rarity.UNCOMMON)
                .setNoRepair()
                .fireResistant()
                .stacksTo(1));
        this.block = block;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        if (player != null && SEHelper.isOnCooldown(player, stack)) {
            return InteractionResult.FAIL;
        }
        BlockPlaceContext placeContext = new BlockPlaceContext(context);
        if (!placeContext.canPlace()) {
            return InteractionResult.FAIL;
        }
        BlockState state = this.block.getStateForPlacement(placeContext);
        if (state == null) {
            return InteractionResult.FAIL;
        }
        Level level = placeContext.getLevel();
        BlockPos pos = placeContext.getClickedPos();
        if (!level.setBlock(pos, state, 11)) {
            return InteractionResult.FAIL;
        }
        if (level.getBlockEntity(pos) instanceof HurricaneCoreBlockEntity coreBlockEntity) {
            coreBlockEntity.setCore(stack.copy());
        }
        BlockState placedState = level.getBlockState(pos);
        if (placedState.is(this.block)) {
            placedState.getBlock().setPlacedBy(level, pos, placedState, player, stack);
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.PLACED_BLOCK.trigger(serverPlayer, pos, stack);
            }
        }
        SoundType soundType = placedState.getSoundType();
        level.playSound(player, pos, soundType.getPlaceSound(), SoundSource.BLOCKS,
                (soundType.getVolume() + 1.0F) / 2.0F, soundType.getPitch() * 0.8F);
        level.gameEvent(GameEvent.BLOCK_PLACE, pos, GameEvent.Context.of(player, placedState));
        if (player == null || !player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        boolean ownServant = target instanceof BreezeServant servantBreeze && servantBreeze.getTrueOwner() == player;
        if (!ownServant && !(target instanceof BreezeEntity)) {
            return InteractionResult.PASS;
        }
        if (SEHelper.isOnCooldown(player, stack)) {
            return InteractionResult.FAIL;
        }
        LivingEntity breeze = target;
        Level level = player.level();
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        Entity entity = ReviveServantItem.getSummon(stack, level);
        if (entity == null) {
            HurricaneServant fresh = new HurricaneServant(ModEntityTypes.HURRICANE_SERVANT.get(), level);
            fresh.setTrueOwner(player);
            entity = fresh;
        }
        if (entity instanceof HurricaneServant servant && servant.getTrueOwner() == player
                && RitualRequirements.canSummon(level, player, ModEntityTypes.HURRICANE_SERVANT.get())) {
            servant.setHealth(servant.getMaxHealth());
            servant.setPos(breeze.getX(), breeze.getY(), breeze.getZ());
            servant.lookAt(EntityAnchorArgument.Anchor.EYES, player.position());
            if (level.addFreshEntity(servant)) {
                servant.spawnAnim();
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ModParticleTypes.GUST_EMITTER_LARGE.get(), servant.getX(), servant.getY(), servant.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
                    serverLevel.sendParticles(ParticleTypes.CLOUD, servant.getX(), servant.getY(1.0D), servant.getZ(), 30, 0.8D, 1.0D, 0.8D, 0.05D);
                }
                level.playSound(null, servant.getX(), servant.getY(), servant.getZ(), ModSounds.BREEZE_WIND_CHARGE_BURST.get(), SoundSource.PLAYERS, 2.0F, 0.6F);
                level.playSound(null, servant.getX(), servant.getY(), servant.getZ(), ModSounds.BREEZE_IDLE_GROUND.get(), SoundSource.PLAYERS, 2.0F, 0.45F);
                breeze.discard();
                player.swing(hand);
                SEHelper.addCooldown(player, this, MathHelper.secondsToTicks(ItemConfig.ReviveSecondsCool.get()));
                stack.shrink(1);
                return InteractionResult.CONSUME;
            }
        }
        return InteractionResult.FAIL;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (level == null) {
            return;
        }
        Entity entity = ReviveServantItem.getSummon(stack, level);
        if (entity == null) {
            return;
        }
        if (stack.getTag() != null && stack.getTag().contains("owner_name")) {
            tooltip.add(Component.translatable("tooltip.goety.arcaPlayer").withStyle(ChatFormatting.GRAY)
                    .append(Component.literal(stack.getTag().getString("owner_name")).withStyle(ChatFormatting.GRAY)));
        }
        if (entity.getCustomName() != null) {
            tooltip.add(Component.translatable("tooltip.goety.customName").withStyle(ChatFormatting.GRAY)
                    .append(Component.literal("").append(entity.getCustomName()).withStyle(ChatFormatting.GRAY)));
        }
    }
}

package com.qiuyue.goetyominous.common.entities.ai;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.config.MobsConfig;
import com.qiuyue.goetyominous.common.explore.ExpeditionLootStorage;
import com.qiuyue.goetyominous.common.explore.IExpeditionChestLink;
import com.qiuyue.goetyominous.common.explore.IExpeditionLootHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.Container;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ExpeditionLootChestGoal<T extends Summoned & IExpeditionLootHolder & IExpeditionChestLink> extends MoveToBlockGoal {
    public final T servant;
    public boolean hasOpenedChest;
    public int searchRange;

    public ExpeditionLootChestGoal(T servant) {
        this(servant, MobsConfig.IllagerServantChestRange.get());
    }

    public ExpeditionLootChestGoal(T servant, int range) {
        super(servant, 0.75, range);
        this.servant = servant;
        this.searchRange = range;
    }

    @Override
    protected boolean findNearestBlock() {
        BlockPos lootChestPos = this.servant.getExpeditionChestPos();
        if (lootChestPos != null) {
            this.blockPos = lootChestPos;
            return this.servant.distanceToSqr((double) ((float) lootChestPos.getX() + 0.5F), (double) ((float) lootChestPos.getY() + 0.5F), (double) ((float) lootChestPos.getZ() + 0.5F)) <= (double) Mth.square(this.searchRange);
        }
        return false;
    }

    @Override
    public boolean canUse() {
        if (this.servant.isFollowing() || this.servant.isStaying()) {
            return false;
        }
        if (!this.servant.hasExpeditionLoot() || !this.servant.hasExpeditionChestLink()) {
            return false;
        }
        BlockPos chestPos = this.servant.getExpeditionChestPos();
        if (chestPos == null || this.getChest(this.servant.level(), chestPos) == null) {
            return false;
        }
        if (!ExpeditionLootStorage.hasRoom(this.servant.level(), chestPos, this.servant.getExpeditionLoot())) {
            return false;
        }
        if (this.servant.isBaby()) {
            return false;
        }
        if (this.servant.getTarget() != null) {
            return false;
        }
        return this.findNearestBlock();
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() && this.canUse();
    }

    @Override
    protected boolean isValidTarget(LevelReader world, BlockPos pos) {
        return pos != null && this.getChest(world, pos) != null;
    }

    public @Nullable Container getChest(LevelReader world, BlockPos pos) {
        BlockState blockState = world.getBlockState(pos);
        Block block = blockState.getBlock();
        if (block instanceof ChestBlock chestBlock) {
            if (world instanceof Level level) {
                return ChestBlock.getContainer(chestBlock, blockState, level, pos, true);
            }
        }
        if (blockState.getBlock() instanceof BaseEntityBlock) {
            BlockEntity entity = world.getBlockEntity(pos);
            if (entity instanceof Container container) {
                return container;
            }
        }
        return null;
    }

    public boolean hasLineOfSightChest() {
        HitResult hitResult = this.servant.level().clip(new ClipContext(this.servant.getEyePosition(1.0F), new Vec3((double) this.blockPos.getX() + 0.5, (double) this.blockPos.getY() + 0.5, (double) this.blockPos.getZ() + 0.5), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.servant));
        if (!(hitResult instanceof BlockHitResult blockHitResult)) {
            return true;
        } else {
            BlockPos pos = blockHitResult.getBlockPos();
            return pos.equals(this.blockPos) || this.servant.level().isEmptyBlock(pos) || this.servant.level().getBlockEntity(pos) == this.servant.level().getBlockEntity(this.blockPos);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.blockPos == null) {
            this.stop();
        } else {
            Container chest = this.getChest(this.servant.level(), this.blockPos);
            if (chest != null) {
                double distance = this.servant.distanceToSqr((double) ((float) this.blockPos.getX() + 0.5F), (double) ((float) this.blockPos.getY() + 0.5F), (double) ((float) this.blockPos.getZ() + 0.5F));
                if (this.hasLineOfSightChest()) {
                    if (this.isReachedTarget() && distance <= 3.0) {
                        this.toggleChest(chest, false);
                        this.chestInteract(chest);
                        this.stop();
                    } else if (distance < 5.0 && !this.hasOpenedChest) {
                        this.hasOpenedChest = true;
                        this.toggleChest(chest, true);
                    }
                }
            }
        }
    }

    public void chestInteract(Container container) {
        List<ItemStack> loot = this.servant.getExpeditionLoot();
        int index = 0;
        boolean changed = false;
        while (index < loot.size()) {
            ItemStack stack = loot.get(index);
            if (stack.isEmpty()) {
                loot.remove(index);
                continue;
            }
            int inserted = insert(container, stack);
            if (inserted > 0) {
                stack.shrink(inserted);
                changed = true;
            }
            if (stack.isEmpty()) {
                loot.remove(index);
                continue;
            }
            index++;
        }
        if (changed) {
            container.setChanged();
        }
    }

    private static int insert(Container container, ItemStack stack) {
        int remaining = stack.getCount();
        for (int i = 0; i < container.getContainerSize() && remaining > 0; i++) {
            ItemStack existing = container.getItem(i);
            if (existing.isEmpty() || !ItemStack.isSameItemSameTags(existing, stack)) {
                continue;
            }
            int capacity = Math.min(existing.getMaxStackSize(), container.getMaxStackSize()) - existing.getCount();
            if (capacity <= 0) {
                continue;
            }
            int moved = Math.min(capacity, remaining);
            existing.grow(moved);
            remaining -= moved;
        }
        for (int i = 0; i < container.getContainerSize() && remaining > 0; i++) {
            if (!container.getItem(i).isEmpty()) {
                continue;
            }
            ItemStack copy = stack.copy();
            int moved = Math.min(remaining, Math.min(copy.getMaxStackSize(), container.getMaxStackSize()));
            copy.setCount(moved);
            container.setItem(i, copy);
            remaining -= moved;
        }
        return stack.getCount() - remaining;
    }

    @Override
    public void stop() {
        super.stop();
        if (this.blockPos != null) {
            BlockEntity blockEntity = this.servant.level().getBlockEntity(this.blockPos);
            if (blockEntity instanceof Container container) {
                this.toggleChest(container, false);
            }
        }
        this.blockPos = BlockPos.ZERO;
        this.hasOpenedChest = false;
    }

    public void toggleChest(Container container, boolean open) {
        if (container instanceof ChestBlockEntity chest) {
            if (open) {
                this.servant.level().blockEvent(this.blockPos, chest.getBlockState().getBlock(), 1, 1);
            } else {
                this.servant.level().blockEvent(this.blockPos, chest.getBlockState().getBlock(), 1, 0);
            }
            this.servant.level().updateNeighborsAt(this.blockPos, chest.getBlockState().getBlock());
            this.servant.level().updateNeighborsAt(this.blockPos.below(), chest.getBlockState().getBlock());
        }
    }
}

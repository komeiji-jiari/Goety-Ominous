package com.qiuyue.goetyominous.common.entities.ai;

import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.qiuyue.goetyominous.common.entities.ally.mobs.PiglinServant;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;

public class PiglinBannerLoomGoal extends Goal {
    private final PiglinServant piglin;
    @Nullable
    private BlockPos loom;
    @Nullable
    private Path path;
    private int workTick;

    public PiglinBannerLoomGoal(PiglinServant piglin) {
        this.piglin = piglin;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (this.piglin.isBaby() || !this.piglin.getMainHandItem().is(ItemTags.BANNERS)
                || this.piglin.getTarget() != null || !this.piglin.hasLeaderBannerPattern()) {
            return false;
        }
        this.loom = this.findLoom();
        if (this.loom != null) {
            Path path = this.piglin.getNavigation().createPath(this.loom, 1);
            if (path != null && path.canReach()) {
                this.path = path;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return this.loom != null && this.path != null && this.path.canReach()
                && this.piglin.getMainHandItem().is(ItemTags.BANNERS)
                && this.piglin.level().getBlockState(this.loom).is(Blocks.LOOM);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void stop() {
        this.loom = null;
        this.path = null;
        this.workTick = 0;
    }

    @Override
    public void tick() {
        if (this.loom == null) {
            this.stop();
            return;
        }
        if (this.piglin.distanceToSqr(Vec3.atBottomCenterOf(this.loom)) > (double) Mth.square(2)) {
            this.piglin.getNavigation().moveTo((double) this.loom.getX(), (double) this.loom.getY(),
                    (double) this.loom.getZ(), 0.5D);
        } else {
            this.piglin.getNavigation().stop();
            this.piglin.lookAt(EntityAnchorArgument.Anchor.EYES, Vec3.atBottomCenterOf(this.loom));
            ++this.workTick;
            if (this.workTick > 100) {
                this.piglin.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
                ItemStack result = this.piglin.getLeaderBannerWithNameInstance();
                ItemEntity itementity = new ItemEntity(this.piglin.level(),
                        (double) ((float) this.loom.getX() + 0.5F),
                        (double) ((float) this.loom.getY() + 1.0F),
                        (double) ((float) this.loom.getZ() + 0.5F), result);
                itementity.setDefaultPickUpDelay();
                this.piglin.playSound(SoundEvents.UI_LOOM_TAKE_RESULT);
                this.piglin.level().addFreshEntity(itementity);
                if (this.piglin.level() instanceof ServerLevel serverLevel) {
                    ServerParticleUtil.addParticlesAroundMiddleSelf(serverLevel, ParticleTypes.HAPPY_VILLAGER, this.piglin);
                }
                this.loom = null;
                this.path = null;
                this.workTick = 0;
            }
        }
    }

    @Nullable
    private BlockPos findLoom() {
        List<BlockPos> list = new ArrayList<>();
        for (int i = -8; i <= 8; ++i) {
            for (int j = -8; j <= 8; ++j) {
                for (int k = -8; k <= 8; ++k) {
                    BlockPos pos = this.piglin.blockPosition().offset(i, j, k);
                    if (this.piglin.level().getBlockState(pos).is(Blocks.LOOM)) {
                        list.add(pos);
                    }
                }
            }
        }
        if (!list.isEmpty()) {
            list.sort(Comparator.comparingDouble(pos -> this.piglin.distanceToSqr(Vec3.atCenterOf(pos))));
            return list.get(0);
        }
        return null;
    }
}

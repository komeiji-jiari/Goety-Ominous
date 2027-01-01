package com.qiuyue.goetyominous.common.explore;

import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

public interface IExpeditionChestLink {
    @Nullable
    BlockPos getExpeditionChestPos();

    default boolean hasExpeditionChestLink() {
        return this.getExpeditionChestPos() != null;
    }
}

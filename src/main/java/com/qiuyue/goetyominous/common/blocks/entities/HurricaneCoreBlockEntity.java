package com.qiuyue.goetyominous.common.blocks.entities;

import com.qiuyue.goetyominous.common.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class HurricaneCoreBlockEntity extends BlockEntity {

    private ItemStack core = ItemStack.EMPTY;

    public HurricaneCoreBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.HURRICANE_CORE.get(), pos, state);
    }

    public ItemStack getCore() {
        return this.core;
    }

    public void setCore(ItemStack stack) {
        this.core = stack;
        this.setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("core", this.core.save(new CompoundTag()));
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        this.core = ItemStack.of(tag.getCompound("core"));
    }
}

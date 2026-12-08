package com.qiuyue.goetyominous.common.inventory.container;

import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import com.qiuyue.goetyominous.common.init.ModContainerTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import javax.annotation.Nullable;

public class DarkLlamaMenu extends AbstractContainerMenu {
    private final Container container;
    @Nullable
    private final DarkLlamaServant servant;
    private final int columns;
    private final boolean hasChest;

    public boolean hasChest() {
        return this.hasChest;
    }

    public int getColumns() {
        return this.columns;
    }

    @Nullable
    public DarkLlamaServant getServant() {
        return this.servant;
    }

    public DarkLlamaMenu(int id, Inventory playerInventory, DarkLlamaServant servant) {
        this(id, playerInventory, servant.getInventory(), servant, servant.getInventoryColumns(),
                servant.hasChest());
    }

    public DarkLlamaMenu(int id, Inventory playerInventory, FriendlyByteBuf buf) {
        this(id, playerInventory, buf.readVarInt(), buf.readVarInt(), buf.readBoolean());
    }

    private DarkLlamaMenu(int id, Inventory playerInventory, int entityId, int columns, boolean hasChest) {
        this(id, playerInventory, new SimpleContainer(hasChest ? 2 + 3 * columns : 2),
                resolve(playerInventory, entityId), columns, hasChest);
    }

    private DarkLlamaMenu(int id, Inventory playerInventory, Container container,
            @Nullable DarkLlamaServant servant, int columns, boolean hasChest) {
        super(ModContainerTypes.DARK_LLAMA.get(), id);
        this.container = container;
        this.servant = servant;
        this.columns = columns;
        this.hasChest = hasChest;
        container.startOpen(playerInventory.player);
        this.addSlot(new Slot(container, 0, 8, 18) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(Items.SADDLE) && !this.hasItem()
                        && DarkLlamaMenu.this.servant != null
                        && DarkLlamaMenu.this.servant.isSaddleable();
            }

            @Override
            public boolean isActive() {
                return DarkLlamaMenu.this.servant != null
                        && DarkLlamaMenu.this.servant.isSaddleable();
            }
        });
        this.addSlot(new Slot(container, 1, 8, 36) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return DarkLlamaMenu.this.servant != null
                        && DarkLlamaMenu.this.servant.isArmor(stack);
            }

            @Override
            public boolean isActive() {
                return DarkLlamaMenu.this.servant == null
                        || DarkLlamaMenu.this.servant.canWearArmor();
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });
        if (hasChest) {
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < columns; col++) {
                    this.addSlot(new Slot(container, 2 + col + row * columns,
                            80 + col * 18, 18 + row * 18));
                }
            }
        }
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    @Nullable
    private static DarkLlamaServant resolve(Inventory playerInventory, int entityId) {
        Entity entity = playerInventory.player.level().getEntity(entityId);
        return entity instanceof DarkLlamaServant llama ? llama : null;
    }

    @Override
    public boolean stillValid(Player player) {
        if (this.servant == null || !this.servant.isAlive()
                || this.servant.distanceTo(player) >= 8.0F) {
            return false;
        }
        return player.level().isClientSide || !this.servant.hasInventoryChanged(this.container);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();
            int containerSize = this.container.getContainerSize();
            if (index < containerSize) {
                if (!this.moveItemStackTo(stack, containerSize, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (this.getSlot(1).mayPlace(stack) && !this.getSlot(1).hasItem()) {
                if (!this.moveItemStackTo(stack, 1, 2, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (this.getSlot(0).mayPlace(stack)) {
                if (!this.moveItemStackTo(stack, 0, 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (this.hasChest && containerSize > 2
                    && this.moveItemStackTo(stack, 2, containerSize, false)) {
            } else {
                int playerStart = containerSize;
                int playerEnd = playerStart + 27;
                int hotbarEnd = playerEnd + 9;
                boolean moved;
                if (index >= playerStart && index < playerEnd) {
                    moved = this.moveItemStackTo(stack, playerEnd, hotbarEnd, false);
                } else if (index >= playerEnd && index < hotbarEnd) {
                    moved = this.moveItemStackTo(stack, playerStart, playerEnd, false);
                } else {
                    moved = this.moveItemStackTo(stack, playerStart, playerEnd, false);
                }
                if (!moved) {
                    return ItemStack.EMPTY;
                }
            }
            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return result;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }
}

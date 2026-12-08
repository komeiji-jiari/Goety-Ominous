package com.qiuyue.goetyominous.client.gui.screen.inventory;

import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import com.qiuyue.goetyominous.common.inventory.container.DarkLlamaMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class DarkLlamaScreen extends AbstractContainerScreen<DarkLlamaMenu> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/horse.png");
    private float xMouse;
    private float yMouse;

    public DarkLlamaScreen(DarkLlamaMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        graphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);
        if (this.menu.hasChest()) {
            graphics.blit(TEXTURE, x + 79, y + 17, 0, this.imageHeight,
                    this.menu.getColumns() * 18, 54);
        }
        graphics.blit(TEXTURE, x + 7, y + 35, 36, this.imageHeight + 54, 18, 18);
        DarkLlamaServant llama = this.menu.getServant();
        if (llama != null) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, x + 51, y + 60, 17,
                    (float) (x + 51) - this.xMouse, (float) (y + 75 - 50) - this.yMouse, llama);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        this.xMouse = mouseX;
        this.yMouse = mouseY;
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}

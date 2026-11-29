package com.qiuyue.goetyominous.client.gui.screen.inventory;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public final class VanillaContainerPanel {
    private static final ResourceLocation INVENTORY =
            new ResourceLocation("textures/gui/container/inventory.png");
    private static final ResourceLocation SLOT =
            new ResourceLocation("textures/gui/container/generic_54.png");

    private VanillaContainerPanel() {
    }

    public static void render(GuiGraphics graphics, int x, int y, int slotX, int slotY) {
        graphics.blit(INVENTORY, x, y, 0, 0, 176, 3);
        graphics.fill(x, y + 3, x + 176, y + 83, 0xFFC6C6C6);
        graphics.fill(x, y + 3, x + 1, y + 83, 0xFF000000);
        graphics.fill(x + 1, y + 3, x + 3, y + 83, 0xFFFFFFFF);
        graphics.fill(x + 173, y + 3, x + 175, y + 83, 0xFF555555);
        graphics.fill(x + 175, y + 3, x + 176, y + 83, 0xFF000000);
        graphics.blit(INVENTORY, x, y + 83, 0, 83, 176, 83);
        graphics.blit(SLOT, x + slotX - 1, y + slotY - 1, 7, 17, 18, 18);
    }
}

package com.qiuyue.goetyominous.client.gui.screen.inventory;

import com.mojang.blaze3d.systems.RenderSystem;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.inventory.container.FungusPackContainer;
import com.qiuyue.goetyominous.config.ClientConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class FungusPackScreen extends AbstractContainerScreen<FungusPackContainer> {
    private static final ResourceLocation GUI_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/gui/fungus_pack.png");

    public FungusPackScreen(FungusPackContainer container, Inventory inventory, Component title) {
        super(container, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        if (ClientConfig.SpecialUiTextures.get()) {
            graphics.blit(GUI_TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);
        } else {
            VanillaContainerPanel.render(graphics, x, y, 80, 35);
        }
    }
}

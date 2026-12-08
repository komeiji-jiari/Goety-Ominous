package com.qiuyue.goetyominous.client.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.client.render.ModModelLayers;
import com.qiuyue.goetyominous.client.render.model.DarkLlamaServantModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;

public class DarkLlamaServantDecorLayer
        extends RenderLayer<DarkLlamaServant, DarkLlamaServantModel<DarkLlamaServant>> {
    private static final ResourceLocation[] TEXTURE_LOCATION = new ResourceLocation[]{
            new ResourceLocation("textures/entity/llama/decor/white.png"),
            new ResourceLocation("textures/entity/llama/decor/orange.png"),
            new ResourceLocation("textures/entity/llama/decor/magenta.png"),
            new ResourceLocation("textures/entity/llama/decor/light_blue.png"),
            new ResourceLocation("textures/entity/llama/decor/yellow.png"),
            new ResourceLocation("textures/entity/llama/decor/lime.png"),
            new ResourceLocation("textures/entity/llama/decor/pink.png"),
            new ResourceLocation("textures/entity/llama/decor/gray.png"),
            new ResourceLocation("textures/entity/llama/decor/light_gray.png"),
            new ResourceLocation("textures/entity/llama/decor/cyan.png"),
            new ResourceLocation("textures/entity/llama/decor/purple.png"),
            new ResourceLocation("textures/entity/llama/decor/blue.png"),
            new ResourceLocation("textures/entity/llama/decor/brown.png"),
            new ResourceLocation("textures/entity/llama/decor/green.png"),
            new ResourceLocation("textures/entity/llama/decor/red.png"),
            new ResourceLocation("textures/entity/llama/decor/black.png")
    };
    private final DarkLlamaServantModel<DarkLlamaServant> model;

    public DarkLlamaServantDecorLayer(
            RenderLayerParent<DarkLlamaServant, DarkLlamaServantModel<DarkLlamaServant>> parent,
            EntityModelSet modelSet) {
        super(parent);
        this.model = new DarkLlamaServantModel<>(modelSet.bakeLayer(ModModelLayers.DARK_LLAMA_DECOR));
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, DarkLlamaServant entity,
            float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw,
            float headPitch) {
        DyeColor color = entity.getSwag();
        if (color == null) {
            return;
        }
        this.getParentModel().copyPropertiesTo(this.model);
        this.model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE_LOCATION[color.getId()]));
        this.model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 1.0F);
    }
}

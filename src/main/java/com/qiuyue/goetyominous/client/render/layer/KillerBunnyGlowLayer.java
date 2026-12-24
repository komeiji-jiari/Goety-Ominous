package com.qiuyue.goetyominous.client.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.KillerBunnyModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.KillerBunnyServant;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class KillerBunnyGlowLayer extends RenderLayer<KillerBunnyServant, KillerBunnyModel> {
    private static final RenderType GLOW = RenderType.entityTranslucentEmissive(new ResourceLocation(
            GoetyOminous.MOD_ID, "textures/entity/killer_bunny_glow.png"));
    private static final RenderType BABY_GLOW = RenderType.entityTranslucentEmissive(new ResourceLocation(
            GoetyOminous.MOD_ID, "textures/entity/killer_bunny_baby_glow.png"));

    public KillerBunnyGlowLayer(RenderLayerParent<KillerBunnyServant, KillerBunnyModel> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       KillerBunnyServant entity, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isUpgraded()) {
            return;
        }
        VertexConsumer consumer = buffer.getBuffer(entity.isBaby() ? BABY_GLOW : GLOW);
        this.getParentModel().renderToBuffer(poseStack, consumer, 0xF000F0, OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 1.0F);
    }
}

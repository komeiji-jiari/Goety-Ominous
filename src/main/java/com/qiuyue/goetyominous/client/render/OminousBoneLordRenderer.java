package com.qiuyue.goetyominous.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBoneLord;
import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class OminousBoneLordRenderer extends HumanoidMobRenderer<OminousBoneLord, SkeletonModel<OminousBoneLord>> {

    private static final ResourceLocation SKELETON_LOCATION = new ResourceLocation("textures/entity/skeleton/skeleton.png");

    public OminousBoneLordRenderer(EntityRendererProvider.Context context) {
        super(context, new SkeletonModel<>(context.bakeLayer(ModelLayers.SKELETON)), 0.5F);
        this.addLayer(new HumanoidArmorLayer<OminousBoneLord, SkeletonModel<OminousBoneLord>, SkeletonModel<OminousBoneLord>>(this,
                new SkeletonModel<>(context.bakeLayer(ModelLayers.SKELETON_INNER_ARMOR)),
                new SkeletonModel<>(context.bakeLayer(ModelLayers.SKELETON_OUTER_ARMOR)),
                context.getModelManager()) {

            @Override
            protected void setPartVisibility(SkeletonModel<OminousBoneLord> model, EquipmentSlot slot) {
                model.setAllVisible(false);
                switch (slot) {
                    case HEAD:
                        model.head.visible = false;
                        model.hat.visible = false;
                        break;
                    case CHEST:
                        model.body.visible = true;
                        model.rightArm.visible = true;
                        model.leftArm.visible = true;
                        break;
                    case LEGS:
                        model.body.visible = true;
                        model.rightLeg.visible = true;
                        model.leftLeg.visible = true;
                        break;
                    case FEET:
                        model.rightLeg.visible = true;
                        model.leftLeg.visible = true;
                        break;
                }
            }
        });
    }

    @Override
    public void render(OminousBoneLord entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        this.getModel().head.visible = false;
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(OminousBoneLord entity) {
        return SKELETON_LOCATION;
    }
}

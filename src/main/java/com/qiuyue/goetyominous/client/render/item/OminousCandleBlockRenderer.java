package com.qiuyue.goetyominous.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransform;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;

public class OminousCandleBlockRenderer {

    public static void renderBlockingWithSword(ItemInHandRenderer itemInHandRenderer, ArmedModel model,
                                               LivingEntity entity, ItemStack stack, ItemDisplayContext transform,
                                               HumanoidArm arm, PoseStack poseStack,
                                               MultiBufferSource multiBufferSource, int combinedLight) {
        poseStack.pushPose();
        model.translateToHand(arm, poseStack);
        boolean leftHand = arm == HumanoidArm.LEFT;
        applyItemBlockingTransform(poseStack, leftHand);
        applyItemTransformInverse(entity, stack, transform, poseStack, leftHand);
        itemInHandRenderer.renderItem(entity, stack, transform, leftHand, poseStack, multiBufferSource, combinedLight);
        poseStack.popPose();
    }

    private static void applyItemBlockingTransform(PoseStack poseStack, boolean leftHand) {
        float dir = leftHand ? -1.0F : 1.0F;
        poseStack.mulPose(Axis.XP.rotationDegrees(-70.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(dir * -30.0F));
        poseStack.translate(0.0F, 0.25F, 0.03125F);
        poseStack.mulPose(Axis.YP.rotationDegrees(dir * -90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(dir * 55.0F));
        poseStack.scale(0.85F, 0.85F, 0.85F);
    }

    private static void applyItemTransformInverse(LivingEntity entity, ItemStack stack,
                                                  ItemDisplayContext transform, PoseStack poseStack,
                                                  boolean leftHand) {
        Minecraft minecraft = Minecraft.getInstance();
        BakedModel model = minecraft.getItemRenderer().getModel(stack, entity.level(), entity, 0);
        applyTransformInverse(model.getTransforms().getTransform(transform), leftHand, poseStack);
    }

    private static void applyTransformInverse(ItemTransform transform, boolean leftHand, PoseStack poseStack) {
        if (transform != ItemTransform.NO_TRANSFORM) {
            float angleX = transform.rotation.x();
            float angleY = leftHand ? -transform.rotation.y() : transform.rotation.y();
            float angleZ = leftHand ? -transform.rotation.z() : transform.rotation.z();
            Quaternionf quaternion = new Quaternionf().rotationXYZ(
                    angleX * ((float) Math.PI / 180.0F),
                    angleY * ((float) Math.PI / 180.0F),
                    angleZ * ((float) Math.PI / 180.0F));
            quaternion.conjugate();
            float scaleX = transform.scale.x() == 0 ? 1.0F : transform.scale.x();
            float scaleY = transform.scale.y() == 0 ? 1.0F : transform.scale.y();
            float scaleZ = transform.scale.z() == 0 ? 1.0F : transform.scale.z();
            poseStack.scale(1.0F / scaleX, 1.0F / scaleY, 1.0F / scaleZ);

            poseStack.mulPose(quaternion);
            poseStack.translate((leftHand ? -1.0F : 1.0F) * -transform.translation.x(),
                    -transform.translation.y(), -transform.translation.z());
        }
    }
}
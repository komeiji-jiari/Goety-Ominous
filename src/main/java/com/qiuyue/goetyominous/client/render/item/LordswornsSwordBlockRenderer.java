package com.qiuyue.goetyominous.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class LordswornsSwordBlockRenderer {
    public static void renderBlockingWithSword(ItemInHandRenderer itemInHandRenderer, ArmedModel model, LivingEntity entity, ItemStack stack, ItemDisplayContext transform, HumanoidArm arm, PoseStack poseStack, MultiBufferSource multiBufferSource, int combinedLight) {
        poseStack.pushPose();
        model.translateToHand(arm, poseStack);
        boolean leftHand = arm == HumanoidArm.LEFT;
        applyItemBlockingTransform(poseStack, leftHand);
        itemInHandRenderer.renderItem(entity, stack, transform, leftHand, poseStack, multiBufferSource, combinedLight);
        poseStack.popPose();
    }

    private static void applyItemBlockingTransform(PoseStack poseStack, boolean leftHand) {
        float dir = leftHand ? -1.0F : 1.0F;
        poseStack.translate(dir * -0.1F, 0.25F, -0.55F);
        poseStack.mulPose(Axis.ZP.rotationDegrees(dir * 45.0F));
        poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(dir * 90.0F));
    }
}
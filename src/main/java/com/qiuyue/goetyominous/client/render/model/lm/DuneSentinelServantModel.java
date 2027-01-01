package com.qiuyue.goetyominous.client.render.model.lm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.ally.lm.DuneSentinelServant;
import net.miauczel.legendary_monsters.entity.animations.BigCannonAnimations;
import net.miauczel.legendary_monsters.entity.animations.FatalMortarAnimations;
import net.miauczel.legendary_monsters.entity.client.Model.DuneSentinelModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix3f;
import org.joml.Quaternionf;

@OnlyIn(Dist.CLIENT)
public class DuneSentinelServantModel<T extends DuneSentinelServant> extends HierarchicalModel<T> {

    private final ModelPart root;
    private final ModelPart legs;
    private final ModelPart main;
    private final ModelPart head;
    private static final float ATTACK_ANIM_SPEED = 1.3F;
    public Matrix3f headCorrection;

    public DuneSentinelServantModel(ModelPart root) {
        this.root = root.getChild("root");
        this.legs = this.root.getChild("legs");
        this.main = this.legs.getChild("main");
        this.head = this.main.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        return DuneSentinelModel.createBodyLayer();
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch);
        this.animateWalk(BigCannonAnimations.WALK, limbSwing, limbSwingAmount, 1.0F, 2.5F);
        this.animate(entity.idleAnimationState, BigCannonAnimations.IDLE, ageInTicks, 1.0F);
        this.animate(entity.DeathAnimationState, FatalMortarAnimations.DEATH, ageInTicks, 1.0F);
        this.animate(entity.attackAnimationState, FatalMortarAnimations.ATTACK4, ageInTicks, ATTACK_ANIM_SPEED);
        this.animate(entity.shootAnimationState, FatalMortarAnimations.ATTACK1, ageInTicks, 1.0F);
        this.root.xScale = 1.25F;
        this.root.yScale = 1.25F;
        this.root.zScale = 1.25F;
        this.applyHeadCorrection();
    }

    private void applyHeadCorrection() {
        if (this.headCorrection == null) {
            return;
        }
        PoseStack poseStack = new PoseStack();
        this.root.translateAndRotate(poseStack);
        this.legs.translateAndRotate(poseStack);
        this.main.translateAndRotate(poseStack);
        Matrix3f pre = new Matrix3f(poseStack.last().pose());
        float scale = (float) Math.sqrt(pre.m00 * pre.m00 + pre.m01 * pre.m01 + pre.m02 * pre.m02);
        if (scale <= 1.0E-4F) {
            return;
        }
        pre.scale(1.0F / scale);
        Quaternionf headRot = new Quaternionf().rotationZYX(this.head.zRot, this.head.yRot, this.head.xRot);
        Matrix3f mixed = new Matrix3f(pre).transpose().mul(this.headCorrection).mul(pre).rotate(headRot);
        float cy2 = mixed.m12 * mixed.m12 + mixed.m22 * mixed.m22;
        float ex;
        float ey;
        float ez;
        if (cy2 < 1.0E-12F) {
            ex = (float) Math.atan2(mixed.m02 < 0.0F ? mixed.m10 : -mixed.m10, mixed.m11);
            ey = mixed.m02 < 0.0F ? (float) (Math.PI / 2.0) : (float) (-Math.PI / 2.0);
            ez = 0.0F;
        } else {
            ex = (float) Math.atan2(mixed.m12, mixed.m22);
            ey = (float) Math.atan2(-mixed.m02, (float) Math.sqrt(cy2));
            ez = (float) Math.atan2(mixed.m01, mixed.m00);
        }
        this.head.xRot = ex;
        this.head.yRot = ey;
        this.head.zRot = ez;
    }

    private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch) {
        float yawLimit = this.headCorrection != null ? 85.0F : 30.0F;
        pNetHeadYaw = Mth.clamp(pNetHeadYaw, -yawLimit, yawLimit);
        pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 25.0F);
        this.head.yRot = pNetHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = pHeadPitch * ((float) Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }
}

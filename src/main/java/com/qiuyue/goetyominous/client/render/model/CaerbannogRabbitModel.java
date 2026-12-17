package com.qiuyue.goetyominous.client.render.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CaerbannogRabbitServant;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class CaerbannogRabbitModel extends EntityModel<CaerbannogRabbitServant> {

    private static final float REAR_JUMP_ANGLE = 50.0F;
    private static final float FRONT_JUMP_ANGLE = -40.0F;
    private static final String LEFT_HAUNCH = "left_haunch";
    private static final String RIGHT_HAUNCH = "right_haunch";
    private final ModelPart leftRearFoot;
    private final ModelPart rightRearFoot;
    private final ModelPart leftHaunch;
    private final ModelPart rightHaunch;
    private final ModelPart body;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart head;
    private final ModelPart rightEar;
    private final ModelPart leftEar;
    private final ModelPart tail;
    private final ModelPart nose;
    private float jumpRotation;
    private static final float NEW_SCALE = 0.6F;

    public CaerbannogRabbitModel(ModelPart root) {
        this.leftRearFoot = root.getChild("left_hind_foot");
        this.rightRearFoot = root.getChild("right_hind_foot");
        this.leftHaunch = root.getChild(LEFT_HAUNCH);
        this.rightHaunch = root.getChild(RIGHT_HAUNCH);
        this.body = root.getChild("body");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.head = root.getChild("head");
        this.rightEar = root.getChild("right_ear");
        this.leftEar = root.getChild("left_ear");
        this.tail = root.getChild("tail");
        this.nose = root.getChild("nose");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("left_hind_foot", CubeListBuilder.create().texOffs(26, 24).addBox(-1.0F, 5.5F, -3.7F, 2.0F, 1.0F, 7.0F), PartPose.offset(3.0F, 17.5F, 3.7F));
        root.addOrReplaceChild("right_hind_foot", CubeListBuilder.create().texOffs(8, 24).addBox(-1.0F, 5.5F, -3.7F, 2.0F, 1.0F, 7.0F), PartPose.offset(-3.0F, 17.5F, 3.7F));
        root.addOrReplaceChild(LEFT_HAUNCH, CubeListBuilder.create().texOffs(30, 15).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 4.0F, 5.0F), PartPose.offsetAndRotation(3.0F, 17.5F, 3.7F, -0.34906584F, 0.0F, 0.0F));
        root.addOrReplaceChild(RIGHT_HAUNCH, CubeListBuilder.create().texOffs(16, 15).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 4.0F, 5.0F), PartPose.offsetAndRotation(-3.0F, 17.5F, 3.7F, -0.34906584F, 0.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, -10.0F, 6.0F, 5.0F, 10.0F), PartPose.offsetAndRotation(0.0F, 19.0F, 8.0F, -0.34906584F, 0.0F, 0.0F));
        root.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(8, 15).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F), PartPose.offsetAndRotation(3.0F, 17.0F, -1.0F, -0.17453292F, 0.0F, 0.0F));
        root.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(0, 15).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F), PartPose.offsetAndRotation(-3.0F, 17.0F, -1.0F, -0.17453292F, 0.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(32, 0).addBox(-2.5F, -4.0F, -5.0F, 5.0F, 4.0F, 5.0F), PartPose.offset(0.0F, 16.0F, -1.0F));
        root.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(52, 0).addBox(-2.5F, -9.0F, -1.0F, 2.0F, 5.0F, 1.0F), PartPose.offsetAndRotation(0.0F, 16.0F, -1.0F, 0.0F, -0.2617994F, 0.0F));
        root.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(58, 0).addBox(0.5F, -9.0F, -1.0F, 2.0F, 5.0F, 1.0F), PartPose.offsetAndRotation(0.0F, 16.0F, -1.0F, 0.0F, 0.2617994F, 0.0F));
        root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(52, 6).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 2.0F), PartPose.offsetAndRotation(0.0F, 20.0F, 7.0F, -0.3490659F, 0.0F, 0.0F));
        root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(32, 9).addBox(-0.5F, -2.5F, -5.5F, 1.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 16.0F, -1.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        if (this.young) {
            poseStack.pushPose();
            poseStack.scale(0.56666666F, 0.56666666F, 0.56666666F);
            poseStack.translate(0.0F, 1.375F, 0.125F);
            this.head.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.leftEar.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightEar.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.nose.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            poseStack.popPose();
            poseStack.pushPose();
            poseStack.scale(0.4F, 0.4F, 0.4F);
            poseStack.translate(0.0F, 2.25F, 0.0F);
            this.leftRearFoot.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightRearFoot.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.leftHaunch.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightHaunch.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.body.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.leftFrontLeg.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightFrontLeg.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.tail.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            poseStack.popPose();
        } else {
            poseStack.pushPose();
            poseStack.scale(NEW_SCALE, NEW_SCALE, NEW_SCALE);
            poseStack.translate(0.0F, 1.0F, 0.0F);
            this.leftRearFoot.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightRearFoot.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.leftHaunch.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightHaunch.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.body.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.leftFrontLeg.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightFrontLeg.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.head.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.rightEar.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.leftEar.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.tail.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            this.nose.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            poseStack.popPose();
        }
    }

    @Override
    public void setupAnim(CaerbannogRabbitServant entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float f = ageInTicks - (float) entity.tickCount;
        this.nose.xRot = headPitch * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);
        this.rightEar.xRot = headPitch * ((float) Math.PI / 180F);
        this.leftEar.xRot = headPitch * ((float) Math.PI / 180F);
        this.nose.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.rightEar.yRot = this.nose.yRot - 0.2617994F;
        this.leftEar.yRot = this.nose.yRot + 0.2617994F;
        this.jumpRotation = Mth.sin(entity.getJumpCompletion(f) * (float) Math.PI);
        this.leftHaunch.xRot = (this.jumpRotation * REAR_JUMP_ANGLE - 21.0F) * ((float) Math.PI / 180F);
        this.rightHaunch.xRot = (this.jumpRotation * REAR_JUMP_ANGLE - 21.0F) * ((float) Math.PI / 180F);
        this.leftRearFoot.xRot = this.jumpRotation * REAR_JUMP_ANGLE * ((float) Math.PI / 180F);
        this.rightRearFoot.xRot = this.jumpRotation * REAR_JUMP_ANGLE * ((float) Math.PI / 180F);
        this.leftFrontLeg.xRot = (this.jumpRotation * FRONT_JUMP_ANGLE - 11.0F) * ((float) Math.PI / 180F);
        this.rightFrontLeg.xRot = (this.jumpRotation * FRONT_JUMP_ANGLE - 11.0F) * ((float) Math.PI / 180F);
    }

    @Override
    public void prepareMobModel(CaerbannogRabbitServant entity, float limbSwing, float limbSwingAmount, float partialTick) {
        super.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
        this.jumpRotation = Mth.sin(entity.getJumpCompletion(partialTick) * (float) Math.PI);
    }
}

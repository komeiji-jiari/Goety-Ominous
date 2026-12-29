package com.qiuyue.goetyominous.client.render.model.lm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.ally.lm.AmbusherServant;
import net.miauczel.legendary_monsters.entity.animations.AmbusherAnimations;
import net.miauczel.legendary_monsters.entity.client.Model.AmbusherModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class AmbusherServantModel extends HierarchicalModel<AmbusherServant> {

    private final ModelPart root;
    private final ModelPart head;

    public AmbusherServantModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("body").getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        return AmbusherModel.createBodyLayer();
    }

    @Override
    public void setupAnim(AmbusherServant entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.head.yRot = Mth.clamp(netHeadYaw, -30.0F, 30.0F) * ((float) Math.PI / 180F);
        this.head.xRot = Mth.clamp(headPitch, -25.0F, 25.0F) * ((float) Math.PI / 180F);
        this.animate(entity.getAnimationState("idle"), AmbusherAnimations.IDLE, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("toungue"), AmbusherAnimations.ATTACK, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("death"), AmbusherAnimations.DEATH, ageInTicks, 1.0F);
        this.animateWalk(AmbusherAnimations.WALK2, limbSwing, limbSwingAmount, 1.5F, 2.5F);
        this.root.xScale = 1.25F;
        this.root.yScale = 1.25F;
        this.root.zScale = 1.25F;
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

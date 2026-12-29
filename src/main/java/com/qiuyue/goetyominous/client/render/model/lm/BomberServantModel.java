package com.qiuyue.goetyominous.client.render.model.lm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.ally.lm.BomberServant;
import net.miauczel.legendary_monsters.entity.animations.BomberAnimations;
import net.miauczel.legendary_monsters.entity.client.Model.BomberModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class BomberServantModel extends HierarchicalModel<BomberServant> {

    private final ModelPart root;
    private final ModelPart head;

    public BomberServantModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        return BomberModel.createBodyLayer();
    }

    @Override
    public void setupAnim(BomberServant entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.head.yRot = Mth.clamp(netHeadYaw, -30.0F, 30.0F) * ((float) Math.PI / 180F);
        this.head.zRot = -Mth.clamp(headPitch, -25.0F, 25.0F) * ((float) Math.PI / 180F);
        this.animateWalk(BomberAnimations.WALK2, limbSwing, limbSwingAmount, 1.65F, 2.5F);
        this.animate(entity.idleAnimationState, BomberAnimations.IDLE, ageInTicks, 1.0F);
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

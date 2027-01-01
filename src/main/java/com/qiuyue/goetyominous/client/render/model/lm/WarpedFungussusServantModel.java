package com.qiuyue.goetyominous.client.render.model.lm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.ally.lm.WarpedFungussusServant;
import net.miauczel.legendary_monsters.entity.animations.Warped_FungussusAnimations;
import net.miauczel.legendary_monsters.entity.client.Model.Warped_FungussusModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class WarpedFungussusServantModel extends HierarchicalModel<WarpedFungussusServant> {

    private final ModelPart root;

    public WarpedFungussusServantModel(ModelPart root) {
        this.root = root.getChild("root");
    }

    public static LayerDefinition createBodyLayer() {
        return Warped_FungussusModel.createBodyLayer();
    }

    @Override
    public void setupAnim(WarpedFungussusServant entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.animateWalk(Warped_FungussusAnimations.walk4, limbSwing, limbSwingAmount, 1.5F, 2.5F);
        this.animate(entity.idleAnimationState, Warped_FungussusAnimations.IDLE, ageInTicks, 1.0F);
        this.animate(entity.attackAnimationState, Warped_FungussusAnimations.ATTACK, ageInTicks, 1.0F);
        this.animate(entity.deathAnimationState, Warped_FungussusAnimations.DEATH, ageInTicks, 1.0F);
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

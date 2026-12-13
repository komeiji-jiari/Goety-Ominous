package com.qiuyue.goetyominous.client.render.model;

import com.Polarice3.Goety.client.render.model.BroodMotherModel;
import com.qiuyue.goetyominous.client.render.model.animation.WebBroodMotherAnimations;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractBoneBroodMother;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

public class BoneBroodMotherModel<T extends Entity> extends BroodMotherModel<T> {

    public BoneBroodMotherModel(ModelPart root) {
        super(root);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (entity instanceof AbstractBoneBroodMother bone && bone.isAlive()) {
            this.animate(bone.boneSpitAnimationState, WebBroodMotherAnimations.SPIT, ageInTicks);
        }
    }
}

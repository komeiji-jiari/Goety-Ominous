package com.qiuyue.goetyominous.client.render.model;

import com.Polarice3.Goety.client.render.model.BroodMotherModel;
import com.qiuyue.goetyominous.client.render.model.animation.IcyBroodMotherAnimations;
import com.qiuyue.goetyominous.client.render.model.animation.WebBroodMotherAnimations;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractBroodMotherFire;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

public class BroodMotherFireModel<T extends Entity> extends BroodMotherModel<T> {

    public BroodMotherFireModel(ModelPart root) {
        super(root);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (entity instanceof AbstractBroodMotherFire fire && fire.isAlive()) {
            this.animate(fire.breathStartAnimationState, IcyBroodMotherAnimations.BREATH_START, ageInTicks);
            this.animate(fire.breathLoopAnimationState, IcyBroodMotherAnimations.BREATH_LOOP, ageInTicks);
            this.animate(fire.breathEndAnimationState, IcyBroodMotherAnimations.BREATH_END, ageInTicks);
            this.animate(fire.lavaballAnimationState, WebBroodMotherAnimations.SPIT, ageInTicks);
        }
    }
}

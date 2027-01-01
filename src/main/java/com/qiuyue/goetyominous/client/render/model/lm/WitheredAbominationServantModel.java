package com.qiuyue.goetyominous.client.render.model.lm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.ally.lm.WitheredAbominationServant;
import net.miauczel.legendary_monsters.entity.animations.WitheredAbominationAnimationsNew;
import net.miauczel.legendary_monsters.entity.client.Model.Withered_AbominationModel;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Vector3f;

import java.util.List;

@OnlyIn(Dist.CLIENT)
public class WitheredAbominationServantModel<T extends WitheredAbominationServant> extends HierarchicalModel<T> {

    private static final AnimationDefinition SLEEP_IN = reverse(WitheredAbominationAnimationsNew.awake);
    private static final long SLEEP_IN_MILLIS = (long) (lastTimestamp(SLEEP_IN) * 1000.0F);
    private static final Vector3f ANIMATION_VECTOR_CACHE = new Vector3f();

    private static float lastTimestamp(AnimationDefinition definition) {
        float last = 0.0F;
        for (List<AnimationChannel> channels : definition.boneAnimations().values()) {
            for (AnimationChannel channel : channels) {
                Keyframe[] frames = channel.keyframes();
                if (frames.length > 0) {
                    last = Math.max(last, frames[frames.length - 1].timestamp());
                }
            }
        }
        return last;
    }

    private static AnimationDefinition reverse(AnimationDefinition definition) {
        float end = lastTimestamp(definition);
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(definition.lengthInSeconds());
        definition.boneAnimations().forEach((bone, channels) -> {
            for (AnimationChannel channel : channels) {
                Keyframe[] frames = channel.keyframes();
                Keyframe[] flipped = new Keyframe[frames.length];
                for (int i = 0; i < frames.length; ++i) {
                    Keyframe frame = frames[frames.length - 1 - i];
                    flipped[i] = new Keyframe(end - frame.timestamp(), frame.target(), frame.interpolation());
                }
                builder.addAnimation(bone, new AnimationChannel(channel.target(), flipped));
            }
        });
        return builder.build();
    }

    private void animateSleep(T entity, float ageInTicks) {
        AnimationState sleep = entity.getAnimationState("sleep");
        sleep.updateTime(ageInTicks, 1.0F);
        sleep.ifStarted(state -> {
            long elapsed = state.getAccumulatedTime();
            if (elapsed < SLEEP_IN_MILLIS) {
                KeyframeAnimations.animate(this, SLEEP_IN, elapsed, 1.0F, ANIMATION_VECTOR_CACHE);
            } else {
                KeyframeAnimations.animate(this, WitheredAbominationAnimationsNew.sleep,
                        elapsed - SLEEP_IN_MILLIS, 1.0F, ANIMATION_VECTOR_CACHE);
            }
        });
    }

    private void animateAwake(T entity, float ageInTicks) {
        AnimationState awake = entity.getAnimationState("awake");
        AnimationState sleep = entity.getAnimationState("sleep");
        awake.updateTime(ageInTicks, 1.0F);
        long sleptMillis = sleep.isStarted() ? 0L : sleep.getAccumulatedTime();
        long skippedMillis = sleptMillis > 0L ? Math.max(0L, SLEEP_IN_MILLIS - sleptMillis) : 0L;
        awake.ifStarted(state -> KeyframeAnimations.animate(this, WitheredAbominationAnimationsNew.awake,
                state.getAccumulatedTime() + skippedMillis, 1.0F, ANIMATION_VECTOR_CACHE));
    }

    private final ModelPart root;
    private final ModelPart head;

    public WitheredAbominationServantModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = root.getChild("root").getChild("bone").getChild("body").getChild("neck").getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        return Withered_AbominationModel.createBodyLayer();
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch);
        if (entity.getAttackState() != 6 && !entity.isSleep()) {
            this.animateWalk(WitheredAbominationAnimationsNew.walk, limbSwing, limbSwingAmount, 1.0F, 4.0F);
        }
        this.animate(entity.getAnimationState("death"), WitheredAbominationAnimationsNew.death, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("idle"), WitheredAbominationAnimationsNew.idle, ageInTicks, 1.0F);
        this.animateSleep(entity, ageInTicks);
        this.animateAwake(entity, ageInTicks);
        this.animate(entity.getAnimationState("attackarm1"), WitheredAbominationAnimationsNew.leftArmSweep, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attackarm2"), WitheredAbominationAnimationsNew.rightArmSweep, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attackarms"), WitheredAbominationAnimationsNew.slamattack, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attackstun"), WitheredAbominationAnimationsNew.hornAttack, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("attackcombo"), WitheredAbominationAnimationsNew.attackcombo, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("runpre"), WitheredAbominationAnimationsNew.runPre, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("run"), WitheredAbominationAnimationsNew.run, ageInTicks, 2.0F);
        this.animate(entity.getAnimationState("postrun"), WitheredAbominationAnimationsNew.runAttack, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("sweepcomboleft"), WitheredAbominationAnimationsNew.sweepCombo, ageInTicks, 1.0F);
        this.animate(entity.getAnimationState("sweepcomboright"), WitheredAbominationAnimationsNew.sweepComboRight, ageInTicks, 1.0F);
        this.root.xScale = 1.5F;
        this.root.yScale = 1.5F;
        this.root.zScale = 1.5F;
    }

    private void applyHeadRotation(float netHeadYaw, float headPitch) {
        netHeadYaw = Mth.clamp(netHeadYaw, -30.0F, 30.0F);
        headPitch = Mth.clamp(headPitch, -25.0F, 25.0F);
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = -headPitch * ((float) Math.PI / 180F);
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

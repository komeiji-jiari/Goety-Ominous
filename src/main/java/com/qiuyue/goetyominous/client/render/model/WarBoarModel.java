package com.qiuyue.goetyominous.client.render.model;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.animation.WarBoarAnimations;
import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import com.qiuyue.goetyominous.common.entities.hostile.ZWarBoar;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Vector3f;

import java.util.List;

@OnlyIn(Dist.CLIENT)
public class WarBoarModel<T extends Entity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(GoetyOminous.MOD_ID, "warboar"), "main");
    private static final Vector3f ANIMATION_VECTOR = new Vector3f();
    private static final float WALK_WEIGHT_GAIN = 4.0F;
    private static final float WALK_TIME_SCALE = 2.0F;
    private static final float STATE_BLEND_TICKS = 4.0F;
    private static final float STUN_HEAD_PITCH = 0.55F;
    private static final float STUN_BODY_PITCH = 0.15F;
    private static final float STUN_HEAD_SWAY = 0.3491F;
    private static final float STUN_SWAY_SPEED = 0.35F;
    private static final float STUN_HEAD_TILT = 0.05F;

    private final ModelPart root;
    private final ModelPart hoglin;
    private final ModelPart allbody;
    private final ModelPart bodyHeda;
    private final ModelPart head;
    private final ModelPart rightear;
    private final ModelPart leftear;
    private final ModelPart tail;
    private final ModelPart right_leg;
    private final ModelPart left_leg;
    private final ModelPart rightleg;
    private final ModelPart leftleg;
    private final List<ModelPart> blendParts;

    public WarBoarModel(ModelPart root) {
        this.root = root;
        this.hoglin = root.getChild("hoglin");
        this.allbody = this.hoglin.getChild("allbody");
        this.bodyHeda = this.allbody.getChild("body+heda");
        this.head = this.bodyHeda.getChild("head");
        this.rightear = this.head.getChild("rightear");
        this.leftear = this.head.getChild("leftear");
        this.tail = this.bodyHeda.getChild("tail");
        this.right_leg = this.allbody.getChild("right_leg");
        this.left_leg = this.allbody.getChild("left_leg");
        this.rightleg = this.hoglin.getChild("rightleg");
        this.leftleg = this.hoglin.getChild("leftleg");
        this.blendParts = root.getAllParts().toList();
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition hoglin = partdefinition.addOrReplaceChild("hoglin", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 12.0F));

        PartDefinition allbody = hoglin.addOrReplaceChild("allbody", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -12.0F, 2.0F, -0.1745F, 0.0F, 0.0F));

        PartDefinition bodyHeda = allbody.addOrReplaceChild("body+heda", CubeListBuilder.create().texOffs(76, 0).addBox(-10.0F, -22.0F, -31.0F, 20.0F, 22.0F, 20.0F, new CubeDeformation(0.02F))
                .texOffs(156, 0).addBox(-9.0F, -18.0F, -11.0F, 18.0F, 18.0F, 14.0F, new CubeDeformation(0.02F))
                .texOffs(46, 63).addBox(0.0F, -36.0F, -30.0F, 0.0F, 18.0F, 27.0F, new CubeDeformation(0.0F))
                .texOffs(176, 214).addBox(-10.0F, -22.0F, -31.0F, 20.0F, 22.0F, 20.0F, new CubeDeformation(0.5F))
                .texOffs(96, 214).addBox(-10.0F, -22.0F, -31.0F, 20.0F, 22.0F, 20.0F, new CubeDeformation(0.25F))
                .texOffs(32, 224).addBox(-9.0F, -18.0F, -11.0F, 18.0F, 18.0F, 14.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition head = bodyHeda.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -6.0F, -21.0F, 16.0F, 8.0F, 22.0F, new CubeDeformation(0.0F))
                .texOffs(28, 90).addBox(9.0F, -13.0F, -13.0F, 2.0F, 12.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(38, 90).addBox(8.0F, -4.0F, -13.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(38, 90).mirror().addBox(-9.0F, -4.0F, -13.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(28, 90).mirror().addBox(-11.0F, -13.0F, -13.0F, 2.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(18, 90).mirror().addBox(-10.0F, -9.0F, -20.0F, 2.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(18, 90).addBox(8.0F, -9.0F, -20.0F, 2.0F, 9.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 90).addBox(5.0F, -11.0F, -20.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 90).mirror().addBox(-10.0F, -11.0F, -20.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 95).addBox(5.0F, -15.0F, -13.0F, 6.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 95).mirror().addBox(-11.0F, -15.0F, -13.0F, 6.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 194).addBox(-8.0F, -6.0F, -21.0F, 16.0F, 8.0F, 22.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, -17.0F, -29.0F, 1.1345F, 0.0F, 0.0F));

        PartDefinition rightear = head.addOrReplaceChild("rightear", CubeListBuilder.create().texOffs(157, 32).addBox(-7.0F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, -6.0F, -3.5F, 0.0F, 0.0F, -0.8727F));

        PartDefinition leftear = head.addOrReplaceChild("leftear", CubeListBuilder.create().texOffs(181, 32).mirror().addBox(0.0F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(8.0F, -6.0F, -3.5F, 0.0F, 0.0F, 0.9599F));

        PartDefinition tail = bodyHeda.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(220, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 15.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(228, 6).addBox(-1.5F, 14.0F, -0.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 3.0F, 0.1745F, 0.0F, 0.0F));

        PartDefinition arrow = bodyHeda.addOrReplaceChild("arrow", CubeListBuilder.create().texOffs(-2, 2).addBox(-5.0F, -1.5F, 0.0F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -17.5F, -18.0F, 0.3054F, 0.1309F, 0.1745F));

        PartDefinition cube_r1 = arrow.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(-2, 2).addBox(-3.0F, -1.5F, 0.0F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition arrow2 = bodyHeda.addOrReplaceChild("arrow2", CubeListBuilder.create().texOffs(-2, 2).mirror().addBox(0.0F, -1.5F, 0.0F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -17.5F, -7.0F, 0.48F, -0.3054F, -1.4399F));

        PartDefinition cube_r2 = arrow2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(-2, 2).mirror().addBox(-3.0F, -1.5F, 0.0F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition right_leg = allbody.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(1, 74).addBox(-4.0F, -2.5F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 53).addBox(-4.5F, 5.5F, -4.5F, 9.0F, 12.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 173).mirror().addBox(-4.5F, 5.5F, -4.5F, 9.0F, 12.0F, 9.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offsetAndRotation(-7.0F, -0.5F, -25.0F, 0.1745F, 0.0F, 0.0F));

        PartDefinition left_leg = allbody.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(37, 74).mirror().addBox(-4.0F, -2.5F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(36, 53).mirror().addBox(-4.5F, 5.5F, -4.5F, 9.0F, 12.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 173).addBox(-4.5F, 5.5F, -4.5F, 9.0F, 12.0F, 9.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(7.0F, -0.5F, -25.0F, 0.1745F, 0.0F, 0.0F));

        PartDefinition rightleg = hoglin.addOrReplaceChild("rightleg", CubeListBuilder.create().texOffs(0, 30).addBox(-3.5F, -3.0F, -4.0F, 7.0F, 15.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 171).addBox(-3.5F, -3.0F, -4.0F, 7.0F, 15.0F, 8.0F, new CubeDeformation(0.25F)), PartPose.offset(5.5F, -12.0F, 0.0F));

        PartDefinition leftleg = hoglin.addOrReplaceChild("leftleg", CubeListBuilder.create().texOffs(30, 30).mirror().addBox(-3.5F, -3.0F, -4.0F, 7.0F, 15.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(36, 171).mirror().addBox(-3.5F, -3.0F, -4.0F, 7.0F, 15.0F, 8.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(-5.5F, -12.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity instanceof WarBoar boar) {
            int state = boar.getAnimState();
            if (state != boar.renderPreviousAnimState) {
                float[] prev = boar.renderPoseSnapshot;
                if (prev != null) {
                    if (boar.renderBlendFrom == null || boar.renderBlendFrom.length != prev.length) {
                        boar.renderBlendFrom = new float[prev.length];
                    }
                    System.arraycopy(prev, 0, boar.renderBlendFrom, 0, prev.length);
                    boar.renderBlendFromValid = true;
                    boar.renderStateChangeAge = ageInTicks;
                } else {
                    boar.renderBlendFromValid = false;
                    boar.renderStateChangeAge = ageInTicks - STATE_BLEND_TICKS;
                }
                boar.renderPreviousAnimState = state;
            }
            this.applyAnim(state, boar.idleAnimationState, boar.attackAnimationState, boar.attackRiddenAnimationState,
                    boar.stompAnimationState, boar.stompRiddenAnimationState, boar.stompRiddenRightAnimationState,
                    boar.chargePrepareAnimationState, boar.chargeRunAnimationState,
                    boar.chargeEndHitAnimationState, boar.chargeEndMissAnimationState,
                    limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            float[] snapshot = boar.renderPoseSnapshot;
            if (snapshot == null) {
                snapshot = new float[this.blendParts.size() * 6];
                boar.renderPoseSnapshot = snapshot;
            }
            this.applyStateBlend(boar.renderBlendFromValid, boar.renderBlendFrom, boar.renderStateChangeAge, ageInTicks);
            this.storePose(snapshot);
        } else if (entity instanceof ZWarBoar boar) {
            int state = boar.getAnimState();
            if (state != boar.renderPreviousAnimState) {
                float[] prev = boar.renderPoseSnapshot;
                if (prev != null) {
                    if (boar.renderBlendFrom == null || boar.renderBlendFrom.length != prev.length) {
                        boar.renderBlendFrom = new float[prev.length];
                    }
                    System.arraycopy(prev, 0, boar.renderBlendFrom, 0, prev.length);
                    boar.renderBlendFromValid = true;
                    boar.renderStateChangeAge = ageInTicks;
                } else {
                    boar.renderBlendFromValid = false;
                    boar.renderStateChangeAge = ageInTicks - STATE_BLEND_TICKS;
                }
                boar.renderPreviousAnimState = state;
            }
            this.applyAnim(state, boar.idleAnimationState, boar.attackAnimationState, boar.attackRiddenAnimationState,
                    boar.stompAnimationState, boar.stompRiddenAnimationState, boar.stompRiddenRightAnimationState,
                    boar.chargePrepareAnimationState, boar.chargeRunAnimationState,
                    boar.chargeEndHitAnimationState, boar.chargeEndMissAnimationState,
                    limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            float[] snapshot = boar.renderPoseSnapshot;
            if (snapshot == null) {
                snapshot = new float[this.blendParts.size() * 6];
                boar.renderPoseSnapshot = snapshot;
            }
            this.applyStateBlend(boar.renderBlendFromValid, boar.renderBlendFrom, boar.renderStateChangeAge, ageInTicks);
            this.storePose(snapshot);
        }
    }

    private void applyAnim(int state, AnimationState idle, AnimationState attack, AnimationState attackRidden,
                           AnimationState stomp, AnimationState stompRidden, AnimationState stompRiddenRight,
                           AnimationState chargePrepare, AnimationState chargeRun,
                           AnimationState chargeEndHit, AnimationState chargeEndMiss,
                           float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        switch (state) {
            case WarBoar.ANIM_ATTACK -> {
                this.animate(attack, WarBoarAnimations.ATTACK, ageInTicks);
                return;
            }
            case WarBoar.ANIM_STOMP -> {
                this.animate(stomp, WarBoarAnimations.STOMP, ageInTicks);
                return;
            }
            case WarBoar.ANIM_STOMP_RIDDEN -> {
                this.animate(stompRidden, WarBoarAnimations.STOMP_RIDDEN, ageInTicks);
                return;
            }
            case WarBoar.ANIM_STOMP_RIDDEN_RIGHT -> {
                this.animate(stompRiddenRight, WarBoarAnimations.STOMP_RIDDEN_RIGHT, ageInTicks);
                return;
            }
            case WarBoar.ANIM_CHARGE_PREPARE -> {
                this.animate(chargePrepare, WarBoarAnimations.CHARGE_PREPARE, ageInTicks);
                return;
            }
            case WarBoar.ANIM_CHARGE_RUN -> {
                this.animate(chargeRun, WarBoarAnimations.CHARGE_RUN, ageInTicks);
                return;
            }
            case WarBoar.ANIM_CHARGE_END_HIT -> {
                this.animate(chargeEndHit, WarBoarAnimations.CHARGE_END_HIT, ageInTicks);
                return;
            }
            case WarBoar.ANIM_CHARGE_END_MISS -> {
                this.animate(chargeEndMiss, WarBoarAnimations.CHARGE_END_MISS, ageInTicks);
                return;
            }
            default -> {
            }
        }
        this.applyLocomotion(state, idle, limbSwing, limbSwingAmount, ageInTicks);
        if (state == WarBoar.ANIM_ATTACK_RIDDEN) {
            this.animate(attackRidden, WarBoarAnimations.ATTACK_RIDDEN, ageInTicks);
            return;
        }
        this.head.yRot += netHeadYaw * ((float) Math.PI / 180F);
        if (state == WarBoar.ANIM_STUN) {
            this.head.xRot += STUN_HEAD_PITCH;
            this.bodyHeda.xRot += STUN_BODY_PITCH;
            this.head.yRot += Mth.sin(ageInTicks * STUN_SWAY_SPEED) * STUN_HEAD_SWAY;
            this.head.zRot += Mth.sin(ageInTicks * STUN_SWAY_SPEED * 0.7F) * STUN_HEAD_TILT;
        } else if (state == WarBoar.ANIM_IDLE) {
            this.head.xRot += headPitch * ((float) Math.PI / 180F);
        }
    }

    private void applyLocomotion(int state, AnimationState idle, float limbSwing, float limbSwingAmount, float ageInTicks) {
        float walkWeight = state == WarBoar.ANIM_STUN ? 0.0F
                : Mth.clamp(limbSwingAmount * WALK_WEIGHT_GAIN, 0.0F, 1.0F);
        if (walkWeight > 0.0F) {
            KeyframeAnimations.animate(this, WarBoarAnimations.WALK, (long) (limbSwing * 50.0F * WALK_TIME_SCALE), walkWeight, ANIMATION_VECTOR);
        }
        float idleWeight = 1.0F - walkWeight;
        idle.updateTime(ageInTicks, 1.0F);
        if (idleWeight > 0.0F) {
            idle.ifStarted(s -> KeyframeAnimations.animate(this, WarBoarAnimations.IDLE, s.getAccumulatedTime(), idleWeight, ANIMATION_VECTOR));
        }
    }

    private void applyStateBlend(boolean blendFromValid, float[] blendFrom, float stateChangeAge, float ageInTicks) {
        if (!blendFromValid || blendFrom == null) {
            return;
        }
        float t = Mth.clamp((ageInTicks - stateChangeAge) / STATE_BLEND_TICKS, 0.0F, 1.0F);
        if (t >= 1.0F) {
            return;
        }
        t = t * t * (3.0F - 2.0F * t);
        for (int i = 0; i < this.blendParts.size(); i++) {
            ModelPart part = this.blendParts.get(i);
            int base = i * 6;
            part.x = Mth.lerp(t, blendFrom[base], part.x);
            part.y = Mth.lerp(t, blendFrom[base + 1], part.y);
            part.z = Mth.lerp(t, blendFrom[base + 2], part.z);
            part.xRot = Mth.lerp(t, blendFrom[base + 3], part.xRot);
            part.yRot = Mth.lerp(t, blendFrom[base + 4], part.yRot);
            part.zRot = Mth.lerp(t, blendFrom[base + 5], part.zRot);
        }
    }

    private void storePose(float[] snapshot) {
        for (int i = 0; i < this.blendParts.size(); i++) {
            ModelPart part = this.blendParts.get(i);
            int base = i * 6;
            snapshot[base] = part.x;
            snapshot[base + 1] = part.y;
            snapshot[base + 2] = part.z;
            snapshot[base + 3] = part.xRot;
            snapshot[base + 4] = part.yRot;
            snapshot[base + 5] = part.zRot;
        }
    }
}

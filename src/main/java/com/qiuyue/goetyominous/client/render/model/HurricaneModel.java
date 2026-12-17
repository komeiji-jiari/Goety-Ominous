package com.qiuyue.goetyominous.client.render.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.client.render.model.animation.HurricaneAnimations;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractHurricane;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;

public class HurricaneModel<T extends AbstractHurricane> extends HierarchicalModel<T> {
    private static final float FLOAT_AMPLITUDE = 1.0F;
    private static final float FLOAT_SPEED = 0.1F;
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart heavyCore;
    private final ModelPart bodyTop;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightForearm;
    private final ModelPart leftForearm;
    private final ModelPart head;
    private final ModelPart group2;
    private final ModelPart rods;
    private final ModelPart[] allParts;
    private final ModelPart[] blendParts;
    private final float[] scratch = new float[42];
    private float alpha = 1.0F;

    public HurricaneModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        this.root = root;
        this.body = root.getChild("body");
        this.heavyCore = this.body.getChild("heavy_core");
        this.bodyTop = this.body.getChild("body_top");
        this.rightArm = this.bodyTop.getChild("right_arm");
        this.leftArm = this.bodyTop.getChild("left_arm");
        this.rightForearm = this.rightArm.getChild("bone2");
        this.leftForearm = this.leftArm.getChild("bone3");
        this.head = this.bodyTop.getChild("head");
        this.group2 = this.body.getChild("group2");
        this.rods = this.group2.getChild("rods");
        this.allParts = this.root.getAllParts().toArray(ModelPart[]::new);
        this.blendParts = new ModelPart[]{this.body, this.bodyTop, this.rightArm, this.leftArm, this.rightForearm, this.leftForearm, this.head};
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

        body.addOrReplaceChild("heavy_core", CubeListBuilder.create().texOffs(0, 78).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-1.0F)), PartPose.offset(0.0F, -24.0F, 1.0F));

        PartDefinition body_top = body.addOrReplaceChild("body_top", CubeListBuilder.create().texOffs(64, 41).addBox(-7.0F, -2.0F, -6.0F, 14.0F, 10.0F, 14.0F, new CubeDeformation(0.5F))
                .texOffs(40, 0).addBox(-7.0F, -2.0F, -6.0F, 14.0F, 10.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -33.0F, 0.0F));

        PartDefinition right_arm = body_top.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 62).addBox(-4.0F, -3.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(38, 26).addBox(-5.0F, -6.0F, -5.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(-14.0F, -2.0F, 1.0F));

        right_arm.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(32, 59).addBox(-5.0F, -5.0F, -8.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 32).addBox(-5.5F, -5.5F, -11.0F, 11.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition left_arm = body_top.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(38, 26).mirror().addBox(-5.0F, -6.0F, -5.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 62).mirror().addBox(-4.0F, -3.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(14.0F, -2.0F, 1.0F));

        left_arm.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(32, 59).mirror().addBox(-5.0F, -5.0F, -8.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 32).mirror().addBox(-5.5F, -5.5F, -11.0F, 11.0F, 11.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition head = body_top.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -8.0F, -4.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.0F));

        head.addOrReplaceChild("right_eyebrow", CubeListBuilder.create().texOffs(16, 24).addBox(-2.5F, -2.0F, -2.0F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.25F, -4.0F, -2.75F));

        head.addOrReplaceChild("left_eyebrow", CubeListBuilder.create().texOffs(16, 24).mirror().addBox(-2.5F, -2.0F, -2.0F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(3.25F, -4.0F, -2.75F));

        PartDefinition group2 = body.addOrReplaceChild("group2", CubeListBuilder.create().texOffs(72, 65).addBox(-5.0F, -6.0F, -4.0F, 10.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(78, 24).addBox(-5.0F, -6.0F, -4.0F, 10.0F, 7.0F, 10.0F, new CubeDeformation(0.5F)), PartPose.offset(0.0F, -16.0F, 0.0F));

        PartDefinition rods = group2.addOrReplaceChild("rods", CubeListBuilder.create(), PartPose.offset(0.75F, 10.75F, 1.5F));

        rods.addOrReplaceChild("rod_1", CubeListBuilder.create().texOffs(0, 20).addBox(-2.0F, -8.0F, -2.0F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6645F, -0.22F, -6.2138F, 0.3491F, 0.0F, 0.0F));

        PartDefinition rotation_2 = rods.addOrReplaceChild("rotation_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.3613F, -0.0742F, 1.7635F, -3.1416F, 1.0472F, -3.1416F));

        rotation_2.addOrReplaceChild("rod_2", CubeListBuilder.create().texOffs(0, 20).addBox(-4.3032F, -8.1974F, -3.6343F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.3491F, 0.0F, 0.0F));

        PartDefinition rotation_3 = rods.addOrReplaceChild("rotation_3", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0258F, 0.2942F, 4.4503F, -3.1416F, -1.0472F, 3.1416F));

        rotation_3.addOrReplaceChild("rod_3", CubeListBuilder.create().texOffs(0, 20).addBox(-1.6903F, -8.5657F, -1.3212F, 4.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3491F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        boolean hadPose = entity.animPoseReady;
        int mask = this.activeMask(entity);
        if (hadPose && mask != entity.animMask) {
            System.arraycopy(entity.animPose, 0, entity.animBlendFrom, 0, entity.animPose.length);
            entity.animBlendStart = ageInTicks;
            if ((mask & 16) != 0) {
                entity.animBlendTicks = 10.0F;
            } else if ((entity.animMask & (2 | 4 | 8 | 32)) != 0) {
                entity.animBlendTicks = 6.0F;
            } else {
                entity.animBlendTicks = 3.0F;
            }
        }
        entity.animMask = mask;
        for (ModelPart part : this.allParts) {
            part.resetPose();
        }
        this.alpha = entity.getDeathFade(ageInTicks - Mth.floor(ageInTicks));
        float phase = ageInTicks * FLOAT_SPEED;
        this.body.y += Mth.sin(phase) * FLOAT_AMPLITUDE;
        this.head.y += Mth.sin(phase - 0.6F) * 0.35F;
        if (!entity.isDeadOrDying()) {
            this.head.yRot = Mth.clamp(netHeadYaw, -60.0F, 60.0F) * ((float) Math.PI / 180F);
            this.head.xRot = headPitch * ((float) Math.PI / 180F);
        }
        this.rods.yRot = ageInTicks * (float) Math.PI * 0.1F;
        this.animate(entity.idleAnimationState, HurricaneAnimations.IDLE, ageInTicks);
        this.animate(entity.punchAnimationState, HurricaneAnimations.PUNCH, ageInTicks);
        this.animate(entity.cycloneAnimationState, HurricaneAnimations.CREATING_CYCLONE, ageInTicks);
        this.animate(entity.stompAnimationState, HurricaneAnimations.STOMPING_TORNADO, ageInTicks);
        this.animate(entity.deathAnimationState, HurricaneAnimations.DEATH, ageInTicks);
        this.animate(entity.windupAnimationState, HurricaneAnimations.JUMP_WINDUP, ageInTicks);
        this.animate(entity.recoverAnimationState, HurricaneAnimations.LAND_RECOVER, ageInTicks);
        this.wobble(entity, limbSwing, limbSwingAmount, ageInTicks);
        if (entity.punchAnimationState.isStarted()) {
            float partial = ageInTicks - Mth.floor(ageInTicks);
            float bodyRot = Mth.rotLerp(partial, entity.yBodyRotO, entity.yBodyRot);
            float yaw = Mth.wrapDegrees(entity.getPunchAimYaw(partial) - bodyRot) * ((float) Math.PI / 180F);
            this.bodyTop.yRot = yaw - this.body.yRot;
            this.bodyTop.xRot += entity.getPunchAimPitch(partial) * ((float) Math.PI / 180F);
            long time = entity.punchAnimationState.getAccumulatedTime();
            float hold = 0.0F;
            if (time >= 600L && time < 650L) {
                hold = (time - 600L) / 50.0F;
            } else if (time >= 650L && time <= 1040L) {
                hold = 1.0F;
            } else if (time > 1040L && time < 1083L) {
                hold = 1.0F - (time - 1040L) / 43.0F;
            }
            if (hold > 0.0F) {
                this.bodyTop.zRot *= 1.0F - hold;
                this.rightArm.xRot = Mth.lerp(hold, this.rightArm.xRot, -1.5707964F);
                this.rightArm.yRot = Mth.lerp(hold, this.rightArm.yRot, 0.0F);
                this.rightArm.zRot = Mth.lerp(hold, this.rightArm.zRot, 0.0F);
                this.rightForearm.xRot = Mth.lerp(hold, this.rightForearm.xRot, 1.5708F);
                this.rightForearm.yRot = Mth.lerp(hold, this.rightForearm.yRot, 0.0F);
                this.rightForearm.zRot = Mth.lerp(hold, this.rightForearm.zRot, 0.0F);
            }
        }
        if (entity.isJumpActive() && !entity.onGround()) {
            double dx = entity.getX() - entity.xo;
            double dy = entity.getY() - entity.yo;
            double dz = entity.getZ() - entity.zo;
            float h = (float) Math.sqrt(dx * dx + dz * dz);
            this.bodyTop.xRot += Mth.clamp((float) (-Math.atan2(dy, Math.max(h, 0.001D))) * 0.8F, -0.35F, 0.45F);
        }
        if (entity.landSquashTicks > 0) {
            float squash = entity.landSquashTicks / 4.0F;
            this.body.y += 1.2F * squash;
            this.bodyTop.xRot += 0.06F * squash;
        }
        this.capturePose();
        float f = hadPose ? Mth.clamp((ageInTicks - entity.animBlendStart) / entity.animBlendTicks, 0.0F, 1.0F) : 1.0F;
        this.applyPose(entity, f);
        entity.animPoseReady = true;
    }

    private int activeMask(T entity) {
        int mask = 0;
        if (entity.idleAnimationState.isStarted()) {
            mask |= 1;
        }
        if (entity.punchAnimationState.isStarted()) {
            mask |= 2;
        }
        if (entity.cycloneAnimationState.isStarted()) {
            mask |= 4;
        }
        if (entity.stompAnimationState.isStarted()) {
            mask |= 8;
        }
        if (entity.deathAnimationState.isStarted()) {
            mask |= 16;
        }
        if (entity.windupAnimationState.isStarted()) {
            mask |= 32;
        }
        if (entity.recoverAnimationState.isStarted()) {
            mask |= 64;
        }
        return mask;
    }

    private void capturePose() {
        for (int i = 0; i < this.blendParts.length; i++) {
            ModelPart part = this.blendParts[i];
            int o = i * 6;
            this.scratch[o] = part.xRot;
            this.scratch[o + 1] = part.yRot;
            this.scratch[o + 2] = part.zRot;
            this.scratch[o + 3] = part.x;
            this.scratch[o + 4] = part.y;
            this.scratch[o + 5] = part.z;
        }
    }

    private void applyPose(T entity, float f) {
        for (int i = 0; i < this.blendParts.length; i++) {
            ModelPart part = this.blendParts[i];
            int o = i * 6;
            float v0 = this.scratch[o];
            float v1 = this.scratch[o + 1];
            float v2 = this.scratch[o + 2];
            float v3 = this.scratch[o + 3];
            float v4 = this.scratch[o + 4];
            float v5 = this.scratch[o + 5];
            if (f < 1.0F) {
                v0 = this.lerpAngle(f, entity.animBlendFrom[o], v0);
                v1 = this.lerpAngle(f, entity.animBlendFrom[o + 1], v1);
                v2 = this.lerpAngle(f, entity.animBlendFrom[o + 2], v2);
                v3 = Mth.lerp(f, entity.animBlendFrom[o + 3], v3);
                v4 = Mth.lerp(f, entity.animBlendFrom[o + 4], v4);
                v5 = Mth.lerp(f, entity.animBlendFrom[o + 5], v5);
            }
            part.xRot = v0;
            part.yRot = v1;
            part.zRot = v2;
            part.x = v3;
            part.y = v4;
            part.z = v5;
            entity.animPose[o] = v0;
            entity.animPose[o + 1] = v1;
            entity.animPose[o + 2] = v2;
            entity.animPose[o + 3] = v3;
            entity.animPose[o + 4] = v4;
            entity.animPose[o + 5] = v5;
        }
    }

    private float lerpAngle(float f, float from, float to) {
        float delta = Mth.wrapDegrees((to - from) * (180.0F / (float) Math.PI)) * ((float) Math.PI / 180.0F);
        return from + delta * f;
    }

    private void wobble(T entity, float limbSwing, float limbSwingAmount, float ageInTicks) {
        float strength = Mth.lerp(ageInTicks - Mth.floor(ageInTicks), entity.wobbleStrengthO, entity.wobbleStrength);
        float armFade = 1.0F;
        if (entity.punchAnimationState.isStarted()) {
            float punchTime = entity.punchAnimationState.getAccumulatedTime() / 1000.0F;
            if (punchTime > 0.15F && punchTime < 0.35F) {
                armFade = 1.0F - (punchTime - 0.15F) / 0.20F;
            } else if (punchTime >= 0.35F && punchTime <= 1.10F) {
                armFade = 0.0F;
            } else if (punchTime > 1.10F && punchTime < 1.25F) {
                armFade = (punchTime - 1.10F) / 0.15F;
            }
        }
        float armStrength = strength * armFade;
        float moving = Mth.clamp(limbSwingAmount / 0.5F, 0.0F, 1.0F);
        float idle = 1.0F - 0.3F * moving;
        float t = ageInTicks * 0.09F;
        float swing = Mth.cos(limbSwing * 0.6F) * 0.35F * Mth.clamp(limbSwingAmount, 0.0F, 0.5F);

        this.rightArm.xRot += ((Mth.sin(t) * 0.10F + Mth.sin(t * 1.7F) * 0.04F) * idle - swing) * armStrength;
        this.rightArm.zRot += (0.06F + Mth.cos(t * 0.8F) * 0.07F) * idle * armStrength;
        this.leftArm.xRot += ((Mth.sin(t + 2.1F) * 0.10F + Mth.sin(t * 1.5F + 0.7F) * 0.04F) * idle + swing) * strength;
        this.leftArm.zRot += (-0.06F - Mth.cos(t * 0.8F + 1.3F) * 0.07F) * idle * strength;

        float trail = 0.5F;
        this.rightForearm.xRot += (Mth.sin(t - trail) * 0.08F * idle - swing * 0.5F) * armStrength;
        this.rightForearm.zRot += Mth.cos(t * 0.8F - trail) * 0.05F * idle * armStrength;
        this.leftForearm.xRot += (Mth.sin(t + 2.1F - trail) * 0.08F * idle + swing * 0.5F) * strength;
        this.leftForearm.zRot += -Mth.cos(t * 0.8F + 1.3F - trail) * 0.05F * idle * strength;

        this.head.zRot += Mth.sin(t * 0.9F + 0.4F) * 0.05F * idle * strength;
        this.head.xRot += Mth.sin(t * 1.3F) * 0.03F * idle * strength;
        this.bodyTop.zRot += Mth.sin(t * 0.7F) * 0.02F * idle * strength;
        this.bodyTop.xRot += 0.08F * moving;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        if (this.alpha < 1.0F) {
            alpha *= this.alpha;
        }
        super.renderToBuffer(poseStack, consumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    public void showBody() {
        for (ModelPart part : this.allParts) {
            part.visible = true;
        }
        this.heavyCore.visible = false;
    }

    public void showHeavyCore() {
        for (ModelPart part : this.allParts) {
            part.visible = true;
        }
        this.bodyTop.visible = false;
        this.group2.visible = false;
    }

    public void showWind() {
        for (ModelPart part : this.allParts) {
            part.visible = true;
        }
        this.heavyCore.visible = false;
        this.head.visible = false;
        this.rods.visible = false;
    }
}

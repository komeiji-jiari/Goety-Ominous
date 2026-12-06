package com.qiuyue.goetyominous.client.render.model.block;

import com.Polarice3.Goety.utils.Easing;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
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
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Vector3f;

@OnlyIn(Dist.CLIENT)
public class ApostlePlushieModel extends HierarchicalModel<Entity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(GoetyOminous.MOD_ID, "apostle_plushie"), "main");
    public static final ModelLayerLocation NO_NOSE_LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(GoetyOminous.MOD_ID, "apostle_plushie_no_nose"), "main");
    private static final Vector3f ANIMATION_VECTOR = new Vector3f();
    private final ModelPart root;
    private final ModelPart plushie;

    public ApostlePlushieModel(ModelPart root) {
        this.root = root;
        this.plushie = root.getChild("plushie");
    }

    public static LayerDefinition createBodyLayer() {
        return createBodyLayer(true);
    }

    public static LayerDefinition createNoNoseLayer() {
        return createBodyLayer(false);
    }

    private static LayerDefinition createBodyLayer(boolean withNose) {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition halo = partdefinition.addOrReplaceChild("halo", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -17.0F, 10.0F, 0.4363F, 0.0F, 0.0F));
        halo.addOrReplaceChild("bone", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-8.0F, -8.0F, 0.0F, 16.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition plushie = partdefinition.addOrReplaceChild("plushie", CubeListBuilder.create(),
                PartPose.offset(0.0F, -8.0F, 0.0F));

        PartDefinition head = plushie.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, -9.0F, -3.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        if (withNose) {
            head.addOrReplaceChild("outer", CubeListBuilder.create()
                            .texOffs(24, 0).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                    PartPose.offset(0.0F, 0.0F, 0.0F));
        }

        PartDefinition brim = head.addOrReplaceChild("brim", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, -1.5708F, 0.0F, 0.0F));
        brim.addOrReplaceChild("brim_r1", CubeListBuilder.create()
                        .texOffs(0, 81).addBox(-5.0F, -21.0F, -12.0F, 10.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -7.0F, 10.5F, 1.5708F, 0.0F, 0.0F));
        brim.addOrReplaceChild("brim_r2", CubeListBuilder.create()
                        .texOffs(0, 64).addBox(-8.0F, -18.0F, -15.0F, 16.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -7.0F, 11.5F, 1.5708F, 0.0F, 0.0F));

        PartDefinition body = plushie.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 18).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        body.addOrReplaceChild("outer2", CubeListBuilder.create()
                        .texOffs(16, 18).addBox(-2.5F, -2.0F, -1.0F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.25F)),
                PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition left_arm = plushie.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        left_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                        .texOffs(0, 28).addBox(-1.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(3.0F, 7.0F, 2.0F, -0.7854F, 0.0F, 0.0F));
        PartDefinition outer3 = left_arm.addOrReplaceChild("outer3", CubeListBuilder.create(),
                PartPose.offset(1.0F, 1.0F, 0.5F));
        outer3.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                        .texOffs(12, 28).addBox(-1.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(2.0F, 6.0F, 1.5F, -0.7854F, 0.0F, 0.0F));

        PartDefinition right_arm = plushie.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        right_arm.addOrReplaceChild("cube_r3", CubeListBuilder.create()
                        .texOffs(0, 37).addBox(-2.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-3.0F, 7.0F, 2.0F, -0.7854F, 0.0F, 0.0F));
        PartDefinition outer4 = right_arm.addOrReplaceChild("outer4", CubeListBuilder.create(),
                PartPose.offset(-1.0F, 1.0F, 0.5F));
        outer4.addOrReplaceChild("cube_r4", CubeListBuilder.create()
                        .texOffs(12, 37).addBox(-2.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(-2.0F, 6.0F, 1.5F, -0.7854F, 0.0F, 0.0F));

        PartDefinition left_leg = plushie.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, -1.0F));
        left_leg.addOrReplaceChild("cube_r5", CubeListBuilder.create()
                        .texOffs(0, 46).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.5F, 7.0F, 3.0F, -1.5708F, -0.3927F, 0.0F));
        PartDefinition outer5 = left_leg.addOrReplaceChild("outer5", CubeListBuilder.create(),
                PartPose.offset(2.0F, 7.0F, 3.0F));
        outer5.addOrReplaceChild("cube_r6", CubeListBuilder.create()
                        .texOffs(12, 46).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, -1.5708F, -0.3927F, 0.0F));

        PartDefinition right_leg = plushie.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, -1.0F));
        right_leg.addOrReplaceChild("cube_r7", CubeListBuilder.create()
                        .texOffs(0, 55).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.5F, 7.0F, 3.0F, -1.5708F, 0.3927F, 0.0F));
        PartDefinition outer6 = right_leg.addOrReplaceChild("outer6", CubeListBuilder.create(),
                PartPose.offset(-2.0F, 7.0F, 3.0F));
        outer6.addOrReplaceChild("cube_r8", CubeListBuilder.create()
                        .texOffs(12, 55).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -1.5708F, 0.3927F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 128);
    }

    public void setupAnim(float animationTick, float yRot, float xRot, float ageSeconds) {
        this.root.yRot = yRot * ((float) Math.PI / 180.0F);
        this.root.xRot = xRot * ((float) Math.PI / 180.0F);
        if (animationTick > 0.0F) {
            float downTicks = 4.0F;
            if (animationTick < downTicks) {
                this.plushie.y = Easing.OUT_BACK.interpolate(animationTick / downTicks, -8.0F, -6.0F);
                this.plushie.yScale = Easing.OUT_BACK.interpolate(animationTick / downTicks, 1.0F, 0.75F);
            } else {
                float bounceFactor = Easing.IN_QUART.calculate((animationTick / downTicks - 1.0F) * 0.5F);
                this.plushie.y = Easing.OUT_ELASTIC.interpolate(bounceFactor, -6.0F, -8.0F);
                this.plushie.yScale = Easing.OUT_ELASTIC.interpolate(bounceFactor, 0.75F, 1.0F);
            }
            this.plushie.xScale = this.plushie.zScale = Mth.sqrt(1.0F / this.plushie.yScale);
        } else {
            this.plushie.y = -8.0F;
            this.plushie.xScale = this.plushie.yScale = this.plushie.zScale = 1.0F;
        }
        KeyframeAnimations.animate(this, ApostlePlushieAnimation.idle,
                (long) (ageSeconds * 1000.0F), 1.0F, ANIMATION_VECTOR);
    }

    @Override
    public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                          float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight,
                               int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }
}

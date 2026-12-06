package com.qiuyue.goetyominous.client.render.model.block;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class OldAZhaiPlushieModel extends ModeledPlushieModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(GoetyOminous.MOD_ID, "oldazhai_plushie"), "main");

    public OldAZhaiPlushieModel(ModelPart root) {
        super(root, -8.0F);
    }

    public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition plushie = partdefinition.addOrReplaceChild("plushie", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition head = plushie.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -3.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(32, 0).addBox(-4.0F, -7.0F, -3.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.3F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(-4.0F, -7.0F, 1.0F));

		PartDefinition cube_r9 = hat.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(12, 37).addBox(-3.0F, -4.0F, -1.5F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.5F, -0.4F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r10 = hat.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(24, 32).addBox(-2.0F, -3.0F, -1.5F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(24, 26).addBox(-2.0F, -3.0F, -1.5F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(0.5F, 0.5F, 0.0F, 0.0F, 0.0F, -0.6981F));

		PartDefinition cube_r11 = hat.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(38, 25).addBox(-2.0F, -7.0F, -0.9F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.5F, 3.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition cube_r12 = hat.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(38, 26).addBox(-2.0F, -6.0F, -1.0F, 2.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.5F, 3.0F, 0.0F, 0.0F, -0.9599F));

		PartDefinition cube_r13 = hat.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(27, 39).addBox(-3.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.2F))
		.texOffs(27, 42).addBox(-3.0F, -0.5F, -5.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.5F, 0.5F, 2.0F, 0.0F, 0.0F, -1.0908F));

		PartDefinition cube_r14 = hat.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(27, 42).mirror().addBox(1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)).mirror(false)
		.texOffs(27, 39).mirror().addBox(1.0F, -0.5F, 3.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offsetAndRotation(0.5F, -0.5F, -2.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r15 = hat.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(27, 45).addBox(-2.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-1.5F, 1.5F, 0.0F, 0.0F, 0.0F, -1.309F));

		PartDefinition cube_r16 = hat.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(27, 45).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offsetAndRotation(3.5F, -3.5F, 0.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition l_hair = head.addOrReplaceChild("l_hair", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 1.0F, 4.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r17 = l_hair.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(42, 17).addBox(-1.0F, -1.0F, -1.0F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition r_hair = head.addOrReplaceChild("r_hair", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, 1.0F, 4.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r18 = r_hair.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(42, 17).mirror().addBox(-2.0F, -1.0F, -1.0F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.3F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition body = plushie.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(35, 20).addBox(-1.5F, 5.0F, 3.1F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(2, 6).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, -0.1F, 0.0F, 0.0F, 0.7854F));

		PartDefinition outer2 = body.addOrReplaceChild("outer2", CubeListBuilder.create().texOffs(16, 16).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 2.0F, 0.0F));

		PartDefinition cube_r20 = outer2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.7854F));

		PartDefinition l_dress = body.addOrReplaceChild("l_dress", CubeListBuilder.create().texOffs(24, 48).addBox(0.0F, -1.0F, -3.0F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.21F)), PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r21 = l_dress.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(28, 56).addBox(-1.0F, -2.0F, -3.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.5F, -0.4F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r22 = l_dress.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(28, 54).addBox(-1.0F, -2.0F, -3.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.0F, -0.3F, 0.0F, 0.0F, -0.1745F));

		PartDefinition r_dress = body.addOrReplaceChild("r_dress", CubeListBuilder.create().texOffs(24, 48).mirror().addBox(-5.0F, -1.0F, -3.0F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition cube_r23 = r_dress.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(28, 56).mirror().addBox(-4.0F, -2.0F, -3.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 0.5F, -0.4F, 0.0F, 0.0F, 0.2618F));

		PartDefinition cube_r24 = r_dress.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(28, 54).mirror().addBox(-4.0F, -2.0F, -3.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 1.0F, -0.3F, 0.0F, 0.0F, 0.1745F));

		PartDefinition r_ten1_1 = body.addOrReplaceChild("r_ten1_1", CubeListBuilder.create().texOffs(48, 44).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 5.0F, 3.0F, 0.3927F, 0.2618F, 0.0F));

		PartDefinition r_ten1_2 = r_ten1_1.addOrReplaceChild("r_ten1_2", CubeListBuilder.create().texOffs(51, 36).addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(41, 42).addBox(0.5F, -3.0F, 2.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 4.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition l_ten1_1 = body.addOrReplaceChild("l_ten1_1", CubeListBuilder.create().texOffs(48, 44).mirror().addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 5.0F, 3.0F, 0.3927F, -0.2618F, 0.0F));

		PartDefinition l_ten1_2 = l_ten1_1.addOrReplaceChild("l_ten1_2", CubeListBuilder.create().texOffs(51, 36).mirror().addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(41, 42).mirror().addBox(-0.5F, -3.0F, 2.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.0F, 4.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition r_ten1_3 = body.addOrReplaceChild("r_ten1_3", CubeListBuilder.create().texOffs(41, 35).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 5.0F, 3.0F, 0.3054F, 1.5272F, 0.0F));

		PartDefinition r_ten1_4 = r_ten1_3.addOrReplaceChild("r_ten1_4", CubeListBuilder.create().texOffs(51, 36).addBox(0.0F, -1.0F, -1.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(41, 42).addBox(0.5F, -3.0F, 1.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition r_ten1_5 = body.addOrReplaceChild("r_ten1_5", CubeListBuilder.create().texOffs(48, 44).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 5.0F, 3.0F, 0.5236F, 0.8727F, 0.0F));

		PartDefinition r_ten1_6 = r_ten1_5.addOrReplaceChild("r_ten1_6", CubeListBuilder.create().texOffs(51, 36).addBox(0.0F, -1.0F, 1.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(41, 42).addBox(0.5F, -3.0F, 3.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 4.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition r_ten1_7 = body.addOrReplaceChild("r_ten1_7", CubeListBuilder.create().texOffs(41, 35).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 5.0F, 3.0F, -0.6109F, 1.3526F, 0.0F));

		PartDefinition r_ten1_8 = r_ten1_7.addOrReplaceChild("r_ten1_8", CubeListBuilder.create().texOffs(51, 36).addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(41, 42).addBox(0.5F, -3.0F, 2.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 3.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition l_ten1_7 = body.addOrReplaceChild("l_ten1_7", CubeListBuilder.create().texOffs(41, 35).mirror().addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 5.0F, 3.0F, -0.6109F, -1.3526F, 0.0F));

		PartDefinition l_ten1_8 = l_ten1_7.addOrReplaceChild("l_ten1_8", CubeListBuilder.create().texOffs(51, 36).mirror().addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(41, 42).mirror().addBox(-0.5F, -3.0F, 2.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.0F, 3.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition l_ten1_3 = body.addOrReplaceChild("l_ten1_3", CubeListBuilder.create().texOffs(41, 35).mirror().addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 5.0F, 3.0F, 0.3054F, -1.5272F, 0.0F));

		PartDefinition l_ten1_4 = l_ten1_3.addOrReplaceChild("l_ten1_4", CubeListBuilder.create().texOffs(51, 36).mirror().addBox(-1.0F, -1.0F, -1.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(41, 42).mirror().addBox(-0.5F, -3.0F, 1.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition l_ten1_5 = body.addOrReplaceChild("l_ten1_5", CubeListBuilder.create().texOffs(48, 44).mirror().addBox(-1.0F, -1.0F, 1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 5.0F, 3.0F, 0.5236F, -0.8727F, 0.0F));

		PartDefinition l_ten1_6 = l_ten1_5.addOrReplaceChild("l_ten1_6", CubeListBuilder.create().texOffs(51, 36).mirror().addBox(-1.0F, -1.0F, 1.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(41, 42).mirror().addBox(-0.5F, -3.0F, 3.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.0F, 4.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition left_arm = plushie.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.0F));

		PartDefinition cube_r25 = left_arm.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(42, 48).addBox(1.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3F, 2.5F, 1.5F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r1 = left_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 26).addBox(-1.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 7.0F, 2.0F, -1.2217F, 0.0F, 0.0F));

		PartDefinition outer3 = left_arm.addOrReplaceChild("outer3", CubeListBuilder.create(), PartPose.offset(1.0F, 1.0F, 0.5F));

		PartDefinition cube_r2 = outer3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(12, 26).addBox(-1.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(2.0F, 6.0F, 1.5F, -1.2217F, 0.0F, 0.0F));

		PartDefinition left_leg = plushie.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -1.0F));

		PartDefinition cube_r5 = left_leg.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 44).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 7.0F, 3.0F, -1.5708F, -0.3927F, 0.0F));

		PartDefinition outer5 = left_leg.addOrReplaceChild("outer5", CubeListBuilder.create(), PartPose.offset(2.0F, 7.0F, 3.0F));

		PartDefinition cube_r6 = outer5.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(12, 44).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, -1.5708F, -0.3927F, 0.0F));

		PartDefinition right_leg = plushie.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -1.0F));

		PartDefinition cube_r7 = right_leg.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 53).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 7.0F, 3.0F, -1.5708F, 0.3927F, 0.0F));

		PartDefinition outer6 = right_leg.addOrReplaceChild("outer6", CubeListBuilder.create(), PartPose.offset(-2.0F, 7.0F, 3.0F));

		PartDefinition cube_r8 = outer6.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(12, 53).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -1.5708F, 0.3927F, 0.0F));

		PartDefinition right_arm = plushie.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.0F));

		PartDefinition cube_r26 = right_arm.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(42, 48).mirror().addBox(-1.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.3F, 2.5F, 1.5F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r3 = right_arm.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 26).mirror().addBox(-2.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.0F, 7.0F, 2.0F, -1.2217F, 0.0F, 0.0F));

		PartDefinition outer4 = right_arm.addOrReplaceChild("outer4", CubeListBuilder.create(), PartPose.offset(-1.0F, 1.0F, 0.5F));

		PartDefinition cube_r4 = outer4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(12, 26).mirror().addBox(-2.0F, -5.0F, -6.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 6.0F, 1.5F, -1.2217F, 0.0F, 0.0F));

		PartDefinition staff = plushie.addOrReplaceChild("staff", CubeListBuilder.create().texOffs(33, 59).addBox(0.0F, -1.2F, -0.5F, 13.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(25, 58).addBox(-4.4F, -1.8F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, 4.0F, -3.5F));

		PartDefinition cube_r27 = staff.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(47, 51).addBox(-4.0F, -5.0F, 0.0F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(58, 2).addBox(0.0F, -4.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(45, 24).addBox(-3.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 23).addBox(-3.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(33, 1).addBox(1.0F, -4.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(54, 17).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r28 = staff.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(24, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		return LayerDefinition.create(meshdefinition, 64, 128);
    }
}

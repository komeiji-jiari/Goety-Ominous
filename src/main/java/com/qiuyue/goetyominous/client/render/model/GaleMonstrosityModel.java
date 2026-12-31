package com.qiuyue.goetyominous.client.render.model;

import com.Polarice3.Goety.client.render.animation.NeoMonstrositySitStandAnimations;
import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.animation.GaleMonstrosityAnimations1;
import com.qiuyue.goetyominous.client.render.model.animation.GaleMonstrosityAnimations2;
import com.qiuyue.goetyominous.client.render.model.animation.GaleMonstrosityAnimations3;
import com.qiuyue.goetyominous.client.render.model.animation.GaleMonstrosityAnimations4;
import com.qiuyue.goetyominous.client.render.model.animation.GaleMonstrosityAnimations5;
import com.qiuyue.goetyominous.client.render.model.animation.GaleMonstrosityAnimations6;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GaleMonstrosity;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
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
import net.minecraft.world.entity.AnimationState;

public class GaleMonstrosityModel<T extends GaleMonstrosity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(GoetyOminous.MOD_ID, "gale_monstrosity"), "main");
    private final ModelPart root;
    private final ModelPart monstrosity;
    private final ModelPart hips;
    private final ModelPart body;
    private final ModelPart spine;
    private final ModelPart shoulders;
    private final ModelPart right_shoulder;
    private final ModelPart left_shoulder_2;
    private final ModelPart right_elbow;
    private final ModelPart right_wrist;
    private final ModelPart right_hand;
    private final ModelPart right_thumb;
    private final ModelPart right_front_finger;
    private final ModelPart right_back_finger;
    private final ModelPart bone11;
    private final ModelPart bone12;
    private final ModelPart bone13;
    private final ModelPart left_shoulder;
    private final ModelPart left_shoulder_5;
    private final ModelPart left_elbow;
    private final ModelPart left_wrist;
    private final ModelPart left_hand;
    private final ModelPart left_thumb;
    private final ModelPart left_front_finger;
    private final ModelPart left_back_finger;
    private final ModelPart bone8;
    private final ModelPart bone9;
    private final ModelPart bone10;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart left_horn;
    private final ModelPart bone2;
    private final ModelPart bone3;
    private final ModelPart right_horn;
    private final ModelPart bone6;
    private final ModelPart bone7;
    private final ModelPart jaw;
    private final ModelPart bone;
    private final ModelPart bone4;
    private final ModelPart bone5;
    private final ModelPart left_eye;
    private final ModelPart center_eye;
    private final ModelPart right_eye;
    private final ModelPart J_NeckSocket;
    private final ModelPart back;
    private final ModelPart J_BackSocket_0;
    private final ModelPart J_BackSocket_1;
    private final ModelPart J_BackSocket_2;
    private final ModelPart right_leg;
    private final ModelPart left_leg;
    public static final AnimationDefinition SCALE = AnimationDefinition.Builder.withLength(0.0F).looping().addAnimation("monstrosity", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.2F, 1.2F, 1.2F), AnimationChannel.Interpolations.LINEAR)})).build();

    public GaleMonstrosityModel(ModelPart root) {
        this.root = root;
        this.monstrosity = root.getChild("monstrosity");
        this.hips = this.monstrosity.getChild("hips");
        this.body = this.hips.getChild("body");
        this.spine = this.body.getChild("spine");
        this.shoulders = this.spine.getChild("shoulders");
        this.right_shoulder = this.shoulders.getChild("right_shoulder");
        this.left_shoulder_2 = this.right_shoulder.getChild("left_shoulder_2");
        this.right_elbow = this.right_shoulder.getChild("right_elbow");
        this.right_wrist = this.right_elbow.getChild("right_wrist");
        this.right_hand = this.right_wrist.getChild("right_hand");
        this.right_thumb = this.right_hand.getChild("right_thumb");
        this.right_front_finger = this.right_hand.getChild("right_front_finger");
        this.right_back_finger = this.right_hand.getChild("right_back_finger");
        this.bone11 = this.right_shoulder.getChild("bone11");
        this.bone12 = this.bone11.getChild("bone12");
        this.bone13 = this.bone12.getChild("bone13");
        this.left_shoulder = this.shoulders.getChild("left_shoulder");
        this.left_shoulder_5 = this.left_shoulder.getChild("left_shoulder_5");
        this.left_elbow = this.left_shoulder.getChild("left_elbow");
        this.left_wrist = this.left_elbow.getChild("left_wrist");
        this.left_hand = this.left_wrist.getChild("left_hand");
        this.left_thumb = this.left_hand.getChild("left_thumb");
        this.left_front_finger = this.left_hand.getChild("left_front_finger");
        this.left_back_finger = this.left_hand.getChild("left_back_finger");
        this.bone8 = this.left_shoulder.getChild("bone8");
        this.bone9 = this.bone8.getChild("bone9");
        this.bone10 = this.bone9.getChild("bone10");
        this.neck = this.shoulders.getChild("neck");
        this.head = this.neck.getChild("head");
        this.left_horn = this.head.getChild("left_horn");
        this.bone2 = this.left_horn.getChild("bone2");
        this.bone3 = this.bone2.getChild("bone3");
        this.right_horn = this.head.getChild("right_horn");
        this.bone6 = this.right_horn.getChild("bone6");
        this.bone7 = this.bone6.getChild("bone7");
        this.jaw = this.neck.getChild("jaw");
        this.bone = this.jaw.getChild("bone");
        this.bone4 = this.bone.getChild("bone4");
        this.bone5 = this.bone4.getChild("bone5");
        this.left_eye = this.neck.getChild("left_eye");
        this.center_eye = this.neck.getChild("center_eye");
        this.right_eye = this.neck.getChild("right_eye");
        this.J_NeckSocket = this.neck.getChild("J_NeckSocket");
        this.back = this.shoulders.getChild("back");
        this.J_BackSocket_0 = this.back.getChild("J_BackSocket_0");
        this.J_BackSocket_1 = this.back.getChild("J_BackSocket_1");
        this.J_BackSocket_2 = this.back.getChild("J_BackSocket_2");
        this.right_leg = this.hips.getChild("right_leg");
        this.left_leg = this.hips.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition v0_monstrosity = partdefinition.addOrReplaceChild("monstrosity", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition v1_hips = v0_monstrosity.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offset(0.0F, -17.0F, 0.0F));
        PartDefinition v2_body = v1_hips.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(325, 116).addBox(-16.0F, -8.0F, -7.0F, 32.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9941F, -0.1087F, 0.109F, 0.0F, 0.0F));
        PartDefinition v3_spine = v2_body.addOrReplaceChild("spine", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));
        PartDefinition v4_shoulders = v3_spine.addOrReplaceChild("shoulders", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-32.0F, 0.0F, -12.0F, 64.0F, 50.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -49.905F, -2.1751F, 0.0871F, 0.0F, 0.0F));
        PartDefinition v5_right_shoulder = v4_shoulders.addOrReplaceChild("right_shoulder", CubeListBuilder.create()
            .texOffs(0, 74).addBox(-16.0F, -2.0F, -12.0F, 32.0F, 21.0F, 24.0F, new CubeDeformation(0.0F))
            .texOffs(151, 225).mirror().addBox(-7.5F, -4.9993F, -3.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(112, 74).addBox(5.0F, -23.0F, -12.0F, 11.0F, 21.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-49.0001F, 10.0566F, 1.3052F, -0.2001F, -0.2327F, 0.1021F));
        PartDefinition v6_left_shoulder_2 = v5_right_shoulder.addOrReplaceChild("left_shoulder_2", CubeListBuilder.create()
            .texOffs(189, 176).addBox(2.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F))
            .texOffs(172, 234).mirror().addBox(-2.0F, -17.0001F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(189, 176).mirror().addBox(-8.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.5F, -2.9993F, 0.0F));
        PartDefinition v6_cube_r1 = v6_left_shoulder_2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(189, 176).addBox(1.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, -1.5708F, 0.0F));
        PartDefinition v6_cube_r2 = v6_left_shoulder_2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(189, 176).mirror().addBox(1.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -9.0F, 0.0F, -1.5708F, 0.0F));
        PartDefinition v6_right_elbow = v5_right_shoulder.addOrReplaceChild("right_elbow", CubeListBuilder.create()
            .texOffs(206, 217).addBox(-9.0F, -5.0F, -7.0F, 18.0F, 25.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.203F, 0.0647F, 0.0245F));
        PartDefinition v7_right_wrist = v6_right_elbow.addOrReplaceChild("right_wrist", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 15.0002F, -0.0001F, -0.2262F, 0.1452F, 0.0332F));
        PartDefinition v8_right_hand = v7_right_wrist.addOrReplaceChild("right_hand", CubeListBuilder.create()
            .texOffs(325, 11).addBox(-16.0F, -12.0F, -16.0F, 32.0F, 24.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition v9_right_thumb = v8_right_hand.addOrReplaceChild("right_thumb", CubeListBuilder.create()
            .texOffs(295, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 11.0F, 0.0F, -0.1617F, 0.0399F, -0.1312F));
        PartDefinition v9_right_front_finger = v8_right_hand.addOrReplaceChild("right_front_finger", CubeListBuilder.create()
            .texOffs(295, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 11.0F, -5.0F, -0.0297F, -0.2826F, 0.2242F));
        PartDefinition v9_right_back_finger = v8_right_hand.addOrReplaceChild("right_back_finger", CubeListBuilder.create()
            .texOffs(295, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 11.0F, 5.0F, -0.1743F, -0.0234F, -0.2639F));
        PartDefinition v6_bone11 = v5_right_shoulder.addOrReplaceChild("bone11", CubeListBuilder.create()
            .texOffs(341, 149).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.9999F, 18.9872F, -0.3053F, 0.0F, 1.5708F, 0.2182F));
        PartDefinition v7_bone12 = v6_bone11.addOrReplaceChild("bone12", CubeListBuilder.create()
            .texOffs(341, 183).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0436F, 0.0F, 0.0F));
        PartDefinition v8_bone13 = v7_bone12.addOrReplaceChild("bone13", CubeListBuilder.create()
            .texOffs(341, 167).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition v5_left_shoulder = v4_shoulders.addOrReplaceChild("left_shoulder", CubeListBuilder.create()
            .texOffs(151, 225).mirror().addBox(1.5F, -5.0001F, -3.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(0, 74).mirror().addBox(-16.0F, -2.0001F, -12.0F, 32.0F, 21.0F, 24.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(112, 74).mirror().addBox(-16.0F, -23.0001F, -12.0F, 11.0F, 21.0F, 24.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(48.9999F, 10.0573F, 1.3052F, -0.1915F, -0.0849F, 0.1512F));
        PartDefinition v6_left_shoulder_5 = v5_left_shoulder.addOrReplaceChild("left_shoulder_5", CubeListBuilder.create()
            .texOffs(189, 176).addBox(2.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F))
            .texOffs(172, 234).mirror().addBox(-2.0F, -17.0001F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(189, 176).mirror().addBox(-8.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(4.5F, -3.0F, 0.0F));
        PartDefinition v6_cube_r3 = v6_left_shoulder_5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(189, 176).addBox(1.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, -1.5708F, 0.0F));
        PartDefinition v6_cube_r4 = v6_left_shoulder_5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(189, 176).mirror().addBox(1.0F, -17.0001F, 0.0F, 6.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -9.0F, 0.0F, -1.5708F, 0.0F));
        PartDefinition v6_left_elbow = v5_left_shoulder.addOrReplaceChild("left_elbow", CubeListBuilder.create()
            .texOffs(206, 217).mirror().addBox(-9.0F, -5.0F, -7.0F, 18.0F, 25.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.5581F, -0.2707F, 0.0678F));
        PartDefinition v7_left_wrist = v6_left_elbow.addOrReplaceChild("left_wrist", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, -0.2468F, -0.0239F, -0.0301F));
        PartDefinition v8_left_hand = v7_left_wrist.addOrReplaceChild("left_hand", CubeListBuilder.create()
            .texOffs(325, 11).mirror().addBox(-16.0F, -12.0F, -16.0F, 32.0F, 24.0F, 32.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition v9_left_thumb = v8_left_hand.addOrReplaceChild("left_thumb", CubeListBuilder.create()
            .texOffs(295, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 11.0F, 0.0F, 0.3022F, -0.3515F, -0.4412F));
        PartDefinition v9_left_front_finger = v8_left_hand.addOrReplaceChild("left_front_finger", CubeListBuilder.create()
            .texOffs(295, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 11.0F, -5.0F, -0.0351F, 0.1355F, -0.0767F));
        PartDefinition v9_left_back_finger = v8_left_hand.addOrReplaceChild("left_back_finger", CubeListBuilder.create()
            .texOffs(295, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 11.0F, 5.0F));
        PartDefinition v6_bone8 = v5_left_shoulder.addOrReplaceChild("bone8", CubeListBuilder.create()
            .texOffs(341, 149).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0001F, 18.9864F, -0.3053F, 0.0F, -1.5708F, -0.2182F));
        PartDefinition v7_bone9 = v6_bone8.addOrReplaceChild("bone9", CubeListBuilder.create()
            .texOffs(341, 183).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0436F, 0.0F, 0.0F));
        PartDefinition v8_bone10 = v7_bone9.addOrReplaceChild("bone10", CubeListBuilder.create()
            .texOffs(341, 167).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition v5_neck = v4_shoulders.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, -13.0F));
        PartDefinition v6_head = v5_neck.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(136, 119).addBox(-13.0F, -14.0F, -8.0F, 26.0F, 23.0F, 16.0F, new CubeDeformation(0.0F))
            .texOffs(63, 231).addBox(-13.0F, 6.0F, -8.0F, 9.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
            .texOffs(63, 231).mirror().addBox(4.0F, 6.0F, -8.0F, 9.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(81, 233).addBox(-13.0F, 6.0F, -6.0F, 2.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
            .texOffs(81, 233).mirror().addBox(11.0F, 6.0F, -6.0F, 2.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(-16, 208).addBox(-13.0F, 6.0F, -8.0F, 26.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -8.0F));
        PartDefinition v7_left_horn = v6_head.addOrReplaceChild("left_horn", CubeListBuilder.create()
            .texOffs(132, 196).mirror().addBox(0.0F, -27.0F, -5.0F, 6.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(220, 97).mirror().addBox(9.0F, -18.0F, -5.0F, 9.0F, 24.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(130, 158).mirror().addBox(0.0F, -3.0F, -5.0F, 9.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(130, 180).mirror().addBox(0.0F, -18.0F, -5.0F, 9.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(13.0F, -6.0F, -1.0F));
        PartDefinition v8_bone2 = v7_left_horn.addOrReplaceChild("bone2", CubeListBuilder.create()
            .texOffs(394, 141).mirror().addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(9.5F, 6.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition v9_bone3 = v8_bone2.addOrReplaceChild("bone3", CubeListBuilder.create()
            .texOffs(394, 169).mirror().addBox(-4.0F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 14.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition v7_right_horn = v6_head.addOrReplaceChild("right_horn", CubeListBuilder.create()
            .texOffs(220, 97).addBox(4.0F, -18.0F, -5.0F, 9.0F, 24.0F, 10.0F, new CubeDeformation(0.0F))
            .texOffs(130, 180).addBox(13.0F, -18.0F, -5.0F, 9.0F, 6.0F, 10.0F, new CubeDeformation(0.0F))
            .texOffs(132, 196).addBox(16.0F, -27.0F, -5.0F, 6.0F, 9.0F, 10.0F, new CubeDeformation(0.0F))
            .texOffs(130, 158).addBox(13.0F, -3.0F, -5.0F, 9.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(-35.0F, -6.0F, -1.0F));
        PartDefinition v8_bone6 = v7_right_horn.addOrReplaceChild("bone6", CubeListBuilder.create()
            .texOffs(394, 141).mirror().addBox(-4.5F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(13.5F, 6.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition v9_bone7 = v8_bone6.addOrReplaceChild("bone7", CubeListBuilder.create()
            .texOffs(394, 169).mirror().addBox(-5.0F, 0.0F, 0.0F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 14.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition v6_jaw = v5_neck.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 157).addBox(-13.0F, -7.52F, -16.0F, 26.0F, 12.0F, 16.0F, new CubeDeformation(0.0F))
            .texOffs(36, 228).addBox(-4.0F, -7.52F, -16.0F, 8.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
            .texOffs(17, 249).addBox(-13.0F, -4.52F, -16.0F, 26.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
            .texOffs(114, 226).addBox(-13.0F, -4.52F, -14.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
            .texOffs(114, 226).mirror().addBox(11.0F, -4.52F, -14.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false)
            .texOffs(-16, 208).addBox(-13.0F, -2.52F, -16.0F, 26.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.5438F, -0.0001F, 0.3376F, -0.0524F, -0.1133F));
        PartDefinition v7_bone = v6_jaw.addOrReplaceChild("bone", CubeListBuilder.create()
            .texOffs(341, 149).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.5F, -16.0F, -0.3914F, 0.0334F, 0.0807F));
        PartDefinition v8_bone4 = v7_bone.addOrReplaceChild("bone4", CubeListBuilder.create()
            .texOffs(341, 183).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.0436F, 0.0F, 0.0F));
        PartDefinition v9_bone5 = v8_bone4.addOrReplaceChild("bone5", CubeListBuilder.create()
            .texOffs(341, 167).addBox(-7.0F, 0.0F, 0.0F, 14.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition v6_left_eye = v5_neck.addOrReplaceChild("left_eye", CubeListBuilder.create()
            .texOffs(12, 185).addBox(-2.0F, -3.0F, -0.1F, 4.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(10.0F, 6.0F, -16.0F));
        PartDefinition v6_center_eye = v5_neck.addOrReplaceChild("center_eye", CubeListBuilder.create()
            .texOffs(0, 185).addBox(-3.0F, -3.0F, -0.1F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.0F, -16.0F));
        PartDefinition v6_right_eye = v5_neck.addOrReplaceChild("right_eye", CubeListBuilder.create()
            .texOffs(20, 185).addBox(-2.0F, -3.0F, -0.1F, 4.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-10.0F, 6.0F, -16.0F));
        PartDefinition v6_J_NeckSocket = v5_neck.addOrReplaceChild("J_NeckSocket", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition v5_back = v4_shoulders.addOrReplaceChild("back", CubeListBuilder.create()
            .texOffs(258, 97).addBox(-13.0F, -8.0F, 0.0F, 26.0F, 20.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.0F, 12.0F));
        PartDefinition v6_J_BackSocket_0 = v5_back.addOrReplaceChild("J_BackSocket_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0001F, -15.9999F, 4.32F, 0.0F, 0.0F, -1.5708F));
        PartDefinition v6_J_BackSocket_1 = v5_back.addOrReplaceChild("J_BackSocket_1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0001F, -16.0F, 4.32F, 0.0F, 0.0F, -1.5708F));
        PartDefinition v6_J_BackSocket_2 = v5_back.addOrReplaceChild("J_BackSocket_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9999F, -16.0001F, 4.32F, 0.0F, 0.0F, -1.5708F));
        PartDefinition v2_right_leg = v1_hips.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(68, 119).addBox(-8.52F, 0.0F, -8.0F, 17.0F, 21.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.48F, -4.0F, 0.0F, -0.0002F, 0.0F, 0.0F));
        PartDefinition v2_left_leg = v1_hips.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(68, 119).mirror().addBox(-8.48F, 0.0F, -8.0F, 17.0F, 21.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(15.48F, -4.0F, 0.0F, -0.0004F, 0.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 512, 256);
    }

    public void setupAnim(GaleMonstrosity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        AnimationState animationState = new AnimationState();
        animationState.start(entity.tickCount);
        this.animate(animationState, SCALE, ageInTicks);
        if (entity.isCurrentAnimation(GaleMonstrosity.IDLE) && !entity.isDeadOrDying()) {
            this.animateHeadLookTarget(netHeadYaw, headPitch);
        }
        if (entity.canAnimateMove()) {
            this.animateWalk(GaleMonstrosityAnimations1.WALK, limbSwing, limbSwingAmount, 2.5F, 20.0F);
        }
        this.animate(entity.activateAnimationState, GaleMonstrosityAnimations1.ACTIVATE, ageInTicks);
        this.animate(entity.idleAnimationState, GaleMonstrosityAnimations1.IDLE, ageInTicks);
        this.animate(entity.summonAnimationState, GaleMonstrosityAnimations1.SUMMON, ageInTicks);
        this.animate(entity.attackComboAnimationState, GaleMonstrosityAnimations2.ATTACK_COMBO, ageInTicks);
        this.animate(entity.attackComboEndAnimationState, GaleMonstrosityAnimations2.ATTACK_COMBO_END, ageInTicks);
        this.animate(entity.attackSwipeAnimationState, GaleMonstrosityAnimations2.ATTACK_SWIPE, ageInTicks);
        this.animate(entity.chargeAnimationState, GaleMonstrosityAnimations2.CHARGE, ageInTicks);
        this.animate(entity.chargeLoopAnimationState, GaleMonstrosityAnimations2.CHARGE_LOOP, ageInTicks);
        this.animate(entity.chargePunchAnimationState, GaleMonstrosityAnimations3.CHARGE_PUNCH, ageInTicks);
        this.animate(entity.chargeEndAnimationState, GaleMonstrosityAnimations3.CHARGE_END, ageInTicks);
        this.animate(entity.projectileAnimationState, GaleMonstrosityAnimations3.BELCH, ageInTicks);
        this.animate(entity.callAnimationState, GaleMonstrosityAnimations3.CALL, ageInTicks);
        this.animate(entity.toSitAnimationState, NeoMonstrositySitStandAnimations.TO_SIT, ageInTicks);
        this.animate(entity.toStandAnimationState, NeoMonstrositySitStandAnimations.TO_STAND, ageInTicks);
        this.animate(entity.sitAnimationState, NeoMonstrositySitStandAnimations.SIT, ageInTicks);
        this.animate(entity.staggeredAnimationState, GaleMonstrosityAnimations3.STAGGERED, ageInTicks);
        this.animate(entity.deathAnimationState, GaleMonstrosityAnimations4.DEATH, ageInTicks);
        this.animate(entity.shootAnimationState, GaleMonstrosityAnimations5.SHOOT, ageInTicks);
        this.animate(entity.smashAnimationState, GaleMonstrosityAnimations6.SMASH, ageInTicks);
        float propellerSpeed = ageInTicks / 2.0F;
        if (entity.isAggressive()) {
            propellerSpeed = ageInTicks;
        }
        this.left_shoulder_2.yRot = -propellerSpeed;
        this.left_shoulder_5.yRot = propellerSpeed;
    }

    private void animateHeadLookTarget(float netHeadYaw, float headPitch) {
        this.neck.yRot = netHeadYaw * ((float)Math.PI / 180F);
        this.neck.xRot = headPitch * ((float)Math.PI / 180F);
    }

    public void translateToRightHand(PoseStack poseStack) {
        this.root.translateAndRotate(poseStack);
        this.monstrosity.translateAndRotate(poseStack);
        this.hips.translateAndRotate(poseStack);
        this.body.translateAndRotate(poseStack);
        this.spine.translateAndRotate(poseStack);
        this.shoulders.translateAndRotate(poseStack);
        this.right_shoulder.translateAndRotate(poseStack);
        this.right_elbow.translateAndRotate(poseStack);
        this.right_wrist.translateAndRotate(poseStack);
        this.right_hand.translateAndRotate(poseStack);
    }

    public ModelPart root() {
        return this.root;
    }
}

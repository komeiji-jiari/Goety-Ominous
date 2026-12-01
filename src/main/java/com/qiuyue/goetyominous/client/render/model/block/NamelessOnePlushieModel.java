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
public class NamelessOnePlushieModel extends ModeledPlushieModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(GoetyOminous.MOD_ID, "nameless_one_plushie"), "main");

    public NamelessOnePlushieModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition plushie = partdefinition.addOrReplaceChild("plushie", CubeListBuilder.create(),
                PartPose.offset(0.0F, -10.0F, 0.0F));
        PartDefinition model = plushie.addOrReplaceChild("model", CubeListBuilder.create(),
                PartPose.offset(0.0F, -14.0F, 0.0F));

        PartDefinition legs = model.addOrReplaceChild("legs", CubeListBuilder.create()
                        .texOffs(28, 48).addBox(-1.0F, -2.0F, -6.0F, 6.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-2.0F, 22.0F, 1.0F));
        legs.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                        .texOffs(24, 16).addBox(-2.0F, -2.0F, -7.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, -0.3491F, 0.0F));
        legs.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                        .texOffs(24, 16).addBox(-2.0F, -2.0F, -7.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3491F, 0.0F));
        PartDefinition cloth = legs.addOrReplaceChild("cloth", CubeListBuilder.create(),
                PartPose.offset(2.0F, -1.5F, -1.0F));
        cloth.addOrReplaceChild("cube_r3", CubeListBuilder.create()
                        .texOffs(34, 34).addBox(-1.0F, -1.25F, -6.5F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7418F, 0.0F, 0.0F));

        PartDefinition body = model.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 28).addBox(-3.0F, -4.0F, -2.0F, 6.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 16.0F, 1.0F));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create(),
                PartPose.offset(0.0F, 4.5F, -1.0F));
        cape.addOrReplaceChild("cube_r4", CubeListBuilder.create()
                        .texOffs(34, 0).addBox(-6.0F, 0.0F, -1.5F, 12.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -9.5F, 2.5F, 0.2618F, 0.0F, 0.0F));

        model.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 40).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.5F))
                        .texOffs(3, 2).addBox(1.0F, 0.0F, -4.1F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                        .texOffs(3, 3).addBox(-2.0F, 0.0F, -4.1F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 8.0F, 1.0F));

        PartDefinition leftArm = model.addOrReplaceChild("left_arm", CubeListBuilder.create()
                        .texOffs(20, 28).addBox(-0.5F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(3.5F, 13.0F, 1.0F, 0.0F, 0.0F, -0.3054F));
        leftArm.addOrReplaceChild("cube_r5", CubeListBuilder.create()
                        .texOffs(44, 28).addBox(-3.7002F, -1.5462F, -2.0F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(3.2002F, 0.5462F, 0.0F, 0.0F, 0.0F, 0.1309F));

        PartDefinition rightArm = model.addOrReplaceChild("right_arm", CubeListBuilder.create()
                        .texOffs(44, 28).addBox(-5.6667F, 0.0556F, -2.3333F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.25F))
                        .texOffs(20, 28).addBox(-3.6667F, 0.0556F, -2.3333F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-3.3333F, 11.9444F, 2.3333F, -0.8727F, 0.0F, 0.3054F));
        PartDefinition wand = rightArm.addOrReplaceChild("wand", CubeListBuilder.create()
                        .texOffs(56, 50).addBox(-1.0F, -4.8333F, -1.0F, 2.0F, 12.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(48, 44).addBox(-2.0F, -5.8333F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.6667F, 6.8889F, -0.3333F, 0.8727F, 0.0436F, -0.48F));
        wand.addOrReplaceChild("dark_cube", CubeListBuilder.create()
                        .texOffs(48, 20).addBox(-2.0F, -2.1F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(52, 37).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -7.8333F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }
}

package com.qiuyue.goetyominous.client.render.model.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GoldenChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(GoetyOminous.MOD_ID, "golden_chest"), "main");
    private final ModelPart chest;
    private final ModelPart lid;
    private final ModelPart gears;

    public GoldenChestModel(ModelPart root) {
        this.chest = root.getChild("chest");
        this.lid = this.chest.getChild("lid");
        this.gears = this.chest.getChild("gears");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition chest = partdefinition.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.ZERO);
        chest.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.0F, 0.0F, 1.0F, 22.0F, 10.0F, 14.0F),
                PartPose.ZERO);
        chest.addOrReplaceChild("lid", CubeListBuilder.create()
                        .texOffs(0, 24).addBox(-3.0F, 1.0F, 0.0F, 22.0F, 4.0F, 14.0F)
                        .texOffs(0, 43).addBox(5.0F, -1.0F, 14.0F, 3.0F, 5.0F, 1.0F)
                        .texOffs(0, 43).addBox(8.0F, -2.0F, 14.0F, 3.0F, 5.0F, 1.0F),
                PartPose.offset(0.0F, 9.0F, 1.0F));
        chest.addOrReplaceChild("gears", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, 3.0F, 6.5F, 2.0F, 3.0F, 3.0F)
                        .texOffs(0, 6).addBox(-4.0F, 6.0F, 6.5F, 2.0F, 2.0F, 3.0F)
                        .texOffs(0, 6).addBox(-4.0F, 1.0F, 6.5F, 2.0F, 2.0F, 3.0F)
                        .texOffs(0, 6).addBox(-4.0F, 3.0F, 9.5F, 2.0F, 3.0F, 2.0F)
                        .texOffs(0, 6).addBox(-4.0F, 3.0F, 4.5F, 2.0F, 3.0F, 2.0F)
                        .texOffs(0, 0).addBox(18.0F, 3.0F, 6.5F, 2.0F, 3.0F, 3.0F)
                        .texOffs(0, 6).addBox(18.0F, 6.0F, 6.5F, 2.0F, 2.0F, 3.0F)
                        .texOffs(0, 6).addBox(18.0F, 1.0F, 6.5F, 2.0F, 2.0F, 3.0F)
                        .texOffs(0, 6).addBox(18.0F, 3.0F, 9.5F, 2.0F, 3.0F, 2.0F)
                        .texOffs(0, 6).addBox(18.0F, 3.0F, 4.5F, 2.0F, 3.0F, 2.0F),
                PartPose.ZERO);
        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    public void setOpen(float openness) {
        this.lid.xRot = -(openness * ((float) Math.PI / 2.0F));
    }

    public void setTrapped(boolean trapped) {
        this.gears.visible = trapped;
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.chest.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}

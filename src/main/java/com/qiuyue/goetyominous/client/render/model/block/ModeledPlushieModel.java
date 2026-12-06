package com.qiuyue.goetyominous.client.render.model.block;

import com.Polarice3.Goety.utils.Easing;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public abstract class ModeledPlushieModel extends SkullModelBase {
    protected static final float BASE_Y = -10.0F;
    protected final ModelPart root;
    protected final ModelPart squash;
    protected final float baseY;

    protected ModeledPlushieModel(ModelPart root) {
        this(root, BASE_Y);
    }

    protected ModeledPlushieModel(ModelPart root, float baseY) {
        this.root = root;
        this.squash = root.getChild("plushie");
        this.baseY = baseY;
    }

    @Override
    public void setupAnim(float animationTick, float yRot, float xRot) {
        this.root.yRot = yRot * ((float) Math.PI / 180.0F);
        this.root.xRot = xRot * ((float) Math.PI / 180.0F);
        if (animationTick > 0.0F) {
            float downTicks = 4.0F;
            if (animationTick < downTicks) {
                this.squash.y = Easing.OUT_BACK.interpolate(animationTick / downTicks, this.baseY, this.baseY + 2.0F);
                this.squash.yScale = Easing.OUT_BACK.interpolate(animationTick / downTicks, 1.0F, 0.75F);
            } else {
                float bounceFactor = Easing.IN_QUART.calculate((animationTick / downTicks - 1.0F) * 0.5F);
                this.squash.y = Easing.OUT_ELASTIC.interpolate(bounceFactor, this.baseY + 2.0F, this.baseY);
                this.squash.yScale = Easing.OUT_ELASTIC.interpolate(bounceFactor, 0.75F, 1.0F);
            }
            this.squash.xScale = this.squash.zScale = Mth.sqrt(1.0F / this.squash.yScale);
        } else {
            this.squash.y = this.baseY;
            this.squash.xScale = this.squash.yScale = this.squash.zScale = 1.0F;
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight,
                               int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}

package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.common.items.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.LavaChickenModel;
import com.qiuyue.goetyominous.common.entities.hostile.lavachicken.LavaChickenEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class LavaChickenRenderer extends MobRenderer<LavaChickenEntity, LavaChickenModel<LavaChickenEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/lava_chicken.png");

    public LavaChickenRenderer(EntityRendererProvider.Context context) {
        super(context, new LavaChickenModel<>(context.bakeLayer(LavaChickenModel.LAYER_LOCATION)), 0.3F);
        this.addLayer(new BeakLayer(this, this.getModel().getGroup(), this.getModel().getHead()));
    }

    @Override
    public ResourceLocation getTextureLocation(LavaChickenEntity entity) {
        return TEXTURE;
    }

    @Override
    protected float getBob(LavaChickenEntity entity, float partialTicks) {
        float flap = Mth.lerp(partialTicks, entity.oFlap, entity.flap);
        float flapSpeed = Mth.lerp(partialTicks, entity.oFlapSpeed, entity.flapSpeed);
        return (Mth.sin(flap) + 1.0F) * flapSpeed;
    }

    private static final class BeakLayer extends RenderLayer<LavaChickenEntity, LavaChickenModel<LavaChickenEntity>> {
        private final ModelPart group;
        private final ModelPart head;
        private final ItemStack blade = new ItemStack(ModItems.BLADE_OF_ENDER.get());

        BeakLayer(RenderLayerParent<LavaChickenEntity, LavaChickenModel<LavaChickenEntity>> parent,
                   ModelPart group, ModelPart head) {
            super(parent);
            this.group = group;
            this.head = head;
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffers, int light, LavaChickenEntity mob,
                           float walk, float speed, float partial, float bob, float yaw, float pitch) {
            if (mob.isInvisible() || mob.life() < 6) {
                return;
            }
            pose.pushPose();
            this.group.translateAndRotate(pose);
            this.head.translateAndRotate(pose);
            pose.translate(0.0D, -0.153125D, -0.246875D);
            pose.mulPose(Axis.ZP.rotationDegrees(-90.0F));
            pose.scale(0.78F, 0.78F, 0.78F);
            pose.translate(0.0D, 0.3125D, 0.0D);
            Minecraft.getInstance().getItemRenderer().renderStatic(this.blade, ItemDisplayContext.NONE, light,
                    OverlayTexture.NO_OVERLAY, pose, buffers, mob.level(), mob.getId());
            pose.popPose();
        }
    }
}

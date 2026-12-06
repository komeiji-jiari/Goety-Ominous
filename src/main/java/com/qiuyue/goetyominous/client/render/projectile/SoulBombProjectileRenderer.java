package com.qiuyue.goetyominous.client.render.projectile;

import com.Polarice3.Goety.client.render.SoulBombRenderer;
import com.qiuyue.goetyominous.common.entities.projectile.SoulBombProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;

public class SoulBombProjectileRenderer extends EntityRenderer<SoulBombProjectile> {

    private final SoulBombRenderer delegate;

    public SoulBombProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.delegate = new SoulBombRenderer(context);
    }

    @Override
    public void render(SoulBombProjectile entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        this.delegate.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    protected int getBlockLightLevel(SoulBombProjectile entity, BlockPos pos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(SoulBombProjectile entity) {
        return this.delegate.getTextureLocation(entity);
    }
}

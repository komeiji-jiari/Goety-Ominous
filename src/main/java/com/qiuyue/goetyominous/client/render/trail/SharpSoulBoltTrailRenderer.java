package com.qiuyue.goetyominous.client.render.trail;

import com.Polarice3.Goety.Goety;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.List;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT)
public final class SharpSoulBoltTrailRenderer {

    private static final ResourceLocation TRAIL_TEXTURE =
            Goety.location("textures/entity/projectiles/trail.png");
    private static final float WIDTH = 0.16F;
    private static final float ALPHA = 0.75F;

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return;
        }
        Vec3 camera = event.getCamera().getPosition();
        float partialTick = event.getPartialTick();
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        RenderType type = RenderType.entityTranslucent(TRAIL_TEXTURE);
        VertexConsumer consumer = buffers.getBuffer(type);
        boolean rendered = false;
        poseStack.pushPose();
        poseStack.translate(-camera.x, -camera.y, -camera.z);
        PoseStack.Pose pose = poseStack.last();
        Matrix4f matrix = pose.pose();
        Matrix3f normal = pose.normal();
        for (SoulTrailClient.Trail trail : SoulTrailClient.getTrails()) {
            List<Vec3> points = trail.getPoints();
            if (points.size() < 2) {
                continue;
            }
            float fade = trail.getFade();
            if (fade <= 0.0F) {
                continue;
            }
            Vec3[] line = new Vec3[points.size()];
            for (int i = 0; i < points.size(); i++) {
                line[i] = points.get(i);
            }
            if (trail.isActive()) {
                line[line.length - 1] = line[line.length - 2].lerp(line[line.length - 1], partialTick);
            }
            renderTrail(consumer, matrix, normal, camera, line, fade);
            rendered = true;
        }
        poseStack.popPose();
        if (rendered) {
            RenderSystem.disableDepthTest();
            buffers.endBatch(type);
            RenderSystem.enableDepthTest();
        } else {
            buffers.endBatch(type);
        }
    }

    private static void renderTrail(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal, Vec3 camera, Vec3[] line, float fade) {
        for (int i = 0; i < line.length - 1; i++) {
            Vec3 from = line[i];
            Vec3 to = line[i + 1];
            Vec3 tangent = to.subtract(from);
            if (tangent.lengthSqr() < 1.0E-6D) {
                continue;
            }
            Vec3 side = tangent.cross(camera.subtract(from));
            if (side.lengthSqr() < 1.0E-6D) {
                continue;
            }
            side = side.normalize();
            float t0 = (float) i / (line.length - 1);
            float t1 = (float) (i + 1) / (line.length - 1);
            float w0 = WIDTH * t0;
            float w1 = WIDTH * t1;
            float a0 = ALPHA * t0 * fade;
            float a1 = ALPHA * t1 * fade;
            Vec3 left0 = from.add(side.scale(w0));
            Vec3 right0 = from.subtract(side.scale(w0));
            Vec3 left1 = to.add(side.scale(w1));
            Vec3 right1 = to.subtract(side.scale(w1));
            vertex(consumer, matrix, normal, left0, t0, 0.0F, a0);
            vertex(consumer, matrix, normal, right0, t0, 1.0F, a0);
            vertex(consumer, matrix, normal, right1, t1, 1.0F, a1);
            vertex(consumer, matrix, normal, left1, t1, 0.0F, a1);
            vertex(consumer, matrix, normal, left1, t1, 0.0F, a1);
            vertex(consumer, matrix, normal, right1, t1, 1.0F, a1);
            vertex(consumer, matrix, normal, right0, t0, 1.0F, a0);
            vertex(consumer, matrix, normal, left0, t0, 0.0F, a0);
        }
    }

    private static void vertex(VertexConsumer consumer, Matrix4f matrix, Matrix3f normal, Vec3 pos, float u, float v, float alpha) {
        consumer.vertex(matrix, (float) pos.x, (float) pos.y, (float) pos.z)
                .color(0.55F, 0.9F, 1.0F, alpha)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(LightTexture.FULL_BRIGHT)
                .normal(normal, 0.0F, 1.0F, 0.0F)
                .endVertex();
    }

    private SharpSoulBoltTrailRenderer() {
    }
}

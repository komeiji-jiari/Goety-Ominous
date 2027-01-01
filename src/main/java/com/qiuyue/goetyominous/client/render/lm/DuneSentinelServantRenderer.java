package com.qiuyue.goetyominous.client.render.lm;

import com.Polarice3.Goety.common.entities.ally.golem.RedstoneMonstrosity;
import com.Polarice3.Goety.common.entities.ally.undead.GraveMonstrosity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.DuneSentinelServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.DuneSentinelServant;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

@OnlyIn(Dist.CLIENT)
public class DuneSentinelServantRenderer extends MobRenderer<DuneSentinelServant, DuneSentinelServantModel<DuneSentinelServant>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/dune_sentinel/dune_sentinel.png");
    private static final ResourceLocation PEASHOOTER_TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/dune_sentinel/peashooter.png");
    private static final String[] REDSTONE_MONSTROSITY_SEAT_PATH = {"monstrosity", "upper", "body"};
    private static final String[] GRAVE_MONSTROSITY_SEAT_PATH = {"monstrosity", "hips", "body", "spine", "shoulders"};
    private static final String[] NETHERITE_MONSTROSITY_SEAT_PATH = {"roots", "lowerbody", "upperbody"};
    private static final float SENTINEL_BASE_OFFSET_X = 0.015625F;
    private static final float SENTINEL_BASE_OFFSET_Y = 1.4921875F;

    public DuneSentinelServantRenderer(EntityRendererProvider.Context context) {
        super(context, new DuneSentinelServantModel<>(
                context.bakeLayer(ModEntityLayers.DUNE_SENTINEL_SERVANT_LAYER)), 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(DuneSentinelServant entity) {
        if (entity.hasCustomName() && entity.getCustomName().getString().equalsIgnoreCase("peashooter")) {
            return PEASHOOTER_TEXTURE;
        }
        return TEXTURE;
    }

    @Override
    protected void setupRotations(DuneSentinelServant entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks) {
        this.model.headCorrection = null;
        if (entity.isAlive() && entity.isPassenger() && !entity.hasPose(Pose.SLEEPING) && !LivingEntityRenderer.isEntityUpsideDown(entity)) {
            if (this.applyMountTransform(entity, poseStack, rotationYaw, partialTicks)) {
                return;
            }
        }
        super.setupRotations(entity, poseStack, ageInTicks, rotationYaw, partialTicks);
    }

    private boolean applyMountTransform(DuneSentinelServant entity, PoseStack poseStack, float rotationYaw, float partialTicks) {
        Entity vehicle = entity.getVehicle();
        if (!(vehicle instanceof LivingEntity mount) || !DuneSentinelServant.isRideableMount(mount)) {
            return false;
        }
        EntityRenderer<?> renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(mount);
        if (!(renderer instanceof LivingEntityRenderer<?, ?> livingRenderer)) {
            return false;
        }
        EntityModel<?> mountModel = livingRenderer.getModel();
        if (!(mountModel instanceof HierarchicalModel<?> hierarchical)) {
            return false;
        }
        float bodyRot = Mth.rotLerp(partialTicks, mount.yBodyRotO, mount.yBodyRot);
        float headRot = Mth.rotLerp(partialTicks, mount.yHeadRotO, mount.yHeadRot);
        float netHeadYaw = headRot - bodyRot;
        boolean shouldSit = mount.isPassenger() && mount.getVehicle() != null && mount.getVehicle().shouldRiderSit();
        if (shouldSit && mount.getVehicle() instanceof LivingEntity livingVehicle) {
            bodyRot = Mth.rotLerp(partialTicks, livingVehicle.yBodyRotO, livingVehicle.yBodyRot);
            netHeadYaw = headRot - bodyRot;
            float wrapped = Mth.wrapDegrees(netHeadYaw);
            if (wrapped < -85.0F) {
                wrapped = -85.0F;
            }
            if (wrapped >= 85.0F) {
                wrapped = 85.0F;
            }
            bodyRot = headRot - wrapped;
            if (wrapped * wrapped > 2500.0F) {
                bodyRot += wrapped * 0.2F;
            }
            netHeadYaw = headRot - bodyRot;
        }
        float headPitch = Mth.lerp(partialTicks, mount.xRotO, mount.getXRot());
        if (LivingEntityRenderer.isEntityUpsideDown(mount)) {
            headPitch *= -1.0F;
            netHeadYaw *= -1.0F;
        }
        float ageInTicks = (float) mount.tickCount + partialTicks;
        float limbSwing = 0.0F;
        float limbSwingAmount = 0.0F;
        if (!shouldSit && mount.isAlive()) {
            limbSwingAmount = mount.walkAnimation.speed(partialTicks);
            limbSwing = mount.walkAnimation.position(partialTicks);
            if (mount.isBaby()) {
                limbSwing *= 3.0F;
            }
            if (limbSwingAmount > 1.0F) {
                limbSwingAmount = 1.0F;
            }
        }
        EntityModel rawModel = mountModel;
        rawModel.attackTime = mount.getAttackAnim(partialTicks);
        rawModel.riding = shouldSit;
        rawModel.young = mount.isBaby();
        rawModel.prepareMobModel(mount, limbSwing, limbSwingAmount, partialTicks);
        rawModel.setupAnim(mount, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        String[] seatPath;
        float seatX = 0.0F;
        float seatY = 0.0F;
        float seatZ = 0.0F;
        if (mount instanceof RedstoneMonstrosity) {
            seatPath = REDSTONE_MONSTROSITY_SEAT_PATH;
            seatY = -3.5625F;
            seatZ = 0.03125F;
        } else if (mount instanceof GraveMonstrosity) {
            seatPath = GRAVE_MONSTROSITY_SEAT_PATH;
        } else {
            seatPath = NETHERITE_MONSTROSITY_SEAT_PATH;
            seatY = -3.5625F;
        }
        PoseStack mountStack = new PoseStack();
        Vec3 mountPos = mount.getPosition(partialTicks);
        mountStack.translate(mountPos.x, mountPos.y, mountPos.z);
        mountStack.mulPose(Axis.YP.rotationDegrees(180.0F - bodyRot));
        mountStack.scale(-1.0F, -1.0F, 1.0F);
        mountStack.translate(0.0F, -1.501F, 0.0F);
        ModelPart part = hierarchical.root();
        part.translateAndRotate(mountStack);
        for (String name : seatPath) {
            part = part.getChild(name);
            if (part == null) {
                return false;
            }
            part.translateAndRotate(mountStack);
        }
        Matrix4f seatMatrix = mountStack.last().pose();
        float scale = (float) Math.sqrt(seatMatrix.m00() * seatMatrix.m00() + seatMatrix.m01() * seatMatrix.m01() + seatMatrix.m02() * seatMatrix.m02());
        if (scale <= 1.0E-4F) {
            return false;
        }
        Matrix3f seatRotation = new Matrix3f(seatMatrix).scale(1.0F / scale);
        Vector3f seatWorld = seatMatrix.transformPosition(new Vector3f(seatX, seatY, seatZ), new Vector3f());
        Vector3f baseOffset = seatRotation.transform(new Vector3f(SENTINEL_BASE_OFFSET_X, SENTINEL_BASE_OFFSET_Y, 0.0F), new Vector3f());
        Vec3 entityPos = entity.getPosition(partialTicks);
        Matrix4f transform = new Matrix4f()
                .translation(
                        (float) (seatWorld.x - baseOffset.x - entityPos.x),
                        (float) (seatWorld.y - baseOffset.y - entityPos.y),
                        (float) (seatWorld.z - baseOffset.z - entityPos.z))
                .mul(new Matrix4f(seatRotation))
                .mul(new Matrix4f().translation(0.0F, 1.501F, 0.0F))
                .mul(new Matrix4f().scale(-1.0F, -1.0F, 1.0F));
        poseStack.mulPoseMatrix(transform);
        Matrix3f oldFrame = new Matrix3f().rotationY((180.0F - rotationYaw) * Mth.DEG_TO_RAD)
                .mul(new Matrix3f().rotationZ((float) Math.PI));
        Matrix3f corr = new Matrix3f(seatRotation).transpose().mul(oldFrame);
        this.model.headCorrection = corr;
        return true;
    }
}

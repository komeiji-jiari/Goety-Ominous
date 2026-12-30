package com.qiuyue.goetyominous.client.render.model;

import com.qiuyue.goetyominous.client.render.model.animation.CreeperServantAnimation;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CreeperServant;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.stream.Collectors;

public class CreeperServantModel extends HierarchicalModel<CreeperServant> {

    private static final float BLEND_SECONDS = 0.25F;
    private static final int ANIM_NONE = -1;
    private static final int ANIM_IDLE = 0;
    private static final int ANIM_IDLE_SPECIAL = 1;
    private static final int ANIM_WALK = 2;
    private static final int ANIM_WALK_AGGRO = 3;
    private static final int ANIM_INFLATE = 4;
    private static final int ANIM_DEFLATE = 5;
    private static final int ANIM_SPAWN = 6;

    private final ModelPart root;
    private final ModelPart head;
    private final List<ModelPart> parts;
    private final Map<CreeperServant, SmoothState> smoothStates = new WeakHashMap<>();
    private final Vector3f animCache = new Vector3f();

    public CreeperServantModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        this.root = root;
        this.head = root.getChild("body_main").getChild("body").getChild("head_ext").getChild("head");
        this.parts = root.getAllParts().collect(Collectors.toList());
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bodyMain = root.addOrReplaceChild("body_main", CubeListBuilder.create(), PartPose.offset(0.0F, 18.0F, 0.0F));
        PartDefinition body = bodyMain.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        body.addOrReplaceChild("body_piv", CubeListBuilder.create()
                        .texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F)
                        .texOffs(16, 32).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)),
                PartPose.offset(0.0F, -12.0F, 0.0F));
        PartDefinition headExt = body.addOrReplaceChild("head_ext", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));
        headExt.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                        .texOffs(32, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition legs = bodyMain.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition legsPiv = legs.addOrReplaceChild("legs_piv", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));
        legsPiv.addOrReplaceChild("leg_front_right", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F)
                        .texOffs(0, 26).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.25F)),
                PartPose.offset(-2.0F, 12.0F, -2.0F));
        legsPiv.addOrReplaceChild("leg_front_left", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F)
                        .texOffs(0, 26).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.25F)),
                PartPose.offset(2.0F, 12.0F, -2.0F));
        legsPiv.addOrReplaceChild("leg_back_left", CubeListBuilder.create()
                        .texOffs(40, 16).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 4.0F)
                        .texOffs(40, 26).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.25F)),
                PartPose.offset(2.0F, 12.0F, 2.0F));
        legsPiv.addOrReplaceChild("leg_back_right", CubeListBuilder.create()
                        .texOffs(40, 16).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 4.0F)
                        .texOffs(40, 26).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.25F)),
                PartPose.offset(-2.0F, 12.0F, 2.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition createChargedBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation armor = new CubeDeformation(2.0F);
        PartDefinition bodyMain = root.addOrReplaceChild("body_main", CubeListBuilder.create(), PartPose.offset(0.0F, 18.0F, 0.0F));
        PartDefinition body = bodyMain.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        body.addOrReplaceChild("body_piv", CubeListBuilder.create()
                        .texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, armor),
                PartPose.offset(0.0F, -12.0F, 0.0F));
        PartDefinition headExt = body.addOrReplaceChild("head_ext", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));
        headExt.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, armor),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition legs = bodyMain.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition legsPiv = legs.addOrReplaceChild("legs_piv", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));
        legsPiv.addOrReplaceChild("leg_front_right", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F, armor),
                PartPose.offset(-2.0F, 12.0F, -2.0F));
        legsPiv.addOrReplaceChild("leg_front_left", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F, armor),
                PartPose.offset(2.0F, 12.0F, -2.0F));
        legsPiv.addOrReplaceChild("leg_back_left", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 4.0F, armor),
                PartPose.offset(2.0F, 12.0F, 2.0F));
        legsPiv.addOrReplaceChild("leg_back_right", CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 4.0F, armor),
                PartPose.offset(-2.0F, 12.0F, 2.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(CreeperServant entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.parts.forEach(ModelPart::resetPose);
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        this.head.xRot = headPitch * ((float) Math.PI / 180F);
        SmoothState state = this.smoothStates.get(entity);
        if (state == null) {
            state = new SmoothState(this.parts.size());
            this.smoothStates.put(entity, state);
        }
        float delta = ageInTicks - state.lastAge;
        boolean fresh = !state.primed || delta < 0.0F || delta > 20.0F;
        int anim = resolveAnimation(entity);
        if (anim != state.currentAnim) {
            if (!fresh && state.currentAnim != ANIM_NONE) {
                System.arraycopy(state.lastPose, 0, state.fromPose, 0, state.lastPose.length);
                state.blend = 0.0F;
            } else {
                state.blend = 1.0F;
            }
            state.currentAnim = anim;
        }
        this.applyAnimation(entity, anim, ageInTicks);
        if (state.blend < 1.0F) {
            state.blend = fresh ? 1.0F : Math.min(1.0F, state.blend + delta / 20.0F / BLEND_SECONDS);
            float u = state.blend * state.blend * (3.0F - 2.0F * state.blend);
            for (int i = 0; i < this.parts.size(); i++) {
                ModelPart part = this.parts.get(i);
                int k = i * 9;
                part.x = state.fromPose[k] + (part.x - state.fromPose[k]) * u;
                part.y = state.fromPose[k + 1] + (part.y - state.fromPose[k + 1]) * u;
                part.z = state.fromPose[k + 2] + (part.z - state.fromPose[k + 2]) * u;
                part.xRot = state.fromPose[k + 3] + (part.xRot - state.fromPose[k + 3]) * u;
                part.yRot = state.fromPose[k + 4] + (part.yRot - state.fromPose[k + 4]) * u;
                part.zRot = state.fromPose[k + 5] + (part.zRot - state.fromPose[k + 5]) * u;
                part.xScale = state.fromPose[k + 6] + (part.xScale - state.fromPose[k + 6]) * u;
                part.yScale = state.fromPose[k + 7] + (part.yScale - state.fromPose[k + 7]) * u;
                part.zScale = state.fromPose[k + 8] + (part.zScale - state.fromPose[k + 8]) * u;
            }
        }
        for (int i = 0; i < this.parts.size(); i++) {
            ModelPart part = this.parts.get(i);
            int k = i * 9;
            state.lastPose[k] = part.x;
            state.lastPose[k + 1] = part.y;
            state.lastPose[k + 2] = part.z;
            state.lastPose[k + 3] = part.xRot;
            state.lastPose[k + 4] = part.yRot;
            state.lastPose[k + 5] = part.zRot;
            state.lastPose[k + 6] = part.xScale;
            state.lastPose[k + 7] = part.yScale;
            state.lastPose[k + 8] = part.zScale;
        }
        state.lastAge = ageInTicks;
        state.primed = true;
    }

    private static int resolveAnimation(CreeperServant entity) {
        if (entity.spawnAnimationState.isStarted()) {
            return ANIM_SPAWN;
        }
        if (entity.getSwellDir() > 0) {
            return ANIM_INFLATE;
        }
        if (entity.deflating) {
            return ANIM_DEFLATE;
        }
        if (entity.walkAggroAnimationState.isStarted()) {
            return ANIM_WALK_AGGRO;
        }
        if (entity.walkAnimationState.isStarted()) {
            return ANIM_WALK;
        }
        if (entity.idleSpecialAnimationState.isStarted()) {
            return ANIM_IDLE_SPECIAL;
        }
        if (entity.idleAnimationState.isStarted()) {
            return ANIM_IDLE;
        }
        return ANIM_NONE;
    }

    private void applyAnimation(CreeperServant entity, int anim, float ageInTicks) {
        float swellFraction = Mth.clamp(entity.getSwellFraction(ageInTicks - entity.tickCount), 0.0F, 1.0F);
        switch (anim) {
            case ANIM_IDLE -> this.animate(entity.idleAnimationState, CreeperServantAnimation.IDLE, ageInTicks);
            case ANIM_IDLE_SPECIAL -> this.animate(entity.idleSpecialAnimationState, CreeperServantAnimation.IDLE_SPECIAL, ageInTicks);
            case ANIM_WALK -> this.animate(entity.walkAnimationState, CreeperServantAnimation.WALK, ageInTicks);
            case ANIM_WALK_AGGRO -> this.animate(entity.walkAggroAnimationState, CreeperServantAnimation.WALK_AGGRO, ageInTicks);
            case ANIM_SPAWN -> this.animate(entity.spawnAnimationState, CreeperServantAnimation.SPAWN, ageInTicks);
            case ANIM_INFLATE -> this.animateAt(CreeperServantAnimation.INFLATE, swellFraction * CreeperServantAnimation.INFLATE.lengthInSeconds() * 1000.0F);
            case ANIM_DEFLATE -> this.animateAt(CreeperServantAnimation.DEFLATE, (1.0F - swellFraction) * CreeperServantAnimation.DEFLATE.lengthInSeconds() * 1000.0F);
            default -> {
            }
        }
    }

    private void animateAt(AnimationDefinition definition, float elapsedMs) {
        KeyframeAnimations.animate(this, definition, (long) Math.max(0.0F, elapsedMs), 1.0F, this.animCache);
    }

    private static final class SmoothState {
        private final float[] lastPose;
        private final float[] fromPose;
        private float lastAge;
        private boolean primed;
        private int currentAnim = ANIM_NONE;
        private float blend = 1.0F;

        private SmoothState(int partCount) {
            this.lastPose = new float[partCount * 9];
            this.fromPose = new float[partCount * 9];
        }
    }
}

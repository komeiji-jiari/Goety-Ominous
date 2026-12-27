package com.qiuyue.goetyominous.client.render.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.client.render.model.animation.PiglinForgerAnimations;
import com.qiuyue.goetyominous.client.render.model.animation.PoseBlend;
import com.qiuyue.goetyominous.common.entities.ally.mobs.PiglinForgerServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.ZPiglinForger;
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
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class PiglinForgerModel<T extends Entity> extends HierarchicalModel<T> implements BannerHeadModel {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("goetyominous", "piglin_forger"), "main");
	private final ModelPart root;
	private final ModelPart Body;
	private final ModelPart head;
	private final ModelPart nose;
	private final ModelPart leftear;
	private final ModelPart rightear;
	private final ModelPart RightArm;
	private final ModelPart bigHammer;
	private final ModelPart LeftArm;
	private final ModelPart hammer;
	private final ModelPart RightLeg;
	private final ModelPart LeftLeg;

	@Override
	public void translateToBannerHead(PoseStack poseStack) {
		this.root.translateAndRotate(poseStack);
		this.Body.translateAndRotate(poseStack);
		this.head.translateAndRotate(poseStack);
	}

	public PiglinForgerModel(ModelPart root) {
		this.root = root.getChild("root");
		this.Body = this.root.getChild("Body");
		this.head = this.Body.getChild("head");
		this.nose = this.head.getChild("nose");
		this.leftear = this.head.getChild("leftear");
		this.rightear = this.head.getChild("rightear");
		this.RightArm = this.Body.getChild("RightArm");
		this.bigHammer = this.RightArm.getChild("big hammer");
		this.LeftArm = this.Body.getChild("LeftArm");
		this.hammer = this.LeftArm.getChild("hammer");
		this.RightLeg = this.root.getChild("RightLeg");
		this.LeftLeg = this.root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.5F));

		PartDefinition Body = root.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 16).addBox(-6.0F, -16.0F, -3.5F, 12.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 53).addBox(-6.0F, -16.0F, -3.5F, 12.0F, 19.0F, 8.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -8.0F, -0.5F));

		PartDefinition head = Body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -8.0F, -4.0F, 10.0F, 8.0F, 8.0F, new CubeDeformation(-0.02F)), PartPose.offset(0.0F, -16.0F, -0.5F));

		PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(28, 2).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).mirror().addBox(2.0F, 0.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 3).addBox(-3.0F, 0.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -4.0F));

		PartDefinition leftear = head.addOrReplaceChild("leftear", CubeListBuilder.create().texOffs(46, 4).mirror().addBox(-1.0F, 0.0F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition rightear = head.addOrReplaceChild("rightear", CubeListBuilder.create().texOffs(36, 4).mirror().addBox(0.0F, 0.0F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition RightArm = Body.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(40, 19).addBox(-3.0F, -2.0F, -2.5F, 4.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -14.0F, 0.0F));

		PartDefinition bigHammer = RightArm.addOrReplaceChild("big hammer", CubeListBuilder.create().texOffs(0, 103).addBox(-1.0F, -10.0F, -1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(8, 108).addBox(-1.0F, 4.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(8, 103).addBox(-3.0F, -14.0F, -5.0F, 6.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition LeftArm = Body.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(40, 39).mirror().addBox(-1.0F, -2.0F, -2.5F, 4.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(42, 59).mirror().addBox(2.0F, 6.0F, -2.5F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(7.0F, -14.0F, 0.0F));

		PartDefinition hammer = LeftArm.addOrReplaceChild("hammer", CubeListBuilder.create().texOffs(0, 108).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(15, 119).addBox(-2.0F, -10.0F, -4.0F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(33, 121).addBox(-2.0F, -10.0F, 1.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition RightLeg = root.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 40).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.5F, -8.0F, -0.5F));

		PartDefinition LeftLeg = root.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(-2.5F, 0.0F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(3.5F, -8.0F, -0.5F));

		return LayerDefinition.create(meshdefinition, 64, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.head.yRot = netHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = headPitch * ((float)Math.PI / 180F);
		if (entity instanceof PiglinForgerServant forger) {
			this.setupForger(forger.tickCount, ageInTicks,
					forger.idleAnimationState, forger.walkAnimationState,
					forger.attackAnimationState, forger.forgeAnimationState,
					forger.isMeleeAttacking(), forger.isCrafting(), forger.getWalkWeight());
		} else if (entity instanceof ZPiglinForger forger) {
			this.setupZombieForger(forger.tickCount, ageInTicks,
					forger.idleAnimationState, forger.walkAnimationState,
					forger.attackAnimationState, forger.isMeleeAttacking(), forger.getWalkWeight());
		}
	}

	private void setupZombieForger(int tickCount, float ageInTicks,
			AnimationState idle, AnimationState walk, AnimationState attack,
			boolean attacking, float walkWeight) {
		idle.updateTime(ageInTicks, 1.0F);
		walk.updateTime(ageInTicks, 1.0F);
		if (attacking) {
			attack.startIfStopped(tickCount);
			this.animate(attack, PiglinForgerAnimations.ATTACK, ageInTicks);
		} else {
			idle.startIfStopped(tickCount);
			walk.startIfStopped(tickCount);
			PoseBlend.animate(this, idle, PiglinForgerAnimations.IDLE, ageInTicks, 1.0F - walkWeight);
			PoseBlend.animate(this, walk, PiglinForgerAnimations.WALK, ageInTicks, walkWeight);
		}
	}

	private void setupForger(int tickCount, float ageInTicks,
			AnimationState idle, AnimationState walk, AnimationState attack, AnimationState forge,
			boolean attacking, boolean crafting, float walkWeight) {
		idle.updateTime(ageInTicks, 1.0F);
		walk.updateTime(ageInTicks, 1.0F);
		if (attacking) {
			attack.startIfStopped(tickCount);
			this.animate(attack, PiglinForgerAnimations.ATTACK, ageInTicks);
		} else if (crafting) {
			forge.startIfStopped(tickCount);
			this.animate(forge, PiglinForgerAnimations.FORGE, ageInTicks);
		} else {
			idle.startIfStopped(tickCount);
			walk.startIfStopped(tickCount);
			PoseBlend.animate(this, idle, PiglinForgerAnimations.IDLE, ageInTicks, 1.0F - walkWeight);
			PoseBlend.animate(this, walk, PiglinForgerAnimations.WALK, ageInTicks, walkWeight);
		}
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		this.root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}

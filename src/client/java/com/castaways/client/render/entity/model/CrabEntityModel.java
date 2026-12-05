package com.castaways.client.render.entity.model;

import com.castaways.client.render.entity.state.CrabEntityRenderState;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class CrabEntityModel extends EntityModel<CrabEntityRenderState> {
	private final ModelPart Body;
	private final ModelPart Head;
	private final ModelPart UpperLayer;
	private final ModelPart MiddleLayerSide;
	private final ModelPart MiddleLayerCorner;
	private final ModelPart LowerLayer;
	private final ModelPart Eyes;
	private final ModelPart LeftEye;
	private final ModelPart RightEye;
	private final ModelPart Legs;
	private final ModelPart FrontLeft;
	private final ModelPart FrontRight;
	private final ModelPart MidLeft;
	private final ModelPart MidRight;
	private final ModelPart BackLeft;
	private final ModelPart BackRight;
	private final ModelPart Claws;
	private final ModelPart Left;
	private final ModelPart UpperLeft;
	private final ModelPart LowerLeft;
	private final ModelPart Right;
	private final ModelPart UpperRight;
	private final ModelPart LowerRight;

	public CrabEntityModel(ModelPart root) {
		super(root);
		this.Body = root.getChild("Body");
		this.Head = this.Body.getChild("Head");
		this.UpperLayer = this.Head.getChild("UpperLayer");
		this.MiddleLayerSide = this.Head.getChild("MiddleLayerSide");
		this.MiddleLayerCorner = this.Head.getChild("MiddleLayerCorner");
		this.LowerLayer = this.Head.getChild("LowerLayer");
		this.Eyes = this.Head.getChild("Eyes");
		this.LeftEye = this.Eyes.getChild("LeftEye");
		this.RightEye = this.Eyes.getChild("RightEye");
		this.Legs = this.Body.getChild("Legs");
		this.FrontLeft = this.Legs.getChild("FrontLeft");
		this.FrontRight = this.Legs.getChild("FrontRight");
		this.MidLeft = this.Legs.getChild("MidLeft");
		this.MidRight = this.Legs.getChild("MidRight");
		this.BackLeft = this.Legs.getChild("BackLeft");
		this.BackRight = this.Legs.getChild("BackRight");
		this.Claws = this.Body.getChild("Claws");
		this.Left = this.Claws.getChild("Left");
		this.UpperLeft = this.Left.getChild("UpperLeft");
		this.LowerLeft = this.Left.getChild("LowerLeft");
		this.Right = this.Claws.getChild("Right");
		this.UpperRight = this.Right.getChild("UpperRight");
		this.LowerRight = this.Right.getChild("LowerRight");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData Body = modelPartData.addChild("Body", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 23.0F, 0.0F));

		ModelPartData Head = Body.addChild("Head", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -1.0F, 0.0F));

		ModelPartData UpperLayer = Head.addChild("UpperLayer", ModelPartBuilder.create().uv(4, 0).cuboid(-4.0F, -0.1667F, -3.0F, 8.0F, 1.0F, 6.0F, new Dilation(0.0F))
		.uv(0, 14).cuboid(-2.0F, -1.1667F, -2.0F, 4.0F, 1.0F, 4.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -3.8333F, 0.0F));

		ModelPartData cube_r1 = UpperLayer.addChild("cube_r1", ModelPartBuilder.create().uv(4, 0).cuboid(-4.0F, -1.0F, -3.0F, 8.0F, 1.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.8333F, 0.0F, 0.0F, -1.5708F, 0.0F));

		ModelPartData MiddleLayerSide = Head.addChild("MiddleLayerSide", ModelPartBuilder.create().uv(18, 24).cuboid(-5.0F, -1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new Dilation(0.0F))
		.uv(18, 24).cuboid(4.0F, -1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -2.0F, 0.0F));

		ModelPartData cube_r2 = MiddleLayerSide.addChild("cube_r2", ModelPartBuilder.create().uv(0, 24).cuboid(0.0F, -2.0F, -3.0F, 1.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, -5.0F, 1.5708F, -1.5708F, -1.5708F));

		ModelPartData cube_r3 = MiddleLayerSide.addChild("cube_r3", ModelPartBuilder.create().uv(18, 24).cuboid(0.0F, -2.0F, -3.0F, 1.0F, 2.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 4.0F, 0.0F, -1.5708F, 0.0F));

		ModelPartData MiddleLayerCorner = Head.addChild("MiddleLayerCorner", ModelPartBuilder.create().uv(27, 24).cuboid(7.0F, -1.0F, 6.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(27, 24).cuboid(0.0F, -1.0F, 6.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(27, 24).cuboid(0.0F, -1.0F, -1.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(27, 24).cuboid(7.0F, -1.0F, -1.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(-4.0F, -2.0F, -3.0F));

		ModelPartData LowerLayer = Head.addChild("LowerLayer", ModelPartBuilder.create().uv(4, 7).cuboid(-4.0F, -0.5F, -3.0F, 8.0F, 1.0F, 6.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -0.5F, 0.0F));

		ModelPartData cube_r4 = LowerLayer.addChild("cube_r4", ModelPartBuilder.create().uv(4, 7).cuboid(-4.0F, -1.0F, -3.0F, 8.0F, 1.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.5F, 0.0F, 0.0F, -1.5708F, 0.0F));

		ModelPartData Eyes = Head.addChild("Eyes", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -4.0F, -3.5F));

		ModelPartData LeftEye = Eyes.addChild("LeftEye", ModelPartBuilder.create().uv(1, 1).cuboid(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(2.0F, 0.0F, 0.0F));

		ModelPartData RightEye = Eyes.addChild("RightEye", ModelPartBuilder.create().uv(1, 1).cuboid(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, 0.0F, 0.0F));

		ModelPartData Legs = Body.addChild("Legs", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 1.0F, 0.0F));

		ModelPartData FrontLeft = Legs.addChild("FrontLeft", ModelPartBuilder.create().uv(26, 18).cuboid(0.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(19, 16).cuboid(1.0F, 1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(5.0F, -4.0F, -0.5F));

		ModelPartData FrontRight = Legs.addChild("FrontRight", ModelPartBuilder.create(), ModelTransform.origin(-5.0F, -4.0F, -0.5F));

		ModelPartData cube_r5 = FrontRight.addChild("cube_r5", ModelPartBuilder.create().uv(19, 16).cuboid(-1.0F, -5.0F, 0.0F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F))
		.uv(26, 18).cuboid(-2.0F, -6.0F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 6.0F, 0.5F, 0.0F, 3.1416F, 0.0F));

		ModelPartData MidLeft = Legs.addChild("MidLeft", ModelPartBuilder.create().uv(26, 18).cuboid(0.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(19, 16).cuboid(1.0F, 1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(5.0F, -4.0F, 1.5F));

		ModelPartData MidRight = Legs.addChild("MidRight", ModelPartBuilder.create(), ModelTransform.origin(-5.0F, -4.0F, 1.5F));

		ModelPartData cube_r6 = MidRight.addChild("cube_r6", ModelPartBuilder.create().uv(19, 16).cuboid(-1.0F, -5.0F, 0.0F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F))
		.uv(26, 18).cuboid(-2.0F, -6.0F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 6.0F, 0.5F, 0.0F, 3.1416F, 0.0F));

		ModelPartData BackLeft = Legs.addChild("BackLeft", ModelPartBuilder.create().uv(26, 18).cuboid(0.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(19, 16).cuboid(1.0F, 1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(4.0F, -4.0F, 3.5F));

		ModelPartData BackRight = Legs.addChild("BackRight", ModelPartBuilder.create(), ModelTransform.origin(-4.0F, -4.0F, 3.5F));

		ModelPartData cube_r7 = BackRight.addChild("cube_r7", ModelPartBuilder.create().uv(19, 16).cuboid(-1.0F, -5.0F, 0.0F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F))
		.uv(26, 18).cuboid(-2.0F, -6.0F, 0.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 6.0F, 0.5F, 0.0F, 3.1416F, 0.0F));

		ModelPartData Claws = Body.addChild("Claws", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -3.25F, -3.5F));

		ModelPartData Left = Claws.addChild("Left", ModelPartBuilder.create().uv(17, 21).cuboid(1.5F, -1.0F, -3.0F, 1.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(4.0F, 0.25F, 0.5F));

		ModelPartData cube_r8 = Left.addChild("cube_r8", ModelPartBuilder.create().uv(1, 8).cuboid(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, 0.0F, -1.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData UpperLeft = Left.addChild("UpperLeft", ModelPartBuilder.create().uv(0, 19).cuboid(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(2.0F, -0.5F, -2.5F));

		ModelPartData LowerLeft = Left.addChild("LowerLeft", ModelPartBuilder.create().uv(8, 19).cuboid(-0.5F, 0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(2.0F, 0.5F, -2.0F));

		ModelPartData cube_r9 = LowerLeft.addChild("cube_r9", ModelPartBuilder.create().uv(10, 24).cuboid(-0.5F, -1.5F, -1.0F, 1.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.75F, -0.75F, 0.2618F, 0.0F, 0.0F));

		ModelPartData Right = Claws.addChild("Right", ModelPartBuilder.create().uv(17, 21).cuboid(-2.5F, -1.0F, -3.0F, 1.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(-4.0F, 0.25F, 0.5F));

		ModelPartData cube_r10 = Right.addChild("cube_r10", ModelPartBuilder.create().uv(1, 8).cuboid(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, 0.0F, -1.0F, 0.0F, 0.7854F, 0.0F));

		ModelPartData UpperRight = Right.addChild("UpperRight", ModelPartBuilder.create().uv(0, 19).cuboid(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, -0.5F, -2.5F));

		ModelPartData LowerRight = Right.addChild("LowerRight", ModelPartBuilder.create().uv(8, 19).cuboid(-0.5F, 0.5F, -3.0F, 1.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(-2.0F, 0.5F, -2.0F));

		ModelPartData cube_r11 = LowerRight.addChild("cube_r11", ModelPartBuilder.create().uv(10, 24).cuboid(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.25F, -1.0F, 0.2618F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}
	
	@Override
	public void setAngles(CrabEntityRenderState state) {
		super.setAngles(state);

		float baseYaw = state.relativeHeadYaw * MathHelper.RADIANS_PER_DEGREE;
		float basePitch = state.pitch * MathHelper.RADIANS_PER_DEGREE;

		float leftWiggle = MathHelper.sin(state.age * 0.08f) * 0.04f;
		float rightWiggle = MathHelper.cos(state.age * 0.08f) * 0.04f;

		this.LeftEye.yaw = baseYaw + leftWiggle;
		this.LeftEye.pitch = basePitch;

		this.RightEye.yaw = baseYaw + rightWiggle;
		this.RightEye.pitch = basePitch;
	}
}
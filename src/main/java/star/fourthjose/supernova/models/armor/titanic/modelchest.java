package star.fourthjose.supernova.models.armor.titanic;/* // Made with Blockbench 4.11.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class modelchest<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelchest"), "main");
	private final ModelPart body;
	private final ModelPart core_holder;
	private final ModelPart core;
	private final ModelPart right_arm;
	private final ModelPart pad_right;
	private final ModelPart left_arm;
	private final ModelPart pad_left;

	public modelchest(ModelPart root) {
		this.body = root.getChild("body");
		this.core_holder = this.body.getChild("core_holder");
		this.core = this.body.getChild("core");
		this.right_arm = root.getChild("right_arm");
		this.pad_right = this.right_arm.getChild("pad_right");
		this.left_arm = root.getChild("left_arm");
		this.pad_left = this.left_arm.getChild("pad_left");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition core_holder = body.addOrReplaceChild("core_holder", CubeListBuilder.create().texOffs(28, 0).addBox(-1.5F, 0.0F, -3.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 4).addBox(-3.5F, 2.0F, -3.4F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 10).addBox(1.5F, 7.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 2).addBox(-2.5F, 1.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 2).addBox(1.5F, 1.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 12).addBox(-1.5F, 8.0F, -3.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 10).addBox(-2.5F, 7.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 4).addBox(2.5F, 2.0F, -3.4F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition core = body.addOrReplaceChild("core", CubeListBuilder.create().texOffs(40, 22).addBox(-1.5F, 2.0F, -4.0F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 22).addBox(1.5F, 3.0F, -4.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 28).addBox(-2.5F, 3.0F, -4.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(20, 18).addBox(-3.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(36, 0).addBox(-4.0F, -3.0F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

		PartDefinition pad_right = right_arm.addOrReplaceChild("pad_right", CubeListBuilder.create().texOffs(18, 36).addBox(-1.1667F, -2.5F, -3.0F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(32, 42).addBox(-0.1667F, -2.5F, 2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 36).addBox(-0.1667F, -2.5F, -3.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.8333F, 5.5F, 0.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 18).addBox(-1.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(36, 11).addBox(-2.0F, -3.0F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 2.0F, 0.0F));

		PartDefinition pad_left = left_arm.addOrReplaceChild("pad_left", CubeListBuilder.create().texOffs(0, 36).addBox(0.1667F, -2.5F, -3.0F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(14, 42).addBox(-0.8333F, -2.5F, 2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 36).addBox(-0.8333F, -2.5F, -3.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.8333F, 5.5F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
} */
package net.fourthjose.supernova.models.armor.titanic;

import java.util.function.Function;

import net.fourthjose.supernova.models.armor.CustomArmorModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.ResourceLocation;

public class TitanicChestplate<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public TitanicChestplate(ModelPart root) {
		this(root, RenderType::entityCutoutNoCull);
	}

	public TitanicChestplate(ModelPart root, Function<ResourceLocation, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(
				-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		body.addOrReplaceChild("bone",
				CubeListBuilder.create().texOffs(28, 0)
						.addBox(-1.5F, 2.0F, -3.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 2).addBox(-2.5F, 3.0F, -3.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(32, 6).addBox(0.5F, 6.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 8).addBox(-0.5F, 7.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 6).addBox(-1.5F, 6.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(32, 2).addBox(1.5F, 3.0F, -3.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(20, 18).addBox(-3.5F, -2.5F,
				-2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

		partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 18).addBox(-1.5F, -2.5F, -2.5F,
				5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 2.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition layer1(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		;
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-1.5F, 3.0F, -4.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(0, 4).addBox(-0.5F, 6.0F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 8, 6);
	}
}
package star.fourthjose.supernova.models.armor.titanic;

import java.util.function.Function;

import star.fourthjose.supernova.models.armor.CustomArmorModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;

public class TitanicChestplate<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public TitanicChestplate(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public TitanicChestplate(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(
				-4.5F, -0.5F, -2.5F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		body.addOrReplaceChild("core_holder",
				CubeListBuilder.create().texOffs(28, 0)
						.addBox(-1.5F, 0.0F, -3.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 4).addBox(-3.5F, 2.0F, -3.4F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(32, 10).addBox(1.5F, 7.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 2).addBox(-2.5F, 1.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(32, 2).addBox(1.5F, 1.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 12).addBox(-1.5F, 8.0F, -3.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 10).addBox(-2.5F, 7.0F, -3.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(32, 4).addBox(2.5F, 2.0F, -3.4F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm",
				CubeListBuilder.create().texOffs(20, 18)
						.addBox(-3.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
						.texOffs(36, 0).addBox(-4.0F, -3.0F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-5.0F, 2.0F, 0.0F));

		right_arm.addOrReplaceChild("pad_right",
				CubeListBuilder.create().texOffs(18, 36)
						.addBox(-1.1667F, -2.5F, -3.0F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(32, 42).addBox(-0.1667F, -2.5F, 2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(32, 36).addBox(-0.1667F, -2.5F, -3.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.8333F, 5.5F, 0.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm",
				CubeListBuilder.create().texOffs(0, 18)
						.addBox(-1.5F, -2.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
						.texOffs(36, 11).addBox(-2.0F, -3.0F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(5.0F, 2.0F, 0.0F));

		left_arm.addOrReplaceChild("pad_left",
				CubeListBuilder.create().texOffs(0, 36)
						.addBox(0.1667F, -2.5F, -3.0F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(14, 42).addBox(-0.8333F, -2.5F, 2.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(14, 36).addBox(-0.8333F, -2.5F, -3.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(2.8333F, 5.5F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition layer1(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		body.addOrReplaceChild("core", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, 2.0F, -4.0F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 8).addBox(1.5F, 3.0F, -4.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(8, 0).addBox(-2.5F, 3.0F, -4.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));

		partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}
}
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

public class TitanicHelmet<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public TitanicHelmet(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public TitanicHelmet(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-5.0F, -9.5F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.5F, 0.0F));

		head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		head.addOrReplaceChild("in3d",
				CubeListBuilder.create().texOffs(18, 20)
						.addBox(-1.0F, 3.7F, -0.4F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(0, 22).addBox(-5.0F, 3.7F, -0.4F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(6, 25).addBox(-4.0F, -0.8F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(0, 26).addBox(-5.0F, 0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(12, 22).addBox(-6.0F, 0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(10, 26).addBox(-4.0F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(0, 20).addBox(-6.0F, 3.2F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(22, 24).addBox(-1.0F, -0.8F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(16, 24).addBox(-3.0F, -1.8F, -0.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(6, 22).addBox(-3.0F, 1.2F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(14, 26).addBox(-1.0F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(24, 20).addBox(1.0F, 0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(18, 26).addBox(0.0F, 0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(2.0F, -6.2F, -5.4F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition layer1(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(
				-1.0F, -7.0F, -6.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.5F, 0.0F));

		head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 6, 3);
	}
}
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

public class TitanicBoots<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public TitanicBoots(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public TitanicBoots(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(),
				PartPose.offset(-1.9F, 12.0F, 0.0F));

		right_leg.addOrReplaceChild("rboot",
				CubeListBuilder.create().texOffs(0, 27)
						.addBox(-2.0F, -3.7857F, 1.5714F, 4.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(14, 0).addBox(-3.0F, -1.7857F, -3.4286F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(14, 11).addBox(2.0F, -1.7857F, -3.4286F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(28, 0).addBox(-2.0F, -1.7857F, -3.4286F, 4.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(16, 22).addBox(-2.0F, 2.2143F, -2.4286F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
						.texOffs(12, 35).addBox(-3.0F, -2.7857F, -0.4286F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
						.texOffs(36, 8).addBox(2.0F, -2.7857F, -0.4286F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 9.2857F, 0.4286F));

		right_leg.addOrReplaceChild("rcore_holder",
				CubeListBuilder.create().texOffs(44, 0)
						.addBox(2.9286F, -1.5714F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
						.texOffs(50, 0).addBox(-3.0714F, 1.4286F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
						.texOffs(45, 16).addBox(-3.0714F, -1.5714F, 1.0F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(44, 8).addBox(-2.0714F, -2.5714F, 1.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 11).addBox(-3.0714F, -0.5714F, -3.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
						.texOffs(56, 4).addBox(-3.0714F, -1.5714F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
						.texOffs(30, 23).addBox(2.9286F, -0.5714F, -3.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-0.4286F, 8.8214F, 1.5F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(),
				PartPose.offset(1.9F, 12.0F, 0.0F));

		left_leg.addOrReplaceChild("lboot",
				CubeListBuilder.create().texOffs(0, 22)
						.addBox(-2.0F, 2.2143F, -2.4286F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
						.texOffs(10, 27).addBox(-2.0F, -3.7857F, 1.5714F, 4.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(0, 0).addBox(-3.0F, -1.7857F, -3.4286F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(0, 11).addBox(2.0F, -1.7857F, -3.4286F, 1.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(20, 27).addBox(-2.0F, -1.7857F, -3.4286F, 4.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(36, 12).addBox(2.0F, -2.7857F, -0.4286F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
						.texOffs(36, 16).addBox(-3.0F, -2.7857F, -0.4286F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.2F, 9.2857F, 0.4286F));

		left_leg.addOrReplaceChild("lcore_holder",
				CubeListBuilder.create().texOffs(56, 0)
						.addBox(2.0714F, -1.5714F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
						.texOffs(44, 3).addBox(-3.9286F, -1.5714F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
						.texOffs(38, 3).addBox(2.0714F, 1.4286F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
						.texOffs(45, 21).addBox(-3.9286F, -1.5714F, 1.0F, 7.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(44, 10).addBox(-2.9286F, -2.5714F, 1.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(28, 6).addBox(2.0714F, -0.5714F, -3.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
						.texOffs(30, 30).addBox(-3.9286F, -0.5714F, -3.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.6286F, 8.8214F, 1.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition layer1(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 0).addBox(-3.9F, 8.25F, 0.5F,
				1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.9F, 12.0F, 0.0F));

		partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 4).addBox(3.1F, 8.25F, 0.5F,
				1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.9F, 12.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}
}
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

public class TitanicLeggings<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public TitanicLeggings(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public TitanicLeggings(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 1)
						.addBox(-2.0F, 10.0F, -3.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(20, 28).addBox(4.0F, 13.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
						.texOffs(20, 10).addBox(4.0F, 9.0F, -3.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(20, 0).addBox(-5.0F, 9.0F, -3.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
						.texOffs(20, 26).addBox(-4.0F, 9.0F, -3.0F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(34, 2).addBox(-2.0F, 12.0F, -3.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(34, 8).addBox(-4.0F, 10.0F, -3.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(34, 12).addBox(-2.0F, 10.0F, -2.6F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
						.texOffs(34, 4).addBox(2.0F, 10.0F, -3.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(20, 20).addBox(-4.0F, 9.0F, 2.0F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(34, 0).addBox(-2.0F, 14.0F, 2.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(30, 28).addBox(-5.0F, 13.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		partdefinition.addOrReplaceChild("right_leg",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.5F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
						.texOffs(30, 33).addBox(-3.3F, 2.5F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-1.9F, 12.0F, 0.0F));

		partdefinition.addOrReplaceChild("left_leg",
				CubeListBuilder.create().texOffs(0, 18)
						.addBox(-2.3F, -0.5F, -2.5F, 5.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
						.texOffs(20, 33).addBox(2.5F, 2.5F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(1.9F, 12.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public static LayerDefinition layer1(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 10.0F, -3.5F,
				4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 0.0F));

		partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));

		partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}
}
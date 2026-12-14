package star.fourthjose.supernova.models.armor.love;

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

public class LoveBowtie<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public LoveBowtie(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public LoveBowtie(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-2.0F, -12.311F, -4.0204F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		head.addOrReplaceChild("lbottom",
				CubeListBuilder.create().texOffs(13, -1).addBox(-3.0F, -2.0F, -0.5F, 5.0F, 4.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.3806F, -9.2244F, -1.5204F, 0.0F, 0.0F, 0.3927F));

		head.addOrReplaceChild("ltop",
				CubeListBuilder.create().texOffs(13, 14).addBox(-2.5F, -2.5F, -1.5F, 4.0F, 4.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.5855F, -11.4356F, -1.5204F, 0.0F, 0.0F, -0.3927F));

		head.addOrReplaceChild("rbottom",
				CubeListBuilder.create().texOffs(16, 9).addBox(-2.0F, -2.0F, -0.5F, 5.0F, 4.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.5349F, -9.0274F, -1.5204F, 0.0F, 0.0F, -0.3927F));

		head.addOrReplaceChild("rtop",
				CubeListBuilder.create().texOffs(0, 9).addBox(-1.5F, -2.5F, -1.5F, 4.0F, 4.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.7398F, -11.6326F, -1.5204F, 0.0F, 0.0F, 0.3927F));

		head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}
}

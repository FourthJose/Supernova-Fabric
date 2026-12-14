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

public class LoveSkirt<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public LoveSkirt(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public LoveSkirt(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 32).addBox(
				-4.0F, 7.2F, -2.1F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.77F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition fabric = body.addOrReplaceChild("fabric", CubeListBuilder.create(),
				PartPose.offset(0.0692F, 15.5408F, 0.1536F));

		fabric.addOrReplaceChild("piece_13_r1",
				CubeListBuilder.create().texOffs(0, 50).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.5697F, -3.7872F, -2.7598F, -2.068F, -1.0733F, 1.644F));

		fabric.addOrReplaceChild("piece_12_r1",
				CubeListBuilder.create().texOffs(12, 37).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.1614F, -3.4668F, -0.9547F, 3.1083F, -0.9241F, 2.5476F));

		fabric.addOrReplaceChild("piece_11_r1",
				CubeListBuilder.create().texOffs(12, 50).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.2627F, -3.6095F, 1.7057F, 2.5766F, -0.7355F, 2.933F));

		fabric.addOrReplaceChild("piece_10_r1",
				CubeListBuilder.create().texOffs(24, 50).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0542F, -3.855F, 3.2331F, 2.5064F, 0.139F, 2.6161F));

		fabric.addOrReplaceChild("piece_9_r1",
				CubeListBuilder.create().texOffs(36, 50).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.1491F, -4.151F, 3.6311F, 2.2755F, 0.2734F, 2.6774F));

		fabric.addOrReplaceChild("piece_8_r1",
				CubeListBuilder.create().texOffs(0, 37).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.582F, -4.0526F, 3.5486F, 1.9661F, 0.6469F, 2.323F));

		fabric.addOrReplaceChild("piece_7_r1",
				CubeListBuilder.create().texOffs(24, 37).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.8209F, -3.8554F, 3.1601F, 1.6698F, 1.0337F, 2.1775F));

		fabric.addOrReplaceChild("piece_6_r1",
				CubeListBuilder.create().texOffs(24, 25).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 8.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.6604F, -3.7119F, 1.7019F, 0.4458F, 1.1293F, 1.1071F));

		fabric.addOrReplaceChild("piece_5_r1",
				CubeListBuilder.create().texOffs(36, 37).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 8.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7894F, -3.5046F, -0.7313F, -0.055F, 0.487F, 0.683F));

		fabric.addOrReplaceChild("piece_4_r1",
				CubeListBuilder.create().texOffs(48, 37).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.6444F, -3.9479F, -2.577F, -0.3408F, 0.1175F, 0.4576F));

		fabric.addOrReplaceChild("piece_3_r1",
				CubeListBuilder.create().texOffs(48, 50).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.2038F, -3.7195F, -3.6301F, -0.6578F, -0.2273F, 0.4719F));

		fabric.addOrReplaceChild("piece_2_r1",
				CubeListBuilder.create().texOffs(48, 25).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.3437F, -3.8952F, -4.1209F, -0.912F, -0.5598F, 0.639F));

		fabric.addOrReplaceChild("piece_1_r1",
				CubeListBuilder.create().texOffs(36, 25).addBox(-1.5F, -4.5F, -1.5F, 3.0F, 9.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.1601F, -3.8434F, -3.5067F, -1.3745F, -0.9543F, 1.0746F));

		partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));

		partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}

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

public class LoveShirt<T extends HumanoidRenderState> extends CustomArmorModel<T> {
	public LoveShirt(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public LoveShirt(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(16, 32)
						.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.38F))
						.texOffs(45, 36).addBox(-0.2F, 1.1F, -2.25F, 0.0F, 10.0F, 1.0F, new CubeDeformation(0.2F))
						.texOffs(48, 38).addBox(0.0F, 2.3F, -2.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(48, 36).addBox(0.0F, 5.3F, -2.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
						.texOffs(48, 40).addBox(0.0F, 8.3F, -2.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		neck.addOrReplaceChild("back_neck",
				CubeListBuilder.create().texOffs(52, 44).addBox(-2.3F, -0.7F, 1.7F, 5.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, 0.0F, 0.0F, -0.0873F));

		neck.addOrReplaceChild("rfront_neck",
				CubeListBuilder.create().texOffs(52, 42).addBox(0.4F, -0.7F, 0.5F, 4.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.6413F, 0.5143F, -1.9779F, 0.4934F, -1.453F, -0.1231F));

		neck.addOrReplaceChild("lfront_neck",
				CubeListBuilder.create().texOffs(52, 40).addBox(-1.5F, -0.7F, -0.4F, 3.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.6413F, 0.5143F, -1.9779F, 3.0856F, -0.1037F, -2.7684F));

		neck.addOrReplaceChild("rside_neck",
				CubeListBuilder.create().texOffs(52, 38).addBox(0.5F, -0.5F, -1.5F, 4.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4011F, 0.2973F, -2.1697F, 1.6229F, -1.4188F, -1.9342F));

		neck.addOrReplaceChild("lside_neck",
				CubeListBuilder.create().texOffs(52, 36).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4011F, 0.2973F, -2.1697F, 0.1518F, -0.0165F, -0.3132F));

		partdefinition.addOrReplaceChild("right_arm",
				CubeListBuilder.create().texOffs(0, 48)
						.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F))
						.texOffs(16, 48).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.55F)),
				PartPose.offset(-5.0F, 2.0F, 0.0F));

		partdefinition.addOrReplaceChild("left_arm",
				CubeListBuilder.create().texOffs(48, 48)
						.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.5F))
						.texOffs(32, 48).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.55F)),
				PartPose.offset(5.0F, 2.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
}

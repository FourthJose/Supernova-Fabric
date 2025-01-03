package star.fourthjose.supernova.models.armor;

import java.util.function.Function;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.ResourceLocation;

public abstract class CustomArmorModel<T extends HumanoidRenderState> extends HumanoidModel<T> {
	public CustomArmorModel(ModelPart root) {
		this(root, RenderType::entityCutoutNoCull);
	}

	public CustomArmorModel(ModelPart root, Function<ResourceLocation, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		return LayerDefinition.create(null, 0, 0);
	}
}
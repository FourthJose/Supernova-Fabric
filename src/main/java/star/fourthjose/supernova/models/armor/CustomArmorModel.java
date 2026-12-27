package star.fourthjose.supernova.models.armor;

import java.util.function.Function;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public abstract class CustomArmorModel<T extends HumanoidRenderState> extends HumanoidModel<T> {
	public CustomArmorModel(ModelPart root) {
		this(root, RenderTypes::entityCutout);
	}

	public CustomArmorModel(ModelPart root, Function<Identifier, RenderType> renderType) {
		super(root, renderType);
	}

	public static LayerDefinition create(CubeDeformation size) {
		return LayerDefinition.create(null, 0, 0);
	}

	@Override
	public void setupAnim(T state) {
		super.setupAnim(state);
		if (state instanceof ArmorStandRenderState armorStandState) {
			this.head.xRot = Mth.DEG_TO_RAD * armorStandState.headPose.x();
			this.head.yRot = Mth.DEG_TO_RAD * armorStandState.headPose.y();
			this.head.zRot = Mth.DEG_TO_RAD * armorStandState.headPose.z();
			this.body.xRot = Mth.DEG_TO_RAD * armorStandState.bodyPose.x();
			this.body.yRot = Mth.DEG_TO_RAD * armorStandState.bodyPose.y();
			this.body.zRot = Mth.DEG_TO_RAD * armorStandState.bodyPose.z();
			this.leftArm.xRot = Mth.DEG_TO_RAD * armorStandState.leftArmPose.x();
			this.leftArm.yRot = Mth.DEG_TO_RAD * armorStandState.leftArmPose.y();
			this.leftArm.zRot = Mth.DEG_TO_RAD * armorStandState.leftArmPose.z();
			this.rightArm.xRot = Mth.DEG_TO_RAD * armorStandState.rightArmPose.x();
			this.rightArm.yRot = Mth.DEG_TO_RAD * armorStandState.rightArmPose.y();
			this.rightArm.zRot = Mth.DEG_TO_RAD * armorStandState.rightArmPose.z();
			this.leftLeg.xRot = Mth.DEG_TO_RAD * armorStandState.leftLegPose.x();
			this.leftLeg.yRot = Mth.DEG_TO_RAD * armorStandState.leftLegPose.y();
			this.leftLeg.zRot = Mth.DEG_TO_RAD * armorStandState.leftLegPose.z();
			this.rightLeg.xRot = Mth.DEG_TO_RAD * armorStandState.rightLegPose.x();
			this.rightLeg.yRot = Mth.DEG_TO_RAD * armorStandState.rightLegPose.y();
			this.rightLeg.zRot = Mth.DEG_TO_RAD * armorStandState.rightLegPose.z();
		}
	}
}
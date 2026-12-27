package star.fourthjose.supernova.models.armor.gentlecowboy;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import star.fourthjose.supernova.models.armor.CustomArmorModel;

import java.util.function.Function;

public class GentleCowboyHat<T extends HumanoidRenderState> extends CustomArmorModel<T> {
    public GentleCowboyHat(ModelPart root) {
        super(root);
    }

    public GentleCowboyHat(ModelPart root, Function<Identifier, RenderType> renderType) {
        super(root, renderType);
    }

    public static LayerDefinition create(CubeDeformation size) {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(size, 0.0F);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hat2 = head.addOrReplaceChild("hat2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -0.0872F, 0.0038F, 0.0435F));

        PartDefinition base = hat2.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-7.0F, -8.0F, -7.0F, 14.0F, 1.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 37).addBox(-4.0F, -12.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(40, 22).addBox(-4.0F, -13.0F, -4.0F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 24).addBox(-4.0F, -13.0F, 3.0F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 37).addBox(-4.0F, -13.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(40, 15).addBox(3.0F, -13.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 10.0F, 0.0F));

        PartDefinition lead = hat2.addOrReplaceChild("lead", CubeListBuilder.create().texOffs(40, 26)
                        .addBox(-1.0F, -1.75F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 1.75F, 0.0F));

        lead.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 33)
                        .addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-0.75F, -0.5F, 7.0F, 0.1309F, -0.3054F, 0.0F));

        lead.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(40, 30)
                        .addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.25F, -1.0F, 6.5F, 0.2399F, 0.4253F, 0.1006F));

        lead.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 26)
                        .addBox(-5.0F, -0.5F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -1.25F, 0.0F, 0.4555F, -1.4716F, -0.4972F));

        lead.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 15)
                        .addBox(-5.0F, -0.5F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 3.0979F, -0.0436F, -3.1397F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }
}

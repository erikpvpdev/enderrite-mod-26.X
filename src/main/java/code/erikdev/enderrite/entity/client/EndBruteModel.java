package code.erikdev.enderrite.entity.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class EndBruteModel extends EntityModel<EndBruteRenderState> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's construct
    private final ModelPart leg_left;
    private final ModelPart chest;
    private final ModelPart arm_right;
    private final ModelPart arm_left;
    private final ModelPart head_bottom;
    private final ModelPart leg_right;
    private final ModelPart head_top;
    private final KeyframeAnimation runAnimation;
    private final KeyframeAnimation hitAnimation;

    public EndBruteModel(ModelPart root) {
        super(root);
        this.leg_left = root.getChild("leg_left");
        this.chest = root.getChild("chest");
        this.arm_right = root.getChild("arm_right");
        this.arm_left = root.getChild("arm_left");
        this.head_bottom = root.getChild("head_bottom");
        this.leg_right = root.getChild("leg_right");
        this.head_top = root.getChild("head_top");
        this.runAnimation = EndBruteAnimations.run.bake(root);
        this.hitAnimation = EndBruteAnimations.hit.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition leg_left = partdefinition.addOrReplaceChild("leg_left", CubeListBuilder.create().texOffs(48, 36).addBox(-9.0F, -20.0F, -1.0F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition chest = partdefinition.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(0, 0).addBox(-13.0F, -16.0F, -1.0F, 16.0F, 16.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 4.0F, -2.0F));

        PartDefinition arm_right = partdefinition.addOrReplaceChild("arm_right", CubeListBuilder.create().texOffs(0, 22).addBox(0.0F, 0.0F, -3.0F, 6.0F, 32.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -11.0F, 0.0F));

        PartDefinition arm_left = partdefinition.addOrReplaceChild("arm_left", CubeListBuilder.create().texOffs(24, 22).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 32.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.0F, -11.0F, 0.0F));

        PartDefinition head_bottom = partdefinition.addOrReplaceChild("head_bottom", CubeListBuilder.create().texOffs(56, 14).addBox(-8.0F, -36.0F, -7.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition leg_right = partdefinition.addOrReplaceChild("leg_right", CubeListBuilder.create().texOffs(48, 14).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 20.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, 0.0F));

        PartDefinition head_top = partdefinition.addOrReplaceChild("head_top", CubeListBuilder.create().texOffs(44, 0).addBox(-8.0F, -42.0F, -7.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 199, 248);
    }

    @Override
    public void setupAnim(EndBruteRenderState state) {
        this.resetPose();
        this.runAnimation.apply(state.walkAnimationState, state.ageInTicks);
        this.hitAnimation.apply(state.attackAnimationState, state.ageInTicks);
    }
}

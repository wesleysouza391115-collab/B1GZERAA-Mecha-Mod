package com.b1gzeraa.mecha.client;

import com.b1gzeraa.mecha.MechaEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class MechaModel extends EntityModel<MechaEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            new ResourceLocation("b1gzeraa_mecha", "combat_mecha"), "main");
    private final ModelPart root, body, head, rightArm, leftArm, rightLeg, leftLeg;

    public MechaModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        head = body.getChild("head");
        rightArm = body.getChild("right_arm");
        leftArm = body.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-7, -13, -4, 14, 16, 8)
                        .texOffs(0, 25).addBox(-8, -11, -4.5F, 16, 5, 9)
                        .texOffs(50, 0).addBox(-4, -10, -5, 8, 9, 1),
                PartPose.offset(0, 9, 0));
        body.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 32).addBox(-4, -8, -4, 8, 8, 8)
                        .texOffs(32, 32).addBox(-3, -5, -4.6F, 6, 2, 1)
                        .texOffs(46, 42).addBox(-5, -3, -3, 10, 2, 6),
                PartPose.offset(0, -13, 0));
        body.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(0, 48).addBox(-5, -2, -4, 7, 13, 8)
                        .texOffs(30, 48).addBox(-5.5F, -4, -4.5F, 8, 6, 9),
                PartPose.offset(-7, -10, 0));
        body.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(0, 48).mirror().addBox(-2, -2, -4, 7, 13, 8).mirror(false)
                        .texOffs(30, 48).mirror().addBox(-2.5F, -4, -4.5F, 8, 6, 9).mirror(false),
                PartPose.offset(7, -10, 0));
        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(54, 0).addBox(-3.5F, 0, -4, 7, 15, 8)
                        .texOffs(54, 24).addBox(-4, 10, -5, 8, 5, 10),
                PartPose.offset(-4, 9, 0));
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(54, 0).mirror().addBox(-3.5F, 0, -4, 7, 15, 8).mirror(false)
                        .texOffs(54, 24).mirror().addBox(-4, 10, -5, 8, 5, 10).mirror(false),
                PartPose.offset(4, 9, 0));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(MechaEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * Mth.DEG_TO_RAD * 0.35F;
        head.xRot = headPitch * Mth.DEG_TO_RAD * 0.35F;
        rightArm.xRot = Mth.cos(limbSwing * 0.6662F) * 0.45F * limbSwingAmount;
        leftArm.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 0.45F * limbSwingAmount;
        rightLeg.xRot = Mth.cos(limbSwing * 0.6662F + Mth.PI) * 0.65F * limbSwingAmount;
        leftLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 0.65F * limbSwingAmount;
    }

    @Override
    public void renderToBuffer(com.mojang.blaze3d.vertex.PoseStack poseStack,
            com.mojang.blaze3d.vertex.VertexConsumer buffer, int packedLight,
            int packedOverlay, float red, float green, float blue, float alpha) {
        root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}

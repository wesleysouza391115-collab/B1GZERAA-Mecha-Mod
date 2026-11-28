package com.b1gzeraa.mecha.client;

import com.b1gzeraa.mecha.MechaMod;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Renders the B1GZERAA armor attached to the animated vanilla player model parts.
 * Each armor section inherits the matching body-part rotation, so arms and legs
 * follow the player's movement instead of remaining in a rigid vertical pose.
 */
@Mod.EventBusSubscriber(modid = MechaMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MechaRenderEvents {
    private static final ResourceLocation ARMOR_TEXTURE =
            new ResourceLocation(MechaMod.MOD_ID, "textures/entity/mecha_armor.png");

    private MechaRenderEvents() {}

    @SubscribeEvent
    public static void renderPlayer(RenderPlayerEvent.Post event) {
        if (!MechaClientState.isActive(event.getEntity().getUUID())) return;

        PlayerModel<?> model = event.getRenderer().getModel();
        PoseStack poseStack = event.getPoseStack();
        VertexConsumer buffer = event.getMultiBufferSource()
                .getBuffer(RenderType.entityCutoutNoCull(ARMOR_TEXTURE));
        int light = event.getPackedLight();

        // Head armor and red front visor follow head rotation.
        renderPart(poseStack, model.head, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -4.45F, -8.45F, -4.45F, 4.45F, 0.35F, 4.45F, 185, 185, 185);
            cube(out, pose, packedLight, -2.8F, -5.5F, -4.62F, 2.8F, -3.1F, -4.35F, 255, 35, 35);
        });

        // Chest, back and reactor are attached to the torso.
        renderPart(poseStack, model.body, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -4.55F, -0.35F, -2.75F, 4.55F, 12.25F, 2.75F, 155, 155, 155);
            cube(out, pose, packedLight, -3.3F, 1.0F, -2.98F, 3.3F, 8.7F, -2.78F, 205, 205, 205);
            cube(out, pose, packedLight, -0.65F, 2.0F, -3.12F, 0.65F, 7.2F, -2.96F, 255, 30, 30);
            cube(out, pose, packedLight, -3.2F, 9.0F, -2.95F, 3.2F, 11.7F, -2.75F, 190, 35, 35);
        });

        // Shoulder guards and arm plates inherit arm swing and rotation.
        renderPart(poseStack, model.rightArm, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -3.5F, -2.5F, -2.9F, 1.5F, 3.2F, 2.9F, 175, 175, 175);
            cube(out, pose, packedLight, -3.35F, 3.0F, -2.55F, 1.35F, 9.8F, 2.55F, 145, 145, 145);
            cube(out, pose, packedLight, -3.5F, 7.0F, -2.75F, 1.5F, 9.5F, -2.55F, 200, 35, 35);
        });
        renderPart(poseStack, model.leftArm, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -1.5F, -2.5F, -2.9F, 3.5F, 3.2F, 2.9F, 175, 175, 175);
            cube(out, pose, packedLight, -1.35F, 3.0F, -2.55F, 3.35F, 9.8F, 2.55F, 145, 145, 145);
            cube(out, pose, packedLight, -1.5F, 7.0F, -2.75F, 3.5F, 9.5F, -2.55F, 200, 35, 35);
        });

        // Thigh and shin armor follow leg animation independently.
        renderPart(poseStack, model.rightLeg, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -2.25F, 0.0F, -2.35F, 2.25F, 6.5F, 2.35F, 165, 165, 165);
            cube(out, pose, packedLight, -2.15F, 6.0F, -2.5F, 2.15F, 12.0F, 2.5F, 145, 145, 145);
            cube(out, pose, packedLight, -2.3F, 7.0F, -2.72F, 2.3F, 8.0F, -2.48F, 220, 35, 35);
        });
        renderPart(poseStack, model.leftLeg, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -2.25F, 0.0F, -2.35F, 2.25F, 6.5F, 2.35F, 165, 165, 165);
            cube(out, pose, packedLight, -2.15F, 6.0F, -2.5F, 2.15F, 12.0F, 2.5F, 145, 145, 145);
            cube(out, pose, packedLight, -2.3F, 7.0F, -2.72F, 2.3F, 8.0F, -2.48F, 220, 35, 35);
        });
    }

    private static void renderPart(PoseStack stack, ModelPart part, VertexConsumer buffer, int light, PartRenderer renderer) {
        stack.pushPose();
        part.translateAndRotate(stack);
        renderer.render(buffer, stack.last(), light);
        stack.popPose();
    }

    @FunctionalInterface
    private interface PartRenderer {
        void render(VertexConsumer buffer, PoseStack.Pose pose, int light);
    }

    private static void cube(VertexConsumer out, PoseStack.Pose pose, int light,
                             float x1, float y1, float z1, float x2, float y2, float z2,
                             int red, int green, int blue) {
        face(out, pose, light, red, green, blue, 0, 0, -1,
                x1,y1,z1, x2,y1,z1, x2,y2,z1, x1,y2,z1);
        face(out, pose, light, red, green, blue, 0, 0, 1,
                x2,y1,z2, x1,y1,z2, x1,y2,z2, x2,y2,z2);
        face(out, pose, light, red, green, blue, -1, 0, 0,
                x1,y1,z2, x1,y1,z1, x1,y2,z1, x1,y2,z2);
        face(out, pose, light, red, green, blue, 1, 0, 0,
                x2,y1,z1, x2,y1,z2, x2,y2,z2, x2,y2,z1);
        face(out, pose, light, red, green, blue, 0, -1, 0,
                x1,y1,z2, x2,y1,z2, x2,y1,z1, x1,y1,z1);
        face(out, pose, light, red, green, blue, 0, 1, 0,
                x1,y2,z1, x2,y2,z1, x2,y2,z2, x1,y2,z2);
    }

    private static void face(VertexConsumer out, PoseStack.Pose pose, int light,
                             int red, int green, int blue, float nx, float ny, float nz,
                             float ax, float ay, float az, float bx, float by, float bz,
                             float cx, float cy, float cz, float dx, float dy, float dz) {
        vertex(out, pose, light, red, green, blue, nx, ny, nz, ax, ay, az, 0, 0);
        vertex(out, pose, light, red, green, blue, nx, ny, nz, bx, by, bz, 1, 0);
        vertex(out, pose, light, red, green, blue, nx, ny, nz, cx, cy, cz, 1, 1);
        vertex(out, pose, light, red, green, blue, nx, ny, nz, dx, dy, dz, 0, 1);
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, int light,
                               int red, int green, int blue, float nx, float ny, float nz,
                               float x, float y, float z, float u, float v) {
        out.vertex(pose.pose(), x / 16.0F, y / 16.0F, z / 16.0F)
                .color(red, green, blue, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(pose.normal(), nx, ny, nz)
                .endVertex();
    }
}

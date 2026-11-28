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

/** Large black-and-red combat mecha, attached to the player's animated body parts. */
@Mod.EventBusSubscriber(modid = MechaMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MechaRenderEvents {
    private static final ResourceLocation MECHA_TEXTURE =
            new ResourceLocation(MechaMod.MOD_ID, "textures/entity/mecha_armor.png");
    private static final float MECHA_SCALE = 1.55F;

    private MechaRenderEvents() {}

    @SubscribeEvent
    public static void beforePlayerRender(RenderPlayerEvent.Pre event) {
        if (MechaClientState.isActive(event.getEntity().getUUID())) {
            event.getRenderer().getModel().setAllVisible(false);
        }
    }

    @SubscribeEvent
    public static void renderPlayer(RenderPlayerEvent.Post event) {
        if (!MechaClientState.isActive(event.getEntity().getUUID())) return;

        PlayerModel<?> model = event.getRenderer().getModel();
        VertexConsumer buffer = event.getMultiBufferSource()
                .getBuffer(RenderType.entityCutoutNoCull(MECHA_TEXTURE));
        int light = event.getPackedLight();

        // Head and red optical visor follow the player's head rotation.
        renderPart(event.getPoseStack(), model.head, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -4.8F, -9.0F, -4.8F, 4.8F, 1.0F, 4.8F, 34, 37, 43);
            cube(out, pose, packedLight, -3.2F, -5.8F, -5.15F, 3.2F, -3.0F, -4.85F, 245, 25, 35);
            cube(out, pose, packedLight, -5.2F, -7.0F, -3.8F, -4.5F, -1.0F, 3.8F, 68, 71, 78);
            cube(out, pose, packedLight, 4.5F, -7.0F, -3.8F, 5.2F, -1.0F, 3.8F, 68, 71, 78);
        });

        // Broad chest, reactor core and rear power unit follow torso rotation.
        renderPart(event.getPoseStack(), model.body, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -5.4F, -1.0F, -3.6F, 5.4F, 12.5F, 3.6F, 37, 40, 47);
            cube(out, pose, packedLight, -4.3F, 0.0F, -4.0F, 4.3F, 9.5F, -3.65F, 66, 69, 76);
            cube(out, pose, packedLight, -1.1F, 1.8F, -4.25F, 1.1F, 8.0F, -4.0F, 245, 25, 35);
            cube(out, pose, packedLight, -3.5F, 9.3F, -3.9F, 3.5F, 12.0F, -3.6F, 180, 25, 34);
            cube(out, pose, packedLight, -4.2F, 1.0F, 3.5F, 4.2F, 9.5F, 6.5F, 24, 27, 33);
            cube(out, pose, packedLight, -3.3F, 2.0F, 6.5F, -1.7F, 7.5F, 7.2F, 165, 25, 34);
            cube(out, pose, packedLight, 1.7F, 2.0F, 6.5F, 3.3F, 7.5F, 7.2F, 165, 25, 34);
        });

        // Oversized shoulder blocks, upper arms and forearm armor articulate with the arms.
        renderPart(event.getPoseStack(), model.rightArm, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -4.2F, -3.0F, -3.4F, 2.0F, 3.5F, 3.4F, 70, 73, 80);
            cube(out, pose, packedLight, -3.8F, 2.8F, -3.0F, 1.8F, 7.5F, 3.0F, 43, 46, 53);
            cube(out, pose, packedLight, -3.8F, 7.0F, -3.2F, 1.8F, 10.5F, 3.2F, 57, 60, 67);
            cube(out, pose, packedLight, -4.0F, 8.0F, -3.35F, 2.0F, 10.0F, -3.05F, 205, 25, 35);
        });
        renderPart(event.getPoseStack(), model.leftArm, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -2.0F, -3.0F, -3.4F, 4.2F, 3.5F, 3.4F, 70, 73, 80);
            cube(out, pose, packedLight, -1.8F, 2.8F, -3.0F, 3.8F, 7.5F, 3.0F, 43, 46, 53);
            cube(out, pose, packedLight, -1.8F, 7.0F, -3.2F, 3.8F, 10.5F, 3.2F, 57, 60, 67);
            cube(out, pose, packedLight, -2.0F, 8.0F, -3.35F, 4.0F, 10.0F, -3.05F, 205, 25, 35);
        });

        // Thigh plates and lower legs remain independently animated.
        renderPart(event.getPoseStack(), model.rightLeg, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -2.8F, -0.5F, -2.8F, 2.8F, 6.5F, 2.8F, 57, 60, 67);
            cube(out, pose, packedLight, -2.7F, 5.5F, -3.0F, 2.7F, 12.0F, 3.0F, 38, 41, 48);
            cube(out, pose, packedLight, -2.8F, 7.0F, -3.2F, 2.8F, 8.0F, -3.0F, 210, 25, 35);
        });
        renderPart(event.getPoseStack(), model.leftLeg, buffer, light, (out, pose, packedLight) -> {
            cube(out, pose, packedLight, -2.8F, -0.5F, -2.8F, 2.8F, 6.5F, 2.8F, 57, 60, 67);
            cube(out, pose, packedLight, -2.7F, 5.5F, -3.0F, 2.7F, 12.0F, 3.0F, 38, 41, 48);
            cube(out, pose, packedLight, -2.8F, 7.0F, -3.2F, 2.8F, 8.0F, -3.0F, 210, 25, 35);
        });

        // Restore vanilla model visibility for subsequent render passes.
        model.setAllVisible(true);
    }

    private static void renderPart(PoseStack stack, ModelPart part, VertexConsumer buffer, int light, PartRenderer renderer) {
        stack.pushPose();
        part.translateAndRotate(stack);
        // Enlarge each articulated section around its own joint to form a taller, heavier robot.
        stack.scale(MECHA_SCALE, MECHA_SCALE, MECHA_SCALE);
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

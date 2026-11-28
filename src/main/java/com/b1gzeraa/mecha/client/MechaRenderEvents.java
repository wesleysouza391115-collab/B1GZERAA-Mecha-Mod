package com.b1gzeraa.mecha.client;

import com.b1gzeraa.mecha.MechaMod;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * First in-game visual pass of the B1GZERAA military mecha.
 * The armor is rendered as 3D plates over the player model.
 */
@Mod.EventBusSubscriber(modid = MechaMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MechaRenderEvents {
    private static final ResourceLocation ARMOR_TEXTURE =
            new ResourceLocation("b1gzeraa_mecha", "textures/entity/mecha_armor.png");

    private MechaRenderEvents() {}

    @SubscribeEvent
    public static void renderPlayer(RenderPlayerEvent.Post event) {
        if (!MechaClientState.isActive(event.getEntity().getUUID())) return;

        PoseStack poseStack = event.getPoseStack();
        poseStack.pushPose();
        // Convert vanilla model coordinates (head at negative Y, feet at +24) to world space.
        poseStack.translate(0.0D, 1.5D, 0.0D);
        poseStack.scale(-1.0F, -1.0F, 1.0F);

        VertexConsumer buffer = event.getMultiBufferSource()
                .getBuffer(RenderType.entityCutoutNoCull(ARMOR_TEXTURE));
        PoseStack.Pose pose = poseStack.last();
        int light = event.getPackedLight();

        // Helmet and glowing red visor.
        cube(buffer, pose, light, -4.2F, -8.5F, -4.2F, 4.2F, -0.2F, 4.2F, 190, 190, 190);
        cube(buffer, pose, light, -2.7F, -5.6F, -4.35F, 2.7F, -3.2F, -4.1F, 255, 35, 35);
        cube(buffer, pose, light, -4.7F, -1.0F, -3.8F, 4.7F, 10.5F, 3.8F, 175, 175, 175);

        // Heavy chest armor, central red insignia and reactor strip.
        cube(buffer, pose, light, -4.6F, 1.0F, -4.15F, 4.6F, 8.5F, -3.65F, 205, 205, 205);
        cube(buffer, pose, light, -0.65F, 2.0F, -4.28F, 0.65F, 7.2F, -4.12F, 255, 30, 30);
        cube(buffer, pose, light, -3.4F, 9.0F, -3.5F, 3.4F, 12.0F, 3.5F, 150, 150, 150);

        // Shoulder guards and armored arms.
        cube(buffer, pose, light, -8.0F, 0.0F, -3.8F, -4.2F, 4.7F, 3.8F, 185, 185, 185);
        cube(buffer, pose, light, 4.2F, 0.0F, -3.8F, 8.0F, 4.7F, 3.8F, 185, 185, 185);
        cube(buffer, pose, light, -8.0F, 4.0F, -3.2F, -5.0F, 11.5F, 3.2F, 145, 145, 145);
        cube(buffer, pose, light, 5.0F, 4.0F, -3.2F, 8.0F, 11.5F, 3.2F, 145, 145, 145);
        cube(buffer, pose, light, -8.2F, 8.0F, -3.5F, -4.8F, 12.5F, 3.5F, 190, 35, 35);
        cube(buffer, pose, light, 4.8F, 8.0F, -3.5F, 8.2F, 12.5F, 3.5F, 190, 35, 35);

        // Hip, thigh and shin plates.
        cube(buffer, pose, light, -4.0F, 11.5F, -3.6F, 4.0F, 14.5F, 3.6F, 165, 165, 165);
        cube(buffer, pose, light, -3.8F, 14.0F, -3.5F, -0.3F, 21.5F, 3.5F, 175, 175, 175);
        cube(buffer, pose, light, 0.3F, 14.0F, -3.5F, 3.8F, 21.5F, 3.5F, 175, 175, 175);
        cube(buffer, pose, light, -3.9F, 18.0F, -3.8F, -0.2F, 19.0F, -3.55F, 220, 35, 35);
        cube(buffer, pose, light, 0.2F, 18.0F, -3.8F, 3.9F, 19.0F, -3.55F, 220, 35, 35);
        cube(buffer, pose, light, -4.0F, 21.0F, -4.2F, -0.2F, 24.0F, 4.2F, 150, 150, 150);
        cube(buffer, pose, light, 0.2F, 21.0F, -4.2F, 4.0F, 24.0F, 4.2F, 150, 150, 150);

        poseStack.popPose();
    }

    private static void cube(VertexConsumer out, PoseStack.Pose pose, int light,
                             float x1, float y1, float z1, float x2, float y2, float z2,
                             int red, int green, int blue) {
        // Front (-Z), back (+Z), left (-X), right (+X), top (-Y), bottom (+Y).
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

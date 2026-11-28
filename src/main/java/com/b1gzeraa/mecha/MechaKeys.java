package com.b1gzeraa.mecha;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.glfw.GLFW;\nimport com.b1gzeraa.mecha.client.MechaClientState;\nimport net.minecraft.client.Minecraft;

@Mod.EventBusSubscriber(modid = MechaMod.MOD_ID, value = Dist.CLIENT)
public final class MechaKeys {
    public static KeyMapping TRANSFORM;
    public static KeyMapping CANNON;
    public static KeyMapping MISSILE;
    private MechaKeys() {}

    public static void register(net.minecraftforge.eventbus.api.IEventBus modBus) {
        modBus.addListener(MechaKeys::registerKeys);
        MinecraftForge.EVENT_BUS.addListener(MechaKeys::clientTick);
    }

    private static void registerKeys(RegisterKeyMappingsEvent event) {
        TRANSFORM = new KeyMapping("key.b1gzeraa_mecha.transform", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.b1gzeraa_mecha");
        CANNON = new KeyMapping("key.b1gzeraa_mecha.cannon", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, "key.categories.b1gzeraa_mecha");
        MISSILE = new KeyMapping("key.b1gzeraa_mecha.missile", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, "key.categories.b1gzeraa_mecha");
        event.register(TRANSFORM); event.register(CANNON); event.register(MISSILE);
    }


    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (TRANSFORM != null && TRANSFORM.consumeClick()) {\n            if (Minecraft.getInstance().player != null) MechaClientState.toggle(Minecraft.getInstance().player.getUUID());\n            MechaNetwork.sendAction((byte) 0);\n        }
        if (CANNON != null && CANNON.consumeClick()) MechaNetwork.sendAction((byte) 1);
        if (MISSILE != null && MISSILE.consumeClick()) MechaNetwork.sendAction((byte) 2);
    }
}

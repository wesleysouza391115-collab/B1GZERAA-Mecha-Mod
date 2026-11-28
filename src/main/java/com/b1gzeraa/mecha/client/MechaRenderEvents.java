package com.b1gzeraa.mecha.client;

import com.b1gzeraa.mecha.MechaEntity;
import com.b1gzeraa.mecha.MechaMod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MechaMod.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MechaRenderEvents {
    private MechaRenderEvents() {}

    @SubscribeEvent
    public static void beforePlayerRender(RenderPlayerEvent.Pre event) {
        if (event.getEntity().getVehicle() instanceof MechaEntity) {
            event.getRenderer().getModel().setAllVisible(false);
        }
    }

    @SubscribeEvent
    public static void afterPlayerRender(RenderPlayerEvent.Post event) {
        event.getRenderer().getModel().setAllVisible(true);
    }
}

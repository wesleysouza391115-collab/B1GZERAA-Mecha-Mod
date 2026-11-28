package com.b1gzeraa.mecha;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MechaMod.MOD_ID)
public class MechaMod {
    public static final String MOD_ID = "b1gzeraa_mecha";

    public MechaMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        MechaEntities.register(modBus);
        MechaNetwork.register();
        MechaKeys.register(modBus);
    }
}

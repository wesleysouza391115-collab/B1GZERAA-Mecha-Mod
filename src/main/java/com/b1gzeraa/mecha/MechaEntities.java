package com.b1gzeraa.mecha;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class MechaEntities {
    private static final DeferredRegister<EntityType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MechaMod.MOD_ID);

    public static final RegistryObject<EntityType<MechaEntity>> MECHA =
            TYPES.register("combat_mecha", () -> EntityType.Builder
                    .of(MechaEntity::new, MobCategory.MISC)
                    .sized(1.65F, 2.5F)
                    .clientTrackingRange(12)
                    .updateInterval(2)
                    .build("combat_mecha"));

    private MechaEntities() {}

    public static void register(IEventBus modBus) {
        TYPES.register(modBus);
        modBus.addListener(MechaEntities::registerAttributes);
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(MECHA.get(), MechaEntity.createAttributes().build());
    }
}

package com.b1gzeraa.mecha.client;

import com.b1gzeraa.mecha.MechaEntity;
import com.b1gzeraa.mecha.MechaMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MechaRenderer extends MobRenderer<MechaEntity, MechaModel> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(MechaMod.MOD_ID, "textures/entity/mecha_armor.png");

    public MechaRenderer(EntityRendererProvider.Context context) {
        super(context, new MechaModel(context.bakeLayer(MechaModel.LAYER)), 1.15F);
    }

    @Override
    public ResourceLocation getTextureLocation(MechaEntity entity) {
        return TEXTURE;
    }
}

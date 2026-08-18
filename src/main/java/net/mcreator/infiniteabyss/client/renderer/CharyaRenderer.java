package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.ModelCharya;
import net.mcreator.infiniteabyss.entity.CharyaEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class CharyaRenderer
extends MobRenderer<CharyaEntity, ModelCharya<CharyaEntity>> {
    public CharyaRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelCharya(context.bakeLayer(ModelCharya.LAYER_LOCATION)), 1.0f);
    }
    public ResourceLocation getTextureLocation(CharyaEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/charya.png");
    }
}

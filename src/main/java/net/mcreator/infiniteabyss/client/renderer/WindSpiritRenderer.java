package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.ModelIcy_Wind;
import net.mcreator.infiniteabyss.entity.WindSpiritEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class WindSpiritRenderer
extends MobRenderer<WindSpiritEntity, ModelIcy_Wind<WindSpiritEntity>> {
    public WindSpiritRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelIcy_Wind(context.bakeLayer(ModelIcy_Wind.LAYER_LOCATION)), 0.0f);
    }
    public ResourceLocation getTextureLocation(WindSpiritEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/wind.png");
    }
}

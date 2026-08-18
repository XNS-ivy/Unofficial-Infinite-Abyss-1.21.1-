package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.Modelspiked_horror;
import net.mcreator.infiniteabyss.entity.SpikedHorrorEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class SpikedHorrorRenderer
extends MobRenderer<SpikedHorrorEntity, Modelspiked_horror<SpikedHorrorEntity>> {
    public SpikedHorrorRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelspiked_horror(context.bakeLayer(Modelspiked_horror.LAYER_LOCATION)), 2.0f);
    }
    public ResourceLocation getTextureLocation(SpikedHorrorEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/spiked_horror.png");
    }
}

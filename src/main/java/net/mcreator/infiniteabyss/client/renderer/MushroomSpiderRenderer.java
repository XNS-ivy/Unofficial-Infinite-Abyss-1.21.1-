package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.entity.MushroomSpiderEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class MushroomSpiderRenderer
extends MobRenderer<MushroomSpiderEntity, SpiderModel<MushroomSpiderEntity>> {
    public MushroomSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, new SpiderModel(context.bakeLayer(ModelLayers.SPIDER)), 0.5f);
    }
    public ResourceLocation getTextureLocation(MushroomSpiderEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/shroom_spider.png");
    }
}

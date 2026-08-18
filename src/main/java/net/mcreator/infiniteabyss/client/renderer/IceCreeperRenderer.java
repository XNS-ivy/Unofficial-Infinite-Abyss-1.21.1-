package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.entity.IceCreeperEntity;
import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class IceCreeperRenderer
extends MobRenderer<IceCreeperEntity, CreeperModel<IceCreeperEntity>> {
    public IceCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new CreeperModel(context.bakeLayer(ModelLayers.CREEPER)), 0.5f);
    }
    public ResourceLocation getTextureLocation(IceCreeperEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/ice_creeper.png");
    }
}

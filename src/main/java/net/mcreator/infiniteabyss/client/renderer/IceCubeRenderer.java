package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.entity.IceCubeEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.GhastModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class IceCubeRenderer
extends MobRenderer<IceCubeEntity, GhastModel<IceCubeEntity>> {
    public IceCubeRenderer(EntityRendererProvider.Context context) {
        super(context, new GhastModel(context.bakeLayer(ModelLayers.GHAST)), 0.5f);
    }
    public ResourceLocation getTextureLocation(IceCubeEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/ice_cube.png");
    }
}

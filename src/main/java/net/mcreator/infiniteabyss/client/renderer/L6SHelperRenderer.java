package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.entity.L6SHelperEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.GhastModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class L6SHelperRenderer
extends MobRenderer<L6SHelperEntity, GhastModel<L6SHelperEntity>> {
    public L6SHelperRenderer(EntityRendererProvider.Context context) {
        super(context, new GhastModel(context.bakeLayer(ModelLayers.GHAST)), 0.5f);
    }
    public ResourceLocation getTextureLocation(L6SHelperEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/crystal_construct.png");
    }
}

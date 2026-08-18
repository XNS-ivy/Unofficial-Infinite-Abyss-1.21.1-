package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.entity.L2SHelperEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.GhastModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class L2SHelperRenderer
extends MobRenderer<L2SHelperEntity, GhastModel<L2SHelperEntity>> {
    public L2SHelperRenderer(EntityRendererProvider.Context context) {
        super(context, new GhastModel(context.bakeLayer(ModelLayers.GHAST)), 0.5f);
    }
    public ResourceLocation getTextureLocation(L2SHelperEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/crystal_construct.png");
    }
}

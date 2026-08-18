package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.Modelpuffball;
import net.mcreator.infiniteabyss.entity.PuffballEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class PuffballRenderer
extends MobRenderer<PuffballEntity, Modelpuffball<PuffballEntity>> {
    public PuffballRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelpuffball(context.bakeLayer(Modelpuffball.LAYER_LOCATION)), 3.0f);
    }
    public ResourceLocation getTextureLocation(PuffballEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/puffball.png");
    }
}

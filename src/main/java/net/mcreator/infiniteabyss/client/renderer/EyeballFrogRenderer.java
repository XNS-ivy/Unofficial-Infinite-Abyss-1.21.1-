package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.Modeleyeball_frog;
import net.mcreator.infiniteabyss.entity.EyeballFrogEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class EyeballFrogRenderer
extends MobRenderer<EyeballFrogEntity, Modeleyeball_frog<EyeballFrogEntity>> {
    public EyeballFrogRenderer(EntityRendererProvider.Context context) {
        super(context, new Modeleyeball_frog(context.bakeLayer(Modeleyeball_frog.LAYER_LOCATION)), 0.5f);
    }
    public ResourceLocation getTextureLocation(EyeballFrogEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/eyeball_frog.png");
    }
}

package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.Modelgiant_eyeball_frog;
import net.mcreator.infiniteabyss.entity.GiantEyeballFrogEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class GiantEyeballFrogRenderer
extends MobRenderer<GiantEyeballFrogEntity, Modelgiant_eyeball_frog<GiantEyeballFrogEntity>> {
    public GiantEyeballFrogRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelgiant_eyeball_frog(context.bakeLayer(Modelgiant_eyeball_frog.LAYER_LOCATION)), 2.0f);
    }
    public ResourceLocation getTextureLocation(GiantEyeballFrogEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/giant_eyeball_frog.png");
    }
}

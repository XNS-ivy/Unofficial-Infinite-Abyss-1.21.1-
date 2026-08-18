package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.Modelfish;
import net.mcreator.infiniteabyss.entity.ChomperEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class ChomperRenderer
extends MobRenderer<ChomperEntity, Modelfish<ChomperEntity>> {
    public ChomperRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelfish(context.bakeLayer(Modelfish.LAYER_LOCATION)), 1.0f);
    }
    public ResourceLocation getTextureLocation(ChomperEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/monster_fish.png");
    }
}

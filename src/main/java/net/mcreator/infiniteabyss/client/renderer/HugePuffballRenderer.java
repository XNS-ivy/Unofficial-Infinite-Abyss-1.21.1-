package net.mcreator.infiniteabyss.client.renderer;

import net.mcreator.infiniteabyss.client.model.Modelpuffball_huge;
import net.mcreator.infiniteabyss.entity.HugePuffballEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public class HugePuffballRenderer
extends MobRenderer<HugePuffballEntity, Modelpuffball_huge<HugePuffballEntity>> {
    public HugePuffballRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelpuffball_huge(context.bakeLayer(Modelpuffball_huge.LAYER_LOCATION)), 7.0f);
    }
    public ResourceLocation getTextureLocation(HugePuffballEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/puffball.png");
    }
}

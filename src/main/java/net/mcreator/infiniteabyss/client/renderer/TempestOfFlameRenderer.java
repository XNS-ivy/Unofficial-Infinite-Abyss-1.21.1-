package net.mcreator.infiniteabyss.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mcreator.infiniteabyss.client.model.Modelmassive_vortex2;
import net.mcreator.infiniteabyss.entity.TempestOfFlameEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
public class TempestOfFlameRenderer
extends MobRenderer<TempestOfFlameEntity, Modelmassive_vortex2<TempestOfFlameEntity>> {
    public TempestOfFlameRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelmassive_vortex2(context.bakeLayer(Modelmassive_vortex2.LAYER_LOCATION)), 0.0f);
        this.addLayer((RenderLayer)new RenderLayer<TempestOfFlameEntity, Modelmassive_vortex2<TempestOfFlameEntity>>((RenderLayerParent)this){
            final ResourceLocation LAYER_TEXTURE;
            {
                this.LAYER_TEXTURE = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/cursed_vortex.png");
            }
            public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, TempestOfFlameEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
                VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.eyes((ResourceLocation)this.LAYER_TEXTURE));
                ((Modelmassive_vortex2)this.getParentModel()).renderToBuffer(poseStack, vertexConsumer, 0xF00000, net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, -1);
            }
        });
    }
    public ResourceLocation getTextureLocation(TempestOfFlameEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/invis.png");
    }
}

package net.mcreator.infiniteabyss.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mcreator.infiniteabyss.client.model.ModelShadowEyes;
import net.mcreator.infiniteabyss.entity.ShadowEyesEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
public class ShadowEyesRenderer
extends MobRenderer<ShadowEyesEntity, ModelShadowEyes<ShadowEyesEntity>> {
    public ShadowEyesRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelShadowEyes(context.bakeLayer(ModelShadowEyes.LAYER_LOCATION)), 3.0f);
        this.addLayer((RenderLayer)new RenderLayer<ShadowEyesEntity, ModelShadowEyes<ShadowEyesEntity>>((RenderLayerParent)this){
            final ResourceLocation LAYER_TEXTURE;
            {
                this.LAYER_TEXTURE = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/unknown_horror.png");
            }
            public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, ShadowEyesEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
                VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.eyes((ResourceLocation)this.LAYER_TEXTURE));
                ((ModelShadowEyes)this.getParentModel()).renderToBuffer(poseStack, vertexConsumer, 0xF00000, net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, -1);
            }
        });
    }
    public ResourceLocation getTextureLocation(ShadowEyesEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/unknown_horror.png");
    }
}

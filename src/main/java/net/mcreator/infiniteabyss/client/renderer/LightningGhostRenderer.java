package net.mcreator.infiniteabyss.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mcreator.infiniteabyss.client.model.Modellightning_ghost2;
import net.mcreator.infiniteabyss.entity.LightningGhostEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
public class LightningGhostRenderer
extends MobRenderer<LightningGhostEntity, Modellightning_ghost2<LightningGhostEntity>> {
    public LightningGhostRenderer(EntityRendererProvider.Context context) {
        super(context, new Modellightning_ghost2(context.bakeLayer(Modellightning_ghost2.LAYER_LOCATION)), 0.0f);
        this.addLayer((RenderLayer)new RenderLayer<LightningGhostEntity, Modellightning_ghost2<LightningGhostEntity>>((RenderLayerParent)this){
            final ResourceLocation LAYER_TEXTURE;
            {
                this.LAYER_TEXTURE = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/lightning_ghost.png");
            }
            public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, LightningGhostEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
                VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.eyes((ResourceLocation)this.LAYER_TEXTURE));
                ((Modellightning_ghost2)this.getParentModel()).renderToBuffer(poseStack, vertexConsumer, 0xF00000, net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, -1);
            }
        });
    }
    public ResourceLocation getTextureLocation(LightningGhostEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/invis.png");
    }
}

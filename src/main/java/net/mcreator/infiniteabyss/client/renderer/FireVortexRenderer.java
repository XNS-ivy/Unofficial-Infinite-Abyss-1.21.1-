package net.mcreator.infiniteabyss.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mcreator.infiniteabyss.client.model.Modelhuge_ghost2;
import net.mcreator.infiniteabyss.entity.FireVortexEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
public class FireVortexRenderer
extends MobRenderer<FireVortexEntity, Modelhuge_ghost2<FireVortexEntity>> {
    public FireVortexRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelhuge_ghost2(context.bakeLayer(Modelhuge_ghost2.LAYER_LOCATION)), 4.2f);
        this.addLayer((RenderLayer)new RenderLayer<FireVortexEntity, Modelhuge_ghost2<FireVortexEntity>>((RenderLayerParent)this){
            final ResourceLocation LAYER_TEXTURE;
            {
                this.LAYER_TEXTURE = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/fire_ghost.png");
            }
            public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, FireVortexEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
                VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.eyes((ResourceLocation)this.LAYER_TEXTURE));
                ((Modelhuge_ghost2)this.getParentModel()).renderToBuffer(poseStack, vertexConsumer, 0xF00000, net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, -1);
            }
        });
    }
    public ResourceLocation getTextureLocation(FireVortexEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/invis.png");
    }
}

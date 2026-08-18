package net.mcreator.infiniteabyss.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mcreator.infiniteabyss.client.model.ModelWorkAlready;
import net.mcreator.infiniteabyss.entity.CrystalConstructEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
public class CrystalConstructRenderer
extends MobRenderer<CrystalConstructEntity, ModelWorkAlready<CrystalConstructEntity>> {
    public CrystalConstructRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelWorkAlready(context.bakeLayer(ModelWorkAlready.LAYER_LOCATION)), 1.5f);
        this.addLayer((RenderLayer)new RenderLayer<CrystalConstructEntity, ModelWorkAlready<CrystalConstructEntity>>((RenderLayerParent)this){
            final ResourceLocation LAYER_TEXTURE;
            {
                this.LAYER_TEXTURE = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/crystal_construct.png");
            }
            public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, CrystalConstructEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
                VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.eyes((ResourceLocation)this.LAYER_TEXTURE));
                ((ModelWorkAlready)this.getParentModel()).renderToBuffer(poseStack, vertexConsumer, 0xF00000, net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, -1);
            }
        });
    }
    public ResourceLocation getTextureLocation(CrystalConstructEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/crystal_construct.png");
    }
}

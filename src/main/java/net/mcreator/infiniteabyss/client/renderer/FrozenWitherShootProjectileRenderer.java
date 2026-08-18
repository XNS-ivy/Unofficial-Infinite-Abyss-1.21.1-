package net.mcreator.infiniteabyss.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.mcreator.infiniteabyss.client.model.Modelfrozen_wither_skull;
import net.mcreator.infiniteabyss.entity.FrozenWitherShootProjectileEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class FrozenWitherShootProjectileRenderer extends EntityRenderer<FrozenWitherShootProjectileEntity> {
    private static final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("infinite_abyss", "textures/entities/ice_wither.png");
    private final Modelfrozen_wither_skull model;

    public FrozenWitherShootProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new Modelfrozen_wither_skull(context.bakeLayer(Modelfrozen_wither_skull.LAYER_LOCATION));
    }

    @Override
    public void render(FrozenWitherShootProjectileEntity entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
        VertexConsumer vb = bufferIn.getBuffer(RenderType.entityCutoutNoCull(this.getTextureLocation(entityIn)));
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entityIn.yRotO, entityIn.getYRot()) - 90.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90.0f + Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot())));
        this.model.renderToBuffer(poseStack, vb, packedLightIn, OverlayTexture.NO_OVERLAY, -1);
        poseStack.popPose();
        super.render(entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
    }

    @Override
    public ResourceLocation getTextureLocation(FrozenWitherShootProjectileEntity entity) {
        return texture;
    }
}

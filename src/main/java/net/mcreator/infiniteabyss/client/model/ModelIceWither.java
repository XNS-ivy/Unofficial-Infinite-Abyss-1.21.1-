package net.mcreator.infiniteabyss.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
public class ModelIceWither<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "model_ice_wither"), "main");
    public final ModelPart body1;
    public final ModelPart body2;
    public final ModelPart body3;
    public final ModelPart head1;
    public final ModelPart head2;
    public final ModelPart head3;
    public final ModelPart body4;
    public final ModelPart body5;
    public ModelIceWither(ModelPart root) {
        this.body1 = root.getChild("body1");
        this.body2 = root.getChild("body2");
        this.body3 = root.getChild("body3");
        this.head1 = root.getChild("head1");
        this.head2 = root.getChild("head2");
        this.head3 = root.getChild("head3");
        this.body4 = root.getChild("body4");
        this.body5 = root.getChild("body5");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body1 = partdefinition.addOrReplaceChild("body1", CubeListBuilder.create().texOffs(0, 32).addBox(-21.0f, -16.2f, -1.0f, 40.0f, 6.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition body2 = partdefinition.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 44).addBox(-7.0f, -17.1f, -0.5f, 6.0f, 20.0f, 6.0f, new CubeDeformation(0.0f)).texOffs(48, 44).addBox(-15.0f, -14.1f, 0.5f, 22.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 44).addBox(-15.0f, -9.1f, 0.5f, 22.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 44).addBox(-15.0f, -4.1f, 0.5f, 22.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)), PartPose.offset((float)3.0f, (float)6.9f, (float)-0.5f));
        PartDefinition body3 = partdefinition.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(24, 44).addBox(-7.0f, -7.1f, -0.5f, 6.0f, 12.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offset((float)3.0f, (float)16.9f, (float)-0.5f));
        PartDefinition head1 = partdefinition.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0f, -16.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(7.0f, -20.0f, -10.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(0, 0).mirror().addBox(-9.0f, -20.0f, -10.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-2.0f, (float)-16.0f, (float)0.0f));
        PartDefinition head2 = partdefinition.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-6.0f, -15.0f, -9.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(6.0f, -15.0f, -9.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(64, 0).addBox(-4.0f, -11.0f, -7.0f, 12.0f, 12.0f, 12.0f, new CubeDeformation(0.0f)), PartPose.offset((float)17.0f, (float)-13.0f, (float)-1.0f));
        PartDefinition head3 = partdefinition.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-12.0f, -15.0f, -9.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(0.0f, -15.0f, -9.0f, 4.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(64, 0).addBox(-10.0f, -11.0f, -7.0f, 12.0f, 12.0f, 12.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-17.0f, (float)-13.0f, (float)-1.0f));
        PartDefinition body4 = partdefinition.addOrReplaceChild("body4", CubeListBuilder.create().texOffs(48, 44).addBox(21.0f, -31.2f, 0.0f, 11.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 44).addBox(21.0f, -26.2f, 0.0f, 11.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 44).addBox(21.0f, -21.2f, 0.0f, 11.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-11.0f, (float)24.0f, (float)9.0f, (float)0.0f, (float)0.4363f, (float)0.0f));
        PartDefinition body5 = partdefinition.addOrReplaceChild("body5", CubeListBuilder.create().texOffs(48, 44).mirror().addBox(21.0f, -31.2f, 0.0f, 11.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 44).mirror().addBox(21.0f, -26.2f, 0.0f, 11.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 44).mirror().addBox(21.0f, -21.2f, 0.0f, 11.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-39.0f, (float)24.0f, (float)-13.0f, (float)0.0f, (float)-0.4363f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)512, (int)512);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.body1.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.body2.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.body3.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.head1.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.head2.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.head3.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.body4.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.body5.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.head1.yRot = netHeadYaw / 57.295776f;
        this.head1.xRot = headPitch / 57.295776f;
        this.head2.yRot = netHeadYaw / 57.295776f;
        this.head2.xRot = headPitch / 57.295776f;
        this.head3.yRot = netHeadYaw / 57.295776f;
        this.head3.xRot = headPitch / 57.295776f;
    }
}

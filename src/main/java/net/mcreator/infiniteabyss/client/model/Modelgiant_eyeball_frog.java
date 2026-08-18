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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
public class Modelgiant_eyeball_frog<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "modelgiant_eyeball_frog"), "main");
    public final ModelPart head;
    public final ModelPart eyes;
    public final ModelPart tongue;
    public final ModelPart body;
    public final ModelPart croaking_body;
    public final ModelPart left_arm;
    public final ModelPart right_arm;
    public final ModelPart left_leg;
    public final ModelPart right_leg;
    public Modelgiant_eyeball_frog(ModelPart root) {
        this.head = root.getChild("head");
        this.eyes = root.getChild("eyes");
        this.tongue = root.getChild("tongue");
        this.body = root.getChild("body");
        this.croaking_body = root.getChild("croaking_body");
        this.left_arm = root.getChild("left_arm");
        this.right_arm = root.getChild("right_arm");
        this.left_leg = root.getChild("left_leg");
        this.right_leg = root.getChild("right_leg");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(23, 13).addBox(-14.0f, -12.0f, -28.0f, 28.0f, 0.0f, 36.0f, new CubeDeformation(0.0f)).texOffs(0, 52).addBox(-14.0f, -16.0f, -28.0f, 28.0f, 12.0f, 36.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)16.0f, (float)6.0f));
        PartDefinition eyes = partdefinition.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(0, 0).addBox(-13.0f, -24.0f, -28.0f, 12.0f, 8.0f, 12.0f, new CubeDeformation(0.0f)).texOffs(0, 5).addBox(3.0f, -24.0f, -28.0f, 12.0f, 8.0f, 12.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-1.0f, (float)16.0f, (float)10.0f));
        PartDefinition tongue = partdefinition.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(17, 13).addBox(-8.0f, -6.2f, -24.4f, 16.0f, 0.0f, 28.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)17.8f, (float)10.0f));
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(12, 4).addBox(-14.0f, -12.0f, -30.0f, 28.0f, 12.0f, 36.0f, new CubeDeformation(0.0f)).texOffs(23, 22).addBox(-14.0f, -8.0f, -30.0f, 28.0f, 0.0f, 36.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)20.0f, (float)8.0f));
        PartDefinition croaking_body = partdefinition.addOrReplaceChild("croaking_body", CubeListBuilder.create().texOffs(52, 10).addBox(-14.3f, -6.7f, -19.3f, 28.0f, 8.0f, 12.0f, new CubeDeformation(-0.1f)), PartPose.offset((float)0.0f, (float)18.0f, (float)-2.0f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 128).addBox(4.0f, -6.0f, -15.0f, 8.0f, 12.0f, 12.0f, new CubeDeformation(0.0f)).texOffs(72, 160).addBox(-8.0f, 5.96f, -31.0f, 32.0f, 0.0f, 32.0f, new CubeDeformation(0.0f)), PartPose.offset((float)8.0f, (float)18.0f, (float)-5.0f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 152).addBox(-12.0f, -6.0f, -15.0f, 8.0f, 12.0f, 12.0f, new CubeDeformation(0.0f)).texOffs(8, 160).addBox(-24.0f, 5.96f, -31.0f, 32.0f, 0.0f, 32.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-8.0f, (float)18.0f, (float)-5.0f));
        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(56, 100).addBox(3.0f, -6.0f, -6.0f, 12.0f, 12.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(8, 128).addBox(-1.0f, 5.96f, -14.0f, 32.0f, 0.0f, 32.0f, new CubeDeformation(0.0f)), PartPose.offset((float)7.0f, (float)18.0f, (float)8.0f));
        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 100).addBox(-15.0f, -6.0f, -6.0f, 12.0f, 12.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(72, 128).addBox(-31.0f, 5.96f, -14.0f, 32.0f, 0.0f, 32.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-7.0f, (float)18.0f, (float)8.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)192, (int)192);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.eyes.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.tongue.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.croaking_body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.right_arm.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.left_leg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.left_arm.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.right_leg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
    }
}

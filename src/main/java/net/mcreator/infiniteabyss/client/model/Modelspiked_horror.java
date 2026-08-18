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
public class Modelspiked_horror<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "modelspiked_horror"), "main");
    public final ModelPart bone;
    public Modelspiked_horror(ModelPart root) {
        this.bone = root.getChild("bone");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 88).addBox(-16.0f, -8.0f, -16.0f, 32.0f, 8.0f, 32.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-12.0f, -16.0f, -12.0f, 24.0f, 8.0f, 24.0f, new CubeDeformation(0.0f)).texOffs(0, 45).addBox(-8.0f, -24.0f, -8.0f, 16.0f, 8.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)7.0f, (float)-22.0f, (float)9.0f, (float)-0.2597f, (float)0.0338f, (float)0.1265f));
        PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-1.0f, (float)-22.0f, (float)-7.0f, (float)0.1745f, (float)0.0f, (float)0.0f));
        PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.0f, (float)-22.0f, (float)4.0f, (float)-0.0433f, (float)-0.0057f, (float)-0.1308f));
        PartDefinition bone5 = bone.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)12.0f, (float)-16.0f, (float)4.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition bone6 = bone.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)12.0f, (float)-14.0f, (float)-11.0f, (float)0.3383f, (float)-0.1596f, (float)0.3222f));
        PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)4.0f, (float)-14.0f, (float)-11.0f, (float)0.3054f, (float)0.0f, (float)0.0f));
        PartDefinition bone8 = bone.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-10.0f, (float)-14.0f, (float)-11.0f, (float)0.4272f, (float)0.0916f, (float)-0.1983f));
        PartDefinition bone9 = bone.addOrReplaceChild("bone9", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-8.0f, (float)-17.0f, (float)-1.0f, (float)0.0f, (float)0.0f, (float)-0.48f));
        PartDefinition bone10 = bone.addOrReplaceChild("bone10", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-15.0f, (float)-7.0f, (float)8.0f, (float)0.0f, (float)0.0f, (float)-0.2618f));
        PartDefinition bone11 = bone.addOrReplaceChild("bone11", CubeListBuilder.create().texOffs(0, 11).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 8.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(78, 6).addBox(-1.5f, -12.0f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(0.0f)).texOffs(95, 7).addBox(-1.0f, -20.0f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).texOffs(108, 7).addBox(-0.5f, -28.0f, -0.5f, 1.0f, 8.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-3.0f, (float)-7.0f, (float)15.0f, (float)-0.4363f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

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
public class Modelhuge_ghost2<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "modelhuge_ghost_2"), "main");
    public final ModelPart spinright;
    public Modelhuge_ghost2(ModelPart root) {
        this.spinright = root.getChild("spinright");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition spinright = partdefinition.addOrReplaceChild("spinright", CubeListBuilder.create().texOffs(-128, 128).addBox(-64.0f, 27.6667f, -64.0f, 128.0f, -2.0f, 128.0f, new CubeDeformation(1.0f)).texOffs(-128, 128).addBox(-64.0f, -15.3333f, -64.0f, 128.0f, 44.0f, 128.0f, new CubeDeformation(-22.0f)).texOffs(96, 0).addBox(-19.0f, 6.6667f, -20.0f, 40.0f, 37.0f, 40.0f, new CubeDeformation(-13.0f)).texOffs(96, 0).addBox(-19.0f, -4.3333f, -20.0f, 40.0f, 37.0f, 40.0f, new CubeDeformation(-13.0f)).texOffs(96, 0).addBox(-19.0f, -15.3333f, -20.0f, 40.0f, 37.0f, 40.0f, new CubeDeformation(-13.0f)), PartPose.offset((float)0.0f, (float)-3.6667f, (float)0.0f));
        PartDefinition bone = spinright.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(-128, 128).addBox(-70.0f, -24.0f, -58.0f, 128.0f, 20.0f, 128.0f, new CubeDeformation(-10.0f)), PartPose.offsetAndRotation((float)8.0f, (float)30.6667f, (float)-1.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone2 = spinright.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(-128, 128).addBox(-64.0f, -71.0f, -64.0f, 128.0f, 76.0f, 128.0f, new CubeDeformation(-38.0f)), PartPose.offsetAndRotation((float)0.0f, (float)30.6667f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone3 = spinright.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(96, 0).addBox(-20.0f, -9.5f, -20.0f, 40.0f, 37.0f, 40.0f, new CubeDeformation(-10.0f)).texOffs(96, 0).addBox(-20.0f, -10.5f, -20.0f, 40.0f, 24.0f, 40.0f, new CubeDeformation(-4.0f)).texOffs(96, 0).addBox(-20.0f, -5.5f, -20.0f, 40.0f, 20.0f, 40.0f, new CubeDeformation(1.0f)).texOffs(96, 0).addBox(-20.0f, -26.5f, -20.0f, 40.0f, 37.0f, 40.0f, new CubeDeformation(-10.0f)), PartPose.offsetAndRotation((float)1.0f, (float)14.1667f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(96, 0).addBox(-19.0f, 6.0f, -20.0f, 40.0f, 20.0f, 40.0f, new CubeDeformation(1.0f)), PartPose.offsetAndRotation((float)-1.0f, (float)-15.5f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)256, (int)256);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.spinright.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.spinright.yRot = ageInTicks;
    }
}

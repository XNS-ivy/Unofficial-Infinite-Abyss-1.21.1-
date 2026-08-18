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
public class Modelmassive_vortex2<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "modelmassive_vortex_2"), "main");
    public final ModelPart spinright;
    public Modelmassive_vortex2(ModelPart root) {
        this.spinright = root.getChild("spinright");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition spinright = partdefinition.addOrReplaceChild("spinright", CubeListBuilder.create().texOffs(-512, 518).addBox(-256.0f, 107.6667f, -256.0f, 512.0f, -2.0f, 512.0f, new CubeDeformation(1.0f)).texOffs(-512, 512).addBox(-256.0f, 20.6667f, -256.0f, 512.0f, 108.0f, 512.0f, new CubeDeformation(-54.0f)).texOffs(-512, 512).addBox(-256.0f, -99.3333f, -256.0f, 512.0f, 288.0f, 512.0f, new CubeDeformation(-144.0f)).texOffs(1160, 259).addBox(-64.0f, 32.6667f, -64.0f, 128.0f, 76.0f, 128.0f, new CubeDeformation(-13.0f)).texOffs(1128, 227).addBox(-80.0f, 46.6667f, -80.0f, 160.0f, 62.0f, 160.0f, new CubeDeformation(-13.0f)).texOffs(1092, 191).addBox(-98.0f, 61.6667f, -98.0f, 196.0f, 44.0f, 196.0f, new CubeDeformation(-13.0f)).texOffs(1060, 159).addBox(-114.0f, 78.6667f, -114.0f, 228.0f, 38.0f, 228.0f, new CubeDeformation(-13.0f)), PartPose.offset((float)0.0f, (float)-83.6667f, (float)0.0f));
        PartDefinition bone = spinright.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(-512, 512).addBox(-280.0f, 2.0f, -232.0f, 512.0f, 98.0f, 512.0f, new CubeDeformation(-49.0f)).texOffs(-512, 512).addBox(-280.0f, -86.0f, -232.0f, 512.0f, 210.0f, 512.0f, new CubeDeformation(-105.0f)), PartPose.offsetAndRotation((float)31.0f, (float)39.6667f, (float)5.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone2 = spinright.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)39.6667f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone5 = spinright.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(1060, 159).addBox(-114.0f, 84.0f, -114.0f, 228.0f, 38.0f, 228.0f, new CubeDeformation(-13.0f)).texOffs(1092, 191).addBox(-98.0f, 67.0f, -98.0f, 196.0f, 44.0f, 196.0f, new CubeDeformation(-13.0f)).texOffs(1128, 227).addBox(-80.0f, 52.0f, -80.0f, 160.0f, 62.0f, 160.0f, new CubeDeformation(-13.0f)).texOffs(1160, 259).addBox(-64.0f, 38.0f, -64.0f, 128.0f, 76.0f, 128.0f, new CubeDeformation(-13.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-5.3333f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone3 = spinright.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation((float)4.0f, (float)-26.3333f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation((float)-4.0f, (float)-62.0f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)2048, (int)2048);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.spinright.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.spinright.yRot = ageInTicks;
    }
}

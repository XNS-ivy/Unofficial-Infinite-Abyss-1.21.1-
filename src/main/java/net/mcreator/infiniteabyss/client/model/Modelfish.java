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
public class Modelfish<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "modelfish"), "main");
    public final ModelPart bone;
    public Modelfish(ModelPart root) {
        this.bone = root.getChild("bone");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0f, -7.2857f, -9.0f, 16.0f, 16.0f, 18.0f, new CubeDeformation(0.0f)).texOffs(48, 24).addBox(0.0f, -13.2857f, -5.0f, 0.0f, 6.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(36, 48).addBox(-8.0f, -2.2857f, -13.0f, 16.0f, 10.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(0, 48).addBox(-5.0f, -4.2857f, 9.0f, 10.0f, 12.0f, 8.0f, new CubeDeformation(0.0f)).texOffs(50, 0).addBox(-3.0f, -2.2857f, 17.0f, 6.0f, 8.0f, 6.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-1.0f, -1.2857f, 23.0f, 2.0f, 6.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(36, 52).addBox(0.0f, -6.2857f, 25.0f, 0.0f, 16.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)15.2857f, (float)-3.0f));
        PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(0, 34).addBox(-4.0f, -1.0f, -6.0f, 18.0f, 2.0f, 12.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)8.0f, (float)-2.2857f, (float)1.0f, (float)0.0f, (float)-0.3491f, (float)0.6109f));
        PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-4.0f, -1.0f, -7.0f, 18.0f, 2.0f, 12.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-15.0f, (float)2.7143f, (float)5.0f, (float)0.0f, (float)0.3491f, (float)-0.6109f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.bone.yRot = netHeadYaw / 57.295776f;
        this.bone.xRot = headPitch / 57.295776f;
    }
}

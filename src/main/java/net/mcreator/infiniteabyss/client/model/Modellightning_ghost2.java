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
public class Modellightning_ghost2<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "modellightning_ghost_2"), "main");
    public final ModelPart spinright;
    public Modellightning_ghost2(ModelPart root) {
        this.spinright = root.getChild("spinright");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition spinright = partdefinition.addOrReplaceChild("spinright", CubeListBuilder.create().texOffs(-32, 32).addBox(-16.0f, -4.0f, -16.0f, 32.0f, 4.0f, 32.0f, new CubeDeformation(-2.0f)).texOffs(-32, 32).addBox(-16.0f, -18.0f, -16.0f, 32.0f, 12.0f, 32.0f, new CubeDeformation(-6.0f)).texOffs(-32, 32).addBox(-16.0f, 8.0f, -16.0f, 32.0f, -2.0f, 32.0f, new CubeDeformation(1.0f)).texOffs(24, 0).addBox(-5.0f, -12.0f, -5.0f, 10.0f, 19.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)16.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)64);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.spinright.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.spinright.yRot = ageInTicks;
    }
}

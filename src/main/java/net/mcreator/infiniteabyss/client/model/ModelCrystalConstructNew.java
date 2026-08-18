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
public class ModelCrystalConstructNew<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "model_crystal_construct_new"), "main");
    public final ModelPart spinny1;
    public final ModelPart spinny2;
    public final ModelPart notspinny;
    public ModelCrystalConstructNew(ModelPart root) {
        this.spinny1 = root.getChild("spinny1");
        this.spinny2 = root.getChild("spinny2");
        this.notspinny = root.getChild("notspinny");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition spinny1 = partdefinition.addOrReplaceChild("spinny1", CubeListBuilder.create().texOffs(0, 96).addBox(-32.0f, -16.0f, 6.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 64).addBox(15.0f, -16.0f, 6.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 32).addBox(-32.0f, -16.0f, -22.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(0, 64).addBox(15.0f, -16.0f, -22.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 96).addBox(-8.0f, -16.0f, 16.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(0, 32).addBox(-8.0f, -16.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition spinny2 = partdefinition.addOrReplaceChild("spinny2", CubeListBuilder.create().texOffs(0, 96).addBox(-32.0f, -16.0f, 6.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 64).addBox(15.0f, -16.0f, 6.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 32).addBox(-32.0f, -16.0f, -22.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(0, 64).addBox(15.0f, -16.0f, -22.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 96).addBox(-8.0f, -16.0f, 16.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(0, 32).addBox(-8.0f, -16.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)2.0f, (float)0.0f, (float)0.0f, (float)1.5708f, (float)0.0f));
        PartDefinition notspinny = partdefinition.addOrReplaceChild("notspinny", CubeListBuilder.create().texOffs(64, 0).addBox(-8.0f, 5.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 0).addBox(-8.0f, -11.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)2.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.spinny1.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.spinny2.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.notspinny.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.spinny1.yRot = ageInTicks / 20.0f;
        this.spinny2.yRot = ageInTicks / 20.0f;
    }
}

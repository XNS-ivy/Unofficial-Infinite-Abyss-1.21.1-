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
public class ModelWorkAlready<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "model_work_already"), "main");
    public final ModelPart notspinny;
    public final ModelPart spin;
    public final ModelPart spin2;
    public ModelWorkAlready(ModelPart root) {
        this.notspinny = root.getChild("notspinny");
        this.spin = root.getChild("spin");
        this.spin2 = root.getChild("spin2");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition notspinny = partdefinition.addOrReplaceChild("notspinny", CubeListBuilder.create().texOffs(64, 0).addBox(-8.0f, 5.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(64, 0).addBox(-8.0f, -11.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)2.0f, (float)0.0f));
        PartDefinition spin = partdefinition.addOrReplaceChild("spin", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition spinny6 = spin.addOrReplaceChild("spinny6", CubeListBuilder.create().texOffs(0, 64).addBox(-8.0f, -6.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-10.0f, (float)0.0f, (float)0.0f, (float)1.0472f, (float)0.0f));
        PartDefinition spinny5 = spin.addOrReplaceChild("spinny5", CubeListBuilder.create().texOffs(64, 64).addBox(-8.0f, -6.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-10.0f, (float)0.0f, (float)0.0f, (float)2.0944f, (float)0.0f));
        PartDefinition spinny4 = spin.addOrReplaceChild("spinny4", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)-10.0f, (float)0.0f, (float)0.0f, (float)-2.7053f, (float)0.0f));
        PartDefinition cube_r1 = spinny4.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(64, 96).addBox(-8.0f, -14.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)8.0f, (float)0.0f, (float)0.0f, (float)-0.4363f, (float)0.0f));
        PartDefinition spinny3 = spin.addOrReplaceChild("spinny3", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)-9.0f, (float)0.0f, (float)0.0f, (float)-1.8326f, (float)0.0f));
        PartDefinition cube_r2 = spinny3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 96).addBox(-8.0f, -15.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)8.0f, (float)0.0f, (float)0.0f, (float)-0.2618f, (float)0.0f));
        PartDefinition spinny2 = spin.addOrReplaceChild("spinny2", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)-8.0f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition cube_r3 = spinny2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(64, 32).addBox(-8.0f, -16.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)8.0f, (float)0.0f, (float)0.0f, (float)-0.2618f, (float)0.0f));
        PartDefinition spinny1 = spin.addOrReplaceChild("spinny1", CubeListBuilder.create().texOffs(0, 32).addBox(-8.0f, -8.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-8.0f, (float)0.0f));
        PartDefinition spin2 = partdefinition.addOrReplaceChild("spin2", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)6.0f, (float)0.0f));
        PartDefinition spinny7 = spin2.addOrReplaceChild("spinny7", CubeListBuilder.create().texOffs(0, 64).addBox(-8.0f, -6.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-10.0f, (float)0.0f, (float)0.0f, (float)0.5672f, (float)0.0f));
        PartDefinition spinny8 = spin2.addOrReplaceChild("spinny8", CubeListBuilder.create().texOffs(64, 64).addBox(-8.0f, -6.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-10.0f, (float)0.0f, (float)0.0f, (float)1.5708f, (float)0.0f));
        PartDefinition spinny9 = spin2.addOrReplaceChild("spinny9", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)-10.0f, (float)0.0f, (float)0.0f, (float)3.0543f, (float)0.0f));
        PartDefinition cube_r4 = spinny9.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(64, 96).addBox(-8.0f, -14.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)8.0f, (float)0.0f, (float)0.0f, (float)-0.4363f, (float)0.0f));
        PartDefinition spinny10 = spin2.addOrReplaceChild("spinny10", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)-9.0f, (float)0.0f, (float)0.0f, (float)-2.3562f, (float)0.0f));
        PartDefinition cube_r5 = spinny10.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 96).addBox(-8.0f, -15.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)8.0f, (float)0.0f, (float)0.0f, (float)-0.2618f, (float)0.0f));
        PartDefinition spinny11 = spin2.addOrReplaceChild("spinny11", CubeListBuilder.create(), PartPose.offsetAndRotation((float)0.0f, (float)-8.0f, (float)0.0f, (float)0.0f, (float)-1.309f, (float)0.0f));
        PartDefinition cube_r6 = spinny11.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(64, 32).addBox(-8.0f, -16.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)8.0f, (float)0.0f, (float)0.0f, (float)-0.2618f, (float)0.0f));
        PartDefinition spinny12 = spin2.addOrReplaceChild("spinny12", CubeListBuilder.create().texOffs(0, 32).addBox(-8.0f, -8.0f, -32.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-8.0f, (float)0.0f, (float)0.0f, (float)-0.5236f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.notspinny.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.spin.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.spin2.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.spin.yRot = ageInTicks / 20.0f;
        this.spin2.yRot = ageInTicks / 20.0f;
    }
}

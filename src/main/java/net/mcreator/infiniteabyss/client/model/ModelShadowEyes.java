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
public class ModelShadowEyes<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "model_shadow_eyes"), "main");
    public final ModelPart body;
    public ModelShadowEyes(ModelPart root) {
        this.body = root.getChild("body");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-32.0f, -32.0f, -32.0f, 64.0f, 64.0f, 64.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-8.0f, (float)0.0f));
        PartDefinition tentacle1 = body.addOrReplaceChild("tentacle1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, 60.0f, -4.0f, 8.0f, 32.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-14.8f, (float)-32.0f, (float)-20.0f));
        PartDefinition tentacle3 = body.addOrReplaceChild("tentacle3", CubeListBuilder.create().texOffs(0, 0).addBox(-24.0f, 60.0f, -4.0f, 8.0f, 52.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)25.2f, (float)-32.0f, (float)-20.0f));
        PartDefinition tentacle5 = body.addOrReplaceChild("tentacle5", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, 60.0f, -4.0f, 8.0f, 44.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-5.2f, (float)-32.0f, (float)0.0f));
        PartDefinition tentacle4 = body.addOrReplaceChild("tentacle4", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, 60.0f, -4.0f, 8.0f, 44.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-25.2f, (float)-32.0f, (float)0.0f));
        PartDefinition tentacle2 = body.addOrReplaceChild("tentacle2", CubeListBuilder.create().texOffs(0, 0).addBox(16.0f, 60.0f, -4.0f, 8.0f, 36.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)5.2f, (float)-32.0f, (float)-20.0f));
        PartDefinition tentacle9 = body.addOrReplaceChild("tentacle9", CubeListBuilder.create().texOffs(0, 0).addBox(-24.0f, 60.0f, -4.0f, 8.0f, 36.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)25.2f, (float)-32.0f, (float)20.0f));
        PartDefinition tentacle8 = body.addOrReplaceChild("tentacle8", CubeListBuilder.create().texOffs(0, 0).addBox(16.0f, 60.0f, -4.0f, 8.0f, 48.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)5.2f, (float)-32.0f, (float)20.0f));
        PartDefinition tentacle7 = body.addOrReplaceChild("tentacle7", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, 60.0f, -4.0f, 8.0f, 48.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-14.8f, (float)-32.0f, (float)20.0f));
        PartDefinition tentacle6 = body.addOrReplaceChild("tentacle6", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, 60.0f, -4.0f, 8.0f, 40.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)14.8f, (float)-32.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)256, (int)128);
    }
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

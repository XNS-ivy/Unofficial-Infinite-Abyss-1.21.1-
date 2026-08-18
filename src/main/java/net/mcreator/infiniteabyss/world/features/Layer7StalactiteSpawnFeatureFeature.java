package net.mcreator.infiniteabyss.world.features;

import net.mcreator.infiniteabyss.procedures.Layer7StalactiteSpawnAdditionalGenerationConditionProcedure;
import net.mcreator.infiniteabyss.world.features.StructureFeature;
import net.mcreator.infiniteabyss.world.features.configurations.StructureFeatureConfiguration;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
public class Layer7StalactiteSpawnFeatureFeature
extends StructureFeature {
    public Layer7StalactiteSpawnFeatureFeature() {
        super(StructureFeatureConfiguration.CODEC);
    }
    @Override
    public boolean place(FeaturePlaceContext<StructureFeatureConfiguration> context) {
        int z;
        int y;
        int x;
        WorldGenLevel world = context.level();
        if (!Layer7StalactiteSpawnAdditionalGenerationConditionProcedure.execute((LevelAccessor)world, x = context.origin().getX(), y = context.origin().getY(), z = context.origin().getZ())) {
            return false;
        }
        return super.place(context);
    }
}

package net.mcreator.infiniteabyss.world.features;

import net.mcreator.infiniteabyss.procedures.BlueCyrstalsDownSpawnConditionProcedure;
import net.mcreator.infiniteabyss.world.features.StructureFeature;
import net.mcreator.infiniteabyss.world.features.configurations.StructureFeatureConfiguration;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
public class L6S2FeatureFeature
extends StructureFeature {
    public L6S2FeatureFeature() {
        super(StructureFeatureConfiguration.CODEC);
    }
    @Override
    public boolean place(FeaturePlaceContext<StructureFeatureConfiguration> context) {
        int z;
        int y;
        int x;
        WorldGenLevel world = context.level();
        if (!BlueCyrstalsDownSpawnConditionProcedure.execute((LevelAccessor)world, x = context.origin().getX(), y = context.origin().getY(), z = context.origin().getZ())) {
            return false;
        }
        return super.place(context);
    }
}

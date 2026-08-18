package net.mcreator.infiniteabyss.world.features;

import net.mcreator.infiniteabyss.procedures.PrisHouseConditionProcedure;
import net.mcreator.infiniteabyss.world.features.StructureFeature;
import net.mcreator.infiniteabyss.world.features.configurations.StructureFeatureConfiguration;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
public class PrismarineHouse1FeatureFeature
extends StructureFeature {
    public PrismarineHouse1FeatureFeature() {
        super(StructureFeatureConfiguration.CODEC);
    }
    @Override
    public boolean place(FeaturePlaceContext<StructureFeatureConfiguration> context) {
        int z;
        int y;
        int x;
        WorldGenLevel world = context.level();
        if (!PrisHouseConditionProcedure.execute((LevelAccessor)world, x = context.origin().getX(), y = context.origin().getY(), z = context.origin().getZ())) {
            return false;
        }
        return super.place(context);
    }
}

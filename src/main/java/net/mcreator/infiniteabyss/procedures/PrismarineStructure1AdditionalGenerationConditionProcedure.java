package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
public class PrismarineStructure1AdditionalGenerationConditionProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return !world.isEmptyBlock(BlockPos.containing((double)x, (double)(y + 7.0), (double)z)) && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).isAir();
    }
}

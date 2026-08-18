package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
public class ShroomConditionProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return world.isEmptyBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).isAir();
    }
}

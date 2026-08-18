package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
public class CastleConditionProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return world.isEmptyBlock(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).isAir() && world.getBlockState(BlockPos.containing((double)(x + 12.0), (double)(y - 2.0), (double)(z + 12.0))).isAir() && world.getBlockState(BlockPos.containing((double)(x + 12.0), (double)(y - 2.0), (double)z)).isAir() && world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 12.0))).isAir() && world.isEmptyBlock(BlockPos.containing((double)x, (double)(y + 10.0), (double)z));
    }
}

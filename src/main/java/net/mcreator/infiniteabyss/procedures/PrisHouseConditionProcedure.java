package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
public class PrisHouseConditionProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return world.isEmptyBlock(BlockPos.containing((double)(x + 4.0), (double)(y + 2.0), (double)(z + 8.0))) && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).isAir() && world.getBlockState(BlockPos.containing((double)(x + 7.0), (double)(y - 2.0), (double)(z + 7.0))).isAir() && world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)z)).isAir() && world.isEmptyBlock(BlockPos.containing((double)(x + 4.0), (double)(y + 3.0), (double)(z + 8.0)));
    }
}

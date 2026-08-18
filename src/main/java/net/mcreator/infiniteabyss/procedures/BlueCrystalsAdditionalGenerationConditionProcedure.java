package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
public class BlueCrystalsAdditionalGenerationConditionProcedure {
    public static boolean execute(LevelAccessor world, double x, double y, double z) {
        return !world.getBlockState(BlockPos.containing((double)x, (double)(y + 1.0), (double)z)).isAir() && world.getBlockState(BlockPos.containing((double)x, (double)(y - 1.0), (double)z)).isAir() && world.getBlockState(BlockPos.containing((double)(x + 5.0), (double)(y - 2.0), (double)(z + 5.0))).isAir() && world.getBlockState(BlockPos.containing((double)(x + 5.0), (double)(y - 2.0), (double)z)).isAir() && world.getBlockState(BlockPos.containing((double)x, (double)(y - 2.0), (double)(z + 5.0))).isAir() && world.getBlockState(BlockPos.containing((double)(x - 2.0), (double)y, (double)z)).getBlock() != Blocks.AIR;
    }
}

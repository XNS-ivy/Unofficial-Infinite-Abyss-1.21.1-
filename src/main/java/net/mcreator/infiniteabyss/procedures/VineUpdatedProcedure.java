package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.mcreator.infiniteabyss.block.MyceliumVineBlock;
import net.mcreator.infiniteabyss.block.MyceliumVineBottomBlock;
import net.mcreator.infiniteabyss.block.StrangeStemBlock;
import net.mcreator.infiniteabyss.block.StrangeStemBottomBlock;
import net.mcreator.infiniteabyss.block.IcicleBottomBlock;

public class VineUpdatedProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        BlockPos posAbove = BlockPos.containing(x, y + 1.0, z);
        BlockState stateAbove = world.getBlockState(posAbove);

        boolean isSupported = stateAbove.isSolidRender(world, posAbove)
            || stateAbove.getBlock() instanceof MyceliumVineBlock
            || stateAbove.getBlock() instanceof MyceliumVineBottomBlock
            || stateAbove.getBlock() instanceof StrangeStemBlock
            || stateAbove.getBlock() instanceof StrangeStemBottomBlock
            || stateAbove.getBlock() instanceof IcicleBottomBlock;

        if (!isSupported) {
            world.destroyBlock(BlockPos.containing(x, y, z), true);
        }
    }
}

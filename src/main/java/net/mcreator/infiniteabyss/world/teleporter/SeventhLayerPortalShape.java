package net.mcreator.infiniteabyss.world.teleporter;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;

import java.util.Optional;

public class SeventhLayerPortalShape {
    private final LevelAccessor level;
    private final BlockPos pos;
    private final Direction.Axis axis;

    public SeventhLayerPortalShape(LevelAccessor level, BlockPos pos, Direction.Axis axis) {
        this.level = level;
        this.pos = pos;
        this.axis = axis;
    }

    public static Optional<SeventhLayerPortalShape> findEmptyPortalShape(LevelAccessor level, BlockPos pos, Direction.Axis axis) {
        return Optional.of(new SeventhLayerPortalShape(level, pos, axis));
    }

    public void createPortalBlocks() {
        level.setBlock(pos, ((Block) InfiniteAbyssModBlocks.SEVENTH_LAYER_PORTAL.get()).defaultBlockState(), 3);
    }

    public boolean isComplete() {
        return true;
    }
}

package net.mcreator.infiniteabyss.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootParams;

import java.util.Collections;
import java.util.List;

public class SporetowerBlock extends CactusBlock {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_15;

    public SporetowerBlock() {
        super(BlockBehaviour.Properties.of().noOcclusion().noLootTable().strength(-1.0f).sound(SoundType.GLASS).lightLevel(s -> 15));
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List<ItemStack> dropsOriginal = super.getDrops(state, builder);
        if (!dropsOriginal.isEmpty()) {
            return dropsOriginal;
        }
        return Collections.singletonList(new ItemStack(this));
    }

    @Override
    public void tick(BlockState blockstate, ServerLevel world, BlockPos blockpos, RandomSource random) {
        if (world.isEmptyBlock(blockpos.above())) {
            int i = 1;
            while (world.getBlockState(blockpos.below(i)).is(this)) {
                ++i;
            }
            if (i < 7) {
                int j = blockstate.getValue(AGE);
                if (j == 15) {
                    world.setBlockAndUpdate(blockpos.above(), this.defaultBlockState());
                    world.setBlock(blockpos, blockstate.setValue(AGE, 0), 4);
                } else {
                    world.setBlock(blockpos, blockstate.setValue(AGE, j + 1), 4);
                }
            }
        }
    }
}

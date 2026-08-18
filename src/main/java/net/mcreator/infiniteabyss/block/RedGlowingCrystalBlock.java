package net.mcreator.infiniteabyss.block;

import java.util.Collections;
import java.util.List;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.LootParams;
public class RedGlowingCrystalBlock
extends FlowerBlock {
    public RedGlowingCrystalBlock() {
        super(MobEffects.NIGHT_VISION, 2, BlockBehaviour.Properties.of().sound(SoundType.AMETHYST).strength(1.0f, 5.0f).isRedstoneConductor((bs, br, bp) -> true).isSuffocating((bs, br, bp) -> true).lightLevel(s -> 9).noOcclusion().isViewBlocking((bs, br, bp) -> false));
    }
    public int getEffectDuration() {
        return 2;
    }
    public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, context, list, flag);
    }
    public int getFireSpreadSpeed(BlockState state, BlockGetter world, BlockPos pos, Direction face) {
        return 60;
    }
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List<ItemStack> dropsOriginal = super.getDrops(state, builder);
        if (!dropsOriginal.isEmpty()) {
            return dropsOriginal;
        }
        return Collections.singletonList(new ItemStack((ItemLike)this));
    }
    public boolean useWithoutItem(BlockState groundState, BlockGetter worldIn, BlockPos pos) {
        return groundState.is((Block)InfiniteAbyssModBlocks.DEEPSTONE.get()) || groundState.is(Blocks.DEEPSLATE) || groundState.is(Blocks.COBBLED_DEEPSLATE) || groundState.is(Blocks.TUFF) || groundState.is(Blocks.CALCITE) || groundState.is(Blocks.DRIPSTONE_BLOCK) || groundState.is(Blocks.SMOOTH_BASALT) || groundState.is(Blocks.BASALT) || groundState.is(Blocks.BLACKSTONE) || groundState.is(Blocks.GILDED_BLACKSTONE) || groundState.is(Blocks.CRYING_OBSIDIAN) || groundState.is(Blocks.AMETHYST_BLOCK) || groundState.is((Block)InfiniteAbyssModBlocks.RED_DEEPSTONE.get());
    }
    public boolean getStateForPlacement(BlockState blockstate, LevelReader worldIn, BlockPos pos) {
        BlockPos blockpos = pos.below();
        BlockState groundState = worldIn.getBlockState(blockpos);
        return this.useWithoutItem(groundState, (BlockGetter)worldIn, blockpos);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        if (state.is(net.minecraft.world.level.block.Blocks.MAGMA_BLOCK) || state.is(net.minecraft.world.level.block.Blocks.LAVA) || state.is(net.minecraft.world.level.block.Blocks.WATER)) {
            return false;
        }
        return state.isSolidRender(level, pos) || super.mayPlaceOn(state, level, pos);
    }
}

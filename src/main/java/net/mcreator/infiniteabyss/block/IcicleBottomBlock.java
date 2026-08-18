package net.mcreator.infiniteabyss.block;

import java.util.List;
import net.mcreator.infiniteabyss.procedures.VineUpdatedProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
public class IcicleBottomBlock
extends Block {
    public IcicleBottomBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.GLASS).strength(0.2f, 1.0f).noOcclusion().isViewBlocking((bs, br, bp) -> false));
    }
    public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, context, list, flag);
    }
    @Override public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }
    @Override public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }
    @Override public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return IcicleBottomBlock.box((double)4.0, (double)4.0, (double)4.0, (double)12.0, (double)16.0, (double)12.0);
    }
    public boolean isLadder(BlockState state, LevelReader world, BlockPos pos, LivingEntity entity) {
        return true;
    }
    public void animateTick(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
        super.neighborChanged(blockstate, world, pos, neighborBlock, fromPos, moving);
        VineUpdatedProcedure.execute((LevelAccessor)world, pos.getX(), pos.getY(), pos.getZ());
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos posAbove = pos.above();
        BlockState stateAbove = level.getBlockState(posAbove);
        return stateAbove.isSolidRender(level, posAbove)
            || stateAbove.getBlock() instanceof MyceliumVineBlock
            || stateAbove.getBlock() instanceof MyceliumVineBottomBlock
            || stateAbove.getBlock() instanceof StrangeStemBlock
            || stateAbove.getBlock() instanceof StrangeStemBottomBlock
            || stateAbove.getBlock() instanceof IcicleBottomBlock;
    }

}

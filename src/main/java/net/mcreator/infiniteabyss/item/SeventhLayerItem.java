package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.block.SeventhLayerPortalBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
public class SeventhLayerItem
extends Item {
    public SeventhLayerItem() {
        super(new Item.Properties().durability(64));
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
    }
    public InteractionResult m_6225_(UseOnContext context) {
        Player entity = context.getPlayer();
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        ItemStack itemstack = context.getItemInHand();
        Level world = context.getLevel();
        if (!entity.mayUseItemAt(pos, context.getClickedFace(), itemstack)) {
            return InteractionResult.FAIL;
        }
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();
        boolean success = false;
        if (world.isEmptyBlock(pos)) {
            SeventhLayerPortalBlock.portalSpawn(world, pos);
            if (entity instanceof net.minecraft.server.level.ServerPlayer _p) itemstack.hurtAndBreak(1, _p, net.minecraft.world.entity.EquipmentSlot.MAINHAND);
            success = true;
        }
        return success ? InteractionResult.SUCCESS : InteractionResult.FAIL;
    }
}

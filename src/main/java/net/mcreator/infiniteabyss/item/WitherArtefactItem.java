package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.procedures.WitherArtefactRightClickedOnBlockProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
public class WitherArtefactItem
extends Item {
    public WitherArtefactItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.RARE));
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
        list.add((Component)Component.literal((String)"Used to summon the Frozen Wither"));
    }
    public InteractionResult m_6225_(UseOnContext context) {
        
        WitherArtefactRightClickedOnBlockProcedure.execute((LevelAccessor)context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getItemInHand());
        return InteractionResult.SUCCESS;
    }
}

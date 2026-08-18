package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.procedures.SummoningBellRightclickedOnBlockProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
public class SummoningBellItem
extends Item {
    public SummoningBellItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.UNCOMMON));
    }
    public UseAnim m_6164_(ItemStack itemstack) {
        return UseAnim.DRINK;
    }
    public int m_8105_(ItemStack itemstack) {
        return 10;
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
        list.add((Component)Component.literal((String)"Can be used to summon Charya"));
    }
    public InteractionResult m_6225_(UseOnContext context) {
        
        SummoningBellRightclickedOnBlockProcedure.execute((LevelAccessor)context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getItemInHand());
        return InteractionResult.SUCCESS;
    }
}

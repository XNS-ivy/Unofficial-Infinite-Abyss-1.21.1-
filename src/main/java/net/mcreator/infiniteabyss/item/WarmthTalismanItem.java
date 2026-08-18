package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
public class WarmthTalismanItem
extends Item {
    public WarmthTalismanItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.RARE));
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
    }
}

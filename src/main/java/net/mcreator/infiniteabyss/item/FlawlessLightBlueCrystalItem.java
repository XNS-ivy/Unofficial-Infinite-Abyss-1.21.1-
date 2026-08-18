package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
public class FlawlessLightBlueCrystalItem
extends Item {
    public FlawlessLightBlueCrystalItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
        list.add((Component)Component.literal((String)"Used with the Enhancement Table"));
    }
}

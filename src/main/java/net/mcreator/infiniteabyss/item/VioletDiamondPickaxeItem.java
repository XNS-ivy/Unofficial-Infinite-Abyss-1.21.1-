package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
public class VioletDiamondPickaxeItem
extends PickaxeItem {
    public VioletDiamondPickaxeItem() {
        super(net.minecraft.world.item.Tiers.DIAMOND, new Item.Properties());
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
    }
}

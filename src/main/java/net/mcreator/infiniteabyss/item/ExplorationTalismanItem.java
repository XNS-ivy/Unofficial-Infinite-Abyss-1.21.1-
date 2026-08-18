package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.procedures.ExplorationTalismanItemInInventoryTickProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
public class ExplorationTalismanItem
extends Item {
    public ExplorationTalismanItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.RARE));
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
    }
    public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
        
        ExplorationTalismanItemInInventoryTickProcedure.execute(entity);
    }
}

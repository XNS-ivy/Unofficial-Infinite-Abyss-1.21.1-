package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.procedures.PerfectRedCrystalItemIsCraftedsmeltedProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
public class PerfectRedCrystalItem
extends Item {
    public PerfectRedCrystalItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.RARE));
    }
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        
        list.add((Component)Component.literal((String)"Used with the Enhancement Table"));
    }
    public void m_7836_(ItemStack itemstack, Level world, Player entity) {
        
        PerfectRedCrystalItemIsCraftedsmeltedProcedure.execute((Entity)entity);
    }
}

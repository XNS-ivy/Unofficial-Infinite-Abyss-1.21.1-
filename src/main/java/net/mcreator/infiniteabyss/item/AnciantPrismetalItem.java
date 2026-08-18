package net.mcreator.infiniteabyss.item;

import com.google.common.collect.Iterables;
import java.util.List;
import net.mcreator.infiniteabyss.procedures.AnciantPrismetalHelmetTickProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.core.registries.BuiltInRegistries;
public abstract class AnciantPrismetalItem
extends ArmorItem {
    public AnciantPrismetalItem(ArmorItem.Type type, Item.Properties properties) {
        super(net.mcreator.infiniteabyss.init.InfiniteAbyssModArmorMaterials.ANCIANT_PRISMETAL, type, properties);
    }
    public static class Helmet
    extends AnciantPrismetalItem {
        public Helmet() {
            super(ArmorItem.Type.HELMET, new Item.Properties());
        }
        public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
            
            list.add((Component)Component.literal((String)"Gives +2 Ethereal resistance (Less damage from Vortexes)"));
        }
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "infinite_abyss:textures/models/armor/anciant_prismetal__layer_1.png";
        }
        public void m_6883_(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
            Player player;
            
            if (entity instanceof Player && Iterables.contains((Iterable)(player = (Player)entity).getArmorSlots(), (Object)itemstack)) {
                AnciantPrismetalHelmetTickProcedure.execute(entity);
            }
        }
    }
}

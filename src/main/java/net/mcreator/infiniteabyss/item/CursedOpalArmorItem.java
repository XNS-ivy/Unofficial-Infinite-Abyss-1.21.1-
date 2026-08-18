package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.core.registries.BuiltInRegistries;
public abstract class CursedOpalArmorItem
extends ArmorItem {
    public CursedOpalArmorItem(ArmorItem.Type type, Item.Properties properties) {
        super(net.mcreator.infiniteabyss.init.InfiniteAbyssModArmorMaterials.CURSED_OPAL, type, properties);
    }
    public static class Boots
    extends CursedOpalArmorItem {
        public Boots() {
            super(ArmorItem.Type.BOOTS, new Item.Properties());
        }
        public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
            
        }
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "infinite_abyss:textures/models/armor/cursed_opal__layer_1.png";
        }
    }
    public static class Leggings
    extends CursedOpalArmorItem {
        public Leggings() {
            super(ArmorItem.Type.LEGGINGS, new Item.Properties());
        }
        public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
            
        }
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "infinite_abyss:textures/models/armor/cursed_opal__layer_2.png";
        }
    }
    public static class Chestplate
    extends CursedOpalArmorItem {
        public Chestplate() {
            super(ArmorItem.Type.CHESTPLATE, new Item.Properties());
        }
        public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
            
        }
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "infinite_abyss:textures/models/armor/cursed_opal__layer_1.png";
        }
    }
    public static class Helmet
    extends CursedOpalArmorItem {
        public Helmet() {
            super(ArmorItem.Type.HELMET, new Item.Properties());
        }
        public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
            
        }
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "infinite_abyss:textures/models/armor/cursed_opal__layer_1.png";
        }
    }
}

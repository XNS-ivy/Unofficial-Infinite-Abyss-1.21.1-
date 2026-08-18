package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModEnchantments;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

public class EnhancingButtonPressedProcedure {

    private static ItemStack getItemInSlot(LevelAccessor world, BlockPos pos, int slot) {
        IItemHandler cap = ((Level)world).getCapability(Capabilities.ItemHandler.BLOCK, pos, null);
        if (cap != null) {
            return cap.getStackInSlot(slot);
        }
        return ItemStack.EMPTY;
    }

    private static void shrinkSlot(LevelAccessor world, BlockPos pos, int slot, int amount) {
        IItemHandler cap = ((Level)world).getCapability(Capabilities.ItemHandler.BLOCK, pos, null);
        if (cap instanceof IItemHandlerModifiable modifiable) {
            ItemStack stack = modifiable.getStackInSlot(slot).copy();
            stack.shrink(amount);
            modifiable.setStackInSlot(slot, stack);
        }
    }

    private static void setSlot(LevelAccessor world, BlockPos pos, int slot, ItemStack stack) {
        IItemHandler cap = ((Level)world).getCapability(Capabilities.ItemHandler.BLOCK, pos, null);
        if (cap instanceof IItemHandlerModifiable modifiable) {
            modifiable.setStackInSlot(slot, stack);
        }
    }

    private static Holder<Enchantment> getEnchantHolder(LevelAccessor world, ResourceKey<Enchantment> key) {
        return world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        ItemStack saveditem = getItemInSlot(world, pos, 0).copy();
        ItemStack catalyst = getItemInSlot(world, pos, 1);

        if (saveditem.isEmpty() || catalyst.isEmpty()) {
            return;
        }

        // Enhancement processing with Flawless Red Crystal
        if (catalyst.getItem() == InfiniteAbyssModItems.FLAWLESS_RED_CRYSTAL.get() && catalyst.getCount() >= 1) {
            if (saveditem.getItem() instanceof SwordItem || saveditem.getItem() instanceof AxeItem) {
                saveditem.set(DataComponents.CUSTOM_NAME, Component.literal(saveditem.getHoverName().getString() + " ✪"));
                saveditem.enchant(getEnchantHolder(world, Enchantments.SHARPNESS), 6);
                shrinkSlot(world, pos, 1, 1);
                shrinkSlot(world, pos, 0, 1);
                setSlot(world, pos, 2, saveditem);
            }
        }
        // Enhancement processing with Flawless Charium
        else if (catalyst.getItem() == InfiniteAbyssModItems.FLAWLESS_CHARIUM.get() && catalyst.getCount() >= 1) {
            if (saveditem.getItem() instanceof SwordItem || saveditem.getItem() instanceof AxeItem || saveditem.getItem() instanceof PickaxeItem || saveditem.getItem() instanceof ShovelItem) {
                saveditem.set(DataComponents.CUSTOM_NAME, Component.literal(saveditem.getHoverName().getString() + " ✪✪"));
                saveditem.enchant(getEnchantHolder(world, Enchantments.SHARPNESS), 7);
                saveditem.enchant(getEnchantHolder(world, Enchantments.UNBREAKING), 4);
                shrinkSlot(world, pos, 1, 1);
                shrinkSlot(world, pos, 0, 1);
                setSlot(world, pos, 2, saveditem);
            }
        }
        // Enhancement processing with Perfect Charium
        else if (catalyst.getItem() == InfiniteAbyssModItems.PERFECT_CHARIUM.get() && catalyst.getCount() >= 1) {
            if (saveditem.getItem() instanceof SwordItem || saveditem.getItem() instanceof AxeItem || saveditem.getItem() instanceof PickaxeItem) {
                saveditem.set(DataComponents.CUSTOM_NAME, Component.literal(saveditem.getHoverName().getString() + " ✪✪✪"));
                saveditem.enchant(getEnchantHolder(world, Enchantments.SHARPNESS), 8);
                saveditem.enchant(getEnchantHolder(world, Enchantments.UNBREAKING), 5);
                saveditem.enchant(getEnchantHolder(world, Enchantments.LOOTING), 4);
                shrinkSlot(world, pos, 1, 1);
                shrinkSlot(world, pos, 0, 1);
                setSlot(world, pos, 2, saveditem);
            }
        }
    }
}

package net.mcreator.infiniteabyss.item;

import java.util.List;
import net.mcreator.infiniteabyss.entity.FrozenWitherShootProjectileEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class FrozenWitherShootItem extends Item {
    public FrozenWitherShootItem() {
        super(new Item.Properties().durability(100).rarity(Rarity.COMMON));
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, context, list, flag);
        list.add(Component.literal("Creative only"));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        InteractionResultHolder<ItemStack> ar = InteractionResultHolder.sidedSuccess(entity.getItemInHand(hand), world.isClientSide());
        entity.startUsingItem(hand);
        return ar;
    }

    @Override
    public void releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
        if (!world.isClientSide() && entity instanceof ServerPlayer player) {
            FrozenWitherShootProjectileEntity projectile = FrozenWitherShootProjectileEntity.shoot(world, entity, 1.0f, 5.0f);
            itemstack.hurtAndBreak(1, entity, EquipmentSlot.MAINHAND);
            if (player.getAbilities().instabuild) {
                projectile.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
            }
        }
    }
}

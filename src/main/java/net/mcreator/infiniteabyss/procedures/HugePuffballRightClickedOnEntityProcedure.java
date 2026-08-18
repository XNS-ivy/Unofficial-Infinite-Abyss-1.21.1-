package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
public class HugePuffballRightClickedOnEntityProcedure {
    public static void execute(Entity entity, Entity sourceentity) {
        ItemStack itemStack;
        if (entity == null || sourceentity == null) {
            return;
        }
        if (sourceentity instanceof LivingEntity) {
            LivingEntity _livEnt = (LivingEntity)sourceentity;
            itemStack = _livEnt.getMainHandItem();
        } else {
            itemStack = ItemStack.EMPTY;
        }
        if (itemStack.getItem() == InfiniteAbyssModItems.SHIELD_BREAKER.get() && entity instanceof LivingEntity) {
            LivingEntity _entity = (LivingEntity)entity;
            _entity.removeEffect(net.minecraft.world.effect.MobEffects.POISON);
        }
    }
}

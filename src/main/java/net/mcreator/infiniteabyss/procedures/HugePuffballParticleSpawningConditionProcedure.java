package net.mcreator.infiniteabyss.procedures;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
public class HugePuffballParticleSpawningConditionProcedure {
    public static boolean execute(Entity entity) {
        LivingEntity _livEnt;
        if (entity == null) {
            return false;
        }
        return (entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect(net.minecraft.world.effect.MobEffects.REGENERATION) ? _livEnt.getEffect(net.minecraft.world.effect.MobEffects.REGENERATION).getAmplifier() : 0) >= 64;
    }
}

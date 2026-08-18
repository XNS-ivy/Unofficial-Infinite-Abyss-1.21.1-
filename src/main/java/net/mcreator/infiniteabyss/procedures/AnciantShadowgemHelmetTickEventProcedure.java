package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
public class AnciantShadowgemHelmetTickEventProcedure {
    public static void execute(Entity entity) {
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(InfiniteAbyssModMobEffects.ETHEREAL_RESISTANCE, 10, 0, false, false));
        }
    }
}

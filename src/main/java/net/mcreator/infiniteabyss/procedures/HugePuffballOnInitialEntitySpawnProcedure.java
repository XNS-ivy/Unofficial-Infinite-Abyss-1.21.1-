package net.mcreator.infiniteabyss.procedures;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
public class HugePuffballOnInitialEntitySpawnProcedure {
    public static void execute(Entity entity) {
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)80) > 1 && !entity.level().isClientSide()) {
            entity.discard();
        }
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.POISON, 999999, 16));
        }
    }
}

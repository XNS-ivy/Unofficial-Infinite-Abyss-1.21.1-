package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
public class HugePuffballOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt;
        if (entity == null) {
            return;
        }
        if ((entity instanceof LivingEntity && (_livEnt = (LivingEntity)entity).hasEffect(net.minecraft.world.effect.MobEffects.POISON) ? _livEnt.getEffect(net.minecraft.world.effect.MobEffects.POISON).getAmplifier() : 0) >= 16 && world instanceof ServerLevel) {
            ServerLevel _level = (ServerLevel)world;
            _level.sendParticles((ParticleOptions)ParticleTypes.SMOKE, x, y, z, 16, 4.0, 4.0, 4.0, 1.0);
        }
    }
}

package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModEntities;
import net.mcreator.infiniteabyss.entity.CharyaShootProjectileEntity;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

public class CharyaOnEntityTickUpdateProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        if (Mth.nextInt(RandomSource.create(), 1, 100) == 1 && entity instanceof LivingEntity living && !living.level().isClientSide()) {
            living.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.GLOWING, 20, 1, false, false));
        }
        if (entity instanceof LivingEntity living && living.hasEffect(net.minecraft.world.effect.MobEffects.GLOWING)) {
            LivingEntity target = null;
            if (entity instanceof Mob mob) {
                target = mob.getTarget();
            }
            if (target instanceof ServerPlayer serverPlayer && serverPlayer.level() instanceof ServerLevel level) {
                if (!level.isClientSide()) {
                    CharyaShootProjectileEntity entityToSpawn = new CharyaShootProjectileEntity(InfiniteAbyssModEntities.CHARYA_SHOOT_PROJECTILE.get(), level);
                    entityToSpawn.setOwner(entity);
                    entityToSpawn.setBaseDamage(5.0);
                    entityToSpawn.setCritArrow(true);
                    entityToSpawn.moveTo(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
                    entityToSpawn.shoot(entity.getLookAngle().x, entity.getLookAngle().y, entity.getLookAngle().z, 1.0f, 0.0f);
                    level.addFreshEntity(entityToSpawn);
                }
            }
        }
    }
}

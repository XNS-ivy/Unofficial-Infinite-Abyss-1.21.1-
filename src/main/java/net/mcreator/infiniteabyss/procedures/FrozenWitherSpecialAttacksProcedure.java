package net.mcreator.infiniteabyss.procedures;

import java.util.Comparator;
import java.util.List;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class FrozenWitherSpecialAttacksProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (Mth.nextInt(RandomSource.create(), 1, 50) == 1) {
            if (world instanceof ServerLevel level) {
                level.sendParticles((ParticleOptions)ParticleTypes.SNOWFLAKE, x, y, z, 40, 1.0, 1.0, 1.0, 1.0);
                level.playSound(null, BlockPos.containing(x, y, z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.dragon_fireball.explode")), SoundSource.HOSTILE, 1.0f, 1.0f);
            }
            Vec3 _center = new Vec3(x, y, z);
            List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(4.0), e -> true)
                    .stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();
            for (Entity entityiterator : _entfound) {
                if (entityiterator == entity || entityiterator.isSpectator()) continue;
                if (world instanceof Level level) {
                    entityiterator.hurt(level.damageSources().generic(), 5.0f);
                }
                if (entityiterator instanceof LivingEntity living && !world.isClientSide()) {
                    living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1, false, false));
                    living.addEffect(new MobEffectInstance(InfiniteAbyssModMobEffects.FREEZE, 60, 0, false, false));
                }
            }
        }
    }
}

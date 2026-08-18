package net.mcreator.infiniteabyss.procedures;

import java.util.Comparator;
import java.util.List;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModMobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TempestOfFlameTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        Vec3 _center = new Vec3(x, y, z);
        List<Entity> _entfound = world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(10.0), e -> true)
                .stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList();

        for (Entity entityiterator : _entfound) {
            if (entityiterator instanceof Player player) {
                float damage = 2.0f;
                if (player.hasEffect(InfiniteAbyssModMobEffects.ETHEREAL_RESISTANCE)) {
                    damage -= player.getEffect(InfiniteAbyssModMobEffects.ETHEREAL_RESISTANCE).getAmplifier();
                }
                player.hurt(player.damageSources().inFire(), Math.max(0.1f, damage));
            }
        }
    }
}

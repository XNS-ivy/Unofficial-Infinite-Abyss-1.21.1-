package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
public class WindSpiritOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        ServerLevel _level;
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.sendParticles((ParticleOptions)ParticleTypes.CLOUD, x, y, z, 20, 1.0, 2.0, 1.0, 1.0);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.sendParticles((ParticleOptions)ParticleTypes.SNOWFLAKE, x, y, z, 20, 0.5, 2.0, 0.5, 1.0);
        }
    }
}

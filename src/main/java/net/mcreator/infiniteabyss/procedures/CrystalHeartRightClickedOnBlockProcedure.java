package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class CrystalHeartRightClickedOnBlockProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, ItemStack itemstack) {
        BlockPos pos = BlockPos.containing(x, y, z);
        if (world.getBiome(pos).is(ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("infinite_abyss", "first_layer_cavern")))) {
            itemstack.shrink(1);
            if (world instanceof ServerLevel level) {
                Entity entityToSpawn = ((EntityType<?>) InfiniteAbyssModEntities.CRYSTAL_CONSTRUCT.get()).spawn(level, BlockPos.containing(x, y + 1.0, z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.setYRot(world.getRandom().nextFloat() * 360.0f);
                }
                level.playSound(null, pos, (SoundEvent) BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ambient.underwater.exit")), SoundSource.HOSTILE, 1.0f, 1.0f);
                level.sendParticles((ParticleOptions) ParticleTypes.END_ROD, x, y, z, 30, 2.0, 1.0, 2.0, 1.0);
            }
        }
    }
}

package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DepthSicknessProcedureProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        DepthSicknessProcedureProcedure.execute(event, player.level(), player.getX(), player.getY(), player.getZ(), player);
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        BlockPos pos = BlockPos.containing(x, y, z);
        boolean inBiome = world.getBiome(pos).is(ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("infinite_abyss", "sixth_layer_cavern"))) ||
                          world.getBiome(pos).is(ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("infinite_abyss", "seventh_layer_cavern"))) ||
                          world.getBiome(pos).is(ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("infinite_abyss", "fith_layer_cave")));

        if (inBiome) {
            if (entity instanceof LivingEntity living && !living.level().isClientSide()) {
                if (!living.hasEffect(InfiniteAbyssModMobEffects.DEPTH_RESISTANCE)) {
                    if (entity instanceof Player player && !player.getInventory().contains(new ItemStack(InfiniteAbyssModItems.EXPLORATION_TALISMAN.get()))) {
                        living.addEffect(new MobEffectInstance(InfiniteAbyssModMobEffects.DEPTH_SICKNESS, 60, 0, false, false));
                    }
                }
                if (world.getBiome(pos).is(ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("infinite_abyss", "sixth_layer_cavern")))) {
                    if (!living.hasEffect(InfiniteAbyssModMobEffects.COLD_RESISTANCE)) {
                        living.addEffect(new MobEffectInstance(InfiniteAbyssModMobEffects.FREEZE, 60, 0, false, false));
                    }
                }
            }
        }
    }
}

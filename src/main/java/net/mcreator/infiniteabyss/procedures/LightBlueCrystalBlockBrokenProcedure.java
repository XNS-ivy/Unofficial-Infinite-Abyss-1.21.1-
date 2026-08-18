package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModEnchantments;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
public class LightBlueCrystalBlockBrokenProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ItemStack itemStack;
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity) {
            LivingEntity _livEnt = (LivingEntity)entity;
            itemStack = _livEnt.getMainHandItem();
        } else {
            itemStack = ItemStack.EMPTY;
        }
        if (itemStack.isCorrectToolForDrops(((Block)InfiniteAbyssModBlocks.LIGHT_BLUE_CRYSTAL_BLOCK.get()).defaultBlockState()) && new Object(){
            public boolean checkGamemode(Entity _ent) {
                if (_ent instanceof ServerPlayer) {
                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                    return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.SURVIVAL;
                }
                if (_ent.level().isClientSide() && _ent instanceof Player) {
                    Player _player = (Player)_ent;
                    return _player instanceof net.minecraft.world.entity.player.Player _p && !_p.isCreative();
                }
                return false;
            }
        }.checkGamemode(entity)) {
            ItemStack itemStack2;
            if (entity instanceof LivingEntity) {
                LivingEntity _livEnt = (LivingEntity)entity;
                itemStack2 = _livEnt.getMainHandItem();
            } else {
                itemStack2 = ItemStack.EMPTY;
            }
            if (itemStack2.getEnchantmentLevel(world.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(net.minecraft.world.item.enchantment.Enchantments.SILK_TOUCH)) != 0) {
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    ItemEntity entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModBlocks.LIGHT_BLUE_CRYSTAL_BLOCK.get()));
                    entityToSpawn.setPickUpDelay(10);
                    _level.addFreshEntity((Entity)entityToSpawn);
                }
            } else {
                ItemStack itemStack3;
                ItemStack itemStack4;
                ItemStack itemStack5;
                ItemEntity entityToSpawn;
                ServerLevel _level;
                ItemStack itemStack6;
                LivingEntity _livEnt;
                if (world instanceof ServerLevel) {
                    ServerLevel _level2 = (ServerLevel)world;
                    ItemEntity entityToSpawn2 = new ItemEntity((Level)_level2, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_LIGHT_BLUE_CRYSTAL.get()));
                    entityToSpawn2.setPickUpDelay(10);
                    _level2.addFreshEntity((Entity)entityToSpawn2);
                }
                if (entity instanceof LivingEntity) {
                    _livEnt = (LivingEntity)entity;
                    itemStack6 = _livEnt.getMainHandItem();
                } else {
                    itemStack6 = ItemStack.EMPTY;
                }
                if (itemStack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ENCHANTMENT, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("infinite_abyss", "crystal_affinity")))) == 1 && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_LIGHT_BLUE_CRYSTAL.get()));
                    entityToSpawn.setPickUpDelay(10);
                    _level.addFreshEntity((Entity)entityToSpawn);
                }
                if (entity instanceof LivingEntity) {
                    _livEnt = (LivingEntity)entity;
                    itemStack5 = _livEnt.getMainHandItem();
                } else {
                    itemStack5 = ItemStack.EMPTY;
                }
                if (itemStack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ENCHANTMENT, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("infinite_abyss", "crystal_affinity")))) == 2 && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)6) == 1 && world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_LIGHT_BLUE_CRYSTAL.get()));
                    entityToSpawn.setPickUpDelay(10);
                    _level.addFreshEntity((Entity)entityToSpawn);
                }
                if (entity instanceof LivingEntity) {
                    _livEnt = (LivingEntity)entity;
                    itemStack4 = _livEnt.getMainHandItem();
                } else {
                    itemStack4 = ItemStack.EMPTY;
                }
                if (itemStack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ENCHANTMENT, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("infinite_abyss", "crystal_affinity")))) == 3 && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_LIGHT_BLUE_CRYSTAL.get()));
                    entityToSpawn.setPickUpDelay(10);
                    _level.addFreshEntity((Entity)entityToSpawn);
                }
                if (entity instanceof LivingEntity) {
                    _livEnt = (LivingEntity)entity;
                    itemStack3 = _livEnt.getMainHandItem();
                } else {
                    itemStack3 = ItemStack.EMPTY;
                }
                if (itemStack.getEnchantmentLevel(world.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT).getOrThrow(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ENCHANTMENT, net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("infinite_abyss", "crystal_affinity")))) >= 4 && world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_LIGHT_BLUE_CRYSTAL.get()));
                    entityToSpawn.setPickUpDelay(10);
                    _level.addFreshEntity((Entity)entityToSpawn);
                }
            }
        }
    }
}

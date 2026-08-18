package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
public class CharyaLootProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity sourceentity) {
        ItemEntity entityToSpawn;
        ServerLevel _level;
        if (sourceentity == null) {
            return;
        }
        if (sourceentity instanceof ServerPlayer) {
            ServerPlayer _player = (ServerPlayer)sourceentity;
            net.minecraft.advancements.AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "such_a_shame"));
        if (_adv != null) {
            AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
                for (String criteria : _ap.getRemainingCriteria()) {
                    _player.getAdvancements().award(_adv, criteria);
                }
            }
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)5) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)5) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)10) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)20) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.TENTACLE.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.PRISMARINE_SHARD));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.PRISMARINE_SHARD));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.PRISMARINE_SHARD));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.DIAMOND));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.PRISMARINE));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.PRISMARINE));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.PRISMARINE_BRICKS));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.PRISMARINE_BRICKS));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.BONE));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.BONE));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.BONE));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.CURSED_OPAL.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.PRISMARINE));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.PRISMARINE));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.GOLD_BLOCK));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.GOLD_BLOCK));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.VIOLET_DIAMOND.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_RED_CRYSTAL.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_RED_CRYSTAL.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.ROUGH_RED_CRYSTAL.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.CUT_RED_CRYSTAL.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.CUT_RED_CRYSTAL.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
    }
}
}

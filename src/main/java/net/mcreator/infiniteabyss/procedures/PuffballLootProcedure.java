package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.server.level.ServerLevel;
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
public class PuffballLootProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        ItemEntity entityToSpawn;
        ServerLevel _level;
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)5) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModItems.PUFFBALL_HEART.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.RED_MUSHROOM));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.RED_MUSHROOM));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)8) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.RED_MUSHROOM));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)16) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Items.RED_MUSHROOM));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.RED_MUSHROOM_BLOCK));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)16) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)Blocks.RED_MUSHROOM_BLOCK));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)16) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModBlocks.MEDIUM_BROWN_MUSHROOM.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
        if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            entityToSpawn = new ItemEntity((Level)_level, x, y, z, new ItemStack((ItemLike)InfiniteAbyssModBlocks.PUFFBALL_BLOCK.get()));
            entityToSpawn.setPickUpDelay(5);
            _level.addFreshEntity((Entity)entityToSpawn);
        }
    }
}

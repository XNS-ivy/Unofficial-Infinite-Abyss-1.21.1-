package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
public class SeventhLayerDeepstoneBlockDestroyedByPlayerProcedure {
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
        if (!itemStack.isCorrectToolForDrops(((Block)InfiniteAbyssModBlocks.VIOLET_DIAMOND_ORE.get()).defaultBlockState())) {
            world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), ((Block)InfiniteAbyssModBlocks.SEVENTH_LAYER_DEEPSTONE.get()).defaultBlockState(), 3);
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal((String)""), _level.getServer(), null).withSuppressedOutput(), "tellraw @p {\"text\":\"You need a stronger tool to mine this!\",\"color\":\"red\"}");

            }
        }
    }
}

package net.mcreator.infiniteabyss.procedures;

import io.netty.buffer.Unpooled;
import net.mcreator.infiniteabyss.world.inventory.GuideMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.LevelAccessor;
public class OpenGuideProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof ServerPlayer) {
            ServerPlayer _ent = (ServerPlayer)entity;
            final BlockPos _bpos = BlockPos.containing((double)x, (double)y, (double)z);
            _ent.openMenu(new MenuProvider(){
                public Component getDisplayName() {
                    return Component.literal("Guide");
                }
                public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
                    return new GuideMenu(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(_bpos));
                }
            }, _bpos);
        }
    }
}

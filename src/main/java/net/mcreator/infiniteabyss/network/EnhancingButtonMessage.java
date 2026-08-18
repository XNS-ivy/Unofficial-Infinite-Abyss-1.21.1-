package net.mcreator.infiniteabyss.network;

import java.util.HashMap;
import net.mcreator.infiniteabyss.procedures.EnhancingButtonPressedProcedure;
import net.mcreator.infiniteabyss.procedures.OpenGuideProcedure;
import net.mcreator.infiniteabyss.world.inventory.EnhancingMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record EnhancingButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
    public static final Type<EnhancingButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "enhancing_button"));

    public static final StreamCodec<FriendlyByteBuf, EnhancingButtonMessage> STREAM_CODEC = StreamCodec.of(
        (buf, msg) -> {
            buf.writeInt(msg.buttonID);
            buf.writeInt(msg.x);
            buf.writeInt(msg.y);
            buf.writeInt(msg.z);
        },
        buf -> new EnhancingButtonMessage(buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt())
    );

    @Override
    public Type<EnhancingButtonMessage> type() {
        return TYPE;
    }

    public static void handleData(final EnhancingButtonMessage message, final IPayloadContext context) {
        context.enqueueWork(() -> {
            Player entity = context.player();
            handleButtonAction(entity, message.buttonID, message.x, message.y, message.z);
        });
    }

    public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
        Level world = entity.level();
        HashMap<String, Object> guistate = EnhancingMenu.guistate;
        if (!world.hasChunkAt(new BlockPos(x, y, z))) {
            return;
        }
        if (buttonID == 0) {
            EnhancingButtonPressedProcedure.execute(world, x, y, z);
        }
        if (buttonID == 1) {
            OpenGuideProcedure.execute(world, x, y, z, entity);
        }
    }
}

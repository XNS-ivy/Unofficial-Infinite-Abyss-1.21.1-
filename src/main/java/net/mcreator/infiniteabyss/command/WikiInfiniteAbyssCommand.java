package net.mcreator.infiniteabyss.command;

import net.mcreator.infiniteabyss.procedures.WikiLinkProcedure;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber
public class WikiInfiniteAbyssCommand {
    @SubscribeEvent
    public static void registerCommand(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("wiki_infinite_abyss").executes(arguments -> {
            CommandSourceStack source = arguments.getSource();
            ServerLevel world = source.getLevel();
            Vec3 pos = source.getPosition();
            Entity entity = source.getEntity();
            if (entity == null) {
                entity = FakePlayerFactory.getMinecraft(world);
            }
            WikiLinkProcedure.execute(world, pos.x, pos.y, pos.z);
            return 0;
        }));
    }
}

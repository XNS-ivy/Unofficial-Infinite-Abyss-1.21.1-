package net.mcreator.infiniteabyss.init;

import net.mcreator.infiniteabyss.client.gui.EnhancingScreen;
import net.mcreator.infiniteabyss.client.gui.GuideScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class InfiniteAbyssModScreens {
    @SubscribeEvent
    public static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(InfiniteAbyssModMenus.ENHANCING.get(), EnhancingScreen::new);
        event.register(InfiniteAbyssModMenus.GUIDE.get(), GuideScreen::new);
    }
}

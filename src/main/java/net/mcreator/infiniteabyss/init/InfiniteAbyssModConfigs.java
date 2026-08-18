package net.mcreator.infiniteabyss.init;

import net.mcreator.infiniteabyss.configuration.CommonConfigsConfiguration;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLConstructModEvent;

@EventBusSubscriber(modid = "infinite_abyss", bus = EventBusSubscriber.Bus.MOD)
public class InfiniteAbyssModConfigs {
    @SubscribeEvent
    public static void register(FMLConstructModEvent event) {
        event.enqueueWork(() -> ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.COMMON, CommonConfigsConfiguration.SPEC, "infinite_abyss-configs-common.toml"));
    }
}

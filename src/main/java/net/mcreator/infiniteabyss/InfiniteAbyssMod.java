package net.mcreator.infiniteabyss;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlockEntities;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModEntities;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModEnchantments;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModTabs;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModFeatures;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModMobEffects;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModPotions;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModMenus;
import net.mcreator.infiniteabyss.world.features.StructureFeature;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;
@Mod("infinite_abyss")
public class InfiniteAbyssMod {
    public static final Logger LOGGER = LogManager.getLogger(InfiniteAbyssMod.class);
    public static final String MODID = "infinite_abyss";
    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();
    public InfiniteAbyssMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.register(this);
        InfiniteAbyssModBlocks.REGISTRY.register(modEventBus);
        InfiniteAbyssModBlockEntities.REGISTRY.register(modEventBus);
        InfiniteAbyssModItems.REGISTRY.register(modEventBus);
        net.mcreator.infiniteabyss.init.InfiniteAbyssModArmorMaterials.REGISTRY.register(modEventBus);
        InfiniteAbyssModEntities.REGISTRY.register(modEventBus);
        // InfiniteAbyssModEnchantments is data driven in 1.21.1
        InfiniteAbyssModTabs.REGISTRY.register(modEventBus);
        InfiniteAbyssModFeatures.REGISTRY.register(modEventBus);
        StructureFeature.REGISTRY.register(modEventBus);
        InfiniteAbyssModMobEffects.REGISTRY.register(modEventBus);
        InfiniteAbyssModPotions.REGISTRY.register(modEventBus);
        InfiniteAbyssModMenus.REGISTRY.register(modEventBus);
    }
    public static void queueServerWork(int tick, Runnable action) {
        workQueue.add(new AbstractMap.SimpleEntry<>(action, tick));
    }
    @SubscribeEvent
    public void tick(ServerTickEvent.Post event) {
        ArrayList<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
        workQueue.forEach(work -> {
            work.setValue(work.getValue() - 1);
            if (work.getValue() == 0) {
                actions.add(work);
            }
        });
        actions.forEach(e -> e.getKey().run());
        workQueue.removeAll(actions);
    }
}

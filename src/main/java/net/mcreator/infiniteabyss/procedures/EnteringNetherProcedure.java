package net.mcreator.infiniteabyss.procedures;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.AdvancementEvent;

import javax.annotation.Nullable;

@EventBusSubscriber
public class EnteringNetherProcedure {
    @SubscribeEvent
    public static void onAdvancement(AdvancementEvent.AdvancementEarnEvent event) {
        EnteringNetherProcedure.execute(event, event.getEntity());
    }

    public static void execute(Entity entity) {
        EnteringNetherProcedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        ServerPlayer _plr0;
        if (entity == null) {
            return;
        }
        if (entity instanceof ServerPlayer && (_plr0 = (ServerPlayer)entity).level() instanceof ServerLevel && _plr0.getAdvancements().getOrStartProgress(_plr0.server.getAdvancements().get(ResourceLocation.parse("minecraft:story/enter_the_nether"))).isDone()) {
            ServerPlayer _player = (ServerPlayer)entity;
            AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "firey_depths"));
            if (_adv != null) {
                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                if (!_ap.isDone()) {
                    for (String criteria : _ap.getRemainingCriteria()) {
                        _player.getAdvancements().award(_adv, criteria);
                    }
                }
            }
        }
    }
}

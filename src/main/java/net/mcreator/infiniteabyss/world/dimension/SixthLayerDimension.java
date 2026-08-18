package net.mcreator.infiniteabyss.world.dimension;

import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.mcreator.infiniteabyss.procedures.SixthLayerPlayerEntersDimensionProcedure;
import net.mcreator.infiniteabyss.procedures.SixthLayerPlayerLeavesDimensionProcedure;

@EventBusSubscriber
public class SixthLayerDimension {
    @SubscribeEvent
    public static void onPlayerChangedDimensionEvent(PlayerEvent.PlayerChangedDimensionEvent event) {
        Player entity = event.getEntity();
        if (event.getFrom() == ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("infinite_abyss", "sixth_layer"))) {
            SixthLayerPlayerLeavesDimensionProcedure.execute(entity);
        }
        if (event.getTo() == ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("infinite_abyss", "sixth_layer"))) {
            SixthLayerPlayerEntersDimensionProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
        }
    }

    @EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class DimensionSpecialEffectsHandler {
        @SubscribeEvent
        @OnlyIn(Dist.CLIENT)
        public static void registerDimensionSpecialEffects(RegisterDimensionSpecialEffectsEvent event) {
            DimensionSpecialEffects customEffect = new DimensionSpecialEffects(Float.NaN, true, DimensionSpecialEffects.SkyType.NONE, false, false) {
                
            @Override
            public Vec3 getBrightnessDependentFogColor(Vec3 color, float sunHeight) {
                return color;
            }

                @Override
                public boolean isFoggyAt(int x, int z) {
                    return false;
                }
            };
            event.register(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "sixth_layer"), customEffect);
        }
    }
}

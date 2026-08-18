package net.mcreator.infiniteabyss.world.teleporter;

import com.google.common.collect.ImmutableSet;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.portal.DimensionTransition;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.function.Function;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class SeventhLayerTeleporter {
    public static Holder<PoiType> poi = null;
    protected final ServerLevel level;
    protected final BlockPos entityEnterPos;

    @SubscribeEvent
    public static void registerPointOfInterest(RegisterEvent event) {
        event.register(Registries.POINT_OF_INTEREST_TYPE, helper -> {
            PoiType poiType = new PoiType(ImmutableSet.copyOf(((Block) InfiniteAbyssModBlocks.SEVENTH_LAYER_PORTAL.get()).getStateDefinition().getPossibleStates()), 0, 1);
            helper.register(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "seventh_layer_portal"), poiType);
        });
    }

    public SeventhLayerTeleporter(ServerLevel worldServer, BlockPos entityEnterPos) {
        this.level = worldServer;
        this.entityEnterPos = entityEnterPos;
    }

    public DimensionTransition getPortalInfo(Entity entity, ServerLevel destWorld, Function<ServerLevel, DimensionTransition> defaultPortalInfo) {
        return new DimensionTransition(destWorld, entity.position(), entity.getDeltaMovement(), entity.getYRot(), entity.getXRot(), DimensionTransition.DO_NOTHING);
    }
}

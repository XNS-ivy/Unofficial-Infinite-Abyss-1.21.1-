package net.mcreator.infiniteabyss.world.teleporter;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.portal.DimensionTransition;

import java.util.function.Function;

public class FourthLayerTeleporter {
    protected final ServerLevel level;
    protected final BlockPos entityEnterPos;

    public FourthLayerTeleporter(ServerLevel worldServer, BlockPos entityEnterPos) {
        this.level = worldServer;
        this.entityEnterPos = entityEnterPos;
    }

    public DimensionTransition getPortalInfo(Entity entity, ServerLevel destWorld, Function<ServerLevel, DimensionTransition> defaultPortalInfo) {
        return new DimensionTransition(destWorld, entity.position(), entity.getDeltaMovement(), entity.getYRot(), entity.getXRot(), DimensionTransition.DO_NOTHING);
    }
}

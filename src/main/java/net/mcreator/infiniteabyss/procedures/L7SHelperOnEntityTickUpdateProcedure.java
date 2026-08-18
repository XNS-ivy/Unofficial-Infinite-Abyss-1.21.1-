package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
public class L7SHelperOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ServerLevel _serverworld;
        StructureTemplate template;
        if (entity == null) {
            return;
        }
        double rotation = 0.0;
        if (!entity.level().isClientSide()) {
            entity.discard();
        }
        if ((rotation = (double)Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)4)) == 1.0 && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "biglayer7stalactite")).orElse(null)) != null) {
            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y - 5.0), (double)z), BlockPos.containing((double)x, (double)(y - 5.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
        }
        if (rotation == 2.0 && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "biglayer7stalactite")).orElse(null)) != null) {
            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y - 5.0), (double)z), BlockPos.containing((double)x, (double)(y - 5.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
        }
        if (rotation == 3.0 && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "biglayer7stalactite")).orElse(null)) != null) {
            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y - 5.0), (double)z), BlockPos.containing((double)x, (double)(y - 5.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_180).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
        }
        if (rotation == 4.0 && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "biglayer7stalactite")).orElse(null)) != null) {
            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y - 5.0), (double)z), BlockPos.containing((double)x, (double)(y - 5.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.CLOCKWISE_90).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
        }
    }
}

package net.mcreator.infiniteabyss.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
public class HugeMineshaftSpawnOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ServerLevel _serverworld;
        StructureTemplate template;
        if (entity == null) {
            return;
        }
        if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "shafttop2")).orElse(null)) != null) {
            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y - 40.0), (double)z), BlockPos.containing((double)x, (double)(y - 40.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
        }
        if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "shaft")).orElse(null)) != null) {
            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y - 80.0), (double)z), BlockPos.containing((double)x, (double)(y - 80.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
        }
        if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "shaftbottom")).orElse(null)) != null) {
            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y - 124.0), (double)z), BlockPos.containing((double)x, (double)(y - 124.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
        }
        if (!entity.level().isClientSide()) {
            entity.discard();
        }
    }
}

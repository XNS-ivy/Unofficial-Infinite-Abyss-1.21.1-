package net.mcreator.infiniteabyss.procedures;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModMobEffects;
import net.mcreator.infiniteabyss.procedures.SixthLayerPlayerEntersDimensionProcedure;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
public class SixthLayerPlayerEntersDimension2Procedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        SixthLayerPlayerEntersDimensionProcedure.execute(world, x, y, z, entity);
        if (entity instanceof ServerPlayer) {
            ServerPlayer _player = (ServerPlayer)entity;
            net.minecraft.advancements.AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "chilled_bones"));
        if (_adv != null) {
            AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
            if (!_ap.isDone()) {
                for (String criteria : _ap.getRemainingCriteria()) {
                    _player.getAdvancements().award(_adv, criteria);
                }
            }
        }
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance(InfiniteAbyssModMobEffects.FREEZE, 999999, 0, false, false));
        }
    }
}
}

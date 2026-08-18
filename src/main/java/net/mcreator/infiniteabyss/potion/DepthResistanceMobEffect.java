package net.mcreator.infiniteabyss.potion;

import net.mcreator.infiniteabyss.procedures.DepthResistanceOnEffectActiveTickProcedure;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class DepthResistanceMobEffect extends MobEffect {
    public DepthResistanceMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -16751002);
    }

    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        DepthResistanceOnEffectActiveTickProcedure.execute(entity);
        return true;
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

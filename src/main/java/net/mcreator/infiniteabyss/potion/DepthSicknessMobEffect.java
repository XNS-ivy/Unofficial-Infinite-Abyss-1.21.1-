package net.mcreator.infiniteabyss.potion;

import net.mcreator.infiniteabyss.procedures.DepthSicknessOnEffectActiveTickProcedure;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class DepthSicknessMobEffect extends MobEffect {
    public DepthSicknessMobEffect() {
        super(MobEffectCategory.HARMFUL, -13434829);
    }

    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        DepthSicknessOnEffectActiveTickProcedure.execute(entity);
        return true;
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

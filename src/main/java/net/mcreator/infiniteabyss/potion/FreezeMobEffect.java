package net.mcreator.infiniteabyss.potion;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class FreezeMobEffect extends MobEffect {
    public FreezeMobEffect() {
        super(MobEffectCategory.HARMFUL, -6684673);
    }

    public boolean applyEffectTick(ServerLevel level, LivingEntity living, int amplifier) {
        living.setTicksFrozen(Math.min(living.getTicksRequiredToFreeze(), living.getTicksFrozen() + 1));
        return true;
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

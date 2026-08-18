package net.mcreator.infiniteabyss.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class EtherealResistanceMobEffect extends MobEffect {
    public EtherealResistanceMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -6684673);
    }

    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}

package net.mcreator.infiniteabyss.potion;

import net.mcreator.infiniteabyss.procedures.ColdResistanceOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
public class ColdResistanceMobEffect
extends MobEffect {
    public ColdResistanceMobEffect() {
        super(MobEffectCategory.BENEFICIAL, -13159);
    }
    public String m_19481_() {
        return "effect.infinite_abyss.cold_resistance";
    }
    public void m_6742_(LivingEntity entity, int amplifier) {
        ColdResistanceOnEffectActiveTickProcedure.execute((Entity)entity);
    }
    public boolean m_6584_(int duration, int amplifier) {
        return true;
    }
}

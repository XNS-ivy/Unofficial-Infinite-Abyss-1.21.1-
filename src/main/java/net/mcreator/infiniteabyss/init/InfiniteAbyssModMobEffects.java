package net.mcreator.infiniteabyss.init;

import net.mcreator.infiniteabyss.potion.ColdResistanceMobEffect;
import net.mcreator.infiniteabyss.potion.DepthResistanceMobEffect;
import net.mcreator.infiniteabyss.potion.DepthSicknessMobEffect;
import net.mcreator.infiniteabyss.potion.EtherealResistanceMobEffect;
import net.mcreator.infiniteabyss.potion.FreezeMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
public class InfiniteAbyssModMobEffects {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, "infinite_abyss");
    public static final DeferredHolder<MobEffect, MobEffect> DEPTH_RESISTANCE = REGISTRY.register("depth_resistance", () -> new DepthResistanceMobEffect());
    public static final DeferredHolder<MobEffect, MobEffect> DEPTH_SICKNESS = REGISTRY.register("depth_sickness", () -> new DepthSicknessMobEffect());
    public static final DeferredHolder<MobEffect, MobEffect> FREEZE = REGISTRY.register("freeze", () -> new FreezeMobEffect());
    public static final DeferredHolder<MobEffect, MobEffect> COLD_RESISTANCE = REGISTRY.register("cold_resistance", () -> new ColdResistanceMobEffect());
    public static final DeferredHolder<MobEffect, MobEffect> ETHEREAL_RESISTANCE = REGISTRY.register("ethereal_resistance", () -> new EtherealResistanceMobEffect());
}

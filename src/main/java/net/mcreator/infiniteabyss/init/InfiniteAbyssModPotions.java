package net.mcreator.infiniteabyss.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class InfiniteAbyssModPotions {
    public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, "infinite_abyss");
    public static final DeferredHolder<Potion, Potion> DEPTH_RESISTANCE_POTION = REGISTRY.register("depth_resistance_potion", () -> new Potion(new MobEffectInstance(InfiniteAbyssModMobEffects.DEPTH_RESISTANCE, 19200, 0, false, false)));
    public static final DeferredHolder<Potion, Potion> COLD_RESISTANCE_POTION = REGISTRY.register("cold_resistance_potion", () -> new Potion(new MobEffectInstance(InfiniteAbyssModMobEffects.COLD_RESISTANCE, 19200, 0, false, false)));
}

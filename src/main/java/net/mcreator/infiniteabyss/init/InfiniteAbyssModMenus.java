package net.mcreator.infiniteabyss.init;

import net.mcreator.infiniteabyss.world.inventory.EnhancingMenu;
import net.mcreator.infiniteabyss.world.inventory.GuideMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class InfiniteAbyssModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, "infinite_abyss");
    public static final DeferredHolder<MenuType<?>, MenuType<EnhancingMenu>> ENHANCING = REGISTRY.register("enhancing", () -> IMenuTypeExtension.create(EnhancingMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<GuideMenu>> GUIDE = REGISTRY.register("guide", () -> IMenuTypeExtension.create(GuideMenu::new));
}

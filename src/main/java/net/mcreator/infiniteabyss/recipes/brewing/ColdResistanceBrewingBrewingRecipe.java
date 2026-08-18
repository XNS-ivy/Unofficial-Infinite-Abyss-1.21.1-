package net.mcreator.infiniteabyss.recipes.brewing;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModPotions;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
@EventBusSubscriber(bus = EventBusSubscriber.Bus.GAME)
public class ColdResistanceBrewingBrewingRecipe {
    @SubscribeEvent
    public static void registerBrewingRecipes(RegisterBrewingRecipesEvent event) {
        event.getBuilder().addMix(
            Potions.FIRE_RESISTANCE,
            InfiniteAbyssModBlocks.FIRE_CRYSTAL.get().asItem(),
            InfiniteAbyssModPotions.COLD_RESISTANCE_POTION
        );
    }
}

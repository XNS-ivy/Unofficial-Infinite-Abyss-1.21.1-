package net.mcreator.infiniteabyss.init;

import net.neoforged.fml.common.EventBusSubscriber;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModBlocks;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class InfiniteAbyssModTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "infinite_abyss");
    @SubscribeEvent
    public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
        if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SLIMY_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.RED_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.FOURTH_LAYER_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEP_PRISMARINE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SEVENTH_LAYER_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GLOWING_GREEN_CRYSTAL_BLOCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.OPAL_ORE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GLOWING_PINK_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.CURSED_OPAL_ORE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GLOWING_RED_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.RAINBOW_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.FOURTH_LAYER_DEEPSLATE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.CURSED_OPAL_BLOCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.VIOLET_DIAMOND_ORE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SAPPHIRE_BOX.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.FIRE_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEPSILVER_ORE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.STRANGE_PILLAR.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SEVENTH_LAYER_SLIMY_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LIGHT_BLUE_CRYSTAL_BLOCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LIGHT_BLUE_DOWNWARDS_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.CHARIUM_ORE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.ASTARIUM_ORE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.VICERITE_ORE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GOLDEN_CRATE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.IRON_CRATE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.RED_COBBLED_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SEVENTH_LAYER_COBBLED_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.FOURTH_LAYER_COBBLED_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.FOURTH_LAYER_FLOWERING_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SEVENTH_LAYER_MOLTEN_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.MAGICAL_CONDUIT.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.FOURTH_LAYER_MYCELIUM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.MUSHROOMY_DEEPSTONE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.TERRITE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.OPAL_BLOCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.VIOLET_DIAMOND_BLOCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEPSILVER_BLOCK.get()).asItem());
        }
        if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_SWORD.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_ARMOR_HELMET.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_ARMOR_CHESTPLATE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_ARMOR_LEGGINGS.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_ARMOR_BOOTS.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.GUARDIAN_ARMOR_CHESTPLATE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.GUARDIAN_ARMOR_LEGGINGS.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.GUARDIAN_ARMOR_BOOTS.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.VIOLET_DIAMOND_SWORD.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ASTARIUM_HELMET.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ASTARIUM_CHESTPLATE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ASTARIUM_LEGGINGS.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ASTARIUM_BOOTS.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ANCIANT_SHADOWGEM_HELMET.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ANCIANT_PRISMETAL_HELMET.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CHARYA_SHOOT.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FROZEN_WITHER_SHOOT.get());
        }
        if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            tabData.accept((ItemLike)InfiniteAbyssModItems.MUSHROOM_SPIDER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.DISGRUNTLED_GLOW_BULB_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.DEEPROCK_GOLEM_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ICE_CREEPER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ICE_CUBE_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.PUFFBALL_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.HUGE_PUFFBALL_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.PUFFBALL_HEART.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.GUARDIAN_KNIGHT_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CHARYA_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.SUMMONING_BELL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.SHADOW_EYES_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CRYSTAL_HEART.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CRYSTAL_CONSTRUCT_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.WIND_SPIRIT_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.WITHER_ARTEFACT.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FROZEN_WITHER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.L_7_S_HELPER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.L_1_S_HELPER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.L_2_S_HELPER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.L_6_S_HELPER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.EYEBALL_FROG_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.GIANT_EYEBALL_FROG_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.HUGE_MINESHAFT_SPAWN_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.LIGHTNING_GHOST_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.VORTEX_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.TEMPEST_OF_FLAME_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FIRE_VORTEX_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CHOMPER_SPAWN_EGG.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.SPIKED_HORROR_SPAWN_EGG.get());
        }
        if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            tabData.accept((ItemLike)InfiniteAbyssModItems.OPAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.DEEPROCK_GOLEM_SPIRIT_STONE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.VIOLET_DIAMOND.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ENCHANTED_PUFFBALL_HEART.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.HEART_OF_RESTORATION.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.DEEPSILVER_PLATE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.MECHANICAL_HEART.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.DEAD_CRYSTAL_HEART.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ROUGH_RED_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CUT_RED_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FLAWLESS_RED_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ROUGH_LIGHT_BLUE_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CUT_LIGHT_BLUE_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FLAWLESS_LIGHT_BLUE_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.PERFECT_RED_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ROUGH_CHARIUM.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CUT_CHARIUM.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FLAWLESS_CHARIUM.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.PERFECT_CHARIUM.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.DRILL_BASE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.DRILL_PART.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ASTARIUM_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.VICERITE_CRYSTAL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.EXPLORATION_TALISMAN.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FUEL_BARREL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.WARMTH_TALISMAN.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.ECTOPLASM.get());
        }
        if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            tabData.accept((ItemLike)InfiniteAbyssModItems.FIRST_LAYER.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.SECOND_LAYER.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FOURTH_LAYER.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.FIFTH_LAYER.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.SIXTH_LAYER.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.SEVENTH_LAYER.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.SHIELD_BREAKER.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_PICKAXE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.VIOLET_DIAMOND_PICKAXE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.VIOLET_DIAMOND_DRILL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_SHOVEL.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.CURSED_OPAL_AXE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.VIOLET_DIAMOND_AXE.get());
        }
        if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.RUBY_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GOLDEN_TOPAZ_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.EMERALD_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEP_AMETHYST_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.ICE_SPIKE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.RUBY_CRYSTAL_2.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GOLDEN_TOPAZ_CRYSTAL_2.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.EMERALD_CRYSTAL_2.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEP_AMETHYST_CRYSTAL_2.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LARGE_RED_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LARGE_GLOWING_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LARGE_GLOWING_MUSHROOM_PINK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.BLUE_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.RED_GLOWING_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LARGE_BROWN_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GREEN_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.BLUE_GLOWING_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.PINK_GLOWING_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.YELLOW_GLOWING_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GREEN_GLOWING_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.MEDIUM_RED_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.MEDIUM_BROWN_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.FAIRY_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SMALL_FAIRY_MUSHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GLOW_BULB.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEPSTONE_ROCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.DEEP_PRISMARINE_ROCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SEVENTH_LAYER_DEEPSTONE_ROCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SECOND_LAYER_DEEPSTONE_ROCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.ICE_ROCK.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.GLOWING_GREEN_FUNGUS.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.SPORETOWER.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LAYER_7_STALAGMITE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LAYER_7_STALACTITE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LAYER_1_STALAGMITE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LAYER_2_STALAGMITE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LAYER_1_STALACTITE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LAYER_2_STALACTITE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.LIGHT_BLUE_CRYSTAL.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.ENHANCING_TABLE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.PRISMASHROOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.MYCELIUM_VINE.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.MYCELIUM_VINE_BOTTOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.ICICLE_BOTTOM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.STRANGE_STEM.get()).asItem());
            tabData.accept((ItemLike)((Block)InfiniteAbyssModBlocks.STRANGE_STEM_BOTTOM.get()).asItem());
        }
        if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            tabData.accept((ItemLike)InfiniteAbyssModItems.TENTACLE.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.EYEBALL_FROG_MEAT.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.COOKED_EYEBALL_FROG_MEAT.get());
            tabData.accept((ItemLike)InfiniteAbyssModItems.COOKED_PUFFBALL.get());
        }
    }
}

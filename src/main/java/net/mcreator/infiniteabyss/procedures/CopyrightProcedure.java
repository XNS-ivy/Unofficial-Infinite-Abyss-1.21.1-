package net.mcreator.infiniteabyss.procedures;

import net.neoforged.fml.common.EventBusSubscriber;
import javax.annotation.Nullable;
import net.mcreator.infiniteabyss.configuration.CommonConfigsConfiguration;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;

@EventBusSubscriber
public class CopyrightProcedure {
    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() != null) {
            execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity instanceof ServerPlayer _player && world instanceof ServerLevel _level) {
            AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "logged_in"));
            boolean isDone = _adv != null && _player.getAdvancements().getOrStartProgress(_adv).isDone();
            if (!isDone) {
                if (((Boolean) CommonConfigsConfiguration.FIRST_LOAD_MESSAGE.get()).booleanValue()) {
                    _level.getServer().getCommands().performPrefixedCommand(
                        new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
                        "/tellraw @p {\"text\":\"Make sure you downloaded this mod from Planetminecraft, Curseforge or Modrinth, other sites such as 9minecraft distribute stolen, outdated or harmful versions. More info: https://stopmodreposts.org. You can disable this notification in config.\",\"color\":\"white\",\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://stopmodreposts.org\"},\"hoverEvent\":{\"action\":\"show_text\",\"contents\":[{\"text\":\"Click if you want to visit https://stopmodreposts.org\",\"color\":\"#54ABFC\"}]}}"
                    );
                }
                if (_adv != null) {
                    AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                    if (!_ap.isDone()) {
                        for (String criteria : _ap.getRemainingCriteria()) {
                            _player.getAdvancements().award(_adv, criteria);
                        }
                    }
                }
                _player.awardRecipesByKey(java.util.List.of(
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "crystal_heart_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "deepstone_to_cobblestone"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_sword_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_helmet_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_chestplate_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_leggings_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_boots_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_pickaxe_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_block_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "rainbow_crystal_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "shield_breaker_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "violet_diamond_pickaxe_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "violet_diamond_sword_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "mechanical_heart_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "heart_of_restoration_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "first_layer_key_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "second_layer_key_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "fourth_layer_key_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "fifth_layer_key_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "wither_artefact_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cut_crystal_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cut_light_blue_crystal_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cut_charium_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "flawless_red_crystal_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "flawless_light_blue_crystal_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "flawless_charium_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "perfect_charium_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "perfect_red_crystal_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "perfect_light_blue_crystal_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "enhancing_table_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "red_crystal_block_recipe"),
                    ResourceLocation.fromNamespaceAndPath("infinite_abyss", "light_blue_crystal_block_recipe")
                ));
            }
        }
    }
}

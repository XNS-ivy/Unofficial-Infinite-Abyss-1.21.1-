package net.mcreator.infiniteabyss.init;

import java.util.EnumMap;
import java.util.List;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class InfiniteAbyssModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> REGISTRY = DeferredRegister.create(Registries.ARMOR_MATERIAL, "infinite_abyss");

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> CURSED_OPAL = REGISTRY.register("cursed_opal", () -> new ArmorMaterial(
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 3);
            map.put(ArmorItem.Type.LEGGINGS, 6);
            map.put(ArmorItem.Type.CHESTPLATE, 8);
            map.put(ArmorItem.Type.HELMET, 3);
            map.put(ArmorItem.Type.BODY, 11);
        }),
        15,
        SoundEvents.ARMOR_EQUIP_DIAMOND,
        () -> Ingredient.of(InfiniteAbyssModItems.CURSED_OPAL.get()),
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "cursed_opal_"))),
        2.0f,
        0.0f
    ));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> GUARDIAN = REGISTRY.register("guardian", () -> new ArmorMaterial(
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 3);
            map.put(ArmorItem.Type.LEGGINGS, 6);
            map.put(ArmorItem.Type.CHESTPLATE, 8);
            map.put(ArmorItem.Type.HELMET, 3);
            map.put(ArmorItem.Type.BODY, 11);
        }),
        15,
        SoundEvents.ARMOR_EQUIP_DIAMOND,
        () -> Ingredient.EMPTY,
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "guardian_"))),
        2.0f,
        0.0f
    ));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ASTARIUM = REGISTRY.register("astarium", () -> new ArmorMaterial(
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 4);
            map.put(ArmorItem.Type.LEGGINGS, 7);
            map.put(ArmorItem.Type.CHESTPLATE, 9);
            map.put(ArmorItem.Type.HELMET, 4);
            map.put(ArmorItem.Type.BODY, 12);
        }),
        20,
        SoundEvents.ARMOR_EQUIP_DIAMOND,
        () -> Ingredient.of(InfiniteAbyssModItems.ASTARIUM_CRYSTAL.get()),
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "astarium_"))),
        3.0f,
        0.1f
    ));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ANCIANT_SHADOWGEM = REGISTRY.register("anciant_shadowgem", () -> new ArmorMaterial(
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 4);
            map.put(ArmorItem.Type.LEGGINGS, 7);
            map.put(ArmorItem.Type.CHESTPLATE, 9);
            map.put(ArmorItem.Type.HELMET, 4);
            map.put(ArmorItem.Type.BODY, 12);
        }),
        20,
        SoundEvents.ARMOR_EQUIP_DIAMOND,
        () -> Ingredient.EMPTY,
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "anciant_shadowgem_"))),
        3.0f,
        0.1f
    ));

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ANCIANT_PRISMETAL = REGISTRY.register("anciant_prismetal", () -> new ArmorMaterial(
        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, 4);
            map.put(ArmorItem.Type.LEGGINGS, 7);
            map.put(ArmorItem.Type.CHESTPLATE, 9);
            map.put(ArmorItem.Type.HELMET, 4);
            map.put(ArmorItem.Type.BODY, 12);
        }),
        20,
        SoundEvents.ARMOR_EQUIP_DIAMOND,
        () -> Ingredient.EMPTY,
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "anciant_prismetal_"))),
        3.0f,
        0.1f
    ));
}

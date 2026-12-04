package com.bva.wardenmod.item;

import com.bva.wardenmod.WardenMod;
import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Util;

/**
 * Zırh malzemeleri.
 * Netherite: 3/8/6/3, sertlik 3,   geri tepme direnci 0.1
 * Platin:    3/8/6/3, sertlik 2.5, geri tepme direnci 0.05  (elmastan iyi)
 * Warden:    4/9/7/4, sertlik 4,   geri tepme direnci 0.2   (netherite'ten iyi)
 */
public final class ModArmorMaterials {
	public static final RegistryEntry<ArmorMaterial> WARDEN = register("warden", 4, 7, 9, 4, 20,
			SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE, () -> Ingredient.ofItems(ModItems.WARDEN_OZU), 4.0f, 0.2f);

	public static final RegistryEntry<ArmorMaterial> PLATIN = register("platin", 3, 6, 8, 3, 18,
			SoundEvents.ITEM_ARMOR_EQUIP_IRON, () -> Ingredient.ofItems(ModItems.PLATIN_KULCESI), 2.5f, 0.05f);

	private ModArmorMaterials() {
	}

	private static RegistryEntry<ArmorMaterial> register(String name, int boots, int legs, int chest, int helmet,
			int enchantability, RegistryEntry<SoundEvent> sound, Supplier<Ingredient> repair,
			float toughness, float knockback) {
		return Registry.registerReference(Registries.ARMOR_MATERIAL, WardenMod.id(name), new ArmorMaterial(
				Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
					map.put(ArmorItem.Type.BOOTS, boots);
					map.put(ArmorItem.Type.LEGGINGS, legs);
					map.put(ArmorItem.Type.CHESTPLATE, chest);
					map.put(ArmorItem.Type.HELMET, helmet);
					map.put(ArmorItem.Type.BODY, chest + 3);
				}),
				enchantability, sound, repair,
				List.of(new ArmorMaterial.Layer(WardenMod.id(name))),
				toughness, knockback));
	}

	public static void init() {
	}
}

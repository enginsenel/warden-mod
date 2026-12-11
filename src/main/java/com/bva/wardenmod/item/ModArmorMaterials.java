package com.bva.wardenmod.item;

import com.bva.wardenmod.WardenMod;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

/**
 * Zırh malzemeleri.
 * Netherite: 3/8/6/3, sertlik 3,   geri tepme direnci 0.1
 * Platin:    3/8/6/3, sertlik 2.5, geri tepme direnci 0.05  (elmastan iyi)
 * Warden:    4/9/7/4, sertlik 4,   geri tepme direnci 0.2   (netherite'ten iyi)
 */
public final class ModArmorMaterials {
	public static final ArmorMaterial WARDEN = create("warden", 45, 4, 7, 9, 4, 20,
			SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE, ModToolMaterial.WARDEN_TAMIR, 4.0f, 0.2f);

	public static final ArmorMaterial PLATIN = create("platin", 35, 3, 6, 8, 3, 18,
			SoundEvents.ITEM_ARMOR_EQUIP_IRON, ModToolMaterial.PLATIN_TAMIR, 2.5f, 0.05f);

	private ModArmorMaterials() {
	}

	private static ArmorMaterial create(String name, int durability, int boots, int legs, int chest, int helmet,
			int enchantability, RegistryEntry<SoundEvent> sound, TagKey<Item> repair,
			float toughness, float knockback) {
		Map<EquipmentType, Integer> defense = new EnumMap<>(EquipmentType.class);
		defense.put(EquipmentType.BOOTS, boots);
		defense.put(EquipmentType.LEGGINGS, legs);
		defense.put(EquipmentType.CHESTPLATE, chest);
		defense.put(EquipmentType.HELMET, helmet);
		defense.put(EquipmentType.BODY, chest + 3);
		RegistryKey<EquipmentAsset> asset = RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, WardenMod.id(name));
		return new ArmorMaterial(durability, defense, enchantability, sound, toughness, knockback, repair, asset);
	}

	public static void init() {
	}
}

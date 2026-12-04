package com.bva.wardenmod.item;

import com.bva.wardenmod.WardenMod;
import com.bva.wardenmod.entity.ModEntities;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModItems {
	private static final ModToolMaterial M = ModToolMaterial.WARDEN;
	private static final int ARMOR_DURABILITY = 45; // netherite: 37

	// Warden'dan düşen öz. Sculk çerçevesine sağ tıklayınca portal açar.
	public static final Item WARDEN_OZU = register("warden_ozu",
			new WardenOzuItem(new Item.Settings().fireproof()));

	public static final Item WARDEN_KILICI = register("warden_kilici",
			new WardenKiliciItem(M, new Item.Settings().fireproof()
					.attributeModifiers(SwordItem.createAttributeModifiers(M, 3, -2.4f))));
	public static final Item WARDEN_KAZMASI = register("warden_kazmasi",
			new PickaxeItem(M, new Item.Settings().fireproof()
					.attributeModifiers(PickaxeItem.createAttributeModifiers(M, 1.0f, -2.8f))));
	public static final Item WARDEN_BALTASI = register("warden_baltasi",
			new AxeItem(M, new Item.Settings().fireproof()
					.attributeModifiers(AxeItem.createAttributeModifiers(M, 5.0f, -3.0f))));
	public static final Item WARDEN_CAPASI = register("warden_capasi",
			new HoeItem(M, new Item.Settings().fireproof()
					.attributeModifiers(HoeItem.createAttributeModifiers(M, -6.0f, 0.0f))));

	public static final Item WARDEN_KASKI = register("warden_kaski", armor(ArmorItem.Type.HELMET));
	public static final Item WARDEN_GOGUSLUGU = register("warden_gogusluk", armor(ArmorItem.Type.CHESTPLATE));
	public static final Item WARDEN_PANTOLONU = register("warden_pantolonu", armor(ArmorItem.Type.LEGGINGS));
	public static final Item WARDEN_BOTLARI = register("warden_botlari", armor(ArmorItem.Type.BOOTS));

	// Fırlatılabilir diskler: (hasar, hız, ateşe verir mi)
	public static final Item BAKIR_DISK = register("bakir_disk", new DiskItem(4.0f, 1.5f, false, new Item.Settings().maxCount(16)));
	public static final Item ALTIN_DISK = register("altin_disk", new DiskItem(5.0f, 2.2f, false, new Item.Settings().maxCount(16)));
	public static final Item DEMIR_DISK = register("demir_disk", new DiskItem(6.0f, 1.6f, false, new Item.Settings().maxCount(16)));
	public static final Item ELMAS_DISK = register("elmas_disk", new DiskItem(8.0f, 1.8f, false, new Item.Settings().maxCount(16)));
	public static final Item NETHERITE_DISK = register("netherite_disk", new DiskItem(10.0f, 1.9f, true, new Item.Settings().maxCount(16).fireproof()));

	// Platin: dünyada cevher olarak bulunur, eritilince külçe olur
	public static final Item HAM_PLATIN = register("ham_platin", new Item(new Item.Settings()));
	public static final Item PLATIN_KULCESI = register("platin_kulcesi", new Item(new Item.Settings()));
	// 1 + 5 + 3 = 9 saldırı hasarı
	public static final Item PLATIN_KILIC = register("platin_kilic",
			new SwordItem(ModToolMaterial.PLATIN, new Item.Settings()
					.attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.PLATIN, 3, -2.4f))));
	public static final Item PLATIN_KASK = register("platin_kask", platin(ArmorItem.Type.HELMET));
	public static final Item PLATIN_GOGUSLUK = register("platin_gogusluk", platin(ArmorItem.Type.CHESTPLATE));
	public static final Item PLATIN_PANTOLON = register("platin_pantolon", platin(ArmorItem.Type.LEGGINGS));
	public static final Item PLATIN_BOTLAR = register("platin_botlar", platin(ArmorItem.Type.BOOTS));

	public static final Item BEYAZ_WARDEN_SPAWN_EGG = register("beyaz_warden_spawn_egg",
			new SpawnEggItem(ModEntities.BEYAZ_WARDEN, 0xEAF6FF, 0x3FD3E0, new Item.Settings()));
	public static final Item WARDEN_KOYUN_SPAWN_EGG = register("warden_koyun_spawn_egg",
			new SpawnEggItem(ModEntities.WARDEN_KOYUN, 0x0E3B44, 0x29DFEB, new Item.Settings()));
	public static final Item WARDEN_INEK_SPAWN_EGG = register("warden_inek_spawn_egg",
			new SpawnEggItem(ModEntities.WARDEN_INEK, 0x123F48, 0x8FF3FA, new Item.Settings()));
	public static final Item WARDEN_DOMUZ_SPAWN_EGG = register("warden_domuz_spawn_egg",
			new SpawnEggItem(ModEntities.WARDEN_DOMUZ, 0x1B4C55, 0x3FD3E0, new Item.Settings()));

	private ModItems() {
	}

	private static Item armor(ArmorItem.Type type) {
		return new ArmorItem(ModArmorMaterials.WARDEN, type,
				new Item.Settings().fireproof().maxDamage(type.getMaxDamage(ARMOR_DURABILITY)));
	}

	private static Item platin(ArmorItem.Type type) {
		return new ArmorItem(ModArmorMaterials.PLATIN, type,
				new Item.Settings().maxDamage(type.getMaxDamage(35)));
	}

	private static Item register(String name, Item item) {
		return Registry.register(Registries.ITEM, WardenMod.id(name), item);
	}

	public static void init() {
	}
}

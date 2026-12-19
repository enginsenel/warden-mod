package com.bva.wardenmod.item;

import com.bva.wardenmod.WardenMod;
import com.bva.wardenmod.entity.ModEntities;
import java.util.function.Function;
import net.minecraft.entity.EntityType;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public final class ModItems {
	private static final ToolMaterial M = ModToolMaterial.WARDEN;

	// Warden'dan düşen öz. Sculk çerçevesine sağ tıklayınca portal açar.
	public static final Item WARDEN_OZU = register("warden_ozu", WardenOzuItem::new, new Item.Settings().fireproof());

	public static final Item WARDEN_KILICI = register("warden_kilici", WardenKiliciItem::new,
			new Item.Settings().fireproof().sword(M, 3.0f, -2.4f));
	public static final Item WARDEN_KAZMASI = register("warden_kazmasi", Item::new,
			new Item.Settings().fireproof().pickaxe(M, 1.0f, -2.8f));
	public static final Item WARDEN_BALTASI = register("warden_baltasi", s -> new AxeItem(M, 5.0f, -3.0f, s),
			new Item.Settings().fireproof());
	public static final Item WARDEN_CAPASI = register("warden_capasi", s -> new HoeItem(M, -6.0f, 0.0f, s),
			new Item.Settings().fireproof());

	public static final Item WARDEN_KASKI = armor("warden_kaski", ModArmorMaterials.WARDEN, EquipmentType.HELMET, true);
	public static final Item WARDEN_GOGUSLUGU = armor("warden_gogusluk", ModArmorMaterials.WARDEN, EquipmentType.CHESTPLATE, true);
	public static final Item WARDEN_PANTOLONU = armor("warden_pantolonu", ModArmorMaterials.WARDEN, EquipmentType.LEGGINGS, true);
	public static final Item WARDEN_BOTLARI = armor("warden_botlari", ModArmorMaterials.WARDEN, EquipmentType.BOOTS, true);

	// Fırlatılabilir diskler: (hasar, hız, ateşe verir mi)
	public static final Item BAKIR_DISK = disk("bakir_disk", 4.0f, 1.5f, false);
	public static final Item ALTIN_DISK = disk("altin_disk", 5.0f, 2.2f, false);
	public static final Item DEMIR_DISK = disk("demir_disk", 6.0f, 1.6f, false);
	public static final Item ELMAS_DISK = disk("elmas_disk", 8.0f, 1.8f, false);
	public static final Item NETHERITE_DISK = disk("netherite_disk", 10.0f, 1.9f, true);
	public static final Item MAVI_KUVARS_DISK = disk("mavi_kuvars_disk", 8.5f, 2.3f, false);

	// Platin: dünyada cevher olarak bulunur, eritilince külçe olur
	public static final Item HAM_PLATIN = register("ham_platin", Item::new, new Item.Settings());
	public static final Item PLATIN_KULCESI = register("platin_kulcesi", Item::new, new Item.Settings());
	// 1 + 5 + 3 = 9 saldırı hasarı
	public static final Item PLATIN_KILIC = register("platin_kilic", Item::new,
			new Item.Settings().sword(ModToolMaterial.PLATIN, 3.0f, -2.4f));
	public static final Item PLATIN_KASK = armor("platin_kask", ModArmorMaterials.PLATIN, EquipmentType.HELMET, false);
	public static final Item PLATIN_GOGUSLUK = armor("platin_gogusluk", ModArmorMaterials.PLATIN, EquipmentType.CHESTPLATE, false);
	public static final Item PLATIN_PANTOLON = armor("platin_pantolon", ModArmorMaterials.PLATIN, EquipmentType.LEGGINGS, false);
	public static final Item PLATIN_BOTLAR = armor("platin_botlar", ModArmorMaterials.PLATIN, EquipmentType.BOOTS, false);

	// Warden Oku: yay/arbaletle atılır, Karanlık verir
	public static final Item WARDEN_OKU = register("warden_oku", WardenOkuItem::new, new Item.Settings());

	// Mavi Kuvars (BVA Diyarı'na özel maden) ve aletleri
	private static final ToolMaterial K = ModToolMaterial.MAVI_KUVARS;
	public static final Item MAVI_KUVARS = register("mavi_kuvars", Item::new, new Item.Settings());
	public static final Item MAVI_KUVARS_KILICI = register("mavi_kuvars_kilici", Item::new,
			new Item.Settings().sword(K, 3.0f, -2.4f));
	public static final Item MAVI_KUVARS_KAZMASI = register("mavi_kuvars_kazmasi", Item::new,
			new Item.Settings().pickaxe(K, 1.0f, -2.8f));
	public static final Item MAVI_KUVARS_BALTASI = register("mavi_kuvars_baltasi", s -> new AxeItem(K, 5.0f, -3.0f, s),
			new Item.Settings());
	public static final Item MAVI_KUVARS_KUREGI = register("mavi_kuvars_kuregi", s -> new ShovelItem(K, 1.5f, -3.0f, s),
			new Item.Settings());
	public static final Item MAVI_KUVARS_CAPASI = register("mavi_kuvars_capasi", s -> new HoeItem(K, -3.5f, 0.0f, s),
			new Item.Settings());

	public static final Item WARDEN_GOLEM_CEKIRDEGI = register("warden_golem_cekirdegi", WardenGolemCekirdegiItem::new,
			new Item.Settings().maxCount(16).fireproof());

	public static final Item MAVI_CREEPER_SPAWN_EGG = egg("mavi_creeper_spawn_egg", ModEntities.MAVI_CREEPER);
	public static final Item KIRMIZI_WARDEN_SPAWN_EGG = egg("kirmizi_warden_spawn_egg", ModEntities.KIRMIZI_WARDEN);
	public static final Item WARDEN_GOLEM_SPAWN_EGG = egg("warden_golem_spawn_egg", ModEntities.WARDEN_GOLEM);
	public static final Item BEYAZ_WARDEN_SPAWN_EGG = egg("beyaz_warden_spawn_egg", ModEntities.BEYAZ_WARDEN);
	public static final Item WARDEN_KOYUN_SPAWN_EGG = egg("warden_koyun_spawn_egg", ModEntities.WARDEN_KOYUN);
	public static final Item WARDEN_INEK_SPAWN_EGG = egg("warden_inek_spawn_egg", ModEntities.WARDEN_INEK);
	public static final Item WARDEN_DOMUZ_SPAWN_EGG = egg("warden_domuz_spawn_egg", ModEntities.WARDEN_DOMUZ);

	private ModItems() {
	}

	private static Item armor(String name, ArmorMaterial material, EquipmentType type, boolean fireproof) {
		Item.Settings s = new Item.Settings().armor(material, type);
		return register(name, Item::new, fireproof ? s.fireproof() : s);
	}

	private static Item disk(String name, float hasar, float hiz, boolean yakar) {
		Item.Settings s = new Item.Settings().maxCount(16);
		return register(name, set -> new DiskItem(hasar, hiz, yakar, set), yakar ? s.fireproof() : s);
	}

	private static Item egg(String name, EntityType<?> type) {
		return register(name, SpawnEggItem::new, new Item.Settings().spawnEgg(type));
	}

	private static Item register(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
		RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, WardenMod.id(name));
		return Registry.register(Registries.ITEM, key, factory.apply(settings.registryKey(key)));
	}

	public static void init() {
	}
}

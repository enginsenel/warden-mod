package com.engin.silahmodu.item;

import com.engin.silahmodu.SilahModu;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Rarity;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public final class ModEsyalar {
	public static final Map<Silah, SilahItem> SILAHLAR = new EnumMap<>(Silah.class);
	public static final Map<String, Item> MUHIMMAT = new LinkedHashMap<>();
	private static final List<Item> DIGER = new ArrayList<>();
	private static final Map<String, String> MUHIMMAT_ADI = Map.of("tabanca_mermisi", "Tabanca Mermisi",
			"tufek_mermisi", "Tüfek Mermisi", "fisek", "Pompalı Fişeği", "nisanci_mermisi", "Nişancı Mermisi",
			"roket", "Roket", "bomba_mermisi", "Bomba Mermisi", "yakit_tupu", "Yakıt Tüpü",
			"enerji_hucresi", "Enerji Hücresi");

	private ModEsyalar() {
	}

	private static <T extends Item> T kayit(String ad, Function<Item.Settings, T> f, Item.Settings s) {
		RegistryKey<Item> k = RegistryKey.of(RegistryKeys.ITEM, SilahModu.id(ad));
		return Registry.register(Registries.ITEM, k, f.apply(s.registryKey(k)));
	}

	private static Text satir(String s, Formatting renk) {
		return Text.literal(s).styled(x -> x.withItalic(false).withColor(renk));
	}

	private static String sayi(float f) {
		return f == (int) f ? Integer.toString((int) f) : Float.toString(f);
	}

	public static Item muhimmat(Silah s) {
		return MUHIMMAT.get(s.muhimmat);
	}

	public static void kaydet() {
		for (Silah s : Silah.values()) {
			String hasar = sayi(s.hasar) + (s.sacma > 1 ? " x " + s.sacma + " saçma" : "");
			List<Text> aciklama = List.of(
					satir(s.tur.ad + (s.otomatik ? " (otomatik)" : ""), Formatting.GRAY),
					satir("Hasar: " + hasar, Formatting.RED),
					satir("Şarjör: " + s.sarjor, Formatting.GOLD),
					satir("Mermi: " + MUHIMMAT_ADI.get(s.muhimmat), Formatting.YELLOW));
			Rarity n = s.tur == Silah.Tur.AGIR || s.tur == Silah.Tur.OZEL ? Rarity.EPIC
					: s.tur == Silah.Tur.NISANCI || s.tur == Silah.Tur.MAKINELI ? Rarity.RARE : Rarity.COMMON;
			SILAHLAR.put(s, kayit(s.id, set -> new SilahItem(s, set), new Item.Settings().maxCount(1).rarity(n)
					.component(SilahModu.SARJOR, s.sarjor)
					.component(DataComponentTypes.LORE, new LoreComponent(aciklama))));
		}
		for (String m : new String[] {"tabanca_mermisi", "tufek_mermisi", "fisek", "nisanci_mermisi", "roket",
				"bomba_mermisi", "yakit_tupu", "enerji_hucresi"}) {
			MUHIMMAT.put(m, kayit(m, Item::new, new Item.Settings().maxCount(m.equals("roket") ? 16 : 64)));
		}
		for (String m : new String[] {"namlu", "silah_govdesi", "kabza"}) {
			DIGER.add(kayit(m, Item::new, new Item.Settings()));
		}
		DIGER.add(kayit("cete_uyesi_spawn_egg", SpawnEggItem::new, new Item.Settings().spawnEgg(SilahModu.CETE_UYESI)));

		Registry.register(Registries.ITEM_GROUP, SilahModu.id("silahlar"), FabricItemGroup.builder()
				.displayName(Text.translatable("itemGroup.silahmodu"))
				.icon(() -> new ItemStack(SILAHLAR.get(Silah.PIYADE_TUFEGI)))
				.entries((ctx, e) -> {
					SILAHLAR.values().forEach(e::add);
					MUHIMMAT.values().forEach(e::add);
					DIGER.forEach(e::add);
				}).build());
	}
}

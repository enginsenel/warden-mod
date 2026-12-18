package com.bva.wardenmod.item;

import com.bva.wardenmod.WardenMod;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;

/**
 * Alet malzemeleri.
 * WARDEN : netherite'ten güçlü (kılıç 10 hasar, 3000 dayanıklılık)
 * PLATIN : elmastan güçlü (kılıç 9 hasar, 1800 dayanıklılık)
 */
public final class ModToolMaterial {
	public static final TagKey<Item> WARDEN_TAMIR = TagKey.of(RegistryKeys.ITEM, WardenMod.id("warden_tamir"));
	public static final TagKey<Item> PLATIN_TAMIR = TagKey.of(RegistryKeys.ITEM, WardenMod.id("platin_tamir"));

	public static final ToolMaterial WARDEN = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
			3000, 11.0f, 6.0f, 20, WARDEN_TAMIR);
	public static final ToolMaterial PLATIN = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
			1800, 8.5f, 5.0f, 18, PLATIN_TAMIR);

	// Mavi Kuvars: sadece BVA Diyarı'nda çıkar. Elmas seviyesinde, daha hızlı ve dayanıklı.
	public static final TagKey<Item> KUVARS_TAMIR = TagKey.of(RegistryKeys.ITEM, WardenMod.id("kuvars_tamir"));
	public static final ToolMaterial MAVI_KUVARS = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
			1600, 9.5f, 3.5f, 22, KUVARS_TAMIR);

	private ModToolMaterial() {
	}
}

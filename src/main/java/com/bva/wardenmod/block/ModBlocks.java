package com.bva.wardenmod.block;

import com.bva.wardenmod.WardenMod;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import java.util.function.Function;

public final class ModBlocks {
	public static final Block WARDEN_OZU_BLOGU = registerWithItem("warden_ozu_blogu", Block::new,
			AbstractBlock.Settings.create()
					.mapColor(MapColor.CYAN)
					.strength(50.0f, 1200.0f)
					.requiresTool()
					.luminance(state -> 7)
					.sounds(BlockSoundGroup.SCULK_CATALYST));

	// BVA Diyarı'nda bulunur. Kırılınca içindeki Warden Ruhu özgür kalır.
	public static final Block OLU_RUH_BLOGU = registerWithItem("olu_ruh_blogu", Block::new,
			AbstractBlock.Settings.create()
					.mapColor(MapColor.BLACK)
					.strength(3.0f, 6.0f)
					.luminance(state -> 5)
					.dropsNothing()
					.sounds(BlockSoundGroup.SCULK_SHRIEKER));

	public static final Block PLATIN_CEVHERI = registerWithItem("platin_cevheri",
			s -> new ExperienceDroppingBlock(UniformIntProvider.create(2, 5), s), AbstractBlock.Settings.create()
					.mapColor(MapColor.STONE_GRAY)
					.strength(3.5f, 3.0f)
					.requiresTool()
					.sounds(BlockSoundGroup.STONE));
	public static final Block DERIN_PLATIN_CEVHERI = registerWithItem("derin_platin_cevheri",
			s -> new ExperienceDroppingBlock(UniformIntProvider.create(2, 5), s), AbstractBlock.Settings.create()
					.mapColor(MapColor.DEEPSLATE_GRAY)
					.strength(5.0f, 3.0f)
					.requiresTool()
					.sounds(BlockSoundGroup.DEEPSLATE));

	// Sadece BVA Diyarı'nda oluşan, hafif parlayan Mavi Kuvars cevheri
	public static final Block MAVI_KUVARS_CEVHERI = registerWithItem("mavi_kuvars_cevheri",
			s -> new ExperienceDroppingBlock(UniformIntProvider.create(3, 7), s), AbstractBlock.Settings.create()
					.mapColor(MapColor.LIGHT_BLUE)
					.strength(4.0f, 4.0f)
					.luminance(state -> 4)
					.requiresTool()
					.sounds(BlockSoundGroup.AMETHYST_BLOCK));

	public static final Block WARDEN_PORTALI = register("warden_portali", WardenPortalBlock::new,
			AbstractBlock.Settings.create()
					.mapColor(MapColor.LIGHT_BLUE)
					.noCollision()
					.strength(-1.0f)
					.luminance(state -> 12)
					.nonOpaque()
					.dropsNothing()
					.sounds(BlockSoundGroup.GLASS)
					.pistonBehavior(PistonBehavior.BLOCK));

	private ModBlocks() {
	}

	private static RegistryKey<Block> key(String name) {
		return RegistryKey.of(RegistryKeys.BLOCK, WardenMod.id(name));
	}

	private static Block register(String name, Function<AbstractBlock.Settings, Block> factory,
			AbstractBlock.Settings settings) {
		return Registry.register(Registries.BLOCK, key(name), factory.apply(settings.registryKey(key(name))));
	}

	private static Block registerWithItem(String name, Function<AbstractBlock.Settings, Block> factory,
			AbstractBlock.Settings settings) {
		Block block = register(name, factory, settings);
		RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, WardenMod.id(name));
		Registry.register(Registries.ITEM, itemKey, new BlockItem(block,
				new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey().fireproof()));
		return block;
	}

	public static void init() {
	}
}

package com.bva.wardenmod;

import com.bva.wardenmod.block.ModBlocks;
import com.bva.wardenmod.entity.ModEntities;
import com.bva.wardenmod.item.ModArmorMaterials;
import com.bva.wardenmod.item.ModItems;
import com.bva.wardenmod.world.BvaSpawner;
import com.bva.wardenmod.world.PortalHelper;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.GenerationStep;
import com.bva.wardenmod.world.RuhHandler;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.world.ServerWorld;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class WardenMod implements ModInitializer {
	public static final String MOD_ID = "wardenmod";

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModArmorMaterials.init();
		ModBlocks.init();
		ModEntities.init();
		ModItems.init();

		ItemGroup group = FabricItemGroup.builder()
				.icon(() -> new ItemStack(ModItems.WARDEN_OZU))
				.displayName(Text.translatable("itemGroup.wardenmod"))
				.entries((context, entries) -> {
					entries.add(ModItems.WARDEN_OZU);
					entries.add(ModBlocks.WARDEN_OZU_BLOGU);
					entries.add(ModBlocks.OLU_RUH_BLOGU);
					entries.add(ModItems.WARDEN_KILICI);
					entries.add(ModItems.WARDEN_KAZMASI);
					entries.add(ModItems.WARDEN_BALTASI);
					entries.add(ModItems.WARDEN_CAPASI);
					entries.add(ModItems.WARDEN_KASKI);
					entries.add(ModItems.WARDEN_GOGUSLUGU);
					entries.add(ModItems.WARDEN_PANTOLONU);
					entries.add(ModItems.WARDEN_BOTLARI);
					entries.add(ModItems.BAKIR_DISK);
					entries.add(ModItems.ALTIN_DISK);
					entries.add(ModItems.DEMIR_DISK);
					entries.add(ModItems.ELMAS_DISK);
					entries.add(ModItems.NETHERITE_DISK);
					entries.add(ModItems.MAVI_KUVARS_DISK);
					entries.add(ModBlocks.PLATIN_CEVHERI);
					entries.add(ModBlocks.DERIN_PLATIN_CEVHERI);
					entries.add(ModItems.HAM_PLATIN);
					entries.add(ModItems.PLATIN_KULCESI);
					entries.add(ModItems.PLATIN_KILIC);
					entries.add(ModItems.PLATIN_KASK);
					entries.add(ModItems.PLATIN_GOGUSLUK);
					entries.add(ModItems.PLATIN_PANTOLON);
					entries.add(ModItems.PLATIN_BOTLAR);
					entries.add(ModItems.WARDEN_OKU);
					entries.add(ModBlocks.MAVI_KUVARS_CEVHERI);
					entries.add(ModItems.MAVI_KUVARS);
					entries.add(ModItems.MAVI_KUVARS_KILICI);
					entries.add(ModItems.MAVI_KUVARS_KAZMASI);
					entries.add(ModItems.MAVI_KUVARS_BALTASI);
					entries.add(ModItems.MAVI_KUVARS_KUREGI);
					entries.add(ModItems.MAVI_KUVARS_CAPASI);
					entries.add(ModItems.WARDEN_GOLEM_CEKIRDEGI);
					entries.add(ModItems.WARDEN_GOLEM_SPAWN_EGG);
					entries.add(ModItems.KIRMIZI_WARDEN_SPAWN_EGG);
					entries.add(ModItems.MAVI_CREEPER_SPAWN_EGG);
					entries.add(ModItems.BEYAZ_WARDEN_SPAWN_EGG);
					entries.add(ModItems.WARDEN_KOYUN_SPAWN_EGG);
					entries.add(ModItems.WARDEN_INEK_SPAWN_EGG);
					entries.add(ModItems.WARDEN_DOMUZ_SPAWN_EGG);
				})
				.build();
		Registry.register(Registries.ITEM_GROUP, id("warden_esyalari"), group);

		PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
			if (state.isOf(ModBlocks.OLU_RUH_BLOGU) && world instanceof ServerWorld serverWorld) {
				RuhHandler.ruhuSerbestBirak(serverWorld, player, pos);
			}
		});

		// Platin cevheri normal dünyanın yeraltında oluşur
		BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Feature.UNDERGROUND_ORES,
				RegistryKey.of(RegistryKeys.PLACED_FEATURE, id("platin_cevheri")));

		ServerTickEvents.END_SERVER_TICK.register(PortalHelper::tick);
		ServerTickEvents.END_WORLD_TICK.register(BvaSpawner::tick);
	}
}

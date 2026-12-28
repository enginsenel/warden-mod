package com.engin.silahmodu;

import com.engin.silahmodu.ag.Paketler;
import com.engin.silahmodu.cete.CeteUyesi;
import com.engin.silahmodu.cete.CeteYonetici;
import com.engin.silahmodu.item.ModEsyalar;
import com.engin.silahmodu.savas.Ates;
import com.engin.silahmodu.savas.MermiEntity;
import com.mojang.serialization.Codec;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.component.ComponentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class SilahModu implements ModInitializer {
	public static final String MOD_ID = "silahmodu";
	public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);

	/** Silahın şarjöründeki mermi sayısı. */
	public static final ComponentType<Integer> SARJOR = Registry.register(Registries.DATA_COMPONENT_TYPE, id("sarjor"),
			ComponentType.<Integer>builder().codec(Codec.INT).packetCodec(PacketCodecs.VAR_INT).build());

	public static final EntityType<CeteUyesi> CETE_UYESI = varlik("cete_uyesi",
			EntityType.Builder.create(CeteUyesi::new, SpawnGroup.MONSTER).dimensions(0.6f, 1.95f).eyeHeight(1.7f)
					.maxTrackingRange(8));
	public static final EntityType<MermiEntity> MERMI = varlik("roket",
			EntityType.Builder.<MermiEntity>create(MermiEntity::new, SpawnGroup.MISC).dimensions(0.35f, 0.35f)
					.maxTrackingRange(8).trackingTickInterval(2));

	private static final Map<String, SoundEvent> SESLER = new HashMap<>();

	public static Identifier id(String yol) {
		return Identifier.of(MOD_ID, yol);
	}

	private static <T extends Entity> EntityType<T> varlik(String ad, EntityType.Builder<T> b) {
		RegistryKey<EntityType<?>> k = RegistryKey.of(RegistryKeys.ENTITY_TYPE, id(ad));
		return Registry.register(Registries.ENTITY_TYPE, k, b.build(k));
	}

	public static SoundEvent ses(String ad) {
		return SESLER.get(ad);
	}

	@Override
	public void onInitialize() {
		for (String s : new String[] {"tabanca", "smg", "tufek", "pompali", "nisanci", "makineli", "susturucu", "roket",
				"bombaatar", "alev", "lazer", "doldur", "bos", "kafadan", "cete_alarm"}) {
			SESLER.put(s, Registry.register(Registries.SOUND_EVENT, id(s), SoundEvent.of(id(s))));
		}
		FabricDefaultAttributeRegistry.register(CETE_UYESI, CeteUyesi.ozellikler());
		ModEsyalar.kaydet();
		Paketler.kaydet();
		Ates.kaydet();
		CeteYonetici.kaydet();
		LOG.info("Silah Modu yüklendi: {} silah", ModEsyalar.SILAHLAR.size());
	}
}

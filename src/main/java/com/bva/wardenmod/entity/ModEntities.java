package com.bva.wardenmod.entity;

import com.bva.wardenmod.WardenMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public final class ModEntities {
	public static final EntityType<BeyazWardenEntity> BEYAZ_WARDEN = register("beyaz_warden",
			EntityType.Builder.create(BeyazWardenEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 2.9f)
					.makeFireImmune()
					.maxTrackingRange(16));

	public static final EntityType<WardenRuhuEntity> WARDEN_RUHU = register("warden_ruhu",
			EntityType.Builder.create(WardenRuhuEntity::new, SpawnGroup.MISC)
					.dimensions(0.9f, 2.9f)
					.makeFireImmune()
					.maxTrackingRange(16));

	public static final EntityType<DiskEntity> DISK = register("disk",
			EntityType.Builder.<DiskEntity>create(DiskEntity::new, SpawnGroup.MISC)
					.dimensions(0.3f, 0.3f)
					.maxTrackingRange(4)
					.trackingTickInterval(10));

	public static final EntityType<KirmiziWardenEntity> KIRMIZI_WARDEN = register("kirmizi_warden",
			EntityType.Builder.create(KirmiziWardenEntity::new, SpawnGroup.MONSTER)
					.dimensions(0.9f, 2.9f)
					.makeFireImmune()
					.maxTrackingRange(16));

	public static final EntityType<WardenGolemEntity> WARDEN_GOLEM = register("warden_golem",
			EntityType.Builder.create(WardenGolemEntity::new, SpawnGroup.MISC)
					.dimensions(1.4f, 2.7f)
					.makeFireImmune()
					.maxTrackingRange(10));

	public static final EntityType<MaviCreeperEntity> MAVI_CREEPER = register("mavi_creeper",
			EntityType.Builder.create(MaviCreeperEntity::new, SpawnGroup.MONSTER)
					.dimensions(0.6f, 1.7f)
					.maxTrackingRange(8));

	public static final EntityType<WardenOkuEntity> WARDEN_OKU = register("warden_oku",
			EntityType.Builder.<WardenOkuEntity>create(WardenOkuEntity::new, SpawnGroup.MISC)
					.dimensions(0.5f, 0.5f)
					.eyeHeight(0.13f)
					.maxTrackingRange(4)
					.trackingTickInterval(20));

	public static final EntityType<WardenKoyunEntity> WARDEN_KOYUN = register("warden_koyun",
			EntityType.Builder.create(WardenKoyunEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 1.3f).maxTrackingRange(10));
	public static final EntityType<WardenInekEntity> WARDEN_INEK = register("warden_inek",
			EntityType.Builder.create(WardenInekEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 1.4f).maxTrackingRange(10));
	public static final EntityType<WardenDomuzEntity> WARDEN_DOMUZ = register("warden_domuz",
			EntityType.Builder.create(WardenDomuzEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 0.9f).maxTrackingRange(10));

	private ModEntities() {
	}

	private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
		RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, WardenMod.id(name));
		return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
	}

	public static void init() {
		FabricDefaultAttributeRegistry.register(BEYAZ_WARDEN, WardenEntity.addAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_RUHU, WardenEntity.addAttributes());
		FabricDefaultAttributeRegistry.register(KIRMIZI_WARDEN, KirmiziWardenEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_GOLEM, WardenGolemEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(MAVI_CREEPER, MaviCreeperEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_KOYUN, SheepEntity.createSheepAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_INEK, CowEntity.createCowAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_DOMUZ, PigEntity.createPigAttributes());
	}
}

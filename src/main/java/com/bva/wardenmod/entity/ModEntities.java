package com.bva.wardenmod.entity;

import com.bva.wardenmod.WardenMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModEntities {
	public static final EntityType<BeyazWardenEntity> BEYAZ_WARDEN = Registry.register(
			Registries.ENTITY_TYPE,
			WardenMod.id("beyaz_warden"),
			EntityType.Builder.create(BeyazWardenEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 2.9f)
					.makeFireImmune()
					.maxTrackingRange(16)
					.build("beyaz_warden"));

	public static final EntityType<WardenRuhuEntity> WARDEN_RUHU = Registry.register(
			Registries.ENTITY_TYPE,
			WardenMod.id("warden_ruhu"),
			EntityType.Builder.create(WardenRuhuEntity::new, SpawnGroup.MISC)
					.dimensions(0.9f, 2.9f)
					.makeFireImmune()
					.maxTrackingRange(16)
					.build("warden_ruhu"));

	public static final EntityType<DiskEntity> DISK = Registry.register(
			Registries.ENTITY_TYPE,
			WardenMod.id("disk"),
			EntityType.Builder.<DiskEntity>create(DiskEntity::new, SpawnGroup.MISC)
					.dimensions(0.3f, 0.3f)
					.maxTrackingRange(4)
					.trackingTickInterval(10)
					.build("disk"));

	public static final EntityType<WardenKoyunEntity> WARDEN_KOYUN = Registry.register(Registries.ENTITY_TYPE,
			WardenMod.id("warden_koyun"),
			EntityType.Builder.create(WardenKoyunEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 1.3f).maxTrackingRange(10).build("warden_koyun"));
	public static final EntityType<WardenInekEntity> WARDEN_INEK = Registry.register(Registries.ENTITY_TYPE,
			WardenMod.id("warden_inek"),
			EntityType.Builder.create(WardenInekEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 1.4f).maxTrackingRange(10).build("warden_inek"));
	public static final EntityType<WardenDomuzEntity> WARDEN_DOMUZ = Registry.register(Registries.ENTITY_TYPE,
			WardenMod.id("warden_domuz"),
			EntityType.Builder.create(WardenDomuzEntity::new, SpawnGroup.CREATURE)
					.dimensions(0.9f, 0.9f).maxTrackingRange(10).build("warden_domuz"));

	private ModEntities() {
	}

	public static void init() {
		FabricDefaultAttributeRegistry.register(BEYAZ_WARDEN, WardenEntity.addAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_RUHU, WardenEntity.addAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_KOYUN, SheepEntity.createSheepAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_INEK, CowEntity.createCowAttributes());
		FabricDefaultAttributeRegistry.register(WARDEN_DOMUZ, PigEntity.createPigAttributes());
	}
}

package com.bva.wardenmod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

/** Warden Domuz: parlayan burunlu sculk domuzu. Eyer takılıp binilebilir. */
public class WardenDomuzEntity extends PigEntity {
	public WardenDomuzEntity(EntityType<? extends PigEntity> type, World world) {
		super(type, world);
	}

	public WardenDomuzEntity createChild(ServerWorld world, PassiveEntity entity) {
		return ModEntities.WARDEN_DOMUZ.create(world, SpawnReason.BREEDING);
	}
}

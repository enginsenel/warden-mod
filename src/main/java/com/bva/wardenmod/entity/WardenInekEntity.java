package com.bva.wardenmod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

/** Warden İnek: koyu sculk renginde, üzerinde parlayan camgöbeği benekler olan inek. Sağılabilir. */
public class WardenInekEntity extends CowEntity {
	public WardenInekEntity(EntityType<? extends CowEntity> type, World world) {
		super(type, world);
	}

	public WardenInekEntity createChild(ServerWorld world, PassiveEntity entity) {
		return ModEntities.WARDEN_INEK.create(world, SpawnReason.BREEDING);
	}
}

package com.bva.wardenmod.entity;

import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.DyeColor;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

/** Warden Koyun: yünü her zaman camgöbeği renkte doğar. Kırkılabilir. */
public class WardenKoyunEntity extends SheepEntity {
	public WardenKoyunEntity(EntityType<? extends SheepEntity> type, World world) {
		super(type, world);
		this.setColor(DyeColor.CYAN);
	}

	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason,
			@Nullable EntityData entityData) {
		EntityData data = super.initialize(world, difficulty, spawnReason, entityData);
		this.setColor(DyeColor.CYAN);
		return data;
	}

	public WardenKoyunEntity createChild(ServerWorld world, PassiveEntity entity) {
		WardenKoyunEntity yavru = ModEntities.WARDEN_KOYUN.create(world, SpawnReason.BREEDING);
		if (yavru != null) {
			yavru.setColor(DyeColor.CYAN);
		}
		return yavru;
	}
}

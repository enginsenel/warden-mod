package com.bva.wardenmod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

/** Warden Ruhu: Ölü Ruh Bloğu kırılınca çıkar, gökyüzüne yükselip kaybolur. */
public class WardenRuhuEntity extends BeyazWardenEntity {
	private static final int LIFETIME = 80;

	public WardenRuhuEntity(EntityType<? extends WardenEntity> type, World world) {
		super(type, world);
		this.setNoGravity(true);
		this.setAiDisabled(true);
		this.setInvulnerable(true);
		this.setSilent(true);
	}

	@Override
	public void tick() {
		super.tick();
		this.setPosition(this.getX(), this.getY() + 0.07, this.getZ());
		this.setYaw(this.getYaw() + 6.0f);
		this.setBodyYaw(this.getYaw());
		this.setHeadYaw(this.getYaw());

		if (this.getEntityWorld() instanceof ServerWorld world) {
			if (this.age % 3 == 0) {
				world.spawnParticles(ParticleTypes.SOUL, this.getX(), this.getY() + 1.0, this.getZ(),
						2, 0.4, 0.8, 0.4, 0.01);
			}
			if (this.age > LIFETIME) {
				world.spawnParticles(ParticleTypes.SCULK_SOUL, this.getX(), this.getY() + 1.5, this.getZ(),
						40, 0.5, 1.0, 0.5, 0.05);
				this.discard();
			}
		}
	}

	public boolean isPushable() {
		return false;
	}

	public boolean canImmediatelyDespawn(double distanceSquared) {
		return true;
	}
}

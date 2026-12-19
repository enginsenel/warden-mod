package com.bva.wardenmod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

/**
 * Kırmızı Warden: normal warden'dan daha güçlü ve öfkeli.
 * 700 can, 36 hasar, ateşe dayanıklı; vurduğu şeyi ateşe verir.
 */
public class KirmiziWardenEntity extends WardenEntity {
	public KirmiziWardenEntity(EntityType<? extends WardenEntity> type, World world) {
		super(type, world);
	}

	public static DefaultAttributeContainer.Builder createAttributes() {
		return WardenEntity.addAttributes()
				.add(EntityAttributes.MAX_HEALTH, 700.0)
				.add(EntityAttributes.ATTACK_DAMAGE, 36.0)
				.add(EntityAttributes.MOVEMENT_SPEED, 0.33);
	}

	@Override
	public boolean tryAttack(ServerWorld world, Entity target) {
		boolean vurdu = super.tryAttack(world, target);
		if (vurdu) {
			target.setOnFireFor(6.0f);
			world.spawnParticles(ParticleTypes.FLAME, target.getX(), target.getBodyY(0.5), target.getZ(),
					20, 0.4, 0.6, 0.4, 0.02);
		}
		return vurdu;
	}

	@Override
	protected void mobTick(ServerWorld world) {
		super.mobTick(world);
		if (this.age % 10 == 0) {
			world.spawnParticles(ParticleTypes.SMALL_FLAME, this.getX(), this.getBodyY(0.6), this.getZ(),
					2, 0.4, 0.8, 0.4, 0.0);
		}
	}
}

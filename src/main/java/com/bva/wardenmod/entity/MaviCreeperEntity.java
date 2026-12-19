package com.bva.wardenmod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

/**
 * Mavi Creeper: BVA Diyarı'nın creeper'ı.
 * Biraz daha hızlı; patlayınca etrafa Karanlık ve Yavaşlık bulutu yayar.
 */
public class MaviCreeperEntity extends CreeperEntity {
	public MaviCreeperEntity(EntityType<? extends CreeperEntity> type, World world) {
		super(type, world);
	}

	public static DefaultAttributeContainer.Builder createAttributes() {
		return CreeperEntity.createCreeperAttributes()
				.add(EntityAttributes.MOVEMENT_SPEED, 0.3);
	}

	@Override
	protected void mobTick(ServerWorld world) {
		super.mobTick(world);
		// Patlama bulutu creeper'ın üstündeki efektlerden oluşur:
		// görünmez Karanlık + Yavaşlık taşır, patlayınca bunlar etrafa yayılır.
		if (this.age % 100 == 0) {
			this.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 200, 0, true, false));
			this.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 1, true, false));
		}
		if (this.age % 15 == 0) {
			world.spawnParticles(ParticleTypes.SCULK_SOUL, this.getX(), this.getBodyY(0.7), this.getZ(),
					1, 0.3, 0.4, 0.3, 0.01);
		}
	}
}

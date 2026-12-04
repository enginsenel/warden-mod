package com.bva.wardenmod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Unit;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

/**
 * Beyaz Warden: BVA Diyarı'nın barışçıl warden'ı.
 * Hiç sinirlenmez, kimseye saldırmaz, karanlık vermez ve yere gömülüp kaybolmaz.
 */
public class BeyazWardenEntity extends WardenEntity {
	public BeyazWardenEntity(EntityType<? extends WardenEntity> type, World world) {
		super(type, world);
	}

	// Öfke hiç artmaz -> asla saldırmaz
	public void increaseAngerAt(@Nullable Entity entity, int amount, boolean listening) {
	}

	public boolean isValidTarget(@Nullable Entity entity) {
		return false;
	}

	public void updateAttackTarget(LivingEntity target) {
	}

	@Override
	protected void mobTick() {
		super.mobTick();
		// Toprağa gömülüp kaybolmasın
		this.getBrain().remember(MemoryModuleType.DIG_COOLDOWN, Unit.INSTANCE, 1200L);
		// Normal warden'ın verdiği Karanlık efektini kaldır
		if ((this.age + this.getId()) % 120 == 0) {
			for (PlayerEntity player : this.getWorld().getEntitiesByClass(PlayerEntity.class,
					this.getBoundingBox().expand(24), p -> true)) {
				if (player.hasStatusEffect(StatusEffects.DARKNESS)) {
					player.removeStatusEffect(StatusEffects.DARKNESS);
				}
			}
		}
	}

	// Barışçıl zorlukta da silinmesin
	public boolean isDisallowedInPeaceful() {
		return false;
	}

	// Oyuncu uzaklaşınca yok olabilsin (dünya dolmasın)
	public boolean canImmediatelyDespawn(double distanceSquared) {
		return distanceSquared > 96 * 96;
	}
}

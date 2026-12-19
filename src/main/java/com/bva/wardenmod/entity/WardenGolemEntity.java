package com.bva.wardenmod.entity;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/**
 * Warden Golem: oyuncuyu koruyan, sculk'tan yapılmış golem.
 * Demir golemden çok güçlü; uzaktaki düşmanlara Sonic Boom atar.
 * Beyaz Warden'lara, Warden Ruhlarına ve oyunculara saldırmaz.
 */
public class WardenGolemEntity extends IronGolemEntity {
	private static final int BOOM_BEKLEME = 80;   // 4 saniye
	private static final float BOOM_HASAR = 14.0f;
	private int boomSayac = 40;

	public WardenGolemEntity(EntityType<? extends IronGolemEntity> type, World world) {
		super(type, world);
	}

	public static DefaultAttributeContainer.Builder createAttributes() {
		return IronGolemEntity.createIronGolemAttributes()
				.add(EntityAttributes.MAX_HEALTH, 250.0)
				.add(EntityAttributes.ATTACK_DAMAGE, 24.0)
				.add(EntityAttributes.MOVEMENT_SPEED, 0.3)
				.add(EntityAttributes.FOLLOW_RANGE, 32.0);
	}

	@Override
	public boolean canTarget(LivingEntity target) {
		if (target instanceof PlayerEntity || target instanceof WardenGolemEntity) {
			return false;
		}
		if (target instanceof BeyazWardenEntity) {
			return false; // Beyaz Warden ve Warden Ruhu dost
		}
		return super.canTarget(target);
	}

	@Override
	protected void mobTick(ServerWorld world) {
		super.mobTick(world);
		if (boomSayac > 0) {
			boomSayac--;
			return;
		}
		LivingEntity hedef = this.getTarget();
		if (hedef == null || !hedef.isAlive()) {
			return;
		}
		double mesafe = this.squaredDistanceTo(hedef);
		if (mesafe < 4 * 4 || mesafe > 16 * 16 || !this.canSee(hedef)) {
			return;
		}
		sonicBoom(world, hedef);
		boomSayac = BOOM_BEKLEME;
	}

	private void sonicBoom(ServerWorld world, LivingEntity hedef) {
		Vec3d start = this.getEntityPos().add(0, 1.8, 0);
		Vec3d fark = hedef.getEntityPos().add(0, hedef.getHeight() / 2, 0).subtract(start);
		Vec3d yon = fark.normalize();
		int adim = (int) Math.ceil(fark.length());
		Set<LivingEntity> vurulan = new HashSet<>();
		for (int i = 1; i <= adim; i++) {
			Vec3d p = start.add(yon.multiply(i));
			world.spawnParticles(ParticleTypes.SONIC_BOOM, p.x, p.y, p.z, 1, 0.0, 0.0, 0.0, 0.0);
			for (LivingEntity e : world.getEntitiesByClass(LivingEntity.class, new Box(p, p).expand(1.0),
					e -> e != this && e.isAlive() && this.canTarget(e))) {
				if (vurulan.add(e)) {
					e.damage(world, world.getDamageSources().sonicBoom(this), BOOM_HASAR);
					e.addVelocity(yon.x * 1.2, 0.3, yon.z * 1.2);
					e.velocityModified = true;
				}
			}
		}
		world.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ENTITY_WARDEN_SONIC_BOOM,
				SoundCategory.NEUTRAL, 2.0f, 1.1f);
	}
}

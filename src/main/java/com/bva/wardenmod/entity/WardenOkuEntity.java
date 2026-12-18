package com.bva.wardenmod.entity;

import com.bva.wardenmod.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

/**
 * Warden Oku: normal oktan iki kat hasar verir, vurduğu canlıyı
 * Karanlık ve Yavaşlık ile çarpar, çarptığı yerde küçük bir sonic boom patlar.
 */
public class WardenOkuEntity extends PersistentProjectileEntity {
	private static final double HASAR = 4.0; // normal ok 2.0

	public WardenOkuEntity(EntityType<? extends WardenOkuEntity> type, World world) {
		super(type, world);
		this.setDamage(HASAR);
	}

	public WardenOkuEntity(World world, LivingEntity owner, ItemStack stack, @Nullable ItemStack weapon) {
		super(ModEntities.WARDEN_OKU, owner, world, stack, weapon);
		this.setDamage(HASAR);
	}

	public WardenOkuEntity(World world, double x, double y, double z, ItemStack stack, @Nullable ItemStack weapon) {
		super(ModEntities.WARDEN_OKU, x, y, z, world, stack, weapon);
		this.setDamage(HASAR);
	}

	@Override
	public void tick() {
		super.tick();
		World w = this.getEntityWorld();
		if (w.isClient() && this.getVelocity().lengthSquared() > 0.05 && this.random.nextInt(2) == 0) {
			w.addParticleClient(ParticleTypes.SCULK_SOUL, this.getX(), this.getY(), this.getZ(), 0.0, 0.02, 0.0);
		}
	}

	@Override
	protected void onHit(LivingEntity target) {
		super.onHit(target);
		target.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 120, 0), this.getEffectCause());
		target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 1), this.getEffectCause());
		if (this.getEntityWorld() instanceof ServerWorld sw) {
			sw.spawnParticles(ParticleTypes.SONIC_BOOM, target.getX(), target.getBodyY(0.5), target.getZ(),
					1, 0.0, 0.0, 0.0, 0.0);
			sw.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.ENTITY_WARDEN_SONIC_BOOM,
					SoundCategory.PLAYERS, 0.6f, 1.6f);
		}
	}

	@Override
	protected ItemStack getDefaultItemStack() {
		return new ItemStack(ModItems.WARDEN_OKU);
	}
}

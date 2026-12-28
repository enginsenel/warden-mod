package com.engin.silahmodu.savas;

import com.engin.silahmodu.SilahModu;
import com.engin.silahmodu.cete.CeteUyesi;
import com.engin.silahmodu.item.ModEsyalar;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

/** Roket ve bombaatar mermisi. Patlar ama blokları kırmaz. */
public class MermiEntity extends ThrownItemEntity {
	private float guc = 3f;

	public MermiEntity(EntityType<? extends MermiEntity> type, World world) {
		super(type, world);
	}

	public MermiEntity(World world, LivingEntity sahip, ItemStack stack, float guc) {
		super(SilahModu.MERMI, sahip, world, stack);
		this.guc = guc;
	}

	@Override
	protected Item getDefaultItem() {
		return ModEsyalar.MUHIMMAT.get("roket");
	}

	private boolean roket() {
		return this.getStack().isOf(ModEsyalar.MUHIMMAT.get("roket"));
	}

	@Override
	protected double getGravity() {
		return roket() ? 0.004 : 0.05;
	}

	@Override
	protected boolean canHit(Entity e) {
		return super.canHit(e) && !(this.getOwner() instanceof CeteUyesi && e instanceof CeteUyesi);
	}

	@Override
	public void tick() {
		super.tick();
		World w = this.getEntityWorld();
		if (w.isClient()) {
			w.addParticleClient(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.15, this.getZ(), 0, 0, 0);
			if (roket()) {
				w.addParticleClient(ParticleTypes.FLAME, this.getX(), this.getY() + 0.15, this.getZ(), 0, 0, 0);
			}
		} else if (this.age > 100) {
			patla();
		}
	}

	@Override
	protected void onCollision(HitResult hit) {
		super.onCollision(hit);
		patla();
	}

	private void patla() {
		if (this.getEntityWorld() instanceof ServerWorld sw && !this.isRemoved()) {
			sw.createExplosion(this, this.getX(), this.getY(), this.getZ(), guc, World.ExplosionSourceType.NONE);
			this.discard();
		}
	}
}

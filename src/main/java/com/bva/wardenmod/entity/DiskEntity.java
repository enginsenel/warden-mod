package com.bva.wardenmod.entity;

import com.bva.wardenmod.item.DiskItem;
import com.bva.wardenmod.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

/** Havada uçan disk. */
public class DiskEntity extends ThrownItemEntity {
	public DiskEntity(EntityType<? extends DiskEntity> type, World world) {
		super(type, world);
	}

	public DiskEntity(World world, LivingEntity owner) {
		super(ModEntities.DISK, owner, world);
	}

	@Override
	protected Item getDefaultItem() {
		return ModItems.DEMIR_DISK;
	}

	// Diskler daha düz uçsun
	public double getGravity() {
		return 0.012;
	}

	private DiskItem disk() {
		return this.getStack().getItem() instanceof DiskItem d ? d : (DiskItem) ModItems.DEMIR_DISK;
	}

	@Override
	protected void onEntityHit(EntityHitResult hit) {
		super.onEntityHit(hit);
		Entity hedef = hit.getEntity();
		DiskItem d = disk();
		hedef.damage(this.getDamageSources().thrown(this, this.getOwner()), d.hasar);
		if (d.yakar) {
			hedef.setOnFireFor(4);
		}
	}

	@Override
	protected void onCollision(HitResult hit) {
		super.onCollision(hit);
		if (!this.getWorld().isClient) {
			boolean yaratici = this.getOwner() instanceof PlayerEntity p && p.getAbilities().creativeMode;
			if (!yaratici) {
				this.dropStack(this.getStack().copyWithCount(1));
			}
			this.getWorld().sendEntityStatus(this, (byte) 3);
			this.discard();
		}
	}
}

package com.bva.wardenmod.entity;

import com.bva.wardenmod.item.DiskItem;
import com.bva.wardenmod.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

/** Havada uçan disk. */
public class DiskEntity extends ThrownItemEntity {
	public DiskEntity(EntityType<? extends DiskEntity> type, World world) {
		super(type, world);
	}

	public DiskEntity(World world, LivingEntity owner, ItemStack stack) {
		super(ModEntities.DISK, owner, world, stack);
	}

	@Override
	protected Item getDefaultItem() {
		return ModItems.DEMIR_DISK;
	}

	// Diskler daha düz uçsun
	protected double getGravity() {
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
		if (this.getEntityWorld() instanceof ServerWorld sw) {
			hedef.damage(sw, this.getDamageSources().thrown(this, this.getOwner()), d.hasar);
			if (d.yakar) {
				hedef.setOnFireFor(4);
			}
		}
	}

	@Override
	protected void onCollision(HitResult hit) {
		super.onCollision(hit);
		if (this.getEntityWorld() instanceof ServerWorld sw) {
			boolean yaratici = this.getOwner() instanceof PlayerEntity p && p.getAbilities().creativeMode;
			if (!yaratici) {
				this.dropStack(sw, this.getStack().copyWithCount(1));
			}
			sw.sendEntityStatus(this, (byte) 3);
			this.discard();
		}
	}
}

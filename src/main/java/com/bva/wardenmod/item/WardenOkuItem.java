package com.bva.wardenmod.item;

import com.bva.wardenmod.entity.WardenOkuEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

/** Yay ve arbaletle atılabilen Warden Oku. */
public class WardenOkuItem extends ArrowItem {
	public WardenOkuItem(Item.Settings settings) {
		super(settings);
	}

	@Override
	public PersistentProjectileEntity createArrow(World world, ItemStack stack, LivingEntity shooter,
			@Nullable ItemStack shotFrom) {
		return new WardenOkuEntity(world, shooter, stack.copyWithCount(1), shotFrom);
	}

	@Override
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
		WardenOkuEntity ok = new WardenOkuEntity(world, pos.getX(), pos.getY(), pos.getZ(), stack.copyWithCount(1), null);
		ok.pickupType = PersistentProjectileEntity.PickupPermission.ALLOWED;
		return ok;
	}
}

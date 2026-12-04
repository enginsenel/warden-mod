package com.bva.wardenmod.item;

import com.bva.wardenmod.entity.DiskEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

/** Fırlatılabilir disk. Sağ tıkla atılır, çarptığı yerde yere düşer ve geri alınabilir. */
public class DiskItem extends Item {
	public final float hasar;
	public final float hiz;
	public final boolean yakar;

	public DiskItem(float hasar, float hiz, boolean yakar, Settings settings) {
		super(settings);
		this.hasar = hasar;
		this.hiz = hiz;
		this.yakar = yakar;
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
		ItemStack stack = user.getStackInHand(hand);
		world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_SNOWBALL_THROW,
				SoundCategory.PLAYERS, 0.6f, 0.5f);
		if (!world.isClient) {
			DiskEntity disk = new DiskEntity(world, user);
			disk.setItem(stack.copyWithCount(1));
			disk.setVelocity(user, user.getPitch(), user.getYaw(), 0.0f, hiz, 0.5f);
			world.spawnEntity(disk);
		}
		user.getItemCooldownManager().set(this, 8);
		stack.decrementUnlessCreative(1, user);
		return TypedActionResult.success(stack, world.isClient());
	}
}

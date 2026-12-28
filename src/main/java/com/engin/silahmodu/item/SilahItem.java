package com.engin.silahmodu.item;

import com.engin.silahmodu.SilahModu;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class SilahItem extends Item {
	public final Silah silah;

	public SilahItem(Silah silah, Settings settings) {
		super(settings);
		this.silah = silah;
	}

	public static int mermi(ItemStack stack) {
		return stack.getOrDefault(SilahModu.SARJOR, 0);
	}

	public static void mermiAyarla(ItemStack stack, int n) {
		stack.set(SilahModu.SARJOR, Math.max(0, n));
	}

	/** Mermi azaldıkça silah elde zıplamasın. */
	@Override
	public boolean allowComponentsUpdateAnimation(PlayerEntity player, Hand hand, ItemStack oldStack, ItemStack newStack) {
		return false;
	}

	@Override
	public boolean canMine(ItemStack stack, BlockState state, World world, BlockPos pos, LivingEntity user) {
		return false;
	}

	@Override
	public boolean isItemBarVisible(ItemStack stack) {
		return mermi(stack) < silah.sarjor;
	}

	@Override
	public int getItemBarStep(ItemStack stack) {
		return MathHelper.clamp(Math.round(13f * mermi(stack) / silah.sarjor), 0, 13);
	}

	@Override
	public int getItemBarColor(ItemStack stack) {
		return mermi(stack) * 4 <= silah.sarjor ? 0xE04030 : 0xF0C040;
	}
}

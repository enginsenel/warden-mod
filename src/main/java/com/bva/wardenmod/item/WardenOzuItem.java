package com.bva.wardenmod.item;

import com.bva.wardenmod.world.PortalHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Warden Özü: Sculk çerçevesinin içine doğru sağ tıklanınca Warden Portalı'nı açar. */
public class WardenOzuItem extends Item {
	public WardenOzuItem(Settings settings) {
		super(settings);
	}

	@Override
	public ActionResult useOnBlock(ItemUsageContext context) {
		World world = context.getWorld();
		BlockPos clicked = context.getBlockPos();
		if (!PortalHelper.isFrame(world.getBlockState(clicked))) {
			return ActionResult.PASS;
		}
		BlockPos start = clicked.offset(context.getSide());
		if (!world.getBlockState(start).isAir()) {
			return ActionResult.PASS;
		}

		PortalHelper.Area area = PortalHelper.findPortalArea(world, start);
		if (area == null) {
			return ActionResult.PASS;
		}

		if (!world.isClient) {
			PortalHelper.fillPortal(world, area);
			world.playSound(null, start, SoundEvents.ENTITY_WARDEN_SONIC_BOOM, SoundCategory.BLOCKS, 1.0f, 1.0f);
			PlayerEntity player = context.getPlayer();
			if (player == null || !player.getAbilities().creativeMode) {
				context.getStack().decrement(1);
			}
		}
		return ActionResult.success(world.isClient);
	}
}

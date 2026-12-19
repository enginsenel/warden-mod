package com.bva.wardenmod.item;

import com.bva.wardenmod.entity.ModEntities;
import com.bva.wardenmod.entity.WardenGolemEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;

/** Yere sağ tıklayınca senin tarafında savaşan bir Warden Golem uyandırır. */
public class WardenGolemCekirdegiItem extends Item {
	public WardenGolemCekirdegiItem(Item.Settings settings) {
		super(settings);
	}

	@Override
	public ActionResult useOnBlock(ItemUsageContext context) {
		if (context.getWorld() instanceof ServerWorld world) {
			BlockPos pos = context.getBlockPos().offset(context.getSide());
			WardenGolemEntity golem = ModEntities.WARDEN_GOLEM.create(world, SpawnReason.MOB_SUMMONED);
			if (golem == null) {
				return ActionResult.FAIL;
			}
			golem.setPlayerCreated(true);
			float yaw = context.getPlayer() != null ? context.getPlayer().getYaw() + 180.0f : 0.0f;
			golem.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, yaw, 0.0f);
			world.spawnEntity(golem);
			world.spawnParticles(ParticleTypes.SCULK_SOUL, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
					30, 0.6, 1.0, 0.6, 0.05);
			world.playSound(null, pos, SoundEvents.ENTITY_WARDEN_EMERGE, SoundCategory.NEUTRAL, 1.0f, 1.2f);
			context.getStack().decrementUnlessCreative(1, context.getPlayer());
		}
		return ActionResult.SUCCESS;
	}
}

package com.bva.wardenmod.world;

import com.bva.wardenmod.entity.ModEntities;
import com.bva.wardenmod.entity.WardenRuhuEntity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;

/** Ölü Ruh Bloğu kırılınca Warden Ruhu çıkarır ve diyarın özgürlük sayacını artırır. */
public final class RuhHandler {
	private RuhHandler() {
	}

	public static void ruhuSerbestBirak(ServerWorld world, PlayerEntity player, BlockPos pos) {
		spawnRuh(world, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, player.getYaw() + 180.0f);
		world.spawnParticles(ParticleTypes.SCULK_SOUL, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
				30, 0.4, 0.4, 0.4, 0.05);
		world.playSound(null, pos, SoundEvents.BLOCK_SCULK_SHRIEKER_SHRIEK, SoundCategory.BLOCKS, 0.8f, 1.6f);

		if (!world.getRegistryKey().equals(PortalHelper.BVA_DIYARI)) {
			return;
		}
		OzgurlukState state = OzgurlukState.get(world);
		state.ozgurRuhlar++;
		state.markDirty();

		if (!state.diyarOzgur) {
			player.sendMessage(Text.literal("Özgür bırakılan Warden ruhları: " + state.ozgurRuhlar + "/" + OzgurlukState.HEDEF)
					.formatted(Formatting.AQUA), true);
		} else {
			player.sendMessage(Text.literal("Bir Warden ruhu daha özgür! (" + state.ozgurRuhlar + ")")
					.formatted(Formatting.AQUA), true);
		}

		if (!state.diyarOzgur && state.ozgurRuhlar >= OzgurlukState.HEDEF) {
			state.diyarOzgur = true;
			state.markDirty();
			diyarOzgur(world, player);
		}
	}

	private static void diyarOzgur(ServerWorld world, PlayerEntity hero) {
		for (ServerPlayerEntity p : world.getPlayers()) {
			p.sendMessage(Text.literal("★ BVA Diyarı özgür! Bütün Warden ruhları kurtuldu! ★")
					.formatted(Formatting.GOLD, Formatting.BOLD), false);
			world.playSound(null, p.getBlockPos(), SoundEvents.UI_TOAST_CHALLENGE_COMPLETE,
					SoundCategory.PLAYERS, 1.0f, 1.0f);
		}
		// Kutlama: kahramanın etrafından 8 ruh birden yükselir
		for (int i = 0; i < 8; i++) {
			double a = i * Math.PI / 4;
			spawnRuh(world, hero.getX() + Math.cos(a) * 4, hero.getY(), hero.getZ() + Math.sin(a) * 4,
					(float) Math.toDegrees(a));
		}
		ExperienceOrbEntity.spawn(world, hero.getEntityPos(), 200);
	}

	private static void spawnRuh(ServerWorld world, double x, double y, double z, float yaw) {
		WardenRuhuEntity ruh = ModEntities.WARDEN_RUHU.create(world, SpawnReason.MOB_SUMMONED);
		if (ruh != null) {
			ruh.refreshPositionAndAngles(x, y, z, yaw, 0.0f);
			world.spawnEntity(ruh);
		}
	}
}

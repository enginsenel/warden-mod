package com.bva.wardenmod.item;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Warden Kılıcı: sağ tıkla önündeki her şeye Sonic Boom atar. */
public class WardenKiliciItem extends SwordItem {
	private static final int MENZIL = 16;          // blok
	private static final float HASAR = 12.0f;      // zırhı deler, tıpkı Warden gibi
	private static final int BEKLEME = 40;         // 2 saniye

	public WardenKiliciItem(ToolMaterial material, Settings settings) {
		super(material, settings);
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
		ItemStack stack = user.getStackInHand(hand);
		if (world instanceof ServerWorld sw) {
			Vec3d start = user.getEyePos().subtract(0, 0.3, 0);
			Vec3d dir = user.getRotationVec(1.0f);
			Set<LivingEntity> vurulan = new HashSet<>();
			for (int i = 1; i <= MENZIL; i++) {
				Vec3d p = start.add(dir.multiply(i));
				sw.spawnParticles(ParticleTypes.SONIC_BOOM, p.x, p.y, p.z, 1, 0.0, 0.0, 0.0, 0.0);
				Box alan = new Box(p, p).expand(1.2);
				for (LivingEntity hedef : sw.getEntitiesByClass(LivingEntity.class, alan,
						e -> e != user && e.isAlive())) {
					if (vurulan.add(hedef)) {
						hedef.damage(sw.getDamageSources().sonicBoom(user), HASAR);
						hedef.addVelocity(dir.x * 1.5, 0.4, dir.z * 1.5);
						hedef.velocityModified = true;
					}
				}
			}
			sw.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_WARDEN_SONIC_BOOM,
					SoundCategory.PLAYERS, 2.0f, 1.0f);
			stack.damage(5, user, LivingEntity.getSlotForHand(hand));
		}
		user.getItemCooldownManager().set(this, BEKLEME);
		return TypedActionResult.success(stack, world.isClient());
	}
}

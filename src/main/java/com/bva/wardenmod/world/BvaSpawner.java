package com.bva.wardenmod.world;

import com.bva.wardenmod.entity.BeyazWardenEntity;
import com.bva.wardenmod.entity.KirmiziWardenEntity;
import com.bva.wardenmod.entity.MaviCreeperEntity;
import com.bva.wardenmod.entity.ModEntities;
import com.bva.wardenmod.entity.WardenDomuzEntity;
import com.bva.wardenmod.entity.WardenInekEntity;
import com.bva.wardenmod.entity.WardenKoyunEntity;
import com.bva.wardenmod.entity.WardenRuhuEntity;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;

/** BVA Diyarı'nda oyuncuların çevresinde Beyaz Warden'lar ve Warden hayvanları doğurur. */
public final class BvaSpawner {
	private static final int MAX_WARDEN = 3;
	private static final int MAX_HAYVAN = 8;

	private BvaSpawner() {
	}

	public static void tick(ServerWorld world) {
		if (!world.getRegistryKey().equals(PortalHelper.BVA_DIYARI) || world.getTime() % 200 != 0) {
			return;
		}
		Random random = world.getRandom();
		// Diyar özgür kalınca daha çok Beyaz Warden ortaya çıkar
		int maxWarden = OzgurlukState.get(world).diyarOzgur ? MAX_WARDEN * 2 : MAX_WARDEN;

		for (ServerPlayerEntity player : world.getPlayers()) {
			int wardenlar = world.getEntitiesByClass(BeyazWardenEntity.class,
					player.getBoundingBox().expand(48), e -> !(e instanceof WardenRuhuEntity)).size();
			if (wardenlar < maxWarden) {
				BlockPos pos = zeminBul(world, player, random, false);
				if (pos != null) {
					spawn(world, ModEntities.BEYAZ_WARDEN, pos, random);
				}
			}

			// Nadiren bir Kırmızı Warden ortaya çıkar (oyuncu başına en fazla 1)
			if (random.nextInt(10) == 0 && world.getEntitiesByClass(KirmiziWardenEntity.class,
					player.getBoundingBox().expand(64), e -> true).isEmpty()) {
				BlockPos pos = zeminBul(world, player, random, false);
				if (pos != null) {
					spawn(world, ModEntities.KIRMIZI_WARDEN, pos, random);
				}
			}

			// Mavi Creeper'lar (oyuncu başına en fazla 2)
			if (random.nextInt(3) == 0 && world.getEntitiesByClass(MaviCreeperEntity.class,
					player.getBoundingBox().expand(48), e -> true).size() < 2) {
				BlockPos pos = zeminBul(world, player, random, false);
				if (pos != null) {
					spawn(world, ModEntities.MAVI_CREEPER, pos, random);
				}
			}

			int hayvanlar = world.getEntitiesByClass(AnimalEntity.class, player.getBoundingBox().expand(48),
					e -> e instanceof WardenKoyunEntity || e instanceof WardenInekEntity
							|| e instanceof WardenDomuzEntity).size();
			if (hayvanlar < MAX_HAYVAN) {
				BlockPos pos = zeminBul(world, player, random, true);
				if (pos != null) {
					EntityType<? extends MobEntity> tur = switch (random.nextInt(3)) {
						case 0 -> ModEntities.WARDEN_KOYUN;
						case 1 -> ModEntities.WARDEN_INEK;
						default -> ModEntities.WARDEN_DOMUZ;
					};
					int adet = 2 + random.nextInt(2); // sürü halinde 2-3 hayvan
					for (int i = 0; i < adet; i++) {
						spawn(world, tur, pos.add(random.nextInt(3) - 1, 0, random.nextInt(3) - 1), random);
					}
				}
			}
		}
	}

	/** Portaldan gelen oyuncuyu 6 varlıktan oluşan bir karşılama grubu bekler. */
	private static final int KARSILAMA = 6;

	public static void karsilama(ServerWorld world, ServerPlayerEntity player) {
		int mevcut = world.getEntitiesByClass(MobEntity.class, player.getBoundingBox().expand(32),
				e -> (e instanceof BeyazWardenEntity && !(e instanceof WardenRuhuEntity))
						|| e instanceof WardenKoyunEntity || e instanceof WardenInekEntity
						|| e instanceof WardenDomuzEntity).size();
		int eksik = KARSILAMA - mevcut;
		if (eksik <= 0) {
			return; // zaten etrafta yeterince varlık var
		}
		List<EntityType<? extends MobEntity>> grup = List.of(
				ModEntities.BEYAZ_WARDEN, ModEntities.WARDEN_INEK, ModEntities.WARDEN_KOYUN,
				ModEntities.WARDEN_DOMUZ, ModEntities.WARDEN_INEK, ModEntities.WARDEN_KOYUN);
		Random random = world.getRandom();
		for (int i = 0; i < eksik; i++) {
			double aci = (Math.PI * 2 / KARSILAMA) * i + random.nextDouble() * 0.5;
			double mesafe = 5 + random.nextDouble() * 4;
			BlockPos pos = BlockPos.ofFloored(player.getX() + Math.cos(aci) * mesafe, player.getY(),
					player.getZ() + Math.sin(aci) * mesafe);
			spawn(world, grup.get(i % grup.size()), pos, random);
		}
	}

	private static BlockPos zeminBul(ServerWorld world, ServerPlayerEntity player, Random random, boolean cimen) {
		double angle = random.nextDouble() * Math.PI * 2;
		int dist = 20 + random.nextInt(16);
		int x = (int) Math.floor(player.getX() + Math.cos(angle) * dist);
		int z = (int) Math.floor(player.getZ() + Math.sin(angle) * dist);
		int y = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z);
		BlockPos pos = new BlockPos(x, y, z);
		if (!world.getFluidState(pos.down()).isEmpty() || world.getBlockState(pos.down()).isAir()) {
			return null;
		}
		if (cimen && !world.getBlockState(pos.down()).isOf(Blocks.GRASS_BLOCK)) {
			return null;
		}
		return pos;
	}

	private static void spawn(ServerWorld world, EntityType<? extends MobEntity> type, BlockPos pos, Random random) {
		int y = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());
		MobEntity mob = type.create(world, SpawnReason.MOB_SUMMONED);
		if (mob == null) {
			return;
		}
		mob.refreshPositionAndAngles(pos.getX() + 0.5, y, pos.getZ() + 0.5, random.nextFloat() * 360.0f, 0.0f);
		world.spawnEntity(mob);
	}
}

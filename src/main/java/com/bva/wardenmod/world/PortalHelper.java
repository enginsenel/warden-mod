package com.bva.wardenmod.world;

import com.bva.wardenmod.WardenMod;
import com.bva.wardenmod.block.ModBlocks;
import com.bva.wardenmod.block.WardenPortalBlock;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

public final class PortalHelper {
	public static final RegistryKey<World> BVA_DIYARI = RegistryKey.of(RegistryKeys.WORLD, WardenMod.id("bva_diyari"));

	private static final int MAX_PORTAL_SIZE = 100;
	private static final int COOLDOWN_TICKS = 100;
	private static final Map<UUID, Integer> LAST_USE = new HashMap<>();
	private static final Set<UUID> PENDING = new HashSet<>();

	private PortalHelper() {
	}

	/** Portal çerçevesi olabilecek bloklar. */
	public static boolean isFrame(BlockState state) {
		return state.isOf(Blocks.SCULK)
				|| state.isOf(Blocks.REINFORCED_DEEPSLATE)
				|| state.isOf(ModBlocks.WARDEN_OZU_BLOGU);
	}

	public record Area(Direction.Axis axis, List<BlockPos> blocks) {
	}

	/** Başlangıç noktasından itibaren her yanı çerçeveyle kapalı dikey bir boşluk arar. */
	public static Area findPortalArea(World world, BlockPos start) {
		for (Direction.Axis axis : new Direction.Axis[] {Direction.Axis.X, Direction.Axis.Z}) {
			List<BlockPos> area = flood(world, start, axis);
			if (area != null && area.size() >= 2) {
				return new Area(axis, area);
			}
		}
		return null;
	}

	private static List<BlockPos> flood(World world, BlockPos start, Direction.Axis axis) {
		Direction side1 = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
		Direction side2 = side1.getOpposite();
		Direction[] dirs = {Direction.UP, Direction.DOWN, side1, side2};

		List<BlockPos> air = new ArrayList<>();
		Set<BlockPos> visited = new HashSet<>();
		ArrayDeque<BlockPos> queue = new ArrayDeque<>();
		queue.add(start);
		visited.add(start);

		while (!queue.isEmpty()) {
			BlockPos pos = queue.poll();
			BlockState state = world.getBlockState(pos);
			if (state.isAir()) {
				air.add(pos);
				if (air.size() > MAX_PORTAL_SIZE) {
					return null; // çerçeve kapalı değil
				}
				for (Direction d : dirs) {
					BlockPos next = pos.offset(d);
					if (visited.add(next)) {
						queue.add(next);
					}
				}
			} else if (!isFrame(state)) {
				return null;
			}
		}
		return air;
	}

	public static void fillPortal(World world, Area area) {
		BlockState portal = ModBlocks.WARDEN_PORTALI.getDefaultState().with(WardenPortalBlock.AXIS, area.axis());
		for (BlockPos pos : area.blocks()) {
			world.setBlockState(pos, portal, Block.NOTIFY_LISTENERS);
		}
	}

	/** Portal bloğu çağırır; ışınlama güvenli olsun diye bir sonraki tick'te yapılır. */
	public static void requestTeleport(ServerPlayerEntity player) {
		int now = player.getEntityWorld().getServer().getTicks();
		Integer last = LAST_USE.get(player.getUuid());
		if (last != null && now - last < COOLDOWN_TICKS) {
			return;
		}
		LAST_USE.put(player.getUuid(), now);
		PENDING.add(player.getUuid());
	}

	public static void tick(MinecraftServer server) {
		if (PENDING.isEmpty()) {
			return;
		}
		List<UUID> list = new ArrayList<>(PENDING);
		PENDING.clear();
		for (UUID uuid : list) {
			ServerPlayerEntity player = server.getPlayerManager().getPlayer(uuid);
			if (player != null) {
				teleport(server, player);
			}
		}
	}

	private static void teleport(MinecraftServer server, ServerPlayerEntity player) {
		ServerWorld from = player.getEntityWorld();
		boolean goingHome = from.getRegistryKey().equals(BVA_DIYARI);
		ServerWorld to = goingHome ? server.getOverworld() : server.getWorld(BVA_DIYARI);
		if (to == null) {
			player.sendMessage(Text.literal("BVA Diyarı yüklenemedi!").formatted(Formatting.RED), false);
			return;
		}

		int x = player.getBlockX();
		int z = player.getBlockZ();
		double[] target = findExistingPortal(to, x, z);
		if (target == null) {
			target = buildReturnPortal(to, x, z);
		}

		player.teleport(to, target[0], target[1], target[2], Set.of(), player.getYaw(), player.getPitch(), true);
		to.playSound(null, BlockPos.ofFloored(target[0], target[1], target[2]),
				SoundEvents.ENTITY_WARDEN_EMERGE, SoundCategory.PLAYERS, 1.0f, 1.2f);
		if (!goingHome) {
			player.sendMessage(Text.literal("BVA Diyarı'na hoş geldin!").formatted(Formatting.AQUA), true);
			BvaSpawner.karsilama(to, player);
		}
	}

	/** Hedef dünyada yakında portal var mı? Varsa yanına çıkar. */
	private static double[] findExistingPortal(ServerWorld world, int cx, int cz) {
		int radius = 16;
		BlockPos.Mutable m = new BlockPos.Mutable();
		BlockPos best = null;
		double bestDist = Double.MAX_VALUE;
		for (int x = cx - radius; x <= cx + radius; x++) {
			for (int z = cz - radius; z <= cz + radius; z++) {
				for (int y = world.getBottomY(); y <= world.getTopYInclusive(); y++) {
					m.set(x, y, z);
					if (world.getBlockState(m).isOf(ModBlocks.WARDEN_PORTALI)) {
						double d = (x - cx) * (x - cx) + (z - cz) * (z - cz);
						if (d < bestDist) {
							bestDist = d;
							best = m.toImmutable();
						}
					}
				}
			}
		}
		if (best == null) {
			return null;
		}

		// Portalın en alt bloğunu bul
		BlockPos bottom = best;
		while (world.getBlockState(bottom.down()).isOf(ModBlocks.WARDEN_PORTALI)) {
			bottom = bottom.down();
		}
		Direction.Axis axis = world.getBlockState(bottom).get(WardenPortalBlock.AXIS);
		Direction side = axis == Direction.Axis.X ? Direction.SOUTH : Direction.EAST;
		for (Direction d : new Direction[] {side, side.getOpposite()}) {
			BlockPos p = bottom.offset(d);
			if (world.getBlockState(p).isAir() && world.getBlockState(p.up()).isAir()
					&& !world.getBlockState(p.down()).isAir()) {
				return new double[] {p.getX() + 0.5, p.getY(), p.getZ() + 0.5};
			}
		}
		return new double[] {bottom.getX() + 0.5, bottom.getY(), bottom.getZ() + 0.5};
	}

	/** Varılan yerde güvenli bir zemin ve dönüş portalı inşa eder. */
	private static double[] buildReturnPortal(ServerWorld world, int x, int z) {
		int top = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z);
		int gy = top - 1;
		if (gy <= world.getBottomY() + 1) {
			gy = 70;
		}
		gy = Math.min(gy, world.getTopYInclusive() - 8);

		BlockState air = Blocks.AIR.getDefaultState();
		BlockState frame = Blocks.REINFORCED_DEEPSLATE.getDefaultState();

		for (int dx = -1; dx <= 2; dx++) {
			for (int dz = -1; dz <= 2; dz++) {
				for (int dy = 1; dy <= 5; dy++) {
					world.setBlockState(new BlockPos(x + dx, gy + dy, z + dz), air);
				}
				world.setBlockState(new BlockPos(x + dx, gy, z + dz), frame);
			}
		}
		for (int dx = -1; dx <= 2; dx++) {
			world.setBlockState(new BlockPos(x + dx, gy + 4, z), frame);
		}
		for (int dy = 1; dy <= 3; dy++) {
			world.setBlockState(new BlockPos(x - 1, gy + dy, z), frame);
			world.setBlockState(new BlockPos(x + 2, gy + dy, z), frame);
		}
		BlockState portal = ModBlocks.WARDEN_PORTALI.getDefaultState().with(WardenPortalBlock.AXIS, Direction.Axis.X);
		for (int dx = 0; dx <= 1; dx++) {
			for (int dy = 1; dy <= 3; dy++) {
				world.setBlockState(new BlockPos(x + dx, gy + dy, z), portal, Block.NOTIFY_LISTENERS);
			}
		}
		return new double[] {x + 0.5, gy + 1, z + 1.5};
	}
}

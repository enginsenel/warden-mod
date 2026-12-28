package com.engin.silahmodu.cete;

import com.engin.silahmodu.SilahModu;
import com.engin.silahmodu.item.ModEsyalar;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Sohbete "çete" yazınca baskın başlatır, "çete dur" yazınca bitirir. */
public final class CeteYonetici {
	private static final Pattern DESEN = Pattern.compile("^[/!.]?(?:çete|cete)(?:ler)?\\s*(\\d+|dur|bitir|git)?[!.]*$");
	private static final int EN_FAZLA_CETE = 5;
	private static final List<Baskin> BASKINLAR = new ArrayList<>();

	private static final class Baskin {
		final UUID oyuncu;
		final Cete cete;
		final List<CeteUyesi> uyeler;
		final ServerBossBar cubuk;
		final int toplam;
		int olen;
		ServerPlayerEntity son;

		Baskin(ServerPlayerEntity p, Cete cete, List<CeteUyesi> uyeler) {
			this.oyuncu = p.getUuid();
			this.cete = cete;
			this.uyeler = uyeler;
			this.toplam = uyeler.size();
			this.cubuk = new ServerBossBar(Text.empty(), cete.cubuk, BossBar.Style.PROGRESS);
		}
	}

	private CeteYonetici() {
	}

	public static void kaydet() {
		ServerMessageEvents.CHAT_MESSAGE.register((mesaj, p, tur) -> {
			String s = mesaj.getSignedContent();
			MinecraftServer server = p.getEntityWorld().getServer();
			server.execute(() -> sohbet(p, s));
		});
		ServerTickEvents.END_SERVER_TICK.register(CeteYonetici::tick);
		ServerLifecycleEvents.SERVER_STOPPING.register(s -> temizle(null));
	}

	public static int aktif(ServerPlayerEntity p) {
		return (int) BASKINLAR.stream().filter(b -> b.oyuncu.equals(p.getUuid())).count();
	}

	private static void temizle(@Nullable UUID oyuncu) {
		BASKINLAR.removeIf(b -> {
			if (oyuncu != null && !b.oyuncu.equals(oyuncu)) {
				return false;
			}
			b.uyeler.forEach(CeteUyesi::discard);
			b.cubuk.clearPlayers();
			return true;
		});
	}

	private static void sohbet(ServerPlayerEntity p, String yazi) {
		// İ/I sorunu olmasın diye Türkçe küçük harf
		Matcher m = DESEN.matcher(yazi.trim().toLowerCase(Locale.forLanguageTag("tr")));
		if (!m.matches()) {
			return;
		}
		String ek = m.group(1);
		if (ek != null && !Character.isDigit(ek.charAt(0))) {
			temizle(p.getUuid());
			p.sendMessage(Text.literal("Çeteler çekildi.").formatted(Formatting.GRAY));
			return;
		}
		if (p.getEntityWorld().getDifficulty() == Difficulty.PEACEFUL) {
			p.sendMessage(Text.literal("Zorluk Huzurlu olduğu için çete gelemez. Ayarlardan Kolay ya da üstünü seç.").formatted(Formatting.RED));
			return;
		}
		int istenen = ek == null ? 1 : MathHelper.clamp(ek.length() > 3 ? 99 : Integer.parseInt(ek), 1, EN_FAZLA_CETE);
		int yer = EN_FAZLA_CETE - aktif(p);
		if (yer <= 0) {
			p.sendMessage(Text.literal("Zaten " + EN_FAZLA_CETE + " çete peşinde! Önce onları temizle ya da \"çete dur\" yaz.").formatted(Formatting.RED));
			return;
		}
		int gelen = 0;
		int bas = p.getRandom().nextInt(4);
		for (int i = 0; i < Math.min(istenen, yer); i++) {
			gelen += baslat(p, Cete.al(bas + i)) ? 1 : 0;
		}
		if (gelen == 0) {
			p.sendMessage(Text.literal("Çetenin gelebileceği boş bir yer yok. Daha açık bir alana çık.").formatted(Formatting.RED));
		} else if (p.isCreative() || p.isSpectator()) {
			p.sendMessage(Text.literal("Yaratıcı moddasın, çete sana saldırmaz. Savaşmak için: /gamemode survival").formatted(Formatting.YELLOW));
		}
	}

	private static boolean baslat(ServerPlayerEntity p, Cete cete) {
		ServerWorld w = p.getEntityWorld();
		Random r = p.getRandom();
		int adet = 6 + r.nextInt(3);
		List<CeteUyesi> uyeler = new ArrayList<>();
		double aci = r.nextDouble() * Math.PI * 2;
		for (int i = 0; i < adet; i++) {
			BlockPos yer = null;
			for (int d = 0; d < 40 && yer == null; d++) {
				// önce tek yönden, yer bulunamazsa her yönden ve daha yakından
				double a = d < 15 ? aci + (r.nextDouble() - 0.5) * 0.7 : r.nextDouble() * Math.PI * 2;
				double uz = d < 25 ? 20 + r.nextDouble() * 8 : 8 + r.nextDouble() * 10;
				yer = zemin(w, MathHelper.floor(p.getX() + Math.cos(a) * uz), p.getBlockY(), MathHelper.floor(p.getZ() + Math.sin(a) * uz));
			}
			if (yer == null) {
				continue;
			}
			CeteUyesi u = SilahModu.CETE_UYESI.create(w, SpawnReason.EVENT);
			if (u == null) {
				continue;
			}
			u.refreshPositionAndAngles(yer.getX() + 0.5, yer.getY(), yer.getZ() + 0.5, r.nextFloat() * 360f, 0f);
			u.initialize(w, w.getLocalDifficulty(yer), SpawnReason.EVENT, null);
			u.hazirla(cete, uyeler.isEmpty());
			if (w.spawnEntity(u)) {
				if (!p.isCreative() && !p.isSpectator()) {
					u.setTarget(p);
				}
				uyeler.add(u);
			}
		}
		if (uyeler.isEmpty()) {
			return false;
		}
		BASKINLAR.add(new Baskin(p, cete, uyeler));
		p.networkHandler.sendPacket(new SubtitleS2CPacket(Text.literal(uyeler.size() + " kişi geliyor!").formatted(Formatting.GRAY)));
		p.networkHandler.sendPacket(new TitleS2CPacket(Text.literal(cete.ad).formatted(cete.renk, Formatting.BOLD)));
		w.playSound(null, p.getX(), p.getY(), p.getZ(), SilahModu.ses("cete_alarm"), SoundCategory.HOSTILE, 0.8f, 1f);
		return true;
	}

	/** Oyuncunun yüksekliğine en yakın, üstünde iki blok boşluk olan zemin. */
	@Nullable
	private static BlockPos zemin(ServerWorld w, int x, int oy, int z) {
		for (int i = 0; i <= 24; i++) {
			int y = oy + ((i & 1) == 0 ? -(i / 2) : (i + 1) / 2);
			BlockPos b = new BlockPos(x, y, z);
			if (w.getBlockState(b.down()).isSideSolidFullSquare(w, b.down(), Direction.UP)
					&& w.getFluidState(b).isEmpty() && w.getFluidState(b.up()).isEmpty()
					&& w.isSpaceEmpty(SilahModu.CETE_UYESI.getDimensions().getBoxAt(x + 0.5, y, z + 0.5).stretch(0, 0.45, 0))) {
				return b;
			}
		}
		return null;
	}

	private static void tick(MinecraftServer server) {
		BASKINLAR.removeIf(b -> {
			ServerPlayerEntity p = server.getPlayerManager().getPlayer(b.oyuncu);
			if (p == null) {
				b.uyeler.forEach(CeteUyesi::discard);
				b.cubuk.clearPlayers();
				return true;
			}
			if (p != b.son) { // yeni baskın ya da oyuncu yeniden doğdu
				b.cubuk.clearPlayers();
				b.cubuk.addPlayer(p);
				b.son = p;
			}
			b.uyeler.removeIf(u -> {
				if (!u.isAlive()) {
					b.olen += u.isDead() ? 1 : 0;
					return true;
				}
				return u.isRemoved();
			});
			if (b.uyeler.isEmpty()) {
				b.cubuk.clearPlayers();
				if (b.olen > 0) {
					kazandi(p, b);
				}
				return true;
			}
			b.cubuk.setName(Text.literal(b.cete.ad + " - " + b.uyeler.size() + " kişi kaldı").formatted(b.cete.renk));
			b.cubuk.setPercent((float) b.uyeler.size() / b.toplam);
			return false;
		});
	}

	private static void kazandi(ServerPlayerEntity p, Baskin b) {
		p.networkHandler.sendPacket(new SubtitleS2CPacket(Text.literal("Ödül çantana eklendi").formatted(Formatting.GRAY)));
		p.networkHandler.sendPacket(new TitleS2CPacket(Text.literal("Çete temizlendi!").formatted(Formatting.GREEN, Formatting.BOLD)));
		for (ItemStack st : List.of(new ItemStack(Items.EMERALD, 5),
				new ItemStack(ModEsyalar.MUHIMMAT.get("tabanca_mermisi"), 32),
				new ItemStack(ModEsyalar.MUHIMMAT.get("tufek_mermisi"), 32))) {
			if (!p.giveItemStack(st)) {
				p.dropItem(st, false);
			}
		}
	}
}

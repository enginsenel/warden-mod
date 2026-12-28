package com.engin.silahmodu.savas;

import com.engin.silahmodu.SilahModu;
import com.engin.silahmodu.ag.Paketler;
import com.engin.silahmodu.cete.CeteUyesi;
import com.engin.silahmodu.item.ModEsyalar;
import com.engin.silahmodu.item.Silah;
import com.engin.silahmodu.item.SilahItem;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/** Atış, isabet ve şarjör değiştirme. Bütün hesap sunucuda yapılır. */
public final class Ates {
	private record Dolum(ItemStack stack, Silah silah, int bitis) {
	}

	private record Vurus(float hasar, boolean kafa) {
	}

	private static final Map<UUID, Dolum> DOLUMLAR = new HashMap<>();
	private static final Map<UUID, Integer> SONRAKI = new HashMap<>();

	private Ates() {
	}

	public static void kaydet() {
		ServerTickEvents.END_SERVER_TICK.register(Ates::tick);
		ServerLifecycleEvents.SERVER_STOPPED.register(s -> {
			DOLUMLAR.clear();
			SONRAKI.clear();
		});
	}

	// ---------- oyuncu ----------

	public static void oyuncuAtesi(ServerPlayerEntity p, boolean nisan) {
		ItemStack stack = p.getMainHandStack();
		if (!(stack.getItem() instanceof SilahItem item) || !p.isAlive() || p.isSpectator()
				|| DOLUMLAR.containsKey(p.getUuid())) {
			return;
		}
		Silah s = item.silah;
		int simdi = p.getEntityWorld().getServer().getTicks();
		int sonraki = SONRAKI.getOrDefault(p.getUuid(), 0);
		if (sonraki > simdi + 1) {
			return;
		}
		int mermi = SilahItem.mermi(stack);
		if (mermi <= 0) {
			SONRAKI.put(p.getUuid(), simdi + 8);
			doldur(p);
			return;
		}
		SONRAKI.put(p.getUuid(), Math.max(sonraki, simdi - 1) + s.bekleme);
		SilahItem.mermiAyarla(stack, mermi - 1);
		float sapma = nisan ? s.sapma * 0.4f : s.sapma + (s.tur == Silah.Tur.NISANCI ? 4f : 0f);
		if (p.isSprinting()) {
			sapma *= 1.4f;
		}
		atesEt(p.getEntityWorld(), p, s, p.getRotationVector(), sapma, 1f, 1000f);
	}

	private static int say(ServerPlayerEntity p, Item it) {
		int n = 0;
		for (int i = 0; i < p.getInventory().size(); i++) {
			ItemStack st = p.getInventory().getStack(i);
			if (st.isOf(it)) {
				n += st.getCount();
			}
		}
		return n;
	}

	public static void doldur(ServerPlayerEntity p) {
		ItemStack stack = p.getMainHandStack();
		if (!(stack.getItem() instanceof SilahItem item) || DOLUMLAR.containsKey(p.getUuid())
				|| SilahItem.mermi(stack) >= item.silah.sarjor) {
			return;
		}
		Item muh = ModEsyalar.muhimmat(item.silah);
		if (!p.isCreative() && say(p, muh) == 0) {
			ses(p.getEntityWorld(), p, "bos", 0.6f, 1f);
			p.sendMessage(Text.literal("Mermin yok: ").append(muh.getName()).append(" lazım").formatted(Formatting.RED), true);
			return;
		}
		int bitis = p.getEntityWorld().getServer().getTicks() + item.silah.dolum;
		DOLUMLAR.put(p.getUuid(), new Dolum(stack, item.silah, bitis));
		p.getItemCooldownManager().set(stack, item.silah.dolum);
		ses(p.getEntityWorld(), p, "doldur", 0.8f, 1f);
	}

	private static void tick(MinecraftServer server) {
		int simdi = server.getTicks();
		DOLUMLAR.entrySet().removeIf(e -> {
			ServerPlayerEntity p = server.getPlayerManager().getPlayer(e.getKey());
			Dolum d = e.getValue();
			if (p == null) {
				return true;
			}
			ItemStack el = p.getMainHandStack();
			if (!p.isAlive() || el != d.stack) {
				p.getItemCooldownManager().remove(p.getItemCooldownManager().getGroup(d.stack));
				return true; // silah değişti, dolum iptal
			}
			if (simdi < d.bitis) {
				return false;
			}
			int eksik = d.silah.sarjor - SilahItem.mermi(el);
			if (!p.isCreative()) {
				eksik = harca(p, ModEsyalar.muhimmat(d.silah), eksik);
			}
			SilahItem.mermiAyarla(el, SilahItem.mermi(el) + eksik);
			return true;
		});
	}

	private static int harca(ServerPlayerEntity p, Item it, int istenen) {
		int kalan = istenen;
		for (int i = 0; i < p.getInventory().size() && kalan > 0; i++) {
			ItemStack st = p.getInventory().getStack(i);
			if (st.isOf(it)) {
				int n = Math.min(kalan, st.getCount());
				st.decrement(n);
				kalan -= n;
			}
		}
		return istenen - kalan;
	}

	// ---------- ortak ----------

	private static void ses(ServerWorld w, Entity e, String ad, float guc, float perde) {
		w.playSound(null, e.getX(), e.getEyeY(), e.getZ(), SilahModu.ses(ad),
				e instanceof ServerPlayerEntity ? SoundCategory.PLAYERS : SoundCategory.HOSTILE, guc, perde);
	}

	private static Vec3d sap(Vec3d yon, float derece, Random r) {
		double k = Math.toRadians(derece) * 0.5;
		Vec3d yan = yon.crossProduct(new Vec3d(0, 1, 0));
		yan = yan.lengthSquared() < 1e-6 ? new Vec3d(1, 0, 0) : yan.normalize();
		Vec3d ust = yan.crossProduct(yon);
		return yon.add(yan.multiply(r.nextGaussian() * k)).add(ust.multiply(r.nextGaussian() * k)).normalize();
	}

	private static boolean vurulabilir(LivingEntity atan, Entity e) {
		return e != atan && e.isAlive() && e.canHit() && !e.isSpectator() && e != atan.getVehicle()
				&& !(atan instanceof CeteUyesi && e instanceof CeteUyesi);
	}

	/** @param carpan hasar çarpanı, @param tavan tek atışta en fazla hasar */
	public static void atesEt(ServerWorld w, LivingEntity atan, Silah s, Vec3d bakis, float sapma, float carpan, float tavan) {
		Random r = atan.getRandom();
		Vec3d goz = atan.getEyePos();
		Vec3d yan = bakis.crossProduct(new Vec3d(0, 1, 0));
		yan = yan.lengthSquared() < 1e-6 ? Vec3d.ZERO : yan.normalize();
		Vec3d namlu = goz.add(bakis.multiply(1.1)).add(yan.multiply(0.28)).add(0, -0.2, 0);
		float guc = s.ses.equals("susturucu") ? 0.5f : s.tur == Silah.Tur.NISANCI ? 3.5f : s.mod == Silah.Mod.ALEV ? 0.7f : 2f;
		if (s.mod != Silah.Mod.ALEV || atan.age % 4 < s.bekleme) {
			ses(w, atan, s.ses, guc, s.perde * (0.95f + r.nextFloat() * 0.1f));
		}
		switch (s.mod) {
			case ROKET, BOMBA -> {
				MermiEntity m = new MermiEntity(w, atan, new ItemStack(ModEsyalar.muhimmat(s)), s.hasar / 7f * Math.min(1f, carpan * 1.5f));
				Vec3d y = sap(bakis, sapma, r);
				m.setPosition(namlu.x, namlu.y, namlu.z);
				m.setVelocity(y.multiply(s.mod == Silah.Mod.ROKET ? 2.4 : 1.5));
				w.spawnEntity(m);
				w.spawnParticles(ParticleTypes.CLOUD, namlu.x, namlu.y, namlu.z, 8, 0.1, 0.1, 0.1, 0.05);
			}
			case ALEV -> alev(w, atan, s, bakis, namlu, carpan, r);
			default -> mermiler(w, atan, s, bakis, namlu, sapma, carpan, tavan, r);
		}
	}

	private static void alev(ServerWorld w, LivingEntity atan, Silah s, Vec3d bakis, Vec3d namlu, float carpan, Random r) {
		for (int i = 0; i < 7; i++) {
			Vec3d y = sap(bakis, 14, r);
			w.spawnParticles(i == 6 ? ParticleTypes.SMOKE : ParticleTypes.FLAME, namlu.x, namlu.y, namlu.z, 0, y.x, y.y, y.z,
					0.35 + r.nextDouble() * 0.3);
		}
		Vec3d goz = atan.getEyePos();
		for (LivingEntity e : w.getEntitiesByClass(LivingEntity.class, atan.getBoundingBox().expand(s.menzil),
				e -> vurulabilir(atan, e))) {
			Vec3d fark = e.getBoundingBox().getCenter().subtract(goz);
			double uzak = fark.length();
			if (uzak > s.menzil || (uzak > 1.5 && fark.normalize().dotProduct(bakis) < 0.93) || !atan.canSee(e)) {
				continue;
			}
			e.setOnFireFor(4f);
			hasarVer(w, atan, e, new Vurus(s.hasar * carpan, false));
		}
	}

	private static void mermiler(ServerWorld w, LivingEntity atan, Silah s, Vec3d bakis, Vec3d namlu, float sapma,
			float carpan, float tavan, Random r) {
		boolean lazer = s.mod == Silah.Mod.LAZER;
		Vec3d goz = atan.getEyePos();
		Map<Entity, Vurus> vurulan = new LinkedHashMap<>();
		if (!lazer) {
			w.spawnParticles(ParticleTypes.SMOKE, namlu.x, namlu.y, namlu.z, 2, 0.02, 0.02, 0.02, 0.01);
			w.spawnParticles(ParticleTypes.SMALL_FLAME, namlu.x, namlu.y, namlu.z, 1, 0.01, 0.01, 0.01, 0.005);
		}
		for (int i = 0; i < s.sacma; i++) {
			Vec3d yon = sap(bakis, sapma, r);
			Vec3d son = goz.add(yon.multiply(s.menzil));
			BlockHitResult blok = w.raycast(new RaycastContext(goz, son, RaycastContext.ShapeType.COLLIDER,
					RaycastContext.FluidHandling.NONE, atan));
			if (blok.getType() != HitResult.Type.MISS) {
				son = blok.getPos();
			}
			Box kutu = new Box(goz, son).expand(1.0);
			EntityHitResult eh = ProjectileUtil.getEntityCollision(w, atan, goz, son, kutu, e -> vurulabilir(atan, e), 0.12f);
			if (eh != null) {
				Entity e = eh.getEntity();
				Vec3d nokta = e.getBoundingBox().expand(0.12).raycast(goz, son).orElse(e.getBoundingBox().getCenter());
				son = nokta;
				boolean kafa = s.sacma == 1 && e instanceof LivingEntity && e.getHeight() > 1.2f
						&& nokta.y > e.getEyeY() - 0.24;
				float h = s.hasar * carpan * (kafa ? 1.75f : 1f);
				// pompalı uzakta zayıflar
				if (s.sacma > 1) {
					h *= (float) Math.max(0.3, 1.15 - goz.distanceTo(nokta) / s.menzil);
				}
				Vurus eski = vurulan.get(e);
				vurulan.put(e, new Vurus(h + (eski == null ? 0 : eski.hasar), kafa));
			} else if (blok.getType() != HitResult.Type.MISS) {
				w.spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, w.getBlockState(blok.getBlockPos())),
						son.x, son.y, son.z, 4, 0.05, 0.05, 0.05, 0.05);
			}
			iz(w, namlu, son, lazer, s.sacma > 1);
		}
		vurulan.forEach((e, v) -> hasarVer(w, atan, e, new Vurus(Math.min(tavan, v.hasar), v.kafa)));
	}

	private static void iz(ServerWorld w, Vec3d a, Vec3d b, boolean lazer, boolean seyrek) {
		Vec3d f = b.subtract(a);
		double uz = f.length();
		if (uz < 1.5) {
			return;
		}
		double adim = lazer ? 0.5 : seyrek ? 5 : Math.max(2.5, uz / 14);
		int say = (int) Math.min(lazer ? 160 : 16, uz / adim);
		for (int i = 1; i <= say; i++) {
			Vec3d p = a.add(f.multiply(i * adim / uz));
			if (lazer) {
				w.spawnParticles(new DustParticleEffect(0x3CFAF0, 0.8f), p.x, p.y, p.z, 1, 0, 0, 0, 0);
			} else {
				w.spawnParticles(ParticleTypes.CRIT, p.x, p.y, p.z, 0, f.x / uz, f.y / uz, f.z / uz, 0.6);
			}
		}
	}

	private static void hasarVer(ServerWorld w, LivingEntity atan, Entity hedef, Vurus v) {
		boolean oyuncu = atan instanceof ServerPlayerEntity;
		if (oyuncu) {
			hedef.timeUntilRegen = 0; // seri atışta her mermi işlesin
		}
		boolean canli = hedef.isAlive();
		boolean oldu = hedef.damage(w, w.getDamageSources().mobProjectile(atan, atan), v.hasar);
		if (oyuncu && oldu && hedef instanceof LivingEntity) {
			ServerPlayerEntity p = (ServerPlayerEntity) atan;
			int tur = canli && !hedef.isAlive() ? 2 : v.kafa ? 1 : 0;
			if (ServerPlayNetworking.canSend(p, Paketler.IsabetPaketi.ID)) {
				ServerPlayNetworking.send(p, new Paketler.IsabetPaketi(tur));
			}
			if (v.kafa) {
				ses(w, p, "kafadan", 0.5f, 1f);
			}
		}
	}

}

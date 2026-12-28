package com.engin.silahmodu.test;

import com.engin.silahmodu.SilahModu;
import com.engin.silahmodu.cete.CeteUyesi;
import com.engin.silahmodu.cete.CeteYonetici;
import com.engin.silahmodu.client.SilahModuClient;
import com.engin.silahmodu.item.ModEsyalar;
import com.engin.silahmodu.item.Silah;
import com.engin.silahmodu.item.SilahItem;
import com.engin.silahmodu.savas.Ates;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HuskEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

public class OyunTesti implements FabricClientGameTest {
	private static void log(String s) {
		SilahModu.LOG.info("[TEST] {}", s);
	}

	private static void kontrol(boolean b, String s) {
		SilahModu.LOG.info("[TEST] {} {}", b ? "GECTI" : "KALDI", s);
	}

	private static ServerPlayerEntity p(MinecraftServer s) {
		return s.getPlayerManager().getPlayerList().get(0);
	}

	private static List<CeteUyesi> cete(MinecraftServer s) {
		List<CeteUyesi> l = new ArrayList<>();
		for (var e : p(s).getEntityWorld().iterateEntities()) {
			if (e instanceof CeteUyesi u && u.isAlive()) {
				l.add(u);
			}
		}
		return l;
	}

	private static void ver(ClientGameTestContext c, TestServerContext s, String silah) {
		s.runCommand("clear @a");
		s.runCommand("item replace entity @a weapon.mainhand with silahmodu:" + silah);
		c.waitTicks(15);
	}

	private static void yaz(ClientGameTestContext c, String m) {
		c.runOnClient(mc -> mc.player.networkHandler.sendChatMessage(m));
	}

	@Override
	public void runTest(ClientGameTestContext c) {
		try (TestSingleplayerContext sp = c.worldBuilder().create()) {
			TestServerContext s = sp.getServer();
			sp.getClientWorld().waitForChunksRender();
			s.runCommand("time set noon");
			s.runCommand("difficulty normal");
			s.runCommand("gamerule doMobSpawning false");
			s.runCommand("gamerule sendCommandFeedback false");
			s.runCommand("gamemode creative @a");
			s.runCommand("tp @a 0.5 -60 0.5 0 0");
			s.computeOnServer(sv -> {
				long n = sv.getRecipeManager().values().stream().filter(r -> r.id().getValue().getNamespace().equals("silahmodu")).count();
				kontrol(n == 51, "tarif sayisi " + n);
				kontrol(ModEsyalar.SILAHLAR.size() == 40, "silah sayisi " + ModEsyalar.SILAHLAR.size());
				return null;
			});

			// --- 40 silahın her biri hedefi vuruyor mu ---
			for (Silah g : Silah.values()) {
				String sonuc = s.computeOnServer(sv -> {
					ServerPlayerEntity p = p(sv);
					ServerWorld w = p.getEntityWorld();
					HuskEntity h = EntityType.HUSK.create(w, SpawnReason.COMMAND);
					h.setAiDisabled(true);
					h.getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(500);
					h.setHealth(500);
					h.refreshPositionAndAngles(0.5, -60, 6.5, 180, 0);
					w.spawnEntity(h);
					Ates.atesEt(w, p, g, new Vec3d(0, -0.08, 1).normalize(), 0f, 1f, 1000f);
					return "";
				});
				c.waitTicks(12);
				s.runOnServer(sv -> {
					for (var e : p(sv).getEntityWorld().iterateEntities()) {
						if (e instanceof HuskEntity h) {
							float k = 500 - h.getHealth();
							kontrol(k > 0.5f, g.id + " hasar " + k);
							h.discard();
						}
					}
				});
			}
			s.runCommand("effect clear @a");

			// --- sol tık ateş, otomatik atış, R ile dolum ---
			ver(c, s, "piyade_tufegi");
			c.getInput().holdKeyFor(o -> o.attackKey, 20);
			c.waitTicks(3);
			int kalan = c.computeOnClient(mc -> SilahItem.mermi(mc.player.getMainHandStack()));
			kontrol(kalan < 27 && kalan > 18, "otomatik atis, sarjorde kalan " + kalan);
			c.getInput().pressKey(SilahModuClient.doldurTusu);
			c.waitTicks(10);
			c.takeScreenshot("dolum");
			c.waitTicks(50);
			kontrol(c.computeOnClient(mc -> SilahItem.mermi(mc.player.getMainHandStack())) == 30, "yaratici dolum");
			s.runCommand("gamemode survival @a");
			ver(c, s, "polis_tabancasi");
			s.runCommand("give @a silahmodu:tabanca_mermisi 10");
			for (int i = 0; i < 15; i++) {
				c.getInput().holdKeyFor(o -> o.attackKey, 1);
				c.waitTicks(5);
			}
			int bosMu = c.computeOnClient(mc -> SilahItem.mermi(mc.player.getMainHandStack()));
			kontrol(bosMu == 0, "tabanca tek tek bosaldi " + bosMu);
			c.getInput().holdKeyFor(o -> o.attackKey, 1);
			c.waitTicks(45);
			int dolu = c.computeOnClient(mc -> SilahItem.mermi(mc.player.getMainHandStack()));
			kontrol(dolu == 10, "bos sarjor kendiliginden doldu, 10 mermiyle " + dolu);
			s.runCommand("gamemode creative @a");

			// --- görüntüler ---
			s.runCommand("tp @a 0.5 -60 0.5 0 0");
			for (String g : new String[] {"polis_tabancasi", "altipatlar", "kompakt_smg", "piyade_tufegi", "pompali_tufek",
					"agir_nisanci", "doner_namlulu", "roketatar", "dortlu_roketatar", "alev_makinesi", "lazer_tufegi", "kisa_govdeli_tufek"}) {
				ver(c, s, g);
				c.takeScreenshot("el_" + g);
			}
			for (String g : new String[] {"polis_tabancasi", "piyade_tufegi", "kompakt_smg", "kisa_govdeli_tufek", "roketatar", "doner_namlulu", "altipatlar", "surgulu_nisanci"}) {
				ver(c, s, g);
				c.getInput().holdKey(o -> o.useKey);
				c.waitTicks(8);
				c.takeScreenshot("nisan_" + g);
				c.getInput().releaseKey(o -> o.useKey);
				c.waitTicks(6);
			}
			for (Perspective pr : new Perspective[] {Perspective.THIRD_PERSON_FRONT, Perspective.THIRD_PERSON_BACK}) {
				c.runOnClient(mc -> mc.options.setPerspective(pr));
				for (String g : new String[] {"polis_tabancasi", "piyade_tufegi", "roketatar"}) {
					ver(c, s, g);
					s.runCommand("tp @a 0.5 -60 0.5 " + (pr == Perspective.THIRD_PERSON_FRONT ? "0" : "40") + " 0");
					c.waitTicks(10);
					c.takeScreenshot("ucuncu_" + pr.name().toLowerCase() + "_" + g);
				}
			}
			c.runOnClient(mc -> mc.options.setPerspective(Perspective.FIRST_PERSON));

			// --- çete ---
			s.runCommand("tp @a 0.5 -60 0.5 0 0");
			yaz(c, "bizim çete çok iyi");
			c.waitTicks(10);
			kontrol(s.computeOnServer(sv -> cete(sv).size()) == 0, "normal cumlede cete gelmiyor");
			s.runCommand("gamemode survival @a");
			s.runCommand("effect give @a resistance 60 4 true");
			ver(c, s, "agir_makineli");
			yaz(c, "çete");
			c.waitTicks(25);
			int n = s.computeOnServer(sv -> cete(sv).size());
			kontrol(n >= 6 && n <= 8, "cete yazinca gelen " + n);
			s.runOnServer(sv -> {
				CeteUyesi u = cete(sv).get(0);
				p(sv).lookAt(net.minecraft.command.argument.EntityAnchorArgumentType.EntityAnchor.EYES, u.getEyePos());
				p(sv).networkHandler.requestTeleport(p(sv).getX(), p(sv).getY(), p(sv).getZ(), p(sv).getYaw(), p(sv).getPitch());
			});
			c.waitTicks(10);
			c.takeScreenshot("cete_geldi");
			s.runCommand("effect clear @a");
			s.runCommand("effect give @a instant_health 1 5 true");
			c.waitTicks(20);
			float once = s.computeOnServer(sv -> p(sv).getHealth());
			float enAz = once;
			int sure = 0;
			for (; sure < 400 && enAz > 0; sure += 10) {
				c.waitTicks(10);
				enAz = Math.min(enAz, s.computeOnServer(sv -> p(sv).getHealth()));
				if (sure == 60) {
					c.takeScreenshot("cete_savas");
				}
				if (sure == 60 || sure == 120 || sure == 200) {
					log("t=" + sure + " can=" + enAz);
				}
				if (enAz < 5) {
					break;
				}
			}
			kontrol(enAz < once, "cete oyuncuyu vuruyor, zirhsiz can 5in altina " + sure + " tick, can " + enAz);
			s.runCommand("effect give @a resistance 200 4 true");
			s.runCommand("effect give @a instant_health 1 5 true");
			// yakından bak
			s.runOnServer(sv -> {
				int i = 0;
				for (CeteUyesi u : cete(sv)) {
					u.setAiDisabled(true);
					u.setAttacking(i % 2 == 0);
					u.refreshPositionAndAngles(-3.5 + i * 1.3, -60, 5, 130, 0);
					u.setHeadYaw(180);
					u.setBodyYaw(180);
					i++;
				}
			});
			s.runCommand("clear @a");
			s.runCommand("tp @a 0.5 -60 0.5 0 0");
			c.waitTicks(30);
			c.takeScreenshot("cete_yakin");
			s.runCommand("kill @e[type=silahmodu:cete_uyesi]");
			c.waitTicks(10);
			kontrol(s.computeOnServer(sv -> CeteYonetici.aktif(p(sv))) == 0, "baskin bitti");
			kontrol(s.computeOnServer(sv -> p(sv).getInventory().count(Items.EMERALD)) >= 5, "odul geldi");
			c.takeScreenshot("cete_bitti");
			yaz(c, "ÇETE 3");
			c.waitTicks(20);
			kontrol(s.computeOnServer(sv -> CeteYonetici.aktif(p(sv))) == 3, "cete 3 yazinca uc cete");
			c.waitTicks(20);
			c.takeScreenshot("cete_uc");
			yaz(c, "çete dur");
			c.waitTicks(10);
			kontrol(s.computeOnServer(sv -> cete(sv).size()) == 0, "cete dur");

			// --- envanter ---
			s.runCommand("clear @a");
			s.runCommand("kill @e[type=item]");
			s.runOnServer(sv -> {
				int i = 0;
				for (var it : ModEsyalar.SILAHLAR.values()) {
					if (i < 36) {
						p(sv).getInventory().setStack(i++, new ItemStack(it));
					}
				}
			});
			c.waitTicks(5);
			c.getInput().pressKey(o -> o.inventoryKey);
			c.waitTicks(10);
			c.takeScreenshot("envanter");
			c.setScreen(() -> null);
			log("BITTI");
		}
	}
}

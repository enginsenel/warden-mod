package com.engin.silahmodu.client;

import com.engin.silahmodu.SilahModu;
import com.engin.silahmodu.ag.Paketler;
import com.engin.silahmodu.item.ModEsyalar;
import com.engin.silahmodu.item.Silah;
import com.engin.silahmodu.item.SilahItem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.event.client.player.ClientPreAttackCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class SilahModuClient implements ClientModInitializer {
	private static final Identifier DURBUN = Identifier.ofVanilla("textures/misc/spyglass_scope.png");
	public static KeyBinding doldurTusu;
	private static int bekle;
	private static int isabet;
	private static int isabetTuru;
	private static boolean birakildi = true;

	private static Silah eldeki(ClientPlayerEntity p) {
		return p != null && p.getMainHandStack().getItem() instanceof SilahItem i ? i.silah : null;
	}

	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(CeteUyesiRenderer.KATMAN, CeteUyesiRenderer::model);
		EntityRendererRegistry.register(SilahModu.CETE_UYESI, CeteUyesiRenderer::new);
		EntityRendererRegistry.register(SilahModu.MERMI, FlyingItemEntityRenderer::new);

		KeyBinding.Category kategori = KeyBinding.Category.create(SilahModu.id("genel"));
		doldurTusu = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.silahmodu.doldur", GLFW.GLFW_KEY_R, kategori));

		ClientPlayNetworking.registerGlobalReceiver(Paketler.IsabetPaketi.ID, (pk, ctx) -> {
			isabet = 6;
			isabetTuru = pk.tur();
		});

		// Sol tık: silah varken vurma/kırma yerine ateş
		ClientPreAttackCallback.EVENT.register((mc, p, tiklama) -> {
			Silah s = eldeki(p);
			if (s == null) {
				return false;
			}
			if (p.isSpectator()) {
				return true;
			}
			if ((s.otomatik || birakildi) && bekle <= 0) {
				ates(mc, p, s);
			}
			birakildi = false;
			return true;
		});

		ClientTickEvents.END_CLIENT_TICK.register(mc -> {
			if (bekle > 0) {
				bekle--;
			}
			if (isabet > 0) {
				isabet--;
			}
			ClientPlayerEntity p = mc.player;
			Silah s = eldeki(p);
			Nisan.tick(p != null && mc.currentScreen == null && mc.options.useKey.isPressed()
					&& !p.getItemCooldownManager().isCoolingDown(p.getMainHandStack()), s);
			if (!mc.options.attackKey.isPressed()) {
				birakildi = true;
			}
			while (doldurTusu.wasPressed()) {
				if (s != null) {
					ClientPlayNetworking.send(new Paketler.DoldurPaketi());
				}
			}
		});

		HudElementRegistry.replaceElement(VanillaHudElements.CROSSHAIR, eski -> (c, t) -> {
			if (Nisan.durbunde()) {
				durbun(c);
			} else {
				eski.render(c, t);
			}
			isabetCiz(c);
		});
		HudElementRegistry.addLast(SilahModu.id("mermi"), (c, t) -> mermiCiz(c));
	}

	private static void ates(MinecraftClient mc, ClientPlayerEntity p, Silah s) {
		ItemStack st = p.getMainHandStack();
		if (p.getItemCooldownManager().isCoolingDown(st)) {
			return;
		}
		ClientPlayNetworking.send(new Paketler.AtesPaketi(Nisan.oran(1f) > 0.9f));
		if (SilahItem.mermi(st) <= 0) {
			bekle = 8;
			return;
		}
		bekle = s.bekleme;
		float t = s.tepme * (Nisan.oran(1f) > 0.9f ? 0.7f : 1f);
		p.setPitch(Math.max(-90f, p.getPitch() - t * 0.8f));
		p.setYaw(p.getYaw() + (p.getRandom().nextFloat() - 0.5f) * t * 0.6f);
		Nisan.tep(0.6f + s.tepme * 0.7f);
	}

	private static void mermiCiz(DrawContext c) {
		MinecraftClient mc = MinecraftClient.getInstance();
		ClientPlayerEntity p = mc.player;
		Silah s = eldeki(p);
		if (s == null || mc.options.hudHidden || p.isSpectator()) {
			return;
		}
		ItemStack st = p.getMainHandStack();
		Item muh = ModEsyalar.muhimmat(s);
		int yedek = 0;
		for (int i = 0; i < p.getInventory().size(); i++) {
			ItemStack x = p.getInventory().getStack(i);
			yedek += x.isOf(muh) ? x.getCount() : 0;
		}
		int n = SilahItem.mermi(st);
		String a = Integer.toString(n);
		String b = " / " + (p.isCreative() ? "∞" : yedek);
		int w = mc.textRenderer.getWidth(a + b);
		int x = c.getScaledWindowWidth() - w - 28;
		int y = c.getScaledWindowHeight() - 24;
		c.fill(x - 6, y - 6, x + w + 24, y + 14, 0x70000000);
		c.drawTextWithShadow(mc.textRenderer, a, x, y, n * 4 <= s.sarjor ? 0xFFFF5040 : 0xFFFFFFFF);
		c.drawTextWithShadow(mc.textRenderer, b, x + mc.textRenderer.getWidth(a), y, 0xFFB0B0B0);
		c.drawItem(new ItemStack(muh), x + w + 5, y - 4);
		if (p.getItemCooldownManager().isCoolingDown(st)) {
			float k = 1f - p.getItemCooldownManager().getCooldownProgress(st, 0f);
			c.fill(x - 6, y + 14, x - 6 + Math.round((w + 30) * k), y + 16, 0xFFF0C040);
		}
	}

	private static void isabetCiz(DrawContext c) {
		if (isabet <= 0) {
			return;
		}
		int renk = isabetTuru == 2 ? 0xFFFF3030 : isabetTuru == 1 ? 0xFFFFD040 : 0xFFFFFFFF;
		int x = c.getScaledWindowWidth() / 2;
		int y = c.getScaledWindowHeight() / 2;
		for (int i = 4; i < 8; i++) {
			c.fill(x - i - 1, y - i - 1, x - i, y - i, renk);
			c.fill(x + i, y - i - 1, x + i + 1, y - i, renk);
			c.fill(x - i - 1, y + i, x - i, y + i + 1, renk);
			c.fill(x + i, y + i, x + i + 1, y + i + 1, renk);
		}
	}

	private static void durbun(DrawContext c) {
		int w = c.getScaledWindowWidth();
		int h = c.getScaledWindowHeight();
		int b = Math.min(w, h);
		int x = (w - b) / 2;
		int y = (h - b) / 2;
		c.drawTexture(RenderPipelines.GUI_TEXTURED, DURBUN, x, y, 0f, 0f, b, b, b, b);
		c.fill(0, 0, x, h, 0xFF000000);
		c.fill(x + b, 0, w, h, 0xFF000000);
		c.fill(x, 0, x + b, y, 0xFF000000);
		c.fill(x, y + b, x + b, h, 0xFF000000);
		int cx = w / 2;
		int cy = h / 2;
		int r = b * 2 / 5;
		c.fill(cx - r, cy, cx - 5, cy + 1, 0xFF000000);
		c.fill(cx + 6, cy, cx + r, cy + 1, 0xFF000000);
		c.fill(cx, cy - r, cx + 1, cy - 5, 0xFF000000);
		c.fill(cx, cy + 6, cx + 1, cy + r, 0xFF000000);
		c.fill(cx, cy, cx + 1, cy + 1, 0xFFFF2020);
	}
}

package com.engin.silahmodu.client;

import com.engin.silahmodu.item.Silah;
import com.engin.silahmodu.item.SilahItem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

/** Nişan alma ve geri tepme animasyonunun istemci durumu. */
public final class Nisan {
	private static float oran;
	private static float oncekiOran;
	private static float tepme;
	private static float oncekiTepme;
	private static float zoom = 1f;
	private static boolean durbunlu;
	private static float yukselt;

	private Nisan() {
	}

	static void tick(boolean basili, Silah s) {
		oncekiOran = oran;
		oncekiTepme = tepme;
		oran = MathHelper.clamp(oran + (basili && s != null ? 0.34f : -0.34f), 0f, 1f);
		tepme *= 0.55f;
		if (s != null) {
			zoom = s.zoom;
			yukselt = s.nisanY;
			durbunlu = s.durbunlu;
		} else {
			durbunlu = false;
		}
	}

	static void tep(float guc) {
		tepme = Math.min(6f, tepme + guc);
	}

	public static float oran(float td) {
		return MathHelper.lerp(td, oncekiOran, oran);
	}

	public static float yukselt() {
		return yukselt;
	}

	public static float tepme(float td) {
		return MathHelper.lerp(td, oncekiTepme, tepme);
	}

	public static float yakinlik(float td) {
		return 1f + (zoom - 1f) * oran(td);
	}

	public static float yakinlik() {
		return yakinlik(1f);
	}

	public static boolean durbunde() {
		MinecraftClient mc = MinecraftClient.getInstance();
		return durbunlu && oran >= 0.99f && mc.options.getPerspective().isFirstPerson()
				&& mc.player != null && mc.player.getMainHandStack().getItem() instanceof SilahItem;
	}
}

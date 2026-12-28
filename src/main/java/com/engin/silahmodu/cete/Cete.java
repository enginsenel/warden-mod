package com.engin.silahmodu.cete;

import net.minecraft.entity.boss.BossBar;
import net.minecraft.util.Formatting;

public enum Cete {
	KIZIL_KURTLAR("Kızıl Kurtlar", "Kızıl Kurt", "kizil_kurtlar", Formatting.RED, BossBar.Color.RED),
	KARA_YILANLAR("Kara Yılanlar", "Kara Yılan", "kara_yilanlar", Formatting.GREEN, BossBar.Color.GREEN),
	MAVI_KOPEKBALIKLARI("Mavi Köpekbalıkları", "Mavi Köpekbalığı", "mavi_kopekbaliklari", Formatting.BLUE, BossBar.Color.BLUE),
	ALTIN_AKREPLER("Altın Akrepler", "Altın Akrep", "altin_akrepler", Formatting.GOLD, BossBar.Color.YELLOW);

	public final String ad;
	public final String uye;
	public final String doku;
	public final Formatting renk;
	public final BossBar.Color cubuk;

	Cete(String ad, String uye, String doku, Formatting renk, BossBar.Color cubuk) {
		this.ad = ad;
		this.uye = uye;
		this.doku = doku;
		this.renk = renk;
		this.cubuk = cubuk;
	}

	public static Cete al(int i) {
		return values()[Math.floorMod(i, values().length)];
	}
}

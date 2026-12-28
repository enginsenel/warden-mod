package com.engin.silahmodu.item;

/** tools/silahlar.py tarafından üretilir: 40 silahın özellikleri. */
public enum Silah {
	CEP_TABANCASI("cep_tabancasi", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 4f, 5, 8, 22, 40, 2.0f, 1, 1.2f, 1.2f, false, "tabanca", 1.2f, false, 0.227f),
	POLIS_TABANCASI("polis_tabancasi", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 5f, 4, 15, 26, 48, 1.6f, 1, 1.3f, 1.25f, false, "tabanca", 1.0f, false, 0.227f),
	SUSTURUCULU_TABANCA("susturuculu_tabanca", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 5.5f, 5, 12, 26, 48, 1.2f, 1, 1.0f, 1.25f, false, "susturucu", 1.1f, false, 0.227f),
	SERI_TABANCA("seri_tabanca", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 3.5f, 2, 20, 30, 36, 3.6f, 1, 0.9f, 1.2f, true, "tabanca", 1.3f, false, 0.227f),
	AGIR_TABANCA("agir_tabanca", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 11f, 9, 7, 32, 56, 1.6f, 1, 3.4f, 1.3f, false, "tabanca", 0.75f, false, 0.209f),
	ALTIN_TABANCA("altin_tabanca", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 10f, 6, 10, 28, 52, 1.2f, 1, 2.0f, 1.3f, false, "tabanca", 0.9f, false, 0.227f),
	ALTIPATLAR("altipatlar", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 9f, 8, 6, 40, 50, 1.6f, 1, 2.6f, 1.25f, false, "tabanca", 0.82f, false, 0.206f),
	KOVBOY_ALTIPATLARI("kovboy_altipatlari", Tur.TABANCA, Mod.MERMI, "tabanca_mermisi", 12f, 10, 6, 44, 64, 0.9f, 1, 3.0f, 1.4f, false, "tabanca", 0.68f, false, 0.206f),
	MINI_MAKINELI("mini_makineli", Tur.SMG, Mod.MERMI, "tabanca_mermisi", 3.5f, 2, 25, 30, 36, 3.2f, 1, 0.8f, 1.2f, true, "smg", 1.25f, false, 0.212f),
	KOMPAKT_SMG("kompakt_smg", Tur.SMG, Mod.MERMI, "tabanca_mermisi", 4f, 2, 30, 32, 44, 2.4f, 1, 0.8f, 1.25f, true, "smg", 1.1f, false, 0.195f),
	SEHIR_SMG("sehir_smg", Tur.SMG, Mod.MERMI, "tabanca_mermisi", 4.5f, 2, 30, 34, 48, 2.0f, 1, 0.9f, 1.3f, true, "smg", 1.0f, false, 0.195f),
	TAMBURLU_SMG("tamburlu_smg", Tur.SMG, Mod.MERMI, "tabanca_mermisi", 4.5f, 2, 50, 48, 44, 2.9f, 1, 1.0f, 1.2f, true, "smg", 0.88f, false, 0.212f),
	SESSIZ_SMG("sessiz_smg", Tur.SMG, Mod.MERMI, "tabanca_mermisi", 4.5f, 2, 30, 32, 48, 1.7f, 1, 0.7f, 1.3f, true, "susturucu", 1.25f, false, 0.195f),
	YILDIRIM_SMG("yildirim_smg", Tur.SMG, Mod.MERMI, "tabanca_mermisi", 3f, 1, 45, 38, 40, 3.4f, 1, 0.6f, 1.2f, true, "smg", 1.45f, false, 0.193f),
	PIYADE_TUFEGI("piyade_tufegi", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 6f, 3, 30, 42, 80, 1.4f, 1, 1.3f, 1.4f, true, "tufek", 1.0f, false, 0.212f),
	AHSAP_TUFEK("ahsap_tufek", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 7f, 3, 30, 44, 76, 2.0f, 1, 1.8f, 1.35f, true, "tufek", 0.86f, false, 0.212f),
	KOMANDO_TUFEGI("komando_tufegi", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 5.5f, 2, 30, 38, 70, 1.8f, 1, 1.1f, 1.4f, true, "tufek", 1.12f, false, 0.195f),
	KISA_GOVDELI_TUFEK("kisa_govdeli_tufek", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 6f, 2, 30, 46, 76, 1.6f, 1, 1.2f, 1.5f, true, "tufek", 1.06f, false, 0.16f),
	AGIR_TUFEK("agir_tufek", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 9f, 4, 20, 46, 96, 1.2f, 1, 2.2f, 1.5f, true, "tufek", 0.76f, false, 0.195f),
	COL_TUFEGI("col_tufegi", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 6.5f, 3, 30, 42, 84, 1.2f, 1, 1.3f, 1.6f, true, "tufek", 0.95f, true, 0.129f),
	KAR_TUFEGI("kar_tufegi", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 6.5f, 3, 35, 42, 84, 1.2f, 1, 1.2f, 1.5f, true, "tufek", 1.03f, false, 0.195f),
	KESKIN_PIYADE_TUFEGI("keskin_piyade_tufegi", Tur.TUFEK, Mod.MERMI, "tufek_mermisi", 12f, 6, 15, 44, 120, 0.5f, 1, 2.4f, 2.6f, false, "tufek", 0.7f, true, 0.129f),
	CIFTE("cifte", Tur.POMPALI, Mod.MERMI, "fisek", 3.2f, 8, 2, 36, 24, 6.5f, 9, 5.0f, 1.15f, false, "pompali", 0.9f, false, 0.212f),
	KESIK_CIFTE("kesik_cifte", Tur.POMPALI, Mod.MERMI, "fisek", 3.4f, 7, 2, 30, 14, 11f, 10, 5.5f, 1.1f, false, "pompali", 1.1f, false, 0.212f),
	POMPALI_TUFEK("pompali_tufek", Tur.POMPALI, Mod.MERMI, "fisek", 2.8f, 16, 7, 56, 28, 5.5f, 9, 4.2f, 1.2f, false, "pompali", 1.0f, false, 0.212f),
	TAKTIK_POMPALI("taktik_pompali", Tur.POMPALI, Mod.MERMI, "fisek", 2.8f, 11, 8, 50, 30, 4.8f, 9, 3.6f, 1.25f, false, "pompali", 1.08f, false, 0.195f),
	OTOMATIK_POMPALI("otomatik_pompali", Tur.POMPALI, Mod.MERMI, "fisek", 2.2f, 6, 12, 60, 24, 7f, 8, 2.8f, 1.15f, true, "pompali", 1.2f, false, 0.212f),
	AVCI_TUFEGI("avci_tufegi", Tur.NISANCI, Mod.MERMI, "nisanci_mermisi", 16f, 22, 5, 54, 140, 0.15f, 1, 4.0f, 4f, false, "nisanci", 1.15f, true, 0.129f),
	SURGULU_NISANCI("surgulu_nisanci", Tur.NISANCI, Mod.MERMI, "nisanci_mermisi", 22f, 28, 5, 58, 180, 0.08f, 1, 4.6f, 6f, false, "nisanci", 1.0f, true, 0.129f),
	YARI_OTO_NISANCI("yari_oto_nisanci", Tur.NISANCI, Mod.MERMI, "nisanci_mermisi", 14f, 11, 10, 54, 160, 0.2f, 1, 3.2f, 5f, false, "nisanci", 1.2f, true, 0.129f),
	SESSIZ_NISANCI("sessiz_nisanci", Tur.NISANCI, Mod.MERMI, "nisanci_mermisi", 18f, 24, 7, 56, 150, 0.1f, 1, 3.2f, 6f, false, "susturucu", 0.7f, true, 0.129f),
	AGIR_NISANCI("agir_nisanci", Tur.NISANCI, Mod.MERMI, "nisanci_mermisi", 36f, 42, 5, 74, 240, 0.05f, 1, 8.0f, 8f, false, "nisanci", 0.72f, true, 0.129f),
	HAFIF_MAKINELI("hafif_makineli", Tur.MAKINELI, Mod.MERMI, "tufek_mermisi", 5.5f, 2, 75, 76, 80, 2.4f, 1, 1.3f, 1.3f, true, "makineli", 1.1f, false, 0.212f),
	AGIR_MAKINELI("agir_makineli", Tur.MAKINELI, Mod.MERMI, "tufek_mermisi", 7f, 2, 100, 96, 90, 2.8f, 1, 1.7f, 1.25f, true, "makineli", 0.85f, false, 0.212f),
	DONER_NAMLULU("doner_namlulu", Tur.MAKINELI, Mod.MERMI, "tufek_mermisi", 4f, 1, 200, 120, 70, 4.0f, 1, 0.6f, 1.15f, true, "makineli", 1.35f, false, 0.134f),
	ROKETATAR("roketatar", Tur.AGIR, Mod.ROKET, "roket", 24f, 30, 1, 60, 120, 0.6f, 1, 5.0f, 1.5f, false, "roket", 1.0f, false, 0.084f),
	DORTLU_ROKETATAR("dortlu_roketatar", Tur.AGIR, Mod.ROKET, "roket", 20f, 12, 4, 100, 120, 1.6f, 1, 4.0f, 1.4f, false, "roket", 1.2f, false, 0.043f),
	BOMBAATAR("bombaatar", Tur.AGIR, Mod.BOMBA, "bomba_mermisi", 16f, 14, 6, 80, 80, 1.2f, 1, 3.4f, 1.2f, false, "bombaatar", 1.0f, false, 0.142f),
	ALEV_MAKINESI("alev_makinesi", Tur.OZEL, Mod.ALEV, "yakit_tupu", 2.5f, 2, 100, 70, 9, 9f, 1, 0.15f, 1.1f, true, "alev", 1.0f, false, 0.241f),
	LAZER_TUFEGI("lazer_tufegi", Tur.OZEL, Mod.LAZER, "enerji_hucresi", 10f, 5, 25, 50, 140, 0.1f, 1, 0.6f, 2.2f, true, "lazer", 1.0f, false, 0.101f);

	public enum Tur {
		TABANCA("Tabanca"), SMG("Hafif makineli tabanca"), TUFEK("Piyade tüfeği"), POMPALI("Pompalı"),
		NISANCI("Keskin nişancı"), MAKINELI("Makineli tüfek"), AGIR("Ağır silah"), OZEL("Özel silah");

		public final String ad;

		Tur(String ad) {
			this.ad = ad;
		}
	}

	public enum Mod { MERMI, ROKET, BOMBA, ALEV, LAZER }

	public final String id;
	public final Tur tur;
	public final Mod mod;
	public final String muhimmat;
	public final float hasar;
	public final int bekleme;
	public final int sarjor;
	public final int dolum;
	public final double menzil;
	public final float sapma;
	public final int sacma;
	public final float tepme;
	public final float zoom;
	public final boolean otomatik;
	public final String ses;
	public final float perde;
	public final boolean durbunlu;
	/** Nişan alınca silahın ekranda ne kadar yükseleceği. */
	public final float nisanY;

	Silah(String id, Tur tur, Mod mod, String muhimmat, float hasar, int bekleme, int sarjor, int dolum, double menzil,
			float sapma, int sacma, float tepme, float zoom, boolean otomatik, String ses, float perde, boolean durbunlu,
			float nisanY) {
		this.id = id;
		this.tur = tur;
		this.mod = mod;
		this.muhimmat = muhimmat;
		this.hasar = hasar;
		this.bekleme = bekleme;
		this.sarjor = sarjor;
		this.dolum = dolum;
		this.menzil = menzil;
		this.sapma = sapma;
		this.sacma = sacma;
		this.tepme = tepme;
		this.zoom = zoom;
		this.otomatik = otomatik;
		this.ses = ses;
		this.perde = perde;
		this.durbunlu = durbunlu;
		this.nisanY = nisanY;
	}
}

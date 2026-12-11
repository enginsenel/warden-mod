# Warden Modu – BVA Diyarı (Minecraft Java 1.21.9, Fabric)

## İçerik
- **Warden Özü**: Sadece Warden'dan düşer (1–3 adet, Yağma büyüsüyle daha fazla).
- **Warden aletleri**: Kılıç, Kazma, Balta, Çapa. Hepsi Netherite'ten güçlü ve lavda yanmaz.
- **Warden zırhları**: Kask, Göğüslük, Pantolon, Bot. Hepsi Netherite'ten güçlü.
- **Warden Özü Bloğu**: 9 özden yapılır.
- **Warden Portalı**: Mavi portal, seni **BVA Diyarı**'na götürür.
- **BVA Diyarı**: Mavi gökyüzü, mavi çimenler, mavi yapraklar ve mavi su. Hep gündüz.
- **Beyaz Warden**: BVA Diyarı'nda gezer. Hiç saldırmaz ve karanlık efekti vermez.

| | Netherite | Warden |
|---|---|---|
| Kılıç hasarı | 8 | **10** |
| Alet dayanıklılığı | 2031 | **3000** |
| Kazma hızı | 9 | **11** |
| Zırh (kask/göğüs/pantolon/bot) | 3/8/6/3 | **4/9/7/4** |
| Zırh sertliği | 3 | **4** |

## Tarifler (Ö = Warden Özü, | = Çubuk)
```
Kılıç:  Ö     Kazma: ÖÖÖ    Balta: ÖÖ    Çapa: ÖÖ
        Ö             |            Ö|          |
        |             |             |          |

Kask: ÖÖÖ   Göğüslük: Ö Ö   Pantolon: ÖÖÖ   Bot: Ö Ö
      Ö Ö             ÖÖÖ             Ö Ö        Ö Ö
                      ÖÖÖ             Ö Ö
```

## Warden Hayvanları (BVA Diyarı'nın mavi çimenlerinde sürü halinde gezerler)
| Hayvan | Görünüş | Özellik |
|---|---|---|
| Beyaz Warden | Bembeyaz, kemik göğüs kafesli dev | Saldırmaz, karanlık efekti vermez |
| Warden İnek | Koyu sculk derisi, parlayan camgöbeği benekler | Sağılır, deri ve et düşürür |
| Warden Domuz | Parlayan camgöbeği burun | Eyer takıp binebilirsin, pirzola düşürür |
| Warden Koyun | Koyu yüz, parlayan gözler | Yünü hep camgöbeği renktedir, kırkılabilir |

Hepsi havuçla/buğdayla çoğalır ve yavruları da Warden hayvanı olur. Hepsinin çağırma yumurtası var.

## Platin (normal dünyada bulunur)
- **Platin Cevheri** ve **Derin Kayrak Platin Cevheri** yeraltında (Y 32'nin altında) çıkar.
  Kazmak için en az **demir kazma** gerekir.
- Cevherden **Ham Platin** düşer. Ham platini fırında eritince **Platin Külçesi** elde edersin.
- **Platin Kılıç**: **9 hasar** verir. Elmas kılıç 7, Netherite kılıç 8 hasar verir.
  Kılıcın 1800 dayanıklılığı vardır.
- **Platin Zırh Seti** (kask, göğüslük, pantolon, bot): Elmas kadar korur, ama elmastan sert ve dayanıklıdır.
- Tarifler demir ve elmas aletlerle aynı şekilde yapılır, sadece külçe yerine Platin Külçesi kullanılır.

## Warden Kılıcı: Sonic Boom
Kılıç elindeyken **sağ tıkla**, önüne 16 blok uzağa kadar Sonic Boom atarsın.
- Yoldaki her canlıya **12 hasar** verir ve onları geri savurur.
- Gerçek Warden'ın saldırısı gibi zırhı deler ve duvarların içinden geçer.
- Her atış kılıcın dayanıklılığından 5 harcar. Bekleme süresi 2 saniyedir.

## Fırlatılabilir Diskler
Diski elinde tutup **sağ tıkla** fırlat. Disk çarptığı yere düşer, gidip geri alabilirsin.

| Disk | Hasar | Özellik | Tarif |
|---|---|---|---|
| Bakır Disk | 4 | – | 4 bakır külçe (artı şeklinde) → 4 disk |
| Altın Disk | 5 | En hızlı uçan disk | 4 altın külçe → 4 disk |
| Demir Disk | 6 | – | 4 demir külçe → 4 disk |
| Elmas Disk | 8 | – | 4 elmas → 4 disk |
| Netherite Disk | 10 | Hedefi **ateşe verir**, lavda yanmaz | 4 Elmas Disk + 1 Netherite Külçe → 4 disk |

Artı şekli:
```
 X
X X
 X
```

## Ölü Ruh Blokları ve diyarı özgür bırakmak
- BVA Diyarı'nın yüzeyinde ve yeraltında **Ölü Ruh Blokları** vardır. Hepsi parlayan, üzgün yüzlü koyu bloklardır.
- Bir Ölü Ruh Bloğu kırılınca içinden bir **Warden Ruhu** çıkar. Ruh dönerek gökyüzüne yükselir ve kaybolur.
- **10 ruhu** özgür bıraktığında **BVA Diyarı özgür kalır**. Bunun ödülleri:
  - Herkese duyuru yapılır.
  - Etrafından 8 ruh birden yükselir.
  - 200 tecrübe puanı kazanırsın.
  - Diyarda iki kat fazla Beyaz Warden gezer.
- İlerleme dünyaya kaydedilir.

## Warden Çapası BVA Diyarı'nda süper güçlü
BVA Diyarı'nda Warden Çapası elindeyken **her bloğu çok hızlı kazar**. Taş, maden ve obsidyen de buna dahil.
Kazdığın bloklar da düşer. Diyarın dışında normal bir çapa gibi çalışır.

## Portal nasıl açılır?
1. **Sculk** bloklarından (İpeksi Dokunuş ile kazılır) Nether portalı gibi dikey bir çerçeve yap.
   Warden Özü Bloğu da çerçeve olarak kullanılabilir. Çerçevenin içi en az 2 blok olmalı.
2. Elinde **Warden Özü** varken çerçevenin iç kenarına sağ tıkla.
3. Portal açılır. İçine girince BVA Diyarı'na gidersin.
4. Varınca yanında otomatik olarak bir dönüş portalı yapılır.
5. Diyara her girişinde çevrende **6 varlıktan oluşan bir karşılama grubu** olur: 1 Beyaz Warden, 2 Warden İnek, 2 Warden Koyun ve 1 Warden Domuz.
   Etrafta zaten 6 varlık varsa yenisi eklenmez, böylece gidip geldikçe diyar dolup taşmaz.

## .jar dosyasını almak (en kolay yol: GitHub)
1. github.com'da ücretsiz bir hesap aç ve yeni bir depo (repository) oluştur.
2. Bu klasördeki **tüm dosyaları** (gizli `.github` klasörü dahil) depoya yükle.
3. Depoda **Actions** sekmesine gir ve "Modu Derle (.jar)" işinin bitmesini bekle (yaklaşık 5 dakika).
4. Biten işin altındaki **warden-mod-jar** dosyasını indir ve zip'ten çıkar.

Bilgisayarında Java 21 ve Gradle varsa, bu klasörde `gradle build` komutunu da çalıştırabilirsin.
Bu durumda .jar dosyası `build/libs/` klasörüne çıkar.

## Kurulum
1. **Fabric Loader**'ı Minecraft **1.21.9** (Loader 0.17 veya üstü) için kur (fabricmc.net).
2. **Fabric API** (0.134.1+1.21.9 ya da daha yeni bir 1.21.9 sürümü) dosyasını indir.
3. Fabric API'yi ve bu modun `.jar` dosyasını `.minecraft/mods` klasörüne at.
4. Minecraft'ı Fabric profiliyle aç.

Portal yapmadan denemek için: `/execute in wardenmod:bva_diyari run tp @s ~ 120 ~`

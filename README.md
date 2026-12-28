# Silah Modu (Fabric, Minecraft 1.21.9)

40 silah, şarjör sistemi ve sohbete **çete** yazınca gelen silahlı düşman çeteler.

## Kurulum
`mods` klasörüne mod jar'ını ve Fabric API 0.134.1+1.21.9 (ya da daha yeni bir 1.21.9 sürümü) dosyasını koy, Fabric 1.21.9 ile oyunu aç.

## Kontroller
- Sol tık: ateş (otomatik silahlarda basılı tut)
- Sağ tık (basılı): nişan / dürbün
- R: şarjör değiştir

## Çete (sohbete yaz)
- `çete`: bir çete gelir (5-7 üye + reis)
- `çete 3`: üç çete birden (en fazla 5)
- `çete dur`: çeteler gider

## Geliştirme
Silah özellikleri `tools/silahlar.py` içinde. `python3 tools/modeller.py && python3 tools/varliklar.py` modelleri, dokuları, sesleri, tarifleri ve `Silah.java` dosyasını yeniden üretir.

"""Gölgeli, daha gerçekçi dokular (eşyalar, bloklar, zırhlar, varlıklar)."""
import math, os, random, sys
from PIL import Image

ROOT = sys.argv[1]
A = os.path.join(ROOT, "src/main/resources/assets/wardenmod")


def save(img, path):
    full = os.path.join(A, path)
    os.makedirs(os.path.dirname(full), exist_ok=True)
    img.save(full)


def clamp(v):
    return max(0, min(255, int(v)))


def jitter(c, amt, rnd):
    d = rnd.randint(-amt, amt)
    return (clamp(c[0] + d), clamp(c[1] + d), clamp(c[2] + d))


def lerp(a, b, t):
    return tuple(int(a[i] + (b[i] - a[i]) * t) for i in range(3))


# ---------------------------------------------------------------- malzeme renkleri
# O = dış hat, S = gölge, B = ana renk, L = ışık, W = parlama, G = süs/taş
MALZEME = {
    "warden": {"O": (3, 20, 26), "S": (9, 58, 68), "B": (18, 112, 128), "L": (40, 190, 208),
               "W": (200, 252, 255), "G": (60, 235, 245)},
    "platin": {"O": (38, 44, 54), "S": (112, 124, 138), "B": (170, 182, 195), "L": (210, 220, 232),
               "W": (252, 253, 255), "G": (120, 200, 240)},
}
SAP = {"H": (52, 34, 18), "h": (104, 72, 40)}  # ahşap sap

# ---------------------------------------------------------------- piksel haritaları
KILIC = [
    "............OOO.", "...........OWLO.", "..........OLBSO.", ".........OLBSO..",
    "........OLBSO...", ".......OLBSO....", "......OLBSO.....", ".....OWBSO......",
    "..OO.OLSO.......", "..OGOLSO........", "...OGGO.........", "...OhGGO........",
    "..OhO.OGO.......", ".OhO...OO.......", "OGO.............", "OO..............",
]
KAZMA = [
    "................", "....OOOOOO......", "..OOWLLLBBOO....", ".OLLOOOOOOSBO...",
    ".OLO.....OhOSO..", ".OO.....OhO.OSO.", ".......OhO...OSO", "......OhO.....OO",
    ".....OhO........", "....OhO.........", "...OHO..........", "..OHO...........",
    ".OHO............", ".OO.............",
]
BALTA = [
    "................", ".....OOOO.......", "....OWLLBO......", "...OLLBBBSOO....",
    "...OLBBBSOhO....", "....OBSSOhO.....", ".....OOOhO......", "......OhO.......",
    ".....OhO........", "....OhO.........", "...OHO..........", "..OHO...........",
    ".OHO............", ".OO.............",
]
CAPA = [
    "................", "....OOOOOO......", "...OWLLBSOO.....", "....OOOOOhO.....",
    ".......OhO......", "......OhO.......", ".....OhO........", "....OhO.........",
    "...OhO..........", "..OHO...........", ".OHO............", ".OO.............",
]
KASK = [
    "................", "................", "................", "...OOOOOOOOOO...",
    "..OWLLLLLLLBBO..", "..OLLBBBBBBBSO..", "..OLBBBGGBBBSO..", "..OBSOOOOOOSSO..",
    "..OBSO....OSSO..", "..OSSO....OSSO..", "..OOOO....OOOO..",
]
GOGUSLUK = [
    "................", "..OOOO....OOOO..", ".OLLBOO..OOBBSO.", ".OLBBBOOOOBBBSO.",
    ".OLBBBLLBBBBBSO.", ".OOOBBLBBBBSOOO.", "...OBBLBBBBSO...", "...OBBBGGBBSO...",
    "...OBBBGGBBSO...", "...OBBBBBBBSO...", "...OSBBBBBBSO...", "...OSSSSSSSSO...",
    "...OOOOOOOOOO...",
]
PANTOLON = [
    "................", "................", "...OOOOOOOOOO...", "...OWLLLGLLLSO..",
    "...OLBBBBBBBSO..", "...OLBSOOLBSSO..", "...OLBSOOLBSSO..", "...OLBSOOLBSSO..",
    "...OLBSOOLBSSO..", "...OBBSOOBBSSO..", "...OSSSOOSSSSO..", "...OOOOOOOOOOO..",
]
BOTLAR = [
    "................", "................", "................", "................",
    "................", "................", "................", "...OOOO..OOOO...",
    "...OLBO..OLBO...", "...OLBO..OLBO...", "..OLLBO.OLLBO...", "..OLBSO.OLBSO...",
    "..OSSSO.OSSSO...", "..OOOOO.OOOOO...",
]
KULCE = [
    "................", "................", "................", "................",
    "................", "......OOOOOOO...", "....OOWWLLLLLO..", "..OOWLLLLLLLOSO.",
    ".OLLLLLLLLLOBSO.", ".OBBBBBBBBOBSO..", ".OBBBBBBBBBSO...", ".OSBBBBBBBSO....",
    "..OOOOOOOOO.....",
]


def ciz(rows, renk, seed, parla=True):
    """Harita + renk paleti -> gölgeli 16x16 doku (piksel gürültüsü ve parlama)."""
    rnd = random.Random(seed)
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    rows = rows + ["." * 16] * (16 - len(rows))
    for y, row in enumerate(rows):
        for x, ch in enumerate(row.ljust(16, ".")[:16]):
            if ch == ".":
                continue
            if ch in SAP:
                c = SAP[ch]
                if (x + y) % 3 == 0:  # ahşap damarı
                    c = lerp(c, (30, 20, 10), 0.35)
                c = jitter(c, 6, rnd)
            else:
                c = renk[ch]
                if ch in "SBL":
                    c = jitter(c, 7, rnd)
                    # metalik yansıma: köşegen boyunca hafif parlak bant
                    if parla and (x - y) % 7 == 0:
                        c = lerp(c, renk["W"], 0.35)
            img.putpixel((x, y), (*c, 255))
    return img


def kure(renk_koyu, renk_ana, renk_parlak, seed, glow=None):
    """Gölgeli parlak küre (Warden Özü)."""
    rnd = random.Random(seed)
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    for y in range(16):
        for x in range(16):
            dx, dy = x - 7.5, y - 7.5
            r = math.hypot(dx, dy)
            if r > 6.6:
                continue
            if r > 5.8:
                c = renk_koyu
            else:
                light = max(0.0, 1 - math.hypot(dx + 2.2, dy + 2.2) / 7.5)
                c = lerp(renk_ana, renk_parlak, light ** 1.4)
                if glow and r < 2.2:
                    c = lerp(c, glow, 0.6)
                c = jitter(c, 5, rnd)
            img.putpixel((x, y), (*c, 255))
    for p in [(5, 4), (4, 5), (5, 5)]:
        img.putpixel(p, (255, 255, 255, 255))
    return img


def ham_maden(renk, seed):
    """Ham cevher parçası (düzensiz, pürüzlü)."""
    rnd = random.Random(seed)
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    blobs = [(6, 7, 4.2), (9.5, 9, 3.6), (8, 5, 3.0), (5, 10, 2.6)]
    mask = [[any(math.hypot(x - bx, y - by) < br for bx, by, br in blobs) for x in range(16)] for y in range(16)]
    for y in range(16):
        for x in range(16):
            if not mask[y][x]:
                continue
            edge = any(not (0 <= x + a < 16 and 0 <= y + b < 16 and mask[y + b][x + a])
                       for a, b in [(1, 0), (-1, 0), (0, 1), (0, -1)])
            if edge:
                c = renk["O"]
            else:
                t = (x + y) / 30 + rnd.random() * 0.35
                c = lerp(renk["L"], renk["S"], min(1, t))
                if rnd.random() < 0.12:
                    c = renk["W"]
            img.putpixel((x, y), (*c, 255))
    return img


# ---------------------------------------------------------------- eşyalar
for prefix, mat, items in [
    ("warden", "warden", {"kilici": KILIC, "kazmasi": KAZMA, "baltasi": BALTA, "capasi": CAPA,
                          "kaski": KASK, "gogusluk": GOGUSLUK, "pantolonu": PANTOLON, "botlari": BOTLAR}),
    ("platin", "platin", {"kilic": KILIC, "kask": KASK, "gogusluk": GOGUSLUK, "pantolon": PANTOLON,
                          "botlar": BOTLAR, "kulcesi": KULCE}),
]:
    for i, (isim, harita) in enumerate(items.items()):
        save(ciz(harita, MALZEME[mat], hash(prefix + isim) & 0xFFFF), f"textures/item/{prefix}_{isim}.png")

save(kure((3, 25, 32), (14, 95, 112), (120, 240, 250), 3, glow=(160, 255, 255)), "textures/item/warden_ozu.png")
save(ham_maden(MALZEME["platin"], 4), "textures/item/ham_platin.png")
save(kure((3, 25, 32), (14, 95, 112), (120, 240, 250), 3, glow=(160, 255, 255)).resize((128, 128), Image.NEAREST),
     "icon.png")


# ---------------------------------------------------------------- bloklar
def tas(seed, koyu=False):
    rnd = random.Random(seed)
    img = Image.new("RGBA", (16, 16))
    for y in range(16):
        for x in range(16):
            if koyu:  # derin kayrak: koyu, yatay katmanlı
                base = 58 + (8 if (y // 3) % 2 == 0 else 0)
                v = base + rnd.randint(-9, 9)
                c = (v, v, v + 4)
            else:
                v = 122 + rnd.randint(-14, 14)
                if rnd.random() < 0.08:
                    v -= 25
                c = (v, v, v)
            img.putpixel((x, y), (*map(clamp, c), 255))
    return img


def cevher(arka, renk, seed):
    rnd = random.Random(seed)
    img = arka.copy()
    for cx, cy in [(3, 4), (10, 3), (6, 10), (12, 11), (2, 13)]:
        for dx in range(-1, 2):
            for dy in range(-1, 2):
                if rnd.random() < 0.75:
                    x, y = cx + dx, cy + dy
                    if 0 <= x < 16 and 0 <= y < 16:
                        c = renk["L"] if (dx + dy) < 0 else renk["B"]
                        if dx == -1 and dy == -1:
                            c = renk["W"]
                        if dx == 1 and dy == 1:
                            c = renk["S"]
                        img.putpixel((x, y), (*c, 255))
    return img


save(cevher(tas(1), MALZEME["platin"], 2), "textures/block/platin_cevheri.png")
save(cevher(tas(3, koyu=True), MALZEME["platin"], 4), "textures/block/derin_platin_cevheri.png")

# Warden Özü Bloğu: koyu sculk taşı + parlayan damarlar + çerçeve
rnd = random.Random(5)
blk = Image.new("RGBA", (16, 16))
for y in range(16):
    for x in range(16):
        v = (math.sin(x * 0.9 + math.sin(y * 0.7) * 2) + math.cos(y * 0.8 + x * 0.3)) * 0.5
        c = jitter((10, 38, 46), 6, rnd)
        if v > 0.55:
            c = lerp(c, (41, 223, 235), min(1, (v - 0.55) * 2.5))
        if x in (0, 15) or y in (0, 15):
            c = (4, 22, 28)
        elif x == 1 or y == 1:
            c = lerp(c, (60, 140, 150), 0.5)
        img_c = c
        blk.putpixel((x, y), (*img_c, 255))
for p in [(7, 7), (8, 7), (7, 8), (8, 8)]:
    blk.putpixel(p, (200, 255, 255, 255))
save(blk, "textures/block/warden_ozu_blogu.png")

# Ölü Ruh Bloğu: çatlak koyu taş, içinden bakan ruh yüzü
rnd = random.Random(21)
olu = Image.new("RGBA", (16, 16))
for y in range(16):
    for x in range(16):
        c = jitter((32, 28, 44), 8, rnd)
        if (x * 3 + y * 5) % 11 == 0:
            c = (18, 15, 26)  # çatlak
        olu.putpixel((x, y), (*c, 255))
yuz = {(4, 5): "L", (5, 5): "C", (10, 5): "C", (11, 5): "L", (4, 4): "D", (5, 4): "D", (10, 4): "D", (11, 4): "D",
       (6, 9): "T", (7, 9): "T", (8, 9): "T", (9, 9): "T", (5, 10): "T", (10, 10): "T"}
for p, ch in yuz.items():
    olu.putpixel(p, {"L": (190, 250, 255, 255), "C": (41, 223, 235, 255), "T": (40, 120, 140, 255),
                     "D": (60, 50, 80, 255)}[ch])
save(olu, "textures/block/olu_ruh_blogu.png")


# ---------------------------------------------------------------- zırh katmanları (64x32)
def zirh_katmani(renk, seed, layer1, damar=None):
    rnd = random.Random(seed)
    img = Image.new("RGBA", (64, 32), (0, 0, 0, 0))
    for y in range(32):
        for x in range(64):
            if layer1 and 32 <= x < 64 and y < 16:
                continue  # şapka katmanı boş kalsın
            # fırçalanmış metal: dikey ince çizgiler + plaka kenarları
            c = lerp(renk["S"], renk["L"], 0.45 + 0.25 * math.sin(x * 1.7) * 0.5 + rnd.random() * 0.2)
            if y % 8 == 0 or x % 8 == 0:
                c = lerp(c, renk["O"], 0.55)
            elif y % 8 == 1 or x % 8 == 1:
                c = lerp(c, renk["W"], 0.35)
            if damar and (math.sin(x * 0.6 + y * 0.9) + math.cos(y * 0.5 - x * 0.2)) > 1.45:
                c = damar
            img.putpixel((x, y), (*c, 255))
    return img


save(zirh_katmani(MALZEME["warden"], 11, True, damar=(60, 235, 245)), "textures/models/armor/warden_layer_1.png")
save(zirh_katmani(MALZEME["warden"], 12, False, damar=(60, 235, 245)), "textures/models/armor/warden_layer_2.png")
save(zirh_katmani(MALZEME["platin"], 13, True), "textures/models/armor/platin_layer_1.png")
save(zirh_katmani(MALZEME["platin"], 14, False), "textures/models/armor/platin_layer_2.png")


# ---------------------------------------------------------------- varlık dokuları (vanilla model UV'leri)
def kutu(img, u, v, w, h, d, fn):
    """Minecraft küp UV düzeni: üst, alt / sağ, ön, sol, arka."""
    yuzler = {
        "ust": (u + d, v, w, d), "alt": (u + d + w, v, w, d),
        "sag": (u, v + d, d, h), "on": (u + d, v + d, w, h),
        "sol": (u + d + w, v + d, d, h), "arka": (u + 2 * d + w, v + d, w, h),
    }
    for ad, (fx, fy, fw, fh) in yuzler.items():
        for yy in range(fh):
            for xx in range(fw):
                c = fn(ad, xx, yy, fw, fh)
                if c is not None and 0 <= fx + xx < img.width and 0 <= fy + yy < img.height:
                    img.putpixel((fx + xx, fy + yy), c if len(c) == 4 else (*c, 255))


def deri(koyu, acik, benek, seed, benek_orani=0.07):
    rnd = random.Random(seed)

    def fn(ad, x, y, w, h):
        c = lerp(koyu, acik, 0.35 + 0.3 * math.sin(x * 0.8 + y * 0.5) * 0.5 + rnd.random() * 0.25)
        if ad == "alt":
            c = lerp(c, (0, 0, 0), 0.3)
        if ad == "ust":
            c = lerp(c, acik, 0.2)
        if benek and rnd.random() < benek_orani:
            c = benek
        return c
    return fn


SKULK_K, SKULK_A, PARLAK = (8, 40, 48), (24, 92, 104), (60, 230, 240)

# --- Warden İnek (64x32)
inek = Image.new("RGBA", (64, 32), (0, 0, 0, 0))
cilt = deri(SKULK_K, SKULK_A, PARLAK, 31)
kutu(inek, 18, 4, 12, 18, 10, cilt)                                    # gövde
kutu(inek, 0, 16, 4, 12, 4, lambda a, x, y, w, h: (20, 24, 28) if y >= h - 3 else cilt(a, x, y, w, h))  # bacaklar + toynak


def inek_kafa(a, x, y, w, h):
    c = cilt(a, x, y, w, h)
    if a == "on":
        if y == 3 and x in (0, 1, 6, 7):
            return (230, 255, 255) if x in (1, 6) else PARLAK  # parlayan gözler
        if y >= 5:
            return lerp((90, 150, 160), (60, 110, 120), (y - 5) / 3)  # burun bölgesi
        if y == 6 and x in (2, 5):
            return (10, 20, 24)
    return c


kutu(inek, 0, 0, 8, 8, 6, inek_kafa)
kutu(inek, 22, 0, 1, 3, 1, lambda *a: (215, 225, 230))               # boynuzlar
kutu(inek, 52, 0, 4, 6, 1, lambda a, x, y, w, h: (110, 190, 200))    # meme
save(inek, "textures/entity/warden_inek.png")

# --- Warden Domuz (64x32)
domuz = Image.new("RGBA", (64, 32), (0, 0, 0, 0))
dcilt = deri((14, 58, 66), (40, 115, 128), PARLAK, 41, 0.05)
kutu(domuz, 28, 8, 10, 16, 8, dcilt)
kutu(domuz, 0, 16, 4, 6, 4, lambda a, x, y, w, h: (25, 30, 34) if y >= h - 2 else dcilt(a, x, y, w, h))


def domuz_kafa(a, x, y, w, h):
    c = dcilt(a, x, y, w, h)
    if a == "on" and y == 3 and x in (1, 6):
        return (230, 255, 255)
    if a == "on" and y == 3 and x in (0, 7):
        return PARLAK
    return c


kutu(domuz, 0, 0, 8, 8, 8, domuz_kafa)
kutu(domuz, 16, 16, 4, 3, 1, lambda a, x, y, w, h:
     (10, 40, 46) if (a == "on" and y == 1 and x in (0, 3)) else lerp((70, 220, 230), (40, 170, 185), y / 3))  # parlayan burun
save(domuz, "textures/entity/warden_domuz.png")

# --- Warden Koyun (64x32) – yün katmanını oyun boyar (camgöbeği)
koyun = Image.new("RGBA", (64, 32), (0, 0, 0, 0))
kcilt = deri((10, 46, 54), (30, 100, 112), None, 51)
kutu(koyun, 28, 8, 8, 16, 6, kcilt)
kutu(koyun, 0, 16, 4, 12, 4, lambda a, x, y, w, h: (20, 24, 28) if y >= h - 2 else kcilt(a, x, y, w, h))


def koyun_kafa(a, x, y, w, h):
    c = kcilt(a, x, y, w, h)
    if a == "on":
        if y == 2 and x in (0, 5):
            return PARLAK
        if y == 2 and x in (1, 4):
            return (230, 255, 255)
        if y >= 4:
            return lerp(c, (80, 140, 150), 0.4)
    return c


kutu(koyun, 0, 0, 6, 6, 8, koyun_kafa)
save(koyun, "textures/entity/warden_koyun.png")


# --- Beyaz Warden (128x128)
def warden_dokusu(ana_k, ana_a, desen, seed, ruh=False):
    rnd = random.Random(seed)
    img = Image.new("RGBA", (128, 128), (0, 0, 0, 0))

    def cilt(a, x, y, w, h):
        c = lerp(ana_k, ana_a, 0.4 + 0.3 * math.sin(x * 0.45 + y * 0.3) * 0.5 + rnd.random() * 0.3)
        if rnd.random() < 0.05:
            c = desen
        if a == "alt":
            c = lerp(c, (0, 0, 0), 0.25)
        return c

    kutu(img, 0, 0, 18, 21, 11, cilt)              # gövde
    kutu(img, 44, 50, 8, 28, 8, lambda a, x, y, w, h: lerp(cilt(a, x, y, w, h), (60, 70, 80), 0.5) if y > h - 5 else cilt(a, x, y, w, h))
    kutu(img, 0, 58, 8, 28, 8, lambda a, x, y, w, h: lerp(cilt(a, x, y, w, h), (60, 70, 80), 0.5) if y > h - 5 else cilt(a, x, y, w, h))
    kutu(img, 76, 48, 6, 13, 6, cilt)              # sağ bacak
    kutu(img, 76, 76, 6, 13, 6, cilt)              # sol bacak

    def kafa(a, x, y, w, h):
        c = cilt(a, x, y, w, h)
        if a == "on":
            if 9 <= y <= 14 and 3 <= x <= 12:          # açık ağız
                c = (40, 48, 58) if not ruh else (20, 90, 110)
                if y == 9 and x % 2 == 1:
                    c = (245, 250, 250)                # dişler
            elif y in (7, 8) and 2 <= x <= 13:
                c = lerp(c, (120, 140, 150), 0.4)      # çene gölgesi
        return c

    kutu(img, 0, 32, 16, 16, 10, kafa)

    def tendril(a, x, y, w, h):  # boynuz/anten: kenarları saydam
        cx = 8
        genislik = 2 + (16 - y) * 0.35
        if abs(x - cx) > genislik or y < 1:
            return (0, 0, 0, 0)
        c = lerp((150, 235, 245), (225, 250, 255), y / 16)
        return (*c, 255)

    kutu(img, 52, 32, 16, 16, 0, tendril)
    kutu(img, 58, 0, 16, 16, 0, tendril)

    def kaburga(a, x, y, w, h):  # göğüs kafesi: kemik çubuklar
        if y % 4 in (0, 1) and 1 <= x < w - 1:
            return (*lerp((200, 215, 220), (245, 250, 250), rnd.random()), 255)
        if x in (8, 9):
            return (210, 225, 230, 255)
        return (0, 0, 0, 0)

    kutu(img, 90, 11, 18, 21, 0, kaburga)
    return img


save(warden_dokusu((205, 222, 232), (248, 252, 255), (170, 210, 228), 61), "textures/entity/beyaz_warden.png")
save(warden_dokusu((120, 225, 240), (215, 255, 255), (255, 255, 255), 71, ruh=True), "textures/entity/warden_ruhu.png")
print("textures ok")

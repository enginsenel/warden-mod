"""Warden modunun JSON ve PNG kaynaklarını üretir."""
import json, math, os, random, sys
from PIL import Image

ROOT = sys.argv[1]
MOD = "wardenmod"
RES = os.path.join(ROOT, "src/main/resources")
A = os.path.join(RES, "assets", MOD)
random.seed(7)


def wj(path, obj):
    full = os.path.join(RES, path)
    os.makedirs(os.path.dirname(full), exist_ok=True)
    with open(full, "w", encoding="utf-8") as f:
        json.dump(obj, f, indent=2, ensure_ascii=False)


def save(img, path):
    full = os.path.join(A, path)
    os.makedirs(os.path.dirname(full), exist_ok=True)
    img.save(full)


# ---------------- fabric.mod.json ----------------
wj("fabric.mod.json", {
    "schemaVersion": 1,
    "id": MOD,
    "version": "${version}",
    "name": "Warden Modu - BVA Diyarı",
    "description": "Warden Özü, warden aletleri/zırhları ve mavi BVA Diyarı.",
    "authors": ["BVA"],
    "license": "MIT",
    "icon": f"assets/{MOD}/icon.png",
    "environment": "*",
    "entrypoints": {
        "main": ["com.bva.wardenmod.WardenMod"],
        "client": ["com.bva.wardenmod.client.WardenModClient"],
    },
    "mixins": ["wardenmod.mixins.json"],
    "depends": {"fabricloader": ">=0.16.0", "minecraft": "~1.21.1", "java": ">=21", "fabric-api": "*"},
})

# ---------------- textures ----------------
PAL = {
    "D": (5, 32, 40, 255), "T": (14, 95, 110, 255), "C": (41, 223, 235, 255),
    "L": (190, 250, 255, 255), "H": (75, 52, 30, 255), "h": (110, 78, 45, 255), ".": (0, 0, 0, 0),
}


def sprite(rows):
    rows = rows + ["." * 16] * (16 - len(rows))
    img = Image.new("RGBA", (16, 16))
    for y, row in enumerate(rows):
        row = row.ljust(16, ".")
        for x, ch in enumerate(row[:16]):
            img.putpixel((x, y), PAL[ch])
    return img


SPRITES = {
    "warden_ozu": [
        "................", "................", "................",
        "......DDDD......", "....DDTCCTDD....", "...DTCLLCCCTD...", "..DTCLLLCCCCTD..",
        "..DCLLCCCCCCCD..", "..DCCCCCCCCCCD..", "..DTCCCCCCCCTD..", "...DTCCCCCCTD...",
        "....DDTTTTDD....", "......DDDD......"],
    "warden_kilici": [
        "................", ".............DD.", "............DLCD", "...........DLCD.",
        "..........DLCD..", ".........DLCD...", "........DLCD....", ".......DLCD.....",
        "..DD..DLCD......", "..DTDDLCD.......", "...DTCCD........", "....DTD.........",
        "...DhDTD........", "..DhD.DD........", ".DHD............", ".DD............."],
    "warden_kazmasi": [
        "................", "....DDDDDD......", "...DLCCCCCDD....", "....DDDDDTCCD...",
        ".........DhTCD..", "........DhD.DCD.", ".......DhD...DCD", "......DhD....DCD",
        ".....DhD......DD", "....DhD.........", "...DhD..........", "..DhD...........",
        ".DHD............", ".DD............."],
    "warden_baltasi": [
        "................", ".....DDDD.......", "....DCLLCD......", "...DCLCCCTDD....",
        "...DCCCCTDhD....", "....DCCTDhD.....", ".....DDDhD......", "......DhD.......",
        ".....DhD........", "....DhD.........", "...DhD..........", "..DhD...........",
        ".DHD............", ".DD............."],
    "warden_capasi": [
        "................", "......DDDDD.....", ".....DLCCCTD....", "......DDDDhD....",
        ".........DhD....", "........DhD.....", ".......DhD......", "......DhD.......",
        ".....DhD........", "....DhD.........", "...DhD..........", "..DhD...........",
        ".DHD............", ".DD............."],
    "warden_kaski": [
        "................", "................", "................", "....DDDDDDDD....",
        "...DCLLCCCCTD...", "...DCCCCCCCTD...", "...DTDDDDDDTD...", "...DTD....DTD...",
        "...DDD....DDD..."],
    "warden_gogusluk": [
        "................", "...DDD....DDD...", "..DCTD....DTCD..", "..DCCTDDDDTCCD..",
        "..DDCCCLCCCCDD..", "....DCCLCCCD....", "....DCTCCTCD....", "....DCCCCCCD....",
        "....DTCCCCTD....", "....DCTCCTCD....", "....DDDDDDDD...."],
    "warden_pantolonu": [
        "................", "................", "....DDDDDDDD....", "....DCCLCCCD....",
        "....DCTDDTCD....", "....DCTD.DTCD...", "....DCCD.DCCD...", "....DTCD.DTCD...",
        "....DCCD.DCCD...", "....DTCD.DTCD...", "....DDDD.DDDD..."],
    "warden_botlari": [
        "................", "................", "................", "................",
        "...DDDD..DDDD...", "...DCCD..DCCD...", "...DTCD..DTCD...", "...DCCD..DCCD...",
        "..DCCLD.DCCLD...", "..DTCCD.DTCCD...", "..DDDDD.DDDDD..."],
}
for name, rows in SPRITES.items():
    save(sprite(rows), f"textures/item/{name}.png")

icon = sprite(SPRITES["warden_ozu"]).resize((128, 128), Image.NEAREST)
save(icon, "icon.png")


def lerp(a, b, t):
    return tuple(int(a[i] + (b[i] - a[i]) * t) for i in range(len(a)))


def vein_pattern(w, h, base, vein, density, seed, alpha=255):
    rnd = random.Random(seed)
    img = Image.new("RGBA", (w, h))
    for y in range(h):
        for x in range(w):
            n = rnd.random() * 0.25
            v = (math.sin(x * 0.9 + math.sin(y * 0.7) * 2) + math.cos(y * 0.8 + x * 0.3)) * 0.5
            c = lerp(base, vein, max(0, min(1, (v - (1 - density)) * 3))) if v > 1 - density else base
            c = lerp(c, (0, 0, 0), n * 0.6)
            img.putpixel((x, y), (*c[:3], alpha))
    return img


# Warden Özü Bloğu
blk = vein_pattern(16, 16, (10, 40, 48), (41, 223, 235), 0.55, 3)
for x, y in [(7, 7), (8, 7), (7, 8), (8, 8)]:
    blk.putpixel((x, y), (190, 250, 255, 255))
save(blk, "textures/block/warden_ozu_blogu.png")

# Animasyonlu portal (16 kare)
frames = 16
portal = Image.new("RGBA", (16, 16 * frames))
for f in range(frames):
    t = f / frames * 2 * math.pi
    for y in range(16):
        for x in range(16):
            dx, dy = x - 7.5, y - 7.5
            r = math.hypot(dx, dy)
            a = math.atan2(dy, dx)
            s = (math.sin(a * 3 + r * 0.9 - t) + 1) / 2
            c = lerp((20, 60, 200), (120, 230, 255), s)
            portal.putpixel((x, y + 16 * f), (*c, 190))
save(portal, "textures/block/warden_portali.png")
with open(os.path.join(A, "textures/block/warden_portali.png.mcmeta"), "w") as fh:
    json.dump({"animation": {"frametime": 2}}, fh)

# Zırh katmanları (64x32)
l1 = vein_pattern(64, 32, (12, 60, 72), (41, 223, 235), 0.4, 11)
for y in range(0, 16):
    for x in range(32, 64):
        l1.putpixel((x, y), (0, 0, 0, 0))
save(l1, "textures/models/armor/warden_layer_1.png")
save(vein_pattern(64, 32, (12, 60, 72), (41, 223, 235), 0.4, 12), "textures/models/armor/warden_layer_2.png")

# Beyaz Warden dokusu (128x128, vanilla warden modeline uyar)
ww = Image.new("RGBA", (128, 128))
rnd = random.Random(5)
for y in range(128):
    for x in range(128):
        v = (math.sin(x * 0.35) * math.cos(y * 0.3) + 1) / 2
        c = lerp((235, 242, 248), (200, 225, 240), v * 0.7 + rnd.random() * 0.3)
        ww.putpixel((x, y), (*c, 255))
save(ww, "textures/entity/beyaz_warden.png")

# ---------------- modeller ----------------
for name in ["warden_ozu", "warden_kaski", "warden_gogusluk", "warden_pantolonu", "warden_botlari"]:
    wj(f"assets/{MOD}/models/item/{name}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/{name}"}})
for name in ["warden_kilici", "warden_kazmasi", "warden_baltasi", "warden_capasi"]:
    wj(f"assets/{MOD}/models/item/{name}.json", {"parent": "minecraft:item/handheld", "textures": {"layer0": f"{MOD}:item/{name}"}})
wj(f"assets/{MOD}/models/item/beyaz_warden_spawn_egg.json", {"parent": "minecraft:item/template_spawn_egg"})
wj(f"assets/{MOD}/models/item/warden_ozu_blogu.json", {"parent": f"{MOD}:block/warden_ozu_blogu"})
wj(f"assets/{MOD}/models/block/warden_ozu_blogu.json", {"parent": "minecraft:block/cube_all", "textures": {"all": f"{MOD}:block/warden_ozu_blogu"}})
wj(f"assets/{MOD}/blockstates/warden_ozu_blogu.json", {"variants": {"": {"model": f"{MOD}:block/warden_ozu_blogu"}}})

ptex = f"{MOD}:block/warden_portali"
wj(f"assets/{MOD}/models/block/warden_portali_ns.json", {
    "textures": {"particle": ptex, "portal": ptex},
    "elements": [{"from": [0, 0, 6], "to": [16, 16, 10], "faces": {
        "north": {"uv": [0, 0, 16, 16], "texture": "#portal"},
        "south": {"uv": [0, 0, 16, 16], "texture": "#portal"}}}]})
wj(f"assets/{MOD}/models/block/warden_portali_ew.json", {
    "textures": {"particle": ptex, "portal": ptex},
    "elements": [{"from": [6, 0, 0], "to": [10, 16, 16], "faces": {
        "east": {"uv": [0, 0, 16, 16], "texture": "#portal"},
        "west": {"uv": [0, 0, 16, 16], "texture": "#portal"}}}]})
wj(f"assets/{MOD}/blockstates/warden_portali.json", {"variants": {
    "axis=x": {"model": f"{MOD}:block/warden_portali_ns"},
    "axis=z": {"model": f"{MOD}:block/warden_portali_ew"}}})

# ---------------- dil dosyaları ----------------
names_tr = {
    "item.wardenmod.warden_ozu": "Warden Özü",
    "item.wardenmod.warden_kilici": "Warden Kılıcı",
    "item.wardenmod.warden_kazmasi": "Warden Kazması",
    "item.wardenmod.warden_baltasi": "Warden Baltası",
    "item.wardenmod.warden_capasi": "Warden Çapası",
    "item.wardenmod.warden_kaski": "Warden Kaskı",
    "item.wardenmod.warden_gogusluk": "Warden Göğüslüğü",
    "item.wardenmod.warden_pantolonu": "Warden Pantolonu",
    "item.wardenmod.warden_botlari": "Warden Botları",
    "item.wardenmod.beyaz_warden_spawn_egg": "Beyaz Warden Çağırma Yumurtası",
    "block.wardenmod.warden_ozu_blogu": "Warden Özü Bloğu",
    "block.wardenmod.warden_portali": "Warden Portalı",
    "entity.wardenmod.beyaz_warden": "Beyaz Warden",
    "biome.wardenmod.mavi_diyar": "BVA Diyarı",
    "itemGroup.wardenmod": "Warden Modu",
}
names_en = dict(names_tr)
names_en.update({
    "item.wardenmod.warden_ozu": "Warden Essence", "item.wardenmod.warden_kilici": "Warden Sword",
    "item.wardenmod.warden_kazmasi": "Warden Pickaxe", "item.wardenmod.warden_baltasi": "Warden Axe",
    "item.wardenmod.warden_capasi": "Warden Hoe", "item.wardenmod.warden_kaski": "Warden Helmet",
    "item.wardenmod.warden_gogusluk": "Warden Chestplate", "item.wardenmod.warden_pantolonu": "Warden Leggings",
    "item.wardenmod.warden_botlari": "Warden Boots", "item.wardenmod.beyaz_warden_spawn_egg": "White Warden Spawn Egg",
    "block.wardenmod.warden_ozu_blogu": "Block of Warden Essence", "block.wardenmod.warden_portali": "Warden Portal",
    "entity.wardenmod.beyaz_warden": "White Warden", "biome.wardenmod.mavi_diyar": "BVA Realm",
    "itemGroup.wardenmod": "Warden Mod",
})
wj(f"assets/{MOD}/lang/tr_tr.json", names_tr)
wj(f"assets/{MOD}/lang/en_us.json", names_en)

# ---------------- tarifler ----------------
E = {"item": f"{MOD}:warden_ozu"}
S = {"item": "minecraft:stick"}


def shaped(name, pattern, key, count=1):
    wj(f"data/{MOD}/recipe/{name}.json", {"type": "minecraft:crafting_shaped", "category": "equipment",
                                          "pattern": pattern, "key": key, "result": {"id": f"{MOD}:{name}", "count": count}})


shaped("warden_kilici", ["E", "E", "S"], {"E": E, "S": S})
shaped("warden_kazmasi", ["EEE", " S ", " S "], {"E": E, "S": S})
shaped("warden_baltasi", ["EE", "ES", " S"], {"E": E, "S": S})
shaped("warden_capasi", ["EE", " S", " S"], {"E": E, "S": S})
shaped("warden_kaski", ["EEE", "E E"], {"E": E})
shaped("warden_gogusluk", ["E E", "EEE", "EEE"], {"E": E})
shaped("warden_pantolonu", ["EEE", "E E", "E E"], {"E": E})
shaped("warden_botlari", ["E E", "E E"], {"E": E})
shaped("warden_ozu_blogu", ["EEE", "EEE", "EEE"], {"E": E})
wj(f"data/{MOD}/recipe/warden_ozu_from_block.json", {"type": "minecraft:crafting_shapeless", "category": "misc",
    "ingredients": [{"item": f"{MOD}:warden_ozu_blogu"}], "result": {"id": f"{MOD}:warden_ozu", "count": 9}})

# ---------------- loot tabloları ----------------
wj(f"data/{MOD}/loot_table/blocks/warden_ozu_blogu.json", {"type": "minecraft:block", "pools": [{
    "rolls": 1, "entries": [{"type": "minecraft:item", "name": f"{MOD}:warden_ozu_blogu"}],
    "conditions": [{"condition": "minecraft:survives_explosion"}]}]})
# Vanilla Warden: sculk katalizörü + 1-3 Warden Özü (Yağma ile daha fazla)
wj("data/minecraft/loot_table/entities/warden.json", {
    "type": "minecraft:entity",
    "pools": [
        {"rolls": 1, "bonus_rolls": 0, "entries": [{"type": "minecraft:item", "name": "minecraft:sculk_catalyst"}]},
        {"rolls": 1, "bonus_rolls": 0, "entries": [{"type": "minecraft:item", "name": f"{MOD}:warden_ozu", "functions": [
            {"function": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": 1, "max": 3}},
            {"function": "minecraft:enchanted_count_increase", "enchantment": "minecraft:looting",
             "count": {"type": "minecraft:uniform", "min": 0, "max": 1}}]}]},
    ],
    "random_sequence": "minecraft:entities/warden",
})

# ---------------- etiketler ----------------
wj("data/minecraft/tags/block/mineable/pickaxe.json", {"replace": False, "values": [f"{MOD}:warden_ozu_blogu"]})
wj("data/minecraft/tags/block/needs_diamond_tool.json", {"replace": False, "values": [f"{MOD}:warden_ozu_blogu"]})
for tag, items in {
    "swords": ["warden_kilici"], "pickaxes": ["warden_kazmasi"], "axes": ["warden_baltasi"], "hoes": ["warden_capasi"],
    "head_armor": ["warden_kaski"], "chest_armor": ["warden_gogusluk"], "leg_armor": ["warden_pantolonu"],
    "foot_armor": ["warden_botlari"],
    "trimmable_armor": ["warden_kaski", "warden_gogusluk", "warden_pantolonu", "warden_botlari"],
}.items():
    wj(f"data/minecraft/tags/item/{tag}.json", {"replace": False, "values": [f"{MOD}:{i}" for i in items]})

# ---------------- BVA Diyarı ----------------
def rgb(h):
    return int(h, 16)


wj(f"data/{MOD}/dimension_type/bva_diyari.json", {
    "ultrawarm": False, "natural": True, "piglin_safe": False, "respawn_anchor_works": False,
    "bed_works": True, "has_raids": False, "has_skylight": True, "has_ceiling": False,
    "coordinate_scale": 1.0, "ambient_light": 0.1, "fixed_time": 6000,
    "logical_height": 384, "min_y": -64, "height": 384,
    "infiniburn": "#minecraft:infiniburn_overworld", "effects": "minecraft:overworld",
    "monster_spawn_light_level": 0, "monster_spawn_block_light_limit": 0,
})
wj(f"data/{MOD}/dimension/bva_diyari.json", {
    "type": f"{MOD}:bva_diyari",
    "generator": {"type": "minecraft:noise", "settings": "minecraft:overworld",
                  "biome_source": {"type": "minecraft:fixed", "biome": f"{MOD}:mavi_diyar"}},
})
wj(f"data/{MOD}/worldgen/biome/mavi_diyar.json", {
    "has_precipitation": False, "temperature": 0.6, "downfall": 0.4,
    "effects": {
        "sky_color": rgb("3D8BFF"), "fog_color": rgb("8FD0FF"),
        "water_color": rgb("1E6BFF"), "water_fog_color": rgb("0A2A80"),
        "grass_color": rgb("3B7BFF"), "foliage_color": rgb("2F6CF0"),
        "ambient_particle": {"options": {"type": "minecraft:white_ash"}, "probability": 0.004},
        "mood_sound": {"sound": "minecraft:ambient.cave", "tick_delay": 6000, "block_search_extent": 8, "offset": 2.0},
    },
    "spawners": {}, "spawn_costs": {},
    "carvers": {"air": ["minecraft:cave", "minecraft:cave_extra_underground", "minecraft:canyon"]},
    "features": [
        [], [], [], [], [], [],
        ["minecraft:ore_dirt", "minecraft:ore_gravel", "minecraft:ore_coal_upper", "minecraft:ore_coal_lower",
         "minecraft:ore_iron_upper", "minecraft:ore_iron_middle", "minecraft:ore_iron_small", "minecraft:ore_gold",
         "minecraft:ore_redstone", "minecraft:ore_diamond", "minecraft:ore_lapis", "minecraft:ore_copper",
         f"{MOD}:olu_ruh_maden"],
        [], [],
        ["minecraft:trees_plains", "minecraft:flower_plains", "minecraft:patch_grass_plain",
         f"{MOD}:olu_ruh_yuzey"],
        ["minecraft:freeze_top_layer"],
    ],
})

# ---------------- Ölü Ruh Bloğu & Warden Ruhu ----------------
wj("wardenmod.mixins.json", {"required": True, "minVersion": "0.8", "package": "com.bva.wardenmod.mixin",
    "compatibilityLevel": "JAVA_21", "mixins": ["PlayerEntityMixin"], "injectors": {"defaultRequire": 1}})

# Doku: koyu mor-gri taş, içinde parlayan ruh yüzü
olu = vein_pattern(16, 16, (28, 26, 40), (70, 60, 95), 0.5, 21)
face = ["................", "................", "................", "................",
        "....LL....LL....", "....LC....CL....", "................", "................",
        "......TTTT......", ".....T....T.....", "................"]
for y, row in enumerate(face):
    for x, ch in enumerate(row):
        if ch != ".":
            olu.putpixel((x, y), {"L": (170, 245, 255, 255), "C": (41, 223, 235, 255), "T": (60, 150, 170, 255)}[ch])
save(olu, "textures/block/olu_ruh_blogu.png")
wj(f"assets/{MOD}/models/block/olu_ruh_blogu.json", {"parent": "minecraft:block/cube_all", "textures": {"all": f"{MOD}:block/olu_ruh_blogu"}})
wj(f"assets/{MOD}/models/item/olu_ruh_blogu.json", {"parent": f"{MOD}:block/olu_ruh_blogu"})
wj(f"assets/{MOD}/blockstates/olu_ruh_blogu.json", {"variants": {"": {"model": f"{MOD}:block/olu_ruh_blogu"}}})

# Warden Ruhu dokusu: soluk, parlak camgöbeği hayalet
wr = Image.new("RGBA", (128, 128))
rnd = random.Random(9)
for y in range(128):
    for x in range(128):
        v = (math.sin(y * 0.5 + x * 0.15) + 1) / 2
        c = lerp((140, 235, 255), (220, 255, 255), v * 0.6 + rnd.random() * 0.4)
        wr.putpixel((x, y), (*c, 255))
save(wr, "textures/entity/warden_ruhu.png")

# Dil
for path, extra in [(f"assets/{MOD}/lang/tr_tr.json", {"block.wardenmod.olu_ruh_blogu": "Ölü Ruh Bloğu", "entity.wardenmod.warden_ruhu": "Warden Ruhu"}),
                    (f"assets/{MOD}/lang/en_us.json", {"block.wardenmod.olu_ruh_blogu": "Dead Soul Block", "entity.wardenmod.warden_ruhu": "Warden Spirit"})]:
    full = os.path.join(RES, path)
    d = json.load(open(full, encoding="utf-8")); d.update(extra); wj(path, d)

# Kazma/çapa ile kazılabilir
wj("data/minecraft/tags/block/mineable/hoe.json", {"replace": False, "values": [f"{MOD}:olu_ruh_blogu"]})
wj("data/minecraft/tags/block/mineable/pickaxe.json", {"replace": False, "values": [f"{MOD}:warden_ozu_blogu", f"{MOD}:olu_ruh_blogu"]})

# Dünya üretimi: yüzeyde tek tek duran bloklar + yeraltında küçük damarlar
OLU = {"Name": f"{MOD}:olu_ruh_blogu"}
wj(f"data/{MOD}/worldgen/configured_feature/olu_ruh_yuzey.json", {"type": "minecraft:simple_block",
    "config": {"to_place": {"type": "minecraft:simple_state_provider", "state": OLU}}})
wj(f"data/{MOD}/worldgen/placed_feature/olu_ruh_yuzey.json", {"feature": f"{MOD}:olu_ruh_yuzey", "placement": [
    {"type": "minecraft:rarity_filter", "chance": 3},
    {"type": "minecraft:in_square"},
    {"type": "minecraft:heightmap", "heightmap": "MOTION_BLOCKING_NO_LEAVES"},
    {"type": "minecraft:block_predicate_filter", "predicate": {"type": "minecraft:all_of", "predicates": [
        {"type": "minecraft:matching_blocks", "blocks": "minecraft:air"},
        {"type": "minecraft:matching_blocks", "offset": [0, -1, 0], "blocks": ["minecraft:grass_block", "minecraft:dirt", "minecraft:stone"]}]}},
    {"type": "minecraft:biome"}]})
wj(f"data/{MOD}/worldgen/configured_feature/olu_ruh_maden.json", {"type": "minecraft:ore", "config": {
    "size": 5, "discard_chance_on_air_exposure": 0.0, "targets": [
        {"target": {"predicate_type": "minecraft:tag_match", "tag": "minecraft:stone_ore_replaceables"}, "state": OLU},
        {"target": {"predicate_type": "minecraft:tag_match", "tag": "minecraft:deepslate_ore_replaceables"}, "state": OLU}]}})
wj(f"data/{MOD}/worldgen/placed_feature/olu_ruh_maden.json", {"feature": f"{MOD}:olu_ruh_maden", "placement": [
    {"type": "minecraft:count", "count": 4},
    {"type": "minecraft:in_square"},
    {"type": "minecraft:height_range", "height": {"type": "minecraft:uniform",
        "min_inclusive": {"absolute": -48}, "max_inclusive": {"absolute": 64}}},
    {"type": "minecraft:biome"}]})

# ---------------- Fırlatılabilir diskler ----------------
DISKLER = {  # isim: (koyu, ana, parlak, TR, EN)
    "bakir_disk": ((110, 50, 30), (200, 110, 70), (240, 170, 120), "Bakır Disk", "Copper Disc"),
    "altin_disk": ((150, 110, 20), (235, 200, 50), (255, 245, 150), "Altın Disk", "Golden Disc"),
    "demir_disk": ((90, 90, 95), (190, 190, 195), (245, 245, 250), "Demir Disk", "Iron Disc"),
    "elmas_disk": ((20, 110, 110), (75, 225, 210), (200, 255, 250), "Elmas Disk", "Diamond Disc"),
    "netherite_disk": ((30, 25, 28), (75, 65, 70), (150, 130, 140), "Netherite Disk", "Netherite Disc"),
}
for name, (dk, md, lt, tr, en) in DISKLER.items():
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    for y in range(16):
        for x in range(16):
            r = math.hypot(x - 7.5, y - 7.5)
            if r > 7.0 or r < 1.6:
                continue
            if r > 6.0 or r < 2.5:
                c = dk
            elif (x - 7.5) + (y - 7.5) < -3 and r > 3.5:
                c = lt
            else:
                c = md
            img.putpixel((x, y), (*c, 255))
    # keskin çentikler
    for x, y in [(7, 1), (14, 7), (8, 14), (1, 8)]:
        img.putpixel((x, y), (*lt, 255))
    save(img, f"textures/item/{name}.png")
    wj(f"assets/{MOD}/models/item/{name}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/{name}"}})
    for path, val in [(f"assets/{MOD}/lang/tr_tr.json", tr), (f"assets/{MOD}/lang/en_us.json", en)]:
        full = os.path.join(RES, path)
        d = json.load(open(full, encoding="utf-8")); d[f"item.{MOD}.{name}"] = val; wj(path, d)

for name, mat in [("bakir_disk", "minecraft:copper_ingot"), ("altin_disk", "minecraft:gold_ingot"),
                  ("demir_disk", "minecraft:iron_ingot"), ("elmas_disk", "minecraft:diamond")]:
    wj(f"data/{MOD}/recipe/{name}.json", {"type": "minecraft:crafting_shaped", "category": "combat",
        "pattern": [" X ", "X X", " X "], "key": {"X": {"item": mat}}, "result": {"id": f"{MOD}:{name}", "count": 4}})
wj(f"data/{MOD}/recipe/netherite_disk.json", {"type": "minecraft:crafting_shapeless", "category": "combat",
    "ingredients": [{"item": f"{MOD}:elmas_disk"}, {"item": f"{MOD}:elmas_disk"}, {"item": f"{MOD}:elmas_disk"},
                    {"item": f"{MOD}:elmas_disk"}, {"item": "minecraft:netherite_ingot"}],
    "result": {"id": f"{MOD}:netherite_disk", "count": 4}})
for path, extra in [(f"assets/{MOD}/lang/tr_tr.json", {"entity.wardenmod.disk": "Disk"}),
                    (f"assets/{MOD}/lang/en_us.json", {"entity.wardenmod.disk": "Disc"})]:
    full = os.path.join(RES, path)
    d = json.load(open(full, encoding="utf-8")); d.update(extra); wj(path, d)
print("ok")

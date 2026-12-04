"""Platin seti ve Warden hayvanları için JSON kaynakları."""
import json, os, sys

ROOT = sys.argv[1]
MOD = "wardenmod"
RES = os.path.join(ROOT, "src/main/resources")


def wj(path, obj):
    full = os.path.join(RES, path)
    os.makedirs(os.path.dirname(full), exist_ok=True)
    with open(full, "w", encoding="utf-8") as f:
        json.dump(obj, f, indent=2, ensure_ascii=False)


def lang(extra_tr, extra_en):
    for code, extra in [("tr_tr", extra_tr), ("en_us", extra_en)]:
        p = f"assets/{MOD}/lang/{code}.json"
        d = json.load(open(os.path.join(RES, p), encoding="utf-8"))
        d.update(extra)
        wj(p, d)


# ---------- modeller
for n in ["ham_platin", "platin_kulcesi", "platin_kask", "platin_gogusluk", "platin_pantolon", "platin_botlar"]:
    wj(f"assets/{MOD}/models/item/{n}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/{n}"}})
wj(f"assets/{MOD}/models/item/platin_kilic.json", {"parent": "minecraft:item/handheld", "textures": {"layer0": f"{MOD}:item/platin_kilic"}})
for n in ["warden_koyun", "warden_inek", "warden_domuz"]:
    wj(f"assets/{MOD}/models/item/{n}_spawn_egg.json", {"parent": "minecraft:item/template_spawn_egg"})
for n in ["platin_cevheri", "derin_platin_cevheri"]:
    wj(f"assets/{MOD}/models/block/{n}.json", {"parent": "minecraft:block/cube_all", "textures": {"all": f"{MOD}:block/{n}"}})
    wj(f"assets/{MOD}/models/item/{n}.json", {"parent": f"{MOD}:block/{n}"})
    wj(f"assets/{MOD}/blockstates/{n}.json", {"variants": {"": {"model": f"{MOD}:block/{n}"}}})

lang({
    "block.wardenmod.platin_cevheri": "Platin Cevheri",
    "block.wardenmod.derin_platin_cevheri": "Derin Kayrak Platin Cevheri",
    "item.wardenmod.ham_platin": "Ham Platin",
    "item.wardenmod.platin_kulcesi": "Platin Külçesi",
    "item.wardenmod.platin_kilic": "Platin Kılıç",
    "item.wardenmod.platin_kask": "Platin Kask",
    "item.wardenmod.platin_gogusluk": "Platin Göğüslük",
    "item.wardenmod.platin_pantolon": "Platin Pantolon",
    "item.wardenmod.platin_botlar": "Platin Botlar",
    "entity.wardenmod.warden_koyun": "Warden Koyun",
    "entity.wardenmod.warden_inek": "Warden İnek",
    "entity.wardenmod.warden_domuz": "Warden Domuz",
    "item.wardenmod.warden_koyun_spawn_egg": "Warden Koyun Çağırma Yumurtası",
    "item.wardenmod.warden_inek_spawn_egg": "Warden İnek Çağırma Yumurtası",
    "item.wardenmod.warden_domuz_spawn_egg": "Warden Domuz Çağırma Yumurtası",
}, {
    "block.wardenmod.platin_cevheri": "Platinum Ore",
    "block.wardenmod.derin_platin_cevheri": "Deepslate Platinum Ore",
    "item.wardenmod.ham_platin": "Raw Platinum",
    "item.wardenmod.platin_kulcesi": "Platinum Ingot",
    "item.wardenmod.platin_kilic": "Platinum Sword",
    "item.wardenmod.platin_kask": "Platinum Helmet",
    "item.wardenmod.platin_gogusluk": "Platinum Chestplate",
    "item.wardenmod.platin_pantolon": "Platinum Leggings",
    "item.wardenmod.platin_botlar": "Platinum Boots",
    "entity.wardenmod.warden_koyun": "Warden Sheep",
    "entity.wardenmod.warden_inek": "Warden Cow",
    "entity.wardenmod.warden_domuz": "Warden Pig",
    "item.wardenmod.warden_koyun_spawn_egg": "Warden Sheep Spawn Egg",
    "item.wardenmod.warden_inek_spawn_egg": "Warden Cow Spawn Egg",
    "item.wardenmod.warden_domuz_spawn_egg": "Warden Pig Spawn Egg",
})

# ---------- tarifler
P = {"item": f"{MOD}:platin_kulcesi"}
S = {"item": "minecraft:stick"}


def shaped(name, pattern, key):
    wj(f"data/{MOD}/recipe/{name}.json", {"type": "minecraft:crafting_shaped", "category": "equipment",
        "pattern": pattern, "key": key, "result": {"id": f"{MOD}:{name}", "count": 1}})


shaped("platin_kilic", ["P", "P", "S"], {"P": P, "S": S})
shaped("platin_kask", ["PPP", "P P"], {"P": P})
shaped("platin_gogusluk", ["P P", "PPP", "PPP"], {"P": P})
shaped("platin_pantolon", ["PPP", "P P", "P P"], {"P": P})
shaped("platin_botlar", ["P P", "P P"], {"P": P})
for src in ["ham_platin", "platin_cevheri", "derin_platin_cevheri"]:
    for typ, t in [("smelting", 200), ("blasting", 100)]:
        wj(f"data/{MOD}/recipe/platin_kulcesi_{typ}_{src}.json", {"type": f"minecraft:{typ}", "category": "misc",
            "ingredient": {"item": f"{MOD}:{src}"}, "result": {"id": f"{MOD}:platin_kulcesi"},
            "experience": 1.0, "cookingtime": t})

# ---------- cevher loot (İpeksi Dokunuş -> blok, yoksa ham platin + Servet)
SILK = {"condition": "minecraft:match_tool", "predicate": {"predicates": {"minecraft:enchantments": [
    {"enchantments": "minecraft:silk_touch", "levels": {"min": 1}}]}}}
for n in ["platin_cevheri", "derin_platin_cevheri"]:
    wj(f"data/{MOD}/loot_table/blocks/{n}.json", {"type": "minecraft:block", "pools": [{"rolls": 1, "bonus_rolls": 0,
        "entries": [{"type": "minecraft:alternatives", "children": [
            {"type": "minecraft:item", "name": f"{MOD}:{n}", "conditions": [SILK]},
            {"type": "minecraft:item", "name": f"{MOD}:ham_platin", "functions": [
                {"function": "minecraft:apply_bonus", "enchantment": "minecraft:fortune", "formula": "minecraft:ore_drops"},
                {"function": "minecraft:explosion_decay"}]}]}]}]})

# ---------- hayvan loot tabloları
YAKILMIS = {"function": "minecraft:furnace_smelt", "conditions": [{"condition": "minecraft:entity_properties",
    "entity": "this", "predicate": {"flags": {"is_on_fire": True}}}]}


def hayvan(name, drops):
    pools = []
    for item, lo, hi, smelt in drops:
        f = [{"function": "minecraft:set_count", "count": {"type": "minecraft:uniform", "min": lo, "max": hi}}]
        if smelt:
            f.append(YAKILMIS)
        f.append({"function": "minecraft:enchanted_count_increase", "enchantment": "minecraft:looting",
                  "count": {"type": "minecraft:uniform", "min": 0, "max": 1}})
        pools.append({"rolls": 1, "bonus_rolls": 0, "entries": [{"type": "minecraft:item", "name": item, "functions": f}]})
    wj(f"data/{MOD}/loot_table/entities/{name}.json", {"type": "minecraft:entity", "pools": pools})


hayvan("warden_inek", [("minecraft:leather", 0, 2, False), ("minecraft:beef", 1, 3, True)])
hayvan("warden_domuz", [("minecraft:porkchop", 1, 3, True)])
hayvan("warden_koyun", [("minecraft:mutton", 1, 2, True)])

# ---------- etiketler (tam listeler)
wj("data/minecraft/tags/block/mineable/pickaxe.json", {"replace": False, "values": [
    f"{MOD}:warden_ozu_blogu", f"{MOD}:olu_ruh_blogu", f"{MOD}:platin_cevheri", f"{MOD}:derin_platin_cevheri"]})
wj("data/minecraft/tags/block/needs_iron_tool.json", {"replace": False, "values": [
    f"{MOD}:platin_cevheri", f"{MOD}:derin_platin_cevheri"]})
for tag, items in {
    "swords": ["warden_kilici", "platin_kilic"],
    "head_armor": ["warden_kaski", "platin_kask"], "chest_armor": ["warden_gogusluk", "platin_gogusluk"],
    "leg_armor": ["warden_pantolonu", "platin_pantolon"], "foot_armor": ["warden_botlari", "platin_botlar"],
    "trimmable_armor": ["warden_kaski", "warden_gogusluk", "warden_pantolonu", "warden_botlari",
                        "platin_kask", "platin_gogusluk", "platin_pantolon", "platin_botlar"],
}.items():
    wj(f"data/minecraft/tags/item/{tag}.json", {"replace": False, "values": [f"{MOD}:{i}" for i in items]})

# ---------- platin cevheri dünya üretimi (normal dünya, yeraltı)
wj(f"data/{MOD}/worldgen/configured_feature/platin_cevheri.json", {"type": "minecraft:ore", "config": {
    "size": 6, "discard_chance_on_air_exposure": 0.3, "targets": [
        {"target": {"predicate_type": "minecraft:tag_match", "tag": "minecraft:stone_ore_replaceables"},
         "state": {"Name": f"{MOD}:platin_cevheri"}},
        {"target": {"predicate_type": "minecraft:tag_match", "tag": "minecraft:deepslate_ore_replaceables"},
         "state": {"Name": f"{MOD}:derin_platin_cevheri"}}]}})
wj(f"data/{MOD}/worldgen/placed_feature/platin_cevheri.json", {"feature": f"{MOD}:platin_cevheri", "placement": [
    {"type": "minecraft:count", "count": 5},
    {"type": "minecraft:in_square"},
    {"type": "minecraft:height_range", "height": {"type": "minecraft:trapezoid",
        "min_inclusive": {"absolute": -64}, "max_inclusive": {"absolute": 32}}},
    {"type": "minecraft:biome"}]})
print("platin/mobs ok")

# Tek kaynak: 40 silahın bütün özellikleri + model parçaları
# ozellik: hasar, bekleme(tick), sarjor, dolum(tick), menzil, sapma(derece), sacma, tepme, zoom(1=yok), oto, mod, muhimmat, ses, perde
S=[]
def g(id,ad,tur,hasar,bek,sar,dol,menzil,sapma,sacma,tepme,zoom,oto,ses,perde,ek,model,mod='MERMI',muh=None):
    muh=muh or {'TABANCA':'tabanca_mermisi','SMG':'tabanca_mermisi','TUFEK':'tufek_mermisi','MAKINELI':'tufek_mermisi','POMPALI':'fisek','NISANCI':'nisanci_mermisi'}[tur]
    S.append(dict(id=id,ad=ad,tur=tur,hasar=hasar,bek=bek,sar=sar,dol=dol,menzil=menzil,sapma=sapma,sacma=sacma,tepme=tepme,zoom=zoom,oto=oto,mod=mod,muh=muh,ses=ses,perde=perde,ek=ek,model=model))
M=dict
# --- Tabancalar
T='TABANCA'
g('cep_tabancasi','Cep Tabancası',T,4,5,8,22,40,2.0,1,1.2,1.2,0,'tabanca',1.2,'cobblestone',M(t='tab',boy=6,m='gumus',k='siyah'))
g('polis_tabancasi','Polis Tabancası',T,5,4,15,26,48,1.6,1,1.3,1.25,0,'tabanca',1.0,'iron_ingot',M(t='tab',boy=8,m='siyah',k='polimer'))
g('susturuculu_tabanca','Susturuculu Tabanca',T,5.5,5,12,26,48,1.2,1,1.0,1.25,0,'susturucu',1.1,'black_wool',M(t='tab',boy=8,m='koyu',k='siyah',sus=1))
g('seri_tabanca','Seri Tabanca',T,3.5,2,20,30,36,3.6,1,0.9,1.2,1,'tabanca',1.3,'redstone',M(t='tab',boy=8,m='polimer',k='kirmizi',uzunsar=1))
g('agir_tabanca','Ağır Tabanca',T,11,9,7,32,56,1.6,1,3.4,1.3,0,'tabanca',0.75,'diamond',M(t='tab',boy=10,m='gumus',k='ahsap',kalin=1))
g('altin_tabanca','Altın Tabanca',T,10,6,10,28,52,1.2,1,2.0,1.3,0,'tabanca',0.9,'gold_ingot',M(t='tab',boy=9,m='altin',k='beyaz'))
g('altipatlar','Altıpatlar',T,9,8,6,40,50,1.6,1,2.6,1.25,0,'tabanca',0.82,'copper_ingot',M(t='alti',boy=6,m='metal',k='ahsap'))
g('kovboy_altipatlari','Kovboy Altıpatları',T,12,10,6,44,64,0.9,1,3.0,1.4,0,'tabanca',0.68,'leather',M(t='alti',boy=11,m='pirinc',k='koyuahsap'))
# --- SMG
T='SMG'
g('mini_makineli','Mini Makineli',T,3.5,2,25,30,36,3.2,1,0.8,1.2,1,'smg',1.25,'cobblestone',M(m='siyah',govde=8,namlu=2,sar='kabza',dip='yok'))
g('kompakt_smg','Kompakt SMG',T,4,2,30,32,44,2.4,1,0.8,1.25,1,'smg',1.1,'iron_ingot',M(m='polimer',govde=10,namlu=4,sar='duz',dip='iskelet',nisan='nokta'))
g('sehir_smg','Şehir SMG',T,4.5,2,30,34,48,2.0,1,0.9,1.3,1,'smg',1.0,'blue_dye',M(m='mavi',govde=11,namlu=4,sar='egik',dip='kisa',kund=4,kundm='siyah',nisan='nokta',kulp=1))
g('tamburlu_smg','Tamburlu SMG',T,4.5,2,50,48,44,2.9,1,1.0,1.2,1,'smg',0.88,'oak_planks',M(m='koyu',k='ahsap',govde=11,namlu=6,sar='tambur',dip='ahsap',kund=4,kundm='ahsap'))
g('sessiz_smg','Sessiz SMG',T,4.5,2,30,32,48,1.7,1,0.7,1.3,1,'susturucu',1.25,'black_wool',M(m='siyah',govde=10,namlu=2,sar='duz',dip='iskelet',sus=1,nisan='nokta'))
g('yildirim_smg','Yıldırım SMG',T,3,1,45,38,40,3.4,1,0.6,1.2,1,'smg',1.45,'glowstone_dust',M(m='sari',k='siyah',govde=11,namlu=3,sar='ust',dip='kisa'))
# --- Piyade tüfekleri
T='TUFEK'
g('piyade_tufegi','Piyade Tüfeği',T,6,3,30,42,80,1.4,1,1.3,1.4,1,'tufek',1.0,'iron_ingot',M(m='siyah',govde=9,namlu=7,sar='egik',dip='tam',kund=6,kundm='polimer'))
g('ahsap_tufek','Ahşap Kundaklı Tüfek',T,7,3,30,44,76,2.0,1,1.8,1.35,1,'tufek',0.86,'oak_planks',M(m='koyu',k='ahsap',govde=9,namlu=6,sar='muz',dip='ahsap',kund=6,kundm='ahsap'))
g('komando_tufegi','Komando Tüfeği',T,5.5,2,30,38,70,1.8,1,1.1,1.4,1,'tufek',1.12,'green_dye',M(m='yesil',govde=9,namlu=4,sar='egik',dip='iskelet',kund=5,kundm='siyah',nisan='nokta',kulp=1))
g('kisa_govdeli_tufek','Kısa Gövdeli Tüfek',T,6,2,30,46,76,1.6,1,1.2,1.5,1,'tufek',1.06,'quartz',M(m='gri',govde=11,namlu=6,sar='arka',dip='bull',nisan='tasima',kund=4,kundm='siyah'))
g('agir_tufek','Ağır Piyade Tüfeği',T,9,4,20,46,96,1.2,1,2.2,1.5,1,'tufek',0.76,'coal_block',M(m='metal',k='siyah',govde=10,namlu=9,sar='duz',dip='tam',kund=7,kundm='siyah',nisan='nokta'))
g('col_tufegi','Çöl Tüfeği',T,6.5,3,30,42,84,1.2,1,1.3,1.6,1,'tufek',0.95,'sandstone',M(m='kum',k='siyah',govde=9,namlu=7,sar='egik',dip='tam',kund=6,kundm='kum',nisan='kisa',kulp=1))
g('kar_tufegi','Kar Tüfeği',T,6.5,3,35,42,84,1.2,1,1.2,1.5,1,'tufek',1.03,'snow_block',M(m='beyaz',k='gri',govde=9,namlu=7,sar='egik',dip='iskelet',kund=6,kundm='beyaz',nisan='nokta',sus=1))
g('keskin_piyade_tufegi','Keskin Piyade Tüfeği',T,12,6,15,44,120,0.5,1,2.4,2.6,0,'tufek',0.7,'diamond',M(m='yesil',k='siyah',govde=10,namlu=11,sar='duz',dip='tam',kund=7,kundm='yesil',nisan='kisa'))
# --- Pompalılar
T='POMPALI'
g('cifte','Çifte',T,3.2,8,2,36,24,6.5,9,5.0,1.15,0,'pompali',0.9,'oak_planks',M(m='metal',k='ahsap',govde=5,namlu=13,cift=1,sar='yok',dip='ahsap',kund=6,kundm='ahsap'))
g('kesik_cifte','Kesik Çifte',T,3.4,7,2,30,14,11,10,5.5,1.1,0,'pompali',1.1,'flint',M(m='koyu',k='koyuahsap',govde=5,namlu=6,cift=1,sar='yok',dip='yok',kund=3,kundm='koyuahsap'))
g('pompali_tufek','Pompalı Tüfek',T,2.8,16,7,56,28,5.5,9,4.2,1.2,0,'pompali',1.0,'iron_ingot',M(m='siyah',k='ahsap',govde=8,namlu=11,alt=1,sar='yok',dip='ahsap',pompa='ahsap'))
g('taktik_pompali','Taktik Pompalı',T,2.8,11,8,50,30,4.8,9,3.6,1.25,0,'pompali',1.08,'gunpowder',M(m='polimer',k='siyah',govde=8,namlu=11,alt=1,sar='yok',dip='iskelet',pompa='siyah',nisan='nokta',fisek=1))
g('otomatik_pompali','Otomatik Pompalı',T,2.2,6,12,60,24,7,8,2.8,1.15,1,'pompali',1.2,'redstone_block',M(m='kirmizi',k='siyah',govde=11,namlu=8,sar='tambur',dip='tam',kund=5,kundm='siyah'))
# --- Keskin nişancılar
T='NISANCI'
g('avci_tufegi','Avcı Tüfeği',T,16,22,5,54,140,0.15,1,4.0,4,0,'nisanci',1.15,'oak_planks',M(m='metal',k='ahsap',govde=8,namlu=13,sar='yok',dip='ahsap',kund=8,kundm='ahsap',nisan='uzun',surgu=1))
g('surgulu_nisanci','Sürgülü Nişancı',T,22,28,5,58,180,0.08,1,4.6,6,0,'nisanci',1.0,'green_dye',M(m='yesil',k='yesil',govde=9,namlu=15,sar='kucuk',dip='tam',kund=7,kundm='yesil',nisan='uzun',surgu=1,ayak=1))
g('yari_oto_nisanci','Yarı Otomatik Nişancı',T,14,11,10,54,160,0.2,1,3.2,5,0,'nisanci',1.2,'redstone',M(m='kum',k='siyah',govde=10,namlu=13,sar='duz',dip='tam',kund=8,kundm='kum',nisan='uzun'))
g('sessiz_nisanci','Sessiz Nişancı',T,18,24,7,56,150,0.1,1,3.2,6,0,'susturucu',0.7,'black_wool',M(m='siyah',k='siyah',govde=9,namlu=9,sar='kucuk',dip='iskelet',kund=7,kundm='polimer',nisan='uzun',sus=1,surgu=1))
g('agir_nisanci','Ağır Nişancı',T,36,42,5,74,240,0.05,1,8.0,8,0,'nisanci',0.72,'netherite_scrap',M(m='koyu',k='siyah',govde=12,namlu=14,kalin=1,sar='duz',dip='tam',kund=5,kundm='koyu',nisan='uzun',ayak=1,fren=1))
# --- Makineliler
T='MAKINELI'
g('hafif_makineli','Hafif Makineli',T,5.5,2,75,76,80,2.4,1,1.3,1.3,1,'makineli',1.1,'iron_block',M(m='yesil',k='siyah',govde=11,namlu=10,sar='kutu',dip='tam',kund=6,kundm='siyah',ayak=1))
g('agir_makineli','Ağır Makineli',T,7,2,100,96,90,2.8,1,1.7,1.25,1,'makineli',0.85,'gold_block',M(m='koyu',k='siyah',govde=13,namlu=11,kalin=1,sar='kutu',dip='tam',kund=5,kundm='koyu',ayak=1,serit=1))
g('doner_namlulu','Döner Namlulu Makineli',T,4,1,200,120,70,4.0,1,0.6,1.15,1,'makineli',1.35,'diamond_block',M(t='mini',m='metal',k='siyah'))
# --- Ağır silahlar
T='AGIR'
g('roketatar','Roketatar',T,24,30,1,60,120,0.6,1,5.0,1.5,0,'roket',1.0,'tnt',M(t='roket',m='yesil',k='siyah',adet=1),'ROKET','roket')
g('dortlu_roketatar','Dörtlü Roketatar',T,20,12,4,100,120,1.6,1,4.0,1.4,0,'roket',1.2,'netherite_scrap',M(t='roket',m='kum',k='siyah',adet=4),'ROKET','roket')
g('bombaatar','Bombaatar',T,16,14,6,80,80,1.2,1,3.4,1.2,0,'bombaatar',1.0,'fire_charge',M(t='bomba',m='polimer',k='siyah'),'BOMBA','bomba_mermisi')
# --- Özel silahlar
T='OZEL'
g('alev_makinesi','Alev Makinesi',T,2.5,2,100,70,9,9,1,0.15,1.1,1,'alev',1.0,'blaze_rod',M(t='alev',m='kirmizi',k='siyah'),'ALEV','yakit_tupu')
g('lazer_tufegi','Lazer Tüfeği',T,10,5,25,50,140,0.1,1,0.6,2.2,1,'lazer',1.0,'amethyst_shard',M(t='lazer',m='beyaz',k='siyah'),'LAZER','enerji_hucresi')
assert len(S)==40 and len({s['id'] for s in S})==40, len(S)

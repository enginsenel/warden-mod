import json,os,math,random,sys
import numpy as np, soundfile as sf
from PIL import Image
sys.path.insert(0,os.path.dirname(__file__))
from silahlar import S
A='src/main/resources/assets/silahmodu/'; D='src/main/resources/data/silahmodu/'
for d in ['textures/item','textures/entity','sounds','lang','items','models/item']: os.makedirs(A+d,exist_ok=True)
for d in ['recipe','loot_table/entities']: os.makedirs(D+d,exist_ok=True)
J=lambda p,o:json.dump(o,open(p,'w'),ensure_ascii=False,indent=1)
# ===== ikonlar =====
K={'.':None,'#':(28,28,32),'a':(236,186,52),'b':(196,146,34),'c':(255,224,120),'k':(196,108,72),'l':(150,76,46),'r':(196,44,40),'s':(140,26,26),'g':(120,126,136),'h':(178,186,196),'d':(70,74,82),'y':(92,116,62),'z':(64,82,44),'i':(60,250,240),'j':(24,150,170),'o':(240,130,30),'w':(226,230,234),'t':(146,94,48),'u':(92,56,32)}
IK={
'tabanca_mermisi':["................","................","......##........",".....#kk#.......","....#kkll#..##..","....#kkll#.#kk#.","....#caab##kkll#","....#caab##kkll#","....#caab##caab#","....#caab##caab#","....#caab##caab#","....#caab##caab#","....#bbbb##caab#",".....####.#bbbb#","...........####.","................"],
'tufek_mermisi':["......#.........",".....#k#........",".....#k#...#....","....#kkl#.#k#...","....#kkl#.#k#...","....#kkl##kkl#..","....#cab##kkl#..","....#cab##kkl#..","...#caab#caab#..","...#caab#caab#..","...#caab#caab#..","...#caab#caab#..","...#caab#caab#..","...#bbbb#caab#..","....####.bbbb#..",".........####..."],
'fisek':["................","....#####.......","...#rrrrs#......","...#wrrrs#......","...#wrrrs#####..","...#wrrrs#rrrs#.","...#wrrrs#rrrs#.","...#wrrrs#rrrs#.","...#wrrrs#rrrs#.","...#wrrrs#rrrs#.","...#caaab#rrrs#.","...#caaab#rrrs#.","...#bbbbb#caab#.","....#####.bbbb#.","..........####..","................"],
'nisanci_mermisi':[".......##.......","......#hg#......","......#hg#......",".....#hhgg#.....",".....#hhgg#.....",".....#hhgg#.....",".....#kkll#.....",".....#caab#.....","....#caaabb#....","....#caaabb#....","....#caaabb#....","....#caaabb#....","....#caaabb#....","....#caaabb#....","....#bbbbbb#....",".....######....."],
'roket':["............###.","...........#rr#.","..........#rrs#.",".........#rrs#..","........#yrs#...",".......#yyz#....","......#yyz#.....",".....#yyz#......","....#yyz#.......","..##yyz#........",".#d#yz#.........",".#dd##..........","..#dd##.........","..##ddd#........","....###.........","................"],
'bomba_mermisi':["................",".....#####......","....#ooooo#.....","...#owoooob#....","...#owooobb#....","...#oooobbb#....","...#########....","...#yyyyyzz#....","...#yyyyyzz#....","...#yyyyyzz#....","...#yyyyyzz#....","...#caaaabb#....","...#caaaabb#....","....#bbbbb#.....",".....#####......","................"],
'yakit_tupu':["......####......",".....#gggg#.....","......#dd#......",".....######.....","....#rrrrss#....","...#wrrrrrss#...","...#wrrrrrss#...","...#wrr#rrss#...","...#wr#o#rss#...","...#w#oco#ss#...","...#w#oco#ss#...","...#wr###rss#...","...#wrrrrrss#...","....#rrrrss#....",".....######.....","................"],
'enerji_hucresi':["................",".....######.....","....#hhhhgg#....","....########....","....#iiiijj#....","....#iwiijj#....","....#iwiijj#....","....#gggggg#....","....#iiiijj#....","....#iwiijj#....","....#iwiijj#....","....########....","....#hhhhgg#....",".....######.....","................","................"],
'namlu':["................","............##..","...........#hg#.","..........#hggd#",".........#hggd#.","........#hggd#..",".......#hggd#...","......#hggd#....",".....#hggd#.....","....#hggd#......","...#hggd#.......","..#hggd#........",".#hggd#.........",".#ggd#..........","..###...........","................"],
'silah_govdesi':["................","................","................","..############..",".#hhhhhhhhhhhg#.",".#hgggggggggdd#.",".#gg####ggggdd#.",".#gg#dd#ggggdd#.",".#gg####ggggdd#.",".#gdddddddddd#..","..###d###d###...","...#gd#.#d#.....","...#gd###d#.....","...#gdddd#......","....#####.......","................"],
'kabza':["................","....########....","...#tttttttu#...","...#tttttttu#...","....#ttttuu#....","....#tuttuu#....","....#ttutuu#....","....#tuttuu#....",".....#ttutuu#...",".....#tuttuu#...",".....#ttutuu#...",".....#tttttuu#..","......#tttttu#..","......#uuuuuu#..",".......######...","................"],
'cete_uyesi_spawn_egg':["................","......####......",".....#dddd#.....","....#dddddd#....","...#dddddddd#...","...#dggddggd#...","..#dgwggggwgd#..","..#dggggggggd#..","..#rrrrrrrrrr#..","..#rsrrsrrsrr#..","..#rrrrrrrrrs#..","..#srrrrrrrrs#..","...#srrrrrrs#...","....#srrrrs#....",".....######.....","................"],
}
for n,rows in IK.items():
    im=Image.new('RGBA',(16,16)); assert len(rows)==16,n
    for y,r in enumerate(rows):
        assert len(r)==16,(n,y,len(r))
        for x,c in enumerate(r):
            if K[c]: im.putpixel((x,y),K[c]+(255,))
    im.save(A+f'textures/item/{n}.png')
    J(A+f'models/item/{n}.json',{'parent':'minecraft:item/generated','textures':{'layer0':f'silahmodu:item/{n}'}})
    J(A+f'items/{n}.json',{'model':{'type':'minecraft:model','model':f'silahmodu:item/{n}'}})
# ===== çete dokuları (64x64, eski düzen: sol kol/bacak ayna) =====
CETE=[('kizil_kurtlar',(176,34,34),(34,32,36)),('kara_yilanlar',(46,140,60),(26,28,30)),('mavi_kopekbaliklari',(36,96,190),(52,58,72)),('altin_akrepler',(226,176,40),(60,40,30))]
TEN=[(222,176,140),(190,136,98),(236,196,164),(146,98,68)]; SAC=[(40,28,20),(20,18,18),(120,78,40),(70,66,64)]
def skin(renk,ceket,ten,sac,tip,seed):
    rnd=random.Random(seed); im=Image.new('RGBA',(64,64)); px=im.load()
    def f(x,y,w,h,c,n=.06):
        for j in range(y,y+h):
            for i in range(x,x+w):
                k=1+rnd.uniform(-n,n); px[i,j]=tuple(max(0,min(255,int(v*k))) for v in c)+(255,)
    koyu=lambda c,k=.7:tuple(int(v*k) for v in c)
    # kafa: üst(8,0) alt(16,0) sağ(0,8) ön(8,8) sol(16,8) arka(24,8)
    f(8,0,8,8,sac); f(16,0,8,8,ten); f(0,8,32,8,ten)
    f(0,8,32,2,sac); f(24,8,8,6,sac); f(0,10,2,3,sac); f(22,10,2,3,sac)
    for x in(9,13): px[x,12]=(245,245,245,255); px[x+1,12]=(30,30,30,255)
    px[10,12]=(30,30,30,255); px[9,12]=(245,245,245,255); px[13,12]=(30,30,30,255); px[14,12]=(245,245,245,255)
    f(9,11,2,1,koyu(sac)); f(13,11,2,1,koyu(sac)); f(11,13,2,1,koyu(ten,.88))
    if tip in(0,1):  # maske bandana (yüzün altı)
        f(0,13,32,3,renk); 
        for x in range(1,32,3): px[x,14]=tuple(min(255,v+70) for v in renk)+(255,)
    if tip==0: # bere: üst katman
        f(40,0,8,8,ceket); f(32,8,32,3,ceket); f(32,11,32,1,renk)
    if tip==1: # kapüşon
        f(40,0,8,8,koyu(ceket,1.2)); f(32,8,32,2,koyu(ceket,1.2)); f(32,8,7,8,koyu(ceket,1.2)); f(49,8,15,8,koyu(ceket,1.2)); f(40,8,1,8,koyu(ceket)); f(47,8,1,8,koyu(ceket))
    if tip==2: # güneş gözlüğü + kafa bandı
        f(8,12,8,1,(16,16,20)); f(9,12,3,2,(16,16,20)); f(13,12,3,2,(16,16,20)); px[9,12]=(90,100,120,255); px[13,12]=(90,100,120,255); f(0,12,8,1,(16,16,20)); f(16,12,8,1,(16,16,20))
        f(32,9,32,2,renk); f(10,14,4,1,koyu(ten,.6))
    if tip==3: # reis: fötr şapka, gözlük, puro, sakal
        f(40,0,8,8,(24,24,28)); f(32,8,32,2,(24,24,28)); f(32,10,32,1,renk)
        f(8,12,8,1,(16,16,20)); f(9,12,3,2,(16,16,20)); f(13,12,3,2,(16,16,20)); px[9,12]=(120,130,150,255); px[13,12]=(120,130,150,255)
        f(8,14,8,2,sac); f(0,13,8,3,sac); f(16,13,8,3,sac); f(11,14,2,1,(120,60,50)); px[14,14]=(150,96,50,255); px[15,14]=(255,120,30,255)
    # gövde: üst(20,16) alt(28,16) sağ(16,20) ön(20,20) sol(28,20) arka(32,20)
    g=(30,30,36) if tip==3 else ceket
    f(16,16,24,16,g); f(16,30,24,2,(40,30,22)); f(23,30,2,2,(200,180,90))
    if tip==3:
        f(23,20,2,10,(235,235,235)); f(23,20,1,8,renk); f(24,20,1,7,renk)
        for x in(21,22,25,26): px[x,22 if x in(22,25) else 21]=(250,206,70,255)
        px[23,23]=(250,206,70,255); px[24,23]=(250,206,70,255); px[21,24]=(210,210,210,255)
    else:
        f(23,20,2,10,(205,205,205) if tip==1 else koyu(g,.75)); f(20,24,1,1,renk); f(26,23,1,2,renk)
        f(16,28,24,1,renk)
    # arkada amblem
    e={0:["r......r","rr....rr","rrrrrrrr","rwrrrrwr",".rrrrrr.","..rrrr..","...rr..."],1:["..rrrr..",".rr..rr.",".rr.....","..rrrr..",".....rr.",".rr..rr.","..rrrr.."],2:["...r....","..rr....",".rrrr..r","rrwrrrrr",".rrrrrr.","..r.r..r","........"],3:["....rrr.","...r...r","...r....","r..rr..r","rr.rr.rr",".rrrrrr.","..r..r.."]}[CI]
    for j,r in enumerate(e):
        for i,c in enumerate(r):
            if c!='.': px[32+i,21+j]=((255,255,255) if c=='w' else renk)+(255,)
    # kol: (40,16) 16 geniş; bacak: (0,16)
    f(40,16,16,16,g); f(48,16,4,4,ten); f(40,29,16,3,(24,24,26) if tip!=2 else ten); f(40,23,16,1,renk)
    if tip==2: f(40,24,16,5,ten); f(44,25,2,2,koyu(renk)); f(41,26,2,1,koyu(renk))
    p=(26,26,30) if tip==3 else rnd.choice([(48,62,92),(56,54,50),(40,40,44)])
    f(0,16,16,12,p); f(0,28,16,4,(28,22,20)); f(8,16,4,4,(28,22,20)); f(0,31,16,1,(210,210,210) if tip==1 else (16,14,14))
    if tip in(0,2): f(4,23,3,2,koyu(p,.8))
    # yeni düzen sol uzuvları da dolu olsun
    im.paste(im.crop((0,16,16,32)),(16,48)); im.paste(im.crop((40,16,56,32)),(32,48)); return im
for CI,(n,r,c) in enumerate(CETE):
    for t in range(4): skin(r,c,TEN[(CI+t)%4],SAC[(CI*3+t)%4],t,CI*10+t).save(A+f'textures/entity/{n}_{t}.png')
# ===== dürbün =====
os.makedirs(A+'textures/gui',exist_ok=True); yy,xx=np.mgrid[0:512,0:512]; rr=np.hypot(xx-255.5,yy-255.5); al=np.clip((rr-228)/2,0,1); al=np.maximum(al,np.clip((rr-190)/38,0,1)**2*.55)
Image.fromarray(np.dstack([np.zeros((512,512,3)),al*255]).astype(np.uint8),'RGBA').save(A+'textures/gui/durbun.png')
# ===== sesler =====
SR=44100; rng=np.random.default_rng(3)
def nz(n): return rng.standard_normal(n)
def lp(x,f):
    X=np.fft.rfft(x); q=np.fft.rfftfreq(len(x),1/SR); return np.fft.irfft(X/(1+(q/f)**4)**.5,len(x))
def hp(x,f):
    X=np.fft.rfft(x); q=np.fft.rfftfreq(len(x),1/SR)+1e-9; return np.fft.irfft(X/(1+(f/q)**4)**.5,len(x))
def kay(n,x,g=.92):
    x=np.tanh(x*1.4/np.abs(x).max())/np.tanh(1.4)*g; k=min(400,len(x)//4); x[-k:]*=np.linspace(1,0,k)
    sf.write(A+f'sounds/{n}.ogg',x.astype(np.float32),SR,format='OGG',subtype='VORBIS')
def t_(s): return np.arange(int(SR*s))/SR
def patlama(s,catir,govde,bas,f0,kuy):
    t=t_(s); n=len(t); a=np.minimum(1,t/.0008)
    x=hp(nz(n),1500)*np.exp(-t/catir)*1.0+lp(nz(n),govde)*np.exp(-t/(catir*3.5))*3
    ph=2*np.pi*np.cumsum(f0*np.exp(-t/.05)+38)/SR; x+=np.sin(ph)*np.exp(-t/(catir*4))*bas
    e=lp(nz(n),900)*np.exp(-t/kuy)*.9*np.minimum(1,t/.02); return (x+e)*a
kay('tabanca',patlama(.45,.018,2600,1.5,190,.09)); kay('smg',patlama(.3,.013,3200,1.1,210,.05)); kay('tufek',patlama(.55,.022,2200,2.0,160,.12))
kay('pompali',patlama(.8,.035,1500,3.0,120,.18)); kay('nisanci',patlama(1.4,.03,1800,3.0,130,.38)); kay('makineli',patlama(.35,.02,1700,2.4,140,.07))
t=t_(.22); kay('susturucu',(hp(lp(nz(len(t)),3800),700)*np.exp(-t/.03)+.3*np.sin(2*np.pi*150*t)*np.exp(-t/.02))*np.minimum(1,t/.002),.6)
t=t_(1.3); kay('roket',(lp(nz(len(t)),1400)*np.exp(-t/.35)*2+hp(nz(len(t)),900)*np.exp(-t/.5)*.4+2*np.sin(2*np.pi*70*t)*np.exp(-t/.08))*np.minimum(1,t/.004))
t=t_(.4); kay('bombaatar',(np.sin(2*np.pi*np.cumsum(260*np.exp(-t/.06)+60)/SR)*np.exp(-t/.09)*2+lp(nz(len(t)),1200)*np.exp(-t/.05)))
t=t_(.35); kay('alev',lp(nz(len(t)),1300)*np.sin(np.pi*t/.35)**.6*(1+.4*np.sin(2*np.pi*23*t)),.6)
t=t_(.35); kay('lazer',(np.sin(2*np.pi*np.cumsum(2300*np.exp(-t/.07)+280)/SR)+.4*np.sign(np.sin(2*np.pi*np.cumsum(1150*np.exp(-t/.07)+140)/SR)))*np.exp(-t/.1),.6)
def tik(x,at,f,g=1):
    t=t_(.06); s=(hp(nz(len(t)),1200)*.7+np.sin(2*np.pi*f*t)+.6*np.sin(2*np.pi*f*2.7*t))*np.exp(-t/.011)*g; i=int(at*SR); x[i:i+len(s)]+=s[:len(x)-i]
x=np.zeros(int(SR*.9)); tik(x,.02,900,.7); tik(x,.10,600,.5); tik(x,.48,700,1); tik(x,.70,1300,.9); tik(x,.77,850,1); kay('doldur',x,.7)
x=np.zeros(int(SR*.12)); tik(x,.005,1900,1); kay('bos',x,.5)
t=t_(.25); kay('kafadan',(np.sin(2*np.pi*1760*t)+.6*np.sin(2*np.pi*2637*t))*np.exp(-t/.06),.5)
t=t_(2.4); f=430+260*np.sin(2*np.pi*.42*t-1.57); kay('cete_alarm',(np.sin(2*np.pi*np.cumsum(f)/SR)+.3*np.sin(6*np.pi*np.cumsum(f)/SR))*np.minimum(1,t/.1)*np.minimum(1,(2.4-t)/.3),.5)
SES=['tabanca','smg','tufek','pompali','nisanci','makineli','susturucu','roket','bombaatar','alev','lazer','doldur','bos','kafadan','cete_alarm']
J(A+'sounds.json',{s:{'subtitle':'ses.silahmodu.'+s,'sounds':[f'silahmodu:{s}']} for s in SES})
# ===== dil =====
MUH={'tabanca_mermisi':('Tabanca Mermisi','Pistol Ammo'),'tufek_mermisi':('Tüfek Mermisi','Rifle Ammo'),'fisek':('Pompalı Fişeği','Shotgun Shell'),'nisanci_mermisi':('Nişancı Mermisi','Sniper Ammo'),'roket':('Roket','Rocket'),'bomba_mermisi':('Bomba Mermisi','Grenade Round'),'yakit_tupu':('Yakıt Tüpü','Fuel Canister'),'enerji_hucresi':('Enerji Hücresi','Energy Cell')}
PAR={'namlu':('Namlu','Barrel'),'silah_govdesi':('Silah Gövdesi','Receiver'),'kabza':('Kabza','Grip'),'cete_uyesi_spawn_egg':('Çete Üyesi Çağırma Yumurtası','Gang Member Spawn Egg')}
EN={'TABANCA':'Pistol','SMG':'SMG','TUFEK':'Rifle','POMPALI':'Shotgun','NISANCI':'Sniper','MAKINELI':'Machine Gun','AGIR':'Heavy','OZEL':'Special'}
SN=dict(tabanca='Tabanca sesi',smg='SMG sesi',tufek='Tüfek sesi',pompali='Pompalı sesi',nisanci='Nişancı tüfeği sesi',makineli='Makineli sesi',susturucu='Susturuculu atış',roket='Roket fırladı',bombaatar='Bomba atıldı',alev='Alev püskürüyor',lazer='Lazer sesi',doldur='Şarjör değişiyor',bos='Şarjör boş',kafadan='Kafadan vuruş',cete_alarm='Çete geliyor')
tr={'itemGroup.silahmodu':'Silah Modu','entity.silahmodu.cete_uyesi':'Çete Üyesi','entity.silahmodu.roket':'Roket','key.silahmodu.doldur':'Şarjör Değiştir','key.category.silahmodu.genel':'Silah Modu'}
for s in S: tr['item.silahmodu.'+s['id']]=s['ad']
for k,v in {**MUH,**PAR}.items(): tr['item.silahmodu.'+k]=v[0]
for k,v in SN.items(): tr['ses.silahmodu.'+k]=v
J(A+'lang/tr_tr.json',tr)
en=dict(tr); en.update({'itemGroup.silahmodu':'Gun Mod','entity.silahmodu.cete_uyesi':'Gang Member','entity.silahmodu.roket':'Rocket','key.silahmodu.doldur':'Reload','key.category.silahmodu.genel':'Gun Mod'})
for k,v in {**MUH,**PAR}.items(): en['item.silahmodu.'+k]=v[1]
J(A+'lang/en_us.json',en)
# ===== tarifler =====
def T(n,pat,key,cnt=1): J(D+f'recipe/{n}.json',{'type':'minecraft:crafting_shaped','category':'equipment','pattern':pat,'key':key,'result':{'id':'silahmodu:'+n,'count':cnt}})
m=lambda s:'minecraft:'+s; o=lambda s:'silahmodu:'+s
T('namlu',['III'],{'I':m('iron_ingot')}); os.remove(D+'recipe/namlu.json')
T('namlu',['I  ',' I ','  I'],{'I':m('iron_ingot')},2)
T('silah_govdesi',['III','IRI'],{'I':m('iron_ingot'),'R':m('redstone')})
T('kabza',['LS','LS'],{'L':m('leather'),'S':m('stick')},2)
for n,a in(('tabanca_mermisi',('copper_ingot',24)),('tufek_mermisi',('iron_ingot',24)),('nisanci_mermisi',('gold_ingot',12))): T(n,['M','G'],{'M':m(a[0]),'G':m('gunpowder')},a[1])
T('fisek',['P','G','I'],{'P':m('paper'),'G':m('gunpowder'),'I':m('iron_nugget')},12)
T('roket',[' I ','IGI',' G '],{'I':m('iron_ingot'),'G':m('gunpowder')},4)
T('bomba_mermisi',['I','G','G'],{'I':m('iron_ingot'),'G':m('gunpowder')},6)
T('yakit_tupu',['I','C','B'],{'I':m('iron_ingot'),'C':m('coal'),'B':m('blaze_powder')},64)
T('enerji_hucresi',['A','R','G'],{'A':m('amethyst_shard'),'R':m('redstone'),'G':m('glowstone_dust')},24)
P={'TABANCA':['NG','XK'],'SMG':['NG ','XKG'],'TUFEK':['NNG','XK '],'POMPALI':['NG','NK','X '],'NISANCI':['NNN','XGK'],'MAKINELI':['NNN','GGX',' K '],'AGIR':['NNN','GXK','NNN'],'OZEL':['NXN','GXK','N N']}
gor=set()
for s in S:
    k=(s['tur'],s['ek']); assert k not in gor,k; gor.add(k)
    T(s['id'],P[s['tur']],{'N':o('namlu'),'G':o('silah_govdesi'),'K':o('kabza'),'X':m(s['ek'])})
# ===== ganimet =====
def h(it,a,b,sans=None):
    e={'rolls':1,'entries':[{'type':'minecraft:item','name':it,'functions':[{'function':'minecraft:set_count','count':{'type':'minecraft:uniform','min':a,'max':b}}]}]}
    if sans: e['conditions']=[{'condition':'minecraft:random_chance','chance':sans}]
    return e
J(D+'loot_table/entities/cete_uyesi.json',{'type':'minecraft:entity','pools':[h(m('gold_nugget'),1,5,.7),h(m('emerald'),1,2,.2),h(m('bread'),1,2,.25)]})
# ===== Java tablosu =====
SHL={s:s.upper() for s in SES}
NIS=json.load(open('tools/nisan.json'))
L=['package com.engin.silahmodu.item;','','/** tools/silahlar.py tarafından üretilir: 40 silahın özellikleri. */','public enum Silah {']
for i,s in enumerate(S):
    L.append(f"\t{s['id'].upper()}(\"{s['id']}\", Tur.{s['tur']}, Mod.{s['mod']}, \"{s['muh']}\", {s['hasar']}f, {s['bek']}, {s['sar']}, {s['dol']}, {s['menzil']}, {s['sapma']}f, {s['sacma']}, {s['tepme']}f, {s['zoom']}f, {'true' if s['oto'] else 'false'}, \"{s['ses']}\", {s['perde']}f, {'true' if s['model'].get('nisan') in ('uzun','kisa') else 'false'}, {NIS[s['id']]}f){';' if i==39 else ','}")
L.append('''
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
}''')
os.makedirs('src/main/java/com/engin/silahmodu/item',exist_ok=True)
open('src/main/java/com/engin/silahmodu/item/Silah.java','w').write('\n'.join(L)+'\n')
# önizleme
sh=Image.new('RGB',(16*64+0,64*2+4*270),(139,139,139))
for i,n in enumerate(IK): im=Image.open(A+f'textures/item/{n}.png').resize((64,64),0); sh.paste(im,(i*66,0),im)
def on(sk,arka=0):
    c=Image.new('RGBA',(16,32)); q=lambda b,p:c.alpha_composite(sk.crop(b),p); a=arka
    q((24,8,32,16) if a else (8,8,16,16),(4,0)); q((56,8,64,16) if a else (40,8,48,16),(4,0)); q((32,20,40,32) if a else (20,20,28,32),(4,8)); q((52,20,56,32) if a else (44,20,48,32),(0,8)); q((52,20,56,32) if a else (44,20,48,32),(12,8)); q((12,20,16,32) if a else (4,20,8,32),(4,20)); q((12,20,16,32) if a else (4,20,8,32),(8,20)); return c.resize((128,256),0)
for i,(n,_,_) in enumerate(CETE):
    for t in range(4):
        sk=Image.open(A+f'textures/entity/{n}_{t}.png'); im=on(sk); sh.paste(im,(t*190+10,80+i*270),im)
    im=on(sk,1); sh.paste(im,(800,80+i*270),im)
sh.save('/tmp/varlik.png')

import json,os,math,random,sys
import numpy as np
from PIL import Image,ImageDraw
sys.path.insert(0,os.path.dirname(__file__))
from silahlar import S
R='src/main/resources/assets/silahmodu/'
for d in ['items','models/item','textures/item','lang']: os.makedirs(R+d,exist_ok=True)
# ---------- malzeme paleti: 128x128, 8x8 karo, her karo 16px (2 uv birimi) ----------
MAT={'siyah':(38,40,45),'koyu':(58,61,68),'metal':(112,118,128),'gumus':(178,186,196),'altin':(236,186,52),'pirinc':(186,140,66),
'ahsap':(146,94,48),'koyuahsap':(92,56,32),'polimer':(76,82,84),'gri':(130,134,136),'kum':(196,170,122),'yesil':(84,104,62),
'beyaz':(226,230,234),'kirmizi':(178,40,38),'mavi':(44,88,158),'sari':(232,196,40),'cam':(70,170,230),'isik':(60,250,240),
'turuncu':(236,120,30),'delik':(12,12,14),'bakir':(196,108,72),'kirmizicam':(255,50,50)}
IDX={m:i for i,m in enumerate(MAT)}
def palet():
    rnd=random.Random(4); im=Image.new('RGBA',(128,128),(0,0,0,255)); px=im.load()
    for m,i in IDX.items():
        bx,by=(i%8)*16,(i//8)*16; c=MAT[m]
        for y in range(16):
            for x in range(16):
                k=1.0+rnd.uniform(-.05,.05)
                if 'ahsap' in m: k+=.12*math.sin(y*1.5+math.sin(x*.5)*1.1)
                if m in('cam','isik','kirmizicam'): k=1.35-abs(x+y-15)/26
                elif m!='delik':
                    if y==0 or x==0: k+=.26
                    elif y==15 or x==15: k-=.24
                px[bx+x,by+y]=tuple(max(0,min(255,int(v*k))) for v in c)+(255,)
    im.save(R+'textures/item/silah_paleti.png')
palet()
class Mo:
    def __init__(s): s.e=[]
    def k(s,x0,x1,y0,y1,z0,z1,mat,rot=None):
        "x: yari genislik merkezden (8), y, z mutlak; rot=(aci,oy,oz) x ekseninde"
        s.e.append((8+x0,8+x1,y0,y1,z0,z1,mat,rot))
    def c(s,w,y0,y1,z0,z1,mat,rot=None): s.k(-w/2,w/2,y0,y1,z0,z1,mat,rot)
# Namlu -z yönünde. Kabza üstü y=8 civarı.
def namlu_ucu(m,z,y,sus,fren,mat='koyu',w=1):
    if sus: m.c(1.7,y-.85,y+.85,z-6,z,'siyah'); m.c(.7,y-.35,y+.35,z-6.05,z-5.9,'delik'); return z-6
    if fren: m.c(2.2,y-.8,y+.8,z-2.5,z,'koyu'); m.c(2.3,y-.4,y+.4,z-1.8,z-.8,'delik'); return z-2.5
    m.c(w*.55,y-w*.27,y+w*.27,z-.05,z+.1,'delik'); return z
def tabanca(m,p):
    L=p['boy']; a,k=p['m'],p['k']; w=2.2 if p.get('kalin') else 1.8; h=2.4 if p.get('kalin') else 2
    z0=9-L
    m.c(w,8,8+h,z0,11,a); m.c(w-.3,6.9,8,z0+1,10.5,'siyah' if a!='siyah' else 'koyu')
    for i in range(3): m.c(w+.15,8.3,7.8+h,9.0+i*.6,9.25+i*.6,'siyah' if a!='siyah' else 'koyu')
    m.c(w+.12,8.9,9.7,6.3,8.3,'koyu' if a!='koyu' else 'metal')
    m.c(.4,8+h,8.5+h,z0+.3,z0+.8,'siyah'); m.k(-.6,-.2,8+h,8.5+h,10.2,10.7,'siyah'); m.k(.2,.6,8+h,8.5+h,10.2,10.7,'siyah')
    m.c(1.6,2.6,7.2,8.4,11,k,(-22.5,7,9.7)); m.c(1.7,2.2,2.7,8.3,11.2,'siyah',(-22.5,7,9.7))
    if p.get('uzunsar'): m.c(1.2,-1.2,2.6,8.8,10.6,'koyu',(-22.5,7,9.7))
    m.c(.5,5,5.4,5.6,8.4,'siyah'); m.c(.5,5,7,5.6,6,'siyah'); m.c(.4,5.5,7,7,7.4,'metal')
    m.uc=namlu_ucu(m,z0,8+h/2,p.get('sus'),0)
def alti(m,p):
    L=p['boy']; a,k=p['m'],p['k']; z0=6-L
    m.c(1.1,8.6,9.7,z0,6,a); m.c(.8,7.7,8.4,z0+1,6,'koyu'); m.c(.35,9.7,10.3,z0+.2,z0+.8,a)
    m.c(2.6,7.4,9.6,5.9,8.9,'metal'); m.c(1.9,7.05,9.95,6,8.8,a)
    for y in(7.7,8.5): m.c(2.7,y,y+.45,6.3,8.5,'koyu')
    m.c(1.5,9.7,10.2,5.5,10,a); m.c(1.5,7,10,8.9,10.6,a); m.c(1.5,6.7,7.3,5.4,10,a)
    m.c(.6,9.6,11,10.3,11,'koyu',(22.5,9.6,10.5))
    m.c(1.5,3,7.6,9,11.2,k,(-22.5,7.4,10)); m.c(1.7,2.4,3.2,8.9,11.7,k,(-22.5,7.4,10))
    m.c(.5,5,5.4,6,9,a); m.c(.5,5,7,6,6.4,a); m.c(.4,5.5,7,7.5,7.9,'koyu')
    m.uc=namlu_ucu(m,z0,9.15,0,0)
def dipcik(m,t,a,k,z):
    if t=='tam': m.c(1.2,7.6,9.2,z,z+2.5,'siyah'); m.c(1.7,6,9.6,z+2.2,z+7,a); m.c(1.8,4.8,9.7,z+6.6,z+7.6,'siyah'); m.c(1.5,5,6.2,z+4.6,z+7,a)
    elif t=='ahsap': m.c(1.5,6.6,9,z,z+2.5,k); m.c(1.6,5.6,8.8,z+2.4,z+5,k); m.c(1.7,4.8,8.7,z+4.9,z+7.6,k); m.c(1.8,4.7,8.8,z+7.5,z+8,'siyah')
    elif t=='iskelet': m.c(.8,8.4,9.2,z,z+6,'metal'); m.c(.7,5.6,6.3,z+1.6,z+6,'metal',(-22.5,6,z+6)); m.c(1.5,5,9.5,z+5.8,z+6.8,'siyah')
    elif t=='kisa': m.c(1.1,7.4,9,z,z+3.4,'siyah'); m.c(1.6,5.8,9.3,z+3.2,z+4.4,a)
def nisangah(m,t,y,z):
    if t=='nokta': m.c(1.2,y,y+.5,z,z+3,'siyah'); m.c(1.7,y+.5,y+.8,z+.3,z+2.6,'siyah'); m.k(-.85,-.6,y+.8,y+2.4,z+.3,z+2.6,'siyah'); m.k(.6,.85,y+.8,y+2.4,z+.3,z+2.6,'siyah'); m.c(1.7,y+2.3,y+2.6,z+.3,z+2.6,'siyah'); m.c(.22,y+1.44,y+1.66,z+.7,z+.8,'kirmizicam')
    elif t in('kisa','uzun'):
        L=5 if t=='kisa' else 8
        m.c(.9,y,y+.9,z+1,z+1.8,'siyah'); m.c(.9,y,y+.9,z+L-2,z+L-1.2,'siyah')
        m.c(1.3,y+.8,y+2.1,z+1,z+L-1,'siyah'); m.c(2,y+.45,y+2.45,z-.8,z+1.2,'siyah'); m.c(1.8,y+.55,y+2.35,z+L-1.4,z+L,'siyah')
        m.c(1.4,y+.75,y+2.15,z-.88,z-.75,'cam'); m.c(1.2,y+.85,y+2.05,z+L-.05,z+L+.06,'cam')
        m.c(.7,y+2,y+2.8,z+L/2-.4,z+L/2+.4,'metal'); m.k(.6,1.3,y+1.1,y+1.8,z+L/2-.4,z+L/2+.4,'metal')
    elif t=='tasima': m.c(.8,y+1.5,y+2.1,z-2,z+5,'siyah'); m.c(.8,y,y+1.6,z-2,z-1.2,'siyah'); m.c(.8,y,y+1.6,z+4.2,z+5,'siyah')
    else: m.c(.8,y,y+.8,z+2,z+2.5,'siyah')
def uzun(m,p,tur):
    a=p['m']; k=p.get('k','siyah'); G=p['govde']; zb=13; zf=zb-G; bull=p['dip']=='bull'
    w=2.4 if p.get('kalin') else 2
    m.c(w,8,10.2,zf,zb,a); m.c(w-.3,6.8,8,zf+.8,zb-.6,a if tur!='POMPALI' else 'koyu'); m.c(1.0,10.2,10.5,zf,zb-1,'siyah')
    m.k(w/2-.02,w/2+.08,8.8,9.7,zb-6,zb-3.4,'koyu' if a!='koyu' else 'metal')
    m.k(w/2,w/2+.7,9.3,9.7,zb-3.6,zb-3,'metal')
    kz=5.2 if bull else 10.2
    m.c(1.4,3.4,7.2,kz,kz+2.2,k,(-22.5,7,kz+1.1)); m.c(.5,5,5.35,kz-2.4,kz,'siyah'); m.c(.5,5,6.9,kz-2.4,kz-2.05,'siyah'); m.c(.4,5.6,7,kz-1.3,kz-.95,'metal')
    L=p['namlu']; ku=p.get('kund',0); zn=zf-L; w2=1.3 if p.get('kalin') else .95; by=9.15
    if p.get('cift'):
        for s in(-.62,.62): m.k(s-.55,s+.55,by-.55,by+.55,zn,zf,'metal' if a!='metal' else 'koyu'); m.k(s-.32,s+.32,by-.32,by+.32,zn-.05,zn+.1,'delik')
        m.c(.3,by+.5,by+.8,zn,zf,'siyah'); m.uc=zn
    else:
        m.c(w2,by-w2/2,by+w2/2,zn,zf,'koyu' if a!='koyu' else 'metal'); m.uc=namlu_ucu(m,zn,by,p.get('sus'),p.get('fren'),w=w2)
        if not p.get('sus'): m.c(.4,by+w2/2,by+w2/2+1.0,zn+.6,zn+1.2,'siyah')
    if p.get('alt'): m.c(1.0,7.3,8.3,zn+1.5,zf,'koyu'); m.c(1.2,7.2,8.4,zn+1.3,zn+1.9,'metal')
    if ku:
        km=p['kundm']; m.c(1.9,7.4,10,zf-ku,zf,km)
        if km not in('ahsap','koyuahsap'):
            for i in range(int(ku//1.5)): m.c(2.0,8.3,9.3,zf-ku+.5+i*1.5,zf-ku+1.2+i*1.5,'delik')
        else: m.c(2.0,8,8.4,zf-ku+.4,zf-.4,'koyuahsap' if km=='ahsap' else 'siyah')
    if p.get('pompa'):
        m.c(2,6.9,8.6,zf-6.5,zf-2,p['pompa'])
        for i in range(4): m.c(2.1,7,8.5,zf-6+i*1.0,zf-5.7+i*1.0,'delik')
    if p.get('kulp'): m.c(1.1,4,7.5,zf-3.4,zf-2,'siyah')
    if p.get('fisek'):
        for i in range(4): m.k(1,1.6,8.3,9.9,zf+1+i*1.1,zf+1.8+i*1.1,'kirmizi'); m.k(.99,1.62,8.2,8.6,zf+1+i*1.1,zf+1.8+i*1.1,'altin')
    sz=zf+1.4; s=p['sar']; sm='koyu' if a!='koyu' else 'siyah'
    if s=='duz': m.c(1.2,2.6,7,sz,sz+2.4,sm); m.c(1.35,2.3,2.8,sz-.1,sz+2.5,'siyah')
    elif s=='egik': m.c(1.2,4.4,7,sz,sz+2.4,sm); m.c(1.2,1.6,4.9,sz,sz+2.4,sm,(-22.5,4.6,sz+1.2)); 
    elif s=='muz': m.c(1.2,4.8,7,sz,sz+2.4,'bakir'); m.c(1.2,2.4,5.2,sz,sz+2.4,'bakir',(-22.5,5,sz+1.2)); m.c(1.2,.4,3.2,sz-1.0,sz+1.3,'bakir',(-45,2.9,sz+.2))
    elif s=='tambur':
        m.c(1.3,5.6,7,sz,sz+2.4,sm)
        for an in(0,45): m.c(2.2,1.9,5.9,sz-.8,sz+3.2,'siyah',(an,3.9,sz+1.2)) if an else m.c(2.2,1.9,5.9,sz-.8,sz+3.2,'siyah')
        m.c(2.4,3.1,4.7,sz+.4,sz+2,'metal')
    elif s=='kabza': m.c(1.1,.6,4,10.5,12.3,sm,(-22.5,7,11.3))
    elif s=='arka': m.c(1.2,2.8,7,9.6,12,sm,(-22.5,7,10.8))
    elif s=='kucuk': m.c(1.2,5.2,7,sz+.4,sz+3,'siyah')
    elif s=='kutu': m.c(3,2.8,6.9,sz-.6,sz+3.2,'yesil' if a!='yesil' else 'koyu'); m.c(3.1,6.2,6.8,sz-.7,sz+3.3,'siyah'); m.c(.8,6.5,8,sz+.6,sz+2,'altin')
    elif s=='ust': m.c(1.5,10.5,11.6,zf-1,zf+6,'siyah'); m.c(1.3,11.5,11.75,zf-.7,zf+5.6,'cam')
    if p.get('serit'):
        for i in range(4): m.k(-1.9-i*.25,-1.2,8.6-i*.9,9.2-i*.9,sz,sz+2,'altin')
    if p.get('surgu'): m.k(1,2.2,9,9.4,zb-2.2,zb-1.8,'metal'); m.k(2.1,2.8,8.6,9.4,zb-2.35,zb-1.6,'siyah')
    if p.get('ayak'):
        for s_ in(-1,1): m.k(s_*1.2-.2,s_*1.2+.2,3.4,7.6,zf-ku-.6,zf-ku-.1,'metal',(22.5,7.5,zf-ku-.3)); 
    dz=zb
    if bull: m.c(2,6,10,zb-.2,zb+3.6,a); m.c(2.1,5.6,10.1,zb+3.4,zb+4.2,'siyah')
    elif p['dip']!='yok': dipcik(m,p['dip'],a,k,dz)
    elif tur=='POMPALI': pass
    nisangah(m,p.get('nisan'),10.5,zf+(1.5 if p.get('nisan')!='uzun' else .6))
def mini(m,p):
    for x,y in((0,1.1),(.95,.55),(.95,-.55),(0,-1.1),(-.95,-.55),(-.95,.55)): m.k(x-.4,x+.4,8+y-.4,8+y+.4,-9,5,'metal'); m.k(x-.22,x+.22,8+y-.22,8+y+.22,-9.05,-8.9,'delik')
    for z in(-7.5,-2): m.c(3.4,6.4,9.6,z,z+.8,'siyah')
    m.c(4,6,10,4.5,8,'koyu'); m.c(4.4,5.4,10.4,8,14,'siyah'); m.c(4.5,7.4,8.6,8.5,13.5,'sari')
    m.c(1,10.4,12.6,6.5,7.3,'metal'); m.c(1,10.4,12.6,12,12.8,'metal'); m.c(1.2,12.4,13.2,6.3,13,'siyah')
    m.c(1.4,2,5.6,12,14,'siyah',(-22.5,5.5,13)); m.k(-5,-2.1,3,7.4,8,13,'yesil'); m.k(-4.6,-2.2,7.2,8.2,9,12,'altin'); m.uc=-9
def roket(m,p):
    a=p['m']
    if p['adet']==1:
        m.c(3,7.5,10.5,-8,17,a); m.c(3.6,7.2,10.8,-9,-7,'koyu'); m.c(4,7,11,15.5,18,'koyu'); m.c(2.4,7.8,10.2,-9.05,-8.9,'delik')
        m.c(1.8,8.1,9.9,-12,-9,'kirmizi'); m.c(1.1,8.45,9.55,-13.5,-12,'kirmizi'); m.c(.5,8.75,9.25,-14.4,-13.5,'metal'); m.uc=-14
        m.c(3.2,7.4,10.6,-1,0,'siyah'); m.c(3.2,7.4,10.6,9,10,'siyah')
    else:
        for x in(-1.6,1.6):
            for y in(7.4,10.6): m.k(x-1.5,x+1.5,y-1.5,y+1.5,-8,14,a); m.k(x-1,x+1,y-1,y+1,-8.4,-7.9,'kirmizi'); m.k(x-1.1,x+1.1,y-1.1,y+1.1,13.9,14.06,'delik')
        m.c(6.5,5.6,12.4,-5,-4,'siyah'); m.c(6.5,5.6,12.4,10,11,'siyah'); m.uc=-8
    b=7.5 if p['adet']==1 else 5.9
    m.c(1.4,b-4,b+.1,5,7,p['k'],(-22.5,b,6)); m.c(1.3,b-3.6,b+.1,-2,-.4,p['k']); m.k(-2.6,-1.6,10.5,13.4,1,4,'siyah') if p['adet']==1 else m.c(1.5,12.4,14.4,1,4,'siyah')
    if p['adet']==1: m.k(-2.4,-1.8,11.2,13,.9,1.02,'cam')
def bomba(m,p):
    m.c(2,8,10.4,4,13,'polimer'); m.c(2,7.8,10.2,-4,4,'koyu'); m.c(1.5,8,9.9,-4.05,-3.9,'delik')
    m.c(4.6,4.6,9.2,3,7.6,'siyah'); m.c(4.6,4.6,9.2,3.1,7.5,'siyah',(45,6.9,5.3)); m.c(4.8,6.2,7.6,4.6,6,'turuncu')
    m.c(1.4,3.4,7.8,10.2,12.4,'siyah',(-22.5,7.8,11.3)); m.c(1.2,4.6,7.8,-1.6,-.2,'siyah'); dipcik(m,'iskelet','polimer','siyah',13); nisangah(m,'nokta',10.4,6); m.uc=-4
def alev(m,p):
    m.c(1.6,8,9.6,-7,5,'metal'); m.c(2.4,7.6,10,-9,-6.6,'siyah'); m.c(1.6,8,9.6,-9.06,-8.9,'turuncu'); m.c(.6,6.6,7.2,-8.5,2,'pirinc'); m.c(.8,6.4,7.6,-9.2,-8.4,'turuncu')
    m.c(2.4,7,10.6,5,13,'siyah'); m.k(-3.3,-1.2,5,8.6,3,13,'kirmizi'); m.k(1.2,3.3,5,8.6,3,13,'kirmizi'); m.k(-2.8,-1.7,5.6,8,13,14,'pirinc'); m.k(1.7,2.8,5.6,8,13,14,'pirinc')
    for s in(-1,1): m.k(*sorted((s*1.15,s*3.4)),5.9,6.7,5,6,'sari'); m.k(*sorted((s*1.15,s*3.4)),5.9,6.7,10,11,'sari')
    m.c(1.4,2.6,7.2,9.4,11.6,'siyah',(-22.5,7,10.5)); m.c(1.2,4.4,8,-1.5,0,'siyah'); m.uc=-9
def lazer(m,p):
    m.c(2.2,7.4,10.4,2,13,'beyaz'); m.c(1.6,10.4,11.2,3,11,'siyah'); m.c(2.4,8.6,9.2,2.5,12.5,'isik')
    m.k(-1.2,-.6,7.8,10,-9,2,'beyaz'); m.k(.6,1.2,7.8,10,-9,2,'beyaz'); m.c(.8,8.5,9.3,-8,2,'isik')
    for z in(-7,-4,-1): m.c(2.6,7.5,10.3,z,z+.7,'siyah')
    m.c(1.6,4,7.5,3.4,6,'isik'); m.c(1.8,3.6,4.4,3.2,6.2,'siyah'); m.c(1.4,3.2,7.6,9.6,11.8,'siyah',(-22.5,7.4,10.7)); dipcik(m,'tam','beyaz','siyah',13); nisangah(m,'kisa',11.2,4); m.uc=-9
def yap(s):
    p=s['model']; m=Mo(); t=p.get('t')
    dict(tab=tabanca,alti=alti,mini=mini,roket=roket,bomba=bomba,alev=alev,lazer=lazer).get(t,lambda m,p:uzun(m,p,s['tur']))(m,p); return m
def rx(a): c,s=math.cos(a),math.sin(a); return np.array([[1,0,0],[0,c,-s],[0,s,c]])
def ry(a): c,s=math.cos(a),math.sin(a); return np.array([[c,0,s],[0,1,0],[-s,0,c]])
def rz(a): c,s=math.cos(a),math.sin(a); return np.array([[c,-s,0],[s,c,0],[0,0,1]])
def euler(Q): return [round(math.degrees(v),2) for v in(math.atan2(-Q[1,2],Q[2,2]),math.asin(max(-1,min(1,Q[0,2]))),math.atan2(-Q[0,1],Q[0,0]))]
def koseler(e):
    x0,x1,y0,y1,z0,z1,_,rot=e
    P=np.array([[x,y,z] for x in(x0,x1) for y in(y0,y1) for z in(z0,z1)],float)
    if rot: o=np.array([0,rot[1],rot[2]]); P=(P-o)@rx(math.radians(rot[0])).T+o
    return P
def disp(Q,sc,merkez,hedef=(0,0,0)):
    "merkez noktası (model birimi) hedefe gelsin"
    t=np.array(hedef)-Q@(sc*(np.array(merkez)-8)); return dict(rotation=euler(Q),translation=[round(float(v),3) for v in t],scale=[round(sc,3)]*3)
def yaz(s,m):
    P=np.concatenate([koseler(e) for e in m.e]); lo,hi=P.min(0),P.max(0)
    assert lo.min()>=-16 and hi.max()<=32,(s['id'],lo,hi)
    els=[]
    for x0,x1,y0,y1,z0,z1,mat,rot in m.e:
        i=IDX[mat]; u,v=(i%8)*2,(i//8)*2; uv=[u+.02,v+.02,u+1.98,v+1.98]
        d=dict([('from',[round(a,3) for a in(x0,y0,z0)]),('to',[round(a,3) for a in(x1,y1,z1)])])
        if rot: d['rotation']=dict(angle=rot[0],axis='x',origin=[8,rot[1],rot[2]])
        d['faces']={f:dict(uv=uv,texture='#p') for f in('north','south','east','west','up','down')}
        els.append(d)
    c=(lo+hi)/2; L=hi[2]-lo[2]
    Qg=rx(math.radians(12))@rz(math.radians(28))@ry(math.radians(-68))
    ext=(P-c)@Qg.T; sc=min(4,15.2/max(np.ptp(ext[:,0]),np.ptp(ext[:,1])))
    cg=c+Qg.T@np.array([(ext[:,0].max()+ext[:,0].min())/2,(ext[:,1].max()+ext[:,1].min())/2,0])
    kab=(8,6,10.5) if s['model'].get('dip')!='bull' else (8,6,6)
    if s['model'].get('t')=='roket': kab=(8,5,6)
    tab=s['model'].get('t') in('tab','alti'); el=.85 if tab else .8; e1=.72 if tab else .66
    # 3. şahıs: namlu kolun uzandığı yöne baksın
    Q3=np.eye(3); H3=(0,0.6,-0.8)
    model=dict(parent='minecraft:block/block',ambientocclusion=False,textures=dict(p='silahmodu:item/silah_paleti',particle='silahmodu:item/silah_paleti'),elements=els,display=dict(
        gui=disp(Qg,sc,cg),
        ground=disp(np.eye(3),.5,c,(0,3,0)),
        fixed=disp(ry(math.radians(90)),min(1.0,15/L),c),
        head=disp(np.eye(3),.8,c,(0,14,0)),
        thirdperson_righthand=disp(Q3,el,kab,H3),thirdperson_lefthand=disp(Q3,el,kab,H3),
        firstperson_righthand=disp(np.eye(3),e1,kab,(0.5,1.2,-1)),firstperson_lefthand=disp(np.eye(3),e1,kab,(0.5,1.2,-1))))
    json.dump(model,open(R+f"models/item/{s['id']}.json",'w'),separators=(',',':'))
    json.dump({'model':{'type':'minecraft:model','model':f"silahmodu:item/{s['id']}"},'hand_animation_on_swap':False},open(R+f"items/{s['id']}.json",'w'))
    n=s['model'].get('nisan'); h=12.05 if n=='nokta' else 12.9 if n=='tasima' else hi[1]+.35
    NISAN[s['id']]=round(float(.52-(1.2+(h-kab[1])*e1)/16),3)
    return model
NISAN={}
# --- önizleme ---
YUZ=[((0,1,3,2),(-1,0,0)),((4,6,7,5),(1,0,0)),((0,4,5,1),(0,-1,0)),((2,3,7,6),(0,1,0)),((0,2,6,4),(0,0,-1)),((1,5,7,3),(0,0,1))]
def ciz(m,model,boy):
    d=model['display']['gui']; a=[math.radians(v) for v in d['rotation']]; Q=rx(a[0])@ry(a[1])@rz(a[2]); sc=d['scale'][0]; t=np.array(d['translation'])
    N=boy*2; img=np.zeros((N,N,4),np.uint8); zb=np.full((N,N),-1e9); pal=np.array(Image.open(R+'textures/item/silah_paleti.png'))
    isik=np.array([-.35,.8,.5]); isik/=np.linalg.norm(isik)
    for e in m.e:
        V=((koseler(e)-8)*sc)@Q.T+t; mi=IDX[e[6]]; r=rx(math.radians(e[7][0])) if e[7] else np.eye(3)
        for q,n in YUZ:
            nn=Q@r@np.array(n,float)
            if nn[2]<=1e-3: continue
            p=V[list(q)]; o=p[0]; A=p[1]-o; B=p[3]-o; X=(p[:,0]+8)/16*N; Y=(8-p[:,1])/16*N
            x0,x1=max(0,int(X.min())),min(N,int(X.max())+2); y0,y1=max(0,int(Y.min())),min(N,int(Y.max())+2)
            if x0>=x1 or y0>=y1: continue
            gx,gy=np.meshgrid((np.arange(x0,x1)+.5)/N*16-8-o[0],8-(np.arange(y0,y1)+.5)/N*16-o[1])
            det=A[0]*B[1]-A[1]*B[0]
            if abs(det)<1e-9: continue
            u=(gx*B[1]-gy*B[0])/det; v=(A[0]*gy-A[1]*gx)/det; z=o[2]+u*A[2]+v*B[2]
            ok=(u>=0)&(u<=1)&(v>=0)&(v<=1)&(z>zb[y0:y1,x0:x1])
            tx=(mi%8)*16+np.clip((u*16).astype(int),0,15); ty=(mi//8)*16+np.clip((v*16).astype(int),0,15)
            col=pal[ty,tx].astype(float); col[...,:3]*=.55+.45*max(0,nn@isik)
            img[y0:y1,x0:x1][ok]=col[ok].astype(np.uint8); zb[y0:y1,x0:x1][ok]=z[ok]
    return Image.fromarray(img).resize((boy,boy),Image.LANCZOS)
if __name__=='__main__':
    W=8; k=170; sh=Image.new('RGB',(W*k,5*(k+16)),(139,139,139)); dr=ImageDraw.Draw(sh)
    for i,s in enumerate(S):
        m=yap(s); mo=yaz(s,m); im=ciz(m,mo,k); sh.paste(im,((i%W)*k,(i//W)*(k+16)),im); dr.text(((i%W)*k+4,(i//W)*(k+16)+k),s['id'],fill=(0,0,0))
        if s['id']=='piyade_tufegi': ciz(m,mo,128).save(R+'icon.png')
    sh.save('/tmp/silahlar.png'); json.dump(NISAN,open('tools/nisan.json','w'))

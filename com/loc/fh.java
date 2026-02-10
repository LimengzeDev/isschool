package com.loc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;

/* compiled from: Req.java */
public final class fh {
    protected static String I;
    protected static String K;
    public String a = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    protected short b = 0;
    protected String c = null;
    protected String d = null;
    protected String e = null;
    protected String f = null;
    protected String g = null;
    public String h = null;
    public String i = null;
    protected String j = null;
    protected String k = null;
    protected String l = null;
    protected String m = null;
    protected String n = null;
    protected String o = null;
    protected String p = null;
    protected String q = null;
    protected String r = null;
    protected String s = null;
    protected String t = null;
    protected String u = null;
    protected String v = null;
    protected String w = null;
    protected String x = null;
    protected String y = null;
    protected int z = 0;
    protected ArrayList<es> A = new ArrayList<>();
    protected ArrayList<es> B = new ArrayList<>();
    protected String C = null;
    protected String D = null;
    protected ArrayList<dy> E = new ArrayList<>();
    protected String F = null;
    protected String G = null;
    protected byte[] H = null;
    private byte[] Q = null;
    private int R = 0;
    protected String J = null;
    protected String L = null;
    protected String M = null;
    protected String N = null;
    protected int O = 0;
    private List<eu> S = null;
    private List<es> T = Collections.synchronizedList(new ArrayList());
    final int P = 3;

    private static int a(String str, byte[] bArr, int i) {
        try {
        } catch (Throwable th) {
            fj.a(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
        }
        if (TextUtils.isEmpty(str)) {
            bArr[i] = 0;
            return i + 1;
        }
        byte[] bytes = str.getBytes("GBK");
        int length = bytes.length;
        if (length > 127) {
            length = NET_DVR_LOG_TYPE.MINOR_REMOTE_PLAYBYFILE;
        }
        bArr[i] = (byte) length;
        int i2 = i + 1;
        System.arraycopy(bytes, 0, bArr, i2, length);
        return i2 + length;
    }

    private static void a(es esVar, List<es> list) {
        if (esVar == null || list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(esVar);
            return;
        }
        long j = Long.MAX_VALUE;
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        while (true) {
            if (i >= size) {
                i2 = i3;
                break;
            }
            es esVar2 = list.get(i);
            if (esVar.c() == null || !esVar.c().equals(esVar2.c())) {
                j = Math.min(j, esVar2.t);
                if (j == esVar2.t) {
                    i3 = i;
                }
                i++;
            } else if (esVar.s != esVar2.s) {
                esVar2.t = esVar.t;
                esVar2.s = esVar.s;
            }
        }
        if (i2 >= 0) {
            if (size < 3) {
                list.add(esVar);
            } else if (esVar.t <= j || i2 >= size) {
            } else {
                list.remove(i2);
                list.add(esVar);
            }
        }
    }

    private void a(ArrayList<es> arrayList, ArrayList<es> arrayList2) {
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<es> it = arrayList2.iterator();
            while (it.hasNext()) {
                es next = it.next();
                if (next.r && next.n) {
                    a(next, this.T);
                    return;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        a(arrayList.get(0), this.T);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r0.length != 6) goto L3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] a(String str) {
        String[] split = str.split(":");
        byte[] bArr = new byte[6];
        if (split != null) {
            try {
            } catch (Throwable th) {
                fj.a(th, "Req", "getMacBa ".concat(String.valueOf(str)));
                return a("00:00:00:00:00:00");
            }
        }
        split = new String[6];
        for (int i = 0; i < 6; i++) {
            split[i] = "0";
        }
        for (int i2 = 0; i2 < split.length; i2++) {
            if (split[i2].length() > 2) {
                split[i2] = split[i2].substring(0, 2);
            }
            bArr[i2] = (byte) Integer.parseInt(split[i2], 16);
        }
        return bArr;
    }

    private void b() {
        String[] strArr = new String[27];
        strArr[0] = this.a;
        strArr[1] = this.c;
        strArr[2] = this.d;
        strArr[3] = this.e;
        strArr[4] = this.f;
        strArr[5] = this.g;
        strArr[6] = this.h;
        strArr[7] = this.i;
        strArr[8] = this.l;
        strArr[9] = this.m;
        strArr[10] = this.n;
        strArr[11] = this.o;
        strArr[12] = this.p;
        strArr[13] = this.q;
        strArr[14] = this.r;
        strArr[15] = this.s;
        strArr[16] = this.t;
        strArr[17] = this.u;
        strArr[18] = this.v;
        strArr[19] = this.w;
        strArr[20] = this.x;
        strArr[21] = this.D;
        strArr[22] = this.F;
        strArr[23] = this.G;
        strArr[24] = I;
        strArr[25] = this.M;
        strArr[26] = this.N;
        for (int i = 0; i < 27; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                strArr[i] = "";
            }
        }
        if (TextUtils.isEmpty(this.j) || (!"0".equals(this.j) && !"2".equals(this.j))) {
            this.j = "0";
        }
        if (TextUtils.isEmpty(this.k) || (!"0".equals(this.k) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(this.k))) {
            this.k = "0";
        }
        if (TextUtils.isEmpty(this.y) || (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(this.y) && !"2".equals(this.y))) {
            this.y = "0";
        }
        if (!et.a(this.z)) {
            this.z = 0;
        }
        if (this.H == null) {
            this.H = new byte[0];
        }
    }

    public final void a(Context context, boolean z, boolean z2, et etVar, ex exVar, ConnectivityManager connectivityManager, String str, ev evVar) {
        String str2;
        String str3;
        StringBuilder sb;
        String str4;
        NetworkInfo networkInfo;
        String str5;
        String str6;
        ArrayList<dy> arrayList;
        int i;
        String f = l.f(context);
        int d = fq.d();
        this.J = str;
        this.S = null;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        String str7 = str3;
        String str8 = str2;
        StringBuilder sb2 = new StringBuilder();
        int g = etVar.g();
        int h = etVar.h();
        TelephonyManager i2 = etVar.i();
        ArrayList<es> c = etVar.c();
        ArrayList<es> d2 = etVar.d();
        ArrayList<dy> e = exVar.e();
        String str9 = h == 2 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0";
        if (i2 != null) {
            if (TextUtils.isEmpty(fj.g)) {
                try {
                    fj.g = o.v(context);
                } catch (Throwable th) {
                    str4 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                    fj.a(th, "Aps", "getApsReq part4");
                }
            }
            str4 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            sb = sb2;
            if (TextUtils.isEmpty(fj.g) && Build.VERSION.SDK_INT < 29) {
                fj.g = "888888888888888";
            }
            if (TextUtils.isEmpty(fj.h)) {
                try {
                    fj.h = o.y(context);
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    fj.a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(fj.h) && Build.VERSION.SDK_INT < 29) {
                fj.h = "888888888888888";
            }
        } else {
            sb = sb2;
            str4 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            fj.a(th3, "Aps", "getApsReq part");
            networkInfo = null;
        }
        boolean a = exVar.a(connectivityManager);
        if (fq.a(networkInfo) != -1) {
            str5 = fq.a(context, i2);
            str6 = a ? "2" : str4;
        } else {
            str5 = "";
            str6 = str5;
        }
        if ((g & 4) != 4 || d2.isEmpty()) {
            this.B.clear();
        } else {
            this.B.clear();
            this.B.addAll(d2);
        }
        this.A.clear();
        this.A.addAll(c);
        StringBuilder sb3 = new StringBuilder();
        if (exVar.k()) {
            if (a) {
                WifiInfo m = exVar.m();
                if (ex.a(m)) {
                    sb3.append(m.getBSSID());
                    sb3.append(",");
                    int rssi = m.getRssi();
                    if (rssi < -128 || rssi > 127) {
                        rssi = 0;
                    }
                    sb3.append(rssi);
                    sb3.append(",");
                    String ssid = m.getSSID();
                    try {
                        i = m.getSSID().getBytes(C.UTF8_NAME).length;
                    } catch (Exception unused2) {
                        i = 32;
                    }
                    if (i >= 32) {
                        ssid = "unkwn";
                    }
                    sb3.append(ssid.replace("*", "."));
                }
            }
            if (e != null && (arrayList = this.E) != null) {
                arrayList.clear();
                this.E.addAll(e);
            }
        } else {
            exVar.g();
            ArrayList<dy> arrayList2 = this.E;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) (2 | 0);
        }
        this.c = str8;
        this.d = str7;
        this.f = Build.MODEL;
        this.g = "android" + Build.VERSION.RELEASE;
        this.h = fq.b(context);
        this.i = str9;
        this.j = "0";
        this.k = "0";
        this.l = "0";
        this.m = "0";
        this.n = "0";
        this.o = f;
        this.p = fj.g;
        this.q = fj.h;
        this.s = String.valueOf(d);
        this.t = fq.i(context);
        this.v = "6.1.0";
        this.w = null;
        this.u = "";
        this.x = str5;
        this.y = str6;
        this.z = g;
        this.C = etVar.l();
        this.F = ex.p();
        this.D = sb3.toString();
        this.O = (int) ((fq.b() - exVar.q()) / 1000);
        try {
            if (TextUtils.isEmpty(I)) {
                I = o.h(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(K)) {
                K = o.a(context);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.M)) {
                this.M = o.i(context);
            }
        } catch (Throwable unused5) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = o.g(context);
            }
        } catch (Throwable unused6) {
        }
        try {
            this.S = evVar.a(this.B, this.E);
            a(this.A, this.B);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        sb.delete(0, sb.length());
        sb3.delete(0, sb3.length());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:12|13|14|(17:274|(1:276)(1:378)|277|(7:279|(1:281)(1:355)|282|(1:284)(1:354)|285|(1:287)(1:353)|288)(12:(11:357|(1:359)(1:377)|360|(1:362)(1:376)|363|(1:365)(1:375)|366|(1:368)(1:374)|369|(1:371)(1:373)|372)|290|(1:292)(1:352)|(1:294)|295|(1:297)(1:350)|298|(1:300)|301|(1:303)|304|(2:306|(2:308|309)(3:310|(11:312|(1:314)(1:345)|315|(1:317)(1:344)|318|(1:320)(1:343)|321|(1:323)|324|(2:339|340)(8:326|(1:328)(1:338)|329|(1:331)|332|(1:334)|335|336)|337)|346))(2:347|(2:349|309)))|289|290|(0)(0)|(0)|294|295|(0)(0)|298|(0)|301|(0)|304|(0)(0))(1:17)|18|(14:22|23|24|25|(1:270)(4:28|(6:30|(3:87|(1:89)|90)(3:36|(3:38|(1:40)|41)(2:81|(3:83|(1:85)|86))|42)|43|(1:45)|46|(3:67|(1:78)(5:69|(1:71)|(1:73)|74|(3:76|62|63)(1:77))|64)(3:52|(6:56|(1:58)|(1:60)|61|62|63)|64))|91|92)|93|(1:269)(14:97|98|99|100|101|(1:103)|104|105|106|(5:264|(1:266)|109|(2:111|112)|114)|108|109|(0)|114)|115|(1:117)(7:231|(1:233)(1:263)|(1:235)|236|(10:238|239|240|241|242|(1:244)(2:256|(1:258))|245|(1:255)(1:249)|(2:251|252)(1:254)|253)|261|262)|118|119|120|(1:122)|(28:124|125|126|127|128|(1:130)|131|132|(3:221|222|223)|134|135|136|137|138|139|140|141|(1:143)(1:216)|144|(1:146)|147|(5:149|(1:151)(1:188)|152|(5:155|156|(8:159|(4:166|(3:168|(1:170)|171)(2:174|(3:176|(1:178)|179))|172|173)|180|(1:182)|183|172|173|157)|184|185)|154)|189|(4:191|(1:193)(1:209)|194|(3:196|(6:199|(1:201)|202|(2:204|205)(1:207)|206|197)|208))|210|(1:212)|213|214)(28:228|229|126|127|128|(0)|131|132|(0)|134|135|136|137|138|139|140|141|(0)(0)|144|(0)|147|(0)|189|(0)|210|(0)|213|214))|273|25|(0)|270|93|(1:95)|269|115|(0)(0)|118|119|120|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x06ee, code lost:
        r7[r8] = 0;
        r2 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x035e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05ce A[Catch: all -> 0x05de, TRY_LEAVE, TryCatch #9 {all -> 0x05de, blocks: (B:209:0x0564, B:218:0x059d, B:224:0x05af, B:226:0x05ce, B:211:0x057a, B:214:0x0587), top: B:376:0x0564 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x06db A[Catch: all -> 0x06ee, TryCatch #8 {all -> 0x06ee, blocks: (B:265:0x06cd, B:269:0x06db, B:270:0x06e0), top: B:375:0x06cd }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06e0 A[Catch: all -> 0x06ee, TRY_LEAVE, TryCatch #8 {all -> 0x06ee, blocks: (B:265:0x06cd, B:269:0x06db, B:270:0x06e0), top: B:375:0x06cd }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0701 A[Catch: all -> 0x0721, TryCatch #0 {all -> 0x0721, blocks: (B:275:0x06f9, B:277:0x0701, B:278:0x070b), top: B:362:0x06f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0917  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0713 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] a() {
        int i;
        int i2;
        int i3;
        int length;
        int length2;
        int i4;
        byte[] bArr;
        long j;
        String str;
        int i5;
        byte[] bArr2;
        byte b;
        int i6;
        int i7;
        byte b2;
        int i8;
        int min;
        byte b3;
        int length3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        byte[] bArr3;
        int i14;
        int i15;
        int length4;
        boolean isEmpty;
        byte[] bytes;
        byte[] bArr4;
        int length5;
        int length6;
        byte[] bArr5;
        b();
        int i16 = 2;
        byte[] bArr6 = new byte[2];
        byte[] bArr7 = new byte[4];
        byte[] bArr8 = this.H;
        int i17 = 1;
        int length7 = bArr8 != null ? 4096 + bArr8.length + 1 : 4096;
        byte[] bArr9 = this.Q;
        if (bArr9 == null || length7 > this.R) {
            bArr9 = new byte[length7];
            this.Q = bArr9;
            this.R = length7;
        }
        byte[] bArr10 = bArr9;
        int i18 = 0;
        bArr10[0] = fq.g(this.a);
        byte[] bArr11 = null;
        byte[] a = fq.a(this.b, (byte[]) null);
        System.arraycopy(a, 0, bArr10, 1, a.length);
        int a2 = a(this.q, bArr10, a(this.p, bArr10, a(this.h, bArr10, a(this.u, bArr10, a(this.g, bArr10, a(this.f, bArr10, a(this.e, bArr10, a(this.o, bArr10, a(this.d, bArr10, a(this.c, bArr10, a.length + 1))))))))));
        try {
        } catch (Throwable th) {
            fj.a(th, "Req", "buildV4Dot219");
            bArr10[a2] = 0;
        }
        if (TextUtils.isEmpty(this.t)) {
            bArr10[a2] = 0;
            i = a2 + 1;
            int a3 = a(this.x, bArr10, a(K, bArr10, a(I, bArr10, a(this.w, bArr10, a(this.v, bArr10, i)))));
            bArr10[a3] = Byte.parseByte(this.y);
            int i19 = a3 + 1;
            bArr10[i19] = Byte.parseByte(this.j);
            int i20 = i19 + 1;
            int i21 = this.z;
            i2 = i21 & 3;
            bArr10[i20] = (byte) i21;
            i3 = i20 + 1;
            if (i2 != 1 || i2 == 2) {
                byte[] a4 = fq.a(this.A.size() <= 0 ? this.A.get(0).a : 0, (byte[]) null);
                System.arraycopy(a4, 0, bArr10, i3, a4.length);
                int length8 = i3 + a4.length;
                if (i2 != 1) {
                    byte[] a5 = fq.a(this.A.size() > 0 ? this.A.get(0).b : 0, (byte[]) null);
                    System.arraycopy(a5, 0, bArr10, length8, a5.length);
                    int length9 = length8 + a5.length;
                    byte[] a6 = fq.a(this.A.size() > 0 ? this.A.get(0).c : 0, (byte[]) null);
                    System.arraycopy(a6, 0, bArr10, length9, a6.length);
                    length = length9 + a6.length;
                    byte[] b4 = fq.b(this.A.size() > 0 ? this.A.get(0).d : 0, (byte[]) null);
                    System.arraycopy(b4, 0, bArr10, length, b4.length);
                    length2 = b4.length;
                } else {
                    if (i2 == 2) {
                        byte[] a7 = fq.a(this.A.size() > 0 ? this.A.get(0).h : 0, (byte[]) null);
                        System.arraycopy(a7, 0, bArr10, length8, a7.length);
                        int length10 = length8 + a7.length;
                        byte[] a8 = fq.a(this.A.size() > 0 ? this.A.get(0).i : 0, (byte[]) null);
                        System.arraycopy(a8, 0, bArr10, length10, a8.length);
                        int length11 = length10 + a8.length;
                        byte[] a9 = fq.a(this.A.size() > 0 ? this.A.get(0).j : 0, (byte[]) null);
                        System.arraycopy(a9, 0, bArr10, length11, a9.length);
                        int length12 = length11 + a9.length;
                        byte[] b5 = fq.b(this.A.size() > 0 ? this.A.get(0).g : 0, (byte[]) null);
                        System.arraycopy(b5, 0, bArr10, length12, b5.length);
                        length = length12 + b5.length;
                        byte[] b6 = fq.b(this.A.size() > 0 ? this.A.get(0).f : 0, (byte[]) null);
                        System.arraycopy(b6, 0, bArr10, length, b6.length);
                        length2 = b6.length;
                    }
                    i4 = this.A.size() > 0 ? this.A.get(0).k : 0;
                    if (i4 <= 127 || i4 < -128) {
                        i4 = 0;
                    }
                    bArr10[length8] = (byte) i4;
                    int i22 = length8 + 1;
                    if (this.A.size() > 0) {
                        bArr = bArr7;
                        j = (fq.b() - this.A.get(0).t) / 1000;
                    } else {
                        bArr = bArr7;
                        j = 0;
                    }
                    if (j > 65535) {
                        j = 65535;
                    }
                    if (j < 0) {
                        j = 0;
                    }
                    byte[] a10 = fq.a((int) j, bArr6);
                    System.arraycopy(a10, 0, bArr10, i22, a10.length);
                    i3 = i22 + 2;
                    if (i2 == 1) {
                        if (this.A.size() == 0) {
                            bArr10[i3] = 0;
                            i3++;
                        } else {
                            int size = this.A.size();
                            bArr10[i3] = (byte) size;
                            i3++;
                            int i23 = 0;
                            while (i23 < size) {
                                byte[] a11 = fq.a(this.A.size() > 0 ? this.A.get(i23).c : 0, bArr11);
                                System.arraycopy(a11, i18, bArr10, i3, a11.length);
                                int length13 = i3 + a11.length;
                                byte[] b7 = fq.b(this.A.size() > 0 ? this.A.get(i23).d : 0, bArr11);
                                System.arraycopy(b7, i18, bArr10, length13, b7.length);
                                int length14 = length13 + b7.length;
                                int i24 = this.A.size() > 0 ? this.A.get(i23).k : 0;
                                if (i24 > 127 || i24 < -128) {
                                    i24 = 0;
                                }
                                bArr10[length14] = (byte) i24;
                                i3 = length14 + i17;
                                if (Double.valueOf(fj.a).doubleValue() >= 5.2d) {
                                    long b8 = this.A.size() > 0 ? (fq.b() - this.A.get(i18).t) / 1000 : 0L;
                                    if (b8 > 65535) {
                                        b8 = 65535;
                                    }
                                    if (b8 < 0) {
                                        b8 = 0;
                                    }
                                    byte[] a12 = fq.a((int) b8, bArr6);
                                    System.arraycopy(a12, 0, bArr10, i3, a12.length);
                                    i3 += a12.length;
                                }
                                i23++;
                                i17 = 1;
                                i18 = 0;
                                bArr11 = null;
                            }
                        }
                    } else if (i2 == 2) {
                        bArr10[i3] = 0;
                        i3++;
                    }
                }
                length8 = length + length2;
                if (this.A.size() > 0) {
                }
                if (i4 <= 127) {
                }
                i4 = 0;
                bArr10[length8] = (byte) i4;
                int i222 = length8 + 1;
                if (this.A.size() > 0) {
                }
                if (j > 65535) {
                }
                if (j < 0) {
                }
                byte[] a102 = fq.a((int) j, bArr6);
                System.arraycopy(a102, 0, bArr10, i222, a102.length);
                i3 = i222 + 2;
                if (i2 == 1) {
                }
            } else {
                bArr = bArr7;
            }
            str = this.C;
            int i25 = 8;
            if (str != null && (this.z & 8) == 8) {
                try {
                    byte[] bytes2 = str.getBytes("GBK");
                    int min2 = Math.min(bytes2.length, 60);
                    bArr10[i3] = (byte) min2;
                    i3++;
                    System.arraycopy(bytes2, 0, bArr10, i3, min2);
                    i5 = i3 + min2;
                } catch (Exception unused) {
                }
                ArrayList<es> arrayList = this.B;
                int size2 = arrayList.size();
                int i26 = 5;
                int i27 = 3;
                if ((this.z & 4) == 4 || size2 <= 0) {
                    bArr2 = bArr;
                    bArr10[i5] = 0;
                    b = 1;
                    i6 = i5 + 1;
                } else {
                    arrayList.get(0);
                    bArr10[i5] = (byte) size2;
                    int i28 = 1;
                    i6 = i5 + 1;
                    int i29 = 0;
                    while (i29 < size2) {
                        es esVar = arrayList.get(i29);
                        if (esVar.l == i28 || esVar.l == i27 || esVar.l == 4) {
                            bArr4 = bArr;
                            byte b9 = (byte) esVar.l;
                            if (esVar.n) {
                                b9 = (byte) (b9 | 8);
                            }
                            bArr10[i6] = b9;
                            int i30 = i6 + 1;
                            byte[] a13 = fq.a(esVar.a, bArr6);
                            System.arraycopy(a13, 0, bArr10, i30, a13.length);
                            int length15 = i30 + a13.length;
                            byte[] a14 = fq.a(esVar.b, bArr6);
                            System.arraycopy(a14, 0, bArr10, length15, a14.length);
                            int length16 = length15 + a14.length;
                            byte[] a15 = fq.a(esVar.c, bArr6);
                            System.arraycopy(a15, 0, bArr10, length16, a15.length);
                            int length17 = length16 + a15.length;
                            byte[] b10 = fq.b(esVar.d, bArr4);
                            System.arraycopy(b10, 0, bArr10, length17, b10.length);
                            i6 = length17 + b10.length;
                        } else {
                            if (esVar.l == i16) {
                                byte b11 = (byte) esVar.l;
                                if (esVar.n) {
                                    b11 = (byte) (b11 | 8);
                                }
                                bArr10[i6] = b11;
                                int i31 = i6 + 1;
                                byte[] a16 = fq.a(esVar.a, bArr6);
                                System.arraycopy(a16, 0, bArr10, i31, a16.length);
                                int length18 = i31 + a16.length;
                                byte[] a17 = fq.a(esVar.h, bArr6);
                                System.arraycopy(a17, 0, bArr10, length18, a17.length);
                                int length19 = length18 + a17.length;
                                byte[] a18 = fq.a(esVar.i, bArr6);
                                System.arraycopy(a18, 0, bArr10, length19, a18.length);
                                int length20 = length19 + a18.length;
                                byte[] a19 = fq.a(esVar.j, bArr6);
                                System.arraycopy(a19, 0, bArr10, length20, a19.length);
                                int length21 = length20 + a19.length;
                                bArr5 = bArr;
                                byte[] b12 = fq.b(esVar.g, bArr5);
                                System.arraycopy(b12, 0, bArr10, length21, b12.length);
                                int length22 = length21 + b12.length;
                                byte[] b13 = fq.b(esVar.f, bArr5);
                                System.arraycopy(b13, 0, bArr10, length22, b13.length);
                                i6 = length22 + b13.length;
                            } else {
                                bArr5 = bArr;
                                if (esVar.l == i26) {
                                    byte b14 = (byte) esVar.l;
                                    if (esVar.n) {
                                        b14 = (byte) (b14 | 8);
                                    }
                                    bArr10[i6] = b14;
                                    int i32 = i6 + 1;
                                    byte[] a20 = fq.a(esVar.a, bArr6);
                                    System.arraycopy(a20, 0, bArr10, i32, a20.length);
                                    int length23 = i32 + a20.length;
                                    byte[] a21 = fq.a(esVar.b, bArr6);
                                    System.arraycopy(a21, 0, bArr10, length23, a21.length);
                                    int length24 = length23 + a21.length;
                                    byte[] a22 = fq.a(esVar.c, bArr6);
                                    System.arraycopy(a22, 0, bArr10, length24, a22.length);
                                    int length25 = length24 + a22.length;
                                    bArr4 = bArr5;
                                    System.arraycopy(fq.a(esVar.e), 0, bArr10, length25, i25);
                                    i6 = length25 + i25;
                                }
                            }
                            bArr4 = bArr5;
                        }
                        int i33 = esVar.k;
                        if (i33 > 127 || i33 < -128) {
                            i33 = 99;
                        }
                        bArr10[i6] = (byte) i33;
                        int i34 = i6 + 1;
                        int i35 = size2;
                        byte[] a23 = fq.a((short) ((fq.b() - esVar.t) / 1000), bArr6);
                        System.arraycopy(a23, 0, bArr10, i34, a23.length);
                        i6 = i34 + a23.length;
                        if (esVar.l == 3 || esVar.l == 4 || esVar.l == 5) {
                            if (Double.valueOf(fj.a).doubleValue() >= 5.0d) {
                                int i36 = esVar.o;
                                if (i36 > 32767) {
                                    i36 = 32767;
                                }
                                byte[] a24 = fq.a(i36 >= 0 ? i36 : 32767, bArr6);
                                System.arraycopy(a24, 0, bArr10, i6, a24.length);
                                i6 += a24.length;
                                if (Double.valueOf(fj.a).doubleValue() >= 5.3d) {
                                    byte[] b15 = fq.b(esVar.p, bArr4);
                                    System.arraycopy(b15, 0, bArr10, i6, b15.length);
                                    length5 = i6 + b15.length;
                                    byte[] b16 = fq.b(esVar.q, bArr4);
                                    System.arraycopy(b16, 0, bArr10, length5, b16.length);
                                    length6 = b16.length;
                                    i6 = length5 + length6;
                                }
                            }
                            i29++;
                            bArr = bArr4;
                            size2 = i35;
                            i16 = 2;
                            i25 = 8;
                            i28 = 1;
                            i27 = 3;
                            i26 = 5;
                        } else {
                            if (esVar.l == 1 && Double.valueOf(fj.a).doubleValue() >= 5.3d) {
                                int i37 = esVar.o;
                                if (i37 > 32767) {
                                    i37 = 32767;
                                }
                                byte[] a25 = fq.a(i37 >= 0 ? i37 : 32767, bArr6);
                                System.arraycopy(a25, 0, bArr10, i6, a25.length);
                                int length26 = i6 + a25.length;
                                byte[] b17 = fq.b(esVar.p, bArr4);
                                System.arraycopy(b17, 0, bArr10, length26, b17.length);
                                length5 = length26 + b17.length;
                                byte[] b18 = fq.b(esVar.q, bArr4);
                                System.arraycopy(b18, 0, bArr10, length5, b18.length);
                                length6 = b18.length;
                                i6 = length5 + length6;
                            }
                            i29++;
                            bArr = bArr4;
                            size2 = i35;
                            i16 = 2;
                            i25 = 8;
                            i28 = 1;
                            i27 = 3;
                            i26 = 5;
                        }
                    }
                    bArr2 = bArr;
                    b = 1;
                }
                if (!TextUtils.isEmpty(this.D) || this.D.length() == 0) {
                    i7 = 1;
                    b2 = 0;
                    bArr10[i6] = 0;
                    i8 = i6 + 1;
                } else {
                    bArr10[i6] = b;
                    i8 = i6 + 1;
                    try {
                        String[] split = this.D.split(",");
                        byte[] a26 = a(split[0]);
                        System.arraycopy(a26, 0, bArr10, i8, a26.length);
                        int length27 = i8 + a26.length;
                        byte[] bytes3 = split[2].getBytes("GBK");
                        int length28 = bytes3.length;
                        if (length28 > 127) {
                            length28 = NET_DVR_LOG_TYPE.MINOR_REMOTE_PLAYBYFILE;
                        }
                        bArr10[length27] = (byte) length28;
                        int i38 = length27 + 1;
                        System.arraycopy(bytes3, 0, bArr10, i38, length28);
                        int i39 = i38 + length28;
                        int parseInt = Integer.parseInt(split[1]);
                        if (parseInt <= 127) {
                            if (parseInt < -128) {
                            }
                            bArr10[i39] = Byte.parseByte(String.valueOf(parseInt));
                            i8 = i39 + 1;
                            if (Double.valueOf(fj.a).doubleValue() >= 5.2d) {
                                byte[] a27 = fq.a(this.O, bArr6);
                                System.arraycopy(a27, 0, bArr10, i8, a27.length);
                                i8 += a27.length;
                            }
                            i7 = 1;
                            b2 = 0;
                        }
                        parseInt = 0;
                        bArr10[i39] = Byte.parseByte(String.valueOf(parseInt));
                        i8 = i39 + 1;
                        if (Double.valueOf(fj.a).doubleValue() >= 5.2d) {
                        }
                        i7 = 1;
                        b2 = 0;
                    } catch (Throwable th2) {
                        fj.a(th2, "Req", "buildV4Dot216");
                        byte[] a28 = a("00:00:00:00:00:00");
                        b2 = 0;
                        System.arraycopy(a28, 0, bArr10, i8, a28.length);
                        int length29 = i8 + a28.length;
                        bArr10[length29] = 0;
                        i7 = 1;
                        int i40 = length29 + 1;
                        bArr10[i40] = Byte.parseByte("0");
                        i8 = i40 + 1;
                    }
                }
                ArrayList<dy> arrayList2 = this.E;
                min = Math.min(arrayList2.size(), 25);
                if (min != 0) {
                    bArr10[i8] = b2;
                    length3 = i8 + i7;
                    b3 = 0;
                } else {
                    bArr10[i8] = (byte) min;
                    int i41 = i8 + i7;
                    boolean z = fq.c() >= 17;
                    long b19 = z ? fq.b() / 1000 : 0L;
                    for (int i42 = 0; i42 < min; i42++) {
                        dy dyVar = arrayList2.get(i42);
                        byte[] a29 = a(dy.a(dyVar.a));
                        System.arraycopy(a29, 0, bArr10, i41, a29.length);
                        int length30 = i41 + a29.length;
                        try {
                            byte[] bytes4 = dyVar.b.getBytes("GBK");
                            bArr10[length30] = (byte) bytes4.length;
                            length30++;
                            System.arraycopy(bytes4, 0, bArr10, length30, bytes4.length);
                            i10 = length30 + bytes4.length;
                            i9 = 1;
                        } catch (Exception unused2) {
                            bArr10[length30] = 0;
                            i9 = 1;
                            i10 = length30 + 1;
                        }
                        int i43 = dyVar.c;
                        if (i43 > 127) {
                            i43 = 0;
                        } else if (i43 < -128) {
                            i43 = 0;
                        }
                        bArr10[i10] = Byte.parseByte(String.valueOf(i43));
                        int i44 = i10 + i9;
                        if (!z || (i12 = (int) (b19 - (dyVar.f / 1000))) < 0) {
                            i11 = 65535;
                            i12 = 0;
                        } else {
                            i11 = 65535;
                        }
                        if (i12 > i11) {
                            i12 = 65535;
                        }
                        byte[] a30 = fq.a(i12, bArr6);
                        System.arraycopy(a30, 0, bArr10, i44, a30.length);
                        int length31 = i44 + a30.length;
                        byte[] a31 = fq.a(dyVar.d, bArr6);
                        System.arraycopy(a31, 0, bArr10, length31, a31.length);
                        i41 = length31 + a31.length;
                    }
                    b3 = 0;
                    byte[] a32 = fq.a(Integer.parseInt(this.F), bArr6);
                    System.arraycopy(a32, 0, bArr10, i41, a32.length);
                    length3 = i41 + a32.length;
                }
                bArr10[length3] = b3;
                int i45 = length3 + 1;
                bytes = this.G.getBytes("GBK");
                if (bytes.length > 127) {
                    bytes = null;
                }
                if (bytes == null) {
                    bArr10[i45] = (byte) bytes.length;
                    int i46 = i45 + 1;
                    System.arraycopy(bytes, 0, bArr10, i46, bytes.length);
                    i13 = i46 + bytes.length;
                    bArr3 = new byte[]{0, 0};
                    isEmpty = TextUtils.isEmpty(this.J);
                    if (!isEmpty) {
                    }
                    System.arraycopy(bArr3, 0, bArr10, i13, 2);
                    i15 = i13 + 2;
                    if (!isEmpty) {
                    }
                    i14 = 2;
                    System.arraycopy(fq.a(0, bArr6), 0, bArr10, i15, i14);
                    int i47 = i15 + i14;
                    byte[] bArr12 = new byte[i14];
                    // fill-array-data instruction
                    bArr12[0] = 0;
                    bArr12[1] = 0;
                    System.arraycopy(bArr12, 0, bArr10, i47, i14);
                    int i48 = i47 + i14;
                    byte[] bArr13 = this.H;
                    if (bArr13 == null) {
                    }
                    byte[] a33 = fq.a(length4, (byte[]) null);
                    System.arraycopy(a33, 0, bArr10, i48, a33.length);
                    int length32 = i48 + a33.length;
                    if (length4 > 0) {
                    }
                    if (Double.valueOf(fj.a).doubleValue() >= 5.0d) {
                    }
                    if (Double.valueOf(fj.a).doubleValue() >= 5.2d) {
                    }
                    if (Double.valueOf(fj.a).doubleValue() >= 5.3d) {
                    }
                    byte[] bArr14 = new byte[length32];
                    System.arraycopy(bArr10, 0, bArr14, 0, length32);
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr14);
                    byte[] a34 = fq.a(crc32.getValue());
                    byte[] bArr15 = new byte[length32 + 8];
                    System.arraycopy(bArr14, 0, bArr15, 0, length32);
                    System.arraycopy(a34, 0, bArr15, length32, 8);
                    return bArr15;
                }
                bArr10[i45] = 0;
                int i49 = 1;
                i13 = i45 + i49;
                bArr3 = new byte[]{0, 0};
                try {
                    isEmpty = TextUtils.isEmpty(this.J);
                    if (!isEmpty) {
                        bArr3 = fq.a(this.J.length(), bArr6);
                    }
                    System.arraycopy(bArr3, 0, bArr10, i13, 2);
                    i15 = i13 + 2;
                    if (!isEmpty) {
                        try {
                            byte[] bytes5 = this.J.getBytes("GBK");
                            System.arraycopy(bytes5, 0, bArr10, i15, bytes5.length);
                            i15 += bytes5.length;
                        } catch (Throwable unused3) {
                        }
                    }
                    i14 = 2;
                } catch (Throwable unused4) {
                    i14 = 2;
                    i15 = i13 + 2;
                }
                try {
                    System.arraycopy(fq.a(0, bArr6), 0, bArr10, i15, i14);
                } catch (Throwable unused5) {
                }
                int i472 = i15 + i14;
                byte[] bArr122 = new byte[i14];
                // fill-array-data instruction
                bArr122[0] = 0;
                bArr122[1] = 0;
                try {
                    System.arraycopy(bArr122, 0, bArr10, i472, i14);
                } catch (Throwable unused6) {
                }
                int i482 = i472 + i14;
                byte[] bArr132 = this.H;
                length4 = bArr132 == null ? bArr132.length : 0;
                byte[] a332 = fq.a(length4, (byte[]) null);
                System.arraycopy(a332, 0, bArr10, i482, a332.length);
                int length322 = i482 + a332.length;
                if (length4 > 0) {
                    byte[] bArr16 = this.H;
                    System.arraycopy(bArr16, 0, bArr10, length322, bArr16.length);
                    length322 += this.H.length;
                }
                if (Double.valueOf(fj.a).doubleValue() >= 5.0d) {
                    List<es> list = this.T;
                    int size3 = list != null ? list.size() : 0;
                    bArr10[length322] = (byte) size3;
                    int i50 = length322 + 1;
                    byte[] bArr17 = new byte[i50];
                    System.arraycopy(bArr10, 0, bArr17, 0, i50);
                    if (size3 > 0) {
                        try {
                            int i51 = i50;
                            for (es esVar2 : this.T) {
                                if (esVar2.l != 1 && esVar2.l != 3 && esVar2.l != 4) {
                                    if (esVar2.l == 2) {
                                        byte b20 = (byte) esVar2.l;
                                        if (esVar2.n) {
                                            b20 = (byte) (b20 | 8);
                                        }
                                        bArr10[i51] = b20;
                                        int i52 = i51 + 1;
                                        byte[] a35 = fq.a(esVar2.h, bArr6);
                                        System.arraycopy(a35, 0, bArr10, i52, a35.length);
                                        int length33 = i52 + a35.length;
                                        byte[] a36 = fq.a(esVar2.i, bArr6);
                                        System.arraycopy(a36, 0, bArr10, length33, a36.length);
                                        int length34 = length33 + a36.length;
                                        byte[] a37 = fq.a(esVar2.j, bArr6);
                                        System.arraycopy(a37, 0, bArr10, length34, a37.length);
                                        i51 = length34 + a37.length;
                                    } else if (esVar2.l == 5) {
                                        byte b21 = (byte) esVar2.l;
                                        if (esVar2.n) {
                                            b21 = (byte) (b21 | 8);
                                        }
                                        bArr10[i51] = b21;
                                        int i53 = i51 + 1;
                                        byte[] a38 = fq.a(esVar2.c, bArr6);
                                        System.arraycopy(a38, 0, bArr10, i53, a38.length);
                                        int length35 = i53 + a38.length;
                                        System.arraycopy(fq.a(esVar2.e), 0, bArr10, length35, 8);
                                        i51 = length35 + 8;
                                    }
                                    byte[] a39 = fq.a((short) ((fq.b() - esVar2.t) / 1000), bArr6);
                                    System.arraycopy(a39, 0, bArr10, i51, a39.length);
                                    i51 += a39.length;
                                }
                                byte b22 = (byte) esVar2.l;
                                if (esVar2.n) {
                                    b22 = (byte) (b22 | 8);
                                }
                                bArr10[i51] = b22;
                                int i54 = i51 + 1;
                                byte[] a40 = fq.a(esVar2.c, bArr6);
                                System.arraycopy(a40, 0, bArr10, i54, a40.length);
                                int length36 = i54 + a40.length;
                                byte[] b23 = fq.b(esVar2.d, bArr2);
                                System.arraycopy(b23, 0, bArr10, length36, b23.length);
                                i51 = length36 + b23.length;
                                byte[] a392 = fq.a((short) ((fq.b() - esVar2.t) / 1000), bArr6);
                                System.arraycopy(a392, 0, bArr10, i51, a392.length);
                                i51 += a392.length;
                            }
                            i50 = i51;
                        } catch (Throwable unused7) {
                            System.arraycopy(bArr17, 0, bArr10, 0, i50);
                            bArr10[i50 - 1] = 0;
                        }
                    }
                    length322 = a(this.M, bArr10, i50);
                }
                if (Double.valueOf(fj.a).doubleValue() >= 5.2d) {
                    List<eu> list2 = this.S;
                    int size4 = list2 == null ? 0 : list2.size();
                    bArr10[length322] = (byte) size4;
                    length322++;
                    if (size4 > 0) {
                        for (eu euVar : this.S) {
                            int currentTimeMillis = ((int) (System.currentTimeMillis() - euVar.d)) / 1000;
                            if (currentTimeMillis > 65535) {
                                currentTimeMillis = 65535;
                            }
                            System.arraycopy(fq.a(currentTimeMillis, bArr6), 0, bArr10, length322, 2);
                            int i55 = length322 + 2;
                            System.arraycopy(fq.b((int) Math.round(euVar.c * 1.0E7d), bArr2), 0, bArr10, i55, 4);
                            int i56 = i55 + 4;
                            System.arraycopy(fq.b((int) Math.round(euVar.b * 1.0E7d), bArr2), 0, bArr10, i56, 4);
                            int i57 = i56 + 4;
                            float f = euVar.e;
                            if (f > 65535.0f) {
                                f = 65535.0f;
                            }
                            System.arraycopy(fq.a((int) f, bArr6), 0, bArr10, i57, 2);
                            int i58 = i57 + 2;
                            System.arraycopy(fq.a((short) ((euVar.h | (euVar.a << 13) | (euVar.g << 6)) & 65535), bArr6), 0, bArr10, i58, 2);
                            length322 = i58 + 2;
                        }
                    }
                }
                if (Double.valueOf(fj.a).doubleValue() >= 5.3d) {
                    length322 = a(this.N, bArr10, length322);
                }
                byte[] bArr142 = new byte[length322];
                System.arraycopy(bArr10, 0, bArr142, 0, length322);
                CRC32 crc322 = new CRC32();
                crc322.update(bArr142);
                byte[] a342 = fq.a(crc322.getValue());
                byte[] bArr152 = new byte[length322 + 8];
                System.arraycopy(bArr142, 0, bArr152, 0, length322);
                System.arraycopy(a342, 0, bArr152, length322, 8);
                return bArr152;
            }
            bArr10[i3] = 0;
            i5 = i3 + 1;
            ArrayList<es> arrayList3 = this.B;
            int size22 = arrayList3.size();
            int i262 = 5;
            int i272 = 3;
            if ((this.z & 4) == 4) {
            }
            bArr2 = bArr;
            bArr10[i5] = 0;
            b = 1;
            i6 = i5 + 1;
            if (TextUtils.isEmpty(this.D)) {
            }
            i7 = 1;
            b2 = 0;
            bArr10[i6] = 0;
            i8 = i6 + 1;
            ArrayList<dy> arrayList22 = this.E;
            min = Math.min(arrayList22.size(), 25);
            if (min != 0) {
            }
            bArr10[length3] = b3;
            int i452 = length3 + 1;
            bytes = this.G.getBytes("GBK");
            if (bytes.length > 127) {
            }
            if (bytes == null) {
            }
        } else {
            byte[] a41 = a(this.t);
            bArr10[a2] = (byte) a41.length;
            int i59 = a2 + 1;
            System.arraycopy(a41, 0, bArr10, i59, a41.length);
            i = i59 + a41.length;
            int a310 = a(this.x, bArr10, a(K, bArr10, a(I, bArr10, a(this.w, bArr10, a(this.v, bArr10, i)))));
            bArr10[a310] = Byte.parseByte(this.y);
            int i192 = a310 + 1;
            bArr10[i192] = Byte.parseByte(this.j);
            int i202 = i192 + 1;
            int i212 = this.z;
            i2 = i212 & 3;
            bArr10[i202] = (byte) i212;
            i3 = i202 + 1;
            if (i2 != 1) {
            }
            byte[] a42 = fq.a(this.A.size() <= 0 ? this.A.get(0).a : 0, (byte[]) null);
            System.arraycopy(a42, 0, bArr10, i3, a42.length);
            int length82 = i3 + a42.length;
            if (i2 != 1) {
            }
            length82 = length + length2;
            if (this.A.size() > 0) {
            }
            if (i4 <= 127) {
            }
            i4 = 0;
            bArr10[length82] = (byte) i4;
            int i2222 = length82 + 1;
            if (this.A.size() > 0) {
            }
            if (j > 65535) {
            }
            if (j < 0) {
            }
            byte[] a1022 = fq.a((int) j, bArr6);
            System.arraycopy(a1022, 0, bArr10, i2222, a1022.length);
            i3 = i2222 + 2;
            if (i2 == 1) {
            }
            str = this.C;
            int i252 = 8;
            if (str != null) {
                byte[] bytes22 = str.getBytes("GBK");
                int min22 = Math.min(bytes22.length, 60);
                bArr10[i3] = (byte) min22;
                i3++;
                System.arraycopy(bytes22, 0, bArr10, i3, min22);
                i5 = i3 + min22;
                ArrayList<es> arrayList32 = this.B;
                int size222 = arrayList32.size();
                int i2622 = 5;
                int i2722 = 3;
                if ((this.z & 4) == 4) {
                }
                bArr2 = bArr;
                bArr10[i5] = 0;
                b = 1;
                i6 = i5 + 1;
                if (TextUtils.isEmpty(this.D)) {
                }
                i7 = 1;
                b2 = 0;
                bArr10[i6] = 0;
                i8 = i6 + 1;
                ArrayList<dy> arrayList222 = this.E;
                min = Math.min(arrayList222.size(), 25);
                if (min != 0) {
                }
                bArr10[length3] = b3;
                int i4522 = length3 + 1;
                bytes = this.G.getBytes("GBK");
                if (bytes.length > 127) {
                }
                if (bytes == null) {
                }
            }
            bArr10[i3] = 0;
            i5 = i3 + 1;
            ArrayList<es> arrayList322 = this.B;
            int size2222 = arrayList322.size();
            int i26222 = 5;
            int i27222 = 3;
            if ((this.z & 4) == 4) {
            }
            bArr2 = bArr;
            bArr10[i5] = 0;
            b = 1;
            i6 = i5 + 1;
            if (TextUtils.isEmpty(this.D)) {
            }
            i7 = 1;
            b2 = 0;
            bArr10[i6] = 0;
            i8 = i6 + 1;
            ArrayList<dy> arrayList2222 = this.E;
            min = Math.min(arrayList2222.size(), 25);
            if (min != 0) {
            }
            bArr10[length3] = b3;
            int i45222 = length3 + 1;
            bytes = this.G.getBytes("GBK");
            if (bytes.length > 127) {
            }
            if (bytes == null) {
            }
        }
    }
}
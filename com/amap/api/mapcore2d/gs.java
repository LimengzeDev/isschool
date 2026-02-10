package com.amap.api.mapcore2d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.example.is.BuildConfig;
import java.util.ArrayList;
import java.util.zip.CRC32;

/* compiled from: Req.java */
public final class gs {
    protected static String J;
    protected static String L;
    public String a = "1";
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
    protected String A = null;
    protected String B = null;
    protected ArrayList<gm> C = new ArrayList<>();
    protected String D = null;
    protected String E = null;
    protected ArrayList<ScanResult> F = new ArrayList<>();
    protected String G = null;
    protected String H = null;
    protected byte[] I = null;
    private byte[] O = null;
    private int P = 0;
    protected String K = null;
    protected String M = null;
    protected String N = null;

    private static int a(String str, byte[] bArr, int i) {
        try {
        } catch (Throwable th) {
            gu.a(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
        }
        if (TextUtils.isEmpty(str)) {
            bArr[i] = 0;
            return i + 1;
        }
        byte[] bytes = str.getBytes("GBK");
        int length = bytes.length;
        if (length > 127) {
            length = 127;
        }
        bArr[i] = (byte) length;
        int i2 = i + 1;
        System.arraycopy(bytes, 0, bArr, i2, length);
        return i2 + length;
    }

    private String a(String str, int i) {
        String[] split = this.B.split("\\*")[i].split(",");
        if ("lac".equals(str)) {
            return split[0];
        }
        if ("cellid".equals(str)) {
            return split[1];
        }
        if ("signal".equals(str)) {
            return split[2];
        }
        return null;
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
                gu.a(th, "Req", "getMacBa " + str);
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

    private String b(String str) {
        String str2 = this.A;
        if (str2.contains(str + ">")) {
            String str3 = this.A;
            int indexOf = str3.indexOf(str + ">");
            String str4 = this.A;
            return this.A.substring(indexOf + str.length() + 1, str4.indexOf("</" + str));
        }
        return "0";
    }

    private void b() {
        if (TextUtils.isEmpty(this.a)) {
            this.a = "";
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = "";
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = "";
        }
        if (TextUtils.isEmpty(this.e)) {
            this.e = "";
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = "";
        }
        if (TextUtils.isEmpty(this.g)) {
            this.g = "";
        }
        if (TextUtils.isEmpty(this.h)) {
            this.h = "";
        }
        if (TextUtils.isEmpty(this.i)) {
            this.i = "";
        }
        if (TextUtils.isEmpty(this.j) || (!"0".equals(this.j) && !"2".equals(this.j))) {
            this.j = "0";
        }
        if (TextUtils.isEmpty(this.k) || (!"0".equals(this.k) && !"1".equals(this.k))) {
            this.k = "0";
        }
        if (TextUtils.isEmpty(this.l)) {
            this.l = "";
        }
        if (TextUtils.isEmpty(this.m)) {
            this.m = "";
        }
        if (TextUtils.isEmpty(this.n)) {
            this.n = "";
        }
        if (TextUtils.isEmpty(this.o)) {
            this.o = "";
        }
        if (TextUtils.isEmpty(this.p)) {
            this.p = "";
        }
        if (TextUtils.isEmpty(this.q)) {
            this.q = "";
        }
        if (TextUtils.isEmpty(this.r)) {
            this.r = "";
        }
        if (TextUtils.isEmpty(this.s)) {
            this.s = "";
        }
        if (TextUtils.isEmpty(this.t)) {
            this.t = "";
        }
        if (TextUtils.isEmpty(this.u)) {
            this.u = "";
        }
        if (TextUtils.isEmpty(this.v)) {
            this.v = "";
        }
        if (TextUtils.isEmpty(this.w)) {
            this.w = "";
        }
        if (TextUtils.isEmpty(this.x)) {
            this.x = "";
        }
        if (TextUtils.isEmpty(this.y) || (!"1".equals(this.y) && !"2".equals(this.y))) {
            this.y = "0";
        }
        if (!gn.a(this.z)) {
            this.z = 0;
        }
        if (TextUtils.isEmpty(this.A)) {
            this.A = "";
        }
        if (TextUtils.isEmpty(this.B)) {
            this.B = "";
        }
        if (TextUtils.isEmpty(this.E)) {
            this.E = "";
        }
        if (TextUtils.isEmpty(this.G)) {
            this.G = "";
        }
        if (TextUtils.isEmpty(this.H)) {
            this.H = "";
        }
        if (TextUtils.isEmpty(J)) {
            J = "";
        }
        if (this.I == null) {
            this.I = new byte[0];
        }
        if (TextUtils.isEmpty(this.N)) {
            this.N = "";
        }
    }

    public final void a(Context context, boolean z, boolean z2, gn gnVar, go goVar, ConnectivityManager connectivityManager, String str) {
        String str2;
        String str3;
        int i;
        String str4;
        NetworkInfo networkInfo;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        ArrayList<ScanResult> arrayList;
        String str10;
        String str11;
        ArrayList<ScanResult> arrayList2;
        int i2;
        String f = cq.f(context);
        int f2 = gy.f();
        this.K = str;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        String str12 = str3;
        String str13 = str2;
        StringBuilder sb = new StringBuilder();
        int c = gnVar.c();
        int d = gnVar.d();
        TelephonyManager e = gnVar.e();
        ArrayList<gm> a = gnVar.a();
        ArrayList<gm> b = gnVar.b();
        ArrayList<ScanResult> a2 = goVar.a();
        String str14 = d == 2 ? "1" : "0";
        if (e != null) {
            if (TextUtils.isEmpty(gu.d)) {
                try {
                    gu.d = cu.v(context);
                } catch (Throwable th) {
                    str4 = "1";
                    gu.a(th, "Aps", "getApsReq part4");
                }
            }
            str4 = "1";
            i = f2;
            if (TextUtils.isEmpty(gu.d) && Build.VERSION.SDK_INT < 29) {
                gu.d = "888888888888888";
            }
            if (TextUtils.isEmpty(gu.e)) {
                try {
                    gu.e = e.getSubscriberId();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    gu.a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(gu.e) && Build.VERSION.SDK_INT < 29) {
                gu.e = "888888888888888";
            }
        } else {
            i = f2;
            str4 = "1";
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            gu.a(th3, "Aps", "getApsReq part");
            networkInfo = null;
        }
        boolean a3 = goVar.a(connectivityManager);
        if (gy.a(networkInfo) != -1) {
            str5 = gy.b(e);
            str6 = a3 ? "2" : str4;
        } else {
            str5 = "";
            str6 = str5;
        }
        String str15 = str6;
        String str16 = str5;
        if (a.isEmpty()) {
            str7 = f;
            str8 = str13;
            str9 = str12;
            arrayList = a2;
            str10 = "0";
            str11 = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            str7 = f;
            str10 = "0";
            str9 = str12;
            str8 = str13;
            if (d == 1) {
                gm gmVar = a.get(0);
                arrayList = a2;
                sb2.delete(0, sb2.length());
                sb2.append("<mcc>");
                sb2.append(gmVar.a);
                sb2.append("</mcc>");
                sb2.append("<mnc>");
                sb2.append(gmVar.b);
                sb2.append("</mnc>");
                sb2.append("<lac>");
                sb2.append(gmVar.c);
                sb2.append("</lac>");
                sb2.append("<cellid>");
                sb2.append(gmVar.d);
                sb2.append("</cellid>");
                sb2.append("<signal>");
                sb2.append(gmVar.j);
                sb2.append("</signal>");
                str11 = sb2.toString();
                for (int i3 = 1; i3 < a.size(); i3++) {
                    gm gmVar2 = a.get(i3);
                    sb.append(gmVar2.c);
                    sb.append(",");
                    sb.append(gmVar2.d);
                    sb.append(",");
                    sb.append(gmVar2.j);
                    if (i3 < a.size() - 1) {
                        sb.append("*");
                    }
                }
            } else if (d != 2) {
                arrayList = a2;
                str11 = "";
            } else {
                gm gmVar3 = a.get(0);
                sb2.delete(0, sb2.length());
                sb2.append("<mcc>");
                sb2.append(gmVar3.a);
                sb2.append("</mcc>");
                sb2.append("<sid>");
                sb2.append(gmVar3.g);
                sb2.append("</sid>");
                sb2.append("<nid>");
                sb2.append(gmVar3.h);
                sb2.append("</nid>");
                sb2.append("<bid>");
                sb2.append(gmVar3.i);
                sb2.append("</bid>");
                if (gmVar3.f > 0 && gmVar3.e > 0) {
                    sb2.append("<lon>");
                    sb2.append(gmVar3.f);
                    sb2.append("</lon>");
                    sb2.append("<lat>");
                    sb2.append(gmVar3.e);
                    sb2.append("</lat>");
                }
                sb2.append("<signal>");
                sb2.append(gmVar3.j);
                sb2.append("</signal>");
                str11 = sb2.toString();
                arrayList = a2;
            }
            sb2.delete(0, sb2.length());
        }
        if ((c & 4) != 4 || b.isEmpty()) {
            this.C.clear();
        } else {
            this.C.clear();
            this.C.addAll(b);
        }
        StringBuilder sb3 = new StringBuilder();
        if (goVar.e()) {
            if (a3) {
                WifiInfo f3 = goVar.f();
                if (go.a(f3)) {
                    sb3.append(f3.getBSSID());
                    sb3.append(",");
                    int rssi = f3.getRssi();
                    if (rssi < -128 || rssi > 127) {
                        rssi = 0;
                    }
                    sb3.append(rssi);
                    sb3.append(",");
                    String ssid = f3.getSSID();
                    try {
                        i2 = f3.getSSID().getBytes("UTF-8").length;
                    } catch (Exception unused2) {
                        i2 = 32;
                    }
                    if (i2 >= 32) {
                        ssid = "unkwn";
                    }
                    sb3.append(ssid.replace("*", "."));
                }
            }
            if (arrayList != null && (arrayList2 = this.F) != null) {
                arrayList2.clear();
                this.F.addAll(arrayList);
            }
        } else {
            goVar.b();
            ArrayList<ScanResult> arrayList3 = this.F;
            if (arrayList3 != null) {
                arrayList3.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) (2 | 0);
        }
        this.c = str8;
        this.d = str9;
        this.f = gy.d();
        this.g = BuildConfig.DEVICE_TYPE + gy.e();
        this.h = gy.b(context);
        this.i = str14;
        String str17 = str10;
        this.j = str17;
        this.k = str17;
        this.l = str17;
        this.m = str17;
        this.n = str17;
        this.o = str7;
        this.p = gu.d;
        this.q = gu.e;
        this.s = String.valueOf(i);
        this.t = gy.d(context);
        this.v = "4.7.0";
        this.w = null;
        this.u = "";
        this.x = str16;
        this.y = str15;
        this.z = c;
        this.A = str11;
        this.B = sb.toString();
        this.D = gnVar.i();
        this.G = go.i();
        this.E = sb3.toString();
        try {
            if (TextUtils.isEmpty(J)) {
                J = cu.h(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(L)) {
                L = cu.b(context);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = cu.i(context);
            }
        } catch (Throwable unused5) {
        }
        sb.delete(0, sb.length());
        sb3.delete(0, sb3.length());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:12|13|14|(8:189|(1:191)(5:(1:217)|193|(1:195)|196|(2:198|(2:200|201)(3:202|(3:204|(1:211)(2:206|207)|208)|212))(1:(2:214|201)))|192|193|(0)|195|196|(0)(0))|17|(14:21|22|23|24|(1:185)(5:27|(1:29)|30|(5:32|(8:34|(3:68|(1:70)|71)(6:40|(3:42|(1:44)|45)|47|(1:49)|50|(8:52|(2:64|63)|56|(1:58)|(1:60)|61|62|63))|46|47|(1:66)|49|50|(0))|72|73|63)|74)|75|(1:77)(13:165|166|167|168|169|(1:171)|172|173|174|(4:180|(1:182)|177|178)|176|177|178)|78|(1:80)(8:131|(1:133)(1:164)|134|(1:136)|137|(11:139|140|141|142|143|(1:145)(2:157|(1:159))|146|(1:156)|150|(2:152|153)(1:155)|154)|162|163)|81|82|83|(1:85)|(24:87|88|89|90|91|(1:93)|94|95|(3:121|122|123)|97|98|99|100|101|102|103|104|(1:106)(1:116)|107|(1:109)|110|(1:112)|113|114)(24:128|129|89|90|91|(0)|94|95|(0)|97|98|99|100|101|102|103|104|(0)(0)|107|(0)|110|(0)|113|114))|188|24|(0)|185|75|(0)(0)|78|(0)(0)|81|82|83|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x049b, code lost:
        r7[r0] = 0;
        r2 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0488 A[Catch: all -> 0x049b, TryCatch #7 {all -> 0x049b, blocks: (B:166:0x047a, B:170:0x0488, B:171:0x048d), top: B:217:0x047a }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x048d A[Catch: all -> 0x049b, TRY_LEAVE, TryCatch #7 {all -> 0x049b, blocks: (B:166:0x047a, B:170:0x0488, B:171:0x048d), top: B:217:0x047a }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04ae A[Catch: all -> 0x04ce, TryCatch #9 {all -> 0x04ce, blocks: (B:176:0x04a6, B:178:0x04ae, B:179:0x04b8), top: B:220:0x04a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0311  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] a() {
        int i;
        int i2;
        int i3;
        int length;
        int length2;
        int parseInt;
        String str;
        int i4;
        int i5;
        int i6;
        int parseInt2;
        int min;
        byte b;
        int length3;
        int i7;
        int i8;
        byte[] bArr;
        int i9;
        int i10;
        byte[] bArr2;
        byte[] bArr3;
        int i11;
        boolean isEmpty;
        byte[] bytes;
        int i12;
        int length4;
        int length5;
        int i13;
        b();
        byte[] bArr4 = new byte[2];
        byte[] bArr5 = new byte[4];
        byte[] bArr6 = this.I;
        int i14 = 1;
        int length6 = bArr6 != null ? 4096 + bArr6.length + 1 : 4096;
        byte[] bArr7 = this.O;
        if (bArr7 == null || length6 > this.P) {
            bArr7 = new byte[length6];
            this.O = bArr7;
            this.P = length6;
        }
        byte[] bArr8 = bArr7;
        byte b2 = 0;
        bArr8[0] = gy.e(this.a);
        byte[] a = gy.a(this.b, (byte[]) null);
        System.arraycopy(a, 0, bArr8, 1, a.length);
        int a2 = a(this.q, bArr8, a(this.p, bArr8, a(this.h, bArr8, a(this.u, bArr8, a(this.g, bArr8, a(this.f, bArr8, a(this.e, bArr8, a(this.o, bArr8, a(this.d, bArr8, a(this.c, bArr8, a.length + 1))))))))));
        try {
        } catch (Throwable th) {
            gu.a(th, "Req", "buildV4Dot219");
            bArr8[a2] = 0;
        }
        if (TextUtils.isEmpty(this.t)) {
            bArr8[a2] = 0;
            i = a2 + 1;
            int a3 = a(this.x, bArr8, a(L, bArr8, a(J, bArr8, a(this.w, bArr8, a(this.v, bArr8, i)))));
            bArr8[a3] = Byte.parseByte(this.y);
            int i15 = a3 + 1;
            bArr8[i15] = Byte.parseByte(this.j);
            int i16 = i15 + 1;
            int i17 = this.z;
            i2 = i17 & 3;
            bArr8[i16] = (byte) i17;
            i3 = i16 + 1;
            if (i2 != 1 || i2 == 2) {
                byte[] b3 = gy.b(b("mcc"));
                System.arraycopy(b3, 0, bArr8, i3, b3.length);
                int length7 = i3 + b3.length;
                if (i2 != 1) {
                    byte[] b4 = gy.b(b("mnc"));
                    System.arraycopy(b4, 0, bArr8, length7, b4.length);
                    int length8 = length7 + b4.length;
                    byte[] b5 = gy.b(b("lac"));
                    System.arraycopy(b5, 0, bArr8, length8, b5.length);
                    length = length8 + b5.length;
                    byte[] c = gy.c(b("cellid"));
                    System.arraycopy(c, 0, bArr8, length, c.length);
                    length2 = c.length;
                } else {
                    if (i2 == 2) {
                        byte[] b6 = gy.b(b("sid"));
                        System.arraycopy(b6, 0, bArr8, length7, b6.length);
                        int length9 = length7 + b6.length;
                        byte[] b7 = gy.b(b("nid"));
                        System.arraycopy(b7, 0, bArr8, length9, b7.length);
                        int length10 = length9 + b7.length;
                        byte[] b8 = gy.b(b("bid"));
                        System.arraycopy(b8, 0, bArr8, length10, b8.length);
                        int length11 = length10 + b8.length;
                        byte[] c2 = gy.c(b("lon"));
                        System.arraycopy(c2, 0, bArr8, length11, c2.length);
                        length = length11 + c2.length;
                        byte[] c3 = gy.c(b("lat"));
                        System.arraycopy(c3, 0, bArr8, length, c3.length);
                        length2 = c3.length;
                    }
                    parseInt = Integer.parseInt(b("signal"));
                    if (parseInt <= 127 || parseInt < -128) {
                        parseInt = 0;
                    }
                    bArr8[length7] = (byte) parseInt;
                    int i18 = length7 + 1;
                    byte[] a4 = gy.a(0, bArr4);
                    System.arraycopy(a4, 0, bArr8, i18, a4.length);
                    i3 = i18 + 2;
                    if (i2 == 1) {
                        if (TextUtils.isEmpty(this.B)) {
                            bArr8[i3] = 0;
                            i3++;
                        } else {
                            int length12 = this.B.split("\\*").length;
                            bArr8[i3] = (byte) length12;
                            i3++;
                            for (int i19 = 0; i19 < length12; i19++) {
                                byte[] b9 = gy.b(a("lac", i19));
                                System.arraycopy(b9, 0, bArr8, i3, b9.length);
                                int length13 = i3 + b9.length;
                                byte[] c4 = gy.c(a("cellid", i19));
                                System.arraycopy(c4, 0, bArr8, length13, c4.length);
                                int length14 = length13 + c4.length;
                                int parseInt3 = Integer.parseInt(a("signal", i19));
                                if (parseInt3 > 127 || parseInt3 < -128) {
                                    parseInt3 = 0;
                                }
                                bArr8[length14] = (byte) parseInt3;
                                i3 = length14 + 1;
                            }
                        }
                    } else if (i2 == 2) {
                        bArr8[i3] = 0;
                        i3++;
                    }
                }
                length7 = length + length2;
                parseInt = Integer.parseInt(b("signal"));
                if (parseInt <= 127) {
                }
                parseInt = 0;
                bArr8[length7] = (byte) parseInt;
                int i182 = length7 + 1;
                byte[] a42 = gy.a(0, bArr4);
                System.arraycopy(a42, 0, bArr8, i182, a42.length);
                i3 = i182 + 2;
                if (i2 == 1) {
                }
            }
            str = this.D;
            if (str != null && (this.z & 8) == 8) {
                try {
                    byte[] bytes2 = str.getBytes("GBK");
                    int min2 = Math.min(bytes2.length, 60);
                    bArr8[i3] = (byte) min2;
                    i3++;
                    System.arraycopy(bytes2, 0, bArr8, i3, min2);
                    i4 = i3 + min2;
                } catch (Exception unused) {
                }
                ArrayList<gm> arrayList = this.C;
                int size = arrayList.size();
                if ((this.z & 4) == 4 || size <= 0) {
                    bArr8[i4] = 0;
                    i5 = i4 + 1;
                } else {
                    if (!arrayList.get(0).p) {
                        size--;
                    }
                    bArr8[i4] = (byte) size;
                    i5 = i4 + 1;
                    while (i12 < size) {
                        gm gmVar = arrayList.get(i12);
                        if (gmVar.p) {
                            if (gmVar.k == 1 || gmVar.k == 3 || gmVar.k == 4) {
                                byte b10 = (byte) gmVar.k;
                                if (gmVar.n) {
                                    b10 = (byte) (b10 | 8);
                                }
                                bArr8[i5] = b10;
                                int i20 = i5 + 1;
                                byte[] a5 = gy.a(gmVar.a, bArr4);
                                System.arraycopy(a5, 0, bArr8, i20, a5.length);
                                int length15 = i20 + a5.length;
                                byte[] a6 = gy.a(gmVar.b, bArr4);
                                System.arraycopy(a6, 0, bArr8, length15, a6.length);
                                int length16 = length15 + a6.length;
                                byte[] a7 = gy.a(gmVar.c, bArr4);
                                System.arraycopy(a7, 0, bArr8, length16, a7.length);
                                length4 = length16 + a7.length;
                                byte[] b11 = gy.b(gmVar.d, bArr5);
                                System.arraycopy(b11, 0, bArr8, length4, b11.length);
                                length5 = b11.length;
                            } else {
                                if (gmVar.k == 2) {
                                    byte b12 = (byte) gmVar.k;
                                    if (gmVar.n) {
                                        b12 = (byte) (b12 | 8);
                                    }
                                    bArr8[i5] = b12;
                                    int i21 = i5 + 1;
                                    byte[] a8 = gy.a(gmVar.a, bArr4);
                                    System.arraycopy(a8, 0, bArr8, i21, a8.length);
                                    int length17 = i21 + a8.length;
                                    byte[] a9 = gy.a(gmVar.g, bArr4);
                                    System.arraycopy(a9, 0, bArr8, length17, a9.length);
                                    int length18 = length17 + a9.length;
                                    byte[] a10 = gy.a(gmVar.h, bArr4);
                                    System.arraycopy(a10, 0, bArr8, length18, a10.length);
                                    int length19 = length18 + a10.length;
                                    byte[] a11 = gy.a(gmVar.i, bArr4);
                                    System.arraycopy(a11, 0, bArr8, length19, a11.length);
                                    int length20 = length19 + a11.length;
                                    byte[] b13 = gy.b(gmVar.f, bArr5);
                                    System.arraycopy(b13, 0, bArr8, length20, b13.length);
                                    length4 = length20 + b13.length;
                                    byte[] b14 = gy.b(gmVar.e, bArr5);
                                    System.arraycopy(b14, 0, bArr8, length4, b14.length);
                                    length5 = b14.length;
                                }
                                i13 = gmVar.j;
                                if (i13 <= 127 || i13 < -128) {
                                    i13 = 99;
                                }
                                bArr8[i5] = (byte) i13;
                                int i22 = i5 + 1;
                                byte[] a12 = gy.a(gmVar.l, bArr4);
                                System.arraycopy(a12, 0, bArr8, i22, a12.length);
                                i5 = i22 + a12.length;
                                if (Double.valueOf("5.1").doubleValue() >= 5.0d) {
                                    i12 = (gmVar.k == 3 || gmVar.k == 4) ? 0 : i12 + 1;
                                    int i23 = gmVar.o;
                                    if (i23 > 32767) {
                                        i23 = 32767;
                                    }
                                    byte[] a13 = gy.a(i23 >= 0 ? i23 : 32767, bArr4);
                                    System.arraycopy(a13, 0, bArr8, i5, a13.length);
                                    i5 += a13.length;
                                }
                            }
                            i5 = length4 + length5;
                            i13 = gmVar.j;
                            if (i13 <= 127) {
                            }
                            i13 = 99;
                            bArr8[i5] = (byte) i13;
                            int i222 = i5 + 1;
                            byte[] a122 = gy.a(gmVar.l, bArr4);
                            System.arraycopy(a122, 0, bArr8, i222, a122.length);
                            i5 = i222 + a122.length;
                            if (Double.valueOf("5.1").doubleValue() >= 5.0d) {
                            }
                        }
                    }
                }
                if (this.E.length() != 0) {
                    bArr8[i5] = 0;
                    i6 = i5 + 1;
                } else {
                    bArr8[i5] = 1;
                    int i24 = i5 + 1;
                    try {
                        String[] split = this.E.split(",");
                        byte[] a14 = a(split[0]);
                        System.arraycopy(a14, 0, bArr8, i24, a14.length);
                        int length21 = i24 + a14.length;
                        byte[] bytes3 = split[2].getBytes("GBK");
                        int length22 = bytes3.length;
                        if (length22 > 127) {
                            length22 = 127;
                        }
                        bArr8[length21] = (byte) length22;
                        int i25 = length21 + 1;
                        System.arraycopy(bytes3, 0, bArr8, i25, length22);
                        i24 = i25 + length22;
                        parseInt2 = Integer.parseInt(split[1]);
                    } catch (Throwable th2) {
                        gu.a(th2, "Req", "buildV4Dot216");
                        byte[] a15 = a("00:00:00:00:00:00");
                        System.arraycopy(a15, 0, bArr8, i24, a15.length);
                        int length23 = i24 + a15.length;
                        bArr8[length23] = 0;
                        i24 = length23 + 1;
                        bArr8[i24] = Byte.parseByte("0");
                    }
                    if (parseInt2 <= 127) {
                        if (parseInt2 < -128) {
                        }
                        bArr8[i24] = Byte.parseByte(String.valueOf(parseInt2));
                        i6 = i24 + 1;
                    }
                    parseInt2 = 0;
                    bArr8[i24] = Byte.parseByte(String.valueOf(parseInt2));
                    i6 = i24 + 1;
                }
                ArrayList<ScanResult> arrayList2 = this.F;
                min = Math.min(arrayList2.size(), 25);
                if (min != 0) {
                    bArr8[i6] = 0;
                    length3 = i6 + 1;
                    b = 0;
                } else {
                    bArr8[i6] = (byte) min;
                    int i26 = i6 + 1;
                    boolean z = gy.c() >= 17;
                    long b15 = z ? gy.b() / 1000 : 0L;
                    int i27 = 0;
                    while (i27 < min) {
                        ScanResult scanResult = arrayList2.get(i27);
                        byte[] a16 = a(scanResult.BSSID);
                        System.arraycopy(a16, b2, bArr8, i26, a16.length);
                        int length24 = i26 + a16.length;
                        try {
                            byte[] bytes4 = scanResult.SSID.getBytes("GBK");
                            bArr8[length24] = (byte) bytes4.length;
                            length24++;
                            System.arraycopy(bytes4, b2, bArr8, length24, bytes4.length);
                            i7 = length24 + bytes4.length;
                        } catch (Exception unused2) {
                            bArr8[length24] = b2;
                            i7 = length24 + i14;
                        }
                        int i28 = scanResult.level;
                        if (i28 > 127) {
                            i28 = 0;
                        } else if (i28 < -128) {
                            i28 = 0;
                        }
                        bArr8[i7] = Byte.parseByte(String.valueOf(i28));
                        int i29 = i7 + i14;
                        int i30 = (!z || (i30 = (int) (b15 - ((scanResult.timestamp / 1000000) + 1))) < 0) ? 0 : 0;
                        if (i30 > 65535) {
                            i30 = 65535;
                        }
                        byte[] a17 = gy.a(i30, bArr4);
                        System.arraycopy(a17, 0, bArr8, i29, a17.length);
                        int length25 = i29 + a17.length;
                        byte[] a18 = gy.a(scanResult.frequency, bArr4);
                        System.arraycopy(a18, 0, bArr8, length25, a18.length);
                        i26 = length25 + a18.length;
                        i27++;
                        i14 = 1;
                        b2 = 0;
                    }
                    b = 0;
                    byte[] a19 = gy.a(Integer.parseInt(this.G), bArr4);
                    System.arraycopy(a19, 0, bArr8, i26, a19.length);
                    length3 = i26 + a19.length;
                }
                bArr8[length3] = b;
                int i31 = length3 + 1;
                bytes = this.H.getBytes("GBK");
                if (bytes.length > 127) {
                    bytes = null;
                }
                if (bytes == null) {
                    bArr8[i31] = (byte) bytes.length;
                    int i32 = i31 + 1;
                    System.arraycopy(bytes, 0, bArr8, i32, bytes.length);
                    i8 = i32 + bytes.length;
                    bArr = new byte[]{0, 0};
                    isEmpty = TextUtils.isEmpty(this.K);
                    if (!isEmpty) {
                    }
                    System.arraycopy(bArr, 0, bArr8, i8, 2);
                    i10 = i8 + 2;
                    if (!isEmpty) {
                    }
                    i9 = 2;
                    System.arraycopy(gy.a(0, bArr4), 0, bArr8, i10, i9);
                    int i33 = i10 + i9;
                    byte[] bArr9 = new byte[i9];
                    // fill-array-data instruction
                    bArr9[0] = 0;
                    bArr9[1] = 0;
                    System.arraycopy(bArr9, 0, bArr8, i33, i9);
                    int i34 = i33 + i9;
                    bArr2 = this.I;
                    if (bArr2 == null) {
                    }
                    byte[] a20 = gy.a(i11, bArr3);
                    System.arraycopy(a20, 0, bArr8, i34, a20.length);
                    int length26 = i34 + a20.length;
                    if (i11 > 0) {
                    }
                    if (Double.valueOf("5.1").doubleValue() >= 5.0d) {
                    }
                    byte[] bArr10 = new byte[length26];
                    System.arraycopy(bArr8, 0, bArr10, 0, length26);
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr10);
                    byte[] a21 = gy.a(crc32.getValue());
                    byte[] bArr11 = new byte[a21.length + length26];
                    System.arraycopy(bArr10, 0, bArr11, 0, length26);
                    System.arraycopy(a21, 0, bArr11, length26, a21.length);
                    return bArr11;
                }
                bArr8[i31] = 0;
                int i35 = 1;
                i8 = i31 + i35;
                bArr = new byte[]{0, 0};
                try {
                    isEmpty = TextUtils.isEmpty(this.K);
                    if (!isEmpty) {
                        bArr = gy.a(this.K.length(), bArr4);
                    }
                    System.arraycopy(bArr, 0, bArr8, i8, 2);
                    i10 = i8 + 2;
                    if (!isEmpty) {
                        try {
                            byte[] bytes5 = this.K.getBytes("GBK");
                            System.arraycopy(bytes5, 0, bArr8, i10, bytes5.length);
                            i10 += bytes5.length;
                        } catch (Throwable unused3) {
                        }
                    }
                    i9 = 2;
                } catch (Throwable unused4) {
                    i9 = 2;
                    i10 = i8 + 2;
                }
                try {
                    System.arraycopy(gy.a(0, bArr4), 0, bArr8, i10, i9);
                } catch (Throwable unused5) {
                }
                int i332 = i10 + i9;
                byte[] bArr92 = new byte[i9];
                // fill-array-data instruction
                bArr92[0] = 0;
                bArr92[1] = 0;
                try {
                    System.arraycopy(bArr92, 0, bArr8, i332, i9);
                } catch (Throwable unused6) {
                }
                int i342 = i332 + i9;
                bArr2 = this.I;
                if (bArr2 == null) {
                    i11 = bArr2.length;
                    bArr3 = null;
                } else {
                    bArr3 = null;
                    i11 = 0;
                }
                byte[] a202 = gy.a(i11, bArr3);
                System.arraycopy(a202, 0, bArr8, i342, a202.length);
                int length262 = i342 + a202.length;
                if (i11 > 0) {
                    byte[] bArr12 = this.I;
                    System.arraycopy(bArr12, 0, bArr8, length262, bArr12.length);
                    length262 += this.I.length;
                }
                if (Double.valueOf("5.1").doubleValue() >= 5.0d) {
                    bArr8[length262] = 0;
                    length262 = a(this.N, bArr8, length262 + 1);
                }
                byte[] bArr102 = new byte[length262];
                System.arraycopy(bArr8, 0, bArr102, 0, length262);
                CRC32 crc322 = new CRC32();
                crc322.update(bArr102);
                byte[] a212 = gy.a(crc322.getValue());
                byte[] bArr112 = new byte[a212.length + length262];
                System.arraycopy(bArr102, 0, bArr112, 0, length262);
                System.arraycopy(a212, 0, bArr112, length262, a212.length);
                return bArr112;
            }
            bArr8[i3] = 0;
            i4 = i3 + 1;
            ArrayList<gm> arrayList3 = this.C;
            int size2 = arrayList3.size();
            if ((this.z & 4) == 4) {
            }
            bArr8[i4] = 0;
            i5 = i4 + 1;
            if (this.E.length() != 0) {
            }
            ArrayList<ScanResult> arrayList22 = this.F;
            min = Math.min(arrayList22.size(), 25);
            if (min != 0) {
            }
            bArr8[length3] = b;
            int i312 = length3 + 1;
            bytes = this.H.getBytes("GBK");
            if (bytes.length > 127) {
            }
            if (bytes == null) {
            }
        } else {
            byte[] a22 = a(this.t);
            bArr8[a2] = (byte) a22.length;
            int i36 = a2 + 1;
            System.arraycopy(a22, 0, bArr8, i36, a22.length);
            i = i36 + a22.length;
            int a32 = a(this.x, bArr8, a(L, bArr8, a(J, bArr8, a(this.w, bArr8, a(this.v, bArr8, i)))));
            bArr8[a32] = Byte.parseByte(this.y);
            int i152 = a32 + 1;
            bArr8[i152] = Byte.parseByte(this.j);
            int i162 = i152 + 1;
            int i172 = this.z;
            i2 = i172 & 3;
            bArr8[i162] = (byte) i172;
            i3 = i162 + 1;
            if (i2 != 1) {
            }
            byte[] b32 = gy.b(b("mcc"));
            System.arraycopy(b32, 0, bArr8, i3, b32.length);
            int length72 = i3 + b32.length;
            if (i2 != 1) {
            }
            length72 = length + length2;
            parseInt = Integer.parseInt(b("signal"));
            if (parseInt <= 127) {
            }
            parseInt = 0;
            bArr8[length72] = (byte) parseInt;
            int i1822 = length72 + 1;
            byte[] a422 = gy.a(0, bArr4);
            System.arraycopy(a422, 0, bArr8, i1822, a422.length);
            i3 = i1822 + 2;
            if (i2 == 1) {
            }
            str = this.D;
            if (str != null) {
                byte[] bytes22 = str.getBytes("GBK");
                int min22 = Math.min(bytes22.length, 60);
                bArr8[i3] = (byte) min22;
                i3++;
                System.arraycopy(bytes22, 0, bArr8, i3, min22);
                i4 = i3 + min22;
                ArrayList<gm> arrayList32 = this.C;
                int size22 = arrayList32.size();
                if ((this.z & 4) == 4) {
                }
                bArr8[i4] = 0;
                i5 = i4 + 1;
                if (this.E.length() != 0) {
                }
                ArrayList<ScanResult> arrayList222 = this.F;
                min = Math.min(arrayList222.size(), 25);
                if (min != 0) {
                }
                bArr8[length3] = b;
                int i3122 = length3 + 1;
                bytes = this.H.getBytes("GBK");
                if (bytes.length > 127) {
                }
                if (bytes == null) {
                }
            }
            bArr8[i3] = 0;
            i4 = i3 + 1;
            ArrayList<gm> arrayList322 = this.C;
            int size222 = arrayList322.size();
            if ((this.z & 4) == 4) {
            }
            bArr8[i4] = 0;
            i5 = i4 + 1;
            if (this.E.length() != 0) {
            }
            ArrayList<ScanResult> arrayList2222 = this.F;
            min = Math.min(arrayList2222.size(), 25);
            if (min != 0) {
            }
            bArr8[length3] = b;
            int i31222 = length3 + 1;
            bytes = this.H.getBytes("GBK");
            if (bytes.length > 127) {
            }
            if (bytes == null) {
            }
        }
    }
}
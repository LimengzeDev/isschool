package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.amap.api.col.s.da;
import com.amap.api.col.s.dd;
import com.amap.api.maps2d.AMapException;
import com.example.is.BuildConfig;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AuthConfigManager.java */
public final class bj {
    private static volatile boolean C = false;
    public static int a = -1;
    public static String b = "";
    public static Context c = null;
    private static String k = "6";
    private static String l = "4";
    private static String m = "9";
    private static String n = "8";
    private static volatile boolean o = true;
    private static Vector<e> p = new Vector<>();
    private static Map<String, Integer> q = new HashMap();
    private static String r = null;
    private static long s = 0;
    public static volatile boolean d = false;
    private static volatile ConcurrentHashMap<String, Long> t = new ConcurrentHashMap<>(8);
    private static volatile ConcurrentHashMap<String, Long> u = new ConcurrentHashMap<>(8);
    private static volatile ConcurrentHashMap<String, d> v = new ConcurrentHashMap<>(8);
    private static boolean w = false;
    public static int e = 5000;
    public static boolean f = true;
    public static boolean g = false;
    private static int x = 3;
    public static boolean h = true;
    public static boolean i = false;
    private static int y = 3;
    public static boolean j = false;
    private static ConcurrentHashMap<String, Boolean> z = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ArrayList<da.a> B = new ArrayList<>();
    private static Queue<da.c> D = new LinkedList();

    /* compiled from: AuthConfigManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        void a(b bVar);
    }

    /* compiled from: AuthConfigManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class f {
        public static boolean a = true;
        public static boolean b = false;
        public static boolean c = true;
        public static int d = 0;
        public static boolean e = false;
        public static int f;
    }

    /* compiled from: AuthConfigManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class b {
        @Deprecated
        public JSONObject a;
        @Deprecated
        public JSONObject b;
        public String c;
        public int d = -1;
        public long e = 0;
        public JSONObject f;
        public a g;
        public C0045b h;
        private boolean i;

        /* compiled from: AuthConfigManager.java */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        public static class a {
            public boolean a;
            public boolean b;
            public JSONObject c;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.col.s.bj$b$b  reason: collision with other inner class name */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        public static class C0045b {
            public boolean a;
        }
    }

    public static boolean a(String str, boolean z2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z2;
            }
            String[] split = URLDecoder.decode(str).split("/");
            return split[split.length - 1].charAt(4) % 2 == 1;
        } catch (Throwable unused) {
            return z2;
        }
    }

    public static b a(Context context, bt btVar, String str, String str2, String str3, String str4) {
        return b(context, btVar, str, str2, str3, str4);
    }

    public static void a(Context context) {
        if (context != null) {
            c = context.getApplicationContext();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static b b(Context context, bt btVar, String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        String str8;
        b bVar;
        String str9;
        String str10;
        String str11;
        de deVar;
        byte[] bArr;
        String str12;
        String str13;
        boolean isEmpty;
        List<String> list;
        b bVar2 = new b();
        bVar2.f = new JSONObject();
        if (context != null) {
            c = context.getApplicationContext();
        }
        d();
        String str14 = null;
        try {
            a(btVar);
            new cx();
            isEmpty = TextUtils.isEmpty(str);
            if (isEmpty) {
                str11 = str;
            } else {
                try {
                    StringBuilder sb = new StringBuilder();
                    str5 = str;
                    try {
                        sb.append(str5);
                        sb.append(";15K;16H;17I;17S;183");
                        str11 = sb.toString();
                    } catch (bh e2) {
                        e = e2;
                        str6 = "infocode";
                        str7 = com.alipay.sdk.util.l.c;
                        str8 = "ver";
                        bVar = bVar2;
                        str9 = "at";
                        str10 = "lc";
                        try {
                            throw e;
                        } catch (bh e3) {
                            e = e3;
                            str11 = str5;
                            deVar = null;
                            bArr = null;
                            bVar.c = e.a();
                            a(context, btVar, e.a());
                            cj.a(btVar, "/v3/iasdkauth", e);
                            String str15 = str11;
                            if (bArr == null) {
                            }
                        } catch (IllegalBlockSizeException e4) {
                            e = e4;
                            str11 = str5;
                            deVar = null;
                            bArr = null;
                            a(context, btVar, e);
                            String str152 = str11;
                            if (bArr == null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            str11 = str5;
                            deVar = null;
                            bArr = null;
                            cj.c(th, str9, str10);
                            a(context, btVar, th);
                            String str1522 = str11;
                            if (bArr == null) {
                            }
                        }
                    } catch (Throwable unused) {
                        str11 = str5;
                        str6 = "infocode";
                        str7 = com.alipay.sdk.util.l.c;
                        str8 = "ver";
                        bVar = bVar2;
                        str9 = "at";
                        str10 = "lc";
                        try {
                            throw new bh(AMapException.ERROR_UNKNOWN);
                        } catch (bh e5) {
                            e = e5;
                            deVar = null;
                            bArr = null;
                            bVar.c = e.a();
                            a(context, btVar, e.a());
                            cj.a(btVar, "/v3/iasdkauth", e);
                            String str15222 = str11;
                            if (bArr == null) {
                            }
                        } catch (IllegalBlockSizeException e6) {
                            e = e6;
                            deVar = null;
                            bArr = null;
                            a(context, btVar, e);
                            String str152222 = str11;
                            if (bArr == null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            deVar = null;
                            bArr = null;
                            cj.c(th, str9, str10);
                            a(context, btVar, th);
                            String str1522222 = str11;
                            if (bArr == null) {
                            }
                        }
                    }
                } catch (bh e7) {
                    e = e7;
                    str5 = str;
                } catch (Throwable unused2) {
                    str5 = str;
                }
            }
            try {
                d(context);
                str7 = com.alipay.sdk.util.l.c;
                bVar = bVar2;
                str8 = "ver";
                str9 = "at";
                str6 = "infocode";
                str10 = "lc";
                try {
                    deVar = cx.a(new c(context, btVar, str11, str2, str3, str4));
                } catch (bh e8) {
                    e = e8;
                    str5 = str11;
                    throw e;
                } catch (Throwable unused3) {
                    throw new bh(AMapException.ERROR_UNKNOWN);
                }
            } catch (bh e9) {
                e = e9;
                str6 = "infocode";
                str7 = com.alipay.sdk.util.l.c;
                str8 = "ver";
                bVar = bVar2;
                str9 = "at";
                str10 = "lc";
            } catch (Throwable unused4) {
                str6 = "infocode";
                str7 = com.alipay.sdk.util.l.c;
                str8 = "ver";
                bVar = bVar2;
                str9 = "at";
                str10 = "lc";
                throw new bh(AMapException.ERROR_UNKNOWN);
            }
        } catch (bh e10) {
            e = e10;
            str5 = str;
            str6 = "infocode";
            str7 = com.alipay.sdk.util.l.c;
            str8 = "ver";
            bVar = bVar2;
            str9 = "at";
            str10 = "lc";
        } catch (IllegalBlockSizeException e11) {
            e = e11;
            str5 = str;
            str6 = "infocode";
            str7 = com.alipay.sdk.util.l.c;
            str8 = "ver";
            bVar = bVar2;
            str9 = "at";
            str10 = "lc";
        } catch (Throwable th3) {
            th = th3;
            str5 = str;
            str6 = "infocode";
            str7 = com.alipay.sdk.util.l.c;
            str8 = "ver";
            bVar = bVar2;
            str9 = "at";
            str10 = "lc";
        }
        if (isEmpty) {
            return bVar;
        }
        if (deVar != null) {
            try {
                bArr = deVar.a;
                try {
                    Map<String, List<String>> map = deVar.b;
                    if (map != null && map.containsKey("lct") && (list = map.get("lct")) != null && list.size() > 0) {
                        String str16 = list.get(0);
                        if (!TextUtils.isEmpty(str16)) {
                            bVar.e = Long.valueOf(str16).longValue();
                            if (btVar != null && bVar.e != 0) {
                                String b2 = btVar.b();
                                if (!TextUtils.isEmpty(b2)) {
                                    b(b2, bVar.e);
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        cj.c(th4, str9, "lct");
                    } catch (bh e12) {
                        e = e12;
                        bVar.c = e.a();
                        a(context, btVar, e.a());
                        cj.a(btVar, "/v3/iasdkauth", e);
                        String str15222222 = str11;
                        if (bArr == null) {
                        }
                    } catch (IllegalBlockSizeException e13) {
                        e = e13;
                        a(context, btVar, e);
                        String str152222222 = str11;
                        if (bArr == null) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        cj.c(th, str9, str10);
                        a(context, btVar, th);
                        String str1522222222 = str11;
                        if (bArr == null) {
                        }
                    }
                }
            } catch (bh e14) {
                e = e14;
                bArr = null;
                bVar.c = e.a();
                a(context, btVar, e.a());
                cj.a(btVar, "/v3/iasdkauth", e);
                String str15222222222 = str11;
                if (bArr == null) {
                }
            } catch (IllegalBlockSizeException e15) {
                e = e15;
                bArr = null;
                a(context, btVar, e);
                String str152222222222 = str11;
                if (bArr == null) {
                }
            } catch (Throwable th6) {
                th = th6;
                bArr = null;
                cj.c(th, str9, str10);
                a(context, btVar, th);
                String str1522222222222 = str11;
                if (bArr == null) {
                }
            }
        } else {
            bArr = null;
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[bArr.length - 16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, bu.c("EQUVT"));
        Cipher cipher = Cipher.getInstance(bu.c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
        cipher.init(2, secretKeySpec, new IvParameterSpec(bu.c()));
        str14 = bu.a(cipher.doFinal(bArr3));
        String str15222222222222 = str11;
        if (bArr == null) {
            return bVar;
        }
        if (TextUtils.isEmpty(str14)) {
            str14 = bu.a(bArr);
        }
        String str17 = str14;
        if (TextUtils.isEmpty(str17)) {
            a(context, btVar, "result is null");
        }
        try {
            JSONObject jSONObject = new JSONObject(str17);
            if (jSONObject.has("status")) {
                int i2 = jSONObject.getInt("status");
                if (i2 == 1) {
                    a = 1;
                } else if (i2 == 0) {
                    if (deVar != null) {
                        str12 = deVar.c;
                        str13 = deVar.d;
                    } else {
                        str12 = "authcsid";
                        str13 = "authgsid";
                    }
                    bu.a(context, str12, str13, jSONObject);
                    a = 0;
                    if (jSONObject.has("info")) {
                        b = jSONObject.getString("info");
                    }
                    String str18 = str6;
                    cj.a(btVar, "/v3/iasdkauth", b, str13, str12, jSONObject.has(str18) ? jSONObject.getString(str18) : "");
                    if (a == 0) {
                        bVar.c = b;
                        return bVar;
                    }
                }
                String str19 = str8;
                if (jSONObject.has(str19)) {
                    bVar.d = jSONObject.getInt(str19);
                }
                String str20 = str7;
                if (bu.a(jSONObject, str20)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str20);
                    a(context, btVar, str15222222222222, bVar, jSONObject2);
                    try {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("15K");
                        boolean a2 = a(jSONObject3.optString("isTargetAble"), false);
                        if (!a(jSONObject3.optString("able"), false)) {
                            bo.a();
                            bo.b(context);
                        } else {
                            bo.a().a(context, a2);
                        }
                    } catch (Throwable unused5) {
                    }
                }
            }
        } catch (Throwable th7) {
            cg.a(th7, str9, str10);
        }
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(Context context, bt btVar, String str, b bVar, JSONObject jSONObject) throws JSONException {
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject2;
        boolean a2;
        Context context2;
        JSONObject jSONObject3;
        String[] strArr;
        b.a aVar = new b.a();
        aVar.a = false;
        aVar.b = false;
        bVar.g = aVar;
        try {
            String[] split = str.split(com.alipay.sdk.util.i.b);
            if (split != null && split.length > 0) {
                int length = split.length;
                int i2 = 0;
                while (i2 < length) {
                    String str5 = split[i2];
                    if (jSONObject.has(str5)) {
                        strArr = split;
                        bVar.f.putOpt(str5, jSONObject.get(str5));
                    } else {
                        strArr = split;
                    }
                    i2++;
                    split = strArr;
                }
            }
        } catch (Throwable th) {
            cg.a(th, "at", "co");
        }
        if (bu.a(jSONObject, "16H")) {
            try {
                bVar.i = a(jSONObject.getJSONObject("16H").optString("able"), false);
            } catch (Throwable th2) {
                cg.a(th2, "AuthConfigManager", "load 16H");
            }
        }
        if (bu.a(jSONObject, "11K")) {
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("11K");
                aVar.a = a(jSONObject4.getString("able"), false);
                if (jSONObject4.has("off")) {
                    aVar.c = jSONObject4.getJSONObject("off");
                }
            } catch (Throwable th3) {
                cg.a(th3, "AuthConfigManager", "load 11K");
            }
        }
        if (bu.a(jSONObject, "145")) {
            try {
                bVar.a = jSONObject.getJSONObject("145");
            } catch (Throwable th4) {
                cg.a(th4, "AuthConfigManager", "load 145");
            }
        }
        if (bu.a(jSONObject, "14D")) {
            try {
                bVar.b = jSONObject.getJSONObject("14D");
            } catch (Throwable th5) {
                cg.a(th5, "AuthConfigManager", "load 14D");
            }
        }
        if (bu.a(jSONObject, "151")) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("151");
                b.C0045b c0045b = new b.C0045b();
                if (jSONObject5 != null) {
                    c0045b.a = a(jSONObject5.optString("able"), false);
                }
                bVar.h = c0045b;
            } catch (Throwable th6) {
                cg.a(th6, "AuthConfigManager", "load 151");
            }
        }
        if (bu.a(jSONObject, "17S")) {
            try {
                jSONObject2 = jSONObject.getJSONObject("17S");
                if (jSONObject2 != null && (a2 = a(jSONObject2.optString("able"), false)) != o) {
                    o = a2;
                    if (context != null) {
                        SharedPreferences.Editor a3 = cm.a(context, "open_common");
                        cm.a(a3, "a2", a2);
                        cm.a(a3);
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                str2 = "ustv";
            }
            if (jSONObject2 != null) {
                boolean a4 = a(jSONObject2.optString("static_enable"), true);
                boolean a5 = a(jSONObject2.optString("static_ip_direct_enable"), false);
                int optInt = jSONObject2.optInt("static_timeout", 5) * 1000;
                int optInt2 = jSONObject2.optInt("static_retry", 3);
                str2 = "ustv";
                try {
                    boolean a6 = a(jSONObject2.optString("bgp_enable"), true);
                    str3 = "ust";
                    try {
                        boolean a7 = a(jSONObject2.optString("bgp_ip_direct_enable"), false);
                        str4 = "umv";
                        try {
                            int optInt3 = jSONObject2.optInt("bgp_retry", 3);
                            boolean a8 = a(jSONObject2.optString("perf_data_upload_enable"), false);
                            if (a4 != f || a5 != g || optInt != e || optInt2 != x || a6 != h || a7 != i || optInt3 != y || a8 != j) {
                                f = a4;
                                g = a5;
                                e = optInt;
                                x = optInt2;
                                h = a6;
                                i = a7;
                                y = optInt3;
                                j = a8;
                                if (context != null) {
                                    SharedPreferences.Editor a9 = cm.a(context, "open_common");
                                    cm.a(a9, "a13", a4);
                                    cm.a(a9, "a6", a6);
                                    cm.a(a9, "a7", a5);
                                    cm.a(a9, "a8", optInt);
                                    cm.a(a9, "a9", optInt2);
                                    cm.a(a9, "a10", a7);
                                    cm.a(a9, "a11", optInt3);
                                    cm.a(a9, "a12", a8);
                                    cm.a(a9);
                                }
                            }
                            da.a();
                            da.a();
                            da.a();
                            da.a();
                            da.a();
                        } catch (Throwable th8) {
                            th = th8;
                            cg.a(th, "AuthConfigManager", "load 17S");
                            if (bu.a(jSONObject, "15K")) {
                            }
                            context2 = context;
                            if (bu.a(jSONObject, "183")) {
                            }
                            if (bu.a(jSONObject, "17I")) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str4 = "umv";
                        cg.a(th, "AuthConfigManager", "load 17S");
                        if (bu.a(jSONObject, "15K")) {
                        }
                        context2 = context;
                        if (bu.a(jSONObject, "183")) {
                        }
                        if (bu.a(jSONObject, "17I")) {
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    str3 = "ust";
                    str4 = "umv";
                    cg.a(th, "AuthConfigManager", "load 17S");
                    if (bu.a(jSONObject, "15K")) {
                    }
                    context2 = context;
                    if (bu.a(jSONObject, "183")) {
                    }
                    if (bu.a(jSONObject, "17I")) {
                    }
                }
                if (bu.a(jSONObject, "15K")) {
                    try {
                        jSONObject3 = jSONObject.getJSONObject("15K");
                    } catch (Throwable th11) {
                        context2 = context;
                        cg.a(th11, "AuthConfigManager", "load 15K");
                    }
                    if (jSONObject3 != null) {
                        boolean a10 = a(jSONObject3.optString("ucf"), f.a);
                        boolean a11 = a(jSONObject3.optString("fsv2"), f.b);
                        boolean a12 = a(jSONObject3.optString("usc"), f.c);
                        String str6 = str4;
                        int optInt4 = jSONObject3.optInt(str6, f.d);
                        String str7 = str3;
                        boolean a13 = a(jSONObject3.optString(str7), f.e);
                        String str8 = str2;
                        int optInt5 = jSONObject3.optInt(str8, f.f);
                        if (a10 != f.a || a11 != f.b || a12 != f.c || optInt4 != f.d || a13 != f.e || optInt5 != f.d) {
                            f.a = a10;
                            f.b = a11;
                            f.c = a12;
                            f.d = optInt4;
                            f.e = a13;
                            f.f = optInt5;
                            context2 = context;
                            try {
                                SharedPreferences.Editor a14 = cm.a(context2, "open_common");
                                cm.a(a14, "ucf", f.a);
                                cm.a(a14, "fsv2", f.b);
                                cm.a(a14, "usc", f.c);
                                cm.a(a14, str6, f.d);
                                cm.a(a14, str7, f.e);
                                cm.a(a14, str8, f.f);
                                cm.a(a14);
                            } catch (Throwable unused) {
                            }
                            if (bu.a(jSONObject, "183")) {
                                try {
                                    cz.a(btVar, jSONObject.getJSONObject("183"));
                                } catch (Throwable th12) {
                                    cg.a(th12, "AuthConfigManager", "load 183");
                                }
                            }
                            if (bu.a(jSONObject, "17I")) {
                                return;
                            }
                            try {
                                JSONObject jSONObject6 = jSONObject.getJSONObject("17I");
                                boolean a15 = a(jSONObject6.optString("na"), false);
                                boolean a16 = a(jSONObject6.optString("aa"), false);
                                cd.d = a15;
                                cd.e = a16;
                                SharedPreferences.Editor a17 = cm.a(context2, "open_common");
                                cm.a(a17, "a4", a15);
                                cm.a(a17, "a5", a16);
                                cm.a(a17);
                                return;
                            } catch (Throwable th13) {
                                cg.a(th13, "AuthConfigManager", "load 17I");
                                return;
                            }
                        }
                    }
                }
                context2 = context;
                if (bu.a(jSONObject, "183")) {
                }
                if (bu.a(jSONObject, "17I")) {
                }
            }
        }
        str2 = "ustv";
        str3 = "ust";
        str4 = "umv";
        if (bu.a(jSONObject, "15K")) {
        }
        context2 = context;
        if (bu.a(jSONObject, "183")) {
        }
        if (bu.a(jSONObject, "17I")) {
        }
    }

    private static void a(Context context, bt btVar, Throwable th) {
        a(context, btVar, th.getMessage());
    }

    public static void a(String str, boolean z2, boolean z3, boolean z4) {
        if (TextUtils.isEmpty(str) || c == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put("downLevel", String.valueOf(z2));
        hashMap.put("ant", bm.n(c) == 0 ? "0" : "1");
        if (z4) {
            hashMap.put(com.alipay.sdk.packet.e.p, z2 ? m : n);
        } else {
            hashMap.put(com.alipay.sdk.packet.e.p, z2 ? k : l);
        }
        hashMap.put("status", z3 ? "0" : "1");
        String jSONObject = new JSONObject(hashMap).toString();
        if (TextUtils.isEmpty(jSONObject)) {
            return;
        }
        try {
            dj djVar = new dj(c, "core", "2.0", "O002");
            djVar.a(jSONObject);
            dk.a(djVar, c);
        } catch (bh unused) {
        }
    }

    public static void a(da.c cVar) {
        if (cVar == null || c == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("serverip", cVar.c);
        hashMap.put("hostname", cVar.e);
        hashMap.put("path", cVar.d);
        hashMap.put("csid", cVar.a);
        hashMap.put("degrade", String.valueOf(cVar.b.a()));
        hashMap.put("errorcode", String.valueOf(cVar.m));
        hashMap.put("errorsubcode", String.valueOf(cVar.n));
        hashMap.put("connecttime", String.valueOf(cVar.h));
        hashMap.put("writetime", String.valueOf(cVar.i));
        hashMap.put("readtime", String.valueOf(cVar.j));
        hashMap.put("datasize", String.valueOf(cVar.l));
        hashMap.put("totaltime", String.valueOf(cVar.f));
        String jSONObject = new JSONObject(hashMap).toString();
        "--埋点--".concat(String.valueOf(jSONObject));
        da.a();
        if (TextUtils.isEmpty(jSONObject)) {
            return;
        }
        try {
            dj djVar = new dj(c, "core", "2.0", "O008");
            djVar.a(jSONObject);
            dk.a(djVar, c);
        } catch (bh unused) {
        }
    }

    private static void a(Context context, bt btVar, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("amap_sdk_auth_fail", "1");
        hashMap.put("amap_sdk_auth_fail_type", str);
        hashMap.put("amap_sdk_name", btVar.b());
        hashMap.put("amap_sdk_version", btVar.d());
        String jSONObject = new JSONObject(hashMap).toString();
        if (TextUtils.isEmpty(jSONObject)) {
            return;
        }
        try {
            dj djVar = new dj(context, "core", "2.0", "O001");
            djVar.a(jSONObject);
            dk.a(djVar, context);
        } catch (bh unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthConfigManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class c extends cy {
        private String c;
        private Map<String, String> d;
        private String e;
        private String f;
        private String k;

        @Override // com.amap.api.col.s.cy
        protected final String d() {
            return "3.0";
        }

        c(Context context, bt btVar, String str, String str2, String str3, String str4) {
            super(context, btVar);
            this.c = str;
            this.d = null;
            this.e = str2;
            this.f = str3;
            this.k = str4;
            a(dd.c.HTTPS);
            a(dd.a.FIX);
        }

        @Override // com.amap.api.col.s.dd
        public final Map<String, String> f() {
            if (TextUtils.isEmpty(this.k)) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(com.alipay.sdk.cons.c.f, this.k);
            return hashMap;
        }

        @Override // com.amap.api.col.s.dd
        public final String h() {
            return a("https://restsdk.amap.com/v3/iasdkauth", this.e);
        }

        @Override // com.amap.api.col.s.bp, com.amap.api.col.s.dd
        public final String a() {
            return a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.f);
        }

        private static String a(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.amap.api.col.s.dd
        public final String i() {
            if (!TextUtils.isEmpty(this.k)) {
                return this.k;
            }
            return super.i();
        }

        @Override // com.amap.api.col.s.cy
        public final byte[] b() {
            String q = bm.q(this.a);
            if (!TextUtils.isEmpty(q)) {
                q = bq.a(new StringBuilder(q).reverse().toString());
            }
            HashMap hashMap = new HashMap();
            hashMap.put("authkey", TextUtils.isEmpty(this.c) ? "" : this.c);
            hashMap.put("plattype", BuildConfig.DEVICE_TYPE);
            hashMap.put("product", this.b.b());
            hashMap.put("version", this.b.c());
            hashMap.put("output", "json");
            StringBuilder sb = new StringBuilder();
            sb.append(Build.VERSION.SDK_INT);
            hashMap.put("androidversion", sb.toString());
            hashMap.put("deviceId", q);
            hashMap.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map = this.d;
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(this.d);
            }
            hashMap.put("abitype", bu.a(this.a));
            hashMap.put("ext", this.b.e());
            return bu.a(bu.a(hashMap));
        }
    }

    public static boolean a() {
        e a2;
        if (c != null) {
            h();
            if (!b()) {
                return false;
            }
            if (i()) {
                return true;
            }
        }
        return o && (a2 = a(c, "IPV6_CONFIG_NAME", "open_common")) != null && a2.a() < 5;
    }

    private static boolean a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    private static void h() {
        try {
            Context context = c;
            if (context != null) {
                String p2 = bm.p(context);
                if (!TextUtils.isEmpty(r) && !TextUtils.isEmpty(p2) && r.equals(p2) && System.currentTimeMillis() - s < JConstants.MIN) {
                    return;
                }
                if (!TextUtils.isEmpty(p2)) {
                    r = p2;
                }
            } else if (System.currentTimeMillis() - s < 10000) {
                return;
            }
            s = System.currentTimeMillis();
            q.clear();
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    int i2 = 0;
                    for (InterfaceAddress interfaceAddress : networkInterface.getInterfaceAddresses()) {
                        InetAddress address = interfaceAddress.getAddress();
                        if (address instanceof Inet6Address) {
                            if (!a((Inet6Address) address)) {
                                i2 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!a(inet4Address) && !inet4Address.getHostAddress().startsWith(bu.c("FMTkyLjE2OC40My4"))) {
                                i2 |= 1;
                            }
                        }
                    }
                    if (i2 != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            q.put("WIFI", Integer.valueOf(i2));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            q.put("MOBILE", Integer.valueOf(i2));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            cg.a(th, "at", "ipstack");
        }
    }

    private static boolean i() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String p2 = bm.p(context);
        return (TextUtils.isEmpty(p2) || (num = q.get(p2.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    public static boolean b() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String p2 = bm.p(context);
        return (TextUtils.isEmpty(p2) || (num = q.get(p2.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    private static void b(Context context) {
        if (context == null) {
            return;
        }
        o = cm.a(context, "open_common", "a2", true);
    }

    private static void c(Context context) {
        if (context == null) {
            return;
        }
        f = cm.a(context, "open_common", "a13", true);
        h = cm.a(context, "open_common", "a6", true);
        g = cm.a(context, "open_common", "a7", false);
        e = cm.a(context, "open_common", "a8", 5000);
        x = cm.a(context, "open_common", "a9", 3);
        i = cm.a(context, "open_common", "a10", false);
        y = cm.a(context, "open_common", "a11", 3);
        j = cm.a(context, "open_common", "a12", false);
    }

    private static void a(Context context, String str, String str2, e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.a)) {
            return;
        }
        String b2 = eVar.b();
        if (TextUtils.isEmpty(b2) || context == null) {
            return;
        }
        SharedPreferences.Editor a2 = cm.a(context, str2);
        a2.putString(str, b2);
        cm.a(a2);
    }

    /* compiled from: AuthConfigManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class e {
        private String a;
        private String b;
        private AtomicInteger c;

        public e(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = new AtomicInteger(i);
        }

        public final void a(String str) {
            this.b = str;
        }

        public final int a() {
            AtomicInteger atomicInteger = this.c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        public final String b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.a);
                jSONObject.put("f", this.b);
                jSONObject.put("h", this.c.get());
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }

        public static e b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new e(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt("h"));
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static void d() {
        if (d) {
            return;
        }
        try {
            Context context = c;
            if (context == null) {
                return;
            }
            d = true;
            bo.a().a(context);
            b(context);
            c(context);
            f.a = cm.a(context, "open_common", "ucf", f.a);
            f.b = cm.a(context, "open_common", "fsv2", f.b);
            f.c = cm.a(context, "open_common", "usc", f.c);
            f.d = cm.a(context, "open_common", "umv", f.d);
            f.e = cm.a(context, "open_common", "ust", f.e);
            f.f = cm.a(context, "open_common", "ustv", f.f);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AuthConfigManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class d {
        bt a;
        String b;
        a c;

        private d() {
        }

        /* synthetic */ d(byte b) {
            this();
        }
    }

    public static synchronized void a(Context context, bt btVar, String str, a aVar) {
        synchronized (bj.class) {
            if (context == null || btVar == null) {
                return;
            }
            try {
                if (c == null) {
                    c = context.getApplicationContext();
                }
                String b2 = btVar.b();
                if (TextUtils.isEmpty(b2)) {
                    return;
                }
                a(btVar);
                if (v == null) {
                    v = new ConcurrentHashMap<>(8);
                }
                if (u == null) {
                    u = new ConcurrentHashMap<>(8);
                }
                if (t == null) {
                    t = new ConcurrentHashMap<>(8);
                }
                if (!v.containsKey(b2)) {
                    d dVar = new d((byte) 0);
                    dVar.a = btVar;
                    dVar.b = str;
                    dVar.c = aVar;
                    v.put(b2, dVar);
                    t.put(b2, Long.valueOf(cm.b(c, "open_common", b2)));
                    d(c);
                }
            } catch (Throwable th) {
                cg.a(th, "at", "rglc");
            }
        }
    }

    public static synchronized boolean a(String str, long j2) {
        synchronized (bj.class) {
            boolean z2 = false;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (j2 > c(str)) {
                long j3 = 0;
                if (u != null && u.containsKey(str)) {
                    j3 = u.get(str).longValue();
                }
                if (SystemClock.elapsedRealtime() - j3 > 30000) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    public static synchronized void b(String str, boolean z2) {
        synchronized (bj.class) {
            a(str, z2, (String) null, (String) null, (String) null);
        }
    }

    public static synchronized void a(final String str, boolean z2, final String str2, final String str3, final String str4) {
        synchronized (bj.class) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (u == null) {
                    u = new ConcurrentHashMap<>(8);
                }
                u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                if (v == null) {
                    return;
                }
                if (v.containsKey(str)) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (z2) {
                        cz.a(true, str);
                    }
                    eb.a().b(new ec() { // from class: com.amap.api.col.s.bj.1
                        @Override // com.amap.api.col.s.ec
                        public final void a() {
                            d dVar = (d) bj.v.get(str);
                            if (dVar == null) {
                                return;
                            }
                            a aVar = dVar.c;
                            b a2 = bj.a(bj.c, dVar.a, dVar.b, str2, str3, str4);
                            if (a2 == null || aVar == null) {
                                return;
                            }
                            aVar.a(a2);
                        }
                    });
                }
            } catch (Throwable th) {
                cg.a(th, "at", "lca");
            }
        }
    }

    public static synchronized boolean a(String str) {
        synchronized (bj.class) {
            try {
            } finally {
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (v == null) {
                return false;
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            if (v.containsKey(str) && !u.containsKey(str)) {
                u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
            return false;
        }
    }

    public static synchronized void b(String str) {
        synchronized (bj.class) {
            if (u == null) {
                return;
            }
            if (u.containsKey(str)) {
                u.remove(str);
            }
        }
    }

    public static synchronized long c(String str) {
        synchronized (bj.class) {
            try {
                if (t == null) {
                    t = new ConcurrentHashMap<>(8);
                }
                if (t.containsKey(str)) {
                    return t.get(str).longValue();
                }
            } finally {
                return 0L;
            }
            return 0L;
        }
    }

    private static synchronized void b(String str, long j2) {
        synchronized (bj.class) {
            try {
                if (v != null && v.containsKey(str)) {
                    if (t == null) {
                        t = new ConcurrentHashMap<>(8);
                    }
                    t.put(str, Long.valueOf(j2));
                    Context context = c;
                    if (context != null) {
                        SharedPreferences.Editor a2 = cm.a(context, "open_common");
                        cm.a(a2, str, j2);
                        cm.a(a2);
                    }
                }
            } catch (Throwable th) {
                cg.a(th, "at", "ucut");
            }
        }
    }

    private static void a(bt btVar) {
        if (btVar != null) {
            try {
                if (TextUtils.isEmpty(btVar.b())) {
                    return;
                }
                String d2 = btVar.d();
                if (TextUtils.isEmpty(d2)) {
                    d2 = btVar.c();
                }
                if (TextUtils.isEmpty(d2)) {
                    return;
                }
                cd.a(btVar.b(), d2);
            } catch (Throwable unused) {
            }
        }
    }

    private static void d(Context context) {
        try {
            if (w) {
                return;
            }
            cd.d = cm.a(context, "open_common", "a4", true);
            cd.e = cm.a(context, "open_common", "a5", true);
            w = true;
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z2, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            da.a();
            if (f || z2) {
                if ((i || !z2) && !TextUtils.isEmpty(str)) {
                    if (!z2) {
                        if (z.get(str) != null) {
                            return;
                        }
                        z.put(str, Boolean.TRUE);
                        a(b(str, "a14"), "open_common");
                    } else if (A.get(str) != null) {
                    } else {
                        A.put(str, Boolean.TRUE);
                        a(b(str, "a15"), "open_common");
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, String str2) {
        e a2 = a(c, str, str2);
        String a3 = bu.a(System.currentTimeMillis(), "yyyyMMdd");
        if (!a3.equals(a2.b)) {
            a2.a(a3);
            a2.c.set(0);
        }
        a2.c.incrementAndGet();
        a(c, str, str2, a2);
    }

    public static boolean d(String str) {
        e a2;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (f) {
                if (z.get(str) == null) {
                    Context context = c;
                    if (context == null || (a2 = a(context, b(str, "a14"), "open_common")) == null) {
                        return true;
                    }
                    return a2.a() < x;
                }
                return false;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean e(String str) {
        e a2;
        if (!TextUtils.isEmpty(str) && i) {
            if (A.get(str) == null) {
                Context context = c;
                if (context == null || (a2 = a(context, b(str, "a15"), "open_common")) == null) {
                    return true;
                }
                return a2.a() < y;
            }
            return false;
        }
        return false;
    }

    private static String b(String str, String str2) {
        String a2 = bq.a(str.getBytes());
        return str2 + "_" + a2;
    }

    public static void b(da.c cVar) {
        synchronized (B) {
            boolean z2 = false;
            for (int i2 = 0; i2 < B.size(); i2++) {
                da.a aVar = B.get(i2);
                if (cVar.c.equals(aVar.b) && cVar.d.equals(aVar.e) && cVar.m == aVar.f) {
                    if (aVar.f == 1) {
                        aVar.i = ((aVar.j.get() * aVar.i) + cVar.f) / (aVar.j.get() + 1);
                    }
                    aVar.j.getAndIncrement();
                    z2 = true;
                }
            }
            if (!z2) {
                B.add(new da.a(cVar));
            }
            da.a();
        }
    }

    public static da.a e() {
        if (C) {
            return null;
        }
        synchronized (B) {
            if (C) {
                return null;
            }
            Collections.sort(B);
            if (B.size() > 0) {
                da.a clone = B.get(0).clone();
                C = true;
                return clone;
            }
            return null;
        }
    }

    public static void a(boolean z2, da.a aVar) {
        if (!C || aVar == null) {
            return;
        }
        synchronized (B) {
            if (z2) {
                Iterator<da.a> it = B.iterator();
                while (it.hasNext()) {
                    da.a next = it.next();
                    if (next.b.equals(aVar.b) && next.e.equals(aVar.e) && next.f == aVar.f) {
                        if (next.j == aVar.j) {
                            it.remove();
                            da.a();
                        } else {
                            next.j.set(next.j.get() - aVar.j.get());
                            da.a();
                        }
                    }
                }
            }
            C = false;
            Iterator<da.a> it2 = B.iterator();
            da.a();
            while (it2.hasNext()) {
                da.a next2 = it2.next();
                String str = next2.e;
                Objects.toString(next2.j);
                int i2 = next2.f;
                da.a();
            }
            da.a();
        }
    }

    public static void c(da.c cVar) {
        if (cVar != null && j) {
            synchronized (D) {
                D.offer(cVar);
                da.a();
            }
        }
    }

    public static da.c f() {
        synchronized (D) {
            da.c poll = D.poll();
            if (poll != null) {
                return poll;
            }
            return null;
        }
    }

    public static void c() {
        try {
            e a2 = a(c, "IPV6_CONFIG_NAME", "open_common");
            String a3 = bu.a(System.currentTimeMillis(), "yyyyMMdd");
            if (!a3.equals(a2.b)) {
                a2.a(a3);
                a2.c.set(0);
            }
            a2.c.incrementAndGet();
            a(c, "IPV6_CONFIG_NAME", "open_common", a2);
        } catch (Throwable unused) {
        }
    }

    private static synchronized e a(Context context, String str, String str2) {
        e eVar;
        synchronized (bj.class) {
            if (!TextUtils.isEmpty(str)) {
                for (int i2 = 0; i2 < p.size(); i2++) {
                    eVar = p.get(i2);
                    if (eVar != null && str.equals(eVar.a)) {
                        break;
                    }
                }
            }
            eVar = null;
            if (eVar != null) {
                return eVar;
            }
            if (context == null) {
                return null;
            }
            e b2 = e.b(cm.b(context, str2, str, ""));
            String a2 = bu.a(System.currentTimeMillis(), "yyyyMMdd");
            if (b2 == null) {
                b2 = new e(str, a2, 0);
            }
            if (!a2.equals(b2.b)) {
                b2.a(a2);
                b2.c.set(0);
            }
            p.add(b2);
            return b2;
        }
    }
}
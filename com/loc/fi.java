package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.heytap.mcssdk.constant.Constants;
import com.loc.m;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AuthUtil.java */
public final class fi {
    private static volatile boolean h = false;
    private static boolean i = true;
    private static int j = 1000;
    private static int k = 200;
    private static boolean l = false;
    private static int m = 20;
    private static int n = 0;
    private static volatile int o = 0;
    private static boolean p = true;
    private static boolean q = false;
    private static int r = -1;
    private static long s;
    private static ArrayList<String> t = new ArrayList<>();
    private static ArrayList<String> u = new ArrayList<>();
    private static volatile boolean v = false;
    private static boolean w = true;
    private static long x = 300000;
    private static boolean y = false;
    private static double z = 0.618d;
    private static boolean A = true;
    private static int B = 80;
    static long a = Constants.MILLS_OF_HOUR;
    private static boolean C = false;
    private static boolean D = true;
    private static boolean E = false;
    public static volatile long b = 0;
    static boolean c = true;
    private static boolean F = true;
    private static long G = -1;
    private static boolean H = true;
    private static int I = 1;
    private static boolean J = false;
    private static int K = 5;
    private static boolean L = false;
    private static String M = "CMjAzLjEwNy4xLjEvMTU0MDgxL2Q";
    private static long N = 0;
    public static boolean d = false;
    public static boolean e = false;
    public static int f = CacheDataSink.DEFAULT_BUFFER_SIZE;
    public static int g = 10800000;

    public static void a(final Context context) {
        if (h) {
            return;
        }
        h = true;
        m.a(context, fj.c(), fj.d(), new m.a() { // from class: com.loc.fi.1
            @Override // com.loc.m.a
            public final void a(m.b bVar) {
                fi.a(context, bVar);
            }
        });
    }

    private static void a(Context context, JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("13S");
            if (optJSONObject != null) {
                long optInt = optJSONObject.optInt("at", 123) * 60 * 1000;
                a = optInt;
                fp.a(editor, "13S_at", optInt);
                d(optJSONObject, editor);
                try {
                    boolean a2 = m.a(optJSONObject.optString("nla"), true);
                    D = a2;
                    fp.a(editor, "13S_nla", a2);
                } catch (Throwable unused) {
                }
                try {
                    boolean a3 = m.a(optJSONObject.optString("asw"), true);
                    F = a3;
                    fp.a(editor, "asw", a3);
                } catch (Throwable unused2) {
                }
                try {
                    JSONArray optJSONArray = optJSONObject.optJSONArray("mlpl");
                    if (optJSONArray == null || optJSONArray.length() <= 0 || context == null) {
                        E = false;
                        fp.a(editor, "13S_mlpl");
                        return;
                    }
                    fp.a(editor, "13S_mlpl", x.b(optJSONArray.toString()));
                    E = a(context, optJSONArray);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable th) {
            fj.a(th, "AuthUtil", "loadConfigAbleStatus");
        }
    }

    private static void a(m.b bVar, SharedPreferences.Editor editor) {
        try {
            m.b.a aVar = bVar.g;
            if (aVar != null) {
                boolean z2 = aVar.a;
                i = z2;
                fp.a(editor, "exception", z2);
                JSONObject jSONObject = aVar.c;
                if (jSONObject != null) {
                    j = jSONObject.optInt("fn", j);
                    int optInt = jSONObject.optInt("mpn", k);
                    k = optInt;
                    if (optInt > 500) {
                        k = 500;
                    }
                    if (k < 30) {
                        k = 30;
                    }
                    l = m.a(jSONObject.optString("igu"), false);
                    m = jSONObject.optInt("ms", m);
                    o = jSONObject.optInt("rot", 0);
                    n = jSONObject.optInt("pms", 0);
                }
                bq.a(j, l, m, n);
                bs.a(l, n);
                fp.a(editor, "fn", j);
                fp.a(editor, "mpn", k);
                fp.a(editor, "igu", l);
                fp.a(editor, "ms", m);
                fp.a(editor, "rot", o);
                fp.a(editor, "pms", n);
            }
        } catch (Throwable th) {
            fj.a(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }

    private static void a(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("11G");
            if (optJSONObject != null) {
                boolean a2 = m.a(optJSONObject.optString("able"), true);
                w = a2;
                if (a2) {
                    x = optJSONObject.optInt("c", 300) * 1000;
                }
                y = m.a(optJSONObject.optString("fa"), false);
                z = Math.min(1.0d, Math.max(0.2d, optJSONObject.optDouble("ms", 0.618d)));
                fp.a(editor, "ca", w);
                fp.a(editor, "ct", x);
                fp.a(editor, "11G_fa", y);
                fp.a(editor, "11G_ms", String.valueOf(z));
            }
        } catch (Throwable th) {
            fj.a(th, "AuthUtil", "loadConfigDataCacheAble");
        }
    }

    public static boolean a() {
        return i;
    }

    public static boolean a(long j2) {
        if (w) {
            long a2 = fq.a() - j2;
            long j3 = x;
            return j3 < 0 || a2 < j3;
        }
        return false;
    }

    static boolean a(Context context, m.b bVar) {
        SharedPreferences.Editor editor;
        try {
            editor = fp.a(context, "pref");
        } catch (Throwable unused) {
            editor = null;
        }
        try {
            a(bVar, editor);
            c(context);
            JSONObject jSONObject = bVar.f;
            if (jSONObject == null) {
                if (editor != null) {
                    try {
                        fp.a(editor);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            }
            a(context, jSONObject, editor);
            a(jSONObject, editor);
            c(jSONObject, editor);
            e(jSONObject, editor);
            g(jSONObject, editor);
            f(jSONObject, editor);
            h(jSONObject, editor);
            b(jSONObject, editor);
            if (editor != null) {
                try {
                    fp.a(editor);
                } catch (Throwable unused3) {
                }
            }
            return true;
        } catch (Throwable unused4) {
            if (editor != null) {
                try {
                    fp.a(editor);
                    return false;
                } catch (Throwable unused5) {
                    return false;
                }
            }
            return false;
        }
    }

    private static boolean a(Context context, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && context != null) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (fq.b(context, jSONArray.getString(i2))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int b() {
        return k;
    }

    public static void b(Context context) {
        if (v) {
            return;
        }
        v = true;
        try {
            i = fp.a(context, "pref", "exception", i);
            c(context);
        } catch (Throwable th) {
            fj.a(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            j = fp.a(context, "pref", "fn", j);
            k = fp.a(context, "pref", "mpn", k);
            l = fp.a(context, "pref", "igu", l);
            m = fp.a(context, "pref", "ms", m);
            o = fp.a(context, "pref", "rot", 0);
            int a2 = fp.a(context, "pref", "pms", 0);
            n = a2;
            bq.a(j, l, m, a2);
            bs.a(l, n);
        } catch (Throwable th2) {
            fj.a(th2, "AuthUtil", "loadLastAbleState p2");
        }
        try {
            w = fp.a(context, "pref", "ca", w);
            x = fp.a(context, "pref", "ct", x);
            y = fp.a(context, "pref", "11G_fa", y);
            double doubleValue = Double.valueOf(fp.a(context, "pref", "11G_ms", String.valueOf(z))).doubleValue();
            z = doubleValue;
            z = Math.max(0.2d, doubleValue);
        } catch (Throwable th3) {
            fj.a(th3, "AuthUtil", "loadLastAbleState p3");
        }
        try {
            c = fp.a(context, "pref", "fr", c);
        } catch (Throwable th4) {
            fj.a(th4, "AuthUtil", "loadLastAbleState p4");
        }
        try {
            F = fp.a(context, "pref", "asw", F);
        } catch (Throwable th5) {
            fj.a(th5, "AuthUtil", "loadLastAbleState p5");
        }
        try {
            G = fp.a(context, "pref", "awsi", G);
        } catch (Throwable th6) {
            fj.a(th6, "AuthUtil", "loadLastAbleState p6");
        }
        try {
            H = fp.a(context, "pref", "15ua", H);
            I = fp.a(context, "pref", "15un", I);
            N = fp.a(context, "pref", "15ust", N);
        } catch (Throwable th7) {
            fj.a(th7, "AuthUtil", "loadLastAbleState p7");
        }
        try {
            J = fp.a(context, "pref", "ok9", J);
            K = fp.a(context, "pref", "ok10", K);
            M = fp.a(context, "pref", "ok11", M);
        } catch (Throwable th8) {
            fj.a(th8, "AuthUtil", "loadLastAbleState p8");
        }
        try {
            d = fp.a(context, "pref", "17ya", false);
            e = fp.a(context, "pref", "17ym", false);
            g = fp.a(context, "pref", "17yi", 2) * 60 * 60 * 1000;
            f = fp.a(context, "pref", "17yx", 100) * 1024;
        } catch (Throwable th9) {
            fj.a(th9, "AuthUtil", "loadLastAbleState p9");
        }
        try {
            b = fq.b();
            a = fp.a(context, "pref", "13S_at", a);
            D = fp.a(context, "pref", "13S_nla", D);
            A = fp.a(context, "pref", "13J_able", A);
            B = fp.a(context, "pref", "13J_c", B);
        } catch (Throwable th10) {
            fj.a(th10, "AuthUtil", "loadLastAbleState p10");
        }
        m.b(context);
        try {
            String a3 = fp.a(context, "pref", "13S_mlpl", (String) null);
            if (!TextUtils.isEmpty(a3)) {
                E = a(context, new JSONArray(x.c(a3)));
            }
        } catch (Throwable th11) {
            fj.a(th11, "AuthUtil", "loadLastAbleState p11");
        }
        try {
            boolean a4 = fp.a(context, "pref", "197a", false);
            String a5 = fp.a(context, "pref", "197dv", "");
            String a6 = fp.a(context, "pref", "197tv", "");
            if (a4 && fj.a.equals(a5)) {
                for (String str : fj.b) {
                    if (str.equals(a6)) {
                        fj.a = a6;
                    }
                }
            }
        } catch (Throwable th12) {
            fj.a(th12, "AuthUtil", "loadLastAbleState p12");
        }
    }

    private static void b(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("197");
            if (jSONObject2 != null) {
                boolean a2 = m.a(jSONObject2.optString("able"), false);
                fp.a(editor, "197a", a2);
                if (a2) {
                    fp.a(editor, "197dv", jSONObject2.optString("sv", ""));
                    fp.a(editor, "197tv", jSONObject2.optString("tv", ""));
                    return;
                }
                fp.a(editor, "197dv", "");
                fp.a(editor, "197tv", "");
            }
        } catch (Throwable unused) {
        }
    }

    public static int c() {
        if (o < 0) {
            o = 0;
        }
        return o;
    }

    public static void c(Context context) {
        try {
            w c2 = fj.c();
            c2.a(i);
            an.a(context, c2);
        } catch (Throwable unused) {
        }
    }

    private static void c(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("13J");
            if (optJSONObject != null) {
                boolean a2 = m.a(optJSONObject.optString("able"), true);
                A = a2;
                if (a2) {
                    B = optJSONObject.optInt("c", B);
                }
                fp.a(editor, "13J_able", A);
                fp.a(editor, "13J_c", B);
            }
        } catch (Throwable th) {
            fj.a(th, "AuthUtil", "loadConfigDataGpsGeoAble");
        }
    }

    public static long d() {
        return x;
    }

    private static void d(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean a2 = m.a(jSONObject.optString("re"), true);
            c = a2;
            fp.a(editor, "fr", a2);
        } catch (Throwable th) {
            fj.a(th, "AuthUtil", "checkReLocationAble");
        }
    }

    private static void e(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray optJSONArray;
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("15O");
            if (optJSONObject != null) {
                if (m.a(optJSONObject.optString("able"), false) && ((optJSONArray = optJSONObject.optJSONArray("fl")) == null || optJSONArray.length() <= 0 || optJSONArray.toString().contains(Build.MANUFACTURER))) {
                    G = optJSONObject.optInt("iv", 30) * 1000;
                } else {
                    G = -1L;
                }
                fp.a(editor, "awsi", G);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean e() {
        return w;
    }

    private static void f(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("17Y");
            if (jSONObject2 != null) {
                boolean a2 = m.a(jSONObject2.optString("able"), false);
                d = a2;
                fp.a(editor, "17ya", a2);
                boolean a3 = m.a(jSONObject2.optString("mup"), false);
                e = a3;
                fp.a(editor, "17ym", a3);
                int optInt = jSONObject2.optInt("max", 20);
                if (optInt > 0) {
                    fp.a(editor, "17yx", optInt);
                    f = optInt * 1024;
                }
                int optInt2 = jSONObject2.optInt("inv", 3);
                if (optInt2 > 0) {
                    fp.a(editor, "17yi", optInt2);
                    g = optInt2 * 60 * 60 * 1000;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean f() {
        return y;
    }

    public static double g() {
        return z;
    }

    private static void g(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("15U");
            if (optJSONObject != null) {
                boolean a2 = m.a(optJSONObject.optString("able"), true);
                int optInt = optJSONObject.optInt("yn", I);
                N = optJSONObject.optLong("sysTime", N);
                fp.a(editor, "15ua", a2);
                fp.a(editor, "15un", optInt);
                fp.a(editor, "15ust", N);
            }
        } catch (Throwable unused) {
        }
    }

    private static void h(JSONObject jSONObject, SharedPreferences.Editor editor) {
        int parseInt;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("17J");
            if (optJSONObject != null) {
                boolean a2 = m.a(optJSONObject.optString("able"), false);
                J = a2;
                fp.a(editor, "ok9", a2);
                if (a2) {
                    String optString = optJSONObject.optString("auth");
                    String optString2 = optJSONObject.optString("ht");
                    M = optString2;
                    fp.a(editor, "ok11", optString2);
                    m.a(optString, false);
                    L = m.a(optJSONObject.optString("nr"), false);
                    String optString3 = optJSONObject.optString("tm");
                    if (TextUtils.isEmpty(optString3) || (parseInt = Integer.parseInt(optString3)) <= 0 || parseInt >= 20) {
                        return;
                    }
                    K = parseInt;
                    fp.a(editor, "ok10", parseInt);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean h() {
        return A;
    }

    public static int i() {
        return B;
    }

    public static boolean j() {
        return D;
    }

    public static boolean k() {
        return E;
    }

    public static boolean l() {
        return c;
    }

    public static boolean m() {
        return F;
    }

    public static long n() {
        return G;
    }

    public static boolean o() {
        return L;
    }

    public static boolean p() {
        return J;
    }

    public static String q() {
        return x.c(M);
    }

    public static boolean r() {
        return H && I > 0;
    }

    public static int s() {
        return I;
    }

    public static long t() {
        return N;
    }
}
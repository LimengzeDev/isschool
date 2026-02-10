package cn.jiguang.bu;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.cn.d;
import cn.jiguang.g.b;
import java.util.LinkedHashMap;
import org.json.JSONObject;

public class a {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static String l;
    public static int m;
    public static String n;
    public static int o;
    private static final LinkedHashMap<String, Integer> p;
    private static final LinkedHashMap<String, Integer> q;
    private static final LinkedHashMap<String, Integer> r;
    private static final LinkedHashMap<String, Integer> s;
    private static String t;
    private static String u;
    private static String v;
    private static String w;

    static {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        p = linkedHashMap;
        String b2 = d.b(new byte[]{98, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        a = b2;
        String b3 = d.b(new byte[]{83, 112, 123, 56, 123, 64, 85, 106, 96, 56, 120, 95});
        b = b3;
        String b4 = d.b(new byte[]{85, 65, 106, 113, 98, 126, 93, 69, 106, 123, 119, 118, 85, 14, 122, 103, 123});
        c = b4;
        String b5 = d.b(new byte[]{67, 73, 106, 37, Byte.MAX_VALUE, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120});
        d = b5;
        linkedHashMap.put(b2, 19000);
        linkedHashMap.put(b3, 19000);
        linkedHashMap.put(b4, 19000);
        linkedHashMap.put(b5, 19000);
        String b6 = d.b(new byte[]{17, 42, 49, 56, 40, 30, 20, 47, 38, 39, 32, 7});
        e = b6;
        String b7 = d.b(new byte[]{40, 58, 34, 63, 7, 16, 55, 57, 35, 40, 30, 21, 32});
        f = b7;
        String b8 = d.b(new byte[]{40, 58, 39, 63, 3, 23, 55, 58, 37, 39, 30, 17, 43});
        g = b8;
        String b9 = d.b(new byte[]{17, 43, 59, 56, 39, 0, 14, 45, 63, 56, 37, 2});
        h = b9;
        LinkedHashMap<String, Integer> linkedHashMap2 = new LinkedHashMap<>();
        q = linkedHashMap2;
        try {
            linkedHashMap2.put(b6, 19000);
            linkedHashMap2.put(b7, 19000);
            linkedHashMap2.put(b8, 19000);
            linkedHashMap2.put(b9, 19000);
        } catch (Throwable unused) {
        }
        i = d.b(new byte[]{112, 101, 32, 37, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        j = d.b(new byte[]{70, 97, 123, 39, 4, 14, 70, 124, 117, 97, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        k = d.b(new byte[]{70, 120, 101, 120, 67, 14, 70, 125, 114, 97, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        r = new LinkedHashMap<>();
        s = new LinkedHashMap<>();
        t = "";
        u = "";
        v = "";
        w = "";
    }

    public static String a(Context context) {
        if (!JCoreManager.isTestEnv() || TextUtils.isEmpty(t)) {
            String str = (String) b.b(context, cn.jiguang.g.a.ac());
            return !TextUtils.isEmpty(str) ? str : i;
        }
        return t;
    }

    public static LinkedHashMap<String, Integer> a() {
        if (JCoreManager.isTestEnv()) {
            LinkedHashMap<String, Integer> linkedHashMap = r;
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return p;
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            cn.jiguang.bq.d.i("HostConfig", "conn info was empty");
            return;
        }
        cn.jiguang.bq.d.c("HostConfig", "get conn info=" + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("srv");
            cn.jiguang.bq.d.c("HostConfig", "save srvHost:" + optString);
            if (!TextUtils.isEmpty(optString)) {
                b.a(context, cn.jiguang.g.a.ad().a((cn.jiguang.g.a<String>) optString));
            }
            String optString2 = jSONObject.optString("conn");
            cn.jiguang.bq.d.c("HostConfig", "save connHost:" + optString2);
            if (TextUtils.isEmpty(optString2)) {
                return;
            }
            b.a(context, cn.jiguang.g.a.ac().a((cn.jiguang.g.a<String>) optString2));
        } catch (Throwable unused) {
        }
    }

    public static String b(Context context) {
        if (!JCoreManager.isTestEnv() || TextUtils.isEmpty(u)) {
            String str = (String) b.b(context, cn.jiguang.g.a.ad());
            return !TextUtils.isEmpty(str) ? str : j;
        }
        return u;
    }

    public static LinkedHashMap<String, Integer> b() {
        if (JCoreManager.isTestEnv()) {
            LinkedHashMap<String, Integer> linkedHashMap = s;
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return q;
    }

    public static String c() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(v)) ? k : v;
    }

    public static String d() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(w)) ? "" : w;
    }
}
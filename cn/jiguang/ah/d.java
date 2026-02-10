package cn.jiguang.ah;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.ag.h;
import cn.jiguang.ag.i;
import cn.jiguang.ah.a;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import java.io.File;
import java.util.Map;
import org.json.JSONObject;

public class d {
    public static long a(Context context, long j) {
        Object onEvent = JCoreManager.onEvent(context, null, 19, null, null, Long.valueOf(j));
        return onEvent instanceof Long ? ((Long) onEvent).longValue() : System.currentTimeMillis() / 1000;
    }

    public static String a() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 92, null, null, new Object[0]);
            return onEvent instanceof String ? (String) onEvent : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String a(int i) {
        return i.a(i);
    }

    public static String a(Context context) {
        return cn.jiguang.h.a.e(context);
    }

    public static String a(Context context, int i) {
        return i.a(context, i);
    }

    public static String a(File file) {
        return cn.jiguang.ag.d.c(file);
    }

    public static String a(String str) {
        return h.d(str);
    }

    public static JSONObject a(Context context, JSONObject jSONObject, String str) {
        return cn.jiguang.h.a.a(context, jSONObject, str);
    }

    public static void a(Context context, Bundle bundle) {
        JCoreManager.onEvent(context, "JCOMMON", 16, null, bundle, new Object[0]);
    }

    public static void a(Context context, Object obj) {
        JCoreManager.onEvent(context, "JCOMMON", 39, null, null, obj);
    }

    public static void a(Context context, Object obj, Object obj2) {
        JCoreManager.onEvent(context, "JCOMMON", 15, null, null, obj, obj2);
    }

    public static void a(Context context, JSONObject jSONObject) {
        cn.jiguang.s.b.b(context, jSONObject);
    }

    public static void a(Runnable runnable) {
        JCoreManager.onEvent(null, null, 78, null, null, runnable);
    }

    public static void a(Runnable runnable, int i) {
        JCoreManager.onEvent(null, null, 83, null, null, runnable, Integer.valueOf(i));
    }

    public static boolean a(Context context, String str) {
        return cn.jiguang.ag.a.a(context, str);
    }

    public static boolean a(Context context, boolean z, String str) {
        return JConstants.isAndroidQ(context, z, str);
    }

    public static boolean a(File file, String str) {
        return cn.jiguang.ag.d.a(file, str);
    }

    public static int b() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 25, null, null, new Object[0]);
            if (onEvent instanceof Integer) {
                return ((Integer) onEvent).intValue();
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static String b(int i) {
        return cn.jiguang.s.b.a(i);
    }

    public static String b(Context context) {
        return cn.jiguang.h.a.c(context);
    }

    public static String b(String str) {
        return h.h(str);
    }

    public static void b(Runnable runnable) {
        JCoreManager.onEvent(null, null, 76, null, null, runnable);
    }

    public static boolean b(Context context, String str) {
        return cn.jiguang.ag.a.h(context, str);
    }

    public static long c(Context context) {
        return cn.jiguang.h.a.d(context);
    }

    public static String c(Context context, String str) {
        return cn.jiguang.ag.a.a(context, str, false);
    }

    public static String c(String str) {
        return h.b(str);
    }

    public static boolean c() {
        return cn.jiguang.s.b.c();
    }

    public static int d() {
        return JConstants.SDK_VERSION_INT;
    }

    public static String d(Context context) {
        return cn.jiguang.h.a.a(context);
    }

    public static String d(Context context, String str) {
        return cn.jiguang.ag.a.d(context, str);
    }

    public static byte[] d(String str) {
        return h.g(str);
    }

    public static String e(Context context, String str) {
        return cn.jiguang.ag.a.c(context, str);
    }

    public static String e(String str) {
        return cn.jiguang.ap.b.a(str, a.C0008a.l);
    }

    public static boolean e() {
        return cn.jiguang.s.b.a();
    }

    public static boolean e(Context context) {
        Object onEvent = JCoreManager.onEvent(context, null, 21, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return ((Boolean) onEvent).booleanValue();
        }
        return false;
    }

    public static long f(Context context) {
        return ((Long) cn.jiguang.ai.b.a(context, cn.jiguang.ai.a.a())).longValue();
    }

    public static String f() {
        return cn.jiguang.ag.a.a();
    }

    public static String f(Context context, String str) {
        return cn.jiguang.ag.a.b(context, str);
    }

    public static String f(String str) {
        return cn.jiguang.ap.b.b(str, a.C0008a.l);
    }

    public static long g() {
        return cn.jiguang.s.b.d();
    }

    public static File g(Context context, String str) {
        return cn.jiguang.ag.d.a(context, str);
    }

    public static String g(Context context) {
        return cn.jiguang.h.a.h(context);
    }

    public static int h() {
        try {
            Map<Integer, Bundle> e = cn.jiguang.s.b.e();
            cn.jiguang.w.a.b("JCommonPresenter", "map is " + e.toString());
            if (e == null || !e.containsKey(2)) {
                return 0;
            }
            String string = e.get(2).getString(JThirdPlatFormInterface.KEY_CODE);
            if (TextUtils.isDigitsOnly(string)) {
                return Integer.parseInt(string);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String h(Context context) {
        return cn.jiguang.h.a.f(context);
    }

    public static void h(Context context, String str) {
        JCoreManager.onEvent(context, "", 88, null, null, str);
    }

    public static int i() {
        try {
            Map<Integer, Bundle> e = cn.jiguang.s.b.e();
            cn.jiguang.w.a.b("JCommonPresenter", "map is " + e.toString());
            if (e == null || !e.containsKey(23)) {
                return 0;
            }
            String string = e.get(23).getString(JThirdPlatFormInterface.KEY_CODE);
            if (TextUtils.isDigitsOnly(string)) {
                return Integer.parseInt(string);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static long i(Context context) {
        Object onEvent = JCoreManager.onEvent(context, null, 19, null, null, new Object[0]);
        return onEvent instanceof Long ? ((Long) onEvent).longValue() : System.currentTimeMillis() / 1000;
    }

    public static int j(Context context) {
        return cn.jiguang.h.a.g(context);
    }

    public static boolean j() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 98, null, null, new Object[0]);
            if (onEvent instanceof Boolean) {
                return ((Boolean) onEvent).booleanValue();
            }
            return true;
        } catch (Throwable th) {
            cn.jiguang.w.a.c("JCommonPresenter", "isAuth", th);
            return true;
        }
    }

    public static boolean k(Context context) {
        return cn.jiguang.ag.a.m(context);
    }

    public static String l(Context context) {
        return i.a(context);
    }

    public static boolean m(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            if (a(context, "android.permission.ACCESS_NETWORK_STATE") && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.getType() == 0) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JCommonPresenter", "isMobileConnected failed, " + th.getMessage());
        }
        return false;
    }

    public static String n(Context context) {
        return cn.jiguang.ag.a.h(context);
    }

    public static boolean o(Context context) {
        if (!a(context, true, "canGetLbsInBackGround") || e() || cn.jiguang.ag.a.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            return true;
        }
        cn.jiguang.w.a.g("JCommonPresenter", "app is not in foreground and no android.permission.ACCESS_BACKGROUND_LOCATION");
        return false;
    }

    public static byte p(Context context) {
        return cn.jiguang.s.b.a(context);
    }

    public static String q(Context context) {
        return cn.jiguang.s.b.b(context);
    }

    public static String r(Context context) {
        Object a = cn.jiguang.s.b.a(context, JPushConstants.SDK_TYPE, 30000);
        if (a instanceof String) {
            return (String) a;
        }
        return null;
    }

    public static String s(Context context) {
        Pair<String, Long> c = cn.jiguang.s.b.c(context);
        return (c == null || h.a((String) c.first)) ? "" : (String) c.first;
    }

    public static boolean t(Context context) {
        Object onEvent = JCoreManager.onEvent(context, "JCOMMON", 82, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return ((Boolean) onEvent).booleanValue();
        }
        return false;
    }

    public static boolean u(Context context) {
        Object onEvent = JCoreManager.onEvent(context, "JCOMMON", 95, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return ((Boolean) onEvent).booleanValue();
        }
        return false;
    }

    public static String v(Context context) {
        String e = cn.jiguang.ag.a.e(context);
        if (TextUtils.isEmpty(e)) {
            return "";
        }
        return e + File.separator + "Android" + File.separator + "data";
    }
}
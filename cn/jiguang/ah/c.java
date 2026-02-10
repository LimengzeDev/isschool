package cn.jiguang.ah;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.view.PointerIconCompat;
import cn.jiguang.ag.h;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class c {
    private static List<Integer> a;
    private static SharedPreferences b;
    private static HashMap<String, Long> c;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(2012);
        a.add(Integer.valueOf((int) PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW));
        a.add(2009);
        a.add(Integer.valueOf((int) AMapException.CODE_AMAP_SERVICE_MAINTENANCE));
        a.add(2006);
        a.add(2008);
        a.add(2014);
        a.add(Integer.valueOf((int) PointerIconCompat.TYPE_GRAB));
    }

    public static String a(Context context, int i, boolean z) {
        String string = n(context).getString(b(i, c(i)), "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        if (z) {
            string = d.f(string);
        }
        return string;
    }

    private static String a(String str, String str2) {
        return str + str2;
    }

    private static void a() {
        HashMap<String, Long> hashMap = new HashMap<>();
        c = hashMap;
        hashMap.put(a("JDataConfigManager", "_bi"), Long.valueOf((long) JConstants.DAY));
        c.put(a("JWakeReport", "_ri"), Long.valueOf((long) JConstants.HOUR));
    }

    public static void a(Context context) {
        String o = o(context);
        n(context).edit().putInt(o, n(context).getInt(o, 0) + 1).apply();
    }

    public static void a(Context context, int i) {
        n(context).edit().putInt("rrat", i).apply();
    }

    public static void a(Context context, int i, long j) {
        if (j < 0) {
            return;
        }
        String b2 = b(i, "method_freq_time_");
        cn.jiguang.w.a.e("JCommonConfig", "update " + i + " method time :" + j);
        n(context).edit().putLong(b2, j).apply();
    }

    public static void a(final Context context, final int i, final String str, final boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d.b(new Runnable() { // from class: cn.jiguang.ah.c.1
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                String b2 = c.b(i2, c.c(i2));
                cn.jiguang.w.a.e("JCommonConfig", "update " + i + " method cache :" + str);
                String str2 = str;
                if (z) {
                    str2 = d.e(str2);
                }
                c.n(context).edit().putString(b2, str2).apply();
            }
        });
    }

    public static void a(Context context, String str, int i) {
        n(context).edit().putInt(a("JType", "ktsv_" + str), i).apply();
    }

    public static void a(Context context, String str, long j) {
        if (j < 0) {
            return;
        }
        if (!str.contains("JLocation") || j <= j(context, "JLocationv2")) {
            String a2 = a(str, "_bi");
            cn.jiguang.w.a.e("JCommonConfig", "update " + str + " businessInterval:" + j);
            n(context).edit().putLong(a2, j).apply();
        }
    }

    public static void a(Context context, String str, String str2) {
        n(context).edit().putString(a("JType", str), str2).apply();
    }

    public static void a(Context context, String str, boolean z) {
        n(context).edit().putBoolean(a(str, "_ace"), z).apply();
    }

    public static void a(Context context, boolean z) {
        n(context).edit().putBoolean(a("user_wake", "_aue"), z).apply();
    }

    public static boolean a(int i) {
        boolean z = !d.e() && cn.jiguang.ar.a.a().c(i) == 0;
        cn.jiguang.w.a.e("JCommonConfig", "configId : " + i + ", isBackgroundBusiness : " + z);
        return z;
    }

    public static boolean a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long f = f(context, str);
        long b2 = cn.jiguang.ar.a.a().b(str);
        boolean z = currentTimeMillis - f > b2;
        cn.jiguang.w.a.e("JCommonConfig", "is " + str + " businessTime:" + z + ",curTime:" + currentTimeMillis + ",lastBusinessTime:" + f + ",businessInterval:" + b2);
        return z;
    }

    private static long b(String str, String str2) {
        try {
            return c.get(a(str, str2)).longValue();
        } catch (NullPointerException unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i, String str) {
        return str + i;
    }

    public static void b(Context context, int i) {
        n(context).edit().putInt("rrpt", i).apply();
    }

    public static void b(Context context, int i, long j) {
        if (j < 0) {
            return;
        }
        String b2 = b(i, "method_freq_ex_time_");
        cn.jiguang.w.a.e("JCommonConfig", "update " + i + " method time :" + j);
        n(context).edit().putLong(b2, j).apply();
    }

    public static void b(Context context, String str, long j) {
        if (j < 0) {
            return;
        }
        String a2 = a(str, "_ri");
        cn.jiguang.w.a.e("JCommonConfig", "update " + str + " reportInterval:" + j);
        n(context).edit().putLong(a2, j).apply();
    }

    public static void b(Context context, String str, boolean z) {
        n(context).edit().putBoolean(a(str, "_aue"), z).apply();
    }

    public static boolean b(Context context) {
        return n(context).getBoolean(a("user_wake", "_aue"), true);
    }

    public static boolean b(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long f = f(context, str);
        long g = g(context, str);
        boolean z = currentTimeMillis - f > g;
        cn.jiguang.w.a.e("JCommonConfig", "is " + str + " businessTime:" + z + ",curTime:" + currentTimeMillis + ",lastBusinessTime:" + f + ",businessInterval:" + g);
        return z;
    }

    public static long c(Context context, int i) {
        return n(context).getLong(b(i, "method_freq_time_"), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(int i) {
        return a.contains(Integer.valueOf(i)) ? "method_freq_cache_new" : "method_freq_cache_";
    }

    public static String c(Context context) {
        return n(context).getString("JWakeLocalState", "");
    }

    public static boolean c(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long i = i(context, str);
        long d = cn.jiguang.ar.a.a().d(str);
        boolean z = currentTimeMillis - i > d;
        cn.jiguang.w.a.e("JCommonConfig", "is " + str + " reportTime:" + z + ",curTime:" + currentTimeMillis + ",lastReportTime:" + i + ",reportInterval:" + d);
        return z;
    }

    public static int d(Context context) {
        return n(context).getInt("rrat", 1);
    }

    public static long d(Context context, int i) {
        return n(context).getLong(b(i, "method_freq_ex_time_"), 0L);
    }

    public static boolean d(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long i = i(context, str);
        long j = j(context, str);
        boolean z = currentTimeMillis - i > j;
        cn.jiguang.w.a.e("JCommonConfig", "is " + str + " reportTime:" + z + ",curTime:" + currentTimeMillis + ",lastReportTime:" + i + ",reportInterval:" + j);
        return z;
    }

    public static int e(Context context) {
        return n(context).getInt("rrpt", 1);
    }

    public static void e(Context context, String str) {
        String a2 = a(str, "_blt");
        long currentTimeMillis = System.currentTimeMillis();
        cn.jiguang.w.a.e("JCommonConfig", "update " + str + " lastBusinessTime");
        n(context).edit().putLong(a2, currentTimeMillis).apply();
    }

    public static long f(Context context, String str) {
        return n(context).getLong(a(str, "_blt"), 0L);
    }

    public static String f(Context context) {
        return n(context).getString(a("JLocation", "info"), "");
    }

    public static long g(Context context, String str) {
        return n(context).getLong(a(str, "_bi"), b(str, "_bi"));
    }

    public static String g(Context context) {
        return n(context).getString(a("JLocation", "wifiSSID"), "");
    }

    public static String h(Context context) {
        return n(context).getString("JNotificationState", "");
    }

    public static void h(Context context, String str) {
        cn.jiguang.w.a.e("JCommonConfig", "update " + str + " lastReportTime");
        long currentTimeMillis = System.currentTimeMillis();
        n(context).edit().putLong(a(str, "_rlt"), currentTimeMillis).apply();
    }

    public static long i(Context context, String str) {
        return n(context).getLong(a(str, "_rlt"), 0L);
    }

    public static String i(Context context) {
        return n(context).getString("JDevicesession", "");
    }

    public static long j(Context context, String str) {
        return n(context).getLong(a(str, "_ri"), b(str, "_ri"));
    }

    public static String j(Context context) {
        return n(context).getString("JDeviceIds", "");
    }

    public static String k(Context context) {
        return n(context).getString("lo_cf", "");
    }

    public static boolean k(Context context, String str) {
        return n(context).getBoolean(a(str, "_ace"), true);
    }

    public static boolean l(Context context, String str) {
        return n(context).getBoolean(a(str, "_aue"), true);
    }

    private static void m(Context context) {
        b = context.getSharedPreferences("cn.jiguang.common", 0);
        a();
    }

    public static void m(Context context, String str) {
        if (h.a(str)) {
            return;
        }
        String o = o(context);
        if (o != null && !o.equals(str)) {
            n(context).edit().remove(o).apply();
        }
        n(context).edit().putString("current_time_key", str).apply();
    }

    public static int n(Context context, String str) {
        return h.a(str) ? ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED : n(context).getInt(str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences n(Context context) {
        if (b == null) {
            m(context);
        }
        return b;
    }

    private static String o(Context context) {
        return n(context).getString("current_time_key", null);
    }

    public static void o(Context context, String str) {
        n(context).edit().putString("JWakeLocalState", str).apply();
    }

    public static String p(Context context, String str) {
        return n(context).getString(a("JType", str), "-1,-1");
    }

    public static int q(Context context, String str) {
        return n(context).getInt(a("JType", "ktsv_" + str), 0);
    }

    public static void r(Context context, String str) {
        n(context).edit().putString(a("JLocation", "info"), str).apply();
    }

    public static void s(Context context, String str) {
        n(context).edit().putString(a("JLocation", "wifiSSID"), str).apply();
    }

    public static void t(Context context, String str) {
        n(context).edit().putString("JNotificationState", str).apply();
    }

    public static void u(Context context, String str) {
        cn.jiguang.w.a.e("JCommonConfig", "update deviceSession");
        n(context).edit().putString("JDevicesession", str).apply();
    }

    public static void v(Context context, String str) {
        n(context).edit().putString("JDeviceIds", str).apply();
    }

    public static void w(Context context, String str) {
        n(context).edit().putString("lo_cf", str).apply();
    }

    public static boolean x(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long f = f(context, str);
        long b2 = cn.jiguang.ar.a.a().b("JAppAll");
        boolean z = currentTimeMillis - f > b2;
        cn.jiguang.w.a.e("JCommonConfig", "is " + str + " businessTime:" + z + ",curTime:" + currentTimeMillis + ",lastBusinessTime:" + f + ",businessInterval:" + b2);
        return z;
    }

    public static boolean y(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long i = i(context, str);
        long d = cn.jiguang.ar.a.a().d("JAppAll");
        boolean z = currentTimeMillis - i > d;
        cn.jiguang.w.a.e("JCommonConfig", "is " + str + " reportTime:" + z + ",curTime:" + currentTimeMillis + ",lastReportTime:" + i + ",reportInterval:" + d);
        return z;
    }
}
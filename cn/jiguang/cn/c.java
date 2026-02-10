package cn.jiguang.cn;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.io.File;
import java.util.UUID;

public class c {
    public static int a = 1;

    public static String a(Context context) {
        String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.a());
        if (cn.jiguang.f.g.h(str)) {
            a = 3;
            return str;
        }
        String b = b(context, str);
        if (cn.jiguang.f.g.h(b)) {
            a = 1;
            d(context, b);
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.a().a((cn.jiguang.g.a<String>) b));
            return b;
        }
        String b2 = b(context);
        if (cn.jiguang.f.g.h(b2)) {
            a = 2;
            c(context, b2);
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.a().a((cn.jiguang.g.a<String>) b2));
            return b2;
        }
        String d = Build.VERSION.SDK_INT < 23 ? cn.jiguang.f.a.d(context, b2) : "";
        String k = cn.jiguang.f.a.k(context);
        String uuid = UUID.randomUUID().toString();
        long currentTimeMillis = System.currentTimeMillis();
        String d2 = cn.jiguang.f.g.d(d + k + uuid + currentTimeMillis);
        if (TextUtils.isEmpty(d2)) {
            d2 = uuid;
        }
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.a().a((cn.jiguang.g.a<String>) d2));
        a = 0;
        c(context, d2);
        d(context, d2);
        new cn.jiguang.cc.c().b(d).c(k).d(uuid).a(currentTimeMillis).a(d2).a(context);
        return d2;
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(context, str);
        d(context, str);
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.a().a((cn.jiguang.g.a<String>) str));
    }

    private static String b(Context context) {
        if (!JConstants.isAndroidQ(context, true, "do not get deviceId from SD") && cn.jiguang.f.a.c(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            String h = cn.jiguang.f.a.h(context);
            if (TextUtils.isEmpty(h)) {
                cn.jiguang.bq.d.l("DeviceIdUtils", "can't get sdcard data path");
            } else {
                String d = cn.jiguang.f.c.d(new File(h + ".push_deviceid"));
                if (d != null) {
                    int indexOf = d.indexOf("\n");
                    return indexOf < 0 ? d.trim() : d.substring(0, indexOf).trim();
                }
            }
        }
        return null;
    }

    private static String b(Context context, String str) {
        if (cn.jiguang.f.a.c(context, "android.permission.WRITE_SETTINGS")) {
            try {
                return Settings.System.getString(context.getContentResolver(), "dig");
            } catch (Throwable unused) {
                cn.jiguang.bq.d.l("DeviceIdUtils", "Can not read from settings");
                return str;
            }
        }
        return str;
    }

    private static String c(Context context, String str) {
        if (cn.jiguang.f.a.c(context, "android.permission.WRITE_SETTINGS")) {
            try {
                if (Settings.System.putString(context.getContentResolver(), "dig", str)) {
                    return str;
                }
                return null;
            } catch (Throwable unused) {
                cn.jiguang.bq.d.l("DeviceIdUtils", "Can not write settings");
                return null;
            }
        }
        return null;
    }

    private static String d(Context context, String str) {
        if (JConstants.isAndroidQ(context, true, "not write deviceId to SD")) {
            return str;
        }
        if (cn.jiguang.f.a.c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            try {
                String h = cn.jiguang.f.a.h(context);
                if (TextUtils.isEmpty(h)) {
                    cn.jiguang.bq.d.l("DeviceIdUtils", "can't get sdcard data path");
                    return null;
                }
                cn.jiguang.f.c.c(new File(h + ".push_deviceid"), str);
                return str;
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }
}
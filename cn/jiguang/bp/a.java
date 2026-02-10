package cn.jiguang.bp;

import android.content.Context;
import android.content.pm.PackageInfo;

public class a {
    private static String a;
    private static String b;

    private static Object a(Class cls, String str) {
        return cls.getMethod(str, new Class[0]).invoke(cls, new Object[0]);
    }

    public static String a() {
        try {
            return String.valueOf(a(Class.forName("ohos.system.version.SystemVersion"), "getMajorVersion"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(Context context) {
        if (a == null) {
            c(context);
        }
        String str = a;
        return str == null ? "" : str;
    }

    public static String b(Context context) {
        if (b == null) {
            c(context);
        }
        String str = b;
        return str == null ? "" : str;
    }

    private static void c(Context context) {
        try {
            PackageInfo a2 = cn.jiguang.f.a.a(context, 0);
            if (a2 == null) {
                h.b("AndoridUtils", "NO versionName defined in manifest.");
                return;
            }
            String str = a2.versionName;
            b = context.getResources().getString(a2.applicationInfo.labelRes);
            if (str.length() > 30) {
                str = str.substring(0, 30);
            }
            a = str;
        } catch (Throwable unused) {
            h.b("AndoridUtils", "NO versionName defined in manifest.");
        }
    }
}
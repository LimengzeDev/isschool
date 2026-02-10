package cn.jiguang.cc;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.f.g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class e {
    private static List<String> a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add("358673013795895");
        a.add("004999010640000");
        a.add("00000000000000");
        a.add("000000000000000");
    }

    public static String a(Context context) {
        String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.P());
        if (!TextUtils.isEmpty(str)) {
            str = new String(Base64.decode(str, 2));
        }
        if (a(str)) {
            return str;
        }
        String b = b(context);
        if (!TextUtils.isEmpty(b)) {
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.P().a((cn.jiguang.g.a<String>) Base64.encodeToString(b.getBytes(), 2)));
        }
        return b;
    }

    private static boolean a(String str) {
        if (g.h(str) && str.length() >= 10) {
            for (String str2 : a) {
                if (str.startsWith(str2)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private static String b(Context context) {
        try {
            String str = a.a(context).p;
            if (a(str)) {
                return str;
            }
            String str2 = a.a(context).i;
            if (!a(str2) || "9774d56d682e549c".equals(str2.toLowerCase(Locale.getDefault()))) {
                String c = c(context);
                return a(c) ? c : "";
            }
            return str2;
        } catch (Exception e) {
            cn.jiguang.bq.d.d("UDIDUtils", "", e);
            String d = d(context);
            return a(d) ? d : "";
        }
    }

    private static String c(Context context) {
        String d = d(context);
        return d == null ? " " : d;
    }

    private static String d(Context context) {
        cn.jiguang.bq.d.c("UDIDUtils", "Action:getSavedUuid");
        String str = (String) cn.jiguang.g.b.b(context, cn.jiguang.g.a.af());
        if (g.a(str)) {
            if (cn.jiguang.f.a.a()) {
                String str2 = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.Q());
                return TextUtils.isEmpty(str2) ? (Build.VERSION.SDK_INT >= 23 && !(cn.jiguang.f.a.c(context, "android.permission.WRITE_EXTERNAL_STORAGE") && cn.jiguang.f.a.c(context, "android.permission.READ_EXTERNAL_STORAGE"))) ? g(context) : e(context) : str2;
            }
            return g(context);
        }
        return str;
    }

    private static String e(Context context) {
        String f = f(context);
        File file = !g.a(f) ? new File(f) : null;
        String d = cn.jiguang.f.c.d(file);
        if (!TextUtils.isEmpty(d)) {
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.Q().a((cn.jiguang.g.a<String>) d));
            cn.jiguang.bq.d.f("UDIDUtils", "Got sdcard file saved udid - " + d);
            return d;
        }
        String j = g.j(UUID.nameUUIDFromBytes((System.currentTimeMillis() + "").getBytes()).toString());
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.Q().a((cn.jiguang.g.a<String>) j));
        cn.jiguang.f.c.c(file, j);
        return j;
    }

    private static String f(Context context) {
        String h = cn.jiguang.f.a.h(context);
        if (TextUtils.isEmpty(h)) {
            return null;
        }
        return h + ".push_udid";
    }

    private static String g(Context context) {
        cn.jiguang.g.a<String> af = cn.jiguang.g.a.af();
        String str = (String) cn.jiguang.g.b.b(context, af);
        if (str == null) {
            String uuid = UUID.randomUUID().toString();
            cn.jiguang.g.b.a(context, af.a((cn.jiguang.g.a<String>) uuid));
            return uuid;
        }
        return str;
    }
}
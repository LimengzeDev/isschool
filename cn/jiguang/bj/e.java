package cn.jiguang.bj;

import android.content.Context;
import android.content.SharedPreferences;

public class e {
    public static final String a = cn.jiguang.bh.a.b(new byte[]{63, 85, 88, 109, 75, 121, Byte.MAX_VALUE, 86, 73, 126});
    public static final String b = cn.jiguang.bh.a.b(new byte[]{116, 72, 84, 52});
    public static final String c = cn.jiguang.bh.a.b(new byte[]{32, 2, 69, 45, 61, 32, 38, 87, 25, 40, 99, 37, 37, 66, 22, 46});
    public static final String d = cn.jiguang.bh.a.b(new byte[]{33, 1, 16, 43, 56, 37, 33, 4, 16, 44, 56, 32, 33, 7, 16, 33});
    public static final String e = cn.jiguang.bh.a.b(new byte[]{85, 118, 97, 33, 60, 84, 32, 0, 98, 46, 73, 85, 85, 116, 18, 44});
    private static SharedPreferences f;

    public static String a(Context context, int i, String str) {
        if (f == null) {
            f = context.getSharedPreferences(a, 0);
        }
        SharedPreferences sharedPreferences = f;
        String string = sharedPreferences.getString(b + str + "-" + i, "");
        StringBuilder sb = new StringBuilder();
        sb.append("g1:");
        sb.append(string);
        cn.jiguang.bi.b.b("JC", sb.toString());
        if (!"".equals(string)) {
            try {
                string = new String(i.a(string, c, d));
            } catch (Exception unused) {
                cn.jiguang.bi.b.b("JC", "decrypt plugin failed");
            }
        }
        cn.jiguang.bi.b.b("JC", "g2:" + string);
        return string;
    }

    public static void a(Context context, int i, String str, String str2, boolean z) {
        int i2;
        if (z) {
            i2 = cn.jiguang.bf.c.a().a(context, i);
            cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.j, 0, null);
        } else {
            i2 = -1;
        }
        if (f == null) {
            f = context.getSharedPreferences(a, 0);
        }
        try {
            cn.jiguang.bi.b.b("JC", "s1:" + str2);
            str2 = i.a(str2.getBytes(), c, d);
            cn.jiguang.bi.b.b("JC", "s2:" + str2);
        } catch (Throwable th) {
            cn.jiguang.bi.b.g("JC", "aesEncrypt error , msg :" + th.getMessage());
            if (z) {
                cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.bg.a.j, 2, th.getMessage());
            }
        }
        SharedPreferences.Editor edit = f.edit();
        edit.putString(b + str + "-" + i, str2);
        edit.commit();
        if (z) {
            int i3 = i2;
            cn.jiguang.dy.c.a().a(context, i, i3, cn.jiguang.bg.a.j, 1, null);
            cn.jiguang.dy.c.a().a(context, i, i3, cn.jiguang.bg.a.f, 1, null);
        }
    }
}
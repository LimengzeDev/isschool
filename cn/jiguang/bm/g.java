package cn.jiguang.bm;

import android.content.Context;
import android.os.Bundle;
import java.lang.reflect.Method;

public class g {
    public static final String a = cn.jiguang.bp.d.b(new byte[]{83, 78, 55, 98, Byte.MAX_VALUE, 118, 69, 65, 119, 111, 56, 123, 95, 80, 124, 122, 119, 101, 85, 14, 123, 38, 119});
    private static g g;
    private final String b = "JOperateLocalHelper";
    private boolean c;
    private Class<?> d;
    private Method e;
    private Context f;

    private g(Context context) {
        this.c = false;
        if (this.d != null) {
            return;
        }
        try {
            Class<?> cls = Class.forName(a);
            this.d = cls;
            this.e = cls.getDeclaredMethod("a", Context.class, Integer.TYPE, Bundle.class);
            this.f = context.getApplicationContext();
            this.c = true;
        } catch (Throwable unused) {
            cn.jiguang.bp.h.a("JOperateLocalHelper", "init hasClass: " + this.c);
        }
    }

    public static g a(Context context) {
        if (g == null) {
            synchronized (g.class) {
                if (g == null) {
                    g = new g(context);
                }
            }
        }
        return g;
    }

    public String a() {
        try {
            if (this.c) {
                return String.valueOf(this.e.invoke(null, this.f, 3, null));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
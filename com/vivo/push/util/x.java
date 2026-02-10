package com.vivo.push.util;

/* compiled from: OperateUtil.java */
public final class x {
    public static int a(com.vivo.push.b.c cVar) {
        ac c = ac.c();
        int b = cVar.b();
        long currentTimeMillis = System.currentTimeMillis();
        int b2 = c.b("com.vivo.push_preferences.operate." + b + "OPERATE_COUNT", 0);
        long b3 = currentTimeMillis - c.b("com.vivo.push_preferences.operate." + b + "START_TIME", 0L);
        if (b3 > 86400000 || b3 < 0) {
            c.a("com.vivo.push_preferences.operate." + b + "START_TIME", System.currentTimeMillis());
            c.a("com.vivo.push_preferences.operate." + b + "OPERATE_COUNT", 1);
        } else if (b2 >= cVar.d()) {
            return 1001;
        } else {
            c.a("com.vivo.push_preferences.operate." + b + "OPERATE_COUNT", b2 + 1);
        }
        return 0;
    }
}
package com.xiaomi.push;

import android.os.Build;

public class k {
    private static long a;

    /* renamed from: a  reason: collision with other field name */
    private static String f872a;

    public static synchronized String a() {
        String str;
        synchronized (k.class) {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - a) > 86400000) {
                a = currentTimeMillis;
                f872a = Build.MODEL;
            }
            str = f872a;
            if (str == null) {
                str = "";
            }
        }
        return str;
    }
}
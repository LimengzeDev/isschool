package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;

public class cl {

    /* renamed from: a  reason: collision with other field name */
    private static final List<String> f233a = Arrays.asList("001", "002", "003", "004", "005");
    private static Boolean a = null;

    public static void a(String str, String str2) {
    }

    public static boolean a(Context context) {
        if (a == null) {
            try {
                if (!j.m591a(context)) {
                    a = false;
                }
                String m709a = com.xiaomi.push.service.q.m709a(context);
                if (!TextUtils.isEmpty(m709a) && m709a.length() >= 3) {
                    a = Boolean.valueOf(f233a.contains(m709a.substring(m709a.length() - 3)));
                } else {
                    a = false;
                }
                a("Sampling statistical connection quality: " + a);
            } catch (Throwable th) {
                a = false;
                com.xiaomi.channel.commonutils.logger.b.c("Push-ConnectionQualityStatsHelper", "Determine sampling switch error: " + th);
            }
        }
        return a.booleanValue();
    }

    static void a(String str) {
        a("Push-ConnectionQualityStatsHelper", str);
    }
}
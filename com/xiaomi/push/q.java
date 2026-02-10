package com.xiaomi.push;

public class q {
    public static String a(String str, String str2) {
        try {
            return (String) s.a(null, "android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("SystemProperties.get: " + e);
            return str2;
        }
    }
}
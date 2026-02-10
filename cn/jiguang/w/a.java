package cn.jiguang.w;

import cn.jiguang.api.JCoreManager;

public class a {
    private static String a = "[key-step]";

    private static void a(int i, boolean z, String str, String str2, Throwable th) {
        if (th != null) {
            str2 = str2 + ":" + th;
        }
        JCoreManager.onEvent(null, "JCommon", 18, str, null, Integer.valueOf(i), Boolean.valueOf(z), str2, th);
    }

    public static void a(String str, String str2) {
        a(2, true, str, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        a(3, true, str, str2, th);
    }

    public static void b(String str, String str2) {
        a(3, true, str, str2, null);
    }

    public static void b(String str, String str2, Throwable th) {
        a(5, true, str, str2, th);
    }

    public static void c(String str, String str2) {
        a(3, false, str, str2, null);
    }

    public static void c(String str, String str2, Throwable th) {
        a(6, true, str, str2, th);
    }

    public static void d(String str, String str2) {
        a(3, false, str, a + str2, null);
    }

    public static void e(String str, String str2) {
        a(4, true, str, str2, null);
    }

    public static void f(String str, String str2) {
        a(5, true, str, str2, null);
    }

    public static void g(String str, String str2) {
        a(5, false, str, str2, null);
    }

    public static void h(String str, String str2) {
        a(6, true, str, str2, null);
    }

    public static void i(String str, String str2) {
        a(6, false, str, str2, null);
    }
}
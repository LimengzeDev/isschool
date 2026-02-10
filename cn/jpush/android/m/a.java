package cn.jpush.android.m;

import cn.jiguang.internal.JConstants;
import cn.jpush.android.local.JPushConstants;

public class a {
    public static int a = 531;
    public static String b = "5.3.1";
    public static final int c = JConstants.SDK_VERSION_INT;
    public static boolean d = false;

    public static boolean a() {
        try {
            return JPushConstants.THIRD_ENABLE;
        } catch (Throwable unused) {
            return true;
        }
    }
}
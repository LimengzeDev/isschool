package com.xckj.base.Utils.tool;

public class FastDoubleClickUtil {
    private static long lastClickTime;

    public static boolean fastDoubleClick() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - lastClickTime;
        if (0 >= j || j >= 1000) {
            lastClickTime = currentTimeMillis;
            return false;
        }
        return true;
    }
}
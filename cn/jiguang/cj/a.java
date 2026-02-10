package cn.jiguang.cj;

import android.os.Looper;

public final class a {
    private static boolean a(long j) {
        return Looper.getMainLooper().getThread().getId() == j;
    }

    public static boolean a(Thread thread) {
        return a(thread.getId());
    }
}
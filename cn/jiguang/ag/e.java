package cn.jiguang.ag;

import android.util.Pair;
import androidx.appcompat.widget.ActivityChooserView;
import cn.jiguang.internal.JConstants;
import java.util.HashMap;

public class e {
    private static HashMap<Object, Pair<Long, Integer>> a = new HashMap<>();

    public static boolean a(Object obj) {
        return a(obj, 0L);
    }

    public static boolean a(Object obj, long j) {
        return a(obj, j, 0);
    }

    public static boolean a(Object obj, long j, int i) {
        int i2;
        Pair<Long, Integer> pair;
        if (j <= 0) {
            j = JConstants.HOUR;
        }
        if (i <= 0) {
            i = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (!a.containsKey(obj) || (pair = a.get(obj)) == null) {
                i2 = 0;
            } else {
                long longValue = ((Long) pair.first).longValue();
                i2 = ((Integer) pair.second).intValue();
                long abs = Math.abs(currentTimeMillis - longValue);
                cn.jiguang.w.a.b("ApiFrequency", "check api frequency, functionName: " + obj + "; callApiInternalTimeLimit: " + j + ", diffInternalTime: " + abs + "; callApiTimesLimit： " + i + ", currentApiCallTimes: " + i2);
                if (abs <= j || i2 >= i) {
                    return true;
                }
            }
            a.put(obj, new Pair<>(Long.valueOf(currentTimeMillis), Integer.valueOf(i2 + 1)));
        } catch (Throwable th) {
            cn.jiguang.w.a.f("ApiFrequency", "isFrequency failed: " + th.getMessage());
        }
        return false;
    }
}
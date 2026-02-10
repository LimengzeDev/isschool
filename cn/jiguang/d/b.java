package cn.jiguang.d;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.bq.d;

public class b {
    private static volatile Long a;
    private static volatile Long b;

    public static long a(Context context, long j) {
        return (j + c(context)) / 1000;
    }

    public static boolean a(Context context) {
        String str;
        if (((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.k())).longValue() <= 0) {
            str = "isValidRegistered uid <= 0";
        } else if (!TextUtils.isEmpty((String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.l()))) {
            return true;
        } else {
            str = "isValidRegistered regId is empty";
        }
        d.a("SpHelper", str);
        return false;
    }

    public static long b(Context context) {
        return a(context, System.currentTimeMillis());
    }

    public static void b(Context context, long j) {
        if (j > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            a = Long.valueOf(j);
            b = Long.valueOf(currentTimeMillis);
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.r().a((cn.jiguang.g.a<Long>) Long.valueOf(j)), cn.jiguang.g.a.q().a((cn.jiguang.g.a<Long>) Long.valueOf(currentTimeMillis)));
        }
    }

    public static long c(Context context) {
        if (a == null || b == null) {
            long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.q())).longValue();
            long longValue2 = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.r())).longValue();
            if (longValue == 0 || longValue2 == 0) {
                return 0L;
            }
            a = Long.valueOf(longValue2);
            b = Long.valueOf(longValue);
            return longValue2 - longValue;
        }
        return a.longValue() - b.longValue();
    }
}
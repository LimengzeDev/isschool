package cn.jiguang.bx;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.android.BuildConfig;

public class c {
    public static boolean a(Context context) {
        String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.O());
        String e = cn.jiguang.d.a.e(context);
        cn.jiguang.bq.d.c("InitHelper", "appkey=" + e + " last=" + str);
        if (cn.jiguang.f.g.a(str) || "null".equals(str) || !str.equalsIgnoreCase(e)) {
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.O().a((cn.jiguang.g.a<String>) e));
            cn.jiguang.bq.d.d("InitHelper", "We found the appKey is changed or register appkey is empty. Will re-register.");
            cn.jiguang.bt.b.a(context);
            return true;
        }
        return false;
    }

    public static void b(Context context) {
        String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.H());
        if (!TextUtils.isEmpty(str)) {
            str.startsWith("1.");
        }
        if (TextUtils.isEmpty(str) || !BuildConfig.VERSION_NAME.equals(str)) {
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.H().a((cn.jiguang.g.a<String>) BuildConfig.VERSION_NAME));
        }
    }
}
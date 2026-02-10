package cn.jiguang.aq;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.ah.d;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.bm.b;
import com.alipay.sdk.packet.e;
import org.json.JSONObject;

public class a {
    private static long a;

    public static void a(Context context, int i) {
        cn.jiguang.w.a.b("JAnalytics", "sendStartAPP:" + i);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - a < 2000) {
            cn.jiguang.w.a.b("JAnalytics", "sendStartAPP return:" + i);
            return;
        }
        a = currentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(e.p, i);
        } catch (Throwable unused) {
        }
        a(context, 2021, "Start the APP", jSONObject);
    }

    public static void a(Context context, int i, String str, JSONObject jSONObject) {
        b(context, i, str, jSONObject);
    }

    public static void b(Context context, int i, String str, JSONObject jSONObject) {
        if (context == null) {
            cn.jiguang.w.a.h("JAnalytics", "reportPushAnylysis NULL context");
        } else if (d.c()) {
            JCoreManager.onEvent(context, null, 89, "start_app", new Bundle(), new Object[0]);
        } else {
            b.a(context, "start_app_wake_save", new Bundle());
        }
    }
}
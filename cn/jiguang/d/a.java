package cn.jiguang.d;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.analytics.page.ActivityLifecycle;
import cn.jiguang.analytics.page.JOperateActivityLifecycle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.bq.d;
import cn.jiguang.f.c;
import cn.jiguang.f.g;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import com.alipay.sdk.packet.e;
import com.coremedia.iso.boxes.UserBox;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static ActivityLifecycle a = new ActivityLifecycle();

    public static ActivityLifecycle a() {
        return a;
    }

    public static JSONObject a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                d.c("JBridgeHelper", "file_name is null , give up read ");
                return null;
            }
            String d = c.d(c.a(context, str));
            if (g.a(d)) {
                d.c("JBridgeHelper", "read String is empty");
                return null;
            }
            return new JSONObject(d.trim());
        } catch (Throwable th) {
            d.c("JBridgeHelper", "can't build " + str + " into JsonObject, give up read :" + th);
            return null;
        }
    }

    public static JSONObject a(Context context, JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("itime", b.b(context));
            jSONObject.put(e.p, str);
            jSONObject.put("account_id", cn.jiguang.g.b.a(context, cn.jiguang.g.a.x()));
        } catch (JSONException e) {
            d.i("JBridgeHelper", "fillBase exception:" + e);
        }
        return jSONObject;
    }

    public static void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        a.addActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public static synchronized void a(Context context) {
        String str;
        String str2;
        synchronized (a.class) {
            try {
            } finally {
            }
            if (!JConstants.isInstrumentationHookFailed || Build.VERSION.SDK_INT < 14) {
                str = "JBridgeHelper";
                str2 = "need not registerActivityLifecycleCallbacks";
            } else {
                Context applicationContext = context.getApplicationContext();
                String a2 = cn.jiguang.f.a.a(applicationContext);
                String packageName = applicationContext.getPackageName();
                if (a2 == null || packageName == null || !packageName.equals(a2)) {
                    str = "JBridgeHelper";
                    str2 = "need not registerActivityLifecycleCallbacks in other process :" + a2;
                } else {
                    JConstants.isInstrumentationHookFailed = false;
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(a);
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(new JOperateActivityLifecycle());
                    d.c("JBridgeHelper", "registerActivityLifecycleCallbacks in main process,packageName:" + packageName + ",currentProcessName:" + a2);
                }
            }
            d.c(str, str2);
        }
    }

    public static void a(Context context, Intent intent) {
        if (intent != null) {
            try {
                if ("asm".equals(intent.getAction())) {
                    JCoreManager.onEvent(context, JConstants.SDK_TYPE, 3, "asm", intent.getExtras(), new Object[0]);
                    return;
                }
            } catch (Throwable th) {
                d.i("JBridgeHelper", "shareActionRun error:" + th.getMessage());
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("shareActionRun intent error:");
        sb.append(intent == null ? "null" : intent.getAction());
        d.c("JBridgeHelper", sb.toString());
    }

    public static void a(Context context, Object obj) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, obj);
    }

    public static void a(String str, String str2) {
        ActionManager.addAction(str, str2);
    }

    public static Object b() {
        return ActionManager.getActionMap();
    }

    public static String b(Context context) {
        return (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.l());
    }

    public static void b(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        a.removeActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public static String c(Context context) {
        return (String) cn.jiguang.g.b.b(context, cn.jiguang.g.a.w());
    }

    public static String d(Context context) {
        return (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.x());
    }

    public static String e(Context context) {
        return cn.jiguang.bk.a.a(context);
    }

    public static long f(Context context) {
        return ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.k())).longValue();
    }

    public static String g(Context context) {
        return cn.jiguang.bk.a.c(context);
    }

    public static String h(Context context) {
        return (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.a());
    }

    public static String i(Context context) {
        String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.n());
        return TextUtils.isEmpty(str) ? (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.o()) : str;
    }

    public static Object j(Context context) {
        HashMap hashMap = new HashMap();
        long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.u())).longValue();
        int intValue = ((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.v())).intValue();
        hashMap.put(UserBox.TYPE, (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.t()));
        hashMap.put("ct", Long.valueOf(longValue));
        hashMap.put("state", Integer.valueOf(intValue));
        return hashMap;
    }

    public static int k(Context context) {
        return ((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.p())).intValue();
    }

    public static boolean l(Context context) {
        d.c("JBridgeHelper", "canShowLbsPermissionDialog");
        Boolean bool = (Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.L());
        if (bool != null && !bool.booleanValue()) {
            d.d("JBridgeHelper", "lbs disable");
            return false;
        }
        long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.K())).longValue();
        long longValue2 = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.I())).longValue();
        d.c("JBridgeHelper", "lbs permission dialog shield, firstInit=" + longValue2 + ", delay=" + longValue);
        if (longValue2 > 0) {
            return longValue <= 0 || System.currentTimeMillis() > longValue2 + longValue;
        }
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.I().a((cn.jiguang.g.a<Long>) Long.valueOf(System.currentTimeMillis())));
        return longValue <= 0;
    }

    public static int m(Context context) {
        return ((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.v())).intValue();
    }
}
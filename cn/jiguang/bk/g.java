package cn.jiguang.bk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.BuildConfig;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class g {
    private static final String a;
    private static final String b;
    private static AtomicBoolean c;
    private static long d;
    private static Boolean e;
    private static LinkedList<String> f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a extends cn.jiguang.cm.b {
        private Context a;

        a(Context context) {
            this.a = context;
            this.h = "JLimitConfig";
        }

        private int a(Context context) {
            String a;
            String str;
            try {
                a = cn.jiguang.bk.a.a(context);
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(a)) {
                cn.jiguang.bq.d.i("JSDKDeveloperIdLimitHelper", "request bannedConfig failed because can't get appKey");
                return -1;
            }
            cn.jiguang.f.g.a(context, g.f);
            Iterator it = g.f.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                JSONObject jSONObject = new JSONObject();
                ActionManager.getInstance();
                if (!ActionManager.wrapSdkTypeVersionInfo(jSONObject)) {
                    cn.jiguang.bq.d.i("JSDKDeveloperIdLimitHelper", "request bannedConfig wrapSdkTypeVersionInfo is false");
                    return -1;
                }
                if (jSONObject.length() > 0) {
                    jSONObject.put(com.alipay.sdk.sys.a.f, a);
                    jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, BuildConfig.DEVICE_TYPE);
                }
                cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "request url: " + str2 + ", param json:" + jSONObject.toString());
                if (TextUtils.isEmpty(str2)) {
                    cn.jiguang.bq.d.i("JSDKDeveloperIdLimitHelper", "can't get url, give up upload");
                    return -1;
                }
                cn.jiguang.bs.g a2 = cn.jiguang.bs.b.a(str2, jSONObject.toString(), context, false, 3, 3);
                int a3 = a2.a();
                String b = a2.b();
                cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "code: " + a3 + ", responseBody:" + b);
                int a4 = a2.a();
                if (a4 == -3) {
                    return -2;
                }
                if (a4 != 3006) {
                    if (a4 == -1) {
                        str = "upload" + jSONObject.toString() + " error:" + a2.b();
                    } else if (a4 == 0) {
                        if (TextUtils.isEmpty(b)) {
                            return 0;
                        }
                        g.b(context, new JSONObject(b));
                        return 0;
                    } else {
                        str = "upload" + jSONObject.toString() + " failed";
                    }
                    cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", str);
                } else {
                    Boolean unused2 = g.e = null;
                }
            }
            return -1;
        }

        @Override // cn.jiguang.cm.b
        public void a() {
            cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "start request sdk limit config");
            int a = a(this.a);
            if (a != 0) {
                cn.jiguang.bq.d.i("JSDKDeveloperIdLimitHelper", "request limit config failed, code: " + a);
            }
        }
    }

    static {
        String b2 = cn.jiguang.cn.d.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 118, 102, 112, 120, 87, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 103, 1, 15, 111, 109, 100, 98, 89, 79, 119, 37, 117, 121, 85, 67, 114});
        a = b2;
        String b3 = cn.jiguang.cn.d.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, Byte.MAX_VALUE, 118, 29, 73, 105, 126, 32, 63, 90, 80, 108, 123, 126, 63, 83, 78, 54, 126, 39, 62, 70, 69, 107, 123, Byte.MAX_VALUE, 126, 94, 13, 122, 96, 115, 114, 91});
        b = b3;
        c = new AtomicBoolean(false);
        d = 0L;
        e = null;
        LinkedList<String> linkedList = new LinkedList<>();
        f = linkedList;
        linkedList.clear();
        f.add(b2);
        f.add(b3);
    }

    private static void a(Context context, String str) {
        try {
            cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "save sdk limit status: " + str);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putString("sdk_limit_status", str).apply();
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSDKDeveloperIdLimitHelper", "[saveSdkLimitStatus] parse json error, " + th.getMessage());
        }
    }

    private static void a(Context context, boolean z, long j) {
        d = j;
        if (c.get() != z) {
            cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "sdk limit status changed, update status, sdkLimit: " + z);
            if (!z) {
                c = new AtomicBoolean(z);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("sdk_banned", z);
            JCoreManager.onEvent(context, "", 81, null, bundle, new Object[0]);
        }
        if (z) {
            cn.jiguang.bq.d.d("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk type is " + b());
            cn.jiguang.bq.d.l("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk, but it is limited now. If you want to enable it, please contact us.");
        }
        c = new AtomicBoolean(z);
        cn.jiguang.bq.d.f("JSDKDeveloperIdLimitHelper", "sdk limit status, limit: " + z + ", nextTime: " + d);
    }

    public static boolean a() {
        try {
        } catch (Throwable th) {
            cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "isSDKLimit error:" + th);
        }
        if (cn.jiguang.cn.a.a()) {
            Context appContext = JConstants.getAppContext(null);
            if (TextUtils.isEmpty(cn.jiguang.bk.a.a(appContext))) {
                return c.get();
            }
            if (cn.jiguang.a.a.c == JConstants.SDK_VERSION_INT && e == null) {
                if (!ActionManager.wrapSdkTypeVersionInfo(new JSONObject())) {
                    e = true;
                } else if (appContext != null) {
                    return a(appContext);
                }
            }
            return c.get();
        }
        return false;
    }

    public static boolean a(int i) {
        return i == 1 || i == 4 || i == 5 || i == 3;
    }

    public static synchronized boolean a(Context context) {
        synchronized (g.class) {
            if (e != null) {
                return c.get();
            }
            e = true;
            b(context);
            if (System.currentTimeMillis() > d) {
                cn.jiguang.cm.d.a("FUTURE_TASK", new a(context), 0, false);
            } else {
                if (c.get()) {
                    cn.jiguang.bq.d.d("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk type is " + b());
                    cn.jiguang.bq.d.l("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk, but it is limited now. If you want to enable it, please contact us.");
                }
                cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "request sdk limit config not time up, not request");
            }
            return c.get();
        }
    }

    public static int b() {
        return !TextUtils.isEmpty(cn.jiguang.a.a.d) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z = true;
            if (jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE) != 1) {
                z = false;
            }
            long optLong = jSONObject.optLong("nexttime", 43200L);
            cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "from server sdk limit status: " + z + ", next request time: " + optLong);
            if (optLong <= 0) {
                optLong = 0;
            }
            if (optLong >= 86400) {
                optLong = 86400;
            }
            long currentTimeMillis = System.currentTimeMillis() + (optLong * 1000);
            a(context, z + "," + currentTimeMillis);
            a(context, z, currentTimeMillis);
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSDKDeveloperIdLimitHelper", "parse sdk limit config failed, " + th.getMessage());
        }
    }

    private static boolean b(Context context) {
        try {
            String string = context.getSharedPreferences("cn.jiguang.prefs", 0).getString("sdk_limit_status", "");
            cn.jiguang.bq.d.f("JSDKDeveloperIdLimitHelper", "local sdk limit config: " + string);
            if (!TextUtils.isEmpty(string)) {
                String[] split = string.split(",");
                boolean parseBoolean = Boolean.parseBoolean(split[0]);
                long parseLong = Long.parseLong(split[1]);
                cn.jiguang.bq.d.c("JSDKDeveloperIdLimitHelper", "local limit config, isLimit: " + parseBoolean + ", nextReqTime: " + parseLong);
                d = parseLong;
                c = new AtomicBoolean(parseBoolean);
                return true;
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSDKDeveloperIdLimitHelper", "read config json from cache failed !! error:" + th);
        }
        return false;
    }
}
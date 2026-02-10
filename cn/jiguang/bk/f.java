package cn.jiguang.bk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class f {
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
            this.h = "JBannedConfig";
        }

        private int a(Context context) {
            String a;
            String str;
            try {
                a = cn.jiguang.bk.a.a(context);
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(a)) {
                cn.jiguang.bq.d.i("JBannedConfig", "request bannedConfig failed because can't get appKey");
                return -1;
            }
            long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.k())).longValue();
            cn.jiguang.f.g.a(context, f.f);
            Iterator it = f.f.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String uuid = UUID.randomUUID().toString();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.alipay.sdk.sys.a.f, a);
                jSONObject.put("uid", longValue);
                jSONObject.put("stoken", uuid);
                cn.jiguang.bq.d.c("JBannedConfig", "request url: " + str2 + ", param json:" + jSONObject.toString());
                if (TextUtils.isEmpty(str2)) {
                    cn.jiguang.bq.d.i("JBannedConfig", "can't get url, give up upload");
                    return -1;
                }
                cn.jiguang.bs.g a2 = cn.jiguang.bs.b.a(str2, jSONObject.toString(), context, false, 3, 3);
                int a3 = a2.a();
                String b = a2.b();
                cn.jiguang.bq.d.c("JBannedConfig", "code: " + a3 + ", responseBody:" + b);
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
                        String optString = new JSONObject(b).optString("stoken");
                        if (uuid.equals(optString)) {
                            f.b(context, new JSONObject(b));
                            return 0;
                        }
                        cn.jiguang.bq.d.i("JBannedConfig", "banned config uuid not match, reqUuid: " + uuid + ", resUuid: " + optString);
                        return 0;
                    } else {
                        str = "upload" + jSONObject.toString() + " failed";
                    }
                    cn.jiguang.bq.d.c("JBannedConfig", str);
                } else {
                    Boolean unused2 = f.e = null;
                }
            }
            return -1;
        }

        @Override // cn.jiguang.cm.b
        public void a() {
            cn.jiguang.bq.d.c("JBannedConfig", "start request sdk banned config");
            int a = a(this.a);
            if (a != 0) {
                cn.jiguang.bq.d.i("JBannedConfig", "request banned config failed, code: " + a);
            }
        }
    }

    static {
        String b2 = cn.jiguang.cn.d.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, Byte.MAX_VALUE, 118, 30, 74, 105, 125, 101, 121, 30, 67, 119, 39, 96, 32, 31, 83, 109, 105, 98, 100, 67});
        a = b2;
        String b3 = cn.jiguang.cn.d.b(new byte[]{96, 98, 101, 64, 83, 35, 39, 57, 114, 95, 78, Byte.MAX_VALUE, 97, 113, 60, 89, 80, 111, 62, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 111, 57, 57, 98, 68, 65, 109, 125, 101});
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
            cn.jiguang.bq.d.c("JSDKBannedHelper", "save sdk banned status: " + str);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putString("sdk_banned_status", str).apply();
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSDKBannedHelper", "[saveBannedConfigJson] parse json error, " + th.getMessage());
        }
    }

    private static void a(Context context, boolean z, long j) {
        d = j;
        if (c.get() != z) {
            cn.jiguang.bq.d.c("JSDKBannedHelper", "sdk banned status changed, update status, sdkBanned: " + z);
            if (!z) {
                c = new AtomicBoolean(z);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("sdk_banned", z);
            JCoreManager.onEvent(context, "", 81, null, bundle, new Object[0]);
        }
        if (z) {
            cn.jiguang.bq.d.l("JSDKBannedHelper", "[key-step]Your sdk is disabled already. If you want to enable it, please contact us.");
        }
        c = new AtomicBoolean(z);
        cn.jiguang.bq.d.f("JSDKBannedHelper", "sdk banned status, banned: " + z + ", nextTime: " + d);
    }

    public static boolean a() {
        Context appContext;
        if (cn.jiguang.cn.a.a()) {
            return (e != null || (appContext = JConstants.getAppContext(null)) == null) ? c.get() : a(appContext);
        }
        return false;
    }

    public static synchronized boolean a(Context context) {
        synchronized (f.class) {
            if (!cn.jiguang.cn.a.a()) {
                return c.get();
            } else if (TextUtils.isEmpty(cn.jiguang.bk.a.a(context))) {
                return c.get();
            } else if (e != null) {
                return c.get();
            } else {
                e = true;
                cn.jiguang.bq.d.c("JSDKBannedHelper", "[isSDKBanned] first request banned config");
                b(context);
                if (System.currentTimeMillis() > d) {
                    cn.jiguang.cm.d.a("FUTURE_TASK", new a(context), 0, false);
                } else {
                    if (c.get()) {
                        cn.jiguang.bq.d.l("JSDKBannedHelper", "[key-step]Your sdk is disabled already. If you want to enable it, please contact us.");
                    }
                    cn.jiguang.bq.d.c("JSDKBannedHelper", "request sdk banned config not time up, not request");
                }
                return c.get();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("values");
            if (optJSONObject != null) {
                boolean equals = "banned".equals(optJSONObject.optString("status"));
                long optLong = optJSONObject.optLong("nexttime", 43200L);
                cn.jiguang.bq.d.c("JSDKBannedHelper", "from server sdk banned status: " + equals + ", next request time: " + optLong);
                if (optLong <= 0) {
                    optLong = 0;
                }
                if (optLong >= 86400) {
                    optLong = 86400;
                }
                long currentTimeMillis = System.currentTimeMillis() + (optLong * 1000);
                a(context, equals + "," + currentTimeMillis);
                a(context, equals, currentTimeMillis);
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSDKBannedHelper", "parse sdk banned config failed, " + th.getMessage());
        }
    }

    private static boolean b(Context context) {
        try {
            String string = context.getSharedPreferences("cn.jiguang.prefs", 0).getString("sdk_banned_status", "");
            cn.jiguang.bq.d.f("JSDKBannedHelper", "local sdk banned config: " + string);
            if (!TextUtils.isEmpty(string)) {
                String[] split = string.split(",");
                boolean parseBoolean = Boolean.parseBoolean(split[0]);
                long parseLong = Long.parseLong(split[1]);
                cn.jiguang.bq.d.c("JSDKBannedHelper", "local banned config, isBanned: " + parseBoolean + ", nextReqTime: " + parseLong);
                d = parseLong;
                c = new AtomicBoolean(parseBoolean);
                return true;
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSDKBannedHelper", "read config json from cache failed !! error:" + th);
        }
        return false;
    }
}
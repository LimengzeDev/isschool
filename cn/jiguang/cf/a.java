package cn.jiguang.cf;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.cm.d;
import cn.jiguang.internal.JConstants;
import com.alipay.sdk.packet.e;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private static String a = "ex_stat.catch.";
    private static volatile a b;
    private Context c;

    private a() {
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    private void a(final cn.jiguang.cg.a aVar) {
        d.a("FUTURE_TASK", new cn.jiguang.cm.b() { // from class: cn.jiguang.cf.a.2
            /* JADX WARN: Removed duplicated region for block: B:14:0x006e A[Catch: all -> 0x00c8, TryCatch #1 {all -> 0x00cb, blocks: (B:3:0x0002, B:4:0x0003, B:6:0x0042, B:9:0x004b, B:12:0x0067, B:14:0x006e, B:29:0x00b4, B:17:0x0075, B:20:0x0082, B:23:0x0092, B:26:0x00a0, B:28:0x00ac, B:31:0x00b9, B:32:0x00bc, B:33:0x00c6, B:10:0x0052), top: B:41:0x0002 }] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[Catch: all -> 0x00c8, TryCatch #1 {all -> 0x00cb, blocks: (B:3:0x0002, B:4:0x0003, B:6:0x0042, B:9:0x004b, B:12:0x0067, B:14:0x006e, B:29:0x00b4, B:17:0x0075, B:20:0x0082, B:23:0x0092, B:26:0x00a0, B:28:0x00ac, B:31:0x00b9, B:32:0x00bc, B:33:0x00c6, B:10:0x0052), top: B:41:0x0002 }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00b7 A[EDGE_INSN: B:44:0x00b7->B:30:0x00b7 ?: BREAK  , SYNTHETIC] */
            @Override // cn.jiguang.cm.b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void a() {
                JSONArray jSONArray;
                boolean z;
                int i;
                try {
                    synchronized (a.class) {
                        JSONObject b2 = aVar.b();
                        String optString = b2.optString("moniter_type");
                        long optLong = b2.optLong(com.alipay.sdk.tid.b.f);
                        String optString2 = b2.optJSONObject("extra").optString("sdk_type");
                        cn.jiguang.bq.d.c("ExceptMonitorManager", "save exception data:" + b2);
                        JSONObject d = a.this.d();
                        if (d != null && d.has("data")) {
                            jSONArray = d.optJSONArray("data");
                            z = false;
                            i = 0;
                            while (true) {
                                if (i >= jSONArray.length()) {
                                    break;
                                }
                                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                                if (optJSONObject != null && TextUtils.equals(optString, optJSONObject.optString("moniter_type"))) {
                                    long optLong2 = optJSONObject.optLong(com.alipay.sdk.tid.b.f);
                                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("extra");
                                    if (optJSONObject2 != null && TextUtils.equals(optString2, optJSONObject2.optString("sdk_type"))) {
                                        int optInt = optJSONObject2.optInt(NewHtcHomeBadger.COUNT);
                                        if (cn.jiguang.cj.b.a(optLong, optLong2)) {
                                            optJSONObject2.put(NewHtcHomeBadger.COUNT, optInt + 1);
                                            z = true;
                                            break;
                                        }
                                    }
                                }
                                i++;
                            }
                            if (!z) {
                                jSONArray.put(b2);
                            }
                            d.put("data", jSONArray);
                            a.this.a(d);
                        }
                        d = new JSONObject();
                        d.put(e.p, "sdk_moniter");
                        jSONArray = new JSONArray();
                        z = false;
                        i = 0;
                        while (true) {
                            if (i >= jSONArray.length()) {
                            }
                            i++;
                        }
                        if (!z) {
                        }
                        d.put("data", jSONArray);
                        a.this.a(d);
                    }
                } catch (Throwable th) {
                    cn.jiguang.bq.d.i("ExceptMonitorManager", "save data failed, " + th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(JSONObject jSONObject) {
        try {
            Object onEvent = JCoreManager.onEvent(this.c, JConstants.SDK_TYPE, 41, null, null, a, jSONObject);
            if (onEvent instanceof Boolean) {
                return ((Boolean) onEvent).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("ExceptMonitorManager", "writeJson throwable:" + th.getMessage());
            return false;
        }
    }

    private void c() {
        d.a("FUTURE_TASK", new cn.jiguang.cm.b() { // from class: cn.jiguang.cf.a.1
            @Override // cn.jiguang.cm.b
            public void a() {
                try {
                    synchronized (a.class) {
                        JSONObject d = a.this.d();
                        if (d != null && d.has("data")) {
                            cn.jiguang.bq.d.c("ExceptMonitorManager", "start report exception monitor data");
                            JCoreManager.onEvent(a.this.c, JConstants.SDK_TYPE, 39, null, null, cn.jiguang.d.a.a(a.this.c, d, "sdk_moniter"));
                            if (!a.this.a((JSONObject) null)) {
                                a.this.c.deleteFile(a.a);
                            }
                            cn.jiguang.g.b.a(a.this.c, cn.jiguang.g.a.c().a((cn.jiguang.g.a<Long>) Long.valueOf(System.currentTimeMillis())));
                        }
                    }
                } catch (Throwable th) {
                    cn.jiguang.bq.d.i("ExceptMonitorManager", "save data error:" + th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject d() {
        try {
            Object onEvent = JCoreManager.onEvent(this.c, JConstants.SDK_TYPE, 42, null, null, a);
            if (onEvent instanceof JSONObject) {
                return (JSONObject) onEvent;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("ExceptMonitorManager", "readJson throwable:" + th.getMessage());
            return null;
        }
    }

    public void a(Context context) {
        if (this.c == null) {
            synchronized (a.class) {
                this.c = context.getApplicationContext();
                a += cn.jiguang.f.a.a(this.c).replace(this.c.getPackageName(), "");
                long longValue = ((Long) cn.jiguang.g.b.a(this.c, cn.jiguang.g.a.c())).longValue();
                if (0 == longValue) {
                    longValue = System.currentTimeMillis();
                    cn.jiguang.g.b.a(this.c, cn.jiguang.g.a.c().a((cn.jiguang.g.a<Long>) Long.valueOf(longValue)));
                }
                if (System.currentTimeMillis() - longValue < JConstants.DAY) {
                    cn.jiguang.bq.d.c("ExceptMonitorManager", "it not business time, interval: 86400000");
                } else {
                    c();
                }
            }
        }
    }

    public void a(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            if (((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.i())).booleanValue()) {
                a(TextUtils.equals(str2, "EX_ANR") ? new cn.jiguang.ch.a(context, str) : new cn.jiguang.ch.b(context, str));
                return;
            }
            return;
        }
        cn.jiguang.bq.d.i("ExceptMonitorManager", "exception occurred for param is null, exType is " + str2);
    }
}
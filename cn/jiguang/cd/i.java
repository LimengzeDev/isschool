package cn.jiguang.cd;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.BuildConfig;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class i {
    private static final String a;
    private static final String b;
    private static AtomicBoolean c;
    private static AtomicBoolean d;
    private static LinkedList<String> e;

    static {
        String b2 = cn.jiguang.cn.d.b(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 107, 115, 34, 85, 23, 44, 108, 35, 63, 90, 80, 108, 123, 126, 63, 83, 78, 54, Byte.MAX_VALUE, Byte.MAX_VALUE, 62, 64, 76, 105, 48, 124, 33, 91});
        a = b2;
        String b3 = cn.jiguang.cn.d.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 59, 120, 64, 86, 47, 38, 124, 97, 69, 83, 113, 38, 117, Byte.MAX_VALUE, 31, 87, 112, 39, 102, 125, 64, 24, 115, 56, 125});
        b = b3;
        c = new AtomicBoolean(false);
        d = new AtomicBoolean(false);
        LinkedList<String> linkedList = new LinkedList<>();
        e = linkedList;
        linkedList.clear();
        e.add(b2);
        e.add(b3);
    }

    public static void a(final Context context) {
        final long currentTimeMillis = System.currentTimeMillis();
        long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.ak())).longValue();
        cn.jiguang.bq.d.c("SentryEntryHelper", "currentTime is : " + currentTimeMillis + ", lastTime is : " + longValue);
        if (currentTimeMillis - longValue > JConstants.DAY) {
            cn.jiguang.cm.d.a("FUTURE_TASK", new cn.jiguang.cm.b() { // from class: cn.jiguang.cd.i.1
                @Override // cn.jiguang.cm.b
                public void a() {
                    JSONObject b2 = i.b(context);
                    if (i.d.get()) {
                        cn.jiguang.g.b.a(context, cn.jiguang.g.a.ak().a((cn.jiguang.g.a<Long>) Long.valueOf(currentTimeMillis)));
                        if (b2 != null) {
                            cn.jiguang.g.b.a(context, cn.jiguang.g.a.al().a((cn.jiguang.g.a<Boolean>) Boolean.valueOf(b2.optBoolean("crash_switch", false))));
                            i.c.set(b2.optBoolean("crash_switch", false));
                            cn.jiguang.cf.b.a().a(context, b2.optBoolean("net_switch", true));
                            cn.jiguang.bv.c.a(context, b2.optBoolean("use_tcp_ssl", false));
                            cn.jiguang.g.b.a(context, cn.jiguang.g.a.i().a((cn.jiguang.g.a<Boolean>) Boolean.valueOf(b2.optBoolean("count_switch", true))));
                            cn.jiguang.g.b.a(context, cn.jiguang.g.a.j().a((cn.jiguang.g.a<Boolean>) Boolean.valueOf(b2.optBoolean("android_tcpreport_switch", true))));
                        }
                        i.d(context);
                    }
                }
            });
        } else {
            c.set(((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.al())).booleanValue());
            d(context);
            cn.jiguang.cf.b.a().a(context);
        }
        cn.jiguang.cf.a.a().a(context);
    }

    public static boolean a() {
        return c.get();
    }

    public static JSONObject b(Context context) {
        d.set(false);
        try {
        } finally {
            try {
                return null;
            } finally {
            }
        }
        if (cn.jiguang.f.a.e(context)) {
            String a2 = cn.jiguang.bk.a.a(context);
            if (!TextUtils.isEmpty(a2)) {
                cn.jiguang.f.g.a(context, e);
                Iterator<String> it = e.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
                    jSONObject.put(com.alipay.sdk.cons.b.h, a2);
                    jSONObject.put("core_sdk_ver", cn.jiguang.a.a.b);
                    jSONObject.put("os_ver", Integer.toString(Build.VERSION.SDK_INT));
                    String q = cn.jiguang.f.a.q(context);
                    if (TextUtils.isEmpty(q)) {
                        q = "";
                    }
                    jSONObject.put("brand", q);
                    cn.jiguang.bq.d.c("SentryEntryHelper", "url:" + next + ", param json:" + jSONObject.toString());
                    HttpRequest httpRequest = new HttpRequest(next);
                    httpRequest.setRequestProperty("Content-Type", "application/json");
                    httpRequest.setRequestProperty("Accept", "application/json");
                    httpRequest.setRequestProperty("X-Http-Platform", BuildConfig.DEVICE_TYPE);
                    httpRequest.setRequestProperty("X-Http-Appkey", a2);
                    httpRequest.setRequestProperty("Charset", "UTF-8");
                    httpRequest.setBody(jSONObject.toString());
                    HttpResponse httpPost = HttpUtils.httpPost(context, httpRequest);
                    int responseCode = httpPost.getResponseCode();
                    cn.jiguang.bq.d.c("SentryEntryHelper", "responseCode:" + responseCode);
                    if (200 == responseCode) {
                        String responseBody = httpPost.getResponseBody();
                        cn.jiguang.bq.d.c("SentryEntryHelper", "responseBody:" + responseBody);
                        if (TextUtils.isEmpty(responseBody)) {
                            continue;
                        } else {
                            cn.jiguang.bq.d.c("SentryEntryHelper", "request sentry sample success,response body:" + responseBody);
                            JSONObject jSONObject2 = new JSONObject(responseBody);
                            if (jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000 && jSONObject2.optJSONObject("data") != null) {
                                return jSONObject2.optJSONObject("data");
                            }
                        }
                    }
                }
                return null;
            }
            cn.jiguang.bq.d.i("SentryEntryHelper", "request sentry sample failed because can't get appKey");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context) {
        if (a()) {
            h.a().a(context);
        }
        h.a().b();
        b.a(context);
    }
}
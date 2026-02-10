package cn.jiguang.bm;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

public class f {
    private static final String a = cn.jiguang.bp.d.b(new byte[]{109, 80, 79, 112, 92, 113, 16, 94, 75, 69, 96, 119, 115, 80, 106, 37, 85, 97, 101, 91, 73, 71, 68, 113, 97, 45, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 76, 82, 118, 82, 82, 88, 90, 64, 101, 106, 17, 74, 125, 98, 126, 114, 70, 83, 70, 81, 98, 102, 86, 86, 70, 71, 39, 31, 87, 122, 126, 122, 91, 69, 69, 96, 56, 47, 82, 116, 66, 79, 57, 94, 71, 89, 116, 76, 126, 122, 105, 117, 99, 84, 88, 80, 114, 104, 76, 125, 124, 81, 83, 96, 111, 107, 105, Byte.MAX_VALUE, 105, 102, 73, 111, 82, 69, 67, 105, 76, 110, 126, 124, 72, 101, 107, 106, 102, 67, 93, 118, 108, 88, 66, 89, 40, 91, 106, 90, 112, 64, 112, 2, 102, 113, 68, 70, 85, 84, 90, 87, 63, 117, 97, 94, 70, 44, Byte.MAX_VALUE, 126, 33, 123, 116, 46, 48, 96, 70, 31, 82, 94, 56, 90, 93, 87, 22, 95, 94, 103, 121, 104, 111, 122, 100, 66, 73, 117, 68, 45, 112, 102, 41, 82, 100, 104, 108, 123, 71, 74, 106, 117, 66, 89, 72, 5, 88, 105, 114, 47, 115, 117, 118, 87, 69, 35, 62, 97, 105, 93, 73, 71, 80, 114});
    private static int b = 3;
    private static int c = 500;

    private static Bundle a(Context context, int i) {
        cn.jiguang.bp.h.a("JOperateJCoreHelper", "getDeviceInfoP start:" + i);
        Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 94, null, null, new Object[0]);
        cn.jiguang.bp.h.a("JOperateJCoreHelper", "getDeviceInfoP：" + i + ":" + onEvent);
        return onEvent instanceof Bundle ? (Bundle) onEvent : new Bundle();
    }

    public static String a() {
        return JConstants.testJOperateBaseUrl;
    }

    public static String a(Context context, String str, JSONObject jSONObject) {
        HttpResponse httpResponse = null;
        try {
            a(context, (List<String>) cn.jiguang.bp.e.c);
            int i = 0;
            String str2 = str;
            boolean z = false;
            while (i < cn.jiguang.bp.e.c.size()) {
                if (!k(context) || z) {
                    str2 = (z || i != cn.jiguang.bp.e.c.size() - 1) ? str : str.replace(cn.jiguang.bp.e.a, cn.jiguang.bp.e.b);
                } else {
                    str2 = str2.replace(cn.jiguang.bp.e.a, cn.jiguang.bp.e.b);
                    z = true;
                }
                HttpRequest httpRequest = new HttpRequest(str2);
                httpRequest.setRequestProperty("Content-Type", "application/json");
                httpRequest.setRequestProperty("Accept", "application/json");
                String a2 = cn.jiguang.cn.g.a(cn.jiguang.cn.g.a());
                httpRequest.setRequestProperty("Authorization", a(a2));
                String jSONObject2 = jSONObject.toString();
                cn.jiguang.bp.h.a("JOperateJCoreHelper", "sendHttp ulr:" + httpRequest.getUrl());
                cn.jiguang.bp.h.a("JOperateJCoreHelper", "sendHttp body:" + jSONObject2);
                httpRequest.setBody(cn.jiguang.cn.g.a(jSONObject2.getBytes("UTF-8"), a2, "q5bfn8msyozljacg", true));
                httpResponse = HttpUtils.httpPost(context, httpRequest);
                cn.jiguang.bp.h.a("JOperateJCoreHelper", "sendHttp httpResponse:" + httpResponse.toString());
                if (200 == httpResponse.getResponseCode()) {
                    String responseBody = httpResponse.getResponseBody();
                    cn.jiguang.bp.h.a("JOperateJCoreHelper", "success responseBody:" + responseBody);
                    return responseBody;
                }
                i++;
            }
            cn.jiguang.bp.h.g("JOperateJCoreHelper", "sendHttp: httpResponse:" + httpResponse);
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put(JThirdPlatFormInterface.KEY_CODE, -1);
                jSONObject3.put("msg", httpResponse);
            } catch (Throwable unused) {
            }
            return jSONObject3.toString();
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateJCoreHelper", "sendHttp11:", th);
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put(JThirdPlatFormInterface.KEY_CODE, -1);
                jSONObject4.put("msg", th.getMessage());
            } catch (Throwable unused2) {
            }
            return jSONObject4.toString();
        }
    }

    public static String a(File file) {
        return cn.jiguang.f.c.d(file);
    }

    public static String a(String str) {
        try {
            return cn.jiguang.cn.g.b(str, c(), "RSA/ECB/PKCS1Padding");
        } catch (Throwable unused) {
            cn.jiguang.bp.h.f("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    public static JSONObject a(Context context) {
        for (int i = 0; i < b; i++) {
            Bundle a2 = a(context, i);
            if (a2.getBoolean("isServiceProcess", false)) {
                try {
                    return new JSONObject(a2.getString("de_inf"));
                } catch (Throwable unused) {
                    return new JSONObject();
                }
            }
            try {
                Thread.sleep(c);
            } catch (Throwable unused2) {
            }
        }
        return new JSONObject();
    }

    public static void a(int i, boolean z, String str, String str2, Throwable th) {
        JCoreManager.onEvent(null, "JOperate", 18, str, null, Integer.valueOf(i), Boolean.valueOf(z), str2, th);
    }

    public static void a(Context context, Object obj) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, obj);
    }

    private static void a(Context context, List<String> list) {
        if (!k(context) || list == null || list.size() < 2 || list.get(0).contains("ipv6")) {
            return;
        }
        Collections.swap(list, 0, 1);
    }

    public static void a(final Runnable runnable, int... iArr) {
        JCoreManager.onEvent(null, null, 76, null, null, new cn.jiguang.cm.b("JOperate") { // from class: cn.jiguang.bm.f.1
            @Override // cn.jiguang.cm.b
            public void a() {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    public static boolean a(File file, String str) {
        return cn.jiguang.f.c.c(file, str);
    }

    private static synchronized Bundle b(Context context, int i) {
        synchronized (f.class) {
            cn.jiguang.bp.h.a("JOperateJCoreHelpergetGPSP", "getGPSP start:" + i);
            Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 91, null, null, new Object[0]);
            cn.jiguang.bp.h.a("JOperateJCoreHelper", "getGPS：" + i + ":" + onEvent);
            if (onEvent instanceof Bundle) {
                return (Bundle) onEvent;
            }
            return new Bundle();
        }
    }

    public static String b(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 6, null, null, new Object[0]);
        return onEvent instanceof String ? (String) onEvent : "";
    }

    public static boolean b() {
        return false;
    }

    public static boolean b(File file, String str) {
        return cn.jiguang.f.c.b(file, str);
    }

    public static String c() {
        return a;
    }

    public static String c(Context context) {
        Object onEvent = JCoreManager.onEvent(null, JConstants.SDK_TYPE, 92, null, null, new Object[0]);
        if (onEvent instanceof String) {
            return (String) onEvent;
        }
        return null;
    }

    public static Bundle d(Context context) {
        for (int i = 0; i < b; i++) {
            Bundle b2 = b(context, i);
            if (b2.getBoolean("isServiceProcess", false)) {
                return b2;
            }
            try {
                Thread.sleep(c);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static String e(Context context) {
        return cn.jiguang.d.a.b(context);
    }

    public static long f(Context context) {
        return cn.jiguang.d.a.f(context);
    }

    public static String g(Context context) {
        return cn.jiguang.f.a.a(context);
    }

    public static String h(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 8, null, null, new Object[0]);
        return onEvent instanceof String ? (String) onEvent : "";
    }

    public static String i(Context context) {
        return cn.jiguang.d.a.e(context);
    }

    public static Boolean j(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 82, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return (Boolean) onEvent;
        }
        return false;
    }

    public static boolean k(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 121, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return ((Boolean) onEvent).booleanValue();
        }
        return false;
    }
}
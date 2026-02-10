package cn.jiguang.s;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import cn.jiguang.api.JCoreManager;
import com.alipay.sdk.cons.c;
import com.alipay.sdk.packet.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class b {
    public static byte a(Context context) {
        try {
            Object onEvent = JCoreManager.onEvent(context, null, 100, "getPluginPlatformType", null, new Object[0]);
            if (onEvent instanceof Byte) {
                return ((Byte) onEvent).byteValue();
            }
        } catch (Throwable unused) {
        }
        return (byte) 0;
    }

    private static <T> Bundle a(cn.jiguang.ai.a<T> aVar) {
        String f = aVar.f();
        String g = aVar.g();
        boolean i = aVar.i();
        boolean j = aVar.j();
        Bundle bundle = new Bundle();
        bundle.putString("file", f);
        bundle.putString(c.e, g);
        bundle.putBoolean("multiProcess", i);
        bundle.putBoolean("encrypt", j);
        return bundle;
    }

    private static Bundle a(cn.jiguang.ak.a aVar, boolean z) {
        String a = aVar.a();
        int b = aVar.b();
        int c = aVar.c();
        boolean e = aVar.e();
        boolean f = aVar.f();
        boolean g = aVar.g();
        boolean n = aVar.n();
        boolean o = aVar.o();
        boolean h = aVar.h();
        boolean j = aVar.j();
        Bundle bundle = new Bundle();
        bundle.putString("url", a);
        bundle.putInt("connectTimeout", b);
        bundle.putInt("readTimeout", c);
        bundle.putBoolean("doOutPut", e);
        bundle.putBoolean("doInPut", f);
        bundle.putBoolean("UseCaches", g);
        bundle.putBoolean("haveRspData", n);
        bundle.putBoolean("rspDatazip", o);
        bundle.putBoolean("needErrorInput", h);
        bundle.putBoolean("needRetryIfHttpsFailed", j);
        bundle.putBoolean("isHttpPost", z);
        return bundle;
    }

    public static cn.jiguang.ak.b a(Context context, cn.jiguang.ak.a aVar, boolean z) {
        if (aVar == null) {
            return null;
        }
        try {
            Object onEvent = JCoreManager.onEvent(context, null, 100, "httpResponse", a(aVar, z), aVar.d(), aVar.l(), aVar.m(), aVar.i(), aVar.k());
            if (onEvent instanceof Object[]) {
                return a((Object[]) onEvent);
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.i("JPortraitToJcore", "httpResponse:" + th);
        }
        return null;
    }

    private static cn.jiguang.ak.b a(Object... objArr) {
        Bundle bundle = (Bundle) objArr[0];
        String string = bundle.getString("url");
        String string2 = bundle.getString("responseBody");
        int i = bundle.getInt(e.p);
        long j = bundle.getLong("expiredTime");
        boolean z = bundle.getBoolean("isInCache");
        int i2 = bundle.getInt("responseCode");
        int i3 = bundle.getInt("statusCode");
        cn.jiguang.ak.b bVar = new cn.jiguang.ak.b(string);
        bVar.a(string2);
        bVar.a((Map) objArr[1]);
        bVar.c(i);
        if (0 != j) {
            bVar.a(j);
        }
        bVar.a(z);
        bVar.a(i2);
        bVar.b(i3);
        return bVar;
    }

    public static <T> T a(Context context, cn.jiguang.ai.a<T> aVar) {
        try {
            return (T) JCoreManager.onEvent(context, null, 100, "sp_get", a(aVar), aVar.h());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object a(Context context, String str, int i) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("sdkType", str);
            bundle.putInt("cmd", i);
            return JCoreManager.onEvent(context, null, 100, "getSdkDataByCmd", bundle, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(int i) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("regProperty", i);
            Object onEvent = JCoreManager.onEvent(null, null, 100, "getSdkVersionByRegProperty", bundle, new Object[0]);
            return onEvent instanceof String ? (String) onEvent : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void a(Context context, JSONObject jSONObject) {
        try {
            JCoreManager.onEvent(context, null, 100, "dealCommandInternalDebug", null, jSONObject);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, cn.jiguang.ai.a<?>... aVarArr) {
        if (aVarArr == null || aVarArr.length <= 0) {
            return;
        }
        Bundle[] bundleArr = new Bundle[aVarArr.length];
        Object[] objArr = new Object[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            Object h = aVarArr[i].h();
            Bundle a = a(aVarArr[i]);
            objArr[i] = h;
            bundleArr[i] = a;
        }
        try {
            JCoreManager.onEvent(context, null, 100, "sp_set", null, bundleArr, objArr);
        } catch (Throwable unused) {
        }
    }

    public static void a(Thread thread, Throwable th) {
        try {
            JCoreManager.onEvent(null, null, 100, "uncaughtException", null, thread, th);
        } catch (Throwable unused) {
        }
    }

    public static boolean a() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 100, "isForeGround", null, new Object[0]);
            if (onEvent instanceof Boolean) {
                return ((Boolean) onEvent).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static <T> T b(Context context, cn.jiguang.ai.a<T> aVar) {
        try {
            return (T) JCoreManager.onEvent(context, null, 100, "sp_getWithNull", a(aVar), aVar.h());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(Context context) {
        try {
            Object onEvent = JCoreManager.onEvent(context, null, 100, "getPluginPlatformRegId", null, new Object[0]);
            return onEvent instanceof String ? (String) onEvent : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void b(Context context, JSONObject jSONObject) {
        try {
            JCoreManager.onEvent(context, null, 100, "configShareProcess", null, jSONObject);
        } catch (Throwable unused) {
        }
    }

    public static boolean b() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 100, "isOnlyVerifiSDK", null, new Object[0]);
            if (onEvent instanceof Boolean) {
                return ((Boolean) onEvent).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Pair<String, Long> c(Context context) {
        try {
            Object onEvent = JCoreManager.onEvent(context, null, 100, "getAppVersion", null, new Object[0]);
            if (onEvent instanceof Pair) {
                return (Pair) onEvent;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean c() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 100, "isSDKInit", null, new Object[0]);
            if (onEvent instanceof Boolean) {
                return ((Boolean) onEvent).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static long d() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 100, "getRegBussiness", null, new Object[0]);
            if (onEvent instanceof Long) {
                return ((Long) onEvent).longValue();
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static Map<Integer, Bundle> e() {
        try {
            Object onEvent = JCoreManager.onEvent(null, null, 100, "loadPInfo", null, new Object[0]);
            if (onEvent instanceof Map) {
                return (Map) onEvent;
            }
        } catch (Throwable unused) {
        }
        return new HashMap();
    }
}
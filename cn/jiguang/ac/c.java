package cn.jiguang.ac;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import cn.jpush.android.api.InAppSlotParams;
import com.alipay.sdk.util.l;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static JSONObject a(String str, boolean z) {
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(l.c, "1_0");
            jSONObject.put("s_type", str);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        if (r8 != r1) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
        if (r1 == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
        r5 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context) {
        boolean z;
        boolean z2;
        String c = cn.jiguang.ah.c.c(context);
        boolean b = cn.jiguang.ah.c.b(context);
        boolean z3 = false;
        int i = 1;
        if (!TextUtils.isEmpty(c)) {
            if (TextUtils.equals("ON", c)) {
                z = false;
            } else if (TextUtils.equals("OFF", c)) {
                z = false;
                z2 = false;
                if (!z) {
                    cn.jiguang.w.a.b("JWakeLocalState", "local wake state do not changed");
                    z3 = z;
                }
            } else {
                z = true;
            }
            z2 = true;
            if (!z) {
            }
        }
        cn.jiguang.w.a.b("JWakeLocalState", "lastCacheWakeState:" + c + ",userWakeupEnable:" + b + ",isNeedReport:" + z3);
        if (!z3) {
            cn.jiguang.w.a.b("JWakeLocalState", "do not need report local wake state");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!b) {
                i = 2;
            }
            jSONObject.put("status", i);
            cn.jiguang.ah.d.a(context, jSONObject, "aals");
            cn.jiguang.ah.d.a(context, (Object) jSONObject);
            cn.jiguang.ah.c.o(context, b ? "ON" : "OFF");
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWakeLocalState", "report local wake state failed, error:" + th.getMessage());
        }
    }

    public static void a(Context context, long j, long j2) {
        try {
            if (System.currentTimeMillis() - j2 < j) {
                cn.jiguang.w.a.b("JWakeLocalState", "not report component status business time, interval: " + j);
                return;
            }
            HashMap<String, Boolean> b = b(context);
            JSONArray jSONArray = new JSONArray();
            JSONObject a = a("activity", b.get("activity").booleanValue());
            if (a != null) {
                jSONArray = jSONArray.put(a);
            }
            JSONObject a2 = a(NotificationCompat.CATEGORY_SERVICE, b.get(NotificationCompat.CATEGORY_SERVICE).booleanValue());
            if (a2 != null) {
                jSONArray = jSONArray.put(a2);
            }
            JSONObject a3 = a("provider", b.get("provider").booleanValue());
            if (a3 != null) {
                jSONArray = jSONArray.put(a3);
            }
            if (jSONArray.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray3 = new JSONArray();
                long currentTimeMillis = System.currentTimeMillis();
                jSONArray3.put(currentTimeMillis / 1000);
                jSONArray3.put((currentTimeMillis / 1000) + 1);
                jSONObject.put("duration", jSONArray3);
                jSONObject.put("statistics", jSONArray);
                jSONObject.put("c_type", "aacs");
                jSONArray2.put(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("slice_index", 1);
                jSONObject2.put("slice_count", 1);
                jSONObject2.put("data", jSONArray2);
                jSONObject2.put(InAppSlotParams.SLOT_KEY.SEQ, UUID.randomUUID().toString());
                cn.jiguang.ah.d.a(context, jSONObject2, "collect_statistic");
                cn.jiguang.ah.d.a(context, (Object) jSONObject2);
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWakeLocalState", "reportWakeComponentsState failed, " + th.getMessage());
        }
    }

    private static HashMap<String, Boolean> b(Context context) {
        HashMap<String, Boolean> hashMap = new HashMap<>();
        String packageName = context.getPackageName();
        Intent intent = new Intent();
        intent.setClassName(packageName, "cn.jpush.android.service.DActivity");
        Intent intent2 = new Intent();
        intent2.setClassName(packageName, "cn.jpush.android.service.BActivity");
        boolean z = false;
        boolean a = cn.jiguang.af.a.a(context, packageName, intent, false) | cn.jiguang.af.a.a(context, packageName, intent2, false);
        hashMap.put("activity", Boolean.valueOf(a));
        PackageManager packageManager = context.getPackageManager();
        Intent intent3 = new Intent();
        intent3.setPackage(packageName);
        intent3.setAction("cn.jpush.android.intent.DaemonService");
        int i = Build.VERSION.SDK_INT;
        ResolveInfo resolveService = packageManager.resolveService(intent3, 512);
        boolean z2 = resolveService != null && resolveService.serviceInfo.exported;
        hashMap.put(NotificationCompat.CATEGORY_SERVICE, Boolean.valueOf(z2));
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(packageName + ".DownloadProvider", 512);
        if (resolveContentProvider != null && resolveContentProvider.exported) {
            z = true;
        }
        hashMap.put("provider", Boolean.valueOf(z));
        cn.jiguang.w.a.b("JWakeLocalState", "check w component status, activity[" + a + "]-service[" + z2 + "]-provider[" + z + "]");
        return hashMap;
    }
}
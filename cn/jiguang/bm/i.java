package cn.jiguang.bm;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.BuildConfig;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class i {
    public static boolean a = true;
    public static boolean b = true;
    private static long c = 0;
    private static long d = 0;
    private static final Object e = new Object();
    private static final Object f = new Object();
    private static final Object g = new Object();
    private static JSONObject h = null;
    private static JSONObject i = null;
    private static List<String> j = null;
    private static int k = 10;
    private static int l = 0;
    private static int m = 50;
    private static JSONArray n = null;
    private static JSONArray o = null;
    private static boolean p = false;
    private static String q;
    private static String r;

    public static Object a(Context context, Bundle bundle) {
        Bundle bundle2;
        String str;
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("lifecycle_name");
        String string2 = bundle.getString("activity_name");
        String str2 = string2 + "_" + bundle.getInt("activity_hash");
        Intent intent = (Intent) bundle.getParcelable("activity_intent");
        cn.jiguang.bp.h.a("JOperateReport", "lifecycle_name:" + string);
        cn.jiguang.bp.h.a("JOperateReport", "activity_name:" + string2);
        cn.jiguang.bp.h.a("JOperateReport", "activity_intent:" + intent);
        if ("onActivityStarted".equals(string)) {
            a(context, intent);
            bundle2 = new Bundle();
            bundle2.putString(com.alipay.sdk.packet.e.p, "start");
            bundle2.putString("eventNameKey", str2);
            bundle2.putString("eventName", "jg_app_viewscreen");
        } else {
            if ("onActivityResumed".equals(string)) {
                a(context, intent);
                bundle2 = new Bundle();
                str = "resume";
            } else if (!"onActivityPaused".equals(string)) {
                if ("onActivityStopped".equals(string)) {
                    bundle2 = new Bundle();
                    bundle2.putString(com.alipay.sdk.packet.e.p, "end");
                    bundle2.putString("eventNameKey", str2);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("jg_activity", string2);
                    } catch (Throwable unused) {
                    }
                    bundle2.putString("event_property", jSONObject.toString());
                }
                return null;
            } else {
                bundle2 = new Bundle();
                str = "pause";
            }
            bundle2.putString(com.alipay.sdk.packet.e.p, str);
            bundle2.putString("eventNameKey", str2);
        }
        a(context, bundle2, false);
        return null;
    }

    public static Object a(Context context, Bundle bundle, boolean z) {
        try {
            String string = bundle.getString(com.alipay.sdk.packet.e.p);
            String string2 = bundle.getString("eventNameKey");
            if ("start".equals(string)) {
                cn.jiguang.bp.c.a().a(bundle.getString("eventName"), string2);
            } else if ("pause".equals(string)) {
                cn.jiguang.bp.c.a().a(string2);
            } else if ("resume".equals(string)) {
                cn.jiguang.bp.c.a().b(string2);
            } else if ("end".equals(string)) {
                cn.jiguang.bp.c.a().a(context, z, string2, c(bundle.getString("event_property")));
            } else if ("remove".equals(string)) {
                cn.jiguang.bp.c.a().c(string2);
            } else if ("clear".equals(string)) {
                cn.jiguang.bp.c.a().b();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static JSONObject a(Context context, int i2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            long f2 = f.f(context);
            String c2 = cn.jiguang.bp.g.c(context);
            jSONObject.put("uid", f2);
            jSONObject.put("cuid", c2);
            jSONObject.put(com.alipay.sdk.packet.e.p, i2);
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("random_id", UUID.randomUUID());
            jSONObject.put("peripheralProperty", b(context, z));
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateReport", "peripheralProperty:", th);
        }
        return jSONObject;
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        if (jSONObject2 == null) {
            jSONObject3 = new JSONObject();
        } else {
            try {
                jSONObject3 = new JSONObject(jSONObject2.toString());
            } catch (Throwable unused) {
                jSONObject3 = new JSONObject();
            }
        }
        if (jSONObject == null) {
            jSONObject4 = new JSONObject();
        } else {
            try {
                jSONObject4 = new JSONObject(jSONObject.toString());
            } catch (Throwable unused2) {
                jSONObject4 = new JSONObject();
            }
        }
        Iterator<String> keys = jSONObject4.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                jSONObject3.put(next, jSONObject4.get(next));
            } catch (Throwable unused3) {
            }
        }
        return jSONObject3;
    }

    private static void a(int i2, String str, JSONObject jSONObject, JSONObject jSONObject2, Context context) {
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", str);
            jSONObject.put("jg_data_source", BuildConfig.DEVICE_TYPE);
            jSONObject.put("jg_is_first_day", cn.jiguang.bp.g.j(context) ? 1 : 0);
            jSONObject.put("jg_data_source_id", cn.jiguang.bp.g.e(context));
            jSONObject.put("jg_brand", Build.BRAND);
            JSONObject jSONObject4 = h;
            if (jSONObject4 != null) {
                jSONObject = a(jSONObject4, jSONObject);
            }
            jSONObject3.put("value", jSONObject);
            jSONObject2.put("event", jSONObject3);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        c(context, "jg_app_cuid", new JSONObject());
    }

    public static void a(final Context context, Intent intent) {
        String queryParameter;
        String scheme;
        String host;
        cn.jiguang.bp.h.a("JOperateReport", "setReportDebug intent:" + intent);
        if (p || intent == null) {
            return;
        }
        Uri data = intent.getData();
        cn.jiguang.bp.h.a("JOperateReport", "setReportDebug data:" + data);
        if (data == null || (queryParameter = data.getQueryParameter(JThirdPlatFormInterface.KEY_TOKEN)) == null || (scheme = data.getScheme()) == null || (host = data.getHost()) == null || !"joperate_debug".equals(host)) {
            return;
        }
        cn.jiguang.bp.h.b("JOperateReport", "setReportDebug intent:" + intent);
        if (cn.jiguang.bp.g.a(context) + cn.jiguang.bp.g.b(context) <= 0) {
            cn.jiguang.bp.h.g("JOperateReport", "There is no CUID now, please wait a while and try again！");
            return;
        }
        p = true;
        r = queryParameter;
        q = scheme;
        cn.jiguang.bp.h.a("JOperateReport", "setReportDebug mToken:" + r);
        cn.jiguang.bp.h.a("JOperateReport", "setReportDebug mScheme:" + q);
        f.a(new Runnable() { // from class: cn.jiguang.bm.i.4
            @Override // java.lang.Runnable
            public void run() {
                i.g(context, i.h(context, 0, "jg_debug", new JSONObject(), false));
            }
        }, new int[0]);
    }

    public static void a(Context context, Bundle bundle, Set<String> set) {
        a(context, bundle.getString("event_id"), c(bundle.getString("event_property")), set);
    }

    private static void a(Context context, String str, JSONObject jSONObject, Set<String> set) {
        d(context, 1, str, jSONObject, false);
    }

    private static void a(Context context, String str, JSONObject jSONObject, boolean z) {
        d(context, 0, str, jSONObject, z);
    }

    private static void a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            for (Map.Entry<String, cn.jiguang.bn.a> entry : a.a(context).b()) {
                jSONObject4.put(entry.getKey(), entry.getValue().b());
            }
            d.a(context, a.a(context).c().toString());
            jSONObject3.put("value", jSONObject4);
            jSONObject2.put("userProperties", jSONObject3);
        } catch (Throwable unused) {
        }
    }

    public static synchronized void a(Context context, boolean z) {
        synchronized (i.class) {
            if (0 != c) {
                return;
            }
            if (z) {
                return;
            }
            if (context.getPackageName().equals(f.g(context))) {
                c = System.currentTimeMillis();
                if (cn.jiguang.bp.g.i(context)) {
                    d = System.currentTimeMillis();
                    cn.jiguang.bp.g.a(context, false);
                    c(context, "jg_app_active", new JSONObject());
                }
            }
        }
    }

    public static void a(Bundle bundle) {
        StringBuilder sb;
        String str;
        if (bundle != null) {
            int i2 = bundle.getInt("interval", 10);
            if (i2 >= 0) {
                k = i2;
                sb = new StringBuilder();
                str = "set report interval success, interval:";
            } else {
                sb = new StringBuilder();
                str = "set report interval fail, interval:";
            }
            sb.append(str);
            sb.append(i2);
            cn.jiguang.bp.h.b("JOperateReport", sb.toString());
        }
    }

    public static void a(JSONObject jSONObject, JSONArray jSONArray) {
        if (jSONObject == null) {
            i = null;
            j = null;
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            cn.jiguang.bp.h.a("JOperateReport", "set notification :" + jSONObject.toString());
            List asList = Arrays.asList("jg_msg_id", "jg_task_id", "jg_plan_id");
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (asList.contains(next)) {
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
            i = jSONObject2;
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (jSONArray == null) {
            j = null;
            return;
        }
        j = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                j.add(jSONArray.getString(i2));
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
    }

    private static boolean a(String str) {
        return "jg_app_active".equals(str) || "jg_app_cuid".equals(str);
    }

    private static JSONArray b(String str) {
        String[] split;
        JSONArray jSONArray = new JSONArray();
        if (str != null && (split = str.split("\n")) != null) {
            for (int i2 = 0; i2 < split.length; i2++) {
                cn.jiguang.bp.h.a("JOperateReport", "getOldReportData file:" + i2 + ":" + split[i2]);
                try {
                    if (!TextUtils.isEmpty(split[i2])) {
                        jSONArray.put(new JSONObject(split[i2]));
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public static JSONObject b(Context context, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject c2 = c(context, z);
            if (c2 != null) {
                jSONObject = c2;
            }
            cn.jiguang.bp.h.a("JOperateReport", "getJsonPeripheralPropertyAll:" + jSONObject);
            jSONObject.put("jg_launch_first", (d > 0L ? 1 : (d == 0L ? 0 : -1)) != 0 ? 1 : 0);
            jSONObject.put("jg_launch_background", b ? 1 : 0);
            jSONObject.put("jg_event_duration", (System.currentTimeMillis() - c) / 1000);
            jSONObject.put("jg_org_id", cn.jiguang.bp.g.d(context));
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateReport", "getJsonPeripheralProperty:", th);
        }
        return jSONObject;
    }

    public static void b(Context context) {
        b = false;
        j(context);
    }

    public static void b(Context context, Bundle bundle) {
        a(context, bundle.getString("event_id"), c(bundle.getString("event_property")), (Set<String>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                jSONArray.getJSONObject(i2).getJSONObject("peripheralProperty").put("jg_org_id", cn.jiguang.bp.g.d(context));
            } catch (Throwable unused) {
                return;
            }
        }
        jSONObject.put(com.alipay.sdk.packet.e.p, "operate_event");
        jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
        jSONObject.put(com.alipay.sdk.cons.b.h, f.i(context));
        jSONObject.put("orgId", cn.jiguang.bp.g.d(context));
        jSONObject.put("data", jSONArray);
        cn.jiguang.bp.h.a("JOperateReport", "reportJcore:" + jSONObject);
        cn.jiguang.bp.h.c("JOperateReport", "report operate event: " + jSONArray.toString());
        f.a(context, jSONObject);
    }

    public static void b(Bundle bundle) {
        if (bundle != null) {
            l = bundle.getInt(com.alipay.sdk.packet.e.p, 0);
            cn.jiguang.bp.h.b("JOperateReport", "set network type: " + l);
        }
    }

    private static void b(String str, JSONObject jSONObject) {
        if ("jg_message_click".equals(str)) {
            a(jSONObject, jSONObject.optJSONArray("jg_target_event"));
        }
    }

    public static JSONObject c(Context context, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("jg_app_name", cn.jiguang.bp.a.b(context));
            jSONObject.put("jg_operate_sdk_ver", g.a(context).a());
            jSONObject.put("jg_app_version", cn.jiguang.bp.a.a(context));
            jSONObject.put("jg_app_key", f.i(context));
            if (!z) {
                jSONObject.put("jg_channel_source", f.b(context));
                jSONObject.put("jg_device_id", f.h(context));
                JSONObject a2 = f.a(context);
                int i2 = 1;
                if (a2 != null) {
                    jSONObject.put("jg_manufacturer", a2.optString("manufacturer", ""));
                    jSONObject.put("jg_devices_model", a2.optString("model", ""));
                    jSONObject.put("jg_os_language", a2.optString("language", ""));
                    jSONObject.put("jg_os_version", a2.optString("os_version", ""));
                    jSONObject.put("jg_rom_version", a2.optString("romversion", ""));
                    String[] split = a2.optString("resolution", "").split("\\*");
                    if (2 == split.length) {
                        jSONObject.put("jg_screen_width", split[0]);
                        jSONObject.put("jg_screen_height", split[1]);
                    }
                    jSONObject.put("jg_screen_size", a2.optString("screensize", ""));
                    jSONObject.put("jg_mac_address", a2.optString("mac", ""));
                    jSONObject.put("jg_time_zone", a2.optString("timezone", ""));
                }
                Bundle d2 = f.d(context);
                if (d2 != null) {
                    boolean containsKey = d2.containsKey("lat");
                    boolean containsKey2 = d2.containsKey("lot");
                    if (containsKey && containsKey2) {
                        jSONObject.put("jg_latitude", d2.getDouble("lat"));
                        jSONObject.put("jg_longitude", d2.getDouble("lot"));
                    }
                    if (d2.containsKey("wss")) {
                        jSONObject.put("jg_ssid", d2.getString("wss"));
                    }
                    String string = d2.containsKey("networkType") ? d2.getString("networkType") : "";
                    String string2 = d2.containsKey("operator") ? d2.getString("operator") : "";
                    jSONObject.put("jg_network_type", string);
                    if (!string.equals("wifi")) {
                        i2 = 0;
                    }
                    jSONObject.put("jg_wifi", i2);
                    jSONObject.put("jg_carrier", string2);
                }
            }
            jSONObject.put("jg_platform_type", PushConstants.EXTRA_APPLICATION_PENDING_INTENT);
            jSONObject.put("jg_os", BuildConfig.DEVICE_TYPE);
            String a3 = cn.jiguang.bp.a.a();
            if (a3 != null) {
                jSONObject.put("jg_os", "harmony");
                jSONObject.put("jg_os_version", a3);
            }
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateReport", "getJsonPeripheralProperty:", th);
        }
        return jSONObject;
    }

    private static JSONObject c(String str) {
        if (str == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateReport", "" + str, th);
            return new JSONObject();
        }
    }

    public static void c(Context context) {
        a(context, "jg_app_launch", new JSONObject(), true);
    }

    public static void c(Context context, Bundle bundle) {
        String string = bundle.getString("event_id");
        JSONObject c2 = c(bundle.getString("event_property"));
        b(string, c2);
        c(context, string, c2);
    }

    private static void c(Context context, String str, JSONObject jSONObject) {
        d(context, 0, str, jSONObject, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, JSONObject jSONObject) {
        String jSONObject2 = jSONObject != null ? jSONObject.toString() : null;
        if (jSONObject2 == null) {
            cn.jiguang.bp.f.a(context, jSONObject2);
            return;
        }
        cn.jiguang.bp.f.b(context, "\n" + jSONObject2);
    }

    public static void c(Bundle bundle) {
        if (bundle != null) {
            int i2 = bundle.getInt(NewHtcHomeBadger.COUNT, 0);
            if (i2 < 0 || i2 > 500) {
                cn.jiguang.bp.h.e("JOperateReport", "please set event cache count between 0-500, " + i2);
                return;
            }
            m = i2;
            cn.jiguang.bp.h.b("JOperateReport", "Successfully set event count, " + i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(String str, JSONObject jSONObject) {
        StringBuilder sb;
        String str2;
        Iterator<String> keys = jSONObject.keys();
        if (str.length() <= 256) {
            while (true) {
                if (!keys.hasNext()) {
                    break;
                }
                str = keys.next();
                if (str.length() > 256) {
                    sb = new StringBuilder();
                    str2 = "Max cannot greater than 256，key:";
                    break;
                }
                Object opt = jSONObject.opt(str);
                if (String.valueOf(opt).length() > 256) {
                    if (opt instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) opt;
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            Object opt2 = jSONArray.opt(i2);
                            if (String.valueOf(opt2).length() > 256) {
                                cn.jiguang.bp.h.e("JOperateReport", "Max cannot greater than 256，list value:" + opt2);
                                opt2 = String.valueOf(opt2).substring(0, 257);
                            }
                            jSONArray2.put(opt2);
                        }
                        try {
                            jSONObject.put(str, jSONArray2);
                        } catch (Throwable unused) {
                        }
                        return false;
                    }
                    cn.jiguang.bp.h.e("JOperateReport", "Max cannot greater than 256，value:" + opt);
                    try {
                        jSONObject.put(str, String.valueOf(opt).substring(0, 257));
                    } catch (Throwable unused2) {
                    }
                }
            }
            return false;
        }
        sb = new StringBuilder();
        str2 = "Max cannot greater than 256，eventKey:";
        sb.append(str2);
        sb.append(str);
        cn.jiguang.bp.h.g("JOperateReport", sb.toString());
        return true;
    }

    public static Object d(Context context, Bundle bundle) {
        return Boolean.valueOf(p);
    }

    public static Object d(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("properties");
        cn.jiguang.bp.h.a("JOperateReport", "set utm :" + string.toString());
        if (string == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            JSONObject jSONObject2 = new JSONObject();
            List asList = Arrays.asList("utm_source", "utm_medium", "utm_term", "utm_content", "utm_campaign");
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (asList.contains(next)) {
                    jSONObject2.put("jg_" + next, jSONObject.get(next));
                }
            }
            h = jSONObject2;
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public static void d(Context context) {
        b = true;
        c(context, "jg_app_hide", new JSONObject());
        cn.jiguang.bp.g.e(context, System.currentTimeMillis());
        cn.jiguang.bp.h.a("JOperateReport", "clear notificationProperties");
        a((JSONObject) null, (JSONArray) null);
    }

    private static void d(Context context, int i2, String str, JSONObject jSONObject, boolean z) {
        e(context, i2, str, jSONObject, z);
        f(context, i2, str, jSONObject, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context, String str, JSONObject jSONObject) {
        synchronized (f) {
            cn.jiguang.bp.h.a("JOperateReport", "newReport:" + jSONObject);
            cn.jiguang.bp.h.a("JOperateReport", "newReport reportCache:" + n);
            if (n == null) {
                JSONArray n2 = n(context);
                n = n2;
                if (n2 == null) {
                    n = new JSONArray();
                }
            }
            cn.jiguang.bp.h.a("JOperateReport", "newReport reportCache length:" + n.length());
            if (!a(str)) {
                n.put(jSONObject);
                c(context, jSONObject);
            }
            if (p(context)) {
                l(context);
                long currentTimeMillis = System.currentTimeMillis() - cn.jiguang.bp.g.g(context);
                if (n.length() > 0 && (currentTimeMillis > k * 1000 || n.length() > m)) {
                    b(context, n);
                    n = new JSONArray();
                    c(context, (JSONObject) null);
                    cn.jiguang.bp.g.h(context);
                }
            }
        }
    }

    private static void d(Context context, JSONObject jSONObject) {
        String jSONObject2 = jSONObject != null ? jSONObject.toString() : null;
        cn.jiguang.bp.h.a("JOperateReport", "setOldReportData file:" + jSONObject2);
        if (jSONObject2 == null) {
            cn.jiguang.bp.f.c(context, "");
            return;
        }
        cn.jiguang.bp.f.d(context, "\n" + jSONObject2);
    }

    public static Object e(Context context, Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString(com.alipay.sdk.packet.e.p)) == null) {
            return null;
        }
        if ("register".equals(string)) {
            cn.jiguang.bo.a.a().a(context, bundle);
        } else if ("clear".equals(string)) {
            cn.jiguang.bo.a.a().b(context, bundle);
        } else if ("unregister".equals(string)) {
            cn.jiguang.bo.a.a().c(context, bundle);
        }
        return null;
    }

    private static JSONObject e(Context context, JSONObject jSONObject) {
        try {
            long f2 = f.f(context);
            String c2 = cn.jiguang.bp.g.c(context);
            jSONObject.put("uid", f2);
            jSONObject.put("cuid", c2);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static void e(Context context) {
        m(context);
    }

    private static void e(final Context context, final int i2, final String str, final JSONObject jSONObject, final boolean z) {
        if (j != null && (str.equals("jg_message_click") || j.contains(str))) {
            final JSONObject jSONObject2 = i;
            f.a(new Runnable() { // from class: cn.jiguang.bm.i.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject b2 = cn.jiguang.bo.a.a().b(context);
                    cn.jiguang.bp.h.a("JOperateReport", "jpush report superProperties:" + b2);
                    JSONObject c2 = cn.jiguang.bo.a.a().c(context);
                    cn.jiguang.bp.h.a("JOperateReport", "jpush report dynamicSuperProperties:" + c2);
                    JSONObject a2 = i.a(jSONObject2, i.a(jSONObject, i.a(c2, b2)));
                    cn.jiguang.bp.h.a("JOperateReport", "jpush report eventKey:" + str);
                    if (a2.length() > 500) {
                        cn.jiguang.bp.h.g("JOperateReport", "Max cannot greater than 500，Number of attributes");
                    } else if (i.c(str, a2)) {
                    } else {
                        JSONObject h2 = i.h(context, i2, str, a2, z);
                        cn.jiguang.bp.h.a("JOperateReport", "jpush report jsonObject:" + h2);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(h2);
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put(com.alipay.sdk.packet.e.p, "conversion_event");
                            jSONObject3.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
                            jSONObject3.put(com.alipay.sdk.cons.b.h, f.i(context));
                            jSONObject3.put("orgId", cn.jiguang.bp.g.d(context));
                            jSONObject3.put("data", jSONArray);
                            cn.jiguang.bp.h.a("JOperateReport", "jpush operate reportJcore:" + jSONObject3);
                            cn.jiguang.bp.h.c("JOperateReport", "report jpush event: " + jSONArray.toString());
                            f.a(context, jSONObject3);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }, new int[0]);
            return;
        }
        cn.jiguang.bp.h.a("JOperateReport", "it isn't jpush report event: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Context context, String str, JSONObject jSONObject) {
        synchronized (e) {
            cn.jiguang.bp.h.a("JOperateReport", "oldReport:" + jSONObject);
            cn.jiguang.bp.h.a("JOperateReport", "oldReport reportCacheOld:" + o);
            long currentTimeMillis = System.currentTimeMillis();
            if (o == null) {
                JSONArray o2 = o(context);
                o = o2;
                if (o2 == null) {
                    o = new JSONArray();
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                cn.jiguang.bp.h.d("JOperateReport", "oldReport getOldReportData time:" + (currentTimeMillis2 - currentTimeMillis));
            }
            cn.jiguang.bp.h.a("JOperateReport", "oldReport reportCacheOld:" + o.toString().length());
            cn.jiguang.bp.h.a("JOperateReport", "oldReport reportCacheOld length:" + o.length());
            if (jSONObject != null) {
                if (o.length() > 1000) {
                    cn.jiguang.bp.h.d("JOperateReport", "oldReport Just the first 1,000.");
                    return;
                }
                if (!a(str)) {
                    o.put(jSONObject);
                    d(context, jSONObject);
                }
                long currentTimeMillis3 = System.currentTimeMillis();
                cn.jiguang.bp.h.a("JOperateReport", "oldReport save time:" + (currentTimeMillis3 - currentTimeMillis));
            } else if (p(context)) {
                l(context);
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < o.length(); i2++) {
                    JSONObject optJSONObject = o.optJSONObject(i2);
                    if (optJSONObject != null) {
                        try {
                            String optString = optJSONObject.getJSONObject("event").optString("id");
                            if (a.a(context).a(optString)) {
                                jSONArray.put(f(context, e(context, optJSONObject)));
                                if (jSONArray.length() == 50) {
                                    b(context, jSONArray);
                                    jSONArray = new JSONArray();
                                }
                            } else {
                                cn.jiguang.bp.h.a("JOperateReport", "oldReport no hasEventKey:" + optString);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (jSONArray.length() > 0) {
                    b(context, jSONArray);
                    new JSONArray();
                }
                d(context, (JSONObject) null);
                o = null;
                long currentTimeMillis4 = System.currentTimeMillis();
                cn.jiguang.bp.h.d("JOperateReport", "oldReport send time:" + (currentTimeMillis4 - currentTimeMillis));
            }
        }
    }

    private static JSONObject f(Context context, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("event");
            JSONObject optJSONObject = jSONObject2.optJSONObject("value");
            a(context, optJSONObject, jSONObject);
            a(jSONObject2.optInt(com.alipay.sdk.packet.e.p), jSONObject2.optString("id"), optJSONObject, jSONObject, context);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static void f(Context context) {
        g(context);
    }

    private static void f(final Context context, final int i2, final String str, final JSONObject jSONObject, final boolean z) {
        final JSONObject jSONObject2 = i;
        f.a(new Runnable() { // from class: cn.jiguang.bm.i.2
            @Override // java.lang.Runnable
            public void run() {
                if (cn.jiguang.bp.g.m(context)) {
                    cn.jiguang.bp.h.a("JOperateReport", "report JOpetate Off");
                    return;
                }
                JSONObject b2 = cn.jiguang.bo.a.a().b(context);
                cn.jiguang.bp.h.a("JOperateReport", "report superProperties:" + b2);
                JSONObject c2 = cn.jiguang.bo.a.a().c(context);
                cn.jiguang.bp.h.a("JOperateReport", "report dynamicSuperProperties:" + c2);
                JSONObject a2 = i.a(jSONObject2, i.a(jSONObject, i.a(c2, b2)));
                cn.jiguang.bp.h.a("JOperateReport", "report eventKey:" + str);
                cn.jiguang.bp.h.a("JOperateReport", "report jsonObject:" + a2);
                if (a2.length() > 500) {
                    cn.jiguang.bp.h.g("JOperateReport", "Max cannot greater than 500，Number of attributes");
                } else if (i.c(str, a2)) {
                } else {
                    boolean k2 = i.k(context);
                    cn.jiguang.bp.h.a("JOperateReport", "hasVersion:" + k2 + ", isSaveWake:" + z + ", eventKey:" + str);
                    i.g(context, i2, str, a2, z);
                    if (!k2 || z) {
                        i.e(context, str, i.i(context, i2, str, a2, z));
                        return;
                    }
                    i.e(context, null, null);
                    if (!a.a(context).a(str)) {
                        cn.jiguang.bp.h.a("JOperateReport", "report no hasEventKey:" + str);
                    } else if (i.p) {
                        i.g(context, i.h(context, i2, str, a2, z));
                    } else {
                        i.d(context, str, i.h(context, i2, str, a2, z));
                    }
                }
            }
        }, new int[0]);
    }

    public static void g(Context context) {
        cn.jiguang.bp.h.a("JOperateReport", "sendNotificationPermissions");
        int a2 = cn.jiguang.bp.i.a(context);
        if (a2 == cn.jiguang.bp.g.a(context, -1)) {
            cn.jiguang.bp.h.a("JOperateReport", "sendNotificationPermissions enabled == integer : " + a2);
            return;
        }
        cn.jiguang.bp.g.b(context, a2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("jg_date_time", System.currentTimeMillis());
        } catch (Throwable unused) {
        }
        c(context, 1 == a2 ? "jg_notification_state_on" : "jg_notification_state_off", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Context context, int i2, String str, JSONObject jSONObject, boolean z) {
        synchronized (g) {
            if ("jg_app_active".equals(str)) {
                cn.jiguang.bp.f.g(context, i(context, i2, str, jSONObject, z).toString());
            } else if ("jg_app_cuid".equals(str)) {
                cn.jiguang.bp.g.f(context, h(context, i2, str, jSONObject, z).toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(final Context context, final JSONObject jSONObject) {
        if (p) {
            f.a(new Runnable() { // from class: cn.jiguang.bm.i.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(com.alipay.sdk.packet.e.p, "operate_event");
                        jSONObject2.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
                        jSONObject2.put(com.alipay.sdk.cons.b.h, f.i(context));
                        jSONObject2.put("orgId", cn.jiguang.bp.g.d(context));
                        JSONArray jSONArray = new JSONArray();
                        jSONObject2.put("data", jSONArray);
                        jSONObject2.put("scheme", i.q);
                        jSONObject2.put(JThirdPlatFormInterface.KEY_TOKEN, i.r);
                        jSONObject2.put(com.alipay.sdk.sys.a.f, f.i(context));
                        jSONArray.put(jSONObject);
                        cn.jiguang.bp.h.a("JOperateReport", "reportDebug jsonObject:" + jSONObject2);
                        String a2 = cn.jiguang.bp.e.a(context, jSONObject2);
                        cn.jiguang.bp.h.a("JOperateReport", "reportDebug sendDebugReport re:" + a2);
                    } catch (Throwable unused) {
                    }
                }
            }, new int[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject h(Context context, int i2, String str, JSONObject jSONObject, boolean z) {
        JSONObject a2 = a(context, i2, z);
        try {
            a(context, jSONObject, a2);
            a(i2, str, jSONObject, a2, context);
        } catch (Throwable unused) {
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject i(Context context, int i2, String str, JSONObject jSONObject, boolean z) {
        JSONObject a2 = a(context, i2, z);
        try {
            a(i2, str, jSONObject, a2, context);
        } catch (Throwable unused) {
        }
        return a2;
    }

    private static void j(Context context) {
        if (!a) {
            c(context, "jg_app_show", new JSONObject());
            return;
        }
        a = false;
        c(context, "jg_app_launch", new JSONObject());
        if (cn.jiguang.bp.g.p(context) > 0) {
            c(context, "jg_app_end", new JSONObject());
            cn.jiguang.bp.g.e(context, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(Context context) {
        long a2 = cn.jiguang.bp.g.a(context);
        long b2 = cn.jiguang.bp.g.b(context);
        cn.jiguang.bp.h.a("JOperateReport", "userVersion:" + a2);
        cn.jiguang.bp.h.a("JOperateReport", "eventVersion:" + b2);
        return a2 + b2 > 0;
    }

    private static void l(Context context) {
        synchronized (g) {
            if (k(context)) {
                String e2 = cn.jiguang.bp.f.e(context);
                if (!TextUtils.isEmpty(e2)) {
                    if (a.a(context).a("jg_app_active")) {
                        try {
                            b(context, new JSONArray().put(f(context, e(context, new JSONObject(e2)))));
                        } catch (Throwable unused) {
                        }
                        cn.jiguang.bp.f.g(context, null);
                    } else {
                        cn.jiguang.bp.h.a("JOperateReport", "report no hasEventKey::jg_app_active");
                    }
                }
                String l2 = cn.jiguang.bp.g.l(context);
                if (!TextUtils.isEmpty(l2)) {
                    if (a.a(context).a("jg_app_cuid")) {
                        try {
                            b(context, new JSONArray().put(new JSONObject(l2)));
                        } catch (Throwable unused2) {
                        }
                        cn.jiguang.bp.g.f(context, null);
                    } else {
                        cn.jiguang.bp.h.a("JOperateReport", "report no hasEventKey::jg_app_cuid");
                    }
                }
            }
        }
    }

    private static void m(final Context context) {
        if (p(context)) {
            f.a(new Runnable() { // from class: cn.jiguang.bm.i.3
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (i.f) {
                        if (i.n == null) {
                            JSONArray unused = i.n = i.n(context);
                            if (i.n == null) {
                                JSONArray unused2 = i.n = new JSONArray();
                            }
                        }
                        cn.jiguang.bp.h.a("JOperateReport", "flush event length:" + i.n.length());
                        i.b(context, i.n);
                        JSONArray unused3 = i.n = new JSONArray();
                        i.c(context, (JSONObject) null);
                        cn.jiguang.bp.g.h(context);
                    }
                }
            }, new int[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONArray n(Context context) {
        return b(cn.jiguang.bp.f.a(context));
    }

    private static JSONArray o(Context context) {
        return b(cn.jiguang.bp.f.b(context));
    }

    private static boolean p(Context context) {
        String str;
        Bundle d2 = f.d(context);
        if (d2 == null) {
            cn.jiguang.bp.h.a("JOperateReport", "we can't get network type");
            return true;
        }
        String string = d2.containsKey("networkType") ? d2.getString("networkType") : "";
        cn.jiguang.bp.h.a("JOperateReport", "Current reporting network type is " + l + ", current is " + string);
        if (l == 1 && !string.equals("wifi")) {
            str = "Current reporting network type is WiFi, but current network isn't, Cancelly report";
        } else if (l == 2 && (string.equals("wifi") || string.equals(EnvironmentCompat.MEDIA_UNKNOWN))) {
            str = "Current reporting network type is WWAN, but current network isn't, Cancelly report";
        } else if (l != 3) {
            return true;
        } else {
            str = "Current reporting network type is none, Cancelly report";
        }
        cn.jiguang.bp.h.b("JOperateReport", str);
        return false;
    }
}
package cn.jiguang.bk;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private static AtomicBoolean a;
    private static String b;
    private static String c;

    public static Object a(Context context) {
        String str;
        String str2 = null;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(b)) {
                try {
                    return new JSONObject(b);
                } catch (Throwable unused) {
                }
            }
            cn.jiguang.cc.a a2 = cn.jiguang.cc.a.a(context);
            jSONObject.put("android_id", a2.i);
            jSONObject.put("manufacturer", a2.l);
            jSONObject.put("model", a2.c);
            Object a3 = cn.jiguang.c.b.a(context);
            if (a3 instanceof JSONObject) {
                cn.jiguang.bq.d.c("JAppListProbeHelper", "transfer dev info succeed");
                JSONArray jSONArray = ((JSONObject) a3).getJSONArray("sim_slots");
                String str3 = "";
                String str4 = str3;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2 != null) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = jSONObject2.optString("imei", "");
                            if (!TextUtils.isEmpty(str3)) {
                                jSONObject.put("imei1", str3);
                            }
                        } else {
                            str4 = jSONObject2.optString("imei", "");
                            if (!TextUtils.isEmpty(str4)) {
                                jSONObject.put("imei2", str4);
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4)) {
                    jSONObject.put("imei1", a2.p);
                }
                jSONObject.put("os_version", ((JSONObject) a3).optString("os_version", ""));
                jSONObject.put("language", ((JSONObject) a3).optString("language", ""));
                try {
                    str = jSONObject.getJSONObject("ids").optString("joad", "");
                    try {
                        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(c)) {
                            str = c;
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    str = "";
                }
                if (TextUtils.isEmpty(str)) {
                    str2 = null;
                    Object a4 = cn.jiguang.bx.e.a(context, "get_all_ids", null);
                    if (a4 != null && (a4 instanceof JSONObject)) {
                        str = ((JSONObject) a4).optString("joad", "");
                        c = str;
                        cn.jiguang.bq.d.c("JAppListProbeHelper", "transfer ids single, ids: " + str);
                    }
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("joad", str);
                }
            }
            if (!jSONObject.toString().equals("{}")) {
                str2 = jSONObject.toString();
            }
            b = str2;
            cn.jiguang.bq.d.c("JAppListProbeHelper", "force dev info " + jSONObject.toString());
        } catch (Throwable unused4) {
        }
        return jSONObject;
    }

    public static void a(Context context, JSONObject jSONObject) {
        if (context == null || jSONObject == null) {
            cn.jiguang.bq.d.i("JAppListProbeHelper", "unexpected error, context: " + context + ", contentJson: " + jSONObject);
            return;
        }
        boolean optBoolean = jSONObject.optBoolean("use_config");
        context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putBoolean("can_req_config", optBoolean).apply();
        a = new AtomicBoolean(optBoolean);
        cn.jiguang.bq.d.f("JAppListProbeHelper", "handle probe switch cmd, use_config: " + optBoolean);
    }
}
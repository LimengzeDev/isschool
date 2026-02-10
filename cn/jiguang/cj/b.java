package cn.jiguang.cj;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.bq.d;
import cn.jiguang.internal.JConstants;
import com.alipay.sdk.cons.c;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class b {
    public static String a(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            return i == 0 ? applicationInfo.nonLocalizedLabel != null ? applicationInfo.nonLocalizedLabel.toString() : context.getPackageManager().getApplicationLabel(applicationInfo).toString() : context.getString(i);
        } catch (Exception e) {
            d.a("SentryUtils", "Error getting application name.", e);
            return null;
        }
    }

    public static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.contains("cn.jpush.im") ? "JMessage" : str.contains("cn.jiguang.analytics") ? "JAnalysis" : str.contains("cn.jiguang.share") ? "JShare" : (str.contains("cn.jiguang.union.ads") || str.contains("cn.jiguang.ads")) ? "JAd" : str.contains("cn.jiguang.verifysdk") ? "JVerification" : str.contains("cn.jiguang.jmlinksdk") ? "JMlink" : str.contains("cn.jiguang.junion") ? "JUnion" : str.contains("cn.jiguang.portrait") ? "JPortrait" : (str.contains("cn.jpush.android") || str.contains("cn.jpush")) ? "JPush" : (str.contains("cn.jiguang.common") || str.contains("cn.jiguang")) ? JConstants.SDK_TYPE : "";
    }

    public static JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(c.e, "sentry.java.android");
            jSONObject.put("version", "5.0.1");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(c.e, "maven:io.sentry:sentry");
            jSONObject2.put("version", "5.0.1");
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(c.e, "maven:io.sentry:sentry-android-core");
            jSONObject3.put("version", "5.0.1");
            jSONArray.put(jSONObject3);
            jSONObject.put("packages", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            d.a("SentryUtils", "Error getting SDK version.", e);
            return null;
        }
    }

    public static boolean a(long j, long j2) {
        try {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd  HH:mm:ss");
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd  HH:mm:ss");
            Long l = new Long(j);
            Long l2 = new Long(j2);
            calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(l)));
            calendar2.setTime(simpleDateFormat2.parse(simpleDateFormat2.format(l2)));
            return a(calendar, calendar2);
        } catch (Throwable unused) {
            return true;
        }
    }

    private static boolean a(Calendar calendar, Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            return true;
        }
        return calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static JSONObject b(Context context) {
        try {
            Object a = cn.jiguang.bl.a.a(context, "sentry_getDevice", null, null);
            if (a instanceof JSONObject) {
                return (JSONObject) a;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static JSONObject c(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            Pair<String, Long> d = cn.jiguang.bk.a.d(context);
            jSONObject.put("app_build", Long.toString(((Long) d.second).longValue()));
            jSONObject.put("app_identifier", cn.jiguang.f.a.c(context));
            jSONObject.put("app_name", a(context));
            jSONObject.put("app_start_time", cn.jiguang.a.a.h);
            jSONObject.put("app_version", d.first);
            return jSONObject;
        } catch (JSONException e) {
            d.a("SentryUtils", "Error getting App.", e);
            return null;
        }
    }

    public static JSONObject d(Context context) {
        try {
            Object a = cn.jiguang.bl.a.a(context, "sentry_getOperatingSystem", null, null);
            if (a instanceof JSONObject) {
                return (JSONObject) a;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static JSONObject e(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            String a = cn.jiguang.bk.a.a(context);
            String b = cn.jiguang.d.a.b(context);
            jSONObject.put("id", a + "|" + b);
            return jSONObject;
        } catch (JSONException e) {
            d.a("SentryUtils", "Error getting user.", e);
            return null;
        }
    }
}
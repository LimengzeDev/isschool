package cn.jpush.android.helper;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import com.alipay.sdk.util.l;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    public static void a(Context context, String str, byte b, String str2) {
        if (!TextUtils.isEmpty(str)) {
            a(str, "", b, 1000L, context, str2, null);
            return;
        }
        Logger.ee("JPushReportHelper", "The msgId is not valid - " + str);
    }

    public static void a(Context context, String str, long j, int i) {
        a(str, e.a(i, j), (String) null, context);
    }

    public static void a(Context context, JSONObject jSONObject) {
        if (context == null) {
            throw new IllegalArgumentException("NULL context");
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        Logger.d("JPushReportHelper", "action:reportOperation - content:" + jSONObject.toString());
        JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 14, null, null, jSONObject);
    }

    public static void a(Context context, boolean z) {
        try {
            Logger.d("JPushReportHelper", "report smartp :" + z);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.alipay.sdk.packet.e.p, "smartp");
            jSONObject2.put("status", z ? 1 : 2);
            jSONObject.put("data", jSONObject2);
            JCoreHelper.fillBase(context, jSONObject, "collect_statu");
            a(context, jSONObject);
        } catch (Throwable th) {
            Logger.w("JPushReportHelper", "report smartp_statu failed, error:" + th.getMessage());
        }
    }

    public static void a(String str, long j, Context context) {
        a(str, j, (String) null, context);
    }

    public static void a(String str, long j, String str2, Context context) {
        if (context == null) {
            Logger.d("JPushReportHelper", "context did not init, return");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("action:reportActionResult - messageId: " + str + ", code: " + j + "-" + e.a(j));
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append("， report content: " + str2);
        }
        String c = cn.jpush.android.d.d.c(str);
        if (!TextUtils.isEmpty(c)) {
            stringBuffer.append("， report jData:" + c);
        }
        Logger.d("JPushReportHelper", stringBuffer.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, str);
            jSONObject.put(l.c, j);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("data", str2);
            }
            if (!TextUtils.isEmpty(c)) {
                jSONObject.put("_j_data_", c);
            }
            JSONObject fillBase = JCoreHelper.fillBase(context, jSONObject, "msg_status");
            if (fillBase != null) {
                fillBase.put(com.alipay.sdk.packet.e.p, "msg_status");
                a(context, fillBase);
                return;
            }
            Logger.ww("JPushReportHelper", "report msg json is null, code: " + j);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2, byte b, long j, Context context) {
        a(str, str2, b, j, context, null, null);
    }

    public static void a(String str, String str2, byte b, long j, Context context, String str3, String str4) {
        if (context == null) {
            Logger.d("JPushReportHelper", "context did not init, return");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("action:reportThirdSDKMsgActionResult - messageId: " + str + ", code: " + j);
        if (!TextUtils.isEmpty(str4)) {
            stringBuffer.append("， report content: " + str4);
        }
        String c = cn.jpush.android.d.d.c(str);
        if (TextUtils.isEmpty(c) && !TextUtils.isEmpty(str3)) {
            try {
                c = new JSONObject(str3).optString("_j_data_", "");
                Logger.d("JPushReportHelper", "get jdata from third push msg:" + c);
            } catch (Throwable th) {
                Logger.d("JPushReportHelper", "get jdata from third push msg error:" + th.getMessage());
            }
        }
        if (!TextUtils.isEmpty(c)) {
            stringBuffer.append("， report jData:" + c);
        }
        Logger.d("JPushReportHelper", stringBuffer.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, str);
            jSONObject.put("tmsg_id", str2);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("data", str4);
            }
            jSONObject.put(l.c, j);
            jSONObject.put("sdk_type", (int) b);
            if (!TextUtils.isEmpty(c)) {
                jSONObject.put("_j_data_", c);
            }
            JSONObject fillBase = JCoreHelper.fillBase(context, jSONObject, "third_msg_status");
            if (fillBase != null) {
                fillBase.put(com.alipay.sdk.packet.e.p, "third_msg_status");
                a(context, fillBase);
                return;
            }
            Logger.ww("JPushReportHelper", "report third sdk msg json is null, code: " + j);
        } catch (Throwable unused) {
        }
    }

    public static boolean a(Context context, Map<String, Integer> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            JCoreHelper.fillBase(context, jSONObject, "api_record");
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getValue().intValue() != 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("method", entry.getKey());
                    jSONObject2.put(NewHtcHomeBadger.COUNT, entry.getValue());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("record_list", jSONArray);
            a(context, jSONObject);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }
}
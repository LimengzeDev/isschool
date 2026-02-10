package cn.jiguang.bj;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import org.json.JSONObject;

public class a {
    public static JSONObject a(Context context) {
        try {
            Object a = f.a(context, JConstants.SDK_TYPE, 101, null, null, new Object[0]);
            if (a instanceof JSONObject) {
                return (JSONObject) a;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.bi.b.e("JDeviceHelper", "getDInfo exception: " + th.getMessage());
            return null;
        }
    }
}
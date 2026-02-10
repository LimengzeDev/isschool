package com.tencent.tbs.one.impl.a;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class f {
    public static JSONObject a(Map map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Object obj : map.keySet()) {
                a(jSONObject, obj.toString(), map.get(obj));
            }
        }
        return jSONObject;
    }

    public static <T> void a(JSONObject jSONObject, String str, T t) {
        try {
            jSONObject.put(str, t);
        } catch (JSONException unused) {
        }
    }
}
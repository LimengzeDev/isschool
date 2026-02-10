package cn.jpush.android.t;

import cn.jpush.android.helper.Logger;
import org.json.JSONObject;

public class b {
    public String a;
    public String b;
    public long c;

    public static b a(String str, String str2, long j) {
        b bVar = new b();
        bVar.a = str;
        bVar.b = str2;
        bVar.c = j;
        return bVar;
    }

    public static b a(JSONObject jSONObject) {
        if (jSONObject != null) {
            b bVar = new b();
            bVar.a = jSONObject.optString("tpl_id");
            bVar.b = jSONObject.optString("tpl_file_name");
            bVar.c = jSONObject.optLong("tpl_recent_use_time");
            return bVar;
        }
        return null;
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tpl_id", this.a);
            jSONObject.put("tpl_file_name", this.b);
            jSONObject.put("tpl_recent_use_time", this.c);
            return jSONObject;
        } catch (Throwable th) {
            Logger.w("InAppTemplate", "notify inapp toJSON failed. " + th.getMessage());
            return null;
        }
    }
}
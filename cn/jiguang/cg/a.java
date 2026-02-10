package cn.jiguang.cg;

import android.content.Context;
import cn.jiguang.bq.d;
import cn.jiguang.d.b;
import com.coremedia.iso.boxes.UserBox;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class a {
    private static String b = UUID.randomUUID().toString();
    private String a;
    private String c = UUID.randomUUID().toString();
    private long d;

    public a(Context context, String str) {
        this.a = str;
        this.d = context == null ? System.currentTimeMillis() : b.b(context);
    }

    public abstract JSONObject a();

    public JSONObject b() {
        if (a() != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("moniter_type", this.a);
                jSONObject.put(UserBox.TYPE, b);
                jSONObject.put("moniter_id", this.c);
                jSONObject.put(com.alipay.sdk.tid.b.f, this.d);
                jSONObject.put("extra", a());
                return jSONObject;
            } catch (JSONException e) {
                d.c("BaseMoniter", "build baseMoniter data error" + e.getMessage());
                return null;
            }
        }
        return null;
    }

    public String c() {
        return this.c;
    }
}
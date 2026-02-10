package cn.jiguang.cc;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.cn.g;
import com.coremedia.iso.boxes.UserBox;
import java.io.File;
import org.json.JSONObject;

public class c {
    private String a;
    private int b;
    private String c;
    private String d;
    private String e;
    private long f;
    private String g;

    public c a(int i) {
        this.b = i;
        return this;
    }

    public c a(long j) {
        this.f = j;
        return this;
    }

    public c a(String str) {
        this.a = str;
        return this;
    }

    public void a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", this.a);
            jSONObject.put("imei", this.c);
            jSONObject.put("androidId", this.d);
            jSONObject.put(UserBox.TYPE, this.e);
            jSONObject.put("genIdTimeStamp", this.f);
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.b().a((cn.jiguang.g.a<String>) g.a(jSONObject.toString(), cn.jiguang.a.a.i)));
        } catch (Throwable unused) {
        }
    }

    public c b(String str) {
        this.c = str;
        return this;
    }

    public void b(Context context) {
        File a;
        try {
            String str = (String) cn.jiguang.g.b.a(context, cn.jiguang.g.a.b());
            if (TextUtils.isEmpty(str)) {
                cn.jiguang.bq.d.c("RegKeyInfo", "no sp cid info");
                return;
            }
            String b = g.b(str, cn.jiguang.a.a.i);
            a(cn.jiguang.cn.c.a);
            JSONObject jSONObject = new JSONObject(b);
            jSONObject.put("deviceIdFromType", this.b);
            jSONObject.put("newImei", this.g);
            String a2 = g.a(jSONObject.toString(), cn.jiguang.a.a.i);
            if (!TextUtils.isEmpty(a2) && (a = cn.jiguang.f.c.a(context, "r_key_info")) != null) {
                cn.jiguang.f.c.c(a, a2);
                cn.jiguang.bq.d.c("RegKeyInfo", "save reg key info success");
            }
            cn.jiguang.bq.d.c("RegKeyInfo", "save reg key info: " + jSONObject);
        } catch (Throwable unused) {
        }
    }

    public c c(String str) {
        this.d = str;
        return this;
    }

    public String c(Context context) {
        String d = cn.jiguang.f.c.d(cn.jiguang.f.c.a(context, "r_key_info"));
        if (TextUtils.isEmpty(d)) {
            cn.jiguang.bq.d.c("RegKeyInfo", "no reg info in cache");
            return "";
        }
        String b = g.b(d, cn.jiguang.a.a.i);
        cn.jiguang.bq.d.c("RegKeyInfo", "get reg key info: " + b);
        return !TextUtils.isEmpty(b) ? b : "";
    }

    public c d(String str) {
        this.e = str;
        return this;
    }

    public c e(String str) {
        this.g = str;
        return this;
    }

    public String toString() {
        return "RegKeyInfo{deviceId='" + this.a + "', deviceIdFromType=" + this.b + ", imei='" + this.c + "', androidId='" + this.d + "', uuid='" + this.e + "', genIdTimeStamp=" + this.f + ", newImei='" + this.g + "'}";
    }
}
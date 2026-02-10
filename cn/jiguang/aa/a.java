package cn.jiguang.aa;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ah.b;
import cn.jiguang.ah.c;
import cn.jiguang.ah.d;
import com.alipay.sdk.packet.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a extends b {
    private Context a;
    private Bundle b;
    private String c = "";
    private int d = 0;
    private int e = 0;
    private int f = 0;

    private JSONObject a(String str, int i, int i2) {
        int i3;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONArray.put(i);
            jSONArray.put(i2);
            if ("core".equals(str)) {
                jSONArray.put(d.d());
                i3 = this.f;
            } else if (!"push".equals(str)) {
                if ("JAD".equals(str)) {
                    jSONArray.put(d.i());
                    i3 = this.f;
                }
                jSONObject2.put(str, jSONArray);
                jSONObject.put(e.p, "sdk_type");
                jSONObject.put("itime", d.i(this.a));
                jSONObject.put("sdk", jSONObject2);
                return jSONObject;
            } else {
                jSONArray.put(d.h());
                i3 = this.f;
            }
            jSONArray.put(i3);
            jSONObject2.put(str, jSONArray);
            jSONObject.put(e.p, "sdk_type");
            jSONObject.put("itime", d.i(this.a));
            jSONObject.put("sdk", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            cn.jiguang.w.a.f("JType", "package json exception: " + e.getMessage());
            return null;
        }
    }

    private static boolean a(Context context, String str, int i, int i2, int i3) {
        if (TextUtils.isEmpty(str) || i < 0 || i2 < 0) {
            return false;
        }
        int q = c.q(context, str);
        cn.jiguang.w.a.b("JType", "[isTypeReportEnable],lastversion:" + q + ",curversion:" + i3 + ",type:" + str);
        if (q != i3) {
            return true;
        }
        String p = c.p(context, str);
        return !p.equals(i + "," + i2);
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JType";
    }

    @Override // cn.jiguang.ah.b
    protected void a(String str, Bundle bundle) {
        this.b = bundle;
    }

    @Override // cn.jiguang.ah.b
    protected boolean a_() {
        Bundle bundle = this.b;
        if (bundle == null) {
            return false;
        }
        this.c = bundle.getString(com.alipay.sdk.cons.c.e);
        this.d = this.b.getInt("custom", 0);
        this.e = this.b.getInt("dynamic", 0);
        this.f = this.b.getInt("sdk_v", 0);
        cn.jiguang.w.a.b("JType", "parseBundle type:" + this.c + ",custom:" + this.d + ",dynamic:" + this.e + ",sdkVersion:" + this.f);
        boolean a = a(this.a, this.c, this.d, this.e, this.f);
        if (a) {
            c.a(this.a, this.c, this.f);
            c.a(this.a, this.c, this.d + "," + this.e);
        } else {
            cn.jiguang.w.a.b("JType", "type [" + this.c + "] data not change");
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        JSONObject a = a(this.c, this.d, this.e);
        if (a == null) {
            cn.jiguang.w.a.f("JType", "there are no data to report");
        } else {
            d.a(context, (Object) a);
        }
    }
}
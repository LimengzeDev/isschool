package cn.jiguang.cc;

import android.content.Context;
import org.json.JSONObject;

public class a {
    private static volatile a s;
    private static final Object t = new Object();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;

    private a(Context context) {
        b(context);
    }

    public static a a(Context context) {
        if (s == null) {
            synchronized (t) {
                if (s == null) {
                    s = new a(context);
                }
            }
        }
        return s;
    }

    private void b(Context context) {
        try {
            Object a = cn.jiguang.bl.a.a(context, "getDeviceInfo", null, null);
            if (a instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) a;
                this.b = jSONObject.optString("androidApiVer");
                this.c = jSONObject.optString("modelNum");
                this.d = jSONObject.optString("baseBandVer");
                this.l = jSONObject.optString("manufacturer");
                this.n = jSONObject.optString("brand");
                this.h = jSONObject.optString("resolution");
                this.i = jSONObject.optString("androidId");
                this.j = jSONObject.optString("serialNumber");
                this.e = jSONObject.optString(com.alipay.sdk.packet.e.n);
                this.k = jSONObject.optString("product");
                this.m = jSONObject.optString("fingerprint");
                this.a = jSONObject.optString("aVersion");
                this.f = jSONObject.optString("channel");
                this.g = jSONObject.optInt("installation");
                this.o = jSONObject.optString("imsi");
                this.p = jSONObject.optString("imei");
                this.q = jSONObject.optString("androidVer");
                this.r = jSONObject.optString("androidTargetVer");
            }
        } catch (Exception unused) {
        }
    }
}
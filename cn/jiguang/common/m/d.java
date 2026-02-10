package cn.jiguang.common.m;

import org.json.JSONException;
import org.json.JSONObject;

public class d {
    public String a;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;
    public String g;
    public String h;
    public String i;
    public long j;
    public long k;

    private static CharSequence a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }

    public JSONObject a(int i) {
        try {
            return new JSONObject().put(com.alipay.sdk.cons.c.e, this.a).put("pkg", a(this.b, i)).put("ver_name", this.c).put("ver_code", this.d).put("install_type", this.e).put("install_time", this.j).put("update_time", this.k).put("sign_md5", this.g).put("sign_sha1", this.h).put("sign_sha256", this.i);
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject b(int i) {
        try {
            return new JSONObject().put(com.alipay.sdk.cons.c.e, this.a).put("pkg", a(this.b, i)).put("ver_name", this.c).put("ver_code", this.d).put("install_type", this.e).put("install_time", this.j).put("update_time", this.k);
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject c(int i) {
        try {
            return new JSONObject().put("pkg", a(this.b, i)).put("ver_name", this.c).put("third_sdk", this.f);
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.d != dVar.d) {
            return false;
        }
        String str = this.b;
        String str2 = dVar.b;
        return str != null ? str.equals(str2) : str2 == null;
    }
}
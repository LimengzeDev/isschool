package cn.jiguang.bg;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    public static final String a = cn.jiguang.bh.a.b(new byte[]{120, 122, 100, 87, 73, 119, 65, 114});
    public static final String b = cn.jiguang.bh.a.b(new byte[]{97, 92, 85, 126, 97, 120, 95, 81, 77, 124});
    public static final String c = cn.jiguang.bh.a.b(new byte[]{111, 109, 100, 98, 89, 79, 119});
    public static final String d = cn.jiguang.bh.a.b(new byte[]{70, 69, 107, 123, Byte.MAX_VALUE, 126, 94, 110, 120, 101, 115});
    public static final String e = cn.jiguang.bh.a.b(new byte[]{123, 117, 5});
    public static final String f = cn.jiguang.bh.a.b(new byte[]{84, 79, 110, 102, 122, 126, 81, 68, 76, 122, 122});
    public static final String g = cn.jiguang.bh.a.b(new byte[]{110, Byte.MAX_VALUE, 125, 85, 110, 120, 101, 115});
    public static final String h = cn.jiguang.bh.a.b(new byte[]{110, Byte.MAX_VALUE, 125, 85, 115, 112, 114, 115});
    public static final String i = cn.jiguang.bh.a.b(new byte[]{117, 85, 83, 122});
    public static final String j = cn.jiguang.bh.a.b(new byte[]{83, 109, 105, 98, 100, 67});
    public static final String k = cn.jiguang.bh.a.b(new byte[]{82, 124, 120, 121, 99, 68, 115, 110, 97, 98, 114, 88});
    public static final String l = cn.jiguang.bh.a.b(new byte[]{93, 85, 117, 124, 111, 66, 71, 73, 109, 107, 126});
    public int o;
    public int q;
    public int v;
    public String x;
    public int m = 0;
    public String n = "";
    public String p = "";
    public String r = "";
    public String s = "";
    public String t = "";
    public String u = "";
    public String w = "";
    public boolean y = false;
    public boolean z = false;

    public c(String str) {
        this.x = str;
    }

    public static c a(String str) {
        if (TextUtils.isEmpty(str)) {
            cn.jiguang.bi.b.e("pif", "p i is empty.");
            return null;
        }
        try {
            return a(new JSONObject(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static c a(JSONObject jSONObject) {
        if (jSONObject == null) {
            cn.jiguang.bi.b.g("pif", "p j i is empty.");
            return null;
        }
        c cVar = new c(jSONObject.toString());
        cVar.m = jSONObject.optInt(a);
        cVar.n = jSONObject.optString(b);
        cVar.u = jSONObject.optString(g);
        cVar.s = jSONObject.optString(e);
        cVar.o = jSONObject.optInt(c, 0);
        cVar.p = jSONObject.optString(d, "");
        cVar.q = jSONObject.optInt(j);
        cVar.r = jSONObject.optString(f);
        cVar.t = jSONObject.optString(i);
        cVar.v = jSONObject.optInt(h);
        cVar.y = jSONObject.optBoolean(k);
        cVar.z = jSONObject.optBoolean(l);
        return cVar;
    }

    public String toString() {
        return "P{pid=" + this.m + ", pName='" + this.n + "', vcode=" + this.o + ", vname='" + this.p + "', status=" + this.q + ", dU='" + this.r + "', m='" + this.s + "', desc='" + this.t + "', fileName='" + this.u + "', fileSize=" + this.v + ", pkgname='" + this.w + "', reportSwitch='" + this.y + "', multySwitch='" + this.z + "'}";
    }
}
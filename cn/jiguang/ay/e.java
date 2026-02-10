package cn.jiguang.ay;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.jiguang.ah.a;
import cn.jiguang.ao.i;
import org.json.JSONException;
import org.json.JSONObject;

public class e extends cn.jiguang.ah.b {
    private static e c;
    private Context d;
    private String e;
    private static final String b = cn.jiguang.ao.c.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 106, 124, 119, 101, 69, 83, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 115, 112, 57, 39, 81, 69, 46, 57, 117});
    public static String a = "";
    private static int f = 0;

    public static e d() {
        if (c == null) {
            synchronized (e.class) {
                c = new e();
            }
        }
        return c;
    }

    private cn.jiguang.ak.b g(Context context) {
        String b2;
        cn.jiguang.ak.b bVar = new cn.jiguang.ak.b();
        try {
            b2 = cn.jiguang.ah.d.b(context);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDeviceIp", "request i config failed, " + th.getMessage());
        }
        if (TextUtils.isEmpty(b2)) {
            cn.jiguang.w.a.f("JDeviceIp", "request i config failed because can't get appKey");
            return bVar;
        }
        long c2 = cn.jiguang.ah.d.c(context);
        if (c2 == 0) {
            cn.jiguang.w.a.f("JDeviceIp", "request i config failed because can't get uid");
            return bVar;
        } else if (TextUtils.isEmpty(cn.jiguang.ah.d.g(context))) {
            cn.jiguang.w.a.f("JDeviceIp", "request i config failed because need register first");
            return bVar;
        } else {
            String n = cn.jiguang.ag.a.n(context);
            PackageInfo a2 = cn.jiguang.ag.a.a(context, 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appKey", b2);
            jSONObject.put("uid", c2);
            jSONObject.put("appName", n);
            jSONObject.put("appVersion", a2 == null ? "" : a2.versionName);
            jSONObject.put("appChannel", cn.jiguang.ah.d.a(context));
            jSONObject.put("appPackage", cn.jiguang.ag.a.b(context));
            String str = b;
            if (a.C0008a.a && !TextUtils.isEmpty(a)) {
                str = a;
            }
            cn.jiguang.w.a.b("JDeviceIp", "request i config, url: " + str + ", paramJson: " + jSONObject);
            cn.jiguang.ak.a aVar = new cn.jiguang.ak.a(str);
            aVar.a("Content-Type", "text/plain");
            aVar.a("Accept", "application/json");
            aVar.a("Charset", "UTF-8");
            aVar.a(i.b(jSONObject.toString(), true));
            bVar = cn.jiguang.ak.c.a(context, aVar);
            int b3 = bVar.b();
            cn.jiguang.w.a.b("JDeviceIp", "responseCode: " + b3);
            if (200 != b3) {
                return bVar;
            }
            String a3 = bVar.a();
            cn.jiguang.w.a.b("JDeviceIp", "request i config code:" + b3);
            return !TextUtils.isEmpty(a3) ? bVar : bVar;
        }
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.d = context;
        return "JDeviceIp";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        return super.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        int i;
        c(context);
        if (TextUtils.isEmpty(this.e)) {
            i = f + 1;
            f = i;
        } else {
            i = 2;
        }
        f = i;
        if (i >= 2) {
            super.b(context, str);
        }
    }

    public synchronized String c(Context context) {
        if (cn.jiguang.ar.a.a().e(2800)) {
            if (!TextUtils.isEmpty(this.e)) {
                return this.e;
            }
            cn.jiguang.ak.b g = g(context);
            if (g.b() != 200) {
                return "";
            }
            try {
                String a2 = i.a(g.a(), true);
                cn.jiguang.w.a.b("JDeviceIp", "request i config success,response body:" + a2);
                String optString = new JSONObject(a2).optString("ipv6", "");
                this.e = optString;
                return optString;
            } catch (JSONException unused) {
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (TextUtils.isEmpty(this.e)) {
            cn.jiguang.w.a.b("JDeviceIp", "no data report");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("itime", cn.jiguang.ah.d.i(context));
            jSONObject.put(com.alipay.sdk.packet.e.p, "ip_info");
            jSONObject.put("ipv6", this.e);
            cn.jiguang.ah.d.a(context, (Object) jSONObject);
            super.c(context, str);
            this.e = null;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDeviceIp", "ip info report failed, " + th.getMessage());
        }
    }
}
package cn.jiguang.ay;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import org.json.JSONException;
import org.json.JSONObject;

public class d extends cn.jiguang.ah.b {
    private static volatile d c;
    private Context a;
    private JSONObject b;

    private boolean a(JSONObject jSONObject) {
        String j = cn.jiguang.ah.c.j(this.a);
        if (TextUtils.isEmpty(j)) {
            cn.jiguang.w.a.b("JDeviceIds", "ids cache is empty");
        } else {
            try {
                return !j.equals(cn.jiguang.ah.d.b(jSONObject.toString()));
            } catch (Exception e) {
                cn.jiguang.w.a.f("JDeviceIds", "[checkIdsChanged] toHash error: " + e.getMessage());
            }
        }
        return true;
    }

    public static d d() {
        if (c == null) {
            synchronized (d.class) {
                if (c == null) {
                    c = new d();
                }
            }
        }
        return c;
    }

    private void e() {
        try {
            Object obj = this.b.get("data");
            if (obj != null) {
                String b = cn.jiguang.ah.d.b(cn.jiguang.ah.d.f(obj.toString()));
                cn.jiguang.ah.c.v(this.a, b);
                cn.jiguang.w.a.b("JDeviceIds", "device ids refresh cache success, hash-ids: " + b);
            }
        } catch (Exception e) {
            cn.jiguang.w.a.f("JDeviceIds", "ids encrypted failed, err: " + e.getMessage());
        }
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JDeviceIds";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        String str2;
        if (cn.jiguang.ar.a.a().g(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR)) {
            return;
        }
        try {
            JSONObject a = cn.jiguang.bd.a.a(context);
            if (a == null) {
                cn.jiguang.w.a.f("JDeviceIds", "ids collect failed");
            } else if (!a(a)) {
                cn.jiguang.w.a.b("JDeviceIds", "ids not changed, need not report");
            } else {
                try {
                    str2 = cn.jiguang.ah.d.e(a.toString());
                } catch (Exception e) {
                    cn.jiguang.w.a.f("JDeviceIds", "ids encrypted failed, err: " + e.getMessage());
                    str2 = "";
                }
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                if (this.b == null) {
                    this.b = new JSONObject();
                }
                this.b.put("data", str2);
                cn.jiguang.w.a.b("JDeviceIds", "collect success:" + this.b + ", origin ids: " + a.toString());
                super.b(context, str);
            }
        } catch (JSONException e2) {
            cn.jiguang.w.a.f("JDeviceIds", "packageJson exception: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (cn.jiguang.ar.a.a().g(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR)) {
            return;
        }
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            cn.jiguang.w.a.f("JDeviceIds", "there are no data to report");
            return;
        }
        cn.jiguang.ah.d.a(context, jSONObject, "sdk_joa");
        cn.jiguang.ah.d.a(context, (Object) this.b);
        super.c(context, str);
        e();
        cn.jiguang.w.a.b("JDeviceIds", str + "report success, reportData: " + this.b);
        this.b = null;
    }
}
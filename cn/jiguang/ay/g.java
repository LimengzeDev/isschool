package cn.jiguang.ay;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ah.a;
import org.json.JSONObject;

public class g extends cn.jiguang.ah.b {
    private Context a;

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JDeviceUid";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        long c = cn.jiguang.ah.d.c(context);
        String d = cn.jiguang.ah.d.d(context);
        if (c <= 0 || TextUtils.isEmpty(d)) {
            cn.jiguang.w.a.f("JDeviceUid", "jid is invalid, uid is " + c + ", rid is " + d);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        try {
            long c = cn.jiguang.ah.d.c(context);
            String d = cn.jiguang.ah.d.d(context);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rid", d);
            jSONObject.put("uid", c);
            String a = cn.jiguang.ap.b.a(jSONObject.toString(), a.C0008a.m);
            cn.jiguang.w.a.b("JDeviceUid", "start to report jid, o_data: " + jSONObject.toString() + ", e_data: " + a);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("itime", cn.jiguang.ah.d.i(context));
            jSONObject2.put(com.alipay.sdk.packet.e.p, "sdk_jid");
            jSONObject2.put("data", a);
            cn.jiguang.ah.d.a(context, (Object) jSONObject2);
            super.c(context, str);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDeviceUid", "jid encode failed, " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean d(Context context, String str) {
        return true;
    }
}
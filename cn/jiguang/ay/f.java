package cn.jiguang.ay;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class f extends cn.jiguang.ah.b {
    private static volatile f b;
    private Context a;
    private String c = "";
    private String d = "";
    private String e = "";
    private cn.jiguang.u.c f = null;

    public static f d() {
        if (b == null) {
            synchronized (f.class) {
                if (b == null) {
                    b = new f();
                }
            }
        }
        return b;
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JDeviceMac";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT < 29) {
            cn.jiguang.w.a.b("JDeviceMac", "it need not business, because os version less than 29, current is " + Build.VERSION.SDK_INT);
            return false;
        }
        return super.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    @Override // cn.jiguang.ah.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, String str) {
        List<cn.jiguang.u.c> list;
        cn.jiguang.u.c cVar;
        String str2;
        if (!cn.jiguang.ar.a.a().e(2700)) {
            return;
        }
        String a = cn.jiguang.ag.a.a(context, "", false);
        cn.jiguang.w.a.b("JDeviceMac", "get mac: " + a);
        if (TextUtils.isEmpty(a)) {
            cn.jiguang.w.a.b("JDeviceMac", "l mac is empty");
        } else if (TextUtils.equals(this.c, a)) {
            cn.jiguang.w.a.b("JDeviceMac", "last mac is same as l mac, mac: " + a);
        } else {
            if (cn.jiguang.ar.a.a().e(1505)) {
                if (!cn.jiguang.ah.d.b(context, "android.permission.ACCESS_WIFI_STATE")) {
                    str2 = "collect wifi failed because has no android.permission.ACCESS_WIFI_STATE";
                } else if (cn.jiguang.ah.d.k(context)) {
                    list = cn.jiguang.t.d.a(context, 10, false);
                    if (list != null) {
                        cn.jiguang.w.a.b("JDeviceMac", "it need not report, because wifi info is null");
                        return;
                    }
                    Iterator<cn.jiguang.u.c> it = list.iterator();
                    cn.jiguang.u.c cVar2 = null;
                    while (true) {
                        if (!it.hasNext()) {
                            cVar = null;
                            break;
                        }
                        cVar = it.next();
                        if (TextUtils.equals(cVar.c, "connect")) {
                            cn.jiguang.w.a.b("JDeviceMac", "connect wifi: " + cVar.toString());
                            break;
                        } else if (TextUtils.equals(cVar.c, "strongest")) {
                            cn.jiguang.w.a.b("JDeviceMac", "strongest wifi: " + cVar.toString());
                            cVar2 = cVar;
                        }
                    }
                    if (cVar != null && !TextUtils.isEmpty(cVar.b) && !TextUtils.equals(cVar.b, "<unknown ssid>") && !TextUtils.equals(cVar.b, "unknownssid")) {
                        cn.jiguang.w.a.e("JDeviceMac", "use connect wifi, ssid: " + cVar.b);
                        this.f = cVar;
                    } else if (cVar2 != null && !TextUtils.isEmpty(cVar2.b) && !TextUtils.equals(cVar2.b, "<unknown ssid>") && !TextUtils.equals(cVar2.b, "unknownssid")) {
                        cn.jiguang.w.a.e("JDeviceMac", "use strongest wifi, ssid: " + cVar2.b);
                        this.f = cVar2;
                    }
                    super.b(context, str);
                    if (this.f != null) {
                        if (TextUtils.isEmpty(this.e) || !TextUtils.equals(this.e, this.f.b)) {
                            this.d = a;
                            return;
                        }
                        cn.jiguang.w.a.b("JDeviceMac", "ssid not update, drop it, ssid: " + this.f.b);
                        this.f = null;
                        return;
                    }
                    return;
                } else {
                    str2 = "collect wifi failed because not enable to collect wifi list";
                }
                cn.jiguang.w.a.f("JDeviceMac", str2);
            }
            list = null;
            if (list != null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT)) {
            if (this.f == null || TextUtils.isEmpty(this.d)) {
                cn.jiguang.w.a.b("JDeviceMac", "it need not report, because no wifi info or mac, mac: " + this.d);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("itime", cn.jiguang.ah.d.i(context));
                jSONObject.put(com.alipay.sdk.packet.e.p, "ssid_mac_info");
                jSONObject.put("tag", this.f.c);
                jSONObject.put("l_mac_address", this.d);
                jSONObject.put("ssid", this.f.b);
                cn.jiguang.ah.d.a(context, (Object) jSONObject);
                this.e = this.f.b;
                this.c = this.d;
                this.f = null;
                this.d = "";
                super.c(context, str);
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JDeviceMac", "ssid mac report failed, " + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean d(Context context, String str) {
        return true;
    }
}
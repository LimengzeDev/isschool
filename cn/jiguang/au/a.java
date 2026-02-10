package cn.jiguang.au;

import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import cn.jiguang.ag.e;
import cn.jiguang.ah.b;
import cn.jiguang.ah.d;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a extends b {
    private static volatile a c;
    private Context a;
    private JSONObject b;
    private String d;
    private boolean e;
    private DhcpInfo f;

    private void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<cn.jiguang.av.a> list) {
        try {
            if (this.b == null) {
                this.b = new JSONObject();
            }
            if (cn.jiguang.ar.a.a().e(1608)) {
                this.b.put("ssid", str);
            }
            if (cn.jiguang.ar.a.a().e(1601)) {
                this.b.put("bssid", str2);
            }
            if (cn.jiguang.ar.a.a().e(1605)) {
                this.b.put("local_ip", str3);
            }
            if (cn.jiguang.ar.a.a().e(1606)) {
                this.b.put("local_mac", str4);
            }
            if (cn.jiguang.ar.a.a().e(1607)) {
                this.b.put("netmask", str5);
            }
            if (cn.jiguang.ar.a.a().e(1604)) {
                this.b.put("gateway", str8);
            }
            if (cn.jiguang.ar.a.a().e(1602)) {
                this.b.put("dhcp", str9);
            }
            if (cn.jiguang.ar.a.a().e(1603)) {
                JSONArray jSONArray = new JSONArray();
                if (!TextUtils.isEmpty(str6)) {
                    jSONArray.put(str6);
                }
                if (!TextUtils.isEmpty(str7)) {
                    jSONArray.put(str7);
                }
                this.b.put("dns", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (cn.jiguang.av.a aVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ip", aVar.a);
                jSONObject.put("mac", aVar.d);
                jSONArray2.put(jSONObject);
            }
            this.b.put("data", jSONArray2);
        } catch (JSONException e) {
            cn.jiguang.w.a.f("JArp", "packageJson exception: " + e.getMessage());
        }
    }

    private DhcpInfo c(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null) {
            cn.jiguang.w.a.b("JArp", "collect arp failed because get wifiManager failed");
            return this.f;
        }
        int d = cn.jiguang.ar.a.a().d(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT);
        if (d <= 0) {
            d = 600000;
        }
        if (!e.a("getDhcpInfo", d, 3)) {
            try {
                this.f = wifiManager.getDhcpInfo();
                cn.jiguang.w.a.b("JArp", "get dhcp by api, value is: " + this.f.toString());
            } catch (Throwable unused) {
            }
        }
        return this.f;
    }

    public static a d() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JArp";
    }

    @Override // cn.jiguang.ah.b
    protected void a(String str, JSONObject jSONObject) {
        if (cn.jiguang.ar.a.a().a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT) && (!jSONObject.optJSONObject("content").optBoolean("disable"))) {
            this.e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        if (this.e) {
            return true;
        }
        return super.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        String str2;
        a aVar;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        DhcpInfo c2;
        DhcpInfo c3;
        DhcpInfo c4;
        DhcpInfo c5;
        DhcpInfo c6;
        String str9;
        if (cn.jiguang.ar.a.a().a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT)) {
            if (!d.a(context, "android.permission.ACCESS_WIFI_STATE")) {
                str9 = "collect arp failed because has no permission Manifest.permission.ACCESS_WIFI_STATE";
            } else if (!d.l(context).toUpperCase().startsWith("WIFI")) {
                str9 = "collect arp failed because networkType is not wifi";
            } else if (!TextUtils.isEmpty(d.d(context))) {
                str2 = "";
                String c7 = cn.jiguang.ar.a.a().a(1608) ? d.c(cn.jiguang.ag.a.a(context, false)) : "";
                String b = cn.jiguang.ar.a.a().a(1601) ? cn.jiguang.ag.a.b(context, false) : "";
                String str10 = TextUtils.isEmpty(b) ? "" : b;
                String str11 = TextUtils.isEmpty(c7) ? "" : c7;
                if (TextUtils.isEmpty(str10)) {
                    aVar = this;
                    str3 = str11;
                } else {
                    aVar = this;
                    str3 = str10;
                }
                aVar.d = str3;
                byte[] bArr = new byte[0];
                if (!cn.jiguang.ar.a.a().e(1605) || (c6 = c(context)) == null) {
                    str4 = "";
                } else {
                    bArr = cn.jiguang.aw.a.a(c6.ipAddress);
                    String a = cn.jiguang.aw.a.a(c6.ipAddress);
                    if (TextUtils.equals(a, "0.0.0.0")) {
                        a = "";
                    }
                    str4 = a;
                }
                String c8 = cn.jiguang.ar.a.a().e(1606) ? d.c(context, "") : "";
                if (!cn.jiguang.ar.a.a().e(1607) || (c5 = c(context)) == null) {
                    str5 = "";
                } else {
                    String a2 = cn.jiguang.aw.a.a(c5.netmask);
                    if (TextUtils.equals(a2, "0.0.0.0")) {
                        a2 = "";
                    }
                    str5 = a2;
                }
                if (!cn.jiguang.ar.a.a().e(1603) || (c4 = c(context)) == null) {
                    str6 = "";
                    str7 = str6;
                } else {
                    String a3 = cn.jiguang.aw.a.a(c4.dns1);
                    if (TextUtils.equals(a3, "0.0.0.0")) {
                        a3 = "";
                    }
                    String a4 = cn.jiguang.aw.a.a(c4.dns2);
                    if (TextUtils.equals(a4, "0.0.0.0")) {
                        a4 = "";
                    }
                    str7 = a4;
                    str6 = a3;
                }
                if (!cn.jiguang.ar.a.a().e(1604) || (c3 = c(context)) == null) {
                    str8 = "";
                } else {
                    String a5 = cn.jiguang.aw.a.a(c3.gateway);
                    if (TextUtils.equals(a5, "0.0.0.0")) {
                        a5 = "";
                    }
                    str8 = a5;
                }
                if (cn.jiguang.ar.a.a().e(1602) && (c2 = c(context)) != null) {
                    String a6 = cn.jiguang.aw.a.a(c2.serverAddress);
                    str2 = TextUtils.equals(a6, "0.0.0.0") ? "" : a6;
                    cn.jiguang.aw.a.a(str2, bArr);
                }
                String str12 = str2;
                List<cn.jiguang.av.a> a7 = cn.jiguang.aw.a.a(str12);
                if (a7 == null || a7.isEmpty()) {
                    cn.jiguang.w.a.f("JArp", "collect arp failed because can't get arp info");
                } else {
                    cn.jiguang.w.a.b("JArp", "collect arp success");
                    a(str11, str10, str4, c8, str5, str6, str7, str8, str12, a7);
                }
                super.b(context, str);
                return;
            } else {
                str9 = "collect arp failed because can't get registerId";
            }
            cn.jiguang.w.a.f("JArp", str9);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean b() {
        if (this.e) {
            return true;
        }
        return super.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (cn.jiguang.ar.a.a().a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT)) {
            JSONObject jSONObject = this.b;
            if (jSONObject == null) {
                cn.jiguang.w.a.b("JArp", "there are no data to report");
                return;
            }
            d.a(context, jSONObject, "mac_list");
            d.a(context, (Object) this.b);
            this.b = null;
            this.e = false;
            super.c(context, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean d(Context context, String str) {
        if (cn.jiguang.ar.a.a().a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT)) {
            if (this.e) {
                return true;
            }
            return super.d(context, str);
        }
        return false;
    }
}
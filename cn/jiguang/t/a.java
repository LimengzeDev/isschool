package cn.jiguang.t;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import cn.jiguang.ag.i;
import cn.jiguang.ao.e;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a extends cn.jiguang.ah.b {
    private static volatile a b;
    private Context a;
    private boolean c;

    /* renamed from: cn.jiguang.t.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class CallableC0024a implements Callable<cn.jiguang.u.a> {
        CallableC0024a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public cn.jiguang.u.a call() {
            try {
                cn.jiguang.t.b bVar = new cn.jiguang.t.b(a.this.a, a.this.c);
                bVar.b();
                for (int i = 0; i < 20; i++) {
                    cn.jiguang.u.a a = bVar.a();
                    if (a != null) {
                        return a;
                    }
                    Thread.sleep(2000L);
                }
                return null;
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JLocation", "JLocationCellInfo call failed:" + th.getMessage());
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class b implements Callable<cn.jiguang.u.b> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public cn.jiguang.u.b call() {
            try {
                c a = c.a(a.this.a);
                a.c();
                for (int i = 0; i < 30; i++) {
                    if (a.b()) {
                        return a.a();
                    }
                    Thread.sleep(1000L);
                }
                return null;
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JLocation", "JLocationGpsInfo call failed:" + th.getMessage());
                return null;
            }
        }
    }

    private Bundle a(long j, double d, double d2) {
        Bundle bundle = new Bundle();
        bundle.putLong("time", j);
        bundle.putDouble("lot", d);
        bundle.putDouble("lat", d2);
        return bundle;
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JSONObject a(List<cn.jiguang.u.c> list, cn.jiguang.u.a aVar, cn.jiguang.u.b bVar) {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject;
        cn.jiguang.u.c cVar;
        boolean z;
        JSONObject jSONObject2 = new JSONObject();
        boolean z2 = false;
        String str4 = "JLocation";
        if ((!this.c && !cn.jiguang.ar.a.a().e(1505)) || list == null || list.isEmpty()) {
            str = "JLocation";
        } else {
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            boolean z3 = false;
            while (i < list.size()) {
                try {
                    jSONObject = new JSONObject();
                    cVar = list.get(i);
                    str2 = str4;
                } catch (Throwable th) {
                    th = th;
                    str2 = str4;
                }
                try {
                    jSONObject.put("itime", cVar.a);
                    if (cVar.c != null) {
                        jSONObject.put("tag", cVar.c);
                    }
                    jSONObject.put("ssid", cVar.b);
                    jSONObject.put("mac_address", cVar.e);
                    jSONObject.put("signal_strength", cVar.d);
                    jSONObject.put("age", 0);
                    jSONArray.put(jSONObject);
                    jSONObject2.put("wifi", jSONArray);
                    str3 = str2;
                    z3 = true;
                } catch (Throwable th2) {
                    th = th2;
                    str3 = str2;
                    cn.jiguang.w.a.f(str3, "package wifi json exception:" + th.getMessage());
                    i++;
                    str4 = str3;
                }
                i++;
                str4 = str3;
            }
            str = str4;
            z2 = z3;
        }
        if ((this.c || cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_LOCAL_EXT_ALARM)) && aVar != null) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("itime", aVar.a);
                jSONObject3.put("radio_type", aVar.g);
                jSONObject3.put("generation", aVar.h);
                jSONObject3.put("carrier", aVar.i);
                jSONObject3.put("mobile_country_code", aVar.b);
                jSONObject3.put("mobile_network_code", aVar.c);
                jSONObject3.put("signal_strength", aVar.f);
                jSONObject3.put("cell_id", aVar.e);
                jSONObject3.put("location_area_code", aVar.d);
                jSONArray2.put(jSONObject3);
                jSONObject2.put("cell", jSONArray2);
                z2 = true;
            } catch (Throwable th3) {
                cn.jiguang.w.a.f(str, "package cell json exception:" + th3.getMessage());
            }
        }
        if ((this.c || cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_REMOTE_ALARM_BELL)) && bVar != null) {
            try {
                JSONArray jSONArray3 = new JSONArray();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("itime", bVar.a);
                jSONObject4.put("tag", bVar.b);
                jSONObject4.put("lat", bVar.c);
                jSONObject4.put("lng", bVar.d);
                jSONObject4.put("alt", bVar.e);
                jSONObject4.put("bear", bVar.f);
                jSONObject4.put("acc", bVar.g);
                jSONArray3.put(jSONObject4);
                jSONObject2.put(GeocodeSearch.GPS, jSONArray3);
                z = true;
            } catch (Throwable th4) {
                cn.jiguang.w.a.f(str, "package gps json exception:" + th4.getMessage());
            }
            if (z) {
                try {
                    cn.jiguang.ah.d.a(this.a, jSONObject2, "loc_info");
                    if (this.c || cn.jiguang.ar.a.a().e(1504)) {
                        jSONObject2.put("network_type", cn.jiguang.ah.d.l(this.a));
                    }
                    if (this.c || cn.jiguang.ar.a.a().e(1503)) {
                        jSONObject2.put("local_dns", cn.jiguang.ah.d.f());
                    }
                } catch (JSONException e) {
                    cn.jiguang.w.a.f(str, "package json exception:" + e.getMessage());
                }
            }
            return jSONObject2;
        }
        z = z2;
        if (z) {
        }
        return jSONObject2;
    }

    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArray;
        cn.jiguang.w.a.b("JLocation", "currentJson:" + jSONObject + ",cacheJson:" + jSONObject2);
        if (jSONObject != null && !"{}".equals(jSONObject.toString())) {
            if (jSONObject2 == null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject);
                        jSONObject3.put("content", jSONArray2);
                        return jSONObject3;
                    } catch (JSONException e) {
                        e = e;
                        jSONObject2 = jSONObject3;
                        cn.jiguang.w.a.f("JLocation", "mergeJson exception:" + e.getMessage());
                        return jSONObject2;
                    }
                } catch (JSONException e2) {
                    e = e2;
                }
            } else {
                try {
                    jSONArray = jSONObject2.getJSONArray("content");
                } catch (JSONException unused) {
                    jSONArray = new JSONArray();
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (cn.jiguang.ar.a.a().e(1505)) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray("wifi");
                        JSONArray optJSONArray2 = jSONObject.optJSONArray("wifi");
                        if (optJSONArray != null && optJSONArray.equals(optJSONArray2)) {
                            jSONObject.remove("wifi");
                        }
                    }
                    if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_LOCAL_EXT_ALARM)) {
                        JSONArray optJSONArray3 = optJSONObject.optJSONArray("cell");
                        JSONArray optJSONArray4 = jSONObject.optJSONArray("cell");
                        if (optJSONArray3 != null && optJSONArray3.equals(optJSONArray4)) {
                            jSONObject.remove("cell");
                        }
                    }
                    if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_REMOTE_ALARM_BELL)) {
                        JSONArray optJSONArray5 = optJSONObject.optJSONArray(GeocodeSearch.GPS);
                        JSONArray optJSONArray6 = jSONObject.optJSONArray(GeocodeSearch.GPS);
                        if (optJSONArray5 != null && optJSONArray5.equals(optJSONArray6)) {
                            jSONObject.remove(GeocodeSearch.GPS);
                        }
                    }
                }
                if (jSONObject.length() != 0) {
                    try {
                        if (cn.jiguang.ar.a.a().e(1504)) {
                            jSONObject.put("network_type", cn.jiguang.ah.d.l(this.a));
                        }
                        cn.jiguang.ar.a.a().e(1503);
                        cn.jiguang.ah.d.a(this.a, jSONObject, "loc_info");
                        jSONArray.put(jSONObject);
                    } catch (JSONException e3) {
                        cn.jiguang.w.a.f("JLocation", "package json exception:" + e3.getMessage());
                    }
                }
            }
        }
        return jSONObject2;
    }

    private List<cn.jiguang.u.c> c(Context context, int i) {
        String str;
        List<cn.jiguang.u.c> list = null;
        try {
        } catch (Exception e) {
            cn.jiguang.y.a.a(context, "loc_info", "wifi", -1);
            cn.jiguang.w.a.b("JLocation", "collect wifi failed :" + e.getMessage());
        }
        if (!this.c && !cn.jiguang.ar.a.a().e(1505)) {
            cn.jiguang.y.a.a(context, "loc_info", "wifi", -3);
            return list;
        }
        if (!cn.jiguang.ah.d.b(context, "android.permission.ACCESS_WIFI_STATE")) {
            cn.jiguang.y.a.a(context, "loc_info", "wifi", -5);
            str = "collect wifi failed because has no android.permission.ACCESS_WIFI_STATE";
        } else if (cn.jiguang.ah.d.k(context)) {
            list = d.a(context, i, this.c);
            if (list != null) {
                cn.jiguang.y.a.a(context, "loc_info", "wifi", 0);
                cn.jiguang.w.a.b("JLocation", "collect wifi success:" + list);
            }
            return list;
        } else {
            cn.jiguang.y.a.a(context, "loc_info", "wifi", -6);
            str = "collect wifi failed because not enable to collect wifi list";
        }
        cn.jiguang.w.a.f("JLocation", str);
        return list;
    }

    private cn.jiguang.u.b g(Context context) {
        String str;
        int i;
        cn.jiguang.u.b bVar = null;
        if (!this.c && !c()) {
            cn.jiguang.w.a.b("JLocation", "lbs disable by user");
            i = -4;
        } else if (this.c || cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_REMOTE_ALARM_BELL)) {
            try {
                boolean a = cn.jiguang.ah.d.a(context, "android.permission.ACCESS_COARSE_LOCATION");
                boolean a2 = cn.jiguang.ah.d.a(context, "android.permission.ACCESS_FINE_LOCATION");
                cn.jiguang.w.a.b("JLocation", "coares:" + a);
                cn.jiguang.w.a.b("JLocation", "fine:" + a2);
                if ((!a && !a2) || !cn.jiguang.ah.d.o(context)) {
                    cn.jiguang.y.a.a(context, "loc_info", GeocodeSearch.GPS, -5);
                    cn.jiguang.w.a.f("JLocation", "collect gps failed because has no Manifest.permission.LOCATION");
                } else if (c.a(context).e()) {
                    bVar = c.a(context).d();
                    if (bVar == null) {
                        FutureTask futureTask = new FutureTask(new b());
                        cn.jiguang.ah.d.b(futureTask);
                        cn.jiguang.u.b bVar2 = (cn.jiguang.u.b) futureTask.get(31000L, TimeUnit.MILLISECONDS);
                        if (bVar2 != null) {
                            try {
                                str = "collect gps success:" + bVar2.toString();
                            } catch (Throwable th) {
                                th = th;
                                bVar = bVar2;
                                cn.jiguang.y.a.a(context, "loc_info", GeocodeSearch.GPS, -1);
                                cn.jiguang.w.a.f("JLocation", "collect gps throwable:" + th.getMessage());
                                return bVar;
                            }
                        } else {
                            str = "collect gps failed";
                        }
                        cn.jiguang.w.a.b("JLocation", str);
                        bVar = bVar2;
                    } else {
                        cn.jiguang.w.a.b("JLocation", "load  last gps success:" + bVar.toString());
                    }
                    if (bVar != null) {
                        cn.jiguang.ah.c.r(context, bVar.a + "," + bVar.d + "," + bVar.c);
                        cn.jiguang.y.a.a(context, "loc_info", GeocodeSearch.GPS, 0);
                    } else {
                        cn.jiguang.y.a.a(context, "loc_info", GeocodeSearch.GPS, -1);
                    }
                } else {
                    cn.jiguang.y.a.a(context, "loc_info", GeocodeSearch.GPS, -6);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            return bVar;
        } else {
            i = -3;
        }
        cn.jiguang.y.a.a(context, "loc_info", GeocodeSearch.GPS, i);
        return null;
    }

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JLocation";
    }

    public ArrayList<String> a(Context context, int i) {
        ArrayList<String> arrayList = null;
        if (c() && cn.jiguang.ar.a.a().e(1500)) {
            List<cn.jiguang.u.c> c = c(context, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            if (c != null) {
                arrayList = new ArrayList<>();
                for (cn.jiguang.u.c cVar : c) {
                    String str = cVar.b;
                    if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                        arrayList.add(str);
                        if (arrayList.size() == i) {
                            break;
                        }
                    }
                }
            }
            cn.jiguang.w.a.b("JLocation", "getWifiNameArray:" + arrayList);
        }
        return arrayList;
    }

    @Override // cn.jiguang.ah.b
    protected void a(String str, JSONObject jSONObject) {
        if (cn.jiguang.ar.a.a().a(1500)) {
            int optInt = jSONObject.optInt("cmd");
            JSONObject optJSONObject = jSONObject.optJSONObject("content");
            if (optInt != 5) {
                if (optInt == 45) {
                    cn.jiguang.ah.c.a(this.a, "JLocation", optJSONObject.optLong("interval", 0L) * 1000);
                    return;
                }
                return;
            }
            boolean z = !optJSONObject.optBoolean("disable", true);
            cn.jiguang.ah.c.a(this.a, "JLocation", z);
            if (z) {
                cn.jiguang.ah.c.b(this.a, "JLocation", optJSONObject.optLong("frequency", 0L) * 1000);
            }
        }
    }

    public void a(boolean z) {
        this.c = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        return cn.jiguang.ah.c.a(context, str);
    }

    public int b(boolean z) {
        int max = Math.max(cn.jiguang.ar.a.a().b(1500), 0);
        return z ? max + 30000 : max;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    @Override // cn.jiguang.ah.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, String str) {
        int i;
        JSONObject a;
        if (!this.c && !cn.jiguang.ar.a.a().a(1500)) {
            cn.jiguang.y.a.a(context, "loc_info", -3);
            return;
        }
        List<cn.jiguang.u.c> c = c(context, 10);
        cn.jiguang.u.a aVar = null;
        if (this.c || cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_LOCAL_EXT_ALARM)) {
            try {
                if ((cn.jiguang.ah.d.a(context, "android.permission.ACCESS_COARSE_LOCATION") || cn.jiguang.ah.d.a(context, "android.permission.ACCESS_FINE_LOCATION")) && cn.jiguang.ah.d.o(context)) {
                    FutureTask futureTask = new FutureTask(new CallableC0024a());
                    cn.jiguang.ah.d.b(futureTask);
                    cn.jiguang.u.a aVar2 = (cn.jiguang.u.a) futureTask.get(20000L, TimeUnit.MILLISECONDS);
                    if (aVar2 != null) {
                        i = 0;
                        try {
                            cn.jiguang.w.a.b("JLocation", "collect cell success:" + aVar2.toString());
                        } catch (Throwable th) {
                            th = th;
                            aVar = aVar2;
                            cn.jiguang.y.a.a(context, "loc_info", "cell", -1);
                            cn.jiguang.w.a.f("JLocation", "collect cell throwable:" + th.getMessage());
                            a = a(a(c, aVar, g(context)), e.a(context, "rl.catch"));
                            if (a != null) {
                            }
                            super.b(context, str);
                        }
                    } else {
                        i = -1;
                    }
                    cn.jiguang.y.a.a(context, "loc_info", "cell", i);
                    aVar = aVar2;
                } else {
                    cn.jiguang.y.a.a(context, "loc_info", "cell", -5);
                    cn.jiguang.w.a.f("JLocation", "collect cell failed because has no Manifest.permission.LOCATION");
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            cn.jiguang.y.a.a(context, "loc_info", "cell", -3);
        }
        a = a(a(c, aVar, g(context)), e.a(context, "rl.catch"));
        if (a != null) {
            cn.jiguang.w.a.b("JLocation", "save json:" + a);
            e.a(context, "rl.catch", a);
        }
        super.b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean b() {
        return cn.jiguang.ah.c.k(this.a, "JLocation");
    }

    @Override // cn.jiguang.ah.b
    protected boolean b(Context context) {
        return true;
    }

    @Override // cn.jiguang.ah.b
    /* renamed from: c */
    public Bundle d(Context context) {
        long longValue;
        double doubleValue;
        double doubleValue2;
        String f = cn.jiguang.ah.c.f(context);
        if (TextUtils.isEmpty(f)) {
            longValue = 0;
            doubleValue = 200.0d;
            doubleValue2 = 200.0d;
        } else {
            String[] split = f.split(",");
            longValue = Long.valueOf(split[0]).longValue();
            doubleValue = Double.valueOf(split[1]).doubleValue();
            doubleValue2 = Double.valueOf(split[2]).doubleValue();
        }
        Bundle a = a(longValue, doubleValue, doubleValue2);
        String g = cn.jiguang.ah.c.g(context);
        if (!TextUtils.isEmpty(g)) {
            a.putString("wss", g);
        }
        String a2 = i.a(context, this.c);
        String a3 = i.a(context, i.c(context));
        a.putString("operator", a2);
        a.putString("networkType", a3);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (this.c || cn.jiguang.ar.a.a().a(1500)) {
            a(false);
            JSONObject a = e.a(context, "rl.catch");
            if (a == null || "{}".equals(a.toString())) {
                cn.jiguang.w.a.b("JLocation", "there are no data to report");
                return;
            }
            JSONArray optJSONArray = a.optJSONArray("content");
            if (optJSONArray != null) {
                try {
                } catch (Throwable th) {
                    cn.jiguang.w.a.f("JLocation", "merge ip failed, " + th.getMessage());
                }
                if (optJSONArray.length() != 0 && (optJSONArray.length() != 1 || !"{}".equals(optJSONArray.getJSONObject(0).toString()))) {
                    String c = cn.jiguang.ay.e.d().c(context);
                    if (!TextUtils.isEmpty(c)) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            optJSONArray.getJSONObject(i).put("ipv6", c);
                        }
                    }
                    try {
                        cn.jiguang.ah.d.a(context, optJSONArray);
                    } catch (Throwable unused) {
                    }
                    cn.jiguang.w.a.b("JLocation", "clean cache json");
                    e.b(context, "rl.catch");
                    super.c(context, str);
                    return;
                }
            }
            cn.jiguang.w.a.b("JLocation", "there are no content data to report");
        }
    }

    @Override // cn.jiguang.ah.b
    protected boolean c() {
        return cn.jiguang.ah.c.l(this.a, "JLocation");
    }
}
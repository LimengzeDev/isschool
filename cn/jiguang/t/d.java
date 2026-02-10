package cn.jiguang.t;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import cn.jiguang.ag.e;
import cn.jiguang.ag.h;
import cn.jiguang.ag.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class d {
    private static List<cn.jiguang.u.c> a = new ArrayList();

    private static String a(Context context) {
        String str;
        WifiManager wifiManager;
        try {
        } catch (Throwable unused) {
            str = "";
        }
        if (Build.VERSION.SDK_INT >= 29 && cn.jiguang.ar.a.a().a(1608) && (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) != null) {
            str = cn.jiguang.ag.a.a(context, false);
            try {
                int g = cn.jiguang.ag.a.g(context);
                for (WifiConfiguration wifiConfiguration : wifiManager.getConfiguredNetworks()) {
                    if (wifiConfiguration.networkId == g) {
                        str = wifiConfiguration.SSID;
                    }
                }
            } catch (Throwable unused2) {
            }
            cn.jiguang.w.a.b("JLocationWifi", "ssid is " + str);
            return str.replace("\"", "");
        }
        return "";
    }

    public static List<cn.jiguang.u.c> a(Context context, int i, boolean z) {
        cn.jiguang.w.a.b("JLocationWifi", "getWifiInfoList local memory wifiInfoList=" + a);
        boolean a2 = e.a("getWifiInfoList", 900000L, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        cn.jiguang.w.a.b("JLocationWifi", "getWifiInfoList is freq=" + a2);
        if (z || !a2) {
            cn.jiguang.w.a.b("JLocationWifi", "getWifiInfoList no freq,start use api");
            a(context, z);
        }
        List<cn.jiguang.u.c> list = a;
        if (list == null || list.size() <= 0) {
            cn.jiguang.w.a.b("JLocationWifi", "getWifiInfoList  default data=" + a);
            return a;
        }
        if (i > a.size()) {
            i = a.size();
        }
        List<cn.jiguang.u.c> subList = a.subList(0, i);
        cn.jiguang.w.a.b("JLocationWifi", "getWifiInfoList return data=" + subList);
        return subList;
    }

    public static List<cn.jiguang.u.c> a(Context context, boolean z) {
        String str;
        if (!cn.jiguang.ah.d.o(context)) {
            cn.jiguang.y.a.a(context, "loc_info", "wifi", -5);
            return null;
        }
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            cn.jiguang.y.a.a(context, "loc_info", "wifi", -6);
            cn.jiguang.w.a.f("JLocationWifi", "get wifiManager failed");
            return null;
        }
        a.clear();
        cn.jiguang.u.c cVar = new cn.jiguang.u.c();
        cVar.a = cn.jiguang.ah.d.i(context);
        if (cn.jiguang.ar.a.a().a(1608)) {
            String a2 = cn.jiguang.ag.a.a(context, z);
            if (TextUtils.isEmpty(a2) || "<unknown ssid>".equals(a2)) {
                a2 = a(context);
            }
            cVar.b = h.b(a2);
        }
        cn.jiguang.ah.c.s(context, cVar.b);
        String a3 = i.a(context);
        if (!TextUtils.isEmpty(a3) && "WIFI".equalsIgnoreCase(a3)) {
            cVar.c = "connect";
        }
        cVar.d = cn.jiguang.ag.a.f(context);
        if (cn.jiguang.ar.a.a().a(1601)) {
            cVar.e = cn.jiguang.ag.a.b(context, z);
        }
        cn.jiguang.w.a.b("JLocationWifi", "connectingWifi:" + cVar.toString());
        a.add(cVar);
        if (Build.VERSION.SDK_INT < 23 || cn.jiguang.ah.d.a(context, "android.permission.ACCESS_COARSE_LOCATION") || cn.jiguang.ah.d.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (scanResults != null && scanResults.size() != 0) {
                cn.jiguang.w.a.b("JLocationWifi", "scan wifi list success:" + scanResults);
                ArrayList<ScanResult> arrayList = new ArrayList(scanResults);
                for (ScanResult scanResult : arrayList) {
                    if ((TextUtils.isEmpty(cVar.b) || !cVar.b.equals(cn.jiguang.ah.d.c(scanResult.SSID)) || TextUtils.isEmpty(cVar.e) || !cVar.e.equals(scanResult.BSSID)) && scanResult.level >= -200) {
                        for (ScanResult scanResult2 : arrayList) {
                            if (scanResult2 != scanResult && scanResult.SSID.equals(scanResult2.SSID) && scanResult.BSSID.equals(scanResult2.BSSID)) {
                                scanResults.remove(scanResult);
                            }
                        }
                    } else {
                        scanResults.remove(scanResult);
                    }
                }
                arrayList.clear();
                Collections.sort(scanResults, new Comparator<ScanResult>() { // from class: cn.jiguang.t.d.1
                    @Override // java.util.Comparator
                    /* renamed from: a */
                    public int compare(ScanResult scanResult3, ScanResult scanResult4) {
                        return scanResult4.level - scanResult3.level;
                    }
                });
                for (int i = 0; i < scanResults.size(); i++) {
                    ScanResult scanResult3 = scanResults.get(i);
                    String c = cn.jiguang.ah.d.c(scanResult3.SSID);
                    cn.jiguang.u.c cVar2 = new cn.jiguang.u.c();
                    cVar2.a = cn.jiguang.ah.d.i(context);
                    cVar2.b = c;
                    cVar2.c = null;
                    if (i == 0) {
                        cVar2.c = "strongest";
                    }
                    cVar2.d = scanResult3.level;
                    cVar2.e = scanResult3.BSSID;
                    a.add(cVar2);
                }
                return a;
            }
            str = "scan wifi list failed";
        } else {
            str = "scan wifi list failed because has no Manifest.permission.LOCATION";
        }
        cn.jiguang.w.a.f("JLocationWifi", str);
        return a;
    }
}
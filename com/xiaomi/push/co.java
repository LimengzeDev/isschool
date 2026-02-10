package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

public class co {
    private static int a = -1;

    /* renamed from: a  reason: collision with other field name */
    private static cs f234a;

    /* renamed from: a  reason: collision with other field name */
    private static String f235a;

    public static void a(Context context, fb fbVar) {
        if (m208a(context)) {
            if (f234a == null) {
                f234a = new cs(context);
            }
            fbVar.a(f234a);
            a("startStats");
        }
    }

    public static void b(Context context, fb fbVar) {
        cs csVar = f234a;
        if (csVar != null) {
            fbVar.b(csVar);
            f234a = null;
            a("stopStats");
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m208a(Context context) {
        return cl.a(context);
    }

    public static void a(Context context, String str, int i) {
        if (!m208a(context)) {
            a("onDisconnection shouldSampling = false");
            return;
        }
        cr.a(context, str, av.b(context), System.currentTimeMillis(), i, com.xiaomi.push.service.m.a(context).m693b(), a(context), a(), a);
        a("onDisconnection");
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m207a(Context context) {
        if (!m208a(context)) {
            a("onReconnection shouldSampling = false");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        a = a(context);
        cr.a(context, currentTimeMillis);
        a("onReconnection connectedNetworkType = " + a);
    }

    public static void a(Context context, String str) {
        if (!m208a(context)) {
            a("onWifiChanged shouldSampling = false");
            return;
        }
        a("onWifiChanged wifiDigest = " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b("W-" + str);
    }

    private static int a(Context context) {
        String str;
        try {
            aw m110a = av.m110a();
            if (m110a != null) {
                if (m110a.a() == 0) {
                    String m122b = m110a.m122b();
                    if (TextUtils.isEmpty(m122b) || "UNKNOWN".equalsIgnoreCase(m122b)) {
                        str = null;
                    } else {
                        str = "M-" + m122b;
                    }
                    b(str);
                    return 0;
                }
                if (m110a.a() != 1 && m110a.a() != 6) {
                    b(null);
                    return -1;
                }
                b("WIFI-ID-UNKNOWN");
                return 1;
            }
            b(null);
            return -1;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("DisconnectStatsHelper getNetType occurred error: " + e.getMessage());
            b(null);
            return -1;
        }
    }

    private static synchronized void b(String str) {
        synchronized (co.class) {
            if ("WIFI-ID-UNKNOWN".equals(str)) {
                String str2 = f235a;
                if (str2 == null || !str2.startsWith("W-")) {
                    f235a = null;
                }
            } else {
                f235a = str;
            }
            a("updateNetId new networkId = " + str + ", finally netId = " + f235a);
        }
    }

    private static synchronized String a() {
        String str;
        synchronized (co.class) {
            str = f235a;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        cl.a("Push-DiscntStats", str);
    }
}
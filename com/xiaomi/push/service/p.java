package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C0114r;
import com.xiaomi.push.service.am;
import com.xiaomi.push.t;
import java.util.Locale;

public class p {
    public final int a;

    /* renamed from: a  reason: collision with other field name */
    public final String f1031a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public p(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f1031a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.a = i;
    }

    private static boolean b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    public am.b a(XMPushService xMPushService) {
        am.b bVar = new am.b(xMPushService);
        a(bVar, xMPushService, xMPushService.m632b(), "c");
        return bVar;
    }

    public am.b a(am.b bVar, Context context, h hVar, String str) {
        bVar.f962a = context.getPackageName();
        bVar.f965b = this.f1031a;
        bVar.h = this.c;
        bVar.c = this.b;
        bVar.g = "5";
        bVar.d = "XMPUSH-PASS";
        bVar.f964a = false;
        t.a aVar = new t.a();
        aVar.a("sdk_ver", 48).a("cpvn", BuildConfig.VERSION_NAME).a("cpvc", Integer.valueOf((int) BuildConfig.VERSION_CODE)).a("country_code", b.a(context).b()).a("region", b.a(context).a()).a("miui_vn", com.xiaomi.push.j.f()).a("miui_vc", Integer.valueOf(com.xiaomi.push.j.a(context))).a("xmsf_vc", Integer.valueOf(com.xiaomi.push.g.a(context, "com.xiaomi.xmsf"))).a("android_ver", Integer.valueOf(Build.VERSION.SDK_INT)).a("n_belong_to_app", Boolean.valueOf(af.m646a(context))).a("systemui_vc", Integer.valueOf(C0114r.a(context)));
        if (com.xiaomi.push.j.m598e()) {
            aVar.a("os_vm", com.xiaomi.push.j.c());
            aVar.a("os_vc", Integer.valueOf(com.xiaomi.push.j.b()));
        }
        String a = a(context);
        if (!TextUtils.isEmpty(a)) {
            aVar.a("latest_country_code", a);
        }
        String g = com.xiaomi.push.j.g();
        if (!TextUtils.isEmpty(g)) {
            aVar.a("device_ch", g);
        }
        String h = com.xiaomi.push.j.h();
        if (!TextUtils.isEmpty(h)) {
            aVar.a("device_mfr", h);
        }
        bVar.e = aVar.toString();
        String str2 = b(context) ? "1000271" : this.d;
        t.a aVar2 = new t.a();
        aVar2.a("appid", str2).a("locale", Locale.getDefault().toString()).a("sync", 1);
        if (m707a(context)) {
            aVar2.a("ab", str);
        }
        bVar.f = aVar2.toString();
        bVar.f961a = hVar;
        return bVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m707a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && a();
    }

    public static boolean a() {
        try {
            return com.xiaomi.push.s.a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    private static String a(Context context) {
        if ("com.xiaomi.xmsf".equals(context)) {
            if (TextUtils.isEmpty(null)) {
                String m588a = com.xiaomi.push.j.m588a("ro.miui.region");
                return TextUtils.isEmpty(m588a) ? com.xiaomi.push.j.m588a("ro.product.locale.region") : m588a;
            }
            return null;
        }
        return com.xiaomi.push.j.m593b();
    }
}
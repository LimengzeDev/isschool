package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

public class ao implements aj {
    private static volatile ao a;

    /* renamed from: a  reason: collision with other field name */
    private int f148a = an.a;

    /* renamed from: a  reason: collision with other field name */
    private Context f149a;

    /* renamed from: a  reason: collision with other field name */
    private aj f150a;

    private String a(String str) {
        return str == null ? "" : str;
    }

    public void a() {
    }

    public String b() {
        return null;
    }

    public String c() {
        return null;
    }

    public String d() {
        return null;
    }

    private ao(Context context) {
        this.f149a = context.getApplicationContext();
        this.f150a = an.a(context);
        com.xiaomi.channel.commonutils.logger.b.m14a("create id manager is: " + this.f148a);
    }

    public static ao a(Context context) {
        if (a == null) {
            synchronized (ao.class) {
                if (a == null) {
                    a = new ao(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo103a() {
        return this.f150a.mo103a();
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo102a() {
        return j.m591a(this.f149a) ? a(this.f150a.mo102a()) : "";
    }

    public void a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String b = b();
        if (!TextUtils.isEmpty(b)) {
            map.put("udid", b);
        }
        String mo102a = mo102a();
        if (!TextUtils.isEmpty(mo102a)) {
            map.put("oaid", mo102a);
        }
        String c = c();
        if (!TextUtils.isEmpty(c)) {
            map.put("vaid", c);
        }
        String d = d();
        if (!TextUtils.isEmpty(d)) {
            map.put("aaid", d);
        }
        map.put("oaid_type", String.valueOf(this.f148a));
    }
}
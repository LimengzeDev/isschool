package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

public class ap {
    private static ap a;

    /* renamed from: a  reason: collision with other field name */
    private int f972a = 0;

    /* renamed from: a  reason: collision with other field name */
    private Context f973a;

    public static ap a(Context context) {
        if (a == null) {
            a = new ap(context);
        }
        return a;
    }

    private ap(Context context) {
        this.f973a = context.getApplicationContext();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m668a() {
        return com.xiaomi.push.y.f1072a.contains("xmsf") || com.xiaomi.push.y.f1072a.contains("xiaomi") || com.xiaomi.push.y.f1072a.contains("miui");
    }

    public int a() {
        int i = this.f972a;
        if (i != 0) {
            return i;
        }
        try {
            this.f972a = Settings.Global.getInt(this.f973a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f972a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Uri m667a() {
        return Settings.Global.getUriFor("device_provisioned");
    }
}
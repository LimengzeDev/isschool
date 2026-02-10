package com.tencent.tbs.one;

import android.content.Context;
import android.content.SharedPreferences;

public enum TBSOnePrivacy {
    Imei(false, "imei"),
    Imsi(false, "imsi"),
    AndroidId(false, "android_id"),
    DeviceModel(true, "device_model"),
    SN(true, "sn"),
    Qimei36(true, "qimei36");
    
    public static final String PREFERENCES_FILENAME = "com.tencent.tbs.one.privacy";
    private final boolean a;
    private String b;

    TBSOnePrivacy(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    private static SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(PREFERENCES_FILENAME, 4);
    }

    public final String get(Context context) {
        return get(context, "");
    }

    public final String get(Context context, String str) {
        SharedPreferences a;
        try {
            return (isDisabled() || (a = a(context)) == null) ? str : a.getString(this.b, str);
        } catch (Throwable unused) {
            return "";
        }
    }

    public final boolean isDisabled() {
        return !this.a;
    }

    public final boolean isEnabled() {
        return this.a;
    }

    public final synchronized void set(Context context, String str) {
        try {
            SharedPreferences a = a(context);
            if (a == null) {
                return;
            }
            SharedPreferences.Editor edit = a.edit();
            edit.putString(this.b, str);
            edit.apply();
            edit.commit();
        } catch (Throwable unused) {
        }
    }
}
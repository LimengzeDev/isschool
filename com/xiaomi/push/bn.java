package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

public class bn {
    private static volatile bn a;

    /* renamed from: a  reason: collision with other field name */
    private Context f180a;

    private bn(Context context) {
        this.f180a = context;
    }

    public static bn a(Context context) {
        if (a == null) {
            synchronized (bn.class) {
                if (a == null) {
                    a = new bn(context);
                }
            }
        }
        return a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m154a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = this.f180a.getSharedPreferences(str, 4).edit();
        edit.putString(str2, str3);
        edit.commit();
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m153a(String str, String str2, long j) {
        SharedPreferences.Editor edit = this.f180a.getSharedPreferences(str, 4).edit();
        edit.putLong(str2, j);
        edit.commit();
    }

    public synchronized String a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f180a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    public synchronized long a(String str, String str2, long j) {
        try {
        } catch (Throwable unused) {
            return j;
        }
        return this.f180a.getSharedPreferences(str, 4).getLong(str2, j);
    }
}
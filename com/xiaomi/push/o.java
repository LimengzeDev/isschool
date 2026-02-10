package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public class o {
    private static volatile o a;

    /* renamed from: a  reason: collision with other field name */
    private Context f875a;

    /* renamed from: a  reason: collision with other field name */
    private Handler f876a = new Handler(Looper.getMainLooper());

    /* renamed from: a  reason: collision with other field name */
    private Map<String, Map<String, String>> f877a = new HashMap();

    private o(Context context) {
        this.f875a = context;
    }

    public static o a(Context context) {
        if (a == null) {
            synchronized (o.class) {
                if (a == null) {
                    a = new o(context);
                }
            }
        }
        return a;
    }

    private synchronized void b(String str, String str2, String str3) {
        if (this.f877a == null) {
            this.f877a = new HashMap();
        }
        Map<String, String> map = this.f877a.get(str);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str2, str3);
        this.f877a.put(str, map);
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m601a(final String str, final String str2, final String str3) {
        b(str, str2, str3);
        this.f876a.post(new Runnable() { // from class: com.xiaomi.push.o.1
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor edit = o.this.f875a.getSharedPreferences(str, 4).edit();
                edit.putString(str2, str3);
                edit.commit();
            }
        });
    }

    private synchronized String a(String str, String str2) {
        if (this.f877a != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f877a.get(str);
                    if (map != null) {
                        return map.get(str2);
                    }
                    return "";
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    public synchronized String a(String str, String str2, String str3) {
        String a2 = a(str, str2);
        if (TextUtils.isEmpty(a2)) {
            return this.f875a.getSharedPreferences(str, 4).getString(str2, str3);
        }
        return a2;
    }
}
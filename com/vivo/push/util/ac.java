package com.vivo.push.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SharePreferenceManager.java */
public final class ac extends c {
    private static ac b;
    private static com.vivo.push.e.a d;
    private Map<String, byte[]> c = new ConcurrentHashMap();

    public static synchronized ac c() {
        ac acVar;
        synchronized (ac.class) {
            if (b == null) {
                b = new ac();
            }
            if (d == null) {
                d = new com.vivo.push.e.a();
            }
            acVar = b;
        }
        return acVar;
    }

    public final synchronized void a(Context context) {
        if (this.a == null) {
            this.a = context;
            a(context, "com.vivo.push_preferences");
            List<String> e = e("local_iv");
            if (e != null && e.size() >= 4) {
                this.c.put("com.vivo.push.a", d(e.get(1)));
                this.c.put("com.vivo.push.b", d(e.get(2)));
                this.c.put("com.vivo.push.c", d(e.get(3)));
                this.c.put("com.vivo.push.d", d(e.get(0)));
                b(this.a);
            }
            t.a("SharePreferenceManager", " initSecureCode error list is null ");
            b(this.a);
        }
    }

    public final byte[] d() {
        byte[] bArr = this.c.get("com.vivo.push.c");
        return (bArr == null || bArr.length <= 0) ? d.a(this.a) : bArr;
    }

    public final byte[] e() {
        byte[] bArr = this.c.get("com.vivo.push.d");
        return (bArr == null || bArr.length <= 0) ? d.b(this.a) : bArr;
    }

    private static byte[] d(String str) {
        int i;
        byte[] bArr = null;
        try {
            String[] split = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (split.length > 0) {
                bArr = new byte[split.length];
                i = split.length;
            } else {
                i = 0;
            }
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = Byte.parseByte(split[i2].trim());
            }
        } catch (Exception e) {
            t.a("SharePreferenceManager", "getCodeBytes error:" + e.getMessage());
        }
        return bArr;
    }

    private List<String> e(String str) {
        Object a;
        String[] split;
        if (this.a == null) {
            t.c("SharePreferenceManager", " parsLocalIv error mContext is null ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            a = ag.a(this.a, this.a.getPackageName(), str);
        } catch (Exception e) {
            t.c("SharePreferenceManager", " parsLocalIv error e =" + e.getMessage());
        }
        if (a == null) {
            return null;
        }
        String str2 = new String(Base64.decode(a.toString(), 2));
        if (!TextUtils.isEmpty(str2) && (split = str2.split(",#@")) != null && split.length >= 4) {
            for (String str3 : split) {
                arrayList.add(str3.replace(",#@", ""));
            }
            if (arrayList.size() >= 4) {
                return arrayList;
            }
        }
        return null;
    }

    private synchronized void b(Context context) {
        if (!b("data_clear") && context != null) {
            for (Map.Entry<String, ?> entry : a().getAll().entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key) && (key.contains("_sub_") || key.contains("_cache_"))) {
                    c(key);
                }
            }
            t.c("SharePreferenceManager", " old data clear ");
            a("data_clear");
        }
    }
}
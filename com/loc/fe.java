package com.loc;

import android.content.Context;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.common.net.HttpHeaders;
import com.loc.bl;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: LocNetManager.java */
public final class fe {
    private static fe b;
    bg a;
    private Context c;
    private int d = fj.i;
    private boolean e = false;
    private int f = 0;

    private fe(Context context) {
        this.a = null;
        this.c = null;
        try {
            q.a().a(context);
        } catch (Throwable unused) {
        }
        this.c = context;
        this.a = bg.a();
    }

    public static fe a(Context context) {
        if (b == null) {
            b = new fe(context);
        }
        return b;
    }

    public final bm a(ff ffVar) throws Throwable {
        if (this.e) {
            ffVar.a(bl.c.HTTPS);
        }
        return bg.a(ffVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0101 A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #1 {all -> 0x0108, blocks: (B:4:0x0012, B:6:0x007a, B:7:0x0081, B:10:0x008f, B:17:0x00e9, B:19:0x00f0, B:21:0x0101, B:15:0x00e3), top: B:28:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ff a(Context context, byte[] bArr, String str, String str2, boolean z) {
        String str3;
        try {
            HashMap hashMap = new HashMap(16);
            ff ffVar = new ff(context, fj.c());
            try {
                hashMap.put(HttpHeaders.CONTENT_TYPE, "application/octet-stream");
                hashMap.put(HttpHeaders.ACCEPT_ENCODING, "gzip");
                hashMap.put("gzipped", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                hashMap.put(HttpHeaders.CONNECTION, "Keep-Alive");
                hashMap.put(HttpHeaders.USER_AGENT, "AMAP_Location_SDK_Android 6.1.0");
                hashMap.put("KEY", l.f(context));
                hashMap.put("enginever", fj.a);
                String a = n.a();
                String a2 = n.a(context, a, "key=" + l.f(context));
                hashMap.put("ts", a);
                hashMap.put("scode", a2);
                if (Double.valueOf(fj.a).doubleValue() >= 5.3d) {
                    hashMap.put("aps_s_src", "openapi");
                }
                hashMap.put("encr", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                ffVar.b(hashMap);
                String str4 = z ? "loc" : "locf";
                ffVar.c(true);
                ffVar.b(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.1.0", str4, 3));
                ffVar.b(z);
                ffVar.c(str);
                ffVar.d(str2);
                ffVar.c(fq.a(bArr));
                ffVar.a(v.a(context));
                HashMap hashMap2 = new HashMap(16);
                hashMap2.put("output", "bin");
                hashMap2.put("policy", "3103");
                int i = this.f;
                if (i != 0) {
                    if (i != 1) {
                        str3 = i == 2 ? "language:en" : "language:cn";
                    }
                    hashMap2.put("custom", str3);
                    ffVar.a((Map<String, String>) hashMap2);
                    ffVar.a(this.d);
                    ffVar.b(this.d);
                    if (this.e) {
                        return ffVar;
                    }
                    ffVar.a(bl.c.HTTPS);
                    return ffVar;
                }
                hashMap2.remove("custom");
                ffVar.a((Map<String, String>) hashMap2);
                ffVar.a(this.d);
                ffVar.b(this.d);
                if (this.e) {
                }
            } catch (Throwable unused) {
                return ffVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e6 A[Catch: all -> 0x00f9, TryCatch #2 {all -> 0x0101, blocks: (B:2:0x0000, B:9:0x004f, B:11:0x0057, B:15:0x0066, B:7:0x0049, B:16:0x00d8, B:18:0x00e6, B:19:0x00eb), top: B:26:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(Context context, double d, double d2) {
        String str;
        try {
            HashMap hashMap = new HashMap(16);
            ff ffVar = new ff(context, fj.c());
            hashMap.clear();
            hashMap.put(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
            hashMap.put(HttpHeaders.CONNECTION, "Keep-Alive");
            hashMap.put(HttpHeaders.USER_AGENT, "AMAP_Location_SDK_Android 6.1.0");
            HashMap hashMap2 = new HashMap(16);
            hashMap2.put("custom", "26260A1F00020002");
            hashMap2.put("key", l.f(context));
            int i = this.f;
            if (i != 0) {
                if (i != 1) {
                    str = i == 2 ? "en" : "zh-CN";
                }
                hashMap2.put("language", str);
                hashMap2.put("curLocationType", !fq.m(this.c) ? "coarseLoc" : "fineLoc");
                String a = n.a();
                String a2 = n.a(context, a, x.b(hashMap2));
                hashMap2.put("ts", a);
                hashMap2.put("scode", a2);
                ffVar.b(("output=json&radius=1000&extensions=all&location=" + d2 + "," + d).getBytes(C.UTF8_NAME));
                ffVar.c(false);
                ffVar.b(true);
                ffVar.b(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.1.0", "loc", 3));
                ffVar.a((Map<String, String>) hashMap2);
                ffVar.b(hashMap);
                ffVar.a(v.a(context));
                ffVar.a(fj.i);
                ffVar.b(fj.i);
                ffVar.d("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
                ffVar.c("http://restsdk.amap.com/v3/geocode/regeo");
                if (this.e) {
                    ffVar.a(bl.c.HTTPS);
                }
                return new String(bg.a(ffVar).a, "utf-8");
            }
            hashMap2.remove("language");
            hashMap2.put("curLocationType", !fq.m(this.c) ? "coarseLoc" : "fineLoc");
            String a3 = n.a();
            String a22 = n.a(context, a3, x.b(hashMap2));
            hashMap2.put("ts", a3);
            hashMap2.put("scode", a22);
            ffVar.b(("output=json&radius=1000&extensions=all&location=" + d2 + "," + d).getBytes(C.UTF8_NAME));
            ffVar.c(false);
            ffVar.b(true);
            ffVar.b(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.1.0", "loc", 3));
            ffVar.a((Map<String, String>) hashMap2);
            ffVar.b(hashMap);
            ffVar.a(v.a(context));
            ffVar.a(fj.i);
            ffVar.b(fj.i);
            ffVar.d("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
            ffVar.c("http://restsdk.amap.com/v3/geocode/regeo");
            if (this.e) {
            }
            return new String(bg.a(ffVar).a, "utf-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a(long j, boolean z, int i) {
        try {
            this.e = z;
            this.d = Long.valueOf(j).intValue();
            this.f = i;
        } catch (Throwable th) {
            fj.a(th, "LocNetManager", "setOption");
        }
    }
}
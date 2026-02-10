package com.tencent.tbs.one.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.tbs.logger.TBSLogger;
import com.tencent.tbs.one.impl.a.e;
import com.tencent.tbs.one.impl.a.g;
import com.tencent.tbs.one.impl.a.m;
import com.tencent.tbs.one.impl.a.n;
import com.tencent.tbs.one.impl.common.Statistics;
import com.tencent.tbs.one.impl.d.a;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
public final class b {
    private static int g = 10001;
    private static String h = "https://tbsone.imtt.qq.com";
    private static WeakReference<Context> i;
    String a = "";
    int b = 0;
    int c = 0;
    int d = 0;
    int e = 0;
    String f = "";
    private String j;
    private int k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.tbs.one.impl.b$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context a;

        AnonymousClass1(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TBSLogger.getLogPath();
            new com.tencent.tbs.one.impl.common.a.a(TBSLogger.getLogPath()).a((m) new m<byte[]>() { // from class: com.tencent.tbs.one.impl.b.1.1
                @Override // com.tencent.tbs.one.impl.a.m
                public final /* synthetic */ void a(byte[] bArr) {
                    byte[] bArr2 = bArr;
                    if (bArr2.length > 1048576 && com.tencent.tbs.one.impl.common.a.c.a(AnonymousClass1.this.a) != 3) {
                        g.b("Log size greater than 1MB, and current network is not WI-FI, log report halt!", new Object[0]);
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("Content-Type", "application/octet-stream");
                    hashMap.put("Charset", "UTF-8");
                    StringBuilder sb = new StringBuilder();
                    sb.append(bArr2.length);
                    hashMap.put("Content-length", sb.toString());
                    hashMap.put("q-proxy-log", "tbsonelog");
                    hashMap.put("q-guid", com.tencent.tbs.one.impl.common.a.c.a());
                    hashMap.put("q-params", "");
                    hashMap.put("openrandom", "tbsonelog");
                    hashMap.put("openmode", com.tencent.tbs.one.impl.common.a.c.d(AnonymousClass1.this.a));
                    new com.tencent.tbs.one.impl.d.a(AnonymousClass1.this.a, "https://qprostat.imtt.qq.com", "POST", hashMap, bArr2).a((m) new m<Integer>() { // from class: com.tencent.tbs.one.impl.b.1.1.1
                        @Override // com.tencent.tbs.one.impl.a.m
                        public final /* synthetic */ void a(Integer num) {
                            b.b(AnonymousClass1.this.a);
                        }
                    });
                }
            });
        }
    }

    private b(String str, int i2) {
        this.j = str;
        this.k = i2;
    }

    public static b a(String str, int i2) {
        return new b(str, i2);
    }

    public static synchronized void a() {
        synchronized (b.class) {
            Context context = i.get();
            if (context == null) {
                g.c("Null context! Have you initialized Statistic with null context or haven't initialized Statistic?", new Throwable("Null context!"));
                return;
            }
            int c = c();
            if (c > 0 && c == com.tencent.tbs.one.impl.common.a.c.c(context)) {
                g.a("Detected logs have been uploaded in this version, log report ignored.", new Object[0]);
                return;
            }
            com.tencent.tbs.one.impl.common.a.b.a();
            com.tencent.tbs.one.impl.common.a.b.a(new AnonymousClass1(context));
        }
    }

    public static void a(Context context) {
        i = new WeakReference<>(context);
        c(context);
    }

    public static void a(boolean z) {
        h = z ? "https://tbsone.sparta.html5.qq.com" : "https://tbsone.imtt.qq.com";
    }

    static /* synthetic */ void b(Context context) {
        try {
            File file = new File(TBSLogger.getLogPath(), "log.lock");
            if (!file.exists()) {
                if (file.createNewFile()) {
                    file.getAbsolutePath();
                } else {
                    g.c("Create log upload lock failed!", new Object[0]);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(com.tencent.tbs.one.impl.common.a.c.c(context));
            com.tencent.tbs.one.impl.a.d.a(sb.toString(), "utf-8", file);
        } catch (IOException e) {
            g.c("Exception when write log upload lock:" + e.getMessage(), new Object[0]);
            e.printStackTrace();
        }
    }

    private static int c() {
        File file = new File(TBSLogger.getLogPath(), "log.lock");
        if (file.exists()) {
            try {
                String a = com.tencent.tbs.one.impl.a.d.a(new FileInputStream(file), "utf-8");
                if (TextUtils.isEmpty(a)) {
                    return -1;
                }
                return Integer.parseInt(a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    private static void c(Context context) {
        if (context != null && com.tencent.tbs.one.impl.common.a.d.c(context)) {
            try {
                d(context);
            } catch (Throwable unused) {
            }
        }
    }

    private static synchronized void d(final Context context) {
        synchronized (b.class) {
            ArrayList<String> a = com.tencent.tbs.one.impl.common.a.d.a(context);
            if (a.isEmpty()) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("PROTV", 1);
            hashMap.put("FUNC", 2);
            hashMap.put("CPUABI", Build.CPU_ABI);
            hashMap.put("APPVERNAME", com.tencent.tbs.one.impl.common.a.c.b(context));
            hashMap.put("APPPKG", context.getPackageName());
            hashMap.put("ONECODE", "5");
            hashMap.put("MODEL", com.tencent.tbs.one.impl.common.a.c.d(context));
            hashMap.put("ADV", Build.VERSION.RELEASE);
            hashMap.put("IMEI", n.a(context));
            StringBuilder sb = new StringBuilder();
            sb.append(g);
            hashMap.put("CODE", sb.toString());
            HashMap hashMap2 = new HashMap(hashMap);
            hashMap2.put("DESCRIPTION", e.a(Constants.ACCEPT_TIME_SEPARATOR_SP, a));
            String jSONObject = new JSONObject(hashMap2).toString();
            g.a(jSONObject, new Object[0]);
            com.tencent.tbs.one.impl.d.a aVar = new com.tencent.tbs.one.impl.d.a(context, h, "POST", null, jSONObject.getBytes());
            aVar.f = new a.InterfaceC0049a() { // from class: com.tencent.tbs.one.impl.b.2
                @Override // com.tencent.tbs.one.impl.d.a.InterfaceC0049a
                public final void a(int i2, Map<String, List<String>> map, InputStream inputStream) {
                    if (inputStream == null) {
                        return;
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                        byteArrayOutputStream.close();
                        inputStream.close();
                        String str = new String(byteArrayOutputStream.toByteArray());
                        g.a(str, new Object[0]);
                        int i3 = new JSONObject(str).getInt("CODE");
                        if (i3 == 0) {
                            g.a("Statistic report successfully!", new Object[0]);
                            return;
                        }
                        g.c("Statistic report error! Code: " + i3, new Object[0]);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            };
            aVar.a((m) new m<Integer>() { // from class: com.tencent.tbs.one.impl.b.3
                @Override // com.tencent.tbs.one.impl.a.m
                public final void a(int i2, String str, Throwable th) {
                    g.c(str, th);
                }

                @Override // com.tencent.tbs.one.impl.a.m
                public final /* synthetic */ void a(Integer num) {
                    com.tencent.tbs.one.impl.common.a.d.b(context);
                    g.a("Statistic upload complete with http response code: %d", num);
                }
            });
        }
    }

    public final void b() {
        try {
            Context context = i.get();
            int i2 = 1;
            if (context == null) {
                g.c("Null context! Have you initialized Statistic with null context or haven't initialized Statistic?", new Throwable("Null context!"));
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("_");
            sb.append(this.b);
            sb.append(".");
            sb.append(this.c);
            sb.append("_");
            sb.append(this.d);
            sb.append(".");
            sb.append(this.e);
            if (TextUtils.equals(Statistics.EVENT_ACTION, this.j)) {
                i2 = 0;
            } else if (!TextUtils.equals(Statistics.EVENT_ERROR, this.j)) {
                i2 = -1;
            }
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(sb)) {
                sb2.append(":D=");
                sb2.append((CharSequence) sb);
            }
            sb2.append(":C=");
            sb2.append(i2);
            sb2.append(".");
            sb2.append(this.k);
            sb2.append(":A=");
            sb2.append(com.tencent.tbs.one.impl.common.a.c.a(context));
            if (!TextUtils.isEmpty(this.f)) {
                sb2.append(":V=");
                sb2.append(this.f);
            }
            sb2.append(":T=");
            sb2.append(System.currentTimeMillis());
            String sb3 = sb2.toString();
            ArrayList<String> a = com.tencent.tbs.one.impl.common.a.d.a(context);
            if (a.size() >= 20) {
                a.remove(0);
            }
            a.add(sb3);
            SharedPreferences.Editor edit = context.getSharedPreferences("com.tencent.tbs.one.report", 4).edit();
            edit.putString("stat_not_yet_sent", e.a(Constants.ACCEPT_TIME_SEPARATOR_SP, a));
            edit.apply();
            c(context);
        } catch (Throwable unused) {
        }
    }
}
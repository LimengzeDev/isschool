package com.alipay.apmobilesecuritysdk.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.d.e;
import com.alipay.apmobilesecuritysdk.e.b;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.security.mobile.module.http.model.c;
import com.alipay.security.mobile.module.http.model.d;
import com.example.is.BuildConfig;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

public final class a {
    private Context a;
    private com.alipay.apmobilesecuritysdk.b.a b = com.alipay.apmobilesecuritysdk.b.a.a();
    private int c = 4;

    public a(Context context) {
        this.a = context;
    }

    public static String a(Context context) {
        String b = b(context);
        return com.alipay.security.mobile.module.a.a.a(b) ? h.f(context) : b;
    }

    public static String a(Context context, String str) {
        try {
            b();
            String a = i.a(str);
            if (com.alipay.security.mobile.module.a.a.a(a)) {
                String a2 = g.a(context, str);
                i.a(str, a2);
                return !com.alipay.security.mobile.module.a.a.a(a2) ? a2 : "";
            }
            return a;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int random = ((int) (Math.random() * 24.0d * 60.0d * 60.0d)) * 1;
        for (int i = 0; i < 3; i++) {
            try {
                String[] split = strArr[i].split(" ");
                if (split != null && split.length == 2) {
                    Date date = new Date();
                    Date parse = simpleDateFormat.parse(split[0] + " 00:00:00");
                    Date parse2 = simpleDateFormat.parse(split[1] + " 23:59:59");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(parse2);
                    calendar.add(13, random);
                    Date time = calendar.getTime();
                    if (date.after(parse) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private c b(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        b b;
        b c;
        String str4 = "";
        try {
            Context context = this.a;
            d dVar = new d();
            String a = com.alipay.security.mobile.module.a.a.a(map, "appName", "");
            String a2 = com.alipay.security.mobile.module.a.a.a(map, "sessionId", "");
            String a3 = com.alipay.security.mobile.module.a.a.a(map, "rpcVersion", "");
            String a4 = a(context, a);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = h.d(context);
            if (com.alipay.security.mobile.module.a.a.b(a2)) {
                dVar.c = a2;
            } else {
                dVar.c = a4;
            }
            dVar.d = securityToken;
            dVar.e = d;
            dVar.a = BuildConfig.DEVICE_TYPE;
            com.alipay.apmobilesecuritysdk.e.c c2 = com.alipay.apmobilesecuritysdk.e.d.c(context);
            if (c2 != null) {
                str2 = c2.a;
                str = c2.c;
            } else {
                str = "";
                str2 = str;
            }
            if (com.alipay.security.mobile.module.a.a.a(str2) && (c = com.alipay.apmobilesecuritysdk.e.a.c(context)) != null) {
                str2 = c.a;
                str = c.c;
            }
            com.alipay.apmobilesecuritysdk.e.c b2 = com.alipay.apmobilesecuritysdk.e.d.b();
            if (b2 != null) {
                str4 = b2.a;
                str3 = b2.c;
            } else {
                str3 = "";
            }
            if (com.alipay.security.mobile.module.a.a.a(str4) && (b = com.alipay.apmobilesecuritysdk.e.a.b()) != null) {
                str4 = b.a;
                str3 = b.c;
            }
            dVar.h = str2;
            dVar.g = str4;
            dVar.j = a3;
            if (com.alipay.security.mobile.module.a.a.a(str2)) {
                dVar.b = str4;
                dVar.i = str3;
            } else {
                dVar.b = str2;
                dVar.i = str;
            }
            dVar.f = e.a(context, map);
            return com.alipay.security.mobile.module.http.d.b(this.a, this.b.c()).a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            com.alipay.apmobilesecuritysdk.c.a.a(th);
            return null;
        }
    }

    private static String b(Context context) {
        try {
            String b = i.b();
            if (com.alipay.security.mobile.module.a.a.a(b)) {
                com.alipay.apmobilesecuritysdk.e.c b2 = com.alipay.apmobilesecuritysdk.e.d.b(context);
                if (b2 != null) {
                    i.a(b2);
                    String str = b2.a;
                    if (com.alipay.security.mobile.module.a.a.b(str)) {
                        return str;
                    }
                }
                b b3 = com.alipay.apmobilesecuritysdk.e.a.b(context);
                if (b3 != null) {
                    i.a(b3);
                    String str2 = b3.a;
                    return com.alipay.security.mobile.module.a.a.b(str2) ? str2 : "";
                }
                return "";
            }
            return b;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i = 0; i < 5; i++) {
                String str = strArr[i];
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                File file = new File(externalStorageDirectory, ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5 A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:3:0x0008, B:5:0x0039, B:8:0x0042, B:37:0x00c0, B:68:0x01e6, B:70:0x0201, B:72:0x0207, B:74:0x020d, B:78:0x0216, B:80:0x021c, B:40:0x00d5, B:42:0x00ed, B:48:0x00fa, B:49:0x010a, B:51:0x0111, B:55:0x0123, B:57:0x0173, B:59:0x017d, B:61:0x0185, B:63:0x0192, B:65:0x019c, B:67:0x01a4, B:66:0x01a0, B:60:0x0181, B:11:0x0057, B:13:0x0065, B:16:0x0070, B:18:0x0076, B:21:0x0081, B:24:0x008a, B:27:0x0097, B:30:0x00a4, B:33:0x00b2), top: B:86:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0201 A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:3:0x0008, B:5:0x0039, B:8:0x0042, B:37:0x00c0, B:68:0x01e6, B:70:0x0201, B:72:0x0207, B:74:0x020d, B:78:0x0216, B:80:0x021c, B:40:0x00d5, B:42:0x00ed, B:48:0x00fa, B:49:0x010a, B:51:0x0111, B:55:0x0123, B:57:0x0173, B:59:0x017d, B:61:0x0185, B:63:0x0192, B:65:0x019c, B:67:0x01a4, B:66:0x01a0, B:60:0x0181, B:11:0x0057, B:13:0x0065, B:16:0x0070, B:18:0x0076, B:21:0x0081, B:24:0x008a, B:27:0x0097, B:30:0x00a4, B:33:0x00b2), top: B:86:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0207 A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:3:0x0008, B:5:0x0039, B:8:0x0042, B:37:0x00c0, B:68:0x01e6, B:70:0x0201, B:72:0x0207, B:74:0x020d, B:78:0x0216, B:80:0x021c, B:40:0x00d5, B:42:0x00ed, B:48:0x00fa, B:49:0x010a, B:51:0x0111, B:55:0x0123, B:57:0x0173, B:59:0x017d, B:61:0x0185, B:63:0x0192, B:65:0x019c, B:67:0x01a4, B:66:0x01a0, B:60:0x0181, B:11:0x0057, B:13:0x0065, B:16:0x0070, B:18:0x0076, B:21:0x0081, B:24:0x008a, B:27:0x0097, B:30:0x00a4, B:33:0x00b2), top: B:86:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0216 A[Catch: Exception -> 0x023e, TryCatch #0 {Exception -> 0x023e, blocks: (B:3:0x0008, B:5:0x0039, B:8:0x0042, B:37:0x00c0, B:68:0x01e6, B:70:0x0201, B:72:0x0207, B:74:0x020d, B:78:0x0216, B:80:0x021c, B:40:0x00d5, B:42:0x00ed, B:48:0x00fa, B:49:0x010a, B:51:0x0111, B:55:0x0123, B:57:0x0173, B:59:0x017d, B:61:0x0185, B:63:0x0192, B:65:0x019c, B:67:0x01a4, B:66:0x01a0, B:60:0x0181, B:11:0x0057, B:13:0x0065, B:16:0x0070, B:18:0x0076, B:21:0x0081, B:24:0x008a, B:27:0x0097, B:30:0x00a4, B:33:0x00b2), top: B:86:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Map<String, String> map) {
        String a;
        boolean z;
        boolean z2;
        int i;
        String str;
        com.alipay.security.mobile.module.http.v2.a b;
        Context context;
        NetworkInfo activeNetworkInfo;
        try {
            com.alipay.apmobilesecuritysdk.c.a.a(this.a, com.alipay.security.mobile.module.a.a.a(map, "tid", ""), com.alipay.security.mobile.module.a.a.a(map, com.alipay.sdk.cons.b.g, ""), a(this.a));
            a = com.alipay.security.mobile.module.a.a.a(map, "appName", "");
            b();
            b(this.a);
            a(this.a, a);
            i.a();
            z = false;
        } catch (Exception e) {
            com.alipay.apmobilesecuritysdk.c.a.a(e);
        }
        if (!a() && !com.alipay.apmobilesecuritysdk.common.a.a(this.a)) {
            e.a();
            if (!(!com.alipay.security.mobile.module.a.a.a(e.b(this.a, map), i.c()))) {
                String a2 = com.alipay.security.mobile.module.a.a.a(map, "tid", "");
                String a3 = com.alipay.security.mobile.module.a.a.a(map, com.alipay.sdk.cons.b.g, "");
                if (com.alipay.security.mobile.module.a.a.b(a2)) {
                    if (!com.alipay.security.mobile.module.a.a.a(a2, i.d())) {
                    }
                }
                if (com.alipay.security.mobile.module.a.a.b(a3)) {
                    if (!com.alipay.security.mobile.module.a.a.a(a3, i.e())) {
                    }
                }
                if (i.a(this.a, a)) {
                    if (!com.alipay.security.mobile.module.a.a.a(a(this.a, a))) {
                        if (com.alipay.security.mobile.module.a.a.a(b(this.a))) {
                        }
                        z2 = false;
                        Context context2 = this.a;
                        com.alipay.security.mobile.module.b.b.a();
                        h.b(context2, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
                        if (z2) {
                            new com.alipay.apmobilesecuritysdk.c.b();
                            UmidSdkWrapper.startUmidTaskSync(this.a, com.alipay.apmobilesecuritysdk.b.a.a().b());
                            c b2 = b(map);
                            int a4 = b2 != null ? b2.a() : 2;
                            if (a4 != 1) {
                                if (a4 != 3) {
                                    if (b2 != null) {
                                        str = "Server error, result:" + b2.b;
                                    } else {
                                        str = "Server error, returned null";
                                    }
                                    com.alipay.apmobilesecuritysdk.c.a.a(str);
                                    if (com.alipay.security.mobile.module.a.a.a(a(this.a, a))) {
                                        i = 4;
                                    }
                                } else {
                                    i = 1;
                                }
                                this.c = i;
                                b = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                                context = this.a;
                                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                                activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                                if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1) {
                                    z = true;
                                }
                                if (z && h.c(context)) {
                                    new com.alipay.security.mobile.module.d.b(context.getFilesDir().getAbsolutePath() + "/log/ap", b).a();
                                }
                                return this.c;
                            }
                            h.a(this.a, b2.b());
                            h.d(this.a, b2.c());
                            h.e(this.a, b2.l);
                            h.a(this.a, b2.m);
                            h.f(this.a, b2.n);
                            h.g(this.a, b2.p);
                            i.c(e.b(this.a, map));
                            i.a(a, b2.i);
                            i.b(b2.h);
                            i.d(b2.o);
                            String a5 = com.alipay.security.mobile.module.a.a.a(map, "tid", "");
                            if (!com.alipay.security.mobile.module.a.a.b(a5) || com.alipay.security.mobile.module.a.a.a(a5, i.d())) {
                                a5 = i.d();
                            } else {
                                i.e(a5);
                            }
                            i.e(a5);
                            String a6 = com.alipay.security.mobile.module.a.a.a(map, com.alipay.sdk.cons.b.g, "");
                            if (!com.alipay.security.mobile.module.a.a.b(a6) || com.alipay.security.mobile.module.a.a.a(a6, i.e())) {
                                a6 = i.e();
                            } else {
                                i.f(a6);
                            }
                            i.f(a6);
                            i.a();
                            com.alipay.apmobilesecuritysdk.e.d.a(this.a, i.g());
                            com.alipay.apmobilesecuritysdk.e.d.a();
                            com.alipay.apmobilesecuritysdk.e.a.a(this.a, new b(i.b(), i.c(), i.f()));
                            com.alipay.apmobilesecuritysdk.e.a.a();
                            g.a(this.a, a, i.a(a));
                            g.a();
                            h.a(this.a, a, System.currentTimeMillis());
                        }
                        i = 0;
                        this.c = i;
                        b = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
                        context = this.a;
                        ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
                        if (connectivityManager2 != null) {
                        }
                        if (activeNetworkInfo != null) {
                            z = true;
                        }
                        if (z) {
                            new com.alipay.security.mobile.module.d.b(context.getFilesDir().getAbsolutePath() + "/log/ap", b).a();
                        }
                        return this.c;
                    }
                }
            }
            z2 = true;
            Context context22 = this.a;
            com.alipay.security.mobile.module.b.b.a();
            h.b(context22, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
            if (z2) {
            }
            i = 0;
            this.c = i;
            b = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
            context = this.a;
            ConnectivityManager connectivityManager22 = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager22 != null) {
            }
            if (activeNetworkInfo != null) {
            }
            if (z) {
            }
            return this.c;
        }
        if (!com.alipay.security.mobile.module.a.a.a(a(this.a, a))) {
            if (com.alipay.security.mobile.module.a.a.a(b(this.a))) {
            }
            z2 = false;
            Context context222 = this.a;
            com.alipay.security.mobile.module.b.b.a();
            h.b(context222, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
            if (z2) {
            }
            i = 0;
            this.c = i;
            b = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
            context = this.a;
            ConnectivityManager connectivityManager222 = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager222 != null) {
            }
            if (activeNetworkInfo != null) {
            }
            if (z) {
            }
            return this.c;
        }
        z2 = true;
        Context context2222 = this.a;
        com.alipay.security.mobile.module.b.b.a();
        h.b(context2222, String.valueOf(com.alipay.security.mobile.module.b.b.n()));
        if (z2) {
        }
        i = 0;
        this.c = i;
        b = com.alipay.security.mobile.module.http.d.b(this.a, this.b.c());
        context = this.a;
        ConnectivityManager connectivityManager2222 = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager2222 != null) {
        }
        if (activeNetworkInfo != null) {
        }
        if (z) {
        }
        return this.c;
    }
}
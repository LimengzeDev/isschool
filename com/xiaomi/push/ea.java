package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import com.xiaomi.push.service.XMJobService;

public final class ea {

    /* renamed from: a  reason: collision with other field name */
    private static a f381a;

    /* renamed from: a  reason: collision with other field name */
    private static final String f382a = XMJobService.class.getCanonicalName();
    private static int a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        void a();

        void a(boolean z);

        /* renamed from: a  reason: collision with other method in class */
        boolean mo340a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
        if (r7.equals(com.xiaomi.push.s.a(r9, r6.name).getSuperclass().getCanonicalName()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(applicationContext.getPackageName())) {
            f381a = new eb(applicationContext);
            return;
        }
        int i = 0;
        try {
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 4);
            if (packageInfo.services != null) {
                ServiceInfo[] serviceInfoArr = packageInfo.services;
                int length = serviceInfoArr.length;
                int i2 = 0;
                while (i < length) {
                    try {
                        ServiceInfo serviceInfo = serviceInfoArr[i];
                        if ("android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                            String str = f382a;
                            if (!str.equals(serviceInfo.name)) {
                            }
                            i2 = 1;
                            if (i2 == 1) {
                                break;
                            }
                        }
                        if (f382a.equals(serviceInfo.name) && "android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                            i = 1;
                            break;
                        }
                        i++;
                    } catch (Exception e) {
                        e = e;
                        i = i2;
                        com.xiaomi.channel.commonutils.logger.b.m14a("check service err : " + e.getMessage());
                        if (i != 0) {
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        f381a = new eb(applicationContext);
                    }
                }
                i = i2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (i != 0 && s.m606a(applicationContext)) {
            throw new RuntimeException("Should export service: " + f382a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
        }
        int i32 = Build.VERSION.SDK_INT;
        f381a = new eb(applicationContext);
    }

    public static synchronized void a(Context context, int i) {
        synchronized (ea.class) {
            int i2 = a;
            if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
                if (i == 2) {
                    a = 2;
                } else {
                    a = 0;
                }
            }
            int i3 = a;
            if (i2 != i3 && i3 == 2) {
                a();
                f381a = new ed(context);
            }
        }
    }

    public static synchronized void a(boolean z) {
        synchronized (ea.class) {
            if (f381a == null) {
                com.xiaomi.channel.commonutils.logger.b.m14a("timer is not initialized");
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] register alarm. (" + z + ")");
            f381a.a(z);
        }
    }

    public static synchronized void a() {
        synchronized (ea.class) {
            if (f381a == null) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("[Alarm] stop alarm.");
            f381a.a();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized boolean m339a() {
        synchronized (ea.class) {
            a aVar = f381a;
            if (aVar == null) {
                return false;
            }
            return aVar.mo340a();
        }
    }
}
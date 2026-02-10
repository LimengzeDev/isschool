package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.push.gl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

public class af {
    private static Context a;

    /* renamed from: a  reason: collision with other field name */
    private static Object f942a;

    /* renamed from: a  reason: collision with other field name */
    private static WeakHashMap<Integer, af> f943a = new WeakHashMap<>();

    /* renamed from: a  reason: collision with other field name */
    private static boolean f944a;

    /* renamed from: a  reason: collision with other field name */
    private String f945a;
    private String b;

    private af(String str) {
        this.f945a = str;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Context m649a() {
        return a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m650a() {
        return this.f945a;
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f945a + "}";
    }

    public static af a(Context context, String str) {
        a(context);
        int hashCode = str.hashCode();
        af afVar = f943a.get(Integer.valueOf(hashCode));
        if (afVar == null) {
            af afVar2 = new af(str);
            f943a.put(Integer.valueOf(hashCode), afVar2);
            return afVar2;
        }
        return afVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m646a(Context context) {
        a(context);
        return m645a();
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String a2 = a("mipush|%s|%s", str2, "");
        return str.startsWith(a2) ? a("mipush_%s_%s", str2, str.replace(a2, "")) : str;
    }

    private static void a(Context context) {
        if (a == null) {
            a = context.getApplicationContext();
            NotificationManager a2 = a();
            Boolean bool = (Boolean) com.xiaomi.push.ax.a((Object) a2, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m644a("fwk is support.init:" + bool);
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            f944a = booleanValue;
            if (booleanValue) {
                f942a = com.xiaomi.push.ax.a((Object) a2, "getService", new Object[0]);
            }
        }
    }

    private static NotificationManager a() {
        return (NotificationManager) a.getSystemService("notification");
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m645a() {
        if (com.xiaomi.push.j.m590a() && ah.a(a).a(gl.NotificationBelongToAppSwitch.a(), true)) {
            return f944a;
        }
        return false;
    }

    private static int a(String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                return a.getPackageManager().getPackageUid(str, 0);
            } catch (Exception unused) {
                return -1;
            }
        }
        return -1;
    }

    private static Object a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    private static <T> T a(Object obj) {
        if (obj != null) {
            try {
                return (T) obj.getClass().getMethod("getList", new Class[0]).invoke(obj, new Object[0]);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    private static String a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    public static String b(String str, String str2) {
        return a(m645a() ? "mipush|%s|%s" : "mipush_%s_%s", str, str2);
    }

    private String b(String str) {
        return b(this.f945a, str);
    }

    String b() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = b("default");
        }
        return this.b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m653a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(b(""));
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m651a(String str) {
        if (TextUtils.isEmpty(str)) {
            return b();
        }
        return com.xiaomi.push.j.m591a(m649a()) ? b(str) : str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c(String str, String str2) {
        return m645a() ? str : str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(NotificationChannel notificationChannel) {
        String str = this.f945a;
        try {
            if (m645a()) {
                int a2 = a(str);
                if (a2 != -1) {
                    com.xiaomi.push.ax.b(f942a, "createNotificationChannelsForPackage", str, Integer.valueOf(a2), a(Arrays.asList(notificationChannel)));
                }
            } else {
                a().createNotificationChannel(notificationChannel);
            }
        } catch (Exception e) {
            m644a("createNotificationChannel error" + e);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public NotificationChannel m648a(String str) {
        NotificationChannel notificationChannel = null;
        try {
            if (m645a()) {
                List<NotificationChannel> m652a = m652a();
                if (m652a != null) {
                    for (NotificationChannel notificationChannel2 : m652a) {
                        if (str.equals(notificationChannel2.getId())) {
                            notificationChannel = notificationChannel2;
                            break;
                        }
                    }
                }
            } else {
                notificationChannel = a().getNotificationChannel(str);
            }
        } catch (Exception e) {
            m644a("getNotificationChannel error" + e);
        }
        return notificationChannel;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:10:0x0038
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    /* renamed from: a  reason: collision with other method in class */
    public java.util.List<android.app.NotificationChannel> m652a() {
        /*
            r9 = this;
            java.lang.String r0 = r9.f945a
            r1 = 0
            boolean r2 = m645a()     // Catch: java.lang.Exception -> L7a
            if (r2 == 0) goto L3d
            int r2 = a(r0)     // Catch: java.lang.Exception -> L7a
            r3 = -1
            if (r2 == r3) goto L3b
            java.lang.Object r3 = com.xiaomi.push.service.af.f942a     // Catch: java.lang.Exception -> L7a
            java.lang.String r4 = "getNotificationChannelsForPackage"
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L7a
            r6 = 0
            r5[r6] = r0     // Catch: java.lang.Exception -> L7a
            r7 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L7a
            r5[r7] = r2     // Catch: java.lang.Exception -> L7a
            r2 = 2
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L7a
            r5[r2] = r6     // Catch: java.lang.Exception -> L7a
            java.lang.Object r2 = com.xiaomi.push.ax.a(r3, r4, r5)     // Catch: java.lang.Exception -> L7a
            java.lang.Object r2 = a(r2)     // Catch: java.lang.Exception -> L7a
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Exception -> L7a
            java.lang.String r1 = "mipush|%s|%s"
            r8 = r2
            r2 = r1
            r1 = r8
            goto L47
        L38:
            r0 = move-exception
            r1 = r2
            goto L7b
        L3b:
            r2 = r1
            goto L47
        L3d:
            android.app.NotificationManager r2 = a()     // Catch: java.lang.Exception -> L7a
            java.util.List r1 = r2.getNotificationChannels()     // Catch: java.lang.Exception -> L7a
            java.lang.String r2 = "mipush_%s_%s"
        L47:
            boolean r3 = com.xiaomi.push.j.m590a()     // Catch: java.lang.Exception -> L7a
            if (r3 == 0) goto L8f
            if (r1 == 0) goto L8f
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L7a
            r3.<init>()     // Catch: java.lang.Exception -> L7a
            java.lang.String r4 = ""
            java.lang.String r0 = a(r2, r0, r4)     // Catch: java.lang.Exception -> L7a
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Exception -> L7a
        L5e:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Exception -> L7a
            if (r4 == 0) goto L78
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Exception -> L7a
            android.app.NotificationChannel r4 = (android.app.NotificationChannel) r4     // Catch: java.lang.Exception -> L7a
            java.lang.String r5 = r4.getId()     // Catch: java.lang.Exception -> L7a
            boolean r5 = r5.startsWith(r0)     // Catch: java.lang.Exception -> L7a
            if (r5 == 0) goto L5e
            r3.add(r4)     // Catch: java.lang.Exception -> L7a
            goto L5e
        L78:
            r1 = r3
            goto L8f
        L7a:
            r0 = move-exception
        L7b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getNotificationChannels error "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            m644a(r0)
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.af.m652a():java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f945a;
        try {
            if (z) {
                int a2 = a(str);
                if (a2 != -1) {
                    com.xiaomi.push.ax.b(f942a, "updateNotificationChannelForPackage", str, Integer.valueOf(a2), notificationChannel);
                }
            } else {
                a(notificationChannel);
            }
        } catch (Exception e) {
            m644a("updateNotificationChannel error " + e);
        }
    }

    public void a(int i, Notification notification) {
        String str = this.f945a;
        NotificationManager a2 = a();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (!m645a()) {
                a2.notify(i, notification);
                return;
            }
            if (i2 >= 19) {
                notification.extras.putString("xmsf_target_package", str);
            }
            if (i2 >= 29) {
                a2.notifyAsPackage(str, null, i, notification);
            } else {
                a2.notify(i, notification);
            }
        } catch (Exception unused) {
        }
    }

    public void a(int i) {
        String str = this.f945a;
        try {
            if (m645a()) {
                int a2 = com.xiaomi.push.i.a();
                String packageName = m649a().getPackageName();
                if (Build.VERSION.SDK_INT >= 30) {
                    com.xiaomi.push.ax.b(f942a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(a2));
                } else {
                    com.xiaomi.push.ax.b(f942a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(a2));
                }
                m644a("cancel succ:" + i);
                return;
            }
            a().cancel(i);
        } catch (Exception e) {
            m644a("cancel error" + e);
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public List<StatusBarNotification> m654b() {
        StatusBarNotification[] m647a;
        String str = this.f945a;
        NotificationManager a2 = a();
        ArrayList arrayList = null;
        try {
            if (m645a()) {
                int a3 = com.xiaomi.push.i.a();
                if (a3 != -1) {
                    return (List) a(com.xiaomi.push.ax.a(f942a, "getAppActiveNotifications", str, Integer.valueOf(a3)));
                }
                return null;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                m647a = a2.getActiveNotifications();
            } else {
                m647a = m647a();
            }
            if (m647a == null || m647a.length <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (StatusBarNotification statusBarNotification : m647a) {
                    if (str.equals(ag.c(statusBarNotification.getNotification()))) {
                        arrayList2.add(statusBarNotification);
                    }
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                m644a("getActiveNotifications error " + th);
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private StatusBarNotification[] m647a() {
        if (com.xiaomi.push.j.m591a(m649a())) {
            try {
                Object a2 = com.xiaomi.push.ax.a(f942a, "getActiveNotifications", m649a().getPackageName());
                if (a2 instanceof StatusBarNotification[]) {
                    return (StatusBarNotification[]) a2;
                }
                return null;
            } catch (Throwable th) {
                m644a("getAllNotifications error " + th);
                return null;
            }
        }
        return null;
    }

    /* renamed from: a  reason: collision with other method in class */
    static void m644a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m14a("NMHelper:" + str);
    }
}
package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.push.af;
import com.xiaomi.push.dw;
import java.util.List;
import java.util.Map;

public class bb {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, Map<String, String> map, dw dwVar, long j) {
        if (map == null || dwVar == null || !com.xiaomi.push.j.m591a(context) || !m681a(map)) {
            return;
        }
        int a = a(map);
        int b = b(map);
        if (a > 0 && b <= a) {
            dwVar.setPriority(2);
            Bundle bundle = new Bundle();
            bundle.putLong("mipush_org_when", j);
            bundle.putBoolean("mipush_n_top_flag", true);
            if (b > 0) {
                bundle.putInt("mipush_n_top_fre", b);
            }
            bundle.putInt("mipush_n_top_prd", a);
            dwVar.addExtras(bundle);
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.d("set top notification failed - period:" + a + " frequency:" + b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public static void m680a(Context context, String str, int i, String str2, Notification notification) {
        if (com.xiaomi.push.j.m591a(context) && notification != null && notification.extras.getBoolean("mipush_n_top_flag", false)) {
            c(context, str, i, str2, notification);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m681a(Map<String, String> map) {
        String str = map.get("notification_top_repeat");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean parseBoolean = Boolean.parseBoolean(str);
        com.xiaomi.channel.commonutils.logger.b.c("top notification' repeat is " + parseBoolean);
        return parseBoolean;
    }

    private static int a(Map<String, String> map) {
        return Math.max(0, com.xiaomi.push.t.a(map.get("notification_top_period"), 0));
    }

    private static int b(Map<String, String> map) {
        return Math.max(0, com.xiaomi.push.t.a(map.get("notification_top_frequency"), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, String str, int i, String str2, Notification notification) {
        af a;
        Notification a2;
        int i2;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || Build.VERSION.SDK_INT < 26 || (a2 = a(notification, i, str2, (a = af.a(context, str)))) == null) {
            return;
        }
        boolean z = notification != null;
        if (a2.getGroupAlertBehavior() != 1) {
            com.xiaomi.push.ax.a((Object) a2, "mGroupAlertBehavior", (Object) 1);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = a2.extras.getLong("mipush_org_when", 0L);
        int i3 = a2.extras.getInt("mipush_n_top_fre", 0);
        int i4 = a2.extras.getInt("mipush_n_top_prd", 0);
        if (i4 <= 0 || i4 < i3) {
            return;
        }
        long j2 = (i4 * 1000) + j;
        if (j >= currentTimeMillis || currentTimeMillis >= j2) {
            i2 = 0;
        } else {
            i2 = i3 > 0 ? (int) Math.min((j2 - currentTimeMillis) / 1000, i3) : i4;
        }
        if (!z) {
            if (i2 > 0) {
                a2.when = currentTimeMillis;
                com.xiaomi.channel.commonutils.logger.b.m14a("update top notification: " + str2);
                a.a(i, a2);
            } else {
                Notification.Builder recoverBuilder = Notification.Builder.recoverBuilder(context, a2);
                recoverBuilder.setPriority(0);
                recoverBuilder.setWhen(currentTimeMillis);
                Bundle extras = recoverBuilder.getExtras();
                if (extras != null) {
                    extras.remove("mipush_n_top_flag");
                    extras.remove("mipush_org_when");
                    extras.remove("mipush_n_top_fre");
                    extras.remove("mipush_n_top_prd");
                    recoverBuilder.setExtras(extras);
                }
                com.xiaomi.channel.commonutils.logger.b.m14a("update top notification to common: " + str2);
                a.a(i, recoverBuilder.build());
            }
        }
        if (i2 > 0) {
            com.xiaomi.channel.commonutils.logger.b.m14a("schedule top notification next update delay: " + i2);
            com.xiaomi.push.af.a(context).m97a(b(i, str2));
            com.xiaomi.push.af.a(context).b(a(context, str, i, str2, (Notification) null), i2);
        }
    }

    private static Notification a(Notification notification, int i, String str, af afVar) {
        if (notification != null) {
            if (!str.equals(notification.extras.getString("message_id"))) {
                notification = null;
            }
            return notification;
        }
        List<StatusBarNotification> m654b = afVar.m654b();
        if (m654b != null) {
            for (StatusBarNotification statusBarNotification : m654b) {
                Notification notification2 = statusBarNotification.getNotification();
                String string = notification2.extras.getString("message_id");
                if (i == statusBarNotification.getId() && str.equals(string)) {
                    return notification2;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i, String str) {
        return "n_top_update_" + i + "_" + str;
    }

    private static af.a a(final Context context, final String str, final int i, final String str2, final Notification notification) {
        return new af.a() { // from class: com.xiaomi.push.service.bb.1
            @Override // com.xiaomi.push.af.a
            /* renamed from: a */
            public String mo149a() {
                return bb.b(i, str2);
            }

            @Override // java.lang.Runnable
            public void run() {
                bb.c(context, str, i, str2, notification);
            }
        };
    }
}
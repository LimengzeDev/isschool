package com.xiaomi.push.service;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.ag;
import java.util.ArrayList;
import java.util.List;

public class f {

    /* renamed from: a  reason: collision with other field name */
    private static final int[] f1006a = {1, 2, 4, 8, 16};
    private static final SparseArray<ag.a<String, String, String>> a = new SparseArray<ag.a<String, String, String>>(5) { // from class: com.xiaomi.push.service.f.1
        {
            put(1, ag.b);
            put(2, ag.c);
            put(4, ag.d);
            put(8, ag.f);
            put(16, ag.e);
        }
    };
    private static final SparseArray<Integer> b = new SparseArray<Integer>(5) { // from class: com.xiaomi.push.service.f.2
        {
            put(1, 32);
            put(2, 16);
            put(4, 8);
            put(8, 4);
            put(16, 2);
        }
    };

    private static boolean a(int i, int i2) {
        return i >= 4 || (i2 & 2) > 0 || (i2 & 1) > 0 || (i2 & 8) > 0 || (i2 & 16) > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(String str, String str2) {
        int i = m683a(str, str2, 8) ? 8 : 0;
        if (m683a(str, str2, 16)) {
            i |= 16;
        }
        if (m683a(str, str2, 1)) {
            i |= 1;
        }
        if (m683a(str, str2, 2)) {
            i |= 2;
        }
        return m683a(str, str2, 4) ? i | 4 : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, String str, String str2, int i, String str3, boolean z, int i2) {
        if (com.xiaomi.push.j.m591a(context) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            int a2 = com.xiaomi.push.t.a(str3, 0);
            boolean a3 = a(i, a2);
            if (z) {
                a(str, str2, a2, i2);
                if (a3) {
                    synchronized (f.class) {
                        a(a(context), a2, str2);
                    }
                    return;
                }
                return;
            }
            synchronized (f.class) {
                SharedPreferences a4 = a(context);
                if (a3 || a4.contains(str2)) {
                    a(a4, a2, str, str2, i2);
                    if (a3) {
                        a(a4, a2, str2);
                    } else {
                        a(a4, str2);
                    }
                }
            }
        } else if (com.xiaomi.push.j.m591a(context)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("ChannelPC: can`t setup permission with permissionCode:" + String.valueOf(str3) + " channelId:" + String.valueOf(str2) + " targetPkg:" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, String str) {
        List<NotificationChannel> m652a;
        if (!com.xiaomi.push.j.m591a(context) || TextUtils.isEmpty(str) || (m652a = af.a(context, str).m652a()) == null) {
            return;
        }
        synchronized (f.class) {
            SharedPreferences a2 = a(context);
            ArrayList arrayList = new ArrayList();
            for (NotificationChannel notificationChannel : m652a) {
                String str2 = (String) com.xiaomi.push.ax.a(notificationChannel, "mId");
                if (!TextUtils.isEmpty(str2) && a2.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            if (arrayList.size() > 0) {
                a(a2, arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, String str2, int i, int i2) {
        int[] iArr;
        for (int i3 : f1006a) {
            if ((b.get(i3).intValue() & i2) == 0) {
                a(str, str2, i3, (i & i3) > 0);
            } else {
                com.xiaomi.channel.commonutils.logger.b.m14a("ChannelPermissions.grantPermission:" + str + Constants.COLON_SEPARATOR + str2 + ": <" + i3 + "> :stoped by userLock");
            }
        }
    }

    private static void a(String str, String str2, int i, boolean z) {
        boolean a2 = ag.a(com.xiaomi.push.s.m603a(), str, str2, a.get(i), z);
        com.xiaomi.channel.commonutils.logger.b.m14a("ChannelPermissions.grantPermission:" + str + Constants.COLON_SEPARATOR + str2 + ": <" + i + "=" + z + "> :" + a2);
    }

    public static int a(String str, String str2, int i) {
        return ag.a(com.xiaomi.push.s.m603a(), str, str2, a.get(i));
    }

    /* renamed from: a  reason: collision with other method in class */
    public static Bundle m682a(String str, String str2) {
        return ag.a(com.xiaomi.push.s.m603a(), str, str2);
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m683a(String str, String str2, int i) {
        boolean z = ag.a(com.xiaomi.push.s.m603a(), str, str2, a.get(i)) == 1;
        com.xiaomi.channel.commonutils.logger.b.m14a("ChannelPermissions.checkPermission:" + str + Constants.COLON_SEPARATOR + str2 + ": <" + i + "=" + z + ">");
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
        if (r1 == 0) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context, String str, NotificationChannel notificationChannel) {
        int a2;
        if (Build.VERSION.SDK_INT >= 26 && context != null && !TextUtils.isEmpty(str) && notificationChannel != null) {
            int i = (notificationChannel.getImportance() != 0 ? 1 : 2) | 0;
            int i2 = 4;
            if (ag.a()) {
                Bundle m682a = m682a(str, notificationChannel.getId());
                if (m682a.containsKey(ag.f.c)) {
                    i |= (!m682a.getBoolean(ag.f.c) || notificationChannel.getImportance() < 4) ? 8 : 8;
                }
                if (m682a.containsKey(ag.e.c)) {
                    i |= m682a.getBoolean(ag.e.c) ? 16 : 32;
                }
            } else {
                int a3 = a(str, notificationChannel.getId(), 8);
                if (a3 == 1) {
                    if (notificationChannel.getImportance() >= 4) {
                        i |= 4;
                        a2 = a(str, notificationChannel.getId(), 16);
                        if (a2 != 1) {
                            i |= 16;
                        } else if (a2 == 0) {
                            i |= 32;
                        }
                    }
                    i |= 8;
                    a2 = a(str, notificationChannel.getId(), 16);
                    if (a2 != 1) {
                    }
                }
            }
            return (notificationChannel.getSound() != null ? i | 64 : i | 128) | (notificationChannel.shouldVibrate() ? 256 : 512);
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("context|packageName|channel must not be null ");
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
        if (r1 == 0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context, String str, String str2) {
        int i;
        if (Build.VERSION.SDK_INT >= 26 && context != null && !TextUtils.isEmpty(str)) {
            af a2 = af.a(context, str);
            if (a2 != null) {
                NotificationChannel m648a = a2.m648a(a2.m651a(str2));
                if (m648a != null) {
                    int i2 = (m648a.getImportance() != 0 ? 1 : 2) | 0;
                    int a3 = a(str, m648a.getId(), 8);
                    if (a3 == 1) {
                        if (m648a.getImportance() >= 4) {
                            i2 |= 4;
                        }
                        i2 |= 8;
                    }
                    int a4 = a(str, m648a.getId(), 16);
                    if (a4 == 1) {
                        i = i2 | 16;
                    } else if (a4 != 0) {
                        return i2;
                    } else {
                        i = i2 | 32;
                    }
                    return i;
                }
                com.xiaomi.channel.commonutils.logger.b.m14a("Channel must not be null");
                return 0;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("create NMHelper error");
            return 0;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("Must greater than or equal android O and context|packageName not be null");
        return 0;
    }

    private static void a(SharedPreferences sharedPreferences, int i, String str, String str2, int i2) {
        if (sharedPreferences.getInt(str2, 0) != i) {
            a(str, str2, i, i2);
        }
    }

    private static void a(SharedPreferences sharedPreferences, int i, String str) {
        sharedPreferences.edit().putInt(str, i).commit();
    }

    private static void a(SharedPreferences sharedPreferences, String str) {
        a(sharedPreferences, new ArrayList<String>(str) { // from class: com.xiaomi.push.service.f.3
            final /* synthetic */ String a;

            {
                this.a = str;
                add(str);
            }
        });
    }

    private static void a(SharedPreferences sharedPreferences, List<String> list) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        for (String str : list) {
            edit.remove(str);
        }
        edit.commit();
    }

    private static SharedPreferences a(Context context) {
        return context.getSharedPreferences("ch_permission_cache_file", 0);
    }
}
package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.push.C0114r;
import com.xiaomi.push.gt;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ac {
    private static final boolean a = Log.isLoggable("NCHelper", 3);

    private static void a(af afVar, NotificationChannel notificationChannel, String str) {
        int i;
        char c;
        int i2;
        Context m649a = afVar.m649a();
        String id = notificationChannel.getId();
        String a2 = af.a(id, afVar.m650a());
        boolean z = a;
        if (z) {
            a("appChannelId:" + id + " oldChannelId:" + a2);
        }
        if (com.xiaomi.push.j.m591a(m649a) && !TextUtils.equals(id, a2)) {
            NotificationManager notificationManager = (NotificationManager) m649a.getSystemService("notification");
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(a2);
            NotificationChannel m648a = afVar.m648a(id);
            if (z) {
                a("xmsfChannel:" + notificationChannel2);
                a("appChannel:" + m648a);
            }
            if (notificationChannel2 != null) {
                NotificationChannel a3 = a(id, notificationChannel2);
                if (z) {
                    a("copyXmsf copyXmsfChannel:" + a3);
                }
                if (m648a != null) {
                    i2 = a(m648a);
                    afVar.a(a3, i2 == 0);
                    c = 3;
                } else {
                    i2 = a(notificationChannel2);
                    a(m649a, afVar, a3, i2, notificationChannel2.getId());
                    c = 4;
                }
                b(m649a, id);
                notificationManager.deleteNotificationChannel(a2);
            } else if (m648a != null) {
                if (m638a(m649a, id) || !a(notificationChannel, m648a)) {
                    i2 = 0;
                    c = 0;
                } else {
                    if (z) {
                        a("appHack updateNotificationChannel:" + notificationChannel);
                    }
                    i2 = a(m648a);
                    afVar.a(notificationChannel, i2 == 0);
                    c = 2;
                }
            } else {
                if (z) {
                    a("appHack createNotificationChannel:" + notificationChannel);
                }
                afVar.a(notificationChannel);
                i2 = 0;
                c = 1;
            }
            i = i2;
        } else {
            NotificationChannel m648a2 = afVar.m648a(id);
            if (z) {
                a("elseLogic getNotificationChannel:" + m648a2);
            }
            if (m648a2 == null) {
                afVar.a(notificationChannel);
            }
            i = 0;
            c = 0;
        }
        f.a(afVar.m649a(), afVar.m650a(), id, notificationChannel.getImportance(), str, c == 1 || c == 4 || c == 3, i);
    }

    private static boolean a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        boolean z2 = true;
        if (TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            z = false;
        } else {
            if (a) {
                a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (a) {
                a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (a) {
                a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + " " + notificationChannel2.getImportance());
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (a) {
                a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (a) {
                a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        if ((notificationChannel.getSound() != null) != (notificationChannel2.getSound() != null)) {
            notificationChannel.setSound(null, null);
            if (a) {
                a("appHack channelConfigLowerCompare:setSound");
            }
        } else {
            z2 = z;
        }
        if (a) {
            a("appHack channelConfigLowerCompare:isDifferent:" + z2);
        }
        return z2;
    }

    private static int a(NotificationChannel notificationChannel) {
        int i = 0;
        try {
            i = ((Integer) com.xiaomi.push.ax.b((Object) notificationChannel, "getUserLockedFields", new Object[0])).intValue();
            if (a) {
                a("isUserLockedChannel:" + i + " " + notificationChannel);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m15a("NCHelper", "is user locked error" + e);
        }
        return i;
    }

    private static NotificationChannel a(String str, NotificationChannel notificationChannel) {
        NotificationChannel notificationChannel2 = new NotificationChannel(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannel2.setDescription(notificationChannel.getDescription());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannel2;
    }

    private static void b(Context context, String str) {
        if (a) {
            a("recordCopiedChannel:" + str);
        }
        a(context).edit().putBoolean(str, true).apply();
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m638a(Context context, String str) {
        if (a) {
            a("checkCopeidChannel:newFullChannelId:" + str + "  " + a(context).getBoolean(str, false));
        }
        return a(context).getBoolean(str, false);
    }

    private static void a(Context context, List<String> list) {
        if (a) {
            a("deleteCopiedChannelRecord:" + list);
        }
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = a(context).edit();
        for (String str : list) {
            edit.remove(str);
        }
        edit.apply();
    }

    private static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    public static String a(af afVar, String str, CharSequence charSequence, String str2, int i, int i2, String str3, String str4) {
        String m651a = afVar.m651a(str);
        boolean z = a;
        if (z) {
            a("createChannel: appChannelId:" + m651a + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i2 + " channelSoundStr:" + str3 + " channelPermissions:" + str4);
        }
        NotificationChannel notificationChannel = new NotificationChannel(m651a, charSequence, i2);
        notificationChannel.setDescription(str2);
        notificationChannel.enableVibration((i & 2) != 0);
        notificationChannel.enableLights((i & 4) != 0);
        if ((i & 1) != 0) {
            if (!TextUtils.isEmpty(str3)) {
                if (str3.startsWith("android.resource://" + afVar.m650a())) {
                    notificationChannel.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
        } else {
            notificationChannel.setSound(null, null);
        }
        if (z) {
            a("create channel:" + notificationChannel);
        }
        a(afVar, notificationChannel, str4);
        return m651a;
    }

    private static void a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m15a("NCHelper", str);
    }

    public static void a(Context context, String str) {
        if (!com.xiaomi.push.j.m591a(context) || TextUtils.isEmpty(str)) {
            return;
        }
        c(context, str);
        f.a(context, str);
    }

    private static void c(Context context, String str) {
        try {
            af a2 = af.a(context, str);
            Set<String> keySet = a(context).getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (String str2 : keySet) {
                if (a2.m653a(str2)) {
                    arrayList.add(str2);
                    if (a) {
                        a("delete channel copy record:" + str2);
                    }
                }
            }
            a(context, arrayList);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(gt gtVar) {
        if (gtVar == null || gtVar.f596a == null || !gtVar.f596a.containsKey("REMOVE_CHANNEL_MARK")) {
            return;
        }
        gtVar.f592a = 0;
        gtVar.f596a.remove("channel_id");
        gtVar.f596a.remove("channel_importance");
        gtVar.f596a.remove("channel_name");
        gtVar.f596a.remove("channel_description");
        gtVar.f596a.remove("channel_perm");
        com.xiaomi.channel.commonutils.logger.b.m14a("delete channel info by:" + gtVar.f596a.get("REMOVE_CHANNEL_MARK"));
        gtVar.f596a.remove("REMOVE_CHANNEL_MARK");
    }

    static void a(Context context, af afVar, NotificationChannel notificationChannel, int i, String str) {
        if (i > 0) {
            int a2 = C0114r.m602a(context) ? f.a(context.getPackageName(), str) : 0;
            NotificationChannel a3 = a(notificationChannel.getId(), notificationChannel);
            if ((i & 32) != 0) {
                if (notificationChannel.getSound() != null) {
                    a3.setSound(null, null);
                } else {
                    a3.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if ((i & 16) != 0) {
                if (notificationChannel.shouldVibrate()) {
                    a3.enableVibration(false);
                } else {
                    a3.enableVibration(true);
                }
            }
            if ((i & 8) != 0) {
                if (notificationChannel.shouldShowLights()) {
                    a3.enableLights(false);
                } else {
                    a3.enableLights(true);
                }
            }
            if ((i & 4) != 0) {
                int importance = notificationChannel.getImportance() - 1;
                if (importance <= 0) {
                    importance = 2;
                }
                a3.setImportance(importance);
            }
            if ((i & 2) != 0) {
                a3.setLockscreenVisibility(notificationChannel.getLockscreenVisibility() - 1);
            }
            afVar.a(a3);
            afVar.a(notificationChannel, true);
            f.a(afVar.m650a(), notificationChannel.getId(), a2, 0);
            return;
        }
        afVar.a(notificationChannel);
    }
}
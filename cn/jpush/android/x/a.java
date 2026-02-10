package cn.jpush.android.x;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import java.util.Locale;

public class a {

    /* renamed from: cn.jpush.android.x.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class C0032a {
        public String a;
        public CharSequence b;
        public int c;
        public int d;
        public boolean e;
        public int f;
        public String g;
        public Uri h;
        public boolean i;

        public C0032a(String str, CharSequence charSequence, int i, int i2, String str2, int i3) {
            this.a = str;
            this.b = charSequence;
            this.c = i;
            this.f = i2;
            this.g = str2;
            this.d = i3;
            this.e = -1 != i3;
        }
    }

    public static int a(int i) {
        if (i != -2) {
            if (i != -1) {
                return (i == 1 || i == 2) ? 4 : 3;
            }
            return 2;
        }
        return 1;
    }

    private static String a(Context context, int i) {
        boolean z;
        String str;
        String str2 = i != -2 ? i != -1 ? (i == 1 || i == 2) ? "HIGH" : "DEFAULT" : "LOW" : "MIN";
        String str3 = "";
        try {
            String str4 = "jg_channel_name_p_" + str2.toLowerCase();
            int identifier = context.getResources().getIdentifier(str4, "string", context.getPackageName());
            if (identifier != 0) {
                str3 = context.getResources().getString(identifier);
                str = "found " + str3 + " from resource by name:" + str4;
            } else {
                str = "not found string value from resource by name:" + str4;
            }
            Logger.dd("ChannelHelper", str);
        } catch (Throwable th) {
            Logger.ww("ChannelHelper", "get resource channel ID failed:" + th.getMessage());
        }
        if (TextUtils.isEmpty(str3)) {
            try {
                z = Locale.getDefault().getLanguage().contains("zh");
            } catch (Throwable th2) {
                Logger.ww("ChannelHelper", "get language failed:" + th2.getMessage());
                z = true;
            }
            if (i == -2 || i == -1) {
                return z ? "不重要" : "LOW";
            } else if (i == 1 || i == 2) {
                return z ? "重要" : "HIGH";
            } else {
                return z ? "普通" : "NORMAL";
            }
        }
        return str3;
    }

    private static String a(Context context, int i, int i2) {
        int a = a(i);
        String str = "JPush_" + a + "_" + i2;
        String a2 = a(context, i);
        Logger.d("ChannelHelper", "channelId:" + str + ",channelName:" + a2 + ",importance:" + a);
        return a(context, str, a2, a, i2, null, false) ? str : "";
    }

    private static String a(C0032a c0032a) {
        String str = "JPush_" + c0032a.d + "_" + c0032a.f;
        if (c0032a.h != null) {
            return str + "_" + c0032a.g;
        }
        return str;
    }

    public static void a(Context context) {
        a(context, -1, 0);
        a(context, 0, 7);
    }

    public static void a(Context context, Notification.Builder builder, String str, CharSequence charSequence, int i, int i2, String str2, int i3) {
        C0032a c0032a = new C0032a(str, charSequence, i, i2, str2, i3);
        a(context, c0032a);
        b.a(context, builder, c0032a);
    }

    public static void a(Context context, Notification notification, String str, CharSequence charSequence, int i, int i2, String str2, int i3) {
        C0032a c0032a = new C0032a(str, charSequence, i, i2, str2, i3);
        a(context, c0032a);
        b.a(notification, c0032a);
    }

    public static void a(Context context, C0032a c0032a) {
        NotificationChannel b;
        NotificationChannel b2;
        if (b.c(context)) {
            Logger.d("ChannelHelper", "in silence push time,change defaults to 0");
            c0032a.a = "";
            c0032a.f = 0;
            c0032a.g = null;
        } else if (Build.VERSION.SDK_INT >= 26 && (b = b(context, c0032a)) != null) {
            c0032a.a = b.getId();
            c0032a.b = b.getName();
            c0032a.d = b.getImportance();
            c0032a.c = b(c0032a.d);
            c0032a.h = b.getSound();
            if (c0032a.h != null) {
                c0032a.g = c0032a.h.getPath();
            }
            c0032a.i = true;
            return;
        }
        if (c0032a.c == -2 || c0032a.c == -1) {
            c0032a.f = 0;
            c0032a.g = null;
        } else if (c0032a.c >= 0 && c0032a.f == 0 && TextUtils.isEmpty(c0032a.g)) {
            c0032a.c = -1;
        }
        c0032a.f &= 7;
        if (c0032a.c == 2) {
            c0032a.c = 1;
        }
        c0032a.d = a(c0032a.c);
        c0032a.c = b(c0032a.d);
        c0032a.h = b.a(context, c0032a.g);
        if (c0032a.h != null) {
            c0032a.f &= -2;
        } else {
            c0032a.g = null;
        }
        if (TextUtils.isEmpty(c0032a.a)) {
            c0032a.a = a(c0032a);
            if (Build.VERSION.SDK_INT >= 26 && (b2 = b(context, c0032a)) != null) {
                c0032a.a = b2.getId();
                c0032a.b = b2.getName();
                c0032a.i = true;
                return;
            }
        }
        if (TextUtils.isEmpty(c0032a.b)) {
            c0032a.b = ("KG_channel_normal".equals(c0032a.a) && "com.tencent.karaoke".equals(context.getPackageName())) ? "普通_K歌" : a(context, c0032a.c);
        }
        Logger.d("ChannelHelper", "create channelId:" + c0032a.a + ",channelName:" + ((Object) c0032a.b) + ",soundUri:" + c0032a.h + ",importance:" + c0032a.d + ", hasImportance:" + c0032a.e);
        c0032a.i = a(context, c0032a.a, c0032a.b, c0032a.d, c0032a.f, c0032a.h, c0032a.e);
    }

    private static boolean a(Context context, String str, CharSequence charSequence, int i, int i2, Uri uri, boolean z) {
        if (Build.VERSION.SDK_INT < 26 || context.getApplicationInfo().targetSdkVersion < 26) {
            Logger.d("ChannelHelper", "sdkversion < 26, no need use notificationChannel!");
            return false;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                Logger.ee("ChannelHelper", "NotificationManager is null!");
                return false;
            }
            Logger.dd("ChannelHelper", "prepare NotificationChannel, channelId=" + str + "");
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
            if (notificationChannel != null) {
                notificationChannel.setName(charSequence);
                if (z) {
                    notificationChannel.setImportance(i);
                    Logger.dd("ChannelHelper", "prepare NotificationChannel, channelId: " + str + "set importance:" + i);
                }
                notificationManager.createNotificationChannel(notificationChannel);
                return true;
            }
            NotificationChannel notificationChannel2 = new NotificationChannel(str, charSequence, i);
            if (Build.VERSION.SDK_INT < 28 || notificationManager.getNotificationChannelGroup("JIGUANG_CHANNEL_GROUP") == null) {
                notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("JIGUANG_CHANNEL_GROUP", cn.jpush.android.ad.a.b(context)));
            }
            notificationChannel2.setGroup("JIGUANG_CHANNEL_GROUP");
            notificationChannel2.enableLights((i2 & 4) != 0);
            notificationChannel2.enableVibration((i2 & 2) != 0);
            if (uri != null) {
                notificationChannel2.setSound(uri, null);
            } else {
                if (!((i2 & 1) != 0)) {
                    notificationChannel2.setSound(null, null);
                }
            }
            notificationManager.createNotificationChannel(notificationChannel2);
            return true;
        } catch (Throwable th) {
            Logger.ee("ChannelHelper", "new NotificationChannel fail:" + th);
            return false;
        }
    }

    public static int b(int i) {
        if (i == 0 || i == 1) {
            return -2;
        }
        if (i != 2) {
            return (i == 4 || i == 5) ? 1 : 0;
        }
        return -1;
    }

    private static NotificationChannel b(Context context, C0032a c0032a) {
        try {
        } catch (Throwable th) {
            Logger.e("ChannelHelper", "config channelID error,will use sdk default channel ID:" + th);
        }
        if (Build.VERSION.SDK_INT >= 26 && c0032a != null) {
            String str = c0032a.a;
            if (!TextUtils.isEmpty(str)) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
                if (notificationChannel != null) {
                    if (c0032a.e) {
                        int a = a(c0032a.c);
                        notificationChannel.setImportance(a);
                        Logger.dd("ChannelHelper", "channel has created: " + str + ",set importance:" + a);
                    }
                    Logger.dd("ChannelHelper", "channel has created: " + str);
                    return notificationChannel;
                }
                Logger.dd("ChannelHelper", "not found channed id from user set,will use sdk default channel ID");
            }
            return null;
        }
        return null;
    }
}
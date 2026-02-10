package cn.jpush.android.x;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import cn.jpush.android.ad.l;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.api.PushNotificationBuilder;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.JNotifyActivity;
import cn.jpush.android.service.JPushMessageService;
import cn.jpush.android.ui.PopWinActivity;
import cn.jpush.android.ui.PushActivity;
import cn.jpush.android.x.a;
import cn.jpush.android.x.e;
import java.io.File;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.UUID;
import java.util.zip.Adler32;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    private static Boolean a;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static class a extends cn.jpush.android.ad.f {
        private Context a;
        private cn.jpush.android.d.d b;

        public a(Context context, cn.jpush.android.d.d dVar) {
            this.a = context;
            this.b = dVar;
            this.e = "NotificationHelper#NotifyAction";
        }

        public static void a(Context context, cn.jpush.android.d.d dVar) {
            b.g(context, dVar);
            if (dVar.ac != 0 && dVar.ac != 4) {
                b.f(context, dVar);
                return;
            }
            cn.jpush.android.helper.c.a(dVar.d, 995L, context);
            b.b(context, dVar);
        }

        @Override // cn.jpush.android.ad.f
        public void a() {
            try {
                long b = cn.jpush.android.ad.b.b(this.b.au);
                long b2 = cn.jpush.android.ad.b.b(this.b.av);
                if (b > 0 && b == b2) {
                    Logger.ww("NotificationHelper", "the beginTime == endTime,not deal this notification");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i = (b2 > 0L ? 1 : (b2 == 0L ? 0 : -1));
                if (i > 0) {
                    if (b2 < b) {
                        Logger.e("NotificationHelper", "illegal argument, endTime earlier than beginTime");
                        return;
                    } else if (b2 < currentTimeMillis) {
                        Logger.w("NotificationHelper", this.b.d + " already end");
                        cn.jpush.android.helper.c.a(this.b.d, 1034L, this.a);
                        return;
                    }
                }
                if (b >= currentTimeMillis) {
                    e.a().a(this.a, new e.a(b, this.b, false));
                    cn.jpush.android.helper.c.a(this.b.d, 1035L, this.a);
                    return;
                }
                a(this.a, this.b);
                if (i > 0) {
                    e.a().a(this.a, new e.a(b2, b.a(this.b)));
                }
            } catch (Throwable th) {
                Logger.w("NotificationHelper", "run NotifyAction failed:" + th.getMessage());
            }
        }
    }

    private static int a(int i) {
        if (i != 0) {
            if (i != 1) {
                return i != 2 ? 1 : 32;
            }
            return 16;
        }
        return 1;
    }

    public static int a(cn.jpush.android.d.d dVar) {
        return a(TextUtils.isEmpty(dVar.h) ? dVar.d : dVar.h, 0);
    }

    public static int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            Logger.d("NotificationHelper", "action:getNotificationID - empty messageId");
            return 0;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            Logger.w("NotificationHelper", "Ths msgId is not a integer");
            Adler32 adler32 = new Adler32();
            adler32.update(str.getBytes());
            int value = (int) adler32.getValue();
            return value < 0 ? Math.abs(value) : value;
        }
    }

    private static Notification a(Notification.Builder builder) {
        try {
            return Build.VERSION.SDK_INT >= 16 ? builder.build() : builder.getNotification();
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "Build notification error:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Notification a(Context context, cn.jpush.android.d.d dVar, c cVar, c cVar2) {
        StringBuilder sb;
        String str;
        a.C0032a c0032a = new a.C0032a(dVar.H, "", dVar.C, dVar.G, dVar.at, dVar.D);
        cn.jpush.android.x.a.a(context, c0032a);
        if (Build.VERSION.SDK_INT < 11) {
            Notification notification = new Notification(g.a(context), dVar.x, System.currentTimeMillis());
            a(notification, c0032a);
            if (dVar.u == null) {
                dVar.u = context.getApplicationInfo().name;
            }
            a(notification, context, dVar.u, dVar.x, (PendingIntent) null);
            return notification;
        }
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle(dVar.u).setContentText(dVar.x).setTicker(dVar.x);
        a(JPushConstants.mApplicationContext, builder, cVar, cVar2);
        if (Build.VERSION.SDK_INT >= 17) {
            builder.setShowWhen(true);
        }
        a(context, builder, c0032a);
        if (!d(context, c0032a.a)) {
            cn.jpush.android.helper.c.a(dVar.d, 1037L, context);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            if (dVar.y == 1 && !TextUtils.isEmpty(dVar.z)) {
                Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
                bigTextStyle.bigText(dVar.z);
                builder.setStyle(bigTextStyle);
            }
            if (dVar.y == 2 && !TextUtils.isEmpty(dVar.B)) {
                Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
                try {
                    TreeMap treeMap = new TreeMap();
                    JSONObject jSONObject = new JSONObject(dVar.B);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        treeMap.put(next, jSONObject.optString(next));
                    }
                    for (String str2 : treeMap.values()) {
                        inboxStyle.addLine(str2);
                    }
                    inboxStyle.setSummaryText(" + " + jSONObject.length() + " new messages");
                } catch (Throwable th) {
                    Logger.ee("NotificationHelper", "Set inbox style error: " + th.getMessage());
                }
                builder.setStyle(inboxStyle);
            }
            if (dVar.y == 3 && !TextUtils.isEmpty(dVar.A)) {
                Logger.i("NotificationHelper", "Set notification BPS with picture path:" + dVar.A);
                try {
                    Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
                    bigPictureStyle.bigPicture(BitmapFactory.decodeFile(dVar.A));
                    builder.setStyle(bigPictureStyle);
                } catch (OutOfMemoryError e) {
                    e = e;
                    sb = new StringBuilder();
                    str = "Create bitmap failed caused by OutOfMemoryError.error:";
                    sb.append(str);
                    sb.append(e);
                    Logger.ww("NotificationHelper", sb.toString());
                    if (!TextUtils.isEmpty(dVar.E)) {
                        builder.setCategory(dVar.E);
                    }
                    return a(builder);
                } catch (Throwable th2) {
                    e = th2;
                    sb = new StringBuilder();
                    str = "Create big picture style failed. error:";
                    sb.append(str);
                    sb.append(e);
                    Logger.ww("NotificationHelper", sb.toString());
                    if (!TextUtils.isEmpty(dVar.E)) {
                    }
                    return a(builder);
                }
            }
            if (!TextUtils.isEmpty(dVar.E) && Build.VERSION.SDK_INT >= 21) {
                builder.setCategory(dVar.E);
            }
        }
        return a(builder);
    }

    public static Intent a(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PushActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        if (!cn.jpush.android.ad.a.i(context) && Build.VERSION.SDK_INT >= 11) {
            intent.addFlags(32768);
        }
        return intent;
    }

    private static Icon a(String str) {
        try {
            if (new File(str).exists()) {
                return Icon.createWithFilePath(str);
            }
            Logger.w("NotificationHelper", "icon file doesn't exist, path=" + str);
            return null;
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "createIcon err:" + th);
            return null;
        }
    }

    public static Uri a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (context.getResources().getIdentifier(str, "raw", context.getPackageName()) == 0) {
                Logger.d("NotificationHelper", "not found sound=" + str);
                return null;
            }
            Uri parse = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
            StringBuilder sb = new StringBuilder();
            sb.append("found sound uri=");
            sb.append(parse);
            Logger.d("NotificationHelper", sb.toString());
            return parse;
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "find sound e:" + th);
            return null;
        }
    }

    private static PushNotificationBuilder a(Context context, NotificationMessage notificationMessage) {
        try {
            Class<?> cls = Class.forName("cn.jpush.android.support.JPushSupport");
            return (PushNotificationBuilder) cls.getDeclaredMethod("getNotificationBuilder", Context.class, NotificationMessage.class).invoke(cls, context, notificationMessage);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static c a(Context context, String str, int i) {
        c cVar = new c();
        Object b = b(context, str, i);
        if (b == null) {
            cVar.a(973L);
            return cVar;
        }
        if (Build.VERSION.SDK_INT >= 23 && (b instanceof Icon)) {
            cVar.a(102);
            cVar.a(b);
        } else if (!(b instanceof Bitmap)) {
            cVar.a(973L);
            return cVar;
        } else {
            cVar.a(100);
            cVar.a((Bitmap) b);
        }
        return cVar;
    }

    public static c a(Context context, String str, String str2, String str3, String str4, String str5) {
        Icon a2;
        c cVar = new c();
        String str6 = "";
        int i = 0;
        try {
            if (TextUtils.isEmpty(str3)) {
                Logger.d("NotificationHelper", "[buildSmallIcon] smallIcon is empty");
            } else if (cn.jpush.android.ad.a.c(str3)) {
                str6 = d(JPushConstants.mApplicationContext, str3, 307200);
            } else {
                i = JPushConstants.mApplicationContext.getResources().getIdentifier(str3, "drawable", JPushConstants.mApplicationContext.getPackageName());
            }
        } catch (Throwable th) {
            Logger.d("NotificationHelper", "load small icon failed:" + th.getMessage());
        }
        if (!TextUtils.isEmpty(str6)) {
            try {
                Bitmap decodeFile = cn.jpush.android.ad.c.a(str6) ? BitmapFactory.decodeFile(str6) : null;
                if (decodeFile != null) {
                    Logger.d("NotificationHelper", "set small icon with path bitmap:" + decodeFile);
                    cVar.a(100);
                    cVar.a(decodeFile);
                    return cVar;
                }
                Logger.d("NotificationHelper", "not set small icon by bitmap");
                if (Build.VERSION.SDK_INT >= 23 && (a2 = a(str6)) != null) {
                    Logger.d("NotificationHelper", "set small icon success by path:" + str6);
                    cVar.a(102);
                    cVar.a(a2);
                    return cVar;
                }
            } catch (Throwable unused) {
                Logger.w("NotificationHelper", "resource not found with sdcard path");
            }
        }
        if (i != 0) {
            cVar.a(101);
            cVar.b(i);
            Logger.d("NotificationHelper", "set small icon success by resId:" + i + ",resName:" + str3);
            return cVar;
        } else if (TextUtils.isEmpty(str2) || str2.equals(context.getPackageName())) {
            int a3 = g.a(context);
            if (a3 == 0) {
                cVar.a(972L);
                return cVar;
            }
            cVar.a(101);
            cVar.b(a3);
            Logger.d("NotificationHelper", "set small icon success by mine icon resId:" + a3);
            return cVar;
        } else {
            try {
                if (!cn.jpush.android.ad.a.a(context, str2, str5)) {
                    Logger.w("NotificationHelper", "targetApp ：" + str2 + " is not install,will give up notify the msg");
                    cVar.a(993L);
                    return cVar;
                }
                Bitmap c = c(context, str2);
                if (c == null) {
                    Logger.w("NotificationHelper", "not found targetApp small icon bitmap,will give up notify the msg");
                    cVar.a(972L);
                    return cVar;
                }
                cVar.a(100);
                cVar.a(c);
                Logger.d("NotificationHelper", "set small icon success by targetAppBitmap");
                return cVar;
            } catch (Throwable th2) {
                Logger.w("NotificationHelper", "set small icon by targetApp icon bitmap failed:" + th2.getMessage());
                cVar.a(972L);
                return cVar;
            }
        }
    }

    private static String a(Context context, String str, String str2) {
        if (!cn.jpush.android.ad.a.a(str, false)) {
            Logger.i("NotificationHelper", "The url is not a picture resources.");
            return "";
        }
        Logger.i("NotificationHelper", "The url is a picture resources.");
        String str3 = cn.jpush.android.ad.c.c(context, str2) + (str2 + cn.jpush.android.ad.a.b(str));
        Logger.i("NotificationHelper", "Big picture notification resource path: " + str3);
        byte[] a2 = cn.jpush.android.w.a.a(str, 5, 5000L, 4);
        return (a2 == null || !cn.jpush.android.ad.c.a(str3, a2)) ? "" : str3;
    }

    public static void a(Notification notification, Context context, String str, String str2, PendingIntent pendingIntent) {
        try {
            Class.forName("android.app.Notification").getDeclaredMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, str, str2, pendingIntent);
        } catch (Exception unused) {
        }
    }

    public static void a(Notification notification, a.C0032a c0032a) {
        if (c0032a != null) {
            try {
                if (Build.VERSION.SDK_INT < 16) {
                    notification.defaults = c0032a.f;
                    notification.sound = c0032a.h;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context) {
        while (true) {
            Integer valueOf = Integer.valueOf(f.a());
            if (valueOf.intValue() == 0) {
                return;
            }
            d(context, valueOf.intValue());
        }
    }

    public static void a(Context context, int i, int i2, String str) {
        a(context, i, i2, str, (Bundle) null);
    }

    public static void a(Context context, int i, int i2, String str, Bundle bundle) {
        try {
            String messageServiceClass = JPushConstants.getMessageServiceClass(context);
            if (TextUtils.isEmpty(messageServiceClass)) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName(context, messageServiceClass);
            intent.setAction(cn.jpush.android.ad.a.e(context, "cmd_msg"));
            intent.putExtra("cmd", i);
            intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i2);
            intent.putExtra("message", str);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (JPushConstants.getPushMessageService(context) != null) {
                cn.jpush.android.helper.a.a(JPushConstants.getPushMessageService(context), context, intent);
            } else {
                context.startService(intent);
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "sendCmdMsgToUser failed:" + th.getMessage());
        }
    }

    public static void a(Context context, int i, boolean z) {
        try {
            boolean z2 = true;
            if (d(context) != 1) {
                z2 = false;
            }
            Logger.d("NotificationHelper", "[checkNotificationSettings] new state:" + z2 + ",last state:" + a + ",soucre:" + i + ",isFocre:" + z);
            if (!z2) {
                Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
            }
            Boolean bool = a;
            if (bool != null && z2 == bool.booleanValue() && !z) {
                Logger.d("NotificationHelper", "[checkNotificationSettings] no change");
                return;
            }
            a = Boolean.valueOf(z2);
            JPushMessageService pushMessageService = JPushConstants.getPushMessageService(context);
            if (pushMessageService != null) {
                pushMessageService.onNotificationSettingsCheck(context, a.booleanValue(), i);
            } else {
                Intent intent = new Intent(context, Class.forName(JPushConstants.getMessageServiceClass(context)));
                intent.setAction("on_noti_settings_check");
                intent.putExtra("isOn", a);
                intent.putExtra("source", i);
                context.startService(intent);
            }
            cn.jpush.android.aa.a.a().a(context, "on_check");
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "checkNotificationSettings e:" + th);
        }
    }

    public static void a(Context context, Notification.Builder builder, a.C0032a c0032a) {
        if (c0032a != null) {
            try {
                if (Build.VERSION.SDK_INT >= 26 && c0032a.i) {
                    Logger.d("NotificationHelper", "setChannelId =" + c0032a.a);
                    d(context, c0032a.a);
                    builder.setChannelId(c0032a.a);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    builder.setPriority(c0032a.c);
                    builder.setDefaults(c0032a.f);
                    builder.setSound(c0032a.h);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context, cn.jpush.android.d.d dVar) {
        Logger.d("NotificationHelper", "[processMessage] pushEntity:" + dVar);
        if (dVar.ad == 0) {
            JCoreHelper.majorExecutor(context, JPushConstants.SDK_TYPE, new a(context, dVar));
            return;
        }
        Logger.d("NotificationHelper", "Unexpected: unknown show  mode - " + dVar.ad);
    }

    public static void a(Context context, Integer num, Notification notification) {
        if (num == null) {
            return;
        }
        Key<Integer> BadgeCurNum = Key.BadgeCurNum();
        int intValue = ((Integer) Sp.get(context, BadgeCurNum)).intValue();
        if (intValue < 0) {
            intValue = 0;
        }
        if (num.intValue() != 0) {
            if (num.intValue() + intValue < 0) {
                num = Integer.valueOf(-intValue);
            }
            intValue += num.intValue();
            Sp.set(context, BadgeCurNum.set(Integer.valueOf(intValue)));
        }
        Logger.d("NotificationHelper", "curNum：" + intValue + ",addNum:" + num);
        a(context, notification, num.intValue(), intValue);
    }

    public static void a(Context context, String str, cn.jpush.android.d.d dVar, Intent intent) {
        a(context, str, dVar, intent, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4 A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #0 {all -> 0x00f8, blocks: (B:3:0x0004, B:5:0x0013, B:7:0x0019, B:9:0x0023, B:10:0x0026, B:12:0x002b, B:14:0x0031, B:15:0x0034, B:16:0x0056, B:19:0x005e, B:21:0x0066, B:47:0x00ee, B:49:0x00f4, B:22:0x0074, B:24:0x007b, B:25:0x007f, B:27:0x0087, B:28:0x008d, B:30:0x0095, B:31:0x009d, B:33:0x00a3, B:34:0x00ab, B:36:0x00b3, B:37:0x00bb, B:39:0x00c3, B:40:0x00cb, B:42:0x00d3, B:43:0x00db, B:45:0x00e3, B:46:0x00eb), top: B:54:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, String str, cn.jpush.android.d.d dVar, Intent intent, String str2) {
        Bundle extras;
        try {
            Intent intent2 = new Intent(context, Class.forName(JPushConstants.getMessageServiceClass(context)));
            if (intent != null && (extras = intent.getExtras()) != null) {
                String string = extras.getString(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA);
                if (!TextUtils.isEmpty(string)) {
                    intent2.putExtra(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA, string);
                }
            }
            intent2.setAction(str);
            if (dVar != null) {
                if (!TextUtils.isEmpty(str2)) {
                    dVar.a(str2);
                }
                intent2.putExtra("msg_data", dVar.c());
                Logger.d("NotificationHelper", "send broadcast pushEntry: " + dVar.c());
            }
            if (JPushConstants.getPushMessageService(context) != null) {
                if (str.equals(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY)) {
                    intent2.setAction(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                    JPushConstants.getPushMessageService(context).onMultiActionClicked(context, intent2);
                } else {
                    NotificationMessage notificationMessage = new NotificationMessage();
                    if (dVar != null) {
                        notificationMessage = dVar.b();
                    }
                    if (TextUtils.isEmpty(notificationMessage.appkey)) {
                        notificationMessage.appkey = JCoreHelper.getAppKey(context);
                    }
                    if (str.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                        JPushConstants.getPushMessageService(context).onNotifyMessageArrived(context, notificationMessage);
                    } else if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                        JPushConstants.getPushMessageService(context).onNotifyMessageDismiss(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                        JPushConstants.getPushMessageService(context).onNotifyMessageOpened(context, notificationMessage);
                    } else if (str.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                        JPushConstants.getPushMessageService(context).onNotifyMessageUnShow(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_IN_APP_MSG_SHOW)) {
                        JPushConstants.getPushMessageService(context).onInAppMessageShow(context, notificationMessage);
                    } else if (str.equals(JPushInterface.ACTION_IN_APP_MSG_CLICK)) {
                        JPushConstants.getPushMessageService(context).onInAppMessageClick(context, notificationMessage);
                    }
                }
                if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                    return;
                }
                cn.jpush.android.k.a.b(context, dVar);
                return;
            }
            context.startService(intent2);
            if (str.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "sendToUserReceiver failed:" + th.getMessage());
        }
    }

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
            if (!TextUtils.isEmpty(str)) {
                Logger.i("NotificationHelper", "get EMUI version is:" + str);
                return cn.jpush.android.ad.a.a(str.toLowerCase().replace("emotionui_", ""), "8.0") >= 0;
            }
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " getEmuiVersion wrong error:" + th);
        }
        return false;
    }

    private static boolean a(Notification notification, int i) {
        if (notification != null) {
            try {
                Object obj = notification.getClass().getDeclaredField("extraNotification").get(notification);
                obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean a(Context context, int i) {
        String str;
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                StatusBarNotification[] activeNotifications = ((NotificationManager) context.getSystemService("notification")).getActiveNotifications();
                Logger.d("NotificationHelper", "active size:" + activeNotifications.length);
                if (activeNotifications != null) {
                    int length = activeNotifications.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (activeNotifications[i2].getId() == i) {
                            z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (z) {
                str = "show  notification success:" + i;
            } else {
                str = "show  notification maybe failed:" + i;
            }
            Logger.dd("NotificationHelper", str);
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "[checkNotficationShow] failed:" + th.getMessage());
        }
        return z;
    }

    private static boolean a(Context context, Notification.Builder builder, c cVar, c cVar2) {
        boolean z;
        boolean z2;
        int a2 = cVar.a();
        if (a2 != 102 || Build.VERSION.SDK_INT < 23) {
            z = false;
        } else {
            builder.setSmallIcon((Icon) cVar.b());
            z = true;
        }
        if (!z && a2 == 100 && Build.VERSION.SDK_INT >= 23) {
            builder.setSmallIcon(Icon.createWithBitmap(cVar.c()));
            z = true;
        }
        if (!z && a2 == 101) {
            try {
                context.getResources().getDrawable(cVar.d());
                z2 = true;
            } catch (Throwable unused) {
                Logger.w("NotificationHelper", "resource not found with local app");
                z2 = false;
            }
            if (z2) {
                Logger.d("NotificationHelper", "set small icon by local resId:" + cVar.d());
                builder.setSmallIcon(Integer.valueOf(cVar.d()).intValue());
                z = true;
            }
        }
        if (z) {
            int a3 = cVar2.a();
            if (a3 == 102) {
                if (Build.VERSION.SDK_INT >= 23) {
                    builder.setLargeIcon((Icon) cVar2.b());
                }
            } else if (a3 == 100) {
                builder.setLargeIcon(cVar2.c());
            } else {
                Logger.d("NotificationHelper", "not set large icon");
            }
            return true;
        }
        return false;
    }

    public static boolean a(Context context, Notification notification, int i, int i2) {
        if (Build.MANUFACTURER.equalsIgnoreCase("xiaomi")) {
            return a(notification, i);
        }
        if (a()) {
            if (i2 == 0 || i != 0) {
                return g(context, i2);
            }
            return false;
        } else if (cn.jpush.android.ad.a.b()) {
            if (i2 == 0 || i != 0) {
                return f(context, i2);
            }
            return false;
        } else if (!Build.MANUFACTURER.equalsIgnoreCase("HONOR")) {
            Logger.d("NotificationHelper", "not support");
            return false;
        } else if (i2 == 0 || i != 0) {
            return e(context, i2);
        } else {
            return false;
        }
    }

    public static boolean a(Context context, Intent intent) {
        String stringExtra;
        String str = "";
        try {
            stringExtra = intent.getStringExtra("msg_data");
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return true;
        }
        Logger.d("NotificationHelper", "handleOriginalMessage string=" + stringExtra);
        JSONObject jSONObject = new JSONObject(stringExtra);
        Logger.d("NotificationHelper", "handleOriginalMessage json=" + jSONObject);
        String str2 = jSONObject.optString("messageId");
        try {
            Logger.d("NotificationHelper", "handleOriginalMessage msgID=" + str2);
            String optString = jSONObject.optString("originalMessage");
            Logger.d("NotificationHelper", "handleOriginalMessage originalMessage=" + optString);
            JSONObject jSONObject2 = new JSONObject(optString);
            Logger.d("NotificationHelper", "handleOriginalMessage jsonObject=" + jSONObject2);
            String optString2 = jSONObject2.optString("n_ssl");
            Logger.d("NotificationHelper", "handleOriginalMessage server ssl=" + optString2);
            String a2 = l.a(JCoreHelper.getUid(context) + str2);
            if (!TextUtils.isEmpty(a2)) {
                a2 = a2.toLowerCase().replace(":", "");
            }
            Logger.d("NotificationHelper", "handleOriginalMessage local ssl=" + a2);
            if (TextUtils.equals(a2, optString2)) {
                Logger.d("NotificationHelper", "handleOriginalMessage check success");
                return true;
            }
        } catch (Throwable unused2) {
            str = str2;
            str2 = str;
            Logger.d("NotificationHelper", "handleOriginalMessage check fail drop it");
            cn.jpush.android.helper.c.a(str2, 1107L, context);
            return false;
        }
        Logger.d("NotificationHelper", "handleOriginalMessage check fail drop it");
        cn.jpush.android.helper.c.a(str2, 1107L, context);
        return false;
    }

    public static boolean a(Context context, String str, cn.jpush.android.d.d dVar, NotificationMessage notificationMessage) {
        try {
        } catch (Throwable th) {
            Logger.ww("NotificationHelper", "check display foreground failed:" + th.getMessage());
        }
        if (Class.forName(str).getMethod("onNotifyMessageUnShow", Context.class, NotificationMessage.class) == null) {
            Logger.dd("NotificationHelper", "not found onNotifyMessageUnShow method");
            return false;
        }
        if (!TextUtils.isEmpty(dVar.I)) {
            if (dVar.I.equals("0")) {
                if (cn.jpush.android.ad.a.i(context)) {
                    Logger.dd("NotificationHelper", "displayForeground...");
                    a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                    cn.jpush.android.helper.c.a(dVar.d, 1060L, context);
                    return true;
                }
            } else if (!((JPushMessageService) Class.forName(str).newInstance()).isNeedShowNotification(context, notificationMessage, cn.jpush.android.ad.a.c(context))) {
                Logger.dd("NotificationHelper", "need not show notication by user");
                a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                cn.jpush.android.helper.c.a(dVar.d, 1061L, context);
                return true;
            }
        }
        return false;
    }

    public static Intent b(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PopWinActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        return intent;
    }

    public static cn.jpush.android.d.d b(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("msg_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return cn.jpush.android.d.d.b(stringExtra);
    }

    public static Object b(Context context, String str) {
        return b(context, str, 307200);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0 A[Catch: all -> 0x00ef, TryCatch #1 {all -> 0x00ef, blocks: (B:17:0x0055, B:18:0x006f, B:27:0x00a0, B:30:0x00a8, B:31:0x00be, B:41:0x00e8, B:32:0x00c2, B:34:0x00c8, B:36:0x00ce, B:19:0x0073, B:21:0x0079, B:23:0x0084), top: B:50:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(Context context, String str, int i) {
        Bitmap bitmap;
        String str2;
        String str3;
        Icon icon;
        String str4;
        if (TextUtils.isEmpty(str)) {
            Logger.d("NotificationHelper", "large icon is empty");
            return null;
        }
        String str5 = "";
        int i2 = 0;
        try {
            if (!TextUtils.isEmpty(str)) {
                if (cn.jpush.android.ad.a.c(str)) {
                    str5 = d(JPushConstants.mApplicationContext, str, i);
                } else {
                    i2 = JPushConstants.mApplicationContext.getResources().getIdentifier(str, "drawable", JPushConstants.mApplicationContext.getPackageName());
                }
            }
        } catch (Throwable th) {
            Logger.d("NotificationHelper", "load large icon failed:" + th.getMessage());
        }
        try {
            if (i2 != 0) {
                bitmap = BitmapFactory.decodeResource(context.getResources(), i2);
                str2 = "set large icon with res bitmap:" + i2;
            } else if (TextUtils.isEmpty(str5) || !new File(str5).exists()) {
                bitmap = null;
                if (bitmap == null) {
                    return bitmap;
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    if (i2 != 0) {
                        icon = Icon.createWithResource(context, i2);
                        str4 = "set large icon with res:" + i2;
                    } else {
                        if (TextUtils.isEmpty(str5)) {
                            icon = null;
                        } else {
                            icon = a(str5);
                            if (icon != null) {
                                str4 = "set large icon with path:" + str5;
                            }
                        }
                        if (icon == null) {
                            return icon;
                        }
                        str3 = "not set large icon";
                    }
                    Logger.d("NotificationHelper", str4);
                    if (icon == null) {
                    }
                } else {
                    str3 = "not set large icon by bitmap";
                }
                Logger.d("NotificationHelper", str3);
                return null;
            } else {
                bitmap = BitmapFactory.decodeFile(str5);
                str2 = "set large icon with path bitmap:" + str5;
            }
            Logger.d("NotificationHelper", str2);
            if (bitmap == null) {
            }
        } catch (Throwable th2) {
            Logger.w("NotificationHelper", "setLargeIcon failed:" + th2.getMessage());
            return null;
        }
    }

    public static void b(Context context, int i) {
        int a2;
        if (!f.b(i)) {
            f.a(i);
        }
        int i2 = cn.jpush.android.cache.a.i(context);
        Logger.d("NotificationHelper", "queueSize:" + f.b() + ", max num:" + i2);
        if (f.b() <= i2 || (a2 = f.a()) == 0) {
            return;
        }
        d(context, a2);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb A[Catch: all -> 0x01c1, TryCatch #4 {all -> 0x01c1, blocks: (B:42:0x00de, B:46:0x00ed, B:48:0x00f1, B:51:0x00ff, B:53:0x0124, B:54:0x0126, B:56:0x0135, B:57:0x0137, B:59:0x0141, B:61:0x017a, B:64:0x0180, B:72:0x01b9, B:74:0x01bd, B:65:0x0184, B:67:0x0188, B:69:0x0191, B:70:0x019d, B:71:0x01a5, B:60:0x0175, B:49:0x00f6, B:50:0x00fb), top: B:87:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124 A[Catch: all -> 0x01c1, TryCatch #4 {all -> 0x01c1, blocks: (B:42:0x00de, B:46:0x00ed, B:48:0x00f1, B:51:0x00ff, B:53:0x0124, B:54:0x0126, B:56:0x0135, B:57:0x0137, B:59:0x0141, B:61:0x017a, B:64:0x0180, B:72:0x01b9, B:74:0x01bd, B:65:0x0184, B:67:0x0188, B:69:0x0191, B:70:0x019d, B:71:0x01a5, B:60:0x0175, B:49:0x00f6, B:50:0x00fb), top: B:87:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0135 A[Catch: all -> 0x01c1, TryCatch #4 {all -> 0x01c1, blocks: (B:42:0x00de, B:46:0x00ed, B:48:0x00f1, B:51:0x00ff, B:53:0x0124, B:54:0x0126, B:56:0x0135, B:57:0x0137, B:59:0x0141, B:61:0x017a, B:64:0x0180, B:72:0x01b9, B:74:0x01bd, B:65:0x0184, B:67:0x0188, B:69:0x0191, B:70:0x019d, B:71:0x01a5, B:60:0x0175, B:49:0x00f6, B:50:0x00fb), top: B:87:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141 A[Catch: all -> 0x01c1, TryCatch #4 {all -> 0x01c1, blocks: (B:42:0x00de, B:46:0x00ed, B:48:0x00f1, B:51:0x00ff, B:53:0x0124, B:54:0x0126, B:56:0x0135, B:57:0x0137, B:59:0x0141, B:61:0x017a, B:64:0x0180, B:72:0x01b9, B:74:0x01bd, B:65:0x0184, B:67:0x0188, B:69:0x0191, B:70:0x019d, B:71:0x01a5, B:60:0x0175, B:49:0x00f6, B:50:0x00fb), top: B:87:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0175 A[Catch: all -> 0x01c1, TryCatch #4 {all -> 0x01c1, blocks: (B:42:0x00de, B:46:0x00ed, B:48:0x00f1, B:51:0x00ff, B:53:0x0124, B:54:0x0126, B:56:0x0135, B:57:0x0137, B:59:0x0141, B:61:0x017a, B:64:0x0180, B:72:0x01b9, B:74:0x01bd, B:65:0x0184, B:67:0x0188, B:69:0x0191, B:70:0x019d, B:71:0x01a5, B:60:0x0175, B:49:0x00f6, B:50:0x00fb), top: B:87:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0184 A[Catch: all -> 0x01c1, TryCatch #4 {all -> 0x01c1, blocks: (B:42:0x00de, B:46:0x00ed, B:48:0x00f1, B:51:0x00ff, B:53:0x0124, B:54:0x0126, B:56:0x0135, B:57:0x0137, B:59:0x0141, B:61:0x017a, B:64:0x0180, B:72:0x01b9, B:74:0x01bd, B:65:0x0184, B:67:0x0188, B:69:0x0191, B:70:0x019d, B:71:0x01a5, B:60:0x0175, B:49:0x00f6, B:50:0x00fb), top: B:87:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01bd A[Catch: all -> 0x01c1, TRY_LEAVE, TryCatch #4 {all -> 0x01c1, blocks: (B:42:0x00de, B:46:0x00ed, B:48:0x00f1, B:51:0x00ff, B:53:0x0124, B:54:0x0126, B:56:0x0135, B:57:0x0137, B:59:0x0141, B:61:0x017a, B:64:0x0180, B:72:0x01b9, B:74:0x01bd, B:65:0x0184, B:67:0x0188, B:69:0x0191, B:70:0x019d, B:71:0x01a5, B:60:0x0175, B:49:0x00f6, B:50:0x00fb), top: B:87:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Context context, cn.jpush.android.d.d dVar) {
        boolean z;
        NotificationManager notificationManager;
        String str;
        Logger.d("NotificationHelper", "showNotification start");
        JCoreHelper.triggerSceneCheck(context);
        boolean z2 = true;
        try {
            if (TextUtils.isEmpty(dVar.x)) {
                a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                Logger.w("NotificationHelper", "notificationContent is empty");
                return;
            }
            String messageServiceClass = JPushConstants.getMessageServiceClass(context);
            NotificationMessage b = dVar.b();
            if (a(context, messageServiceClass, dVar, b)) {
                return;
            }
            String str2 = "";
            c a2 = a(JPushConstants.mApplicationContext, dVar.J, dVar.Q, !TextUtils.isEmpty(dVar.J) ? dVar.K : dVar.M, dVar.d, dVar.N);
            if (a2.e() != 0) {
                cn.jpush.android.helper.c.a(dVar.d, a2.e(), context);
                Logger.ww("NotificationHelper", "build small icon failed,will not notify this notification");
                return;
            }
            c cVar = new c();
            if (!TextUtils.isEmpty(dVar.L)) {
                cVar = a(JPushConstants.mApplicationContext, dVar.L, 307200);
                if (cVar.e() != 0) {
                    cVar = new c();
                }
            }
            Notification notification = !TextUtils.isEmpty(messageServiceClass) ? ((JPushMessageService) Class.forName(messageServiceClass).newInstance()).getNotification(context, b) : null;
            try {
                if (notification == null) {
                    PushNotificationBuilder a3 = a(context, b);
                    if (a3 != null) {
                        notification = a3.buildNotification(context, b);
                        str2 = a3.getDeveloperArg0();
                    }
                    if (notification == null) {
                        try {
                            notification = a(context, dVar, a2, cVar);
                            z = true;
                            int a4 = a(dVar);
                            dVar.e = a4;
                            dVar.as = str2;
                            notification.contentIntent = PendingIntent.getActivity(context, (int) System.currentTimeMillis(), !dVar.X ? 2 == dVar.ac ? b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : c(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar), 1140850688);
                            notification.deleteIntent = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() + 1), c(context, "cn.jpush.android.intent.NOTIFICATION_DISMISS", dVar), 1140850688);
                            if (dVar.m == 1) {
                                dVar.t = 1;
                            }
                            notification.flags = a(dVar.t) | 1;
                            if (c(context)) {
                                notification.defaults = 0;
                            }
                            notificationManager = (NotificationManager) context.getSystemService("notification");
                            if (notificationManager == null) {
                                Logger.dd("NotificationHelper", "notify: id=" + a4 + " messageId=" + dVar.d + " overmessageid=" + dVar.h);
                                a(context, dVar.ai, notification);
                                notificationManager.notify(a4, notification);
                                a(context, a4);
                            } else {
                                Logger.w("NotificationHelper", "NotificationManager is null");
                            }
                            if (dVar.m != 1) {
                                str = "local notification not offer to notification queue";
                            } else if (dVar.ah == 0) {
                                b(context, a4);
                                if (d(context) == 0) {
                                    Logger.kd("NotificationHelper", "notification trigger is off, will not show notification");
                                    cn.jpush.android.helper.c.a(dVar.d, 1036L, context);
                                }
                                cn.jpush.android.helper.c.a(dVar.d, 1018L, context);
                                if (dVar.ah == 0) {
                                    a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
                                    return;
                                }
                                return;
                            } else {
                                str = "Third notification:" + ((int) dVar.ah);
                            }
                            Logger.d("NotificationHelper", str);
                            if (dVar.ah == 0) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (!z2) {
                                a(context, 1000, 0, th.getMessage());
                            }
                            cn.jpush.android.helper.c.a(dVar.d, 1080L, context);
                            Logger.e("NotificationHelper", "showNotification failed:" + th.getMessage());
                            return;
                        }
                    }
                }
                int a42 = a(dVar);
                dVar.e = a42;
                dVar.as = str2;
                notification.contentIntent = PendingIntent.getActivity(context, (int) System.currentTimeMillis(), !dVar.X ? 2 == dVar.ac ? b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : c(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar), 1140850688);
                notification.deleteIntent = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() + 1), c(context, "cn.jpush.android.intent.NOTIFICATION_DISMISS", dVar), 1140850688);
                if (dVar.m == 1) {
                }
                notification.flags = a(dVar.t) | 1;
                if (c(context)) {
                }
                notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager == null) {
                }
                if (dVar.m != 1) {
                }
                Logger.d("NotificationHelper", str);
                if (dVar.ah == 0) {
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = z;
                if (!z2) {
                }
                cn.jpush.android.helper.c.a(dVar.d, 1080L, context);
                Logger.e("NotificationHelper", "showNotification failed:" + th.getMessage());
                return;
            }
            z = false;
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
        }
    }

    public static boolean b(Context context) {
        try {
            if (!cn.jpush.android.cache.a.f(context)) {
                Logger.ii("NotificationHelper", "Notification was disabled by JPushInterface.setPushTime !");
                return false;
            }
            String g = cn.jpush.android.cache.a.g(context);
            if (TextUtils.isEmpty(g)) {
                Logger.i("NotificationHelper", "no time limited");
                return true;
            }
            Logger.i("NotificationHelper", "push time is ：" + g);
            String[] split = g.split("_");
            String str = split[0];
            String str2 = split[1];
            char[] charArray = str.toCharArray();
            String[] split2 = str2.split("\\^");
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(7);
            int i2 = calendar.get(11);
            for (char c : charArray) {
                if (i == Integer.valueOf(String.valueOf(c)).intValue() + 1) {
                    int intValue = Integer.valueOf(split2[0]).intValue();
                    int intValue2 = Integer.valueOf(split2[1]).intValue();
                    if (i2 >= intValue && i2 <= intValue2) {
                        return true;
                    }
                }
            }
            Logger.ii("NotificationHelper", "Current time is out of the push time - " + g);
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    private static Intent c(Context context, String str, cn.jpush.android.d.d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, JNotifyActivity.class);
        intent.setFlags(8388608);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.c());
        }
        return intent;
    }

    public static synchronized Bitmap c(Context context, String str) {
        synchronized (b.class) {
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                Drawable applicationIcon = packageManager.getApplicationIcon(packageManager.getApplicationInfo(str, 0));
                if (applicationIcon != null) {
                    if (Build.VERSION.SDK_INT < 26 || !(applicationIcon instanceof AdaptiveIconDrawable)) {
                        return ((BitmapDrawable) applicationIcon).getBitmap();
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    applicationIcon.draw(canvas);
                    Logger.d("NotificationHelper", "adaptive-icon to bitmap");
                    return createBitmap;
                }
            } catch (Throwable th) {
                Logger.w("NotificationHelper", "getTargetAppBitmap failed:" + th.getMessage());
            }
            return null;
        }
    }

    public static NotificationMessage c(Context context, Intent intent) {
        cn.jpush.android.d.d b = b(context, intent);
        NotificationMessage notificationMessage = new NotificationMessage();
        if (b != null) {
            notificationMessage = b.b();
        }
        if (TextUtils.isEmpty(notificationMessage.appkey)) {
            notificationMessage.appkey = JCoreHelper.getAppKey(context);
        }
        return notificationMessage;
    }

    public static String c(Context context, String str, int i) {
        if (!cn.jpush.android.ad.a.a(str, false)) {
            Logger.i("NotificationHelper", "The url is not a picture resources.");
            return "";
        }
        Logger.i("NotificationHelper", "The url is a picture resources.");
        String d = cn.jpush.android.ad.a.d(str);
        if (TextUtils.isEmpty(d)) {
            d = UUID.randomUUID().toString();
        }
        String str2 = cn.jpush.android.ad.c.c(context, "noti_res") + (d + cn.jpush.android.ad.a.b(str));
        Logger.i("NotificationHelper", "picture notification resource path: " + str2);
        if (!new File(str2).exists()) {
            byte[] a2 = cn.jpush.android.w.a.a(str, 2, i);
            return (a2 == null || !cn.jpush.android.ad.c.a(str2, a2)) ? "" : str2;
        }
        Logger.d("NotificationHelper", "need not download again with same url:" + str);
        return str2;
    }

    public static void c(Context context, int i) {
        if (i <= 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            Integer valueOf = Integer.valueOf(f.a());
            if (valueOf.intValue() != 0) {
                d(context, valueOf.intValue());
            }
        }
    }

    public static void c(Context context, cn.jpush.android.d.d dVar) {
        if (dVar != null) {
            d(context, a(dVar));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b9, code lost:
        if (r8 <= 23) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bd, code lost:
        if (r8 < r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c1, code lost:
        if (r7 >= r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c5, code lost:
        if (r7 <= r2) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Context context) {
        String h = cn.jpush.android.cache.a.h(context);
        if (TextUtils.isEmpty(h)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(h);
            int optInt = jSONObject.optInt("startHour", -1);
            int optInt2 = jSONObject.optInt("startMins", -1);
            int optInt3 = jSONObject.optInt("endHour", -1);
            int optInt4 = jSONObject.optInt("endtMins", -1);
            if (optInt >= 0 && optInt2 >= 0 && optInt3 >= 0 && optInt4 >= 0 && optInt2 <= 59 && optInt4 <= 59 && optInt3 <= 23 && optInt <= 23) {
                Calendar calendar = Calendar.getInstance();
                int i = calendar.get(11);
                int i2 = calendar.get(12);
                Logger.v("NotificationHelper", "nowHour:" + i + ", nowMin:" + i2 + ", startHour:" + optInt + ", startMin:" + optInt2 + ", endHour:" + optInt3 + ", endMin:" + optInt4);
                if (optInt < optInt3) {
                    if ((i <= optInt || i >= optInt3) && ((i != optInt || i2 < optInt2) && (i != optInt3 || i2 > optInt4))) {
                        return false;
                    }
                } else if (optInt == optInt3) {
                    if (optInt2 >= optInt4) {
                        if (i == optInt && i2 > optInt4 && i2 < optInt2) {
                            return false;
                        }
                    } else if (i != optInt || i2 < optInt2 || i2 > optInt4) {
                        return false;
                    }
                } else if (optInt > optInt3) {
                    if (i > optInt) {
                    }
                    if (i >= 0) {
                    }
                    if (i == optInt) {
                    }
                    if (i == optInt3) {
                    }
                }
                Logger.ii("NotificationHelper", "Current time is in the range of silence time - " + optInt + ":" + optInt2 + " ~ " + optInt3 + ":" + optInt4);
                return true;
            }
        } catch (JSONException unused) {
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static int d(Context context) {
        StringBuilder sb;
        String str;
        if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
            Logger.ww("NotificationHelper", "sdk is banned, call failed");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    boolean areNotificationsEnabled = notificationManager.areNotificationsEnabled();
                    Logger.d("NotificationHelper", "from NotificationManager enable=" + areNotificationsEnabled);
                    return areNotificationsEnabled ? 1 : 0;
                }
                return -1;
            } catch (Throwable th) {
                th = th;
                sb = new StringBuilder();
                str = "isNotificationEnabled e:";
            }
        } else if (Build.VERSION.SDK_INT < 19) {
            Logger.d("NotificationHelper", "below 19 return true");
            return 1;
        } else {
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                String packageName = context.getApplicationContext().getPackageName();
                int i = applicationInfo.uid;
                Class<?> cls = Class.forName(AppOpsManager.class.getName());
                ?? r1 = ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0 ? 1 : 0;
                Logger.d("NotificationHelper", "from AppOpsManager enable=" + ((boolean) r1));
                return r1;
            } catch (Throwable th2) {
                th = th2;
                sb = new StringBuilder();
                str = "appOps check e:";
            }
        }
        sb.append(str);
        sb.append(th);
        Logger.w("NotificationHelper", sb.toString());
        return -1;
    }

    private static String d(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE)) {
            String c = c(context, str, i);
            if (TextUtils.isEmpty(c)) {
                Logger.ww("NotificationHelper", "Get network picture failed.");
                return null;
            }
            return c;
        }
        return null;
    }

    public static void d(Context context, int i) {
        try {
            Logger.d("NotificationHelper", "action:cleanNotification - notificationId:" + i);
            ((NotificationManager) context.getSystemService("notification")).cancel(i);
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "cancelNotification failed:" + th.getMessage());
        }
    }

    private static boolean d(Context context, String str) {
        try {
            if (Build.VERSION.SDK_INT < 26 || TextUtils.isEmpty(str)) {
                return true;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
            if (notificationChannel != null && notificationChannel.getImportance() != 0) {
                Logger.dd("NotificationHelper", str + " channel is opened,will use it");
                return true;
            }
            Logger.ww("NotificationHelper", str + " channel maybe closed,please check it");
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean e(Context context) {
        String str;
        ApplicationInfo applicationInfo;
        try {
            if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
                Logger.ww("NotificationHelper", "sdk is banned, call failed");
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            if (Build.VERSION.SDK_INT < 26) {
                if (Build.VERSION.SDK_INT >= 21) {
                    intent.putExtra("app_package", context.getPackageName());
                    str = "app_uid";
                    applicationInfo = context.getApplicationInfo();
                }
                intent.setFlags(268435456);
                context.startActivity(intent);
                return true;
            }
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            str = "android.provider.extra.CHANNEL_ID";
            applicationInfo = context.getApplicationInfo();
            intent.putExtra(str, applicationInfo.uid);
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean e(Context context, int i) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Uri parse = Uri.parse("content://com.hihonor.android.launcher.settings/badge/");
            if (TextUtils.isEmpty(contentResolver.getType(parse))) {
                parse = Uri.parse("content://com.huawei.android.launcher.settings/badge/");
                if (TextUtils.isEmpty(contentResolver.getType(parse))) {
                    Logger.e("NotificationHelper", " setHonorBadge fail, uri is null");
                    return false;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("package", context.getPackageName());
            bundle.putString("class", h(context));
            bundle.putInt("badgenumber", i);
            contentResolver.call(parse, "change_badge", (String) null, bundle);
            return true;
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " setHonorBadge wrong error:" + th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Context context, cn.jpush.android.d.d dVar) {
        String str;
        boolean z;
        String str2 = dVar.d;
        String str3 = dVar.Y;
        str = "";
        if (TextUtils.isEmpty(str3)) {
            Logger.w("NotificationHelper", "Show url is Empty! Give up to download!");
            z = false;
        } else {
            String a2 = cn.jpush.android.w.a.a(str3, 5, 5000L);
            boolean isEmpty = TextUtils.isEmpty(a2);
            str = isEmpty ? "" : a2;
            z = !isEmpty;
        }
        String c = cn.jpush.android.ad.c.c(context, str2);
        if (!z) {
            Logger.w("NotificationHelper", "NOTE: failed to download html page. Give up this.");
            cn.jpush.android.helper.c.a(str2, 1014L, context);
            cn.jpush.android.helper.c.a(str2, 1021L, (String) null, context);
            return;
        }
        String str4 = c + str2 + ".html";
        String substring = str3.substring(0, str3.lastIndexOf("/") + 1);
        if (dVar.ae.isEmpty()) {
            dVar.aa = dVar.Y;
        } else if (!h.a(dVar.ae, context, substring, str2, true)) {
            Logger.d("NotificationHelper", "Loads rich push resources failed, webView will open url!");
            cn.jpush.android.helper.c.a(str2, 1014L, context);
            b(context, dVar);
            return;
        } else {
            Logger.d("NotificationHelper", "Loads rich push resources succeed, webView will open cache!");
            if (!cn.jpush.android.ad.c.b(str4, str.replaceAll("img src=\"" + substring, "img src=\"" + c))) {
                cn.jpush.android.helper.c.a(str2, 1014L, context);
                return;
            }
            dVar.aa = "file://" + str4;
            cn.jpush.android.helper.c.a(str2, 995L, context);
        }
        b(context, dVar);
    }

    public static boolean f(Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean f(Context context, int i) {
        try {
            Intent intent = new Intent();
            intent.setAction("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent.putExtra("packageName", context.getPackageName());
            intent.putExtra("className", h(context));
            intent.putExtra("notificationNum", i);
            intent.addFlags(16777216);
            context.sendBroadcast(intent);
            return true;
        } catch (Throwable th) {
            Logger.e("NotificationHelper", " setVivoBadge wrong error:" + th);
            return false;
        }
    }

    private static String g(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setPackage(context.getPackageName());
            intent.addCategory("android.intent.category.LAUNCHER");
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 65536);
            if (resolveActivity == null) {
                resolveActivity = packageManager.resolveActivity(intent, 0);
            }
            if (resolveActivity != null) {
                return resolveActivity.activityInfo.name;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Context context, cn.jpush.android.d.d dVar) {
        String a2;
        String str;
        String str2 = dVar.A;
        dVar.A = "";
        if (dVar.y != 3 || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.startsWith(JPushConstants.HTTP_PRE) || str2.startsWith(JPushConstants.HTTPS_PRE)) {
            a2 = a(context, str2, dVar.d);
            if (TextUtils.isEmpty(a2)) {
                str = "Get network picture failed, show basic notification only.";
                Logger.ww("NotificationHelper", str);
                return;
            }
            dVar.A = a2;
        }
        a2 = cn.jpush.android.ad.c.e(context, str2);
        if (TextUtils.isEmpty(a2)) {
            str = "Get developer picture failed, show basic notification only.";
            Logger.ww("NotificationHelper", str);
            return;
        }
        dVar.A = a2;
    }

    private static boolean g(Context context, int i) {
        try {
            Logger.d("NotificationHelper", "【setEMUIBadge】number：" + i);
            if (Build.VERSION.SDK_INT >= 11) {
                Bundle bundle = new Bundle();
                bundle.putString("package", context.getPackageName());
                bundle.putString("class", h(context));
                bundle.putInt("badgenumber", i);
                context.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
                return true;
            }
            return false;
        } catch (Exception e) {
            Logger.e("NotificationHelper", "e: " + e);
            return false;
        }
    }

    private static String h(Context context) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null && launchIntentForPackage.getComponent() != null) {
                return launchIntentForPackage.getComponent().getClassName();
            }
        } catch (Throwable unused) {
        }
        return g(context);
    }
}
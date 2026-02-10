package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.util.zzp;
import com.google.firebase.iid.zzq;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zza {
    private static zza zzmmg;
    private final Context mContext;
    private Bundle zzfqn;
    private Method zzhqr;
    private Method zzhqs;
    private final AtomicInteger zzmmh = new AtomicInteger((int) SystemClock.elapsedRealtime());

    private zza(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private final Notification zza(CharSequence charSequence, String str, int i, Integer num, Uri uri, PendingIntent pendingIntent, PendingIntent pendingIntent2, String str2) {
        Notification.Builder smallIcon = new Notification.Builder(this.mContext).setAutoCancel(true).setSmallIcon(i);
        if (!TextUtils.isEmpty(charSequence)) {
            smallIcon.setContentTitle(charSequence);
        }
        if (!TextUtils.isEmpty(str)) {
            smallIcon.setContentText(str);
            smallIcon.setStyle(new Notification.BigTextStyle().bigText(str));
        }
        if (num != null) {
            smallIcon.setColor(num.intValue());
        }
        if (uri != null) {
            smallIcon.setSound(uri);
        }
        if (pendingIntent != null) {
            smallIcon.setContentIntent(pendingIntent);
        }
        if (pendingIntent2 != null) {
            smallIcon.setDeleteIntent(pendingIntent2);
        }
        if (str2 != null) {
            if (this.zzhqr == null) {
                this.zzhqr = zzhq("setChannelId");
            }
            if (this.zzhqr == null) {
                this.zzhqr = zzhq("setChannel");
            }
            Method method = this.zzhqr;
            if (method == null) {
                Log.e("FirebaseMessaging", "Error while setting the notification channel");
            } else {
                try {
                    method.invoke(smallIcon, str2);
                } catch (IllegalAccessException | IllegalArgumentException | SecurityException | InvocationTargetException e) {
                    Log.e("FirebaseMessaging", "Error while setting the notification channel", e);
                }
            }
        }
        return smallIcon.build();
    }

    private static void zza(Intent intent, Bundle bundle) {
        for (String str : bundle.keySet()) {
            if (str.startsWith("google.c.a.") || str.equals(RemoteMessageConst.FROM)) {
                intent.putExtra(str, bundle.getString(str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzad(Bundle bundle) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(zze(bundle, "gcm.n.e")) || zze(bundle, "gcm.n.icon") != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Uri zzae(Bundle bundle) {
        String zze = zze(bundle, "gcm.n.link_android");
        if (TextUtils.isEmpty(zze)) {
            zze = zze(bundle, "gcm.n.link");
        }
        if (TextUtils.isEmpty(zze)) {
            return null;
        }
        return Uri.parse(zze);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzaf(Bundle bundle) {
        String zze = zze(bundle, "gcm.n.sound2");
        return TextUtils.isEmpty(zze) ? zze(bundle, "gcm.n.sound") : zze;
    }

    private final Bundle zzasi() {
        Bundle bundle = this.zzfqn;
        if (bundle != null) {
            return bundle;
        }
        ApplicationInfo applicationInfo = null;
        try {
            applicationInfo = this.mContext.getPackageManager().getApplicationInfo(this.mContext.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (applicationInfo == null || applicationInfo.metaData == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle2 = applicationInfo.metaData;
        this.zzfqn = bundle2;
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zze(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized zza zzeq(Context context) {
        zza zzaVar;
        synchronized (zza.class) {
            if (zzmmg == null) {
                zzmmg = new zza(context);
            }
            zzaVar = zzmmg;
        }
        return zzaVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzh(Bundle bundle, String str) {
        String valueOf = String.valueOf(str);
        return zze(bundle, "_loc_key".length() != 0 ? valueOf.concat("_loc_key") : new String(valueOf));
    }

    private static Method zzhq(String str) {
        try {
            return Notification.Builder.class.getMethod(str, String.class);
        } catch (NoSuchMethodException | SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object[] zzi(Bundle bundle, String str) {
        String valueOf = String.valueOf(str);
        String zze = zze(bundle, "_loc_args".length() != 0 ? valueOf.concat("_loc_args") : new String(valueOf));
        if (TextUtils.isEmpty(zze)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(zze);
            int length = jSONArray.length();
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = jSONArray.opt(i);
            }
            return strArr;
        } catch (JSONException unused) {
            String valueOf2 = String.valueOf(str);
            String substring = ("_loc_args".length() != 0 ? valueOf2.concat("_loc_args") : new String(valueOf2)).substring(6);
            StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 41 + String.valueOf(zze).length());
            sb.append("Malformed ");
            sb.append(substring);
            sb.append(": ");
            sb.append(zze);
            sb.append("  Default value will be used.");
            Log.w("FirebaseMessaging", sb.toString());
            return null;
        }
    }

    private final String zzj(Bundle bundle, String str) {
        String zze = zze(bundle, str);
        if (TextUtils.isEmpty(zze)) {
            String zzh = zzh(bundle, str);
            if (TextUtils.isEmpty(zzh)) {
                return null;
            }
            Resources resources = this.mContext.getResources();
            int identifier = resources.getIdentifier(zzh, "string", this.mContext.getPackageName());
            if (identifier == 0) {
                String valueOf = String.valueOf(str);
                String substring = ("_loc_key".length() != 0 ? valueOf.concat("_loc_key") : new String(valueOf)).substring(6);
                StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 49 + String.valueOf(zzh).length());
                sb.append(substring);
                sb.append(" resource not found: ");
                sb.append(zzh);
                sb.append(" Default value will be used.");
                Log.w("FirebaseMessaging", sb.toString());
                return null;
            }
            Object[] zzi = zzi(bundle, str);
            if (zzi == null) {
                return resources.getString(identifier);
            }
            try {
                return resources.getString(identifier, zzi);
            } catch (MissingFormatArgumentException e) {
                String arrays = Arrays.toString(zzi);
                StringBuilder sb2 = new StringBuilder(String.valueOf(zzh).length() + 58 + String.valueOf(arrays).length());
                sb2.append("Missing format argument for ");
                sb2.append(zzh);
                sb2.append(": ");
                sb2.append(arrays);
                sb2.append(" Default value will be used.");
                Log.w("FirebaseMessaging", sb2.toString(), e);
                return null;
            }
        }
        return zze;
    }

    private final Integer zzqm(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54);
                sb.append("Color ");
                sb.append(str);
                sb.append(" not valid. Notification will use default color.");
                Log.w("FirebaseMessaging", sb.toString());
            }
        }
        int i = zzasi().getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i != 0) {
            try {
                return Integer.valueOf(ContextCompat.getColor(this.mContext, i));
            } catch (Resources.NotFoundException unused2) {
                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            }
        }
        return null;
    }

    private final String zzqn(String str) {
        String str2;
        if (zzp.isAtLeastO()) {
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(NotificationManager.class);
            try {
                if (this.zzhqs == null) {
                    this.zzhqs = notificationManager.getClass().getMethod("getNotificationChannel", String.class);
                }
                if (!TextUtils.isEmpty(str)) {
                    if (this.zzhqs.invoke(notificationManager, str) != null) {
                        return str;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 122);
                    sb.append("Notification Channel requested (");
                    sb.append(str);
                    sb.append(") has not been created by the app. Manifest configuration, or default, value will be used.");
                    Log.w("FirebaseMessaging", sb.toString());
                }
                String string = zzasi().getString("com.google.firebase.messaging.default_notification_channel_id");
                if (TextUtils.isEmpty(string)) {
                    str2 = "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.";
                } else if (this.zzhqs.invoke(notificationManager, string) != null) {
                    return string;
                } else {
                    str2 = "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.";
                }
                Log.w("FirebaseMessaging", str2);
                if (this.zzhqs.invoke(notificationManager, "fcm_fallback_notification_channel") == null) {
                    Class<?> cls = Class.forName("android.app.NotificationChannel");
                    notificationManager.getClass().getMethod("createNotificationChannel", cls).invoke(notificationManager, cls.getConstructor(String.class, CharSequence.class, Integer.TYPE).newInstance("fcm_fallback_notification_channel", this.mContext.getString(com.google.android.gms.R.string.fcm_fallback_notification_channel_label), 3));
                }
                return "fcm_fallback_notification_channel";
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | LinkageError | NoSuchMethodException | SecurityException | InvocationTargetException e) {
                Log.e("FirebaseMessaging", "Error while setting the notification channel", e);
                return null;
            }
        }
        return null;
    }

    private final PendingIntent zzt(Bundle bundle) {
        Intent launchIntentForPackage;
        String zze = zze(bundle, "gcm.n.click_action");
        if (TextUtils.isEmpty(zze)) {
            Uri zzae = zzae(bundle);
            if (zzae != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(this.mContext.getPackageName());
                launchIntentForPackage.setData(zzae);
            } else {
                launchIntentForPackage = this.mContext.getPackageManager().getLaunchIntentForPackage(this.mContext.getPackageName());
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        } else {
            launchIntentForPackage = new Intent(zze);
            launchIntentForPackage.setPackage(this.mContext.getPackageName());
            launchIntentForPackage.setFlags(268435456);
        }
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.addFlags(67108864);
        Bundle bundle2 = new Bundle(bundle);
        FirebaseMessagingService.zzq(bundle2);
        launchIntentForPackage.putExtras(bundle2);
        for (String str : bundle2.keySet()) {
            if (str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                launchIntentForPackage.removeExtra(str);
            }
        }
        return PendingIntent.getActivity(this.mContext, this.zzmmh.incrementAndGet(), launchIntentForPackage, 1073741824);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0234  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzs(Bundle bundle) {
        boolean z;
        int i;
        Integer zzqm;
        String zzaf;
        Uri defaultUri;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        Notification build;
        String zze;
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(zze(bundle, "gcm.n.noui"))) {
            return true;
        }
        if (!((KeyguardManager) this.mContext.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (!zzp.zzalk()) {
                SystemClock.sleep(10L);
            }
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.mContext.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == myPid) {
                        if (next.importance == 100) {
                            z = true;
                        }
                    }
                }
            }
        }
        z = false;
        if (z) {
            return false;
        }
        CharSequence zzj = zzj(bundle, "gcm.n.title");
        if (TextUtils.isEmpty(zzj)) {
            zzj = this.mContext.getApplicationInfo().loadLabel(this.mContext.getPackageManager());
        }
        CharSequence charSequence = zzj;
        String zzj2 = zzj(bundle, "gcm.n.body");
        String zze2 = zze(bundle, "gcm.n.icon");
        if (!TextUtils.isEmpty(zze2)) {
            Resources resources = this.mContext.getResources();
            i = resources.getIdentifier(zze2, "drawable", this.mContext.getPackageName());
            if (i == 0) {
                int identifier = resources.getIdentifier(zze2, "mipmap", this.mContext.getPackageName());
                if (identifier != 0) {
                    i = identifier;
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(zze2).length() + 61);
                    sb.append("Icon resource ");
                    sb.append(zze2);
                    sb.append(" not found. Notification will use default icon.");
                    Log.w("FirebaseMessaging", sb.toString());
                }
            }
            zzqm = zzqm(zze(bundle, "gcm.n.color"));
            zzaf = zzaf(bundle);
            PendingIntent pendingIntent3 = null;
            if (!TextUtils.isEmpty(zzaf)) {
                defaultUri = null;
            } else if ("default".equals(zzaf) || this.mContext.getResources().getIdentifier(zzaf, "raw", this.mContext.getPackageName()) == 0) {
                defaultUri = RingtoneManager.getDefaultUri(2);
            } else {
                String packageName = this.mContext.getPackageName();
                StringBuilder sb2 = new StringBuilder("android.resource://".length() + 5 + String.valueOf(packageName).length() + String.valueOf(zzaf).length());
                sb2.append("android.resource://");
                sb2.append(packageName);
                sb2.append("/raw/");
                sb2.append(zzaf);
                defaultUri = Uri.parse(sb2.toString());
            }
            PendingIntent zzt = zzt(bundle);
            if (FirebaseMessagingService.zzag(bundle)) {
                Intent intent = new Intent("com.google.firebase.messaging.NOTIFICATION_OPEN");
                zza(intent, bundle);
                intent.putExtra("pending_intent", zzt);
                zzt = zzq.zzb(this.mContext, this.zzmmh.incrementAndGet(), intent, 1073741824);
                Intent intent2 = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS");
                zza(intent2, bundle);
                pendingIntent3 = zzq.zzb(this.mContext, this.zzmmh.incrementAndGet(), intent2, 1073741824);
            }
            pendingIntent = zzt;
            pendingIntent2 = pendingIntent3;
            if (zzp.isAtLeastO() || this.mContext.getApplicationInfo().targetSdkVersion <= 25) {
                NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this.mContext).setAutoCancel(true).setSmallIcon(i);
                if (!TextUtils.isEmpty(charSequence)) {
                    smallIcon.setContentTitle(charSequence);
                }
                if (!TextUtils.isEmpty(zzj2)) {
                    smallIcon.setContentText(zzj2);
                    smallIcon.setStyle(new NotificationCompat.BigTextStyle().bigText(zzj2));
                }
                if (zzqm != null) {
                    smallIcon.setColor(zzqm.intValue());
                }
                if (defaultUri != null) {
                    smallIcon.setSound(defaultUri);
                }
                if (pendingIntent != null) {
                    smallIcon.setContentIntent(pendingIntent);
                }
                if (pendingIntent2 != null) {
                    smallIcon.setDeleteIntent(pendingIntent2);
                }
                build = smallIcon.build();
            } else {
                build = zza(charSequence, zzj2, i, zzqm, defaultUri, pendingIntent, pendingIntent2, zzqn(zze(bundle, "gcm.n.android_channel_id")));
            }
            zze = zze(bundle, "gcm.n.tag");
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(RemoteMessageConst.NOTIFICATION);
            if (TextUtils.isEmpty(zze)) {
                long uptimeMillis = SystemClock.uptimeMillis();
                StringBuilder sb3 = new StringBuilder(37);
                sb3.append("FCM-Notification:");
                sb3.append(uptimeMillis);
                zze = sb3.toString();
            }
            notificationManager.notify(zze, 0, build);
            return true;
        }
        int i2 = zzasi().getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i2 == 0) {
            i2 = this.mContext.getApplicationInfo().icon;
        }
        if (i2 == 0) {
            i2 = 17301651;
        }
        i = i2;
        zzqm = zzqm(zze(bundle, "gcm.n.color"));
        zzaf = zzaf(bundle);
        PendingIntent pendingIntent32 = null;
        if (!TextUtils.isEmpty(zzaf)) {
        }
        PendingIntent zzt2 = zzt(bundle);
        if (FirebaseMessagingService.zzag(bundle)) {
        }
        pendingIntent = zzt2;
        pendingIntent2 = pendingIntent32;
        if (zzp.isAtLeastO()) {
        }
        NotificationCompat.Builder smallIcon2 = new NotificationCompat.Builder(this.mContext).setAutoCancel(true).setSmallIcon(i);
        if (!TextUtils.isEmpty(charSequence)) {
        }
        if (!TextUtils.isEmpty(zzj2)) {
        }
        if (zzqm != null) {
        }
        if (defaultUri != null) {
        }
        if (pendingIntent != null) {
        }
        if (pendingIntent2 != null) {
        }
        build = smallIcon2.build();
        zze = zze(bundle, "gcm.n.tag");
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        NotificationManager notificationManager2 = (NotificationManager) this.mContext.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (TextUtils.isEmpty(zze)) {
        }
        notificationManager2.notify(zze, 0, build);
        return true;
    }
}
package com.hyphenate.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.SoftReference;
import java.lang.reflect.Method;

public class EMNotificationBuilder {
    private Context appContext;
    private int badgeNum;
    private String channelId;
    private int channelLevel;
    private String channelName;
    private String content;
    private PendingIntent fullScreenIntent;
    private SoftReference<Bitmap> iconBitmapRef;
    private PendingIntent pendingIntent;
    private boolean sound;
    private String ticker;
    private String title;
    private boolean vibrate;
    private boolean autoCancel = true;
    private EMNotificationDefaultStyle style = new EMNotificationDefaultStyle();
    private int smallIcon = 17301651;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class EMNotificationBigPicStyle extends EMNotificationDefaultStyle {
        private SoftReference<Bitmap> bitmapRef;

        public Bitmap getBigPic() {
            SoftReference<Bitmap> softReference = this.bitmapRef;
            if (softReference == null || softReference.get() == null) {
                return null;
            }
            return this.bitmapRef.get();
        }

        public EMNotificationBigPicStyle setBigPic(Bitmap bitmap) {
            if (bitmap != null) {
                this.bitmapRef = new SoftReference<>(bitmap);
            }
            return this;
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class EMNotificationBigTextStyle extends EMNotificationDefaultStyle {
        private String bigTxt;

        public String getBigTxt() {
            return this.bigTxt;
        }

        public EMNotificationBigTextStyle setBigTxt(String str) {
            this.bigTxt = str;
            return this;
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class EMNotificationDefaultStyle {
    }

    public EMNotificationBuilder(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context cannot is null");
        }
        this.appContext = context.getApplicationContext();
    }

    private void createNotificationChannel(Context context, boolean z, String str, String str2, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, (i < 0 || i > 5) ? 3 : 3);
            if (!this.sound) {
                notificationChannel.setSound(null, null);
            }
            if (z) {
                notificationChannel.enableVibration(true);
                notificationChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500});
            } else {
                notificationChannel.enableVibration(false);
            }
            ((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)).createNotificationChannel(notificationChannel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Notification build() {
        NotificationCompat.BigTextStyle bigPicture;
        PendingIntent pendingIntent;
        if (this.channelId == null) {
            this.channelId = "chat";
        }
        if (this.channelName == null) {
            this.channelName = "消息";
        }
        createNotificationChannel(this.appContext, this.vibrate, this.channelId, this.channelName, this.channelLevel);
        boolean z = this.sound;
        boolean z2 = this.vibrate;
        ?? r2 = z2 ? 2 : z;
        if (z && z2) {
            r2 = -1;
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.appContext);
        try {
            Method declaredMethod = NotificationCompat.Builder.class.getDeclaredMethod("setChannelId", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(builder, this.channelId);
        } catch (Exception unused) {
        }
        builder.setSmallIcon(this.smallIcon);
        if (!this.sound) {
            builder.setSound((Uri) null);
        }
        if (r2 != 0) {
            builder.setDefaults((int) r2);
        }
        SoftReference<Bitmap> softReference = this.iconBitmapRef;
        if (softReference != null && softReference.get() != null) {
            builder.setLargeIcon(this.iconBitmapRef.get());
        }
        int i = this.badgeNum;
        if (i > 0) {
            builder.setNumber(i);
        }
        builder.setTicker(this.ticker).setPriority(this.channelLevel - 3).setVisibility(1).setAutoCancel(this.autoCancel).setContentTitle(this.title).setContentText(this.content).setContentIntent(this.pendingIntent).setWhen(System.currentTimeMillis());
        EMNotificationDefaultStyle eMNotificationDefaultStyle = this.style;
        if (!(eMNotificationDefaultStyle instanceof EMNotificationBigTextStyle)) {
            if (eMNotificationDefaultStyle instanceof EMNotificationBigPicStyle) {
                bigPicture = new NotificationCompat.BigPictureStyle().bigPicture(((EMNotificationBigPicStyle) eMNotificationDefaultStyle).getBigPic());
            }
            pendingIntent = this.fullScreenIntent;
            if (pendingIntent != null) {
                builder.setFullScreenIntent(pendingIntent, true);
            }
            if (this.vibrate) {
                builder.setVibrate((long[]) null);
            } else {
                builder.setVibrate(new long[]{100, 200, 300, 400, 500});
            }
            Notification build = builder.build();
            builder.setPublicVersion(build);
            return build;
        }
        bigPicture = new NotificationCompat.BigTextStyle().bigText(((EMNotificationBigTextStyle) eMNotificationDefaultStyle).getBigTxt());
        builder.setStyle(bigPicture);
        pendingIntent = this.fullScreenIntent;
        if (pendingIntent != null) {
        }
        if (this.vibrate) {
        }
        Notification build2 = builder.build();
        builder.setPublicVersion(build2);
        return build2;
    }

    public EMNotificationBuilder setAutoCancel(boolean z) {
        this.autoCancel = z;
        return this;
    }

    public EMNotificationBuilder setBadgeNum(int i) {
        this.badgeNum = i;
        return this;
    }

    public EMNotificationBuilder setChannelId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.channelId = str;
        }
        return this;
    }

    public EMNotificationBuilder setChannelName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.channelName = str;
        }
        return this;
    }

    public EMNotificationBuilder setContent(String str) {
        this.content = str;
        return this;
    }

    public EMNotificationBuilder setFullScreenIntent(PendingIntent pendingIntent) {
        this.fullScreenIntent = pendingIntent;
        return this;
    }

    public EMNotificationBuilder setIcon(int i) {
        Bitmap decodeResource = BitmapFactory.decodeResource(this.appContext.getResources(), i);
        if (decodeResource != null) {
            this.iconBitmapRef = new SoftReference<>(decodeResource);
        }
        return this;
    }

    public EMNotificationBuilder setIcon(Bitmap bitmap) {
        if (bitmap != null) {
            this.iconBitmapRef = new SoftReference<>(bitmap);
        }
        return this;
    }

    public EMNotificationBuilder setLevel(int i) {
        this.channelLevel = i;
        return this;
    }

    public EMNotificationBuilder setPendingIntent(PendingIntent pendingIntent) {
        this.pendingIntent = pendingIntent;
        return this;
    }

    public EMNotificationBuilder setSmallIcon(int i) {
        this.smallIcon = i;
        return this;
    }

    public EMNotificationBuilder setSound(boolean z) {
        this.sound = z;
        return this;
    }

    public EMNotificationBuilder setStyle(EMNotificationDefaultStyle eMNotificationDefaultStyle) {
        this.style = eMNotificationDefaultStyle;
        return this;
    }

    public EMNotificationBuilder setTicker(String str) {
        this.ticker = str;
        return this;
    }

    public EMNotificationBuilder setTitle(String str) {
        this.title = str;
        return this;
    }

    public EMNotificationBuilder setVibrate(boolean z) {
        this.vibrate = z;
        return this;
    }
}
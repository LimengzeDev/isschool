package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.offline.Download;
import java.util.List;

public final class DownloadNotificationHelper {
    private static final int NULL_STRING_ID = 0;
    private final NotificationCompat.Builder notificationBuilder;

    public DownloadNotificationHelper(Context context, String channelId) {
        this.notificationBuilder = new NotificationCompat.Builder(context.getApplicationContext(), channelId);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Notification buildProgressNotification(Context context, int smallIcon, PendingIntent contentIntent, String message, List<Download> downloads) {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2 = true;
        float f = 0.0f;
        boolean z3 = false;
        boolean z4 = false;
        int i4 = 0;
        boolean z5 = true;
        boolean z6 = false;
        for (int i5 = 0; i5 < downloads.size(); i5++) {
            Download download = downloads.get(i5);
            if (download.state == 5) {
                z4 = true;
            } else if (download.state == 7 || download.state == 2) {
                float percentDownloaded = download.getPercentDownloaded();
                if (percentDownloaded != -1.0f) {
                    f += percentDownloaded;
                    z5 = false;
                }
                z6 |= download.getBytesDownloaded() > 0;
                i4++;
                z3 = true;
            }
        }
        if (z3) {
            i2 = R.string.exo_download_downloading;
        } else if (z4) {
            i2 = R.string.exo_download_removing;
        } else {
            i = 0;
            if (z3) {
                i3 = 0;
                z = true;
            } else {
                int i6 = (int) (f / i4);
                z = (z5 && z6) ? false : false;
                i3 = i6;
            }
            return buildNotification(context, smallIcon, contentIntent, message, i, 100, i3, z, true, false);
        }
        i = i2;
        if (z3) {
        }
        return buildNotification(context, smallIcon, contentIntent, message, i, 100, i3, z, true, false);
    }

    public Notification buildDownloadCompletedNotification(Context context, int smallIcon, PendingIntent contentIntent, String message) {
        return buildEndStateNotification(context, smallIcon, contentIntent, message, R.string.exo_download_completed);
    }

    public Notification buildDownloadFailedNotification(Context context, int smallIcon, PendingIntent contentIntent, String message) {
        return buildEndStateNotification(context, smallIcon, contentIntent, message, R.string.exo_download_failed);
    }

    private Notification buildEndStateNotification(Context context, int smallIcon, PendingIntent contentIntent, String message, int titleStringId) {
        return buildNotification(context, smallIcon, contentIntent, message, titleStringId, 0, 0, false, false, true);
    }

    private Notification buildNotification(Context context, int smallIcon, PendingIntent contentIntent, String message, int titleStringId, int maxProgress, int currentProgress, boolean indeterminateProgress, boolean ongoing, boolean showWhen) {
        this.notificationBuilder.setSmallIcon(smallIcon);
        this.notificationBuilder.setContentTitle(titleStringId == 0 ? null : context.getResources().getString(titleStringId));
        this.notificationBuilder.setContentIntent(contentIntent);
        this.notificationBuilder.setStyle(message != null ? new NotificationCompat.BigTextStyle().bigText(message) : null);
        this.notificationBuilder.setProgress(maxProgress, currentProgress, indeterminateProgress);
        this.notificationBuilder.setOngoing(ongoing);
        this.notificationBuilder.setShowWhen(showWhen);
        return this.notificationBuilder.build();
    }
}
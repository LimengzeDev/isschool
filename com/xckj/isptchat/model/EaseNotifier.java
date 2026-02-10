package com.xckj.isptchat.model;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Vibrator;
import androidx.core.app.NotificationCompat;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import com.xckj.isptchat.EaseUI;
import com.xckj.isptchat.utils.EaseCommonUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public class EaseNotifier {
    protected static final String CHANNEL_ID = "hyphenate_chatuidemo_notification";
    protected static final String MSG_CH = "%s个联系人发来%s条消息";
    protected static final String MSG_ENG = "%s contacts sent %s messages";
    protected static int NOTIFY_ID = 341;
    private static final String TAG = "EaseNotifier";
    protected static final long[] VIBRATION_PATTERN = {0, 180, 80, 120};
    protected Context appContext;
    protected AudioManager audioManager;
    protected long lastNotifyTime;
    protected String msg;
    protected EaseNotificationInfoProvider notificationInfoProvider;
    protected NotificationManager notificationManager;
    protected String packageName;
    protected Vibrator vibrator;
    protected HashSet<String> fromUsers = new HashSet<>();
    protected int notificationNum = 0;
    protected Ringtone ringtone = null;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseNotificationInfoProvider {
        String getDisplayedText(EMMessage eMMessage);

        String getLatestText(EMMessage eMMessage, int i, int i2);

        Intent getLaunchIntent(EMMessage eMMessage);

        int getSmallIcon(EMMessage eMMessage);

        String getTitle(EMMessage eMMessage);
    }

    public EaseNotifier(Context context) {
        this.notificationManager = null;
        this.appContext = context.getApplicationContext();
        this.notificationManager = (NotificationManager) context.getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, "hyphenate chatuidemo message default channel.", 4);
            notificationChannel.setVibrationPattern(VIBRATION_PATTERN);
            this.notificationManager.createNotificationChannel(notificationChannel);
        }
        this.packageName = this.appContext.getApplicationInfo().packageName;
        if (Locale.getDefault().getLanguage().equals("zh")) {
            this.msg = MSG_CH;
        } else {
            this.msg = MSG_ENG;
        }
        this.audioManager = (AudioManager) this.appContext.getSystemService(FileSelectorUtil.FILE_SELECT_TYPE_AUDIO);
        this.vibrator = (Vibrator) this.appContext.getSystemService("vibrator");
    }

    public void reset() {
        resetNotificationCount();
        cancelNotification();
    }

    void resetNotificationCount() {
        this.notificationNum = 0;
        this.fromUsers.clear();
    }

    void cancelNotification() {
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(NOTIFY_ID);
        }
    }

    public synchronized void notify(EMMessage eMMessage) {
        if (EaseCommonUtils.isSilentMessage(eMMessage)) {
            return;
        }
        if (EaseUI.getInstance().getSettingsProvider().isMsgNotifyAllowed(eMMessage)) {
            if (!EasyUtils.isAppRunningForeground(this.appContext)) {
                EMLog.d(TAG, "app is running in background");
                this.notificationNum++;
                this.fromUsers.add(eMMessage.getFrom());
                handleMessage(eMMessage);
            }
        }
    }

    public synchronized void notify(List<EMMessage> list) {
        if (EaseCommonUtils.isSilentMessage(list.get(list.size() - 1))) {
            return;
        }
        if (EaseUI.getInstance().getSettingsProvider().isMsgNotifyAllowed(null)) {
            if (!EasyUtils.isAppRunningForeground(this.appContext)) {
                EMLog.d(TAG, "app is running in background");
                for (EMMessage eMMessage : list) {
                    this.notificationNum++;
                    this.fromUsers.add(eMMessage.getFrom());
                }
                handleMessage(list.get(list.size() - 1));
            }
        }
    }

    public synchronized void notify(String str) {
        if (!EasyUtils.isAppRunningForeground(this.appContext)) {
            try {
                NotificationCompat.Builder generateBaseBuilder = generateBaseBuilder(str);
                generateBaseBuilder.setPriority(1);
                this.notificationManager.notify(NOTIFY_ID, generateBaseBuilder.build());
                if (Build.VERSION.SDK_INT < 26) {
                    vibrateAndPlayTone(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void notify(Intent intent, String str, String str2) {
        if (!EasyUtils.isAppRunningForeground(this.appContext)) {
            try {
                NotificationCompat.Builder generateBaseFullIntentBuilder = generateBaseFullIntentBuilder(intent, str2);
                generateBaseFullIntentBuilder.setPriority(1);
                if (!IsStringUtil.isEmpty(str)) {
                    generateBaseFullIntentBuilder.setContentTitle(str);
                }
                this.notificationManager.notify(NOTIFY_ID, generateBaseFullIntentBuilder.build());
                if (Build.VERSION.SDK_INT < 26) {
                    vibrateAndPlayTone(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    protected void handleMessage(EMMessage eMMessage) {
        PendingIntent activity;
        try {
            int size = this.fromUsers.size();
            NotificationCompat.Builder generateBaseBuilder = generateBaseBuilder(String.format(this.msg, Integer.valueOf(size), Integer.valueOf(this.notificationNum)));
            generateBaseBuilder.setPriority(1);
            EaseNotificationInfoProvider easeNotificationInfoProvider = this.notificationInfoProvider;
            if (easeNotificationInfoProvider != null) {
                String title = easeNotificationInfoProvider.getTitle(eMMessage);
                if (title != null) {
                    generateBaseBuilder.setContentTitle(title);
                }
                String displayedText = this.notificationInfoProvider.getDisplayedText(eMMessage);
                if (displayedText != null) {
                    generateBaseBuilder.setTicker(displayedText);
                }
                Intent launchIntent = this.notificationInfoProvider.getLaunchIntent(eMMessage);
                if (launchIntent != null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        activity = PendingIntent.getActivity(this.appContext, NOTIFY_ID, launchIntent, 67108864);
                    } else {
                        activity = PendingIntent.getActivity(this.appContext, NOTIFY_ID, launchIntent, WXVideoFileObject.FILE_SIZE_LIMIT);
                    }
                    generateBaseBuilder.setContentIntent(activity);
                }
                String latestText = this.notificationInfoProvider.getLatestText(eMMessage, size, this.notificationNum);
                if (latestText != null) {
                    generateBaseBuilder.setContentText(latestText);
                }
                int smallIcon = this.notificationInfoProvider.getSmallIcon(eMMessage);
                if (smallIcon != 0) {
                    generateBaseBuilder.setSmallIcon(smallIcon);
                }
            }
            this.notificationManager.notify(NOTIFY_ID, generateBaseBuilder.build());
            if (Build.VERSION.SDK_INT < 26) {
                vibrateAndPlayTone(eMMessage);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private NotificationCompat.Builder generateBaseBuilder(String str) {
        PendingIntent activity;
        String charSequence = this.appContext.getPackageManager().getApplicationLabel(this.appContext.getApplicationInfo()).toString();
        Intent launchIntentForPackage = this.appContext.getPackageManager().getLaunchIntentForPackage(this.packageName);
        if (Build.VERSION.SDK_INT >= 31) {
            activity = PendingIntent.getActivity(this.appContext, NOTIFY_ID, launchIntentForPackage, 67108864);
        } else {
            activity = PendingIntent.getActivity(this.appContext, NOTIFY_ID, launchIntentForPackage, 134217728);
        }
        return new NotificationCompat.Builder(this.appContext, CHANNEL_ID).setSmallIcon(this.appContext.getApplicationInfo().icon).setContentTitle(charSequence).setTicker(str).setContentText(str).setWhen(System.currentTimeMillis()).setAutoCancel(true).setContentIntent(activity).setPriority(1);
    }

    private NotificationCompat.Builder generateBaseFullIntentBuilder(Intent intent, String str) {
        PendingIntent activity;
        String charSequence = this.appContext.getPackageManager().getApplicationLabel(this.appContext.getApplicationInfo()).toString();
        if (Build.VERSION.SDK_INT >= 31) {
            activity = PendingIntent.getActivity(this.appContext, NOTIFY_ID, intent, 67108864);
        } else {
            activity = PendingIntent.getActivity(this.appContext, NOTIFY_ID, intent, WXVideoFileObject.FILE_SIZE_LIMIT);
        }
        return new NotificationCompat.Builder(this.appContext, CHANNEL_ID).setSmallIcon(this.appContext.getApplicationInfo().icon).setContentTitle(charSequence).setTicker(str).setContentText(str).setPriority(1).setCategory("call").setWhen(System.currentTimeMillis()).setAutoCancel(true).setFullScreenIntent(activity, true).setPriority(1);
    }

    public void vibrateAndPlayTone(EMMessage eMMessage) {
        if (eMMessage == null || !EaseCommonUtils.isSilentMessage(eMMessage)) {
            EaseUI.EaseSettingsProvider settingsProvider = EaseUI.getInstance().getSettingsProvider();
            if (settingsProvider.isMsgNotifyAllowed(null) && System.currentTimeMillis() - this.lastNotifyTime >= 1000) {
                try {
                    this.lastNotifyTime = System.currentTimeMillis();
                    if (this.audioManager.getRingerMode() == 0) {
                        EMLog.e(TAG, "in slient mode now");
                        return;
                    }
                    if (settingsProvider.isMsgVibrateAllowed(eMMessage)) {
                        this.vibrator.vibrate(VIBRATION_PATTERN, -1);
                    }
                    if (settingsProvider.isMsgSoundAllowed(eMMessage)) {
                        if (this.ringtone == null) {
                            Uri defaultUri = RingtoneManager.getDefaultUri(2);
                            Ringtone ringtone = RingtoneManager.getRingtone(this.appContext, defaultUri);
                            this.ringtone = ringtone;
                            if (ringtone == null) {
                                EMLog.d(TAG, "cant find ringtone at:" + defaultUri.getPath());
                                return;
                            }
                        }
                        if (this.ringtone.isPlaying()) {
                            return;
                        }
                        String str = Build.MANUFACTURER;
                        this.ringtone.play();
                        if (str == null || !str.toLowerCase().contains("samsung")) {
                            return;
                        }
                        new Thread() { // from class: com.xckj.isptchat.model.EaseNotifier.1
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                try {
                                    Thread.sleep(3000L);
                                    if (EaseNotifier.this.ringtone.isPlaying()) {
                                        EaseNotifier.this.ringtone.stop();
                                    }
                                } catch (Exception unused) {
                                }
                            }
                        }.run();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void setNotificationInfoProvider(EaseNotificationInfoProvider easeNotificationInfoProvider) {
        this.notificationInfoProvider = easeNotificationInfoProvider;
    }
}
package cn.jpush.android.service;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.jpush.android.api.CmdMessage;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.local.ActionHelper;
import cn.jpush.android.local.JPushConstants;

public abstract class JPushMessageService extends Service {
    public Notification getNotification(Context context, NotificationMessage notificationMessage) {
        return null;
    }

    public boolean isNeedShowInAppMessage(Context context, NotificationMessage notificationMessage, String str) {
        return true;
    }

    public boolean isNeedShowNotification(Context context, NotificationMessage notificationMessage, String str) {
        return true;
    }

    public void onAliasOperatorResult(Context context, JPushMessage jPushMessage) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public byte onCheckInAppMessageState(Context context, String str) {
        return (byte) 0;
    }

    public byte onCheckSspNotificationState(Context context, String str) {
        return (byte) 0;
    }

    public void onCheckTagOperatorResult(Context context, JPushMessage jPushMessage) {
    }

    public void onCommandResult(Context context, CmdMessage cmdMessage) {
    }

    public void onConnected(Context context, boolean z) {
    }

    public void onGeofenceReceived(Context context, String str) {
    }

    public void onGeofenceRegion(Context context, String str, double d, double d2) {
    }

    public void onInAppMessageClick(Context context, NotificationMessage notificationMessage) {
        ActionHelper.getInstance().onInAppMessageClick(context, notificationMessage);
    }

    public void onInAppMessageShow(Context context, NotificationMessage notificationMessage) {
        ActionHelper.getInstance().onInAppMessageShow(context, notificationMessage);
    }

    public void onMessage(Context context, CustomMessage customMessage) {
        ActionHelper.getInstance().onMessage(context, customMessage);
    }

    public void onMobileNumberOperatorResult(Context context, JPushMessage jPushMessage) {
    }

    public void onMultiActionClicked(Context context, Intent intent) {
        ActionHelper.getInstance().onMultiAction(context, intent);
    }

    public void onNotificationSettingsCheck(Context context, boolean z, int i) {
    }

    public void onNotifyMessageArrived(Context context, NotificationMessage notificationMessage) {
        ActionHelper.getInstance().onNotifyMessageArrived(context, notificationMessage);
    }

    public void onNotifyMessageDismiss(Context context, NotificationMessage notificationMessage) {
    }

    public void onNotifyMessageOpened(Context context, NotificationMessage notificationMessage) {
        ActionHelper.getInstance().onNotifyMessageOpened(context, notificationMessage);
    }

    public void onNotifyMessageUnShow(Context context, NotificationMessage notificationMessage) {
    }

    public void onPropertyOperatorResult(Context context, JPushMessage jPushMessage) {
    }

    public void onPullInAppResult(Context context, JPushMessage jPushMessage) {
    }

    public void onRegister(Context context, String str) {
    }

    public boolean onSspNotificationWillShow(Context context, NotificationMessage notificationMessage, String str) {
        return true;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            applicationContext = JPushConstants.mApplicationContext;
        }
        ActionHelper.getInstance().onJPushMessageReceive(applicationContext, this, intent);
        return 2;
    }

    public void onTagOperatorResult(Context context, JPushMessage jPushMessage) {
    }
}
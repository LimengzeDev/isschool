package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.CmdMessage;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.JPushMessageService;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.Iterator;
import java.util.Locale;

public class a {
    private static boolean a = false;
    private static a b;

    /* renamed from: cn.jpush.android.helper.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class C0028a extends cn.jpush.android.ad.f {
        private Context b;
        private JPushMessageService c;
        private Intent d;

        public C0028a(Context context, JPushMessageService jPushMessageService, Intent intent) {
            this.b = context;
            this.c = jPushMessageService;
            this.d = intent;
            this.e = "JMessageReceiverHelper#MessageReceiverRunable";
        }

        @Override // cn.jpush.android.ad.f
        public void a() {
            try {
                Intent intent = this.d;
                if (intent != null && this.c != null) {
                    String action = intent.getAction();
                    Logger.d("JMessageReceiverHelper", "do receiver action :" + action);
                    if (action == null) {
                        Logger.w("JMessageReceiverHelper", "Unexpected error, action is null");
                        return;
                    } else if (action.equals("cn.jpush.android.intent.SERVICE_MESSAGE")) {
                        int intExtra = this.d.getIntExtra("message_type", -1);
                        JPushMessage jPushMessage = null;
                        if (1 == intExtra || 2 == intExtra || 3 == intExtra) {
                            jPushMessage = cn.jpush.android.ab.d.a().a(this.b, this.d);
                        }
                        Logger.d("JMessageReceiverHelper", "messageType:" + intExtra + ",jPushMessage:" + jPushMessage);
                        if (jPushMessage == null) {
                            Logger.w("JMessageReceiverHelper", "parse tagalias message failed");
                            return;
                        } else if (intExtra == 1) {
                            if (jPushMessage.isTagCheckOperator()) {
                                this.c.onCheckTagOperatorResult(this.b, jPushMessage);
                                return;
                            } else {
                                this.c.onTagOperatorResult(this.b, jPushMessage);
                                return;
                            }
                        } else if (intExtra == 2) {
                            this.c.onAliasOperatorResult(this.b, jPushMessage);
                            return;
                        } else if (intExtra == 3) {
                            this.c.onPropertyOperatorResult(this.b, jPushMessage);
                            return;
                        } else {
                            Logger.w("JMessageReceiverHelper", "unsupport message type");
                            return;
                        }
                    } else if (action.equals("mobile_result")) {
                        this.c.onMobileNumberOperatorResult(this.b, d.a().a(this.b, this.d));
                        return;
                    } else if (action.equals(cn.jpush.android.ad.a.e(this.b, "custom_msg"))) {
                        this.c.onMessage(this.b, cn.jpush.android.d.b.a(this.d));
                        return;
                    } else if (action.equals(cn.jpush.android.ad.a.e(this.b, "cmd_msg"))) {
                        a.a(this.c, this.b, this.d);
                        return;
                    } else if (action.equals("cn.jpush.android.intent.NOTIFICATION_ARRIVED")) {
                        this.c.onNotifyMessageArrived(this.b, cn.jpush.android.x.b.c(this.b, this.d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.NOTIFICATION_UN_SHOW")) {
                        try {
                            this.c.onNotifyMessageUnShow(this.b, cn.jpush.android.x.b.c(this.b, this.d));
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    } else if (action.equals(JPushInterface.ACTION_NOTIFICATION_OPENED)) {
                        this.c.onNotifyMessageOpened(this.b, cn.jpush.android.x.b.c(this.b, this.d));
                        return;
                    } else if (action.equals("cn.jpush.android.intent.NOTIFICATION_DISMISS")) {
                        this.c.onNotifyMessageDismiss(this.b, cn.jpush.android.x.b.c(this.b, this.d));
                        return;
                    } else if (action.equals(JPushInterface.ACTION_IN_APP_MSG_SHOW)) {
                        this.c.onInAppMessageShow(this.b, cn.jpush.android.x.b.c(this.b, this.d));
                        return;
                    } else if (action.equals(JPushInterface.ACTION_IN_APP_MSG_CLICK)) {
                        this.c.onInAppMessageClick(this.b, cn.jpush.android.x.b.c(this.b, this.d));
                        return;
                    } else if (JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION_PROXY.equals(this.d.getAction())) {
                        Intent intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
                        if (this.d.getExtras() != null) {
                            intent2.putExtras(this.d.getExtras());
                        }
                        this.c.onMultiActionClicked(this.b, intent2);
                        return;
                    } else if ("on_noti_settings_check".equals(action)) {
                        this.c.onNotificationSettingsCheck(this.b, this.d.getBooleanExtra("isOn", false), this.d.getIntExtra("source", 0));
                        return;
                    } else {
                        String str = "";
                        if ("cn.jpush.android.intent.GEO_RECEIVED".equals(action)) {
                            String stringExtra = this.d.getStringExtra("geo");
                            if (!TextUtils.isEmpty(stringExtra)) {
                                str = stringExtra;
                            }
                            this.c.onGeofenceReceived(this.b, str);
                            return;
                        } else if ("cn.jpush.android.intent.GEO_REGION".equals(action)) {
                            String stringExtra2 = this.d.getStringExtra("geo");
                            double doubleExtra = this.d.getDoubleExtra("geoLat", 200.0d);
                            this.c.onGeofenceRegion(this.b, stringExtra2, this.d.getDoubleExtra("geoLng", 200.0d), doubleExtra);
                            return;
                        } else if ("cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_ARRIVED".equals(action)) {
                            cn.jpush.android.d.d b = cn.jpush.android.x.b.b(this.b, this.d);
                            Logger.d("JMessageReceiverHelper", "notify inapp received by receiver");
                            if (b != null) {
                                cn.jpush.android.q.a.a().a(this.b, b, 1001);
                                return;
                            }
                            return;
                        } else if ("check_can_show_message".equals(action)) {
                            cn.jpush.android.d.d b2 = cn.jpush.android.x.b.b(this.b, this.d);
                            if (b2 != null) {
                                cn.jpush.android.q.a.a().a(this.b, b2, 1006);
                                return;
                            }
                            return;
                        } else if ("handle_message_failed".equals(action)) {
                            cn.jpush.android.d.d b3 = cn.jpush.android.x.b.b(this.b, this.d);
                            if (b3 != null) {
                                cn.jpush.android.q.a.a().a(this.b, b3, 1007);
                                return;
                            }
                            return;
                        } else if (!"cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_CANCEL".equals(action)) {
                            Logger.d("JMessageReceiverHelper", "unsupport action type, action: " + action);
                            return;
                        } else {
                            cn.jpush.android.d.d b4 = cn.jpush.android.x.b.b(this.b, this.d);
                            if (b4 != null) {
                                cn.jpush.android.q.a.a().a(this.b, b4, 1004);
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("notify inapp cancel cmd, cancel messageId: ");
                            if (b4 != null) {
                                str = b4.d;
                            }
                            sb.append(str);
                            Logger.dd("JMessageReceiverHelper", sb.toString());
                            return;
                        }
                    }
                }
                Logger.w("JMessageReceiverHelper", "intent or jPushMessageService was null");
            } catch (Throwable th) {
                Logger.ww("JMessageReceiverHelper", "MessageReceiver run failed:" + th.getMessage());
            }
        }
    }

    private a() {
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    public static void a(Context context, Intent intent) {
        try {
            Logger.i("JMessageReceiverHelper", "Click notification action with extra: " + intent.getExtras().getString(JPushInterface.EXTRA_NOTIFICATION_ACTION_EXTRA));
            Intent intent2 = new Intent(JPushInterface.ACTION_NOTIFICATION_CLICK_ACTION);
            intent2.putExtras(intent.getExtras());
            intent2.addCategory(context.getPackageName());
            intent2.setPackage(context.getPackageName());
            context.sendBroadcast(intent2, context.getPackageName() + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX);
        } catch (Throwable th) {
            Logger.ww("JMessageReceiverHelper", "Click notification sendBroadcast :" + th.getMessage());
        }
    }

    public static void a(Context context, CustomMessage customMessage) {
        if (context == null || customMessage == null) {
            Logger.dd("JMessageReceiverHelper", "Send custom message to app failed, param is invalid!");
            return;
        }
        Logger.dd("JMessageReceiverHelper", "not found user push message,use old action to user");
        Intent intent = new Intent(JPushInterface.ACTION_MESSAGE_RECEIVED);
        intent.putExtra(JPushInterface.EXTRA_APP_KEY, customMessage.senderId);
        intent.putExtra(JPushInterface.EXTRA_MESSAGE, customMessage.message);
        intent.putExtra(JPushInterface.EXTRA_CONTENT_TYPE, customMessage.contentType);
        intent.putExtra(JPushInterface.EXTRA_TITLE, customMessage.title);
        intent.putExtra(JPushInterface.EXTRA_EXTRA, customMessage.extra);
        intent.putExtra(JPushInterface.EXTRA_MSG_ID, customMessage.messageId);
        if (JPushConstants.SDK_VERSION_CODE >= 387) {
            intent.putExtra(JPushInterface.EXTRA_TYPE_PLATFORM, customMessage.platform);
        }
        intent.addCategory(customMessage.appId);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent, String.format(Locale.ENGLISH, "%s.permission.JPUSH_MESSAGE", customMessage.appId));
        Logger.i("JMessageReceiverHelper", "Send broadcast to app: " + String.format(Locale.ENGLISH, "%s.permission.JPUSH_MESSAGE", customMessage.appId));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:9:0x0019, B:11:0x0056, B:12:0x005d, B:14:0x0065, B:15:0x006c, B:17:0x0071, B:19:0x0079, B:20:0x007d, B:31:0x00a5, B:33:0x00a9, B:34:0x00bf, B:36:0x00c7, B:37:0x00ce, B:39:0x00d6, B:40:0x00dd, B:42:0x00e5, B:43:0x00ec, B:45:0x00f4, B:46:0x00fb, B:48:0x00ff, B:50:0x0103, B:52:0x0108, B:54:0x010c, B:56:0x0114, B:57:0x0123, B:59:0x0127, B:61:0x012f, B:62:0x0140, B:64:0x0146, B:66:0x0154, B:67:0x0159, B:69:0x0163, B:70:0x0166, B:71:0x016a, B:72:0x0173, B:73:0x017c, B:21:0x0081, B:23:0x0086, B:25:0x008e, B:26:0x0093, B:28:0x0098, B:30:0x00a0), top: B:80:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:9:0x0019, B:11:0x0056, B:12:0x005d, B:14:0x0065, B:15:0x006c, B:17:0x0071, B:19:0x0079, B:20:0x007d, B:31:0x00a5, B:33:0x00a9, B:34:0x00bf, B:36:0x00c7, B:37:0x00ce, B:39:0x00d6, B:40:0x00dd, B:42:0x00e5, B:43:0x00ec, B:45:0x00f4, B:46:0x00fb, B:48:0x00ff, B:50:0x0103, B:52:0x0108, B:54:0x010c, B:56:0x0114, B:57:0x0123, B:59:0x0127, B:61:0x012f, B:62:0x0140, B:64:0x0146, B:66:0x0154, B:67:0x0159, B:69:0x0163, B:70:0x0166, B:71:0x016a, B:72:0x0173, B:73:0x017c, B:21:0x0081, B:23:0x0086, B:25:0x008e, B:26:0x0093, B:28:0x0098, B:30:0x00a0), top: B:80:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:9:0x0019, B:11:0x0056, B:12:0x005d, B:14:0x0065, B:15:0x006c, B:17:0x0071, B:19:0x0079, B:20:0x007d, B:31:0x00a5, B:33:0x00a9, B:34:0x00bf, B:36:0x00c7, B:37:0x00ce, B:39:0x00d6, B:40:0x00dd, B:42:0x00e5, B:43:0x00ec, B:45:0x00f4, B:46:0x00fb, B:48:0x00ff, B:50:0x0103, B:52:0x0108, B:54:0x010c, B:56:0x0114, B:57:0x0123, B:59:0x0127, B:61:0x012f, B:62:0x0140, B:64:0x0146, B:66:0x0154, B:67:0x0159, B:69:0x0163, B:70:0x0166, B:71:0x016a, B:72:0x0173, B:73:0x017c, B:21:0x0081, B:23:0x0086, B:25:0x008e, B:26:0x0093, B:28:0x0098, B:30:0x00a0), top: B:80:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:9:0x0019, B:11:0x0056, B:12:0x005d, B:14:0x0065, B:15:0x006c, B:17:0x0071, B:19:0x0079, B:20:0x007d, B:31:0x00a5, B:33:0x00a9, B:34:0x00bf, B:36:0x00c7, B:37:0x00ce, B:39:0x00d6, B:40:0x00dd, B:42:0x00e5, B:43:0x00ec, B:45:0x00f4, B:46:0x00fb, B:48:0x00ff, B:50:0x0103, B:52:0x0108, B:54:0x010c, B:56:0x0114, B:57:0x0123, B:59:0x0127, B:61:0x012f, B:62:0x0140, B:64:0x0146, B:66:0x0154, B:67:0x0159, B:69:0x0163, B:70:0x0166, B:71:0x016a, B:72:0x0173, B:73:0x017c, B:21:0x0081, B:23:0x0086, B:25:0x008e, B:26:0x0093, B:28:0x0098, B:30:0x00a0), top: B:80:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:9:0x0019, B:11:0x0056, B:12:0x005d, B:14:0x0065, B:15:0x006c, B:17:0x0071, B:19:0x0079, B:20:0x007d, B:31:0x00a5, B:33:0x00a9, B:34:0x00bf, B:36:0x00c7, B:37:0x00ce, B:39:0x00d6, B:40:0x00dd, B:42:0x00e5, B:43:0x00ec, B:45:0x00f4, B:46:0x00fb, B:48:0x00ff, B:50:0x0103, B:52:0x0108, B:54:0x010c, B:56:0x0114, B:57:0x0123, B:59:0x0127, B:61:0x012f, B:62:0x0140, B:64:0x0146, B:66:0x0154, B:67:0x0159, B:69:0x0163, B:70:0x0166, B:71:0x016a, B:72:0x0173, B:73:0x017c, B:21:0x0081, B:23:0x0086, B:25:0x008e, B:26:0x0093, B:28:0x0098, B:30:0x00a0), top: B:80:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:9:0x0019, B:11:0x0056, B:12:0x005d, B:14:0x0065, B:15:0x006c, B:17:0x0071, B:19:0x0079, B:20:0x007d, B:31:0x00a5, B:33:0x00a9, B:34:0x00bf, B:36:0x00c7, B:37:0x00ce, B:39:0x00d6, B:40:0x00dd, B:42:0x00e5, B:43:0x00ec, B:45:0x00f4, B:46:0x00fb, B:48:0x00ff, B:50:0x0103, B:52:0x0108, B:54:0x010c, B:56:0x0114, B:57:0x0123, B:59:0x0127, B:61:0x012f, B:62:0x0140, B:64:0x0146, B:66:0x0154, B:67:0x0159, B:69:0x0163, B:70:0x0166, B:71:0x016a, B:72:0x0173, B:73:0x017c, B:21:0x0081, B:23:0x0086, B:25:0x008e, B:26:0x0093, B:28:0x0098, B:30:0x00a0), top: B:80:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, NotificationMessage notificationMessage, String str) {
        String str2;
        String str3;
        if (context == null || notificationMessage == null || TextUtils.isEmpty(str)) {
            Logger.dd("JMessageReceiverHelper", "Send broad cast to app failed,the params are incorrect!");
            return;
        }
        Intent intent = new Intent(str);
        try {
            Logger.dd("JMessageReceiverHelper", "Send push received broadcast to developer defined receiver");
            Bundle bundle = new Bundle();
            bundle.putString(JPushInterface.EXTRA_MSG_ID, notificationMessage.msgId);
            bundle.putInt(JPushInterface.EXTRA_NOTIFICATION_ID, notificationMessage.notificationId);
            bundle.putString(JPushInterface.EXTRA_ALERT, notificationMessage.notificationContent);
            bundle.putString(JPushInterface.EXTRA_ALERT_TYPE, notificationMessage.notificationAlertType + "");
            if (!TextUtils.isEmpty(notificationMessage.notificationTitle)) {
                bundle.putString(JPushInterface.EXTRA_NOTIFICATION_TITLE, notificationMessage.notificationTitle);
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationExtras)) {
                bundle.putString(JPushInterface.EXTRA_EXTRA, notificationMessage.notificationExtras);
            }
            if (notificationMessage.notificationStyle == 1 && !TextUtils.isEmpty(notificationMessage.notificationBigText)) {
                str2 = JPushInterface.EXTRA_BIG_TEXT;
                str3 = notificationMessage.notificationBigText;
            } else if (notificationMessage.notificationStyle != 2 || TextUtils.isEmpty(notificationMessage.notificationInbox)) {
                if (notificationMessage.notificationStyle == 3 && !TextUtils.isEmpty(notificationMessage.notificationBigPicPath)) {
                    str2 = JPushInterface.EXTRA_BIG_PIC_PATH;
                    str3 = notificationMessage.notificationBigPicPath;
                }
                if (notificationMessage.notificationPriority != 0) {
                    bundle.putString(JPushInterface.EXTRA_NOTI_PRIORITY, notificationMessage.notificationPriority + "");
                }
                if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
                    bundle.putString(JPushInterface.EXTRA_NOTI_CATEGORY, notificationMessage.notificationCategory);
                }
                if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
                    bundle.putString(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON, notificationMessage.notificationSmallIcon);
                }
                if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
                    bundle.putString(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON, notificationMessage.notificationLargeIcon);
                }
                if (!TextUtils.isEmpty(notificationMessage.developerArg0)) {
                    intent.putExtra(JPushInterface.EXTRA_NOTIFICATION_DEVELOPER_ARG0, notificationMessage.developerArg0);
                }
                if (notificationMessage.isRichPush) {
                    if (notificationMessage.richType != 0 && notificationMessage.richType != 4 && notificationMessage._webPagePath != null && notificationMessage._webPagePath.startsWith("file://")) {
                        notificationMessage._webPagePath = notificationMessage._webPagePath.replaceFirst("file://", "");
                        intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_PATH, notificationMessage._webPagePath);
                    }
                    if (notificationMessage.showResourceList != null && notificationMessage.showResourceList.size() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String c = cn.jpush.android.ad.c.c(context, notificationMessage.msgId);
                        Iterator<String> it = notificationMessage.showResourceList.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            if (next.startsWith(JPushConstants.HTTP_PRE)) {
                                next = cn.jpush.android.ad.c.a(next, false);
                            }
                            if (TextUtils.isEmpty(sb.toString())) {
                                sb.append(c);
                            } else {
                                sb.append(",");
                                sb.append(c);
                            }
                            sb.append(next);
                        }
                        intent.putExtra(JPushInterface.EXTRA_RICHPUSH_HTML_RES, sb.toString());
                    }
                }
                intent.putExtras(bundle);
                intent.addCategory(notificationMessage.appId);
                intent.setPackage(context.getPackageName());
                context.sendBroadcast(intent, notificationMessage.appId + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX);
            } else {
                str2 = JPushInterface.EXTRA_INBOX;
                str3 = notificationMessage.notificationInbox;
            }
            bundle.putString(str2, str3);
            if (notificationMessage.notificationPriority != 0) {
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationCategory)) {
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationSmallIcon)) {
            }
            if (!TextUtils.isEmpty(notificationMessage.notificationLargeIcon)) {
            }
            if (!TextUtils.isEmpty(notificationMessage.developerArg0)) {
            }
            if (notificationMessage.isRichPush) {
            }
            intent.putExtras(bundle);
            intent.addCategory(notificationMessage.appId);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent, notificationMessage.appId + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX);
        } catch (Throwable th) {
            Logger.ww("JMessageReceiverHelper", "sendNotificationReceivedBroadcast error:" + th.getMessage());
            cn.jpush.android.ad.a.a(context, intent, notificationMessage.appId + JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX);
        }
    }

    public static void a(JPushMessageService jPushMessageService, Context context, Intent intent) {
        CmdMessage cmdMessage;
        try {
            int intExtra = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -2);
            int intExtra2 = intent.getIntExtra("cmd", -2);
            String stringExtra = intent.getStringExtra("message");
            Logger.d("JMessageReceiverHelper", "[callCmdMessage] code:" + intExtra + ",cmd:" + intExtra2 + ",message:" + stringExtra);
            Bundle extras = intent.getExtras();
            if (intExtra2 == -1) {
                jPushMessageService.onConnected(context, false);
                return;
            }
            if (intExtra2 == 0) {
                if (intExtra == 0) {
                    jPushMessageService.onRegister(context, stringExtra);
                    return;
                }
                cmdMessage = new CmdMessage(intExtra2, intExtra, stringExtra, extras);
            } else if (intExtra2 == 1) {
                jPushMessageService.onConnected(context, true);
                if (a) {
                    return;
                }
                a = true;
                Bundle bundle = new Bundle();
                bundle.putInt("cmd", 2008);
                bundle.putInt(JThirdPlatFormInterface.KEY_CODE, 0);
                bundle.putString("message", "success");
                cmdMessage = new CmdMessage(2008, 0, stringExtra, bundle);
            } else if (intExtra2 == 2001) {
                return;
            } else {
                if (intExtra2 != 2009 && intExtra2 != 10000) {
                    switch (intExtra2) {
                        case 2003:
                        case PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR /* 2004 */:
                        case PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_BROADCAST /* 2005 */:
                        case 2006:
                        case 2007:
                            break;
                        default:
                            switch (intExtra2) {
                                case 100001:
                                case 100002:
                                case 100003:
                                case 100004:
                                case 100005:
                                    break;
                                default:
                                    Logger.dd("JMessageReceiverHelper", "unkown cmd:" + intExtra2);
                                    return;
                            }
                    }
                }
                cmdMessage = new CmdMessage(intExtra2, intExtra, stringExtra, extras);
            }
            jPushMessageService.onCommandResult(context, cmdMessage);
        } catch (Throwable th) {
            Logger.e("JMessageReceiverHelper", "callCmdMessage failed:" + th.getMessage());
        }
    }

    public void a(Context context, JPushMessageService jPushMessageService, Intent intent) {
        if (context == null) {
            return;
        }
        JCoreHelper.majorExecutor(context, "JMessageReceiverHelper", new C0028a(context.getApplicationContext(), jPushMessageService, intent));
    }
}
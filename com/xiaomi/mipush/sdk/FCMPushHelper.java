package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.push.gg;
import com.xiaomi.push.hc;
import com.xiaomi.push.hj;
import com.xiaomi.push.hq;
import com.xiaomi.push.service.an;
import com.xiaomi.push.service.x;
import java.util.HashMap;
import java.util.Map;

public class FCMPushHelper {
    public static void reportFCMMessageDelete() {
        MiTinyDataClient.upload(f.c(d.ASSEMBLE_PUSH_FCM), "fcm", 1L, "some fcm messages was deleted ");
    }

    public static void uploadToken(Context context, String str) {
        f.m63a(context, d.ASSEMBLE_PUSH_FCM, str);
    }

    public static void clearToken(Context context) {
        f.m62a(context, d.ASSEMBLE_PUSH_FCM);
    }

    public static boolean isFCMSwitchOpen(Context context) {
        return f.m65a(context, d.ASSEMBLE_PUSH_FCM) && MiPushClient.getOpenFCMPush(context);
    }

    public static void notifyFCMNotificationCome(Context context, Map<String, String> map) {
        PushMessageReceiver a;
        String str = map.get("pushMsg");
        if (TextUtils.isEmpty(str) || (a = f.a(context)) == null) {
            return;
        }
        a.onNotificationMessageArrived(context, f.a(str));
    }

    public static Map<String, String> notifyFCMPassThoughMessageCome(Context context, Map<String, String> map) {
        PushMessageReceiver a;
        String str = map.get("pushMsg");
        if (!TextUtils.isEmpty(str) && (a = f.a(context)) != null) {
            a.onReceivePassThroughMessage(context, f.a(str));
        }
        String str2 = map.get("mipushContainer");
        if (!TextUtils.isEmpty(str2)) {
            try {
                byte[] decode = Base64.decode(str2, 2);
                a(context, com.xiaomi.push.service.u.a(decode));
                a(context, decode);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("fcm notify notification error ", th);
            }
            return a(context);
        }
        return new HashMap();
    }

    private static void a(Context context, hc hcVar) {
        try {
            MiPushMessage generateMessage = PushMessageHelper.generateMessage((hj) r.a(context, hcVar), hcVar.m494a(), false);
            PushMessageReceiver a = f.a(context);
            if (a != null) {
                a.onNotificationMessageArrived(context, generateMessage);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a("fcm broadcast notification come error ", th);
        }
    }

    private static Map<String, String> a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put("actionType", String.valueOf(gg.AckMessage.a()));
        hashMap.put("deviceStatus", String.valueOf((int) hq.a(context, context.getPackageName())));
        hashMap.put("mat", Long.toString(System.currentTimeMillis()));
        return hashMap;
    }

    public static void convertMessage(Intent intent) {
        f.a(intent);
    }

    private static void a(Context context, byte[] bArr) {
        boolean m86a = u.a(context).m86a();
        boolean z = true;
        boolean z2 = !"com.xiaomi.xmsf".equals(context.getPackageName());
        boolean m31a = m31a(context);
        boolean z3 = false;
        if (m86a && z2 && m31a) {
            bArr = com.xiaomi.push.service.l.a(bArr, b.m41a(context).d());
            if (bArr == null) {
                com.xiaomi.channel.commonutils.logger.b.m14a("fcm message encrypt failed");
            } else {
                String encodeToString = Base64.encodeToString(bArr, 2);
                if (TextUtils.isEmpty(encodeToString)) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("fcm message buf base64 encode failed");
                    z = false;
                } else {
                    Intent intent = new Intent(an.n);
                    intent.setPackage("com.xiaomi.xmsf");
                    intent.setClassName("com.xiaomi.xmsf", "com.xiaomi.push.service.XMPushService");
                    intent.putExtra("ext_fcm_container_buffer", encodeToString);
                    intent.putExtra("mipush_app_package", context.getPackageName());
                    context.startService(intent);
                    com.xiaomi.channel.commonutils.logger.b.m14a("fcm message reroute to xmsf");
                }
                z3 = z;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m14a(String.format("xmsf can not receive fcm msg - shouldUseMIUIPush=%s;isNotXmsf=%s;xmsfSupport=%s", Boolean.valueOf(m86a), Boolean.valueOf(z2), Boolean.valueOf(m31a)));
        }
        if (z3) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.b("fcm message post local");
        x.m720a(context, com.xiaomi.push.service.u.a(bArr), bArr);
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m31a(Context context) {
        return ((long) com.xiaomi.push.j.b(context)) >= 50002000 && b(context);
    }

    private static boolean b(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getBoolean("is_xmsf_sup_decrypt", false);
    }

    public static void persistIfXmsfSupDecrypt(Context context) {
        context.getSharedPreferences("mipush_extra", 0).edit().putBoolean("is_xmsf_sup_decrypt", ((long) com.xiaomi.push.j.b(context)) >= 50002000).apply();
    }
}
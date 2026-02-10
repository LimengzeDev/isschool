package com.vivo.push.util;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import java.security.PublicKey;
import java.util.HashMap;

/* compiled from: BaseConvertMsgToIntent.java */
public abstract class b {
    protected String a;
    protected long b;
    protected Context c;
    protected NotifyArriveCallbackByUser d;

    protected abstract int a();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract PendingIntent a(Context context, Intent intent);

    protected abstract Intent a(Context context, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser);

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(Intent intent, Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 18) {
                String a = com.vivo.push.f.b.a().a(context).a("com.vivo.pushservice");
                PublicKey a2 = com.vivo.push.f.b.a().a(context).a();
                if (TextUtils.isEmpty(a)) {
                    a = "com.vivo.pushservice";
                }
                intent.putExtra("security_avoid_pull_rsa", a);
                intent.putExtra("security_avoid_rsa_public_key", a2 == null ? "com.vivo.pushservice" : aa.a(a2));
            }
        } catch (Exception e) {
            t.a("BaseNotifyClickIntentParam", "pushNotificationBySystem encrypt ：" + e.getMessage());
            intent.putExtra("security_avoid_pull_rsa", "com.vivo.pushservice");
            intent.putExtra("security_avoid_rsa_public_key", "com.vivo.pushservice");
        }
    }

    public final long b() {
        return this.b;
    }

    public final Intent a(Context context, String str, long j, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        this.b = j;
        this.a = str;
        this.c = context;
        this.d = notifyArriveCallbackByUser;
        Intent a = a(context, insideNotificationItem, notifyArriveCallbackByUser);
        int a2 = a();
        if (a2 > 0) {
            HashMap hashMap = new HashMap();
            hashMap.put("messageID", String.valueOf(this.b));
            String a3 = com.vivo.push.restructure.a.a().e().a();
            if (!TextUtils.isEmpty(a3)) {
                hashMap.put("remoteAppId", a3);
            }
            hashMap.put(AdvertisementOption.AD_PACKAGE, this.a);
            hashMap.put("clientsdkver", String.valueOf(ag.c(this.c, this.a)));
            f.a(a2, hashMap);
            return null;
        }
        return a;
    }

    public static Intent a(Context context, String str, long j, Intent intent, InsideNotificationItem insideNotificationItem) {
        Intent intent2 = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent2.setPackage(context.getPackageName());
        intent2.setClassName(context.getPackageName(), "com.vivo.push.sdk.service.CommandService");
        intent2.putExtra("command_type", "reflect_receiver");
        intent2.putExtras(intent.getExtras());
        a(intent2, context);
        com.vivo.push.b.p pVar = new com.vivo.push.b.p(str, j, insideNotificationItem);
        pVar.b(intent.getAction());
        if (intent.getComponent() != null) {
            pVar.c(intent.getComponent().getPackageName());
            pVar.d(intent.getComponent().getClassName());
        }
        if (intent.getData() != null) {
            pVar.a(intent.getData());
        }
        pVar.b(intent2);
        return intent2;
    }
}
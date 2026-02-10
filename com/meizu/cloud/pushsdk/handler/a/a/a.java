package com.meizu.cloud.pushsdk.handler.a.a;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.base.b.d;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;

public class a {
    private Context a;
    private com.meizu.cloud.pushsdk.base.b.a b;
    private d c;
    private int d;
    private Notification e;

    public a(Context context) {
        this.a = context;
        this.b = new com.meizu.cloud.pushsdk.base.b.a(context, "com.meizu.action.ad");
    }

    private synchronized void a(int i, Notification notification) {
        this.d = i;
        this.e = notification;
    }

    private void b() {
        this.d = 0;
        this.e = null;
        this.c = null;
        this.b.b();
    }

    private void b(int i) {
        if (i <= 0) {
            return;
        }
        d dVar = this.c;
        if (dVar != null) {
            this.b.b(dVar);
            this.c = null;
        }
        this.b.a();
        d.a aVar = new d.a();
        d a = aVar.a("AdNotification_" + System.currentTimeMillis()).a(i * 60 * 1000).a(true).a(new Runnable() { // from class: com.meizu.cloud.pushsdk.handler.a.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                DebugLogger.e("AdNotification", "ad priority valid time out");
                a.this.a();
            }
        }).a();
        this.c = a;
        this.b.a(a);
    }

    public synchronized void a() {
        if (this.d > 0 && this.e != null) {
            ((NotificationManager) this.a.getSystemService("notification")).notify(this.d, this.e);
            b();
            DebugLogger.e("AdNotification", "again show old ad notification, notifyId:" + this.d);
        }
    }

    public synchronized void a(int i) {
        if (i > 0) {
            int i2 = this.d;
            if (i2 > 0 && i == i2) {
                b();
                DebugLogger.e("AdNotification", "clean ad notification, notifyId:" + i);
            }
        }
    }

    public void a(int i, Notification notification, int i2) {
        if (i <= 0 || notification == null) {
            return;
        }
        a(i, notification);
        b(i2);
        DebugLogger.e("AdNotification", "save ad notification, notifyId:" + i);
    }

    public void a(MessageV3 messageV3) {
        AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
        if (advanceSetting != null) {
            advanceSetting.getNotifyType().setSound(false);
            advanceSetting.getNotifyType().setLights(false);
            advanceSetting.getNotifyType().setVibrate(false);
        }
        AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
        if (advanceSettingEx != null) {
            advanceSettingEx.setSoundTitle(null);
            if (Build.VERSION.SDK_INT < 29 || advanceSetting == null || !advanceSetting.isHeadUpNotification()) {
                advanceSettingEx.setPriorityDisplay(0);
            } else {
                advanceSettingEx.setPriorityDisplay(1);
            }
        }
    }
}
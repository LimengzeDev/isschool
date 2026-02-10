package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.af;

public class bj extends af.a {
    private Context a;

    @Override // com.xiaomi.push.af.a
    /* renamed from: a  reason: collision with other method in class */
    public String mo149a() {
        return "100886";
    }

    public bj(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.a.getPackageName() + " begin upload event");
                com.xiaomi.clientreport.manager.a.a(this.a).m25b();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.a).m23a().isEventUploadSwitchOpen();
    }
}
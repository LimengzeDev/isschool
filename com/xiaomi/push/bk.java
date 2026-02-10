package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.af;

public class bk extends af.a {
    private Context a;

    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo149a() {
        return "100887";
    }

    public bk(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.clientreport.manager.a.a(this.a).c();
                com.xiaomi.channel.commonutils.logger.b.c(this.a.getPackageName() + " perf begin upload");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("fail to send perf data. " + e);
        }
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.a).m23a().isPerfUploadSwitchOpen();
    }
}
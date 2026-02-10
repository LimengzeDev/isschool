package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.bx;
import java.lang.ref.WeakReference;

public class bq implements Runnable {
    private String a;

    /* renamed from: a  reason: collision with other field name */
    private WeakReference<Context> f190a;

    public bq(String str, WeakReference<Context> weakReference) {
        this.a = str;
        this.f190a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f190a;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        if (cb.a(this.a) > bp.f188a) {
            bt a = bt.a(this.a);
            bs a2 = bs.a(this.a);
            a.a(a2);
            a2.a(br.a(context, this.a, 1000));
            bx.a(context).a((bx.a) a);
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.b("=====> do not need clean db");
    }
}
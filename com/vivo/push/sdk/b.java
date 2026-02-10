package com.vivo.push.sdk;

import android.content.Context;
import com.vivo.push.m;
import com.vivo.push.util.t;

/* compiled from: CommandWorker.java */
final class b implements Runnable {
    final /* synthetic */ com.vivo.push.restructure.a.a a;
    final /* synthetic */ a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, com.vivo.push.restructure.a.a aVar2) {
        this.b = aVar;
        this.a = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        com.vivo.push.restructure.a a = com.vivo.push.restructure.a.a();
        context = this.b.a;
        a.a(context);
        t.d("CommandWorker", " handleMessage type: ".concat(String.valueOf(this.a.j())));
        m a2 = m.a();
        context2 = this.b.a;
        a2.a(context2);
        com.vivo.push.restructure.a.a().d().a(this.a);
    }
}
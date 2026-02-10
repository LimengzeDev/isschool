package com.vivo.push.d;

import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.t;

/* compiled from: SyncProfileInfoImpl.java */
final class f implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ IPushRequestCallback b;
    final /* synthetic */ d c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(d dVar, String str, IPushRequestCallback iPushRequestCallback) {
        this.c = dVar;
        this.a = str;
        this.b = iPushRequestCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.b("delete profileId");
        d.a(this.c, this.a, this.b, 2);
    }
}
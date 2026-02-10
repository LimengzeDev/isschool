package com.vivo.push;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.util.ag;

/* compiled from: SubscribeImpl.java */
final class aa implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ z b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public aa(z zVar, String str) {
        this.b = zVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context b = com.vivo.push.restructure.a.a().b();
        if (b == null) {
            return;
        }
        long j = m.a().f() ? 504L : 354L;
        if (TextUtils.isEmpty(this.a) || !ag.a(b, b.getPackageName(), this.a, j)) {
            return;
        }
        com.vivo.push.restructure.a.a().e().e();
        this.b.d = "";
    }
}
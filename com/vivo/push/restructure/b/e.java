package com.vivo.push.restructure.b;

import android.content.Context;
import com.vivo.push.PushConfig;
import com.vivo.push.util.ag;

/* compiled from: PushRelyImpl.java */
final class e implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ PushConfig b;
    final /* synthetic */ d c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(d dVar, Context context, PushConfig pushConfig) {
        this.c = dVar;
        this.a = context;
        this.b = pushConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        ag.a(context, context.getPackageName(), this.b.isAgreePrivacyStatement());
    }
}
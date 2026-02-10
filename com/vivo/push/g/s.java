package com.vivo.push.g;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnLogReceiveTask.java */
final class s implements Runnable {
    final /* synthetic */ com.vivo.push.b.n a;
    final /* synthetic */ r b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(r rVar, com.vivo.push.b.n nVar) {
        this.b = rVar;
        this.a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback pushMessageCallback = this.b.b;
        context = this.b.a;
        pushMessageCallback.onLog(context, this.a.d(), this.a.e(), this.a.f());
    }
}
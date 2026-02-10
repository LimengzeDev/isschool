package com.vivo.push.g;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnListTagReceiveTask.java */
final class q implements Runnable {
    final /* synthetic */ com.vivo.push.b.m a;
    final /* synthetic */ p b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(p pVar, com.vivo.push.b.m mVar) {
        this.b = pVar;
        this.a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback pushMessageCallback = this.b.b;
        context = this.b.a;
        pushMessageCallback.onListTags(context, this.a.i(), this.a.d(), this.a.h());
    }
}
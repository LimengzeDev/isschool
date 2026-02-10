package com.vivo.push.g;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnUnBindAppReceiveTask.java */
final class af implements Runnable {
    final /* synthetic */ com.vivo.push.b.i a;
    final /* synthetic */ ae b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public af(ae aeVar, com.vivo.push.b.i iVar) {
        this.b = aeVar;
        this.a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback pushMessageCallback = this.b.b;
        context = this.b.a;
        pushMessageCallback.onUnBind(context, this.a.i(), this.a.d());
    }
}
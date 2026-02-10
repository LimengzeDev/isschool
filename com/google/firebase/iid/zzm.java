package com.google.firebase.iid;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzm extends Handler {
    private /* synthetic */ zzl zzmlx;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzl zzlVar, Looper looper) {
        super(looper);
        this.zzmlx = zzlVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.zzmlx.zzc(message);
    }
}
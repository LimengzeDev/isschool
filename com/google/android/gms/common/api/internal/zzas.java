package com.google.android.gms.common.api.internal;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzas implements Runnable {
    private /* synthetic */ zzar zzflw;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzas(zzar zzarVar) {
        this.zzflw = zzarVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        context = this.zzflw.mContext;
        com.google.android.gms.common.zze.zzbv(context);
    }
}
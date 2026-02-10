package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Result;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzv {
    private /* synthetic */ zzs zzfjq;

    private zzv(zzs zzsVar) {
        this.zzfjq = zzsVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzv(zzs zzsVar, zzt zztVar) {
        this(zzsVar);
    }

    protected final void finalize() throws Throwable {
        Result result;
        result = this.zzfjq.zzfhq;
        zzs.zzd(result);
        super.finalize();
    }
}
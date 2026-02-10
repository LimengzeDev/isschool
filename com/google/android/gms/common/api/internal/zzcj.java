package com.google.android.gms.common.api.internal;

import android.os.Looper;

public final class zzcj<L> {
    private volatile L mListener;
    private final zzck zzfot;
    private final zzcl<L> zzfou;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcj(Looper looper, L l, String str) {
        this.zzfot = new zzck(this, looper);
        this.mListener = (L) com.google.android.gms.common.internal.zzbp.zzb(l, "Listener must not be null");
        this.zzfou = new zzcl<>(l, com.google.android.gms.common.internal.zzbp.zzgg(str));
    }

    public final void clear() {
        this.mListener = null;
    }

    public final void zza(zzcm<? super L> zzcmVar) {
        com.google.android.gms.common.internal.zzbp.zzb(zzcmVar, "Notifier must not be null");
        this.zzfot.sendMessage(this.zzfot.obtainMessage(1, zzcmVar));
    }

    public final zzcl<L> zzail() {
        return this.zzfou;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(zzcm<? super L> zzcmVar) {
        Object obj = (L) this.mListener;
        if (obj == null) {
            zzcmVar.zzagx();
            return;
        }
        try {
            zzcmVar.zzq(obj);
        } catch (RuntimeException e) {
            zzcmVar.zzagx();
            throw e;
        }
    }
}
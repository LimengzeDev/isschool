package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
public abstract class zzbm {
    private final zzbk zzfng;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzbm(zzbk zzbkVar) {
        this.zzfng = zzbkVar;
    }

    protected abstract void zzagz();

    public final void zzc(zzbl zzblVar) {
        Lock lock;
        Lock lock2;
        zzbk zzbkVar;
        lock = zzblVar.zzfkd;
        lock.lock();
        try {
            zzbkVar = zzblVar.zzfnc;
            if (zzbkVar == this.zzfng) {
                zzagz();
            }
        } finally {
            lock2 = zzblVar.zzfkd;
            lock2.unlock();
        }
    }
}
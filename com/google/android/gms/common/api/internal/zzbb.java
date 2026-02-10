package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

abstract class zzbb implements Runnable {
    private /* synthetic */ zzar zzflw;

    private zzbb(zzar zzarVar) {
        this.zzflw = zzarVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzbb(zzar zzarVar, zzas zzasVar) {
        this(zzarVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        Lock lock;
        Lock lock2;
        zzbl zzblVar;
        lock = this.zzflw.zzfkd;
        lock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    zzagz();
                }
            } catch (RuntimeException e) {
                zzblVar = this.zzflw.zzflg;
                zzblVar.zza(e);
            }
        } finally {
            lock2 = this.zzflw.zzfkd;
            lock2.unlock();
        }
    }

    protected abstract void zzagz();
}
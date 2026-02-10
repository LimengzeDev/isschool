package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzab implements zzce {
    private /* synthetic */ zzy zzfkf;

    private zzab(zzy zzyVar) {
        this.zzfkf = zzyVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzab(zzy zzyVar, zzz zzzVar) {
        this(zzyVar);
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzc(ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        lock = this.zzfkf.zzfkd;
        lock.lock();
        try {
            this.zzfkf.zzfkb = connectionResult;
            this.zzfkf.zzagj();
        } finally {
            lock2 = this.zzfkf.zzfkd;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzf(int i, boolean z) {
        Lock lock;
        Lock lock2;
        boolean z2;
        zzbl zzblVar;
        lock = this.zzfkf.zzfkd;
        lock.lock();
        try {
            z2 = this.zzfkf.zzfkc;
            if (z2) {
                this.zzfkf.zzfkc = false;
                this.zzfkf.zze(i, z);
            } else {
                this.zzfkf.zzfkc = true;
                zzblVar = this.zzfkf.zzfju;
                zzblVar.onConnectionSuspended(i);
            }
        } finally {
            lock2 = this.zzfkf.zzfkd;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzj(Bundle bundle) {
        Lock lock;
        Lock lock2;
        lock = this.zzfkf.zzfkd;
        lock.lock();
        try {
            this.zzfkf.zzfkb = ConnectionResult.zzffe;
            this.zzfkf.zzagj();
        } finally {
            lock2 = this.zzfkf.zzfkd;
            lock2.unlock();
        }
    }
}
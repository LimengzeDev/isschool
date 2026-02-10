package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

final class zzat implements com.google.android.gms.common.internal.zzj {
    private final Api<?> zzfdf;
    private final boolean zzfjr;
    private final WeakReference<zzar> zzflx;

    public zzat(zzar zzarVar, Api<?> api, boolean z) {
        this.zzflx = new WeakReference<>(zzarVar);
        this.zzfdf = api;
        this.zzfjr = z;
    }

    @Override // com.google.android.gms.common.internal.zzj
    public final void zzf(ConnectionResult connectionResult) {
        zzbl zzblVar;
        Lock lock;
        Lock lock2;
        boolean zzbr;
        boolean zzaha;
        zzar zzarVar = this.zzflx.get();
        if (zzarVar == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        zzblVar = zzarVar.zzflg;
        com.google.android.gms.common.internal.zzbp.zza(myLooper == zzblVar.zzfjt.getLooper(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        lock = zzarVar.zzfkd;
        lock.lock();
        try {
            zzbr = zzarVar.zzbr(0);
            if (zzbr) {
                if (!connectionResult.isSuccess()) {
                    zzarVar.zzb(connectionResult, this.zzfdf, this.zzfjr);
                }
                zzaha = zzarVar.zzaha();
                if (zzaha) {
                    zzarVar.zzahb();
                }
            }
        } finally {
            lock2 = zzarVar.zzfkd;
            lock2.unlock();
        }
    }
}
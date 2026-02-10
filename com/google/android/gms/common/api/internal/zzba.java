package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzcps;
import java.util.concurrent.locks.Lock;

final class zzba implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private /* synthetic */ zzar zzflw;

    private zzba(zzar zzarVar) {
        this.zzflw = zzarVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzba(zzar zzarVar, zzas zzasVar) {
        this(zzarVar);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzcps zzcpsVar;
        zzcpsVar = this.zzflw.zzflo;
        zzcpsVar.zza(new zzay(this.zzflw));
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        boolean zzd;
        lock = this.zzflw.zzfkd;
        lock.lock();
        try {
            zzd = this.zzflw.zzd(connectionResult);
            if (zzd) {
                this.zzflw.zzahd();
                this.zzflw.zzahb();
            } else {
                this.zzflw.zze(connectionResult);
            }
        } finally {
            lock2 = this.zzflw.zzfkd;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }
}
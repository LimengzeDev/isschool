package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

final class zzbu implements Runnable {
    private /* synthetic */ zzbr zzfoc;
    private /* synthetic */ ConnectionResult zzfod;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbu(zzbr zzbrVar, ConnectionResult connectionResult) {
        this.zzfoc = zzbrVar;
        this.zzfod = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzfoc.onConnectionFailed(this.zzfod);
    }
}
package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzp {
    private final int zzfix;
    private final ConnectionResult zzfiy;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzp(ConnectionResult connectionResult, int i) {
        com.google.android.gms.common.internal.zzbp.zzu(connectionResult);
        this.zzfiy = connectionResult;
        this.zzfix = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzagc() {
        return this.zzfix;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ConnectionResult zzagd() {
        return this.zzfiy;
    }
}
package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

public final class zzo extends zze {
    private /* synthetic */ zzd zzftk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzd zzdVar, int i, Bundle bundle) {
        super(zzdVar, i, null);
        this.zzftk = zzdVar;
    }

    @Override // com.google.android.gms.common.internal.zze
    protected final boolean zzajo() {
        this.zzftk.zzfsw.zzf(ConnectionResult.zzffe);
        return true;
    }

    @Override // com.google.android.gms.common.internal.zze
    protected final void zzj(ConnectionResult connectionResult) {
        this.zzftk.zzfsw.zzf(connectionResult);
        this.zzftk.onConnectionFailed(connectionResult);
    }
}
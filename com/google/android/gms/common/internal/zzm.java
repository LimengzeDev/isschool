package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;

public final class zzm implements zzj {
    private /* synthetic */ zzd zzftk;

    public zzm(zzd zzdVar) {
        this.zzftk = zzdVar;
    }

    @Override // com.google.android.gms.common.internal.zzj
    public final void zzf(ConnectionResult connectionResult) {
        zzg zzgVar;
        zzg zzgVar2;
        if (connectionResult.isSuccess()) {
            zzd zzdVar = this.zzftk;
            zzdVar.zza((zzam) null, zzdVar.zzajm());
            return;
        }
        zzgVar = this.zzftk.zzftc;
        if (zzgVar != null) {
            zzgVar2 = this.zzftk.zzftc;
            zzgVar2.onConnectionFailed(connectionResult);
        }
    }
}
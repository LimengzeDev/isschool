package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

final class zzaa implements zzce {
    private /* synthetic */ zzy zzfkf;

    private zzaa(zzy zzyVar) {
        this.zzfkf = zzyVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzaa(zzy zzyVar, zzz zzzVar) {
        this(zzyVar);
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzc(ConnectionResult connectionResult) {
        zzy.zza(this.zzfkf).lock();
        try {
            zzy.zza(this.zzfkf, connectionResult);
            zzy.zzb(this.zzfkf);
        } finally {
            zzy.zza(this.zzfkf).unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzf(int i, boolean z) {
        zzy.zza(this.zzfkf).lock();
        try {
            if (!zzy.zzc(this.zzfkf) && zzy.zzd(this.zzfkf) != null && zzy.zzd(this.zzfkf).isSuccess()) {
                zzy.zza(this.zzfkf, true);
                zzy.zze(this.zzfkf).onConnectionSuspended(i);
            }
            zzy.zza(this.zzfkf, false);
            zzy.zza(this.zzfkf, i, z);
        } finally {
            zzy.zza(this.zzfkf).unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzce
    public final void zzj(Bundle bundle) {
        zzy.zza(this.zzfkf).lock();
        try {
            zzy.zza(this.zzfkf, bundle);
            zzy.zza(this.zzfkf, ConnectionResult.zzffe);
            zzy.zzb(this.zzfkf);
        } finally {
            zzy.zza(this.zzfkf).unlock();
        }
    }
}
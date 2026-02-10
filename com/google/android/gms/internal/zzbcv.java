package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;

final class zzbcv extends zzbcy {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbcv(zzbcu zzbcuVar, GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.zzm
    protected final /* synthetic */ void zza(zzbcz zzbczVar) throws RemoteException {
        ((zzbdc) zzbczVar.zzajk()).zza(new zzbcw(this));
    }
}
package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzbdd extends zzeb implements zzbdc {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbdd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.ICommonService");
    }

    @Override // com.google.android.gms.internal.zzbdc
    public final void zza(zzbda zzbdaVar) throws RemoteException {
        Parcel zzax = zzax();
        zzed.zza(zzax, zzbdaVar);
        zzc(1, zzax);
    }
}
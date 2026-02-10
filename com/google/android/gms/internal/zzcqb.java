package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

public final class zzcqb extends zzeb implements zzcqa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcqb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.internal.zzcqa
    public final void zza(com.google.android.gms.common.internal.zzam zzamVar, int i, boolean z) throws RemoteException {
        Parcel zzax = zzax();
        zzed.zza(zzax, zzamVar);
        zzax.writeInt(i);
        zzed.zza(zzax, z);
        zzb(9, zzax);
    }

    @Override // com.google.android.gms.internal.zzcqa
    public final void zza(zzcqd zzcqdVar, zzcpy zzcpyVar) throws RemoteException {
        Parcel zzax = zzax();
        zzed.zza(zzax, zzcqdVar);
        zzed.zza(zzax, zzcpyVar);
        zzb(12, zzax);
    }

    @Override // com.google.android.gms.internal.zzcqa
    public final void zzec(int i) throws RemoteException {
        Parcel zzax = zzax();
        zzax.writeInt(i);
        zzb(7, zzax);
    }
}
package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzbq;

public final class zzcqe implements Parcelable.Creator<zzcqd> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcqd createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        int i = 0;
        zzbq zzbqVar = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 != 2) {
                zzbcl.zzb(parcel, readInt);
            } else {
                zzbqVar = (zzbq) zzbcl.zza(parcel, readInt, zzbq.CREATOR);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzcqd(i, zzbqVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcqd[] newArray(int i) {
        return new zzcqd[i];
    }
}
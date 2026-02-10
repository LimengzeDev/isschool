package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

public final class zzbdx implements Parcelable.Creator<zzbdw> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdw createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        Parcel parcel2 = null;
        zzbdr zzbdrVar = null;
        int i = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 == 2) {
                parcel2 = zzbcl.zzad(parcel, readInt);
            } else if (i2 != 3) {
                zzbcl.zzb(parcel, readInt);
            } else {
                zzbdrVar = (zzbdr) zzbcl.zza(parcel, readInt, zzbdr.CREATOR);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbdw(i, parcel2, zzbdrVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdw[] newArray(int i) {
        return new zzbdw[i];
    }
}
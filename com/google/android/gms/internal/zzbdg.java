package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

public final class zzbdg implements Parcelable.Creator<zzbdf> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdf createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        int i = 0;
        zzbdh zzbdhVar = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 != 2) {
                zzbcl.zzb(parcel, readInt);
            } else {
                zzbdhVar = (zzbdh) zzbcl.zza(parcel, readInt, zzbdh.CREATOR);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbdf(i, zzbdhVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdf[] newArray(int i) {
        return new zzbdf[i];
    }
}
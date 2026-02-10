package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzbs;

public final class zzcqg implements Parcelable.Creator<zzcqf> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcqf createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        ConnectionResult connectionResult = null;
        zzbs zzbsVar = null;
        int i = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 == 2) {
                connectionResult = (ConnectionResult) zzbcl.zza(parcel, readInt, ConnectionResult.CREATOR);
            } else if (i2 != 3) {
                zzbcl.zzb(parcel, readInt);
            } else {
                zzbsVar = (zzbs) zzbcl.zza(parcel, readInt, zzbs.CREATOR);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzcqf(i, connectionResult, zzbsVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcqf[] newArray(int i) {
        return new zzcqf[i];
    }
}